package com.siteshield.blocker.ui

internal enum class BlockedItemKind(val wireValue: String) {
    WEBSITE("website"),
    KEYWORD("keyword"),
    APP("app"),
    FORCE_MODE("force_mode");

    companion object {
        fun fromWireValue(value: String?, isForceTamper: Boolean): BlockedItemKind =
            if (isForceTamper) FORCE_MODE else entries.firstOrNull { it.wireValue == value } ?: WEBSITE
    }
}

internal data class BlockedScreenCopy(
    val description: String,
    val status: String
)

internal fun isPermanentlyForceBlocked(
    forceLocked: Boolean,
    hardBlockUntilMs: Long,
    nowMs: Long
): Boolean = forceLocked && hardBlockUntilMs <= nowMs

internal fun blockedScreenCopy(
    kind: BlockedItemKind,
    permanentlyBlocked: Boolean,
    temporarilyBlocked: Boolean
): BlockedScreenCopy {
    val description = when {
        permanentlyBlocked -> when (kind) {
            BlockedItemKind.KEYWORD -> "This page is permanently blocked by a forced focus rule."
            BlockedItemKind.APP -> "This app is permanently blocked by a forced focus rule."
            BlockedItemKind.WEBSITE -> "This website is permanently blocked by a forced focus rule."
            BlockedItemKind.FORCE_MODE -> "SiteShield protection cannot be bypassed."
        }
        else -> when (kind) {
            BlockedItemKind.KEYWORD -> "This page matches a keyword blocked by your focus rules."
            BlockedItemKind.APP -> "This app is blocked according to your focus rules."
            BlockedItemKind.WEBSITE -> "This website is blocked according to your focus rules."
            BlockedItemKind.FORCE_MODE -> "SiteShield is protected while Force Mode is active."
        }
    }
    val status = when {
        permanentlyBlocked -> "Permanently blocked"
        temporarilyBlocked -> "Temporarily blocked"
        else -> "Blocked by focus rules"
    }
    return BlockedScreenCopy(description, status)
}

// A focus session or another rule's uninstall lock is not this item's deadline.
internal fun blockDeadline(
    kind: BlockedItemKind,
    permanent: Boolean,
    itemUntil: Long,
    protectionUntil: Long,
    now: Long
): Long {
    if (permanent) return 0L
    val end = if (kind == BlockedItemKind.FORCE_MODE) protectionUntil else itemUntil
    return if (end > now) end else 0L
}
