package com.siteshield.blocker.usage

import com.siteshield.blocker.data.needsDailyReset
import org.junit.Assert.*
import org.junit.Test

class SiteUsageClockTest {
    @Test fun midnightAndDelayedWorker() {
        assertFalse(needsDailyReset(null, 100))
        assertTrue(needsDailyReset(100L, 101))
        assertFalse(needsDailyReset(101L, 101))
        val clock = SiteUsageClock()
        for (i in 0..5) assertEquals(0, clock.tick(1, 100, i * 10_000L))
        assertEquals(0, clock.tick(1, 101, 60_000))
        for (i in 7..11) assertEquals(0, clock.tick(1, 101, i * 10_000L))
        assertEquals(1, clock.tick(1, 101, 120_000))
    }

    @Test fun switchingRulesAndPausingPreservesFractionsWithoutChargingBackgroundTime() {
        val clock = SiteUsageClock()
        for (i in 0..3) assertEquals(0, clock.tick(5, 100, i * 10_000L))
        clock.pause()
        for (i in 10..13) assertEquals(0, clock.tick(6, 100, i * 10_000L))
        for (i in 14..16) assertEquals(0, clock.tick(5, 100, i * 10_000L))
        assertEquals(1, clock.tick(5, 100, 170_000))
    }
}
