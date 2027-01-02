package com.siteshield.blocker.ui

import com.siteshield.blocker.data.ScheduleRuleEntity

import com.siteshield.blocker.data.days
import com.siteshield.blocker.data.scheduleMinute
import com.siteshield.blocker.data.windowsOn

internal data class ScheduleWindow(val rule: ScheduleRuleEntity, val minutes: IntRange)

internal fun scheduleWindows(rules: List<ScheduleRuleEntity>, day: Int): List<ScheduleWindow> =
    rules.flatMap { rule -> rule.windowsOn(day).map { ScheduleWindow(rule, it) } }
        .sortedBy { it.minutes.first }

internal fun ScheduleRuleEntity.summary(): String {
    val days = days()
    val repeat = when (days) {
        (0..6).toSet() -> "Every day"
        (1..5).toSet() -> "Weekdays"
        setOf(0, 6) -> "Weekends"
        else -> days.joinToString(", ") { listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")[it] }
    }
    val sites = customDomainsCsv.split(',').count { it.isNotBlank() }
    val categories = categoriesCsv.split(',').count { it.isNotBlank() }
    val scope = when {
        sites == 1 -> "1 website"
        sites > 1 -> "$sites websites"
        categories == 1 -> "1 category"
        categories > 1 -> "$categories categories"
        else -> "All websites"
    }
    return "$repeat · $scope"
}

// Today's drawing ends at midnight, but the same rule can continue tomorrow.
internal fun ScheduleWindow.endMinute(day: Int): Int {
    if (minutes.last != 1439) return minutes.last
    val end = scheduleMinute(rule.endTime) ?: return minutes.last
    if (end >= minutes.first) return minutes.last
    return if (day in rule.days()) end else 1440
}
