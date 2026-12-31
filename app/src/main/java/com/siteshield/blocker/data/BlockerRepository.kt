package com.siteshield.blocker.data

import android.content.Context
import androidx.room.withTransaction
import com.siteshield.blocker.usage.UsageSample
import com.siteshield.blocker.usage.UsageTracker
import java.util.Calendar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

// Site writes normalize domains to lowercase. Query the existing unique index for
// exact and parent rules, then apply the original subdomain and schedule checks.
internal fun domainCandidates(host: String): List<String> = buildSet {
    var suffix = host.lowercase()
    while (suffix.isNotEmpty()) {
        add(suffix)
        add("www.$suffix")
        suffix = suffix.substringAfter('.', "")
    }
}.toList()

class BlockerRepository(private val database: AppDatabase) {
    private val dao = database.blockedSiteDao()

    val blockedSites: Flow<List<BlockedSiteEntity>> = dao.observeAllSites()
    val blockedApps: Flow<List<BlockedAppEntity>> = dao.observeAllApps()
    val blockedKeywords: Flow<List<BlockedKeywordEntity>> = dao.observeAllKeywords()
    val schedules: Flow<List<ScheduleRuleEntity>> = dao.observeSchedules()
    fun blockedSince(since: Long) = dao.blockedSince(since)
    val recentLogs: Flow<List<DnsLogEntity>> = dao.observeRecentLogs()

    fun normalizeDomain(raw: String): String {
        return raw.trim()
            .lowercase()
            .removePrefix("https://")
            .removePrefix("http://")
            .substringBefore("/")
            .substringBefore("?")
            .substringBefore(":")
            .removePrefix("*.")
            .trimEnd('.')
    }

    suspend fun addSite(rawDomain: String, category: String = "Custom", includeSubdomains: Boolean = true): Boolean {
        val clean = normalizeDomain(rawDomain)
        if (clean.isBlank() || !clean.contains(".")) return false
        dao.insertSite(
            BlockedSiteEntity(
                domain = clean,
                category = category,
                enabled = true,
                includeSubdomains = includeSubdomains
            )
        )
        return true
    }

    suspend fun toggleSite(site: BlockedSiteEntity) {
        if (site.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateSite(site.copy(enabled = !site.enabled))
    }

    suspend fun toggleSiteForceLock(site: BlockedSiteEntity) {
        if (site.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateSite(site.copy(forceLocked = !site.forceLocked))
    }

    suspend fun activateSiteHardBlock(context: Context, site: BlockedSiteEntity, durationMinutes: Int) {
        val now = System.currentTimeMillis()
        // Once active, Hard Block time cannot be changed at all until it expires.
        if (site.hardBlockUntilMs > now) return
        val clampedMins = durationMinutes.coerceIn(1, ForceModePrefs.MAX_LOCK_MINUTES)
        val until = now + clampedMins * 60_000L
        dao.updateSite(
            site.copy(
                enabled = true,
                forceLocked = true,
                dailyLimitMinutes = 0,
                usedMinutesToday = 0,
                hardBlockUntilMs = until
            )
        )
        ForceModePrefs.registerHardBlockLockUntil(context, until)
    }

    suspend fun updateSiteDailyLimit(site: BlockedSiteEntity, dailyLimitMinutes: Int) {
        if (site.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateSite(site.copy(dailyLimitMinutes = dailyLimitMinutes.coerceAtLeast(0)))
    }

    suspend fun removeSite(site: BlockedSiteEntity) {
        if (site.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.deleteSite(site)
    }

    suspend fun addApp(name: String, packageName: String, category: String = "Social") {
        val cleanPkg = packageName.trim().lowercase()
        if (name.isBlank() || !cleanPkg.contains(".")) return
        dao.insertApp(
            BlockedAppEntity(
                name = name.trim(),
                packageName = cleanPkg,
                category = category,
                enabled = true
            )
        )
    }

    suspend fun toggleApp(app: BlockedAppEntity) {
        if (app.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateApp(app.copy(enabled = !app.enabled))
    }

    suspend fun toggleAppForceLock(app: BlockedAppEntity) {
        if (app.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateApp(app.copy(forceLocked = !app.forceLocked))
    }

    suspend fun activateAppHardBlock(context: Context, app: BlockedAppEntity, durationMinutes: Int) {
        val now = System.currentTimeMillis()
        // Once active, Hard Block time cannot be changed at all until it expires.
        if (app.hardBlockUntilMs > now) return
        val clampedMins = durationMinutes.coerceIn(1, ForceModePrefs.MAX_LOCK_MINUTES)
        val until = now + clampedMins * 60_000L
        dao.updateApp(
            app.copy(
                enabled = true,
                forceLocked = true,
                dailyLimitMinutes = 0,
                usedMinutesToday = 0,
                hardBlockUntilMs = until
            )
        )
        ForceModePrefs.registerHardBlockLockUntil(context, until)
    }

    suspend fun updateAppDailyLimit(app: BlockedAppEntity, dailyLimitMinutes: Int) {
        if (app.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateApp(app.copy(dailyLimitMinutes = dailyLimitMinutes.coerceAtLeast(0)))
    }

    suspend fun removeApp(app: BlockedAppEntity) {
        if (app.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.deleteApp(app)
    }

    suspend fun addKeyword(rawKeyword: String) {
        val clean = rawKeyword.trim().lowercase()
        if (clean.length < 2) return
        dao.insertKeyword(BlockedKeywordEntity(keyword = clean, enabled = true))
    }

    suspend fun toggleKeyword(keyword: BlockedKeywordEntity) {
        dao.updateKeyword(keyword.copy(enabled = !keyword.enabled))
    }

    suspend fun removeKeyword(keyword: BlockedKeywordEntity) {
        dao.deleteKeyword(keyword)
    }

    suspend fun toggleCategoryPack(
        domains: List<String>,
        category: String,
        keywordsToAdd: List<String>,
        enable: Boolean
    ) {
        val existingByDomain = dao.getAllSitesOnce().associateBy { it.domain.lowercase() }
        val now = System.currentTimeMillis()
        val toInsert = mutableListOf<BlockedSiteEntity>()
        val toUpdate = mutableListOf<BlockedSiteEntity>()

        for (domain in domains) {
            val clean = normalizeDomain(domain)
            if (clean.isBlank()) continue
            val existing = existingByDomain[clean.lowercase()]
            if (enable) {
                if (existing == null) {
                    toInsert.add(
                        BlockedSiteEntity(
                            domain = clean,
                            category = category,
                            enabled = true,
                            includeSubdomains = true
                        )
                    )
                } else if (!existing.enabled) {
                    toUpdate.add(existing.copy(enabled = true))
                }
            } else if (existing != null && existing.enabled && !existing.forceLocked && existing.hardBlockUntilMs <= now) {
                toUpdate.add(existing.copy(enabled = false))
            }
        }

        if (toInsert.isNotEmpty()) dao.insertAllSites(toInsert)
        if (toUpdate.isNotEmpty()) dao.updateAllSites(toUpdate)

        if (keywordsToAdd.isNotEmpty()) {
            if (enable) {
                val kwToInsert = keywordsToAdd
                    .map { it.trim().lowercase() }
                    .filter { it.length >= 2 }
                    .map { BlockedKeywordEntity(keyword = it, enabled = true) }
                if (kwToInsert.isNotEmpty()) dao.insertAllKeywords(kwToInsert)
            } else {
                val enabledByKw = dao.getEnabledKeywords().associateBy { it.keyword.lowercase() }
                val kwToDisable = keywordsToAdd.mapNotNull { raw ->
                    val existingKw = enabledByKw[raw.trim().lowercase()]
                    if (existingKw != null && !existingKw.forceLocked) {
                        existingKw.copy(enabled = false)
                    } else null
                }
                if (kwToDisable.isNotEmpty()) dao.updateAllKeywords(kwToDisable)
            }
        }
    }

    suspend fun activateCategoryPackHardBlock(
        domains: List<String>,
        category: String,
        keywordsToAdd: List<String>,
        durationMinutes: Int
    ) {
        val now = System.currentTimeMillis()
        val until = now + durationMinutes.coerceAtLeast(1) * 60_000L
        val existingByDomain = dao.getAllSitesOnce().associateBy { it.domain.lowercase() }
        val toInsert = mutableListOf<BlockedSiteEntity>()
        val toUpdate = mutableListOf<BlockedSiteEntity>()

        for (domain in domains) {
            val clean = normalizeDomain(domain)
            if (clean.isBlank()) continue
            val existing = existingByDomain[clean.lowercase()]
            if (existing != null) {
                val effectiveUntil = maxOf(existing.hardBlockUntilMs, until)
                toUpdate.add(
                    existing.copy(
                        enabled = true,
                        forceLocked = true,
                        dailyLimitMinutes = 0,
                        usedMinutesToday = 0,
                        hardBlockUntilMs = effectiveUntil
                    )
                )
            } else {
                toInsert.add(
                    BlockedSiteEntity(
                        domain = clean,
                        category = category,
                        enabled = true,
                        includeSubdomains = true,
                        forceLocked = true,
                        hardBlockUntilMs = until
                    )
                )
            }
        }

        if (toInsert.isNotEmpty()) dao.insertAllSites(toInsert)
        if (toUpdate.isNotEmpty()) dao.updateAllSites(toUpdate)

        if (keywordsToAdd.isNotEmpty()) {
            val existingByKw = dao.getEnabledKeywords().associateBy { it.keyword.lowercase() }
            val kwToInsert = mutableListOf<BlockedKeywordEntity>()
            val kwToUpdate = mutableListOf<BlockedKeywordEntity>()
            for (kw in keywordsToAdd) {
                val cleanKw = kw.trim().lowercase()
                if (cleanKw.length < 2) continue
                val existingKw = existingByKw[cleanKw]
                if (existingKw != null) {
                    kwToUpdate.add(existingKw.copy(enabled = true, forceLocked = true))
                } else {
                    kwToInsert.add(BlockedKeywordEntity(keyword = cleanKw, enabled = true, forceLocked = true))
                }
            }
            if (kwToInsert.isNotEmpty()) dao.insertAllKeywords(kwToInsert)
            if (kwToUpdate.isNotEmpty()) dao.updateAllKeywords(kwToUpdate)
        }
    }

    suspend fun togglePackDomain(rawDomain: String, category: String) {
        val clean = normalizeDomain(rawDomain)
        if (clean.isBlank()) return
        val existing = dao.getAllSitesOnce().find { it.domain.equals(clean, ignoreCase = true) }
        val now = System.currentTimeMillis()
        if (existing != null) {
            if (existing.hardBlockUntilMs > now) return
            if (existing.forceLocked && existing.enabled) return
            dao.updateSite(existing.copy(enabled = !existing.enabled))
        } else {
            dao.insertSite(
                BlockedSiteEntity(
                    domain = clean,
                    category = category,
                    enabled = true,
                    includeSubdomains = true
                )
            )
        }
    }

    suspend fun addSchedule(
        name: String,
        startTime: String,
        endTime: String,
        daysCsv: String,
        categoriesCsv: String = "",
        customDomainsCsv: String = ""
    ) {
        if (name.isBlank() || daysCsv.isBlank()) return
        dao.insertSchedule(
            ScheduleRuleEntity(
                name = name.trim(),
                enabled = true,
                daysCsv = daysCsv,
                startTime = startTime.trim(),
                endTime = endTime.trim(),
                categoriesCsv = categoriesCsv,
                customDomainsCsv = customDomainsCsv
            )
        )
    }

    suspend fun updateSchedule(rule: ScheduleRuleEntity) {
        dao.updateSchedule(rule)
    }

    suspend fun toggleSchedule(rule: ScheduleRuleEntity) {
        dao.updateSchedule(rule.copy(enabled = !rule.enabled))
    }

    suspend fun removeSchedule(rule: ScheduleRuleEntity) {
        dao.deleteSchedule(rule)
    }

    suspend fun clearLogs() {
        dao.clearLogs()
    }

    suspend fun resetDailyUsageCounters() {
        dao.resetDailySiteUsage()
        dao.resetDailyAppUsage()
    }

    // Each running guard gets a live index. Room refreshes it only when app rules change.
    fun enabledApps(scope: CoroutineScope) = blockedApps
        .map { rows -> rows.filter { it.enabled }.associateBy { it.packageName.lowercase() } }
        .flowOn(Dispatchers.Default)
        .stateIn(scope, SharingStarted.Eagerly, emptyMap())

    private var lastUsage: UsageSample? = null

    suspend fun shouldBlockApp(context: Context, app: BlockedAppEntity): Boolean {
        val now = System.currentTimeMillis()
        if (!app.enabled) return false
        if (app.dailyLimitMinutes <= 0 || app.hardBlockUntilMs > now ||
            EnginePrefs.isFocusSessionActive(context, now)
        ) return true

        val sample = lastUsage?.takeIf { it.canReuse(app.packageName, app.dailyLimitMinutes, now) }
            ?: UsageTracker.readUsage(context, app.packageName, now)?.also {
                if (it.minutes != app.usedMinutesToday) {
                    dao.updateAppUsageMinutes(app.packageName, it.minutes)
                }
                lastUsage = it
            }
        return (sample?.minutes ?: app.usedMinutesToday) >= app.dailyLimitMinutes
    }

    private suspend fun recordIntercept(write: suspend () -> Unit) {
        try {
            database.withTransaction { write() }
        } catch (_: android.database.sqlite.SQLiteException) {
            // A full disk must not bring down either blocking service.
            android.util.Log.w("SiteShield", "Unable to save block history")
        }
    }

    suspend fun recordAppIntercept(app: BlockedAppEntity) = recordIntercept {
        dao.incrementAppHitCount(app.packageName)
        dao.insertLog(
            DnsLogEntity(
                domain = app.packageName,
                blocked = true,
                matchedRule = app.name
            )
        )
    }

    /**
     * Checks whether a queried URL or hostname matches an active blocklist rule,
     * timed Hard Block lock, daily allowance cutoff, or URL keyword filter.
     */
    suspend fun findBlockingRule(context: Context, queriedUrlOrHost: String): BlockedSiteEntity? {
        val rawLower = queriedUrlOrHost.trim().lowercase()
        val host = normalizeDomain(rawLower)
        val hostNoWww = host.removePrefix("www.")
        val nowMs = System.currentTimeMillis()
        val scheduleOnlyMode = EnginePrefs.isScheduleOnlyMode(context)
        val focusSessionActive = EnginePrefs.isFocusSessionActive(context, nowMs)

        val activeSchedules = if (scheduleOnlyMode && !focusSessionActive) {
            dao.getEnabledSchedules().filter { isScheduleActiveNow(it) }
        } else emptyList()
        if (scheduleOnlyMode && !focusSessionActive && activeSchedules.isEmpty() && !dao.hasActiveSiteLock(nowMs)) {
            return null
        }

        // 1. Check URL / domain keywords first
        val enabledKeywords = dao.getEnabledKeywords()
        for (kw in enabledKeywords) {
            val needle = kw.keyword.trim().lowercase()
            if (needle.isNotBlank() && (rawLower.contains(needle) || host.contains(needle))) {
                return BlockedSiteEntity(
                    domain = "keyword:${kw.keyword}",
                    category = "Keyword",
                    forceLocked = kw.forceLocked
                )
            }
        }

        // 2. Check domain & subdomain rules with timed Hard Block & daily allowance enforcement
        for (site in candidatesFor(host)) {
            val rule = site.domain.lowercase().removePrefix("www.")
            val isExact = host == rule || hostNoWww == rule
            val isSubdomain = site.includeSubdomains && host.endsWith(".$rule")

            if (!isExact && !isSubdomain) continue
            val isHardBlocked = site.hardBlockUntilMs > nowMs
            if (scheduleOnlyMode && !isHardBlocked && !focusSessionActive) {
                val covered = activeSchedules.any { sched ->
                    val customDomains = sched.customDomainsCsv
                        .split(",")
                        .map { it.trim().lowercase() }
                        .filter { it.isNotBlank() }
                    if (customDomains.isNotEmpty()) {
                        customDomains.contains(site.domain.lowercase())
                    } else {
                        val cats = sched.categoriesCsv.split(",").filter { it.isNotBlank() }
                        cats.isEmpty() || cats.contains(site.category)
                    }
                }
                if (!covered) continue
            }

            if (!isHardBlocked && site.dailyLimitMinutes > 0 && site.usedMinutesToday < site.dailyLimitMinutes) {
                return null
            }
            return site
        }
        return null
    }

    private suspend fun candidatesFor(host: String): List<BlockedSiteEntity> {
        // Fall back for malformed or oversized address-bar input rather than exceed SQLite limits.
        if (host.isEmpty() || host.length > 253) return dao.getEnabledSites()
        return dao.enabledCandidates(domainCandidates(host))
    }

    suspend fun findSiteRuleForHost(hostNoWww: String): BlockedSiteEntity? {
        return candidatesFor(hostNoWww).firstOrNull { site ->
            val rule = site.domain.lowercase().removePrefix("www.")
            hostNoWww == rule || (site.includeSubdomains && hostNoWww.endsWith(".$rule"))
        }
    }

    suspend fun incrementSiteUsageMinutes(site: BlockedSiteEntity, minutesToAdd: Int): BlockedSiteEntity {
        val updatedMinutes = (site.usedMinutesToday + minutesToAdd).coerceAtLeast(0)
        dao.updateSiteUsageMinutes(site.domain, updatedMinutes)
        return site.copy(usedMinutesToday = updatedMinutes)
    }

    suspend fun recordQuery(domain: String, blocked: Boolean, matchedRule: String?) = recordIntercept {
        if (blocked && matchedRule != null) {
            if (matchedRule.startsWith("keyword:")) dao.incrementKeywordHitCount(matchedRule.removePrefix("keyword:"))
            else dao.incrementHitCount(matchedRule)
        }
        dao.insertLog(
            DnsLogEntity(
                domain = domain,
                blocked = blocked,
                matchedRule = matchedRule
            )
        )
    }

    private fun isScheduleActiveNow(rule: ScheduleRuleEntity): Boolean {
        val cal = Calendar.getInstance()
        val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sun..6=Sat
        val activeDays = rule.daysCsv.split(",").mapNotNull { it.toIntOrNull() }
        if (!activeDays.contains(dayOfWeek)) return false

        val nowMinutes = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        val startMinutes = parseMinutes(rule.startTime)
        val endMinutes = parseMinutes(rule.endTime)

        return if (startMinutes <= endMinutes) {
            nowMinutes in startMinutes..endMinutes
        } else {
            nowMinutes >= startMinutes || nowMinutes <= endMinutes
        }
    }

    private fun parseMinutes(hhmm: String): Int {
        val parts = hhmm.split(":")
        val h = parts.getOrNull(0)?.toIntOrNull() ?: 0
        val m = parts.getOrNull(1)?.toIntOrNull() ?: 0
        return h * 60 + m
    }
}
