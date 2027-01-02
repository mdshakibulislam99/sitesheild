package com.siteshield.blocker.data

internal fun scheduleMinute(value: String): Int? {
    val time = value.trim().split(':')
    if (time.size != 2) return null
    val hours = time[0].toIntOrNull()?.takeIf { it in 0..23 } ?: return null
    val minutes = time[1].toIntOrNull()?.takeIf { it in 0..59 } ?: return null
    return hours * 60 + minutes
}

internal fun ScheduleRuleEntity.days() = daysCsv.split(",")
    .mapNotNull { it.trim().toIntOrNull()?.takeIf { day -> day in 0..6 } }.toSortedSet()

// Weekdays name the start of a shift. Saturday night continues into Sunday.
internal fun ScheduleRuleEntity.windowsOn(day: Int): List<IntRange> {
    if (!enabled || day !in 0..6) return emptyList()
    val start = scheduleMinute(startTime) ?: return emptyList()
    val end = scheduleMinute(endTime) ?: return emptyList()
    val days = days()
    return buildList {
        if (start > end && (day + 6) % 7 in days) add(0..end)
        if (day in days) add(start..(if (start > end) 1439 else end))
    }
}
