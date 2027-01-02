package com.siteshield.blocker.ui

import com.siteshield.blocker.data.ScheduleRuleEntity
import org.junit.Assert.*
import org.junit.Test

class ScheduleTimelineTest {
    private val work = ScheduleRuleEntity(id = 1, name = "Work", daysCsv = "1,2,3,4,5",
        startTime = "09:00", endTime = "17:30", categoriesCsv = "News,Shopping")

    @Test fun weekdayAndInclusiveEnd() {
        assertTrue(scheduleWindows(listOf(work), 0).isEmpty())
        assertEquals(540..1050, scheduleWindows(listOf(work), 4).single().minutes)
        assertEquals("Weekdays · 2 categories", work.summary())
    }

    @Test fun nightSplitsAcrossDayEdges() {
        val night = work.copy(startTime = "22:30", endTime = "07:00", daysCsv = "0,6")
        assertEquals(listOf(1350..1439), scheduleWindows(listOf(night), 6).map { it.minutes })
        assertEquals(listOf(0..420, 1350..1439), scheduleWindows(listOf(night), 0).map { it.minutes })
        assertEquals(0..420, scheduleWindows(listOf(night), 1).single().minutes)
        assertTrue(scheduleWindows(listOf(night), 2).isEmpty())
        assertEquals(420, scheduleWindows(listOf(night), 6).last().endMinute(6))
        assertEquals(420, scheduleWindows(listOf(night), 0).last().endMinute(0))
        assertEquals("Weekends · 1 website", night.copy(customDomainsCsv = "example.org").summary())
    }

    @Test fun disabledAndInvalidRulesDoNotDraw() {
        assertTrue(scheduleWindows(listOf(work.copy(enabled = false), work.copy(startTime = "25:00"),
            work.copy(endTime = "10:60")), 1).isEmpty())
    }

    @Test fun overlappingRulesRetainTheirIdentities() {
        val windows = scheduleWindows(listOf(work.copy(id = 2, startTime = "10:00"), work), 3)
        assertEquals(listOf(1L, 2L), windows.filter { 600 in it.minutes }.map { it.rule.id })
    }
}
