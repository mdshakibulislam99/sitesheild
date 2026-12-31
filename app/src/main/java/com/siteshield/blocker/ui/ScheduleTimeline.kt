package com.siteshield.blocker.ui

import com.siteshield.blocker.data.ScheduleRuleEntity

internal fun scheduleMinute(value: String): Int? {
    val time = value.trim().split(':')
    if (time.size != 2) return null
    val hours = time[0].toIntOrNull()?.takeIf { it in 0..23 } ?: return null
    val minutes = time[1].toIntOrNull()?.takeIf { it in 0..59 } ?: return null
    return hours * 60 + minutes
}

internal fun ScheduleRuleEntity.days() = daysCsv.split(",")
    .mapNotNull { it.trim().toIntOrNull()?.takeIf { day -> day in 0..6 } }.toSortedSet()

internal data class ScheduleWindow(val rule: ScheduleRuleEntity, val minutes: IntRange)

// Match BlockerRepository: both portions of a midnight-spanning rule apply on
// each selected weekday, and the last minute is inclusive.
internal fun scheduleWindows(rules: List<ScheduleRuleEntity>, day: Int): List<ScheduleWindow> = buildList {
    for (rule in rules) {
        if (!rule.enabled || day !in rule.days()) continue
        val start = scheduleMinute(rule.startTime) ?: continue
        val end = scheduleMinute(rule.endTime) ?: continue
        if (start <= end) add(ScheduleWindow(rule, start..end))
        else {
            add(ScheduleWindow(rule, 0..end))
            add(ScheduleWindow(rule, start..1439))
        }
    }
}.sortedBy { it.minutes.first }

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
    return if ((day + 1) % 7 in rule.days()) end else 1440
}
