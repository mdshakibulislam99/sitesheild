package com.siteshield.blocker.data

internal fun BlockedSiteEntity.canPause(now: Long, forceMode: Boolean) =
    enabled && hardBlockUntilMs <= now && !(forceMode && forceLocked)

internal data class PackChanges(
    val sites: List<BlockedSiteEntity>,
    val keywords: List<BlockedKeywordEntity>
)

// A force flag only protects an enabled rule while Force Mode is running.
// Expired timers retain their history but must not behave like permanent locks.
internal fun packChanges(
    domains: List<String>,
    category: String,
    keywords: List<String>,
    sitesByName: Map<String, BlockedSiteEntity>,
    keywordsByName: Map<String, BlockedKeywordEntity>,
    enable: Boolean,
    now: Long,
    forceMode: Boolean,
    hardUntil: Long? = null
): PackChanges {
    if (!enable && domains.isNotEmpty() && domains.all { (sitesByName[it]?.hardBlockUntilMs ?: 0L) > now }) {
        return PackChanges(emptyList(), emptyList())
    }
    val sites = domains.distinct().mapNotNull { domain ->
        val old = sitesByName[domain]
        val next = when {
            old != null && old.hardBlockUntilMs > now -> null
            !enable -> old?.takeIf { it.canPause(now, forceMode) }?.copy(enabled = false)
            hardUntil != null -> (old ?: BlockedSiteEntity(domain = domain, category = category)).copy(
                enabled = true, forceLocked = true, dailyLimitMinutes = 0,
                usedMinutesToday = 0, hardBlockUntilMs = hardUntil
            )
            old == null -> BlockedSiteEntity(domain = domain, category = category)
            else -> old.copy(enabled = true)
        }
        next?.takeUnless { it == old }
    }
    val filters = keywords.distinct().mapNotNull { name ->
        val old = keywordsByName[name]
        val next = when {
            !enable -> old?.takeIf { it.enabled && !(forceMode && it.forceLocked) }?.copy(enabled = false)
            old == null -> BlockedKeywordEntity(keyword = name, forceLocked = hardUntil != null)
            else -> old.copy(enabled = true, forceLocked = old.forceLocked || hardUntil != null)
        }
        next?.takeUnless { it == old }
    }
    return PackChanges(sites, filters)
}

internal data class PackState(
    val enabledDomains: Int,
    val enabledKeywords: Int,
    val lockedCount: Int,
    val total: Int,
    val hardUntil: Long
) {
    val enabled get() = enabledDomains + enabledKeywords
    val allOn get() = enabled == total
    val isOff get() = enabled == 0
    val canTurnOff get() = enabled > lockedCount && hardUntil == 0L
    val status get() = when {
        hardUntil > 0 -> "Locked"
        isOff -> "Off"
        allOn -> "On"
        else -> "$enabled of $total"
    }
}

internal fun packState(
    domains: List<String>,
    keywords: List<String>,
    sitesByName: Map<String, BlockedSiteEntity>,
    filtersByName: Map<String, BlockedKeywordEntity>,
    now: Long,
    forceMode: Boolean
): PackState {
    val sites = domains.mapNotNull { sitesByName[it.lowercase()] }.filter { it.enabled }
    val filters = keywords.mapNotNull { filtersByName[it.lowercase()] }.filter { it.enabled }
    val hardUntil = if (sites.size == domains.size) sites.minOfOrNull { it.hardBlockUntilMs } else null
    return PackState(
        sites.size, filters.size,
        sites.count { !it.canPause(now, forceMode) } + filters.count { forceMode && it.forceLocked },
        domains.size + keywords.size, hardUntil?.takeIf { it > now } ?: 0L
    )
}
