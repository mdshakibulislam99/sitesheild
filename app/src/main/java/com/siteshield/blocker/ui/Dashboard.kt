package com.siteshield.blocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.StreakSnapshot
import com.siteshield.blocker.data.dayStart
import java.text.DateFormat
import java.util.Date
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
internal fun DashboardTopBar(locked: Boolean, onHardMode: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    FlowRow(
        Modifier.fillMaxWidth().windowInsetsPadding(TopAppBarDefaults.windowInsets)
            .padding(horizontal = 14.dp).heightIn(min = 50.dp),
        verticalArrangement = Arrangement.Center,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("SiteShield", Modifier.align(Alignment.CenterVertically).padding(end = 8.dp), color = colors.onSurface,
            fontSize = 24.sp, lineHeight = 30.sp, letterSpacing = (-.5).sp, fontWeight = FontWeight.Bold)
        Surface(
            modifier = Modifier.align(Alignment.CenterVertically),
            onClick = onHardMode,
            shape = CircleShape,
            border = BorderStroke(1.dp, colors.outlineVariant),
            color = if (locked) colors.primaryContainer else colors.surface,
            contentColor = if (locked) colors.onPrimaryContainer else colors.onSurfaceVariant
        ) {
            Row(
                Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(LucideIcons.Lock, null, Modifier.size(16.dp))
                Text(if (locked) "Hard Mode · On" else "Hard Mode · Off",
                    fontSize = 12.sp, lineHeight = 18.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
internal fun ShieldDashboardTab(
    accessibilityGuardActive: Boolean,
    notificationsGranted: Boolean,
    usageGuardRunning: Boolean,
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    forceModeActive: Boolean,
    locked: Boolean,
    effectiveLockRemainingText: State<String>,
    deviceAdminActive: Boolean,
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>,
    activeKeywordsCount: Int,
    viewModel: MainViewModel,
    onToggleUsageGuard: (Boolean) -> Unit,
    focusUntilMs: Long,
    onStartFocusSession: (Int) -> Unit,
    onEndFocusSession: () -> Unit,
    onOpenSetupWizard: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenHardMode: () -> Unit
) {
    val canMonitorApps = accessibilityGuardActive || (usageGuardRunning && usageAccessGranted)
    val status = protectionStatus(canMonitorApps && overlayGranted, accessibilityGuardActive)
    val colors = MaterialTheme.colorScheme
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 6.dp, bottom = 20.dp)
    ) {
        item("focus") {
            Surface(shape = RoundedCornerShape(20.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
                Column {
                    FocusHeader(focusUntilMs, status, forceModeActive,
                        onStartFocusSession, onEndFocusSession, onOpenSetupWizard)
                    TodayStats(viewModel, focusUntilMs)
                }
            }
        }
        val missing = buildList {
            if (!accessibilityGuardActive) add("Browser Guard")
            if (!overlayGranted) add("Display over apps")
            if (!usageAccessGranted) add("Usage access")
            if (!notificationsGranted) add("Notifications")
        }
        if (missing.isNotEmpty()) {
            item("permission_recovery") {
                Surface(onClick = onOpenSetupWizard, shape = RoundedCornerShape(16.dp),
                    color = colors.secondaryContainer, modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Review permissions", fontWeight = FontWeight.SemiBold)
                            Text("Off · " + missing.joinToString(", "), style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(LucideIcons.ChevronRight, contentDescription = null)
                    }
                }
            }
        }
        item("guards") {
            DashboardSection("GUARDS") {
                val needsOverlay = canMonitorApps && !overlayGranted
                val needsUsage = !accessibilityGuardActive && !usageAccessGranted
                val canToggle = !locked || !usageGuardRunning
                val appCount = apps.count { it.enabled }
                val appLabel = if (appCount == 1) "1 app" else "$appCount apps"
                GuardRow(
                    icon = LucideIcons.Smartphone,
                    title = "App blocker",
                    detail = when {
                        needsOverlay -> "Allow display over other apps"
                        needsUsage -> "Allow usage access"
                        accessibilityGuardActive -> "Silent mode · $appLabel"
                        else -> appLabel
                    },
                    modifier = when {
                        needsOverlay -> Modifier.clickable(onClick = onOpenOverlaySettings)
                        needsUsage -> Modifier.clickable(onClick = onOpenSetupWizard)
                        accessibilityGuardActive -> Modifier
                        else -> Modifier.toggleable(value = usageGuardRunning, enabled = canToggle,
                            role = Role.Switch, onValueChange = onToggleUsageGuard)
                    }
                ) {
                    when {
                        needsOverlay || needsUsage -> GuardAction("Set up")
                        accessibilityGuardActive -> GuardAction("On", showArrow = false)
                        else -> Switch(checked = usageGuardRunning, onCheckedChange = null, enabled = canToggle)
                    }
                }
                SectionDivider()
                val context = LocalContext.current
                val adultActive = EnginePrefs.isAdultPackEnabled(context) ||
                    EnginePrefs.getAdultPackHardUntilMs(context) > System.currentTimeMillis() ||
                    sites.any { it.enabled && it.packOwner == "Adult" }
                val siteCount = sites.count { it.enabled } + if (adultActive) ADULT_ASSET_DOMAIN_COUNT else 0
                val formattedSites = java.text.NumberFormat.getIntegerInstance().format(siteCount)
                val siteLabel = if (siteCount == 1) "1 site" else "$formattedSites sites"
                val filterLabel = if (activeKeywordsCount == 1) "1 filter" else "$activeKeywordsCount filters"
                GuardRow(LucideIcons.Globe, "Browser blocker", "$siteLabel · $filterLabel",
                    Modifier.clickable(onClick = onOpenAccessibilitySettings)) {
                    GuardAction(if (accessibilityGuardActive) "On" else "Set up")
                }
                SectionDivider()
                GuardRow(
                    icon = LucideIcons.Lock,
                    title = "Hard Mode",
                    detail = when {
                        locked && !deviceAdminActive -> "Active · Protection disabled"
                        locked -> "Active · Uninstall protected"
                        else -> "No active hard blocks"
                    },
                    modifier = Modifier.clickable(onClick = onOpenHardMode),
                    tint = colors.onSurfaceVariant
                ) {
                    GuardAction(
                        if (locked) effectiveLockRemainingText.value else "View",
                        warning = locked && !deviceAdminActive
                    )
                }
            }
        }
        item("activity") {
            val logs by viewModel.logs.collectAsStateWithLifecycle()
            val blocks = remember(logs, sites, apps) { logs.map { it.asRecentBlock(sites, apps) } }
            DashboardSection("RECENT BLOCKS") {
                RecentBlocks(blocks)
            }
        }
    }
}

@Composable
private fun FocusHeader(
    until: Long, status: ProtectionStatus, forceModeActive: Boolean,
    onStart: (Int) -> Unit, onEnd: () -> Unit, onSetup: () -> Unit
) {
    var displayedUntil by remember(until) { mutableLongStateOf(until) }
    val now = key(displayedUntil) { clockUntil(displayedUntil) }
    val active by remember(now, displayedUntil) {
        derivedStateOf { displayedUntil > now.value }
    }
    val paused = status == ProtectionStatus.Paused
    ScenicHeader(Modifier.fillMaxWidth(), sceneAt(localMinute().value.hour)) {
        Column(Modifier.padding(horizontal = 17.dp, vertical = 10.dp)) {
            Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f).padding(top = 5.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val dot = if (status == ProtectionStatus.Protected) Color(0xFF47E8AE) else Color(0xFFFCD58C)
                        Box(Modifier.size(8.dp).background(dot, CircleShape))
                        Spacer(Modifier.width(6.dp))
                        Text(status.label, color = Color(0xFFCCFBF1), fontSize = 10.sp, lineHeight = 14.sp,
                            letterSpacing = 1.7.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(if (active) "Focus session active" else "Focus session",
                        color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp,
                        lineHeight = 23.sp, letterSpacing = .15.sp)
                }
                if (active && !forceModeActive) {
                    HeaderAction("End", "End focus session") {
                        displayedUntil = 0L
                        onEnd()
                    }
                } else if (paused) {
                    HeaderAction("Set up", "Set up blocking", onSetup)
                }
            }
            Spacer(Modifier.height(10.dp))
            Box(Modifier.fillMaxWidth().heightIn(min = 48.dp), contentAlignment = Alignment.CenterStart) {
                if (active) {
                    FocusTimer(displayedUntil, now)
                } else {
                    FocusPresets(
                        paused,
                        onStart = { minutes ->
                            displayedUntil = System.currentTimeMillis() + minutes * 60_000L
                            onStart(minutes)
                        },
                        onSetup = onSetup
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderAction(label: String, description: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick, shape = CircleShape,
        color = Color(0xCC123944), contentColor = Color.White,
        modifier = Modifier.offset(y = 4.dp).semantics { contentDescription = description }
    ) {
        Text(label, Modifier.padding(horizontal = 12.dp, vertical = 5.dp), fontSize = 12.sp,
            lineHeight = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun FocusTimer(until: Long, now: State<Long>) {
    Text(focusCountdown(until - now.value), color = Color.White,
        fontSize = 30.sp, lineHeight = 38.sp, fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
}

@Composable
private fun FocusPresets(paused: Boolean, onStart: (Int) -> Unit, onSetup: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        for (minutes in listOf(25, 45, 60, 120)) {
            val primary = minutes == 25
            Surface(
                modifier = Modifier.weight(1f).semantics {
                    contentDescription = if (paused) "Set up blocking for $minutes minutes of focus"
                        else "Start $minutes minutes of focus"
                },
                onClick = { if (paused) onSetup() else onStart(minutes) },
                shape = RoundedCornerShape(12.dp),
                color = if (primary) Color.White else Color.White.copy(alpha = .18f),
                contentColor = if (primary) Color(0xFF0F766E) else Color.White
            ) {
                Text(if (minutes < 60) "${minutes}m" else "${minutes / 60}h",
                    Modifier.fillMaxWidth().padding(vertical = 8.dp), textAlign = TextAlign.Center,
                    fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun TodayStats(model: MainViewModel, until: Long) {
    val context = LocalContext.current
    // Update when a focused minute completes, at expiry, or at the next wall-clock minute.
    val now by remember(context, until) {
        flow {
            while (true) {
                val time = System.currentTimeMillis()
                emit(time)
                val nextMinute = 60_000L - time % 60_000L
                val wait = if (until > time) {
                    val focused = EnginePrefs.focusedToday(context, time)
                    minOf(nextMinute, 60_000L - focused % 60_000L, until - time)
                } else nextMinute
                delay(wait)
            }
        }
    }.collectAsStateWithLifecycle(initialValue = System.currentTimeMillis())
    val midnight = dayStart(now)
    LaunchedEffect(midnight) { model.refreshStreak() }
    val blocked by remember(model, midnight) { model.blockedSince(midnight) }.collectAsStateWithLifecycle(0)
    val minutes = remember(now, until) { EnginePrefs.focusedToday(context, now) / 60_000L }
    val streak by model.streak.collectAsStateWithLifecycle()
    val colors = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(vertical = 10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Stat("$blocked", "Blocked today", Modifier.weight(1f))
        VerticalDivider(Modifier.padding(vertical = 2.dp), color = colors.outlineVariant)
        Stat("${minutes}m", "Focused", Modifier.weight(1f))
        VerticalDivider(Modifier.padding(vertical = 2.dp), color = colors.outlineVariant)
        val checkIn = if (streak.checkedInToday) Modifier else Modifier.clickable(
            role = Role.Button, onClickLabel = "Check in", onClick = model::checkInRecoveryStreak
        )
        Stat("${streak.currentDays}d", "Streak", Modifier.weight(1f).then(checkIn), streak)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Stat(value: String, label: String, modifier: Modifier, streak: StreakSnapshot? = null) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier.heightIn(min = 49.dp).padding(horizontal = 3.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp, Alignment.CenterVertically)
    ) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)) {
            Text(value, Modifier.align(Alignment.CenterVertically), fontSize = 18.sp, lineHeight = 24.sp,
                fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
            if (streak != null) {
                Box(Modifier.align(Alignment.CenterVertically).background(colors.primaryContainer, CircleShape)
                    .padding(horizontal = 8.dp, vertical = 3.dp)) {
                    if (streak.checkedInToday) {
                        Icon(LucideIcons.Check, "Checked in today", Modifier.size(14.dp), tint = colors.onPrimaryContainer)
                    } else {
                        Text("Check in", color = colors.onPrimaryContainer, fontSize = 10.sp, lineHeight = 14.sp,
                            fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
        Text(label, fontSize = 11.sp, lineHeight = 15.sp, color = colors.onSurfaceVariant, textAlign = TextAlign.Center)
    }
}

@Composable
private fun DashboardSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    val colors = MaterialTheme.colorScheme
    Text(title, Modifier.padding(start = 4.dp, top = 16.dp, bottom = 7.dp).semantics { heading() },
        color = colors.onSurfaceVariant, fontSize = 11.sp, lineHeight = 16.sp,
        fontWeight = FontWeight.SemiBold, letterSpacing = 1.sp)
    Surface(shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
        Column(Modifier.fillMaxWidth(), content = content)
    }
}

@Composable
private fun SectionDivider() {
    HorizontalDivider(Modifier.padding(horizontal = 17.dp), color = MaterialTheme.colorScheme.outlineVariant)
}

@Composable
private fun GuardRow(
    icon: ImageVector, title: String, detail: String, modifier: Modifier,
    tint: Color = MaterialTheme.colorScheme.primary,
    trailing: @Composable RowScope.() -> Unit
) {
    Row(modifier.fillMaxWidth().heightIn(min = 60.dp).padding(horizontal = 17.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, Modifier.size(18.dp), tint = tint)
        Spacer(Modifier.width(12.dp))
        RowLabels(title, detail)
        trailing()
    }
}

@Composable
private fun RowScope.RowLabels(title: String, detail: String) {
    Column(Modifier.weight(1f).padding(end = 8.dp), verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp,
            letterSpacing = .15.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
        Text(detail, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = .25.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun GuardAction(label: String, showArrow: Boolean = true, warning: Boolean = false) {
    val colors = MaterialTheme.colorScheme
    val tint = if (warning) colors.error else colors.primary
    Text(label, color = tint, fontSize = 12.sp, lineHeight = 18.sp, fontWeight = FontWeight.SemiBold)
    if (showArrow) {
        Spacer(Modifier.width(4.dp))
        Icon(LucideIcons.ChevronRight, null, Modifier.size(16.dp), tint = tint)
    }
}

@Composable
private fun RecentBlocks(blocks: List<RecentBlock>) {
    val colors = MaterialTheme.colorScheme
    if (blocks.isEmpty()) {
        Text("No blocked attempts yet.", Modifier.padding(17.dp), fontSize = 14.sp, color = colors.onSurfaceVariant)
        return
    }
    val context = LocalContext.current
    val timeFormat = android.text.format.DateFormat.getTimeFormat(context)
    val dateFormat = DateFormat.getDateInstance(DateFormat.SHORT)
    val today = dayStart(System.currentTimeMillis())
    blocks.forEachIndexed { index, block ->
        if (index > 0) SectionDivider()
        Row(Modifier.fillMaxWidth().heightIn(min = 60.dp).padding(horizontal = 17.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            RowLabels(block.title, block.category)
            val date = Date(block.timestamp)
            Column(horizontalAlignment = Alignment.End) {
                if (block.timestamp < today) {
                    Text(dateFormat.format(date), color = colors.onSurfaceVariant, fontSize = 11.sp, lineHeight = 15.sp)
                }
                Text(timeFormat.format(date), color = colors.onSurfaceVariant,
                    fontFamily = FontFamily.Monospace, fontSize = 12.sp, lineHeight = 17.sp)
            }
        }
    }
}
