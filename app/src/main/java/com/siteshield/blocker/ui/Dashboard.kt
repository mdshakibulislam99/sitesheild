package com.siteshield.blocker.ui

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.siteshield.blocker.data.DnsLogEntity
import com.siteshield.blocker.data.StreakSnapshot
import java.text.DateFormat
import java.util.Date

internal data class ActiveLock(val label: String, val kind: String, val untilMs: Long)

@Composable
internal fun ShieldDashboardTab(
    accessibilityGuardActive: Boolean,
    usageGuardRunning: Boolean,
    overlayGranted: Boolean,
    forceModeActive: Boolean,
    forceRemainingText: State<String>,
    hardBlockAntiUninstallActive: Boolean,
    effectiveLockRemainingText: State<String>,
    activeHardBlocks: List<ActiveLock>,
    deviceAdminActive: Boolean,
    onRestoreProtection: () -> Unit,
    biometricLockEnabled: Boolean,
    activeSitesCount: Int,
    activeAppsCount: Int,
    activeKeywordsCount: Int,
    enabledSchedulesCount: Int,
    activeNowSchedulesCount: Int,
    viewModel: MainViewModel,
    streak: StreakSnapshot,
    logs: List<DnsLogEntity>,
    domainInput: String,
    onDomainInputChange: (String) -> Unit,
    onAddDomain: () -> Unit,
    onCheckInStreak: () -> Unit,
    onToggleUsageGuard: (Boolean) -> Unit,
    focusUntilMs: Long,
    onStartFocusSession: (Int) -> Unit,
    onEndFocusSession: () -> Unit,
    onOpenSetupWizard: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenForceMode: () -> Unit,
    onNavigateTab: (Int) -> Unit
) {
    val locked = forceModeActive || hardBlockAntiUninstallActive
    val needsOverlay = (usageGuardRunning || accessibilityGuardActive) && !overlayGranted
    val appReady = (usageGuardRunning || accessibilityGuardActive) && overlayGranted
    val colors = MaterialTheme.colorScheme
    val card = RoundedCornerShape(20.dp)
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp)
    ) {
        item("overview") {
            Surface(shape = card) {
                Column {
                    ScenicHeader(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(start = 20.dp, top = 20.dp, bottom = 22.dp, end = 76.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(8.dp).background(
                                    if (appReady || accessibilityGuardActive) Color(0xFF7BE4BA) else Color(0xFFFFD998),
                                    CircleShape
                                ))
                                Spacer(Modifier.width(8.dp))
                                Text("PROTECTION", color = Color(0xFFCCECE6), letterSpacing = 1.5.sp,
                                    fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Text(when {
                                appReady && accessibilityGuardActive -> "Protected"
                                appReady || accessibilityGuardActive -> "Partially protected"
                                deviceAdminActive -> "Uninstall guard on"
                                usageGuardRunning -> "Finish setup"
                                else -> "Paused"
                            }, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 34.sp)
                            Text(when {
                                needsOverlay -> "Allow the block screen to appear."
                                appReady && accessibilityGuardActive -> "App and website blocking is on."
                                appReady -> "Website blocking is off."
                                accessibilityGuardActive -> "App blocker is off."
                                else -> "Choose a blocker below to begin."
                            }, color = Color(0xFFE0F4EE), fontSize = 14.sp, lineHeight = 20.sp)
                        }
                    }
                    Column(Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                        DashboardRow(Icons.Outlined.Smartphone, "App blocker",
                            when {
                                needsOverlay -> "Allow display over other apps"
                                accessibilityGuardActive -> "$activeAppsCount apps selected · Silent mode"
                                else -> "$activeAppsCount apps selected"
                            },
                            onClick = if (needsOverlay) onOpenOverlaySettings else null,
                            modifier = when {
                                needsOverlay -> Modifier
                                accessibilityGuardActive -> Modifier
                                else -> Modifier.toggleable(
                                    value = usageGuardRunning, enabled = !locked || !usageGuardRunning,
                                    role = Role.Switch, onValueChange = onToggleUsageGuard
                                )
                            }
                        ) {
                            if (needsOverlay) {
                                Icon(Icons.Outlined.ChevronRight, null)
                            } else if (accessibilityGuardActive) {
                                Text("On", color = colors.primary, fontWeight = FontWeight.SemiBold)
                            } else {
                                Switch(checked = usageGuardRunning, onCheckedChange = null,
                                    enabled = !locked || !usageGuardRunning)
                            }
                        }
                        HorizontalDivider(color = colors.surfaceVariant)
                        DashboardRow(Icons.Outlined.Language, "Browser blocker",
                            "$activeSitesCount sites · $activeKeywordsCount filters", onOpenAccessibilitySettings) {
                            Text(if (accessibilityGuardActive) "On" else "Set up",
                                color = colors.primary, fontWeight = FontWeight.SemiBold)
                            Icon(Icons.Outlined.ChevronRight, null, tint = colors.primary, modifier = Modifier.size(20.dp))
                        }
                        HorizontalDivider(color = colors.surfaceVariant)
                        DashboardRow(Icons.Outlined.Lock, "Hard Mode",
                            when {
                                locked && !deviceAdminActive -> "Active · Protection disabled"
                                locked -> "Active · Uninstall protected"
                                else -> "Off"
                            },
                            if (locked && !deviceAdminActive) onRestoreProtection else onOpenForceMode) {
                            Text(when {
                                locked && !deviceAdminActive -> "Restore"
                                locked -> effectiveLockRemainingText.value
                                else -> "Turn on"
                            }, color = if (locked) colors.error else colors.primary, fontWeight = FontWeight.SemiBold)
                            Icon(Icons.Outlined.ChevronRight, null, Modifier.size(20.dp), tint = colors.primary)
                        }
                    }
                }
            }
        }
        item("today") { TodayStats(viewModel, focusUntilMs) }
        item("focus") {
            FocusCard(focusUntilMs, forceModeActive, appReady || accessibilityGuardActive,
                onStartFocusSession, onEndFocusSession, onOpenSetupWizard)
        }
        item("progress") {
            Surface(shape = card) {
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                    DashboardRow(Icons.Outlined.LocalFireDepartment, "${streak.currentDays}-day streak",
                        "Best ${streak.bestDays} · Goal ${streak.goalDays} days", null) {
                        if (streak.checkedInToday) {
                            Icon(Icons.Outlined.CheckCircle, "Checked in today", tint = colors.primary)
                        } else {
                            FilledTonalButton(onClick = onCheckInStreak, contentPadding = PaddingValues(horizontal = 16.dp)) {
                                Text("Check in")
                            }
                        }
                    }
                }
            }
        }
        item("activity") {
            Surface(shape = card) {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Recent activity", fontWeight = FontWeight.Bold)
                    if (logs.isEmpty()) Text("No blocked attempts yet.", color = colors.onSurfaceVariant)
                    val format = remember { DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT) }
                    logs.forEach { entry ->
                        Row {
                            Text(entry.domain, modifier = Modifier.weight(1f), fontSize = 14.sp,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(format.format(Date(entry.timestamp)), fontSize = 13.sp, color = colors.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DashboardRow(
    icon: ImageVector, title: String, detail: String, onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    trailing: @Composable RowScope.() -> Unit = {
        Icon(Icons.Outlined.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
) {
    val colors = MaterialTheme.colorScheme
    Row(modifier.fillMaxWidth().then(if (onClick == null) Modifier else Modifier.clickable(onClick = onClick))
        .heightIn(min = 64.dp).padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = colors.primary, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f).padding(end = 6.dp)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp)
            Text(detail, fontSize = 13.sp, lineHeight = 18.sp, color = colors.onSurfaceVariant)
        }
        trailing()
    }
}

@Composable
private fun FocusCard(
    until: Long, forceModeActive: Boolean, hasGuard: Boolean,
    onStart: (Int) -> Unit, onEnd: () -> Unit, onSetup: () -> Unit
) {
    val now by clockUntil(until)
    val active = until > now
    val colors = MaterialTheme.colorScheme
    Surface(shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Timer, null, tint = colors.primary)
                Spacer(Modifier.width(10.dp))
                Text(if (active) "Focus session" else "Start a focus session", fontSize = 18.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f))
                if (active && !forceModeActive) TextButton(onClick = onEnd) { Text("End session") }
            }
            if (active) {
                Text(formatDurationMs(until - now), fontSize = 30.sp, color = colors.primary,
                    fontWeight = FontWeight.Bold)
                if (!hasGuard) TextButton(onClick = onSetup) { Text("Set up blocking") }
            } else {
                if (!hasGuard) TextButton(onClick = onSetup) { Text("Set up blocking first") }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(25, 45, 60, 120).forEach { minutes ->
                        Button(
                            colors = if (minutes == 25) ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors(),
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp).semantics {
                                contentDescription = "Start $minutes minutes of focus"
                            },
                            onClick = { if (hasGuard) onStart(minutes) else onSetup() }, shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) { Text(if (minutes < 60) "${minutes}m" else "${minutes / 60}h", fontSize = 15.sp,
                            fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }
}


@Composable
private fun TodayStats(model: MainViewModel, until: Long) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val now by remember {
        kotlinx.coroutines.flow.flow {
            while (true) {
                val time = System.currentTimeMillis()
                emit(time)
                kotlinx.coroutines.delay(60_000 - time % 60_000)
            }
        }
    }.collectAsStateWithLifecycle(initialValue = System.currentTimeMillis())
    val midnight = com.siteshield.blocker.data.dayStart(now)
    LaunchedEffect(midnight) { model.refreshStreak() }
    val blocked by remember(midnight) { model.blockedSince(midnight) }.collectAsStateWithLifecycle(0)
    val minutes = remember(now, until) {
        com.siteshield.blocker.data.EnginePrefs.focusedToday(context, System.currentTimeMillis()) / 60000L
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        listOf("Blocked today" to "$blocked", "Focus today" to "$minutes min").forEachIndexed { index, (title, value) ->
            Surface(Modifier.weight(1f), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(if (index == 0) Icons.Outlined.Shield else Icons.Outlined.Schedule, null,
                            Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
                        Text(title, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text(value, fontSize = 24.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
