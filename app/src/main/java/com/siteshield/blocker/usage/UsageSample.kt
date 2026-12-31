package com.siteshield.blocker.usage

/** Reuse a daily usage sample briefly, but always recheck at the earliest possible cutoff. */
internal data class UsageSample(
    val packageName: String,
    val takenAtMs: Long,
    val usedMs: Long,
    val nextMidnightMs: Long
) {
    val minutes: Int get() = (usedMs / 60_000L).toInt()

    fun canReuse(pkg: String, limitMinutes: Int, nowMs: Long): Boolean {
        if (pkg != packageName || nowMs < takenAtMs || nowMs >= nextMidnightMs) return false
        val remaining = limitMinutes * 60_000L - usedMs
        return nowMs - takenAtMs < if (remaining > 0) minOf(remaining, 5_000L) else 5_000L
    }
}
