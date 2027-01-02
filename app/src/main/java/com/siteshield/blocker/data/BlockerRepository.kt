package com.siteshield.blocker.data

import android.content.Context
import androidx.room.withTransaction
import com.siteshield.blocker.usage.UsageSample
import com.siteshield.blocker.usage.UsageTracker
import java.util.Calendar
import java.time.LocalDate
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

private val dayChange = Mutex()

@Volatile
private var cachedAdultAssetDomains: Set<String>? = null

private fun adultAssetDomains(context: Context): Set<String> {
    cachedAdultAssetDomains?.let { return it }
    val loaded = runCatching {
        context.assets.open("adult_domains.txt").bufferedReader().useLines { lines ->
            lines.map { it.trim().lowercase() }.filter { it.isNotEmpty() }.toHashSet()
        }
    }.getOrDefault(emptySet())
    cachedAdultAssetDomains = loaded
    return loaded
}

internal fun needsDailyReset(previous: Long?, today: Long) = previous != null && previous != today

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

internal fun pageCategoriesForVisit(
    host: String,
    selected: Set<String>,
    configured: List<BlockedSiteEntity>,
    schedules: List<ScheduleRuleEntity>?
): Set<String> {
    // A local miss can mean a paused rule, a daily allowance or a schedule exception.
    if (configured.any {
        val domain = it.domain.removePrefix("www.")
        host == domain || (it.includeSubdomains && host.endsWith(".$domain"))
    }) return emptySet()
    if (schedules == null) return selected
    return selected.filterTo(mutableSetOf()) { category ->
        schedules.any { rule ->
            rule.customDomainsCsv.isBlank() && (rule.categoriesCsv.isBlank() ||
                rule.categoriesCsv.split(',').any { it.trim() == category })
        }
    }
}

internal fun activeHardRule(host: String, candidates: List<BlockedSiteEntity>, now: Long) =
    candidates.filter { site ->
        val rule = site.domain.removePrefix("www.")
        site.enabled && site.hardBlockUntilMs > now &&
            (host.removePrefix("www.") == rule || (site.includeSubdomains && host.endsWith(".$rule")))
    }.maxByOrNull { it.hardBlockUntilMs }

internal fun keywordChecksActive(scheduleOnly: Boolean, focus: Boolean, active: List<ScheduleRuleEntity>) =
    !scheduleOnly || focus || active.isNotEmpty()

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
        val inserted = dao.insertSite(
            BlockedSiteEntity(
                domain = clean,
                category = category,
                enabled = true,
                includeSubdomains = includeSubdomains
            )
        )
        if (inserted == -1L) dao.enableIndividualSite(clean)
        return true
    }

    suspend fun toggleSite(site: BlockedSiteEntity) {
        if (site.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateSite(site.copy(enabled = !site.enabled, packOwner = null))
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
        dao.updateApp(app.copy(enabled = !app.enabled, packOwner = null))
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
        if (dao.insertKeyword(BlockedKeywordEntity(keyword = clean)) == -1L) {
            dao.enableIndividualKeyword(clean)
        }
    }

    suspend fun toggleKeyword(keyword: BlockedKeywordEntity) {
        if (keyword.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.updateKeyword(keyword.copy(enabled = !keyword.enabled, packOwner = null))
    }

    suspend fun removeKeyword(keyword: BlockedKeywordEntity) {
        if (keyword.hardBlockUntilMs > System.currentTimeMillis()) return
        dao.deleteKeyword(keyword)
    }

    internal suspend fun syncLegacyAdultPackIfNeeded(context: Context) {
        if (!EnginePrefs.isAdultPackEnabled(context) && dao.hasEnabledPackSite("Adult")) {
            EnginePrefs.setAdultPackEnabled(context, true)
        }
        // Warm up the 46k+ adult domain set off the main thread.
        adultAssetDomains(context)
    }

    internal suspend fun setAdultPack(
        context: Context,
        keywords: List<String>,
        enable: Boolean,
        hardMinutes: Int? = null
    ) {
        val now = System.currentTimeMillis()
        val until = hardMinutes?.let { now + it.coerceAtLeast(1) * 60_000L }
        val force = ForceModePrefs.isForceModeActive(context)
        if (!enable && (EnginePrefs.getAdultPackHardUntilMs(context) > now ||
                (force && EnginePrefs.isAdultPackForceLocked(context)))) {
            return
        }
        database.withTransaction {
            val allKeywords = dao.getAllKeywordsOnce()
            val byKeyword = allKeywords.associateBy { it.keyword }
            val changedKeywords = keywords.distinct().mapNotNull { word ->
                val old = byKeyword[word]
                if (old != null && old.enabled && old.packOwner != "Adult") return@mapNotNull null
                val next = when {
                    old != null && (old.hardBlockUntilMs > now || (force && old.forceLocked)) && !enable -> null
                    !enable -> old?.copy(enabled = false, packOwner = null)
                    until != null -> (old ?: BlockedKeywordEntity(keyword = word)).copy(
                        enabled = true, packOwner = "Adult",
                        hardBlockUntilMs = until, forceLocked = true
                    )
                    old == null -> BlockedKeywordEntity(keyword = word, enabled = true, packOwner = "Adult")
                    else -> old.copy(enabled = true, packOwner = "Adult")
                }
                next?.takeUnless { it == old }
            }
            dao.insertAllKeywords(changedKeywords.filter { it.id == 0L })
            dao.updateAllKeywords(changedKeywords.filter { it.id != 0L })

            // Clean up any legacy bulk Adult pack rows from blocked_sites so the Websites tab stays clean
            val legacyAdultSites = dao.getAllSitesOnce().filter {
                it.packOwner == "Adult" && it.hardBlockUntilMs <= now && !(force && it.forceLocked)
            }
            if (legacyAdultSites.isNotEmpty()) {
                dao.deleteSites(legacyAdultSites)
            }
        }
        EnginePrefs.setAdultPackEnabled(context, enable)
        if (until != null) {
            EnginePrefs.setAdultPackHardUntilMs(context, until)
            EnginePrefs.setAdultPackForceLocked(context, true)
            ForceModePrefs.registerHardBlockLockUntil(context, until)
        } else if (!enable) {
            EnginePrefs.setAdultPackForceLocked(context, false)
        }
    }

    internal suspend fun applyCategory(context: Context, selection: CategorySelection, minutes: Int?) {
        val now = System.currentTimeMillis()
        val until = minutes?.let { now + it.coerceIn(1, ForceModePrefs.MAX_LOCK_MINUTES) * 60_000L }
        val group = selection.category
        database.withTransaction {
            val sites = dao.getAllSitesOnce()
            val apps = dao.getAllAppsOnce()
            val keywords = dao.getAllKeywordsOnce()
            val force = ForceModePrefs.isForceModeActive(context)
            fun locked(owner: String?, deadline: Long, protected: Boolean) =
                owner == group && (deadline > now || (force && protected))
            check(sites.none { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) } &&
                apps.none { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) } &&
                keywords.none { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) })

            val changedSites = categoryChanges(sites, selection.domains, group,
                { it.domain }, { it.packOwner }, { it.enabled },
                { BlockedSiteEntity(domain = it, category = group) }) { row, on ->
                val next = row.copy(enabled = on, packOwner = group.takeIf { on })
                if (on && until != null) next.copy(hardBlockUntilMs = until, forceLocked = true,
                    dailyLimitMinutes = 0, usedMinutesToday = 0) else next
            }
            dao.insertAllSites(changedSites.filter { it.id == 0L })
            dao.updateAllSites(changedSites.filter { it.id != 0L })

            categoryChanges(apps, selection.apps.keys, group,
                { it.packageName }, { it.packOwner }, { it.enabled },
                { BlockedAppEntity(name = selection.apps.getValue(it), packageName = it, category = group) }
            ) { row, on ->
                val next = row.copy(enabled = on, packOwner = group.takeIf { on })
                if (on && until != null) next.copy(hardBlockUntilMs = until, forceLocked = true,
                    dailyLimitMinutes = 0, usedMinutesToday = 0) else next
            }.forEach { if (it.id == 0L) dao.insertApp(it) else dao.updateApp(it) }

            val changedKeywords = categoryChanges(keywords, selection.keywords, group,
                { it.keyword }, { it.packOwner }, { it.enabled },
                { BlockedKeywordEntity(keyword = it) }) { row, on ->
                row.copy(enabled = on, packOwner = group.takeIf { on },
                    hardBlockUntilMs = if (on && until != null) until else row.hardBlockUntilMs,
                    forceLocked = row.forceLocked || (on && until != null))
            }
            dao.insertAllKeywords(changedKeywords.filter { it.id == 0L })
            dao.updateAllKeywords(changedKeywords.filter { it.id != 0L })
        }
        if (until != null) ForceModePrefs.registerHardBlockLockUntil(context, until)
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

    // WorkManager may run hours late. A visit after midnight must reset first,
    // and the delayed worker must not erase usage recorded since then.
    suspend fun ensureUsageDay(context: Context): Long = dayChange.withLock {
        val today = LocalDate.now().toEpochDay()
        val prefs = context.getSharedPreferences("usage_day", Context.MODE_PRIVATE)
        val previous = prefs.getLong("day", Long.MIN_VALUE).takeUnless { it == Long.MIN_VALUE }
        if (needsDailyReset(previous, today)) resetDailyUsageCounters()
        if (previous != today) prefs.edit().putLong("day", today).apply()
        today
    }

    suspend fun resetDailyUsageCounters() = database.withTransaction {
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

        ensureUsageDay(context)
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
        // A lock only overrides scheduling on its own domain. Return the real
        // timed rule before a keyword can hide the countdown on the block screen.
        val candidates = candidatesFor(host)
        activeHardRule(host, candidates, nowMs)?.let { return it }
        val adultHardUntil = EnginePrefs.getAdultPackHardUntilMs(context)
        if (adultHardUntil > nowMs && hostNoWww.isNotEmpty() && hostNoWww.length <= 253) {
            val hostCandidates = domainCandidates(hostNoWww)
            val assetSet = adultAssetDomains(context)
            val matchedAsset = hostCandidates.firstOrNull { it in assetSet }
            if (matchedAsset != null) {
                return BlockedSiteEntity(
                    domain = matchedAsset,
                    category = "Adult",
                    packOwner = "Adult",
                    forceLocked = true,
                    hardBlockUntilMs = adultHardUntil
                )
            }
        }
        val checkKeywords = keywordChecksActive(scheduleOnlyMode, focusSessionActive, activeSchedules)

        val enabledKeywords = dao.getEnabledKeywords()
        for (kw in enabledKeywords) {
            if (!checkKeywords && kw.hardBlockUntilMs <= nowMs) continue
            val needle = kw.keyword.trim().lowercase()
            if (needle.isNotBlank() && (rawLower.contains(needle) || host.contains(needle))) {
                return BlockedSiteEntity(
                    domain = "keyword:${kw.keyword}",
                    category = "Keyword",
                    hardBlockUntilMs = kw.hardBlockUntilMs, forceLocked = kw.forceLocked
                )
            }
        }

        if (!checkKeywords) return null
        // 2. Check domain & subdomain rules with timed Hard Block & daily allowance enforcement
        for (site in candidates) {
            val rule = site.domain.lowercase().removePrefix("www.")
            val isExact = host == rule || hostNoWww == rule
            val isSubdomain = site.includeSubdomains && host.endsWith(".$rule")

            if (!isExact && !isSubdomain) continue
            if (scheduleOnlyMode && !focusSessionActive) {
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

            if (site.dailyLimitMinutes > 0 && site.usedMinutesToday < site.dailyLimitMinutes) {
                return null
            }
            return site
        }

        // 3. Check 46k+ verified Adult domains from asset when the Adult category is active
        val adultActive = EnginePrefs.isAdultPackEnabled(context) || dao.hasEnabledPackSite("Adult")
        if (hostNoWww.isNotEmpty() && hostNoWww.length <= 253 && adultActive) {
            val adultScheduleCovered = !scheduleOnlyMode || focusSessionActive || activeSchedules.any { sched ->
                val customDomains = sched.customDomainsCsv.split(",").map { it.trim().lowercase() }.filter { it.isNotBlank() }
                if (customDomains.isNotEmpty()) false
                else {
                    val cats = sched.categoriesCsv.split(",").filter { it.isNotBlank() }
                    cats.isEmpty() || cats.contains("Adult")
                }
            }
            if (adultScheduleCovered) {
                val hostCandidates = domainCandidates(hostNoWww)
                val disabledByRule = dao.configuredCandidates(hostCandidates).any { !it.enabled }
                if (!disabledByRule) {
                    val assetSet = adultAssetDomains(context)
                    val matchedAsset = hostCandidates.firstOrNull { it in assetSet }
                    if (matchedAsset != null) {
                        return BlockedSiteEntity(
                            domain = matchedAsset,
                            category = "Adult",
                            packOwner = "Adult",
                            hardBlockUntilMs = adultHardUntil
                        )
                    }
                }
            }
        }
        return null
    }

    suspend fun pageCategoriesForHost(context: Context, domain: String): Set<String> {
        val selected = EnginePrefs.pageCategories(context)
        val host = domain.removePrefix("www.")
        if (selected.isEmpty() || host.length !in 3..253) return emptySet()
        val schedules = if (EnginePrefs.isScheduleOnlyMode(context) &&
            !EnginePrefs.isFocusSessionActive(context, System.currentTimeMillis())) {
            dao.getEnabledSchedules().filter { isScheduleActiveNow(it) }
        } else null
        return pageCategoriesForVisit(host, selected, dao.configuredCandidates(domainCandidates(host)), schedules)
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
        val minute = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        return rule.windowsOn(dayOfWeek).any { minute in it }
    }
}
