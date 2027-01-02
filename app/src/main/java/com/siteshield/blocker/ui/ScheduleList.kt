package com.siteshield.blocker.ui

import com.siteshield.blocker.data.scheduleMinute

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.siteshield.blocker.data.ScheduleRuleEntity
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Composable
internal fun ScheduleList(
    rules: List<ScheduleRuleEntity>, only: Boolean, locked: Boolean,
    toggleMode: () -> Unit, add: () -> Unit, edit: (ScheduleRuleEntity) -> Unit,
    toggle: (ScheduleRuleEntity) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val now by localMinute()
    val minute = now.hour * 60 + now.minute
    val day = now.dayOfWeek.value % 7
    val windows = remember(rules, day) { scheduleWindows(rules, day) }
    val use24 = android.text.format.DateFormat.is24HourFormat(LocalContext.current)
    val format = DateTimeFormatter.ofPattern(if (use24) "HH:mm" else "h:mm a")
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().heightIn(min = 50.dp).padding(horizontal = 2.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text("Schedule", Modifier.weight(1f), fontSize = 24.sp, letterSpacing = (-.5).sp,
                color = colors.onSurface, fontWeight = FontWeight.Bold)
            Button(onClick = add, shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)) {
                Icon(LucideIcons.Plus, null, Modifier.size(17.dp))
                Spacer(Modifier.width(5.dp))
                Text("Add", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        LazyColumn(contentPadding = PaddingValues(top = 6.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item("mode") {
                ScheduleSurface {
                    Row(Modifier.fillMaxWidth().toggleable(only, enabled = !locked, role = Role.Switch,
                        onValueChange = { toggleMode() }).padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.EventAvailable, null, Modifier.size(24.dp), tint = colors.primary)
                        ScheduleSeparator()
                        Column(Modifier.weight(1f)) {
                            Text("Block only during schedules", fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp, lineHeight = 18.sp, letterSpacing = 0.sp)
                            Text(if (only) "Allow sites outside scheduled hours." else "Listed websites stay blocked 24/7.",
                                fontSize = 11.sp, lineHeight = 16.sp, color = colors.onSurfaceVariant, letterSpacing = 0.sp)
                        }
                        Switch(only, onCheckedChange = null, enabled = !locked)
                    }
                }
            }
            item("today") {
                ScheduleHeading("TODAY", now.format(DateTimeFormatter.ofPattern("EEE, MMM d")))
                Timeline(windows, day, minute, use24, format)
            }
            item("heading") { ScheduleHeading("MY SCHEDULES") }
            if (rules.isEmpty()) item("empty") {
                ScheduleSurface {
                    Text("Tap Add to create your first schedule.", Modifier.fillMaxWidth().padding(16.dp),
                        color = colors.onSurfaceVariant, fontSize = 14.sp)
                }
            }
            items(rules, key = { it.id }) { rule ->
                val active = windows.any { it.rule.id == rule.id && minute in it.minutes }
                ScheduleCard(rule, active, locked, format, { edit(rule) }, { toggle(rule) })
            }
        }
    }
}

@Composable
private fun ScheduleSurface(content: @Composable () -> Unit) {
    Surface(shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), content = content)
}

@Composable
private fun ScheduleSeparator() {
    VerticalDivider(Modifier.padding(horizontal = 10.dp).height(36.dp),
        color = MaterialTheme.colorScheme.outlineVariant)
}

@Composable
private fun ScheduleHeading(title: String, date: String? = null) {
    val colors = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().padding(start = 4.dp, end = 4.dp, top = 6.dp,
        bottom = if (date != null) 9.dp else 0.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f).semantics { heading() }, fontSize = 11.sp, lineHeight = 16.sp,
            letterSpacing = 1.sp, fontWeight = FontWeight.SemiBold, color = colors.onSurfaceVariant)
        if (date != null) Text(date, color = colors.primary, fontSize = 12.sp, lineHeight = 16.sp,
            fontWeight = FontWeight.SemiBold)
    }
}

private fun timeLabel(minute: Int, format: DateTimeFormatter) =
    LocalTime.of(minute / 60, minute % 60).format(format)

@Composable
private fun Timeline(windows: List<ScheduleWindow>, day: Int, minute: Int, use24: Boolean, format: DateTimeFormatter) {
    val mint = Color(0xFFCAFFF0)
    val ink = Color(0xFF103D48)
    val active = windows.filter { minute in it.minutes }
    val next = windows.firstOrNull { it.minutes.first > minute }
    val title = when (active.size) {
        0 -> next?.rule?.name ?: if (windows.isEmpty()) "No schedules today" else "Done for today"
        1 -> active.first().rule.name
        else -> "${active.size} schedules active"
    }
    val detail = when {
        active.size > 1 -> "Active now"
        active.size == 1 -> {
            val end = active.first().endMinute(day)
            if (end == 1440) "Until midnight" else "Ends at ${timeLabel(end, format)}"
        }
        next != null -> "Starts at ${timeLabel(next.minutes.first, format)}"
        else -> ""
    }
    Surface(shape = RoundedCornerShape(16.dp)) {
        ScenicHeader(Modifier.fillMaxWidth(), sceneAt(minute / 60)) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp)) {
                Column(Modifier.padding(end = 68.dp).heightIn(min = 42.dp),
                    verticalArrangement = Arrangement.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(8.dp).background(if (active.isEmpty()) mint else Color(0xFF47E8AE), CircleShape))
                        Spacer(Modifier.width(7.dp))
                        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp,
                            lineHeight = 22.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    if (detail.isNotEmpty()) Text(detail, Modifier.padding(start = 15.dp),
                        color = mint, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 18.sp)
                }
                Canvas(Modifier.fillMaxWidth().padding(top = 10.dp).height(34.dp)
                    .semantics { contentDescription = "Today's schedule, current time ${timeLabel(minute, format)}" }) {
                    val unit = size.width / 1440f
                    val y = 10.dp.toPx()
                    val height = 10.dp.toPx()
                    val curve = CornerRadius(height / 2)
                    drawRoundRect(Color.White.copy(alpha = .20f), Offset(0f, y), Size(size.width, height), curve)
                    for (window in windows.sortedBy { minute in it.minutes }) {
                        val range = window.minutes
                        val tint = if (minute in range) Color(0xFF55F1C5) else mint.copy(alpha = .73f)
                        drawRoundRect(tint, Offset(range.first * unit, y),
                            Size((range.last - range.first + 1) * unit, height), curve)
                    }
                    repeat(4) {
                        val x = size.width * it / 4 + 1.dp.toPx()
                        drawLine(Color.White.copy(alpha = .90f), Offset(x, y + height + 6.dp.toPx()),
                            Offset(x, y + height + 11.dp.toPx()), 1.dp.toPx())
                    }
                    val radius = 4.dp.toPx()
                    val x = (minute * unit).coerceIn(radius, size.width - radius)
                    drawLine(ink, Offset(x, y), Offset(x, y + height), 2.dp.toPx())
                    drawCircle(Color.White, radius, Offset(x, radius))
                }
                Row(Modifier.fillMaxWidth()) {
                    val ticks = if (use24) listOf("00:00", "06:00", "12:00", "18:00")
                        else listOf("12 AM", "6 AM", "12 PM", "6 PM")
                    ticks.forEach { Text(it, Modifier.weight(1f), fontSize = 10.sp, lineHeight = 14.sp,
                        color = Color.White.copy(alpha = .90f)) }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ScheduleCard(rule: ScheduleRuleEntity, active: Boolean, locked: Boolean,
    format: DateTimeFormatter, edit: () -> Unit, toggle: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val start = scheduleMinute(rule.startTime)
    val end = scheduleMinute(rule.endTime)
    val icon = when {
        start == null || end == null -> LucideIcons.Clock
        start > end || start >= 1080 -> LucideIcons.Moon
        start < 540 -> Icons.Outlined.WbSunny
        else -> Icons.Outlined.WorkOutline
    }
    ScheduleSurface {
        Row(Modifier.fillMaxWidth().clickable(enabled = !locked, onClickLabel = "Edit schedule", onClick = edit)
            .padding(horizontal = 12.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(38.dp).background(if (rule.enabled) colors.primaryContainer else colors.surfaceVariant,
                RoundedCornerShape(11.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, Modifier.size(21.dp), tint = if (rule.enabled) colors.primary else colors.onSurfaceVariant)
            }
            ScheduleSeparator()
            Column(Modifier.weight(1f).padding(end = 4.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(rule.name, fontSize = 14.sp, lineHeight = 19.sp, letterSpacing = 0.sp,
                        fontWeight = FontWeight.SemiBold)
                    if (active) Text("Active now", Modifier.background(colors.primaryContainer, CircleShape)
                        .padding(horizontal = 6.dp, vertical = 2.dp), color = colors.onPrimaryContainer,
                        fontWeight = FontWeight.SemiBold, fontSize = 10.sp, lineHeight = 14.sp, letterSpacing = 0.sp)
                }
                Text(if (start != null && end != null) "${timeLabel(start, format)} – ${timeLabel(end, format)}"
                    else "Check schedule times", fontSize = 13.sp, lineHeight = 17.sp,
                    fontWeight = FontWeight.Medium, color = colors.onSurfaceVariant)
                Text(rule.summary(), fontSize = 12.sp, lineHeight = 16.sp,
                    color = colors.onSurfaceVariant, letterSpacing = 0.sp)
            }
            Switch(rule.enabled, onCheckedChange = { toggle() }, enabled = !locked || !rule.enabled,
                modifier = Modifier.semantics { contentDescription = rule.name })
        }
    }
}
