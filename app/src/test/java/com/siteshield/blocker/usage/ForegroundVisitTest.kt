package com.siteshield.blocker.usage

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class ForegroundVisitTest {
    @Test fun slowOverlayAndReplayedEventsCountOncePerVisit() = runBlocking {
        val visit = ForegroundVisit()
        var count = 0
        visit.resumed("home", 100L)
        visit.resumed("clock", 200L)
        visit.recordOnce { count++ }
        visit.resumed("home", 100L)
        visit.resumed("clock", 200L)
        visit.resumed("clock", 300L)
        visit.recordOnce { count++ }
        assertEquals(1, count)
        visit.resumed("shield", 400L)
        visit.resumed("clock", 500L)
        visit.recordOnce { count++ }
        assertEquals(2, count)
    }
}
