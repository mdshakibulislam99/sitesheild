package com.siteshield.blocker.usage

// Keep only configured rule IDs and unbilled fractions of a minute, never URLs.
internal class SiteUsageClock {
    private var day = Long.MIN_VALUE
    private var active: Long? = null
    private var lastTick = 0L
    private val remainder = mutableMapOf<Long, Long>()

    fun pause() { active = null }

    fun tick(ruleId: Long, today: Long, elapsed: Long): Int {
        if (day != today) {
            day = today
            remainder.clear()
            pause()
        }
        val delta = if (active == ruleId) (elapsed - lastTick).coerceIn(0, 15_000) else 0L
        lastTick = elapsed
        active = ruleId
        val total = remainder.getOrDefault(ruleId, 0L) + delta
        remainder[ruleId] = total % 60_000
        return (total / 60_000).toInt()
    }
}
