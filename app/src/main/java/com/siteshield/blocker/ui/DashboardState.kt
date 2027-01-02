package com.siteshield.blocker.ui

import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.DnsLogEntity

internal enum class ProtectionStatus(val label: String) {
    Protected("PROTECTED"),
    Partial("PARTIALLY PROTECTED"),
    Paused("PAUSED")
}

internal fun protectionStatus(appReady: Boolean, browserReady: Boolean) = when {
    appReady && browserReady -> ProtectionStatus.Protected
    appReady || browserReady -> ProtectionStatus.Partial
    else -> ProtectionStatus.Paused
}

internal fun individualBlockedSites(sites: List<BlockedSiteEntity>): List<BlockedSiteEntity> =
    sites.filterNot { it.category.equals("Adult", ignoreCase = true) }

// Round up so an active session never shows 00:00:00 in its last second.
internal fun focusCountdown(remainingMs: Long): String =
    formatDurationMs(remainingMs.coerceAtLeast(0L) + 999L)

internal data class RecentBlock(val title: String, val category: String, val timestamp: Long)

internal fun DnsLogEntity.asRecentBlock(
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>
): RecentBlock {
    // App intercepts store the package in domain. For subdomains, matchedRule is the parent rule.
    val app = apps.firstOrNull { it.packageName == domain }
    if (app != null) return RecentBlock(app.name, app.category, timestamp)
    val category = when {
        matchedRule?.startsWith("keyword:") == true -> "Keyword"
        matchedRule?.startsWith("Page category · ") == true -> matchedRule.removePrefix("Page category · ")
        else -> sites.firstOrNull { it.domain == (matchedRule ?: domain) }?.category ?: "Blocked"
    }
    return RecentBlock(domain, category, timestamp)
}

internal data class ActiveLock(val label: String, val kind: String, val untilMs: Long)

internal fun timedHardBlocks(
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>
): List<ActiveLock> = buildList {
    sites.forEach {
        if (it.hardBlockUntilMs > 0) add(ActiveLock(it.domain, "Website", it.hardBlockUntilMs))
    }
    apps.forEach {
        if (it.hardBlockUntilMs > 0) add(ActiveLock(it.name, "App", it.hardBlockUntilMs))
    }
}.sortedBy { it.untilMs }

internal fun List<ActiveLock>.activeAt(nowMs: Long) = dropWhile { it.untilMs <= nowMs }
