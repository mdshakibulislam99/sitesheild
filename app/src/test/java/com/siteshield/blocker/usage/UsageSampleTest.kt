package com.siteshield.blocker.usage

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UsageSampleTest {
    @Test fun samePackageReusesDailyStatsForUpToFiveSeconds() {
        val sample = UsageSample("example", 100, 61_010, 100_000)
        assertEquals(1, sample.minutes)
        assertTrue(sample.canReuse("example", 3, 5_099))
        assertFalse(sample.canReuse("example", 3, 5_100))
        assertFalse(sample.canReuse("other", 3, 101))
        assertFalse(sample.canReuse("example", 3, 99))
    }

    @Test fun nearLimitRefreshesAtFirstPossibleCutoff() {
        val sample = UsageSample("example", 100, 59_600, 100_000)
        assertTrue(sample.canReuse("example", 1, 499))
        assertFalse(sample.canReuse("example", 1, 500))
        assertTrue(sample.canReuse("example", 2, 500))
    }

    @Test fun midnightInvalidatesEvenAnExceededLimit() {
        val sample = UsageSample("example", 100, 130_000, 800)
        assertTrue(sample.canReuse("example", 1, 799))
        assertFalse(sample.canReuse("example", 1, 800))
    }

    @Test fun oneMinuteOfContinuousUseAt400msIntervals() {
        var sample: UsageSample? = null
        var reads = 0
        for (now in 0L..60_000L step 400L) {
            if (sample?.canReuse("example", 1, now) != true) {
                sample = UsageSample("example", now, now, 100_000L)
                reads++
            }
            assertEquals(now >= 60_000L, sample.minutes >= 1)
        }
        assertEquals(13, reads)
    }
}
