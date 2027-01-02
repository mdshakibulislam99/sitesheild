package com.siteshield.blocker.ui

import com.siteshield.blocker.data.scheduleMinute

import androidx.core.graphics.drawable.toBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.geometry.Offset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.siteshield.blocker.R
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedKeywordEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.EngineConfigSnapshot
import com.siteshield.blocker.data.CategorySelection
import com.siteshield.blocker.data.selectedRules
import com.siteshield.blocker.data.ScheduleRuleEntity
import com.siteshield.blocker.usage.InstalledAppInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

private val IsDarkTheme: Boolean
    @Composable get() = MaterialTheme.colorScheme.background.luminance() < 0.5f

private val CanvasBg: Color
    @Composable get() = MaterialTheme.colorScheme.background
private val CardSurface: Color
    @Composable get() = MaterialTheme.colorScheme.surface
private val Obsidian900 = Color(0xFF0B1220)
private val Obsidian800 = Color(0xFF162033)
private val Slate900: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface
private val Slate800: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFE2E8F0) else Color(0xFF1E293B)
private val Slate700: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFCBD5E1) else Color(0xFF334155)
private val Slate600: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
private val Slate500: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF94A3B8) else Color(0xFF64748B)
private val Slate200: Color
    @Composable get() = MaterialTheme.colorScheme.outlineVariant
private val Slate100: Color
    @Composable get() = MaterialTheme.colorScheme.surfaceVariant
private val Slate50: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF192436) else Color(0xFFF8FAFC)
private val Teal700: Color
    @Composable get() = MaterialTheme.colorScheme.primary
private val TealSolid = Color(0xFF0F766E)
private val Teal300 = Color(0xFF5EEAD4)
private val Teal50: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF0F2D2E) else Color(0xFFF0FDFA)
private val HardModalRose = Color(0xFFE8174B)
private val HardModalPink: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF4A182B) else Color(0xFFFFE7EE)
private val HardModalBorder: Color
    @Composable get() = MaterialTheme.colorScheme.outlineVariant
private val HardModalInk: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface
private val HardModalMuted: Color
    @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
private val Red950 = Color(0xFF450A0A)
private val RedSolid = Color(0xFFDC2626)
private val RedHeading: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFFECACA) else Color(0xFF450A0A)
private val Red700: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFFCA5A5) else Color(0xFFB91C1C)
private val Red600: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFF87171) else Color(0xFFDC2626)
private val Red200: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF7F1D1D) else Color(0xFFFECACA)
private val Red100: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF450A0A) else Color(0xFFFEE2E2)
private val Red50: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF281217) else Color(0xFFFEF2F2)
private val Amber700: Color
    @Composable get() = if (IsDarkTheme) Color(0xFFFDE68A) else Color(0xFFB45309)
private val Amber200: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF78350F) else Color(0xFFFDE68A)
private val Amber50: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF2B200B) else Color(0xFFFFFBEB)
private val Emerald700: Color
    @Composable get() = if (IsDarkTheme) Color(0xFF34D399) else Color(0xFF047857)

private val DAY_LABELS = listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa")
private val LIMIT_PRESETS = listOf(
    0 to "Standard block",
    10 to "10m/d",
    15 to "15m/d",
    30 to "30m/d",
    60 to "60m/d",
    -1 to "Hard Block (Lock)..."
)
private val HARD_BLOCK_DURATION_PRESETS = listOf(
    60 to "1 Hour",
    180 to "3 Hours",
    720 to "12 Hours",
    1440 to "24 Hours",
    4320 to "3 Days",
    10080 to "7 Days",
    20160 to "14 Days",
    43200 to "30 Days"
)
private val SCHEDULE_CATEGORIES = listOf("Social", "Short Video", "Video", "Adult", "Gambling", "News", "Gaming", "Shopping", "Custom")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiteShieldApp(
    viewModel: MainViewModel,
    accessibilityGuardActive: Boolean,
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    deviceAdminActive: Boolean,
    batteryUnrestricted: Boolean,
    notificationsGranted: Boolean,
    forceModeActive: Boolean,
    forceRemainingText: State<String>,
    hardBlockAntiUninstallActive: Boolean,
    effectiveLockRemainingText: State<String>,
    biometricLockEnabled: Boolean,
    settingsFingerprintRequired: Boolean,
    lockOnBackground: Boolean,
    deviceCredentialFallback: Boolean,
    isAppUnlocked: Boolean,
    biometricError: String?,
    onProtectedChange: (() -> Unit) -> Unit,
    onRequestUnlock: () -> Unit,
    onToggleBiometricLock: (Boolean) -> Unit,
    onToggleSettingsFingerprint: (Boolean) -> Unit,
    onToggleLockOnBackground: (Boolean) -> Unit,
    onToggleDeviceFallback: (Boolean) -> Unit,
    onToggleUsageGuard: (Boolean) -> Unit,
    onVerifyFingerprintForHardBlock: (String, Int, () -> Unit, (String) -> Unit) -> Unit,
    onReleaseDeviceAdmin: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenAppInfoRestrictedSettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenPrivateDnsSettings: () -> Unit,
    onOpenUsageAccessSettings: () -> Unit,
    onOpenNotificationSettings: () -> Unit,
    onRequestDeviceAdmin: () -> Unit,
    onRequestIgnoreBattery: () -> Unit,
    onPreviewBlockScreen: (String, Long, String) -> Unit
) {
    if (biometricLockEnabled && !isAppUnlocked) {
        BiometricLockScreen(
            errorMessage = biometricError,
            onUnlockClick = onRequestUnlock
        )
        return
    }

    val engineConfig by viewModel.engineConfig.collectAsStateWithLifecycle()
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var newDomainInput by rememberSaveable { mutableStateOf("") }
    var showHardMode by rememberSaveable { mutableStateOf(false) }
    var showOnboardingWizard by rememberSaveable { mutableStateOf(false) }

    if (!engineConfig.onboardingCompleted || showOnboardingWizard) {
        OnboardingWizardScreen(
            usageAccessGranted = usageAccessGranted,
            overlayGranted = overlayGranted,
            accessibilityGuardActive = accessibilityGuardActive,
            notificationsGranted = notificationsGranted,
            batteryUnrestricted = batteryUnrestricted,
            onOpenUsageAccess = onOpenUsageAccessSettings,
            onOpenOverlay = onOpenOverlaySettings,
            onOpenAccessibility = onOpenAccessibilitySettings,
            onOpenAppInfo = onOpenAppInfoRestrictedSettings,
            onOpenNotifications = onOpenNotificationSettings,
            onRequestBattery = onRequestIgnoreBattery,
            canExit = engineConfig.onboardingCompleted,
            onFinish = {
                viewModel.setOnboardingCompleted(true)
                showOnboardingWizard = false
            }
        )
        return
    }

    val usageGuardRunning by viewModel.usageGuardRunning.collectAsStateWithLifecycle()
    val sites by viewModel.sites.collectAsStateWithLifecycle()
    val apps by viewModel.apps.collectAsStateWithLifecycle()
    val keywords by viewModel.keywords.collectAsStateWithLifecycle()
    val timedLocks = remember(sites, apps) { timedHardBlocks(sites, apps) }

    val tabStates = rememberSaveableStateHolder()
    val locked = forceModeActive || hardBlockAntiUninstallActive
    val onHardMode = { showHardMode = true }
    val closeHardMode = { showHardMode = false }
    androidx.activity.compose.BackHandler(showHardMode, closeHardMode)
    Scaffold(
        modifier = Modifier.imePadding(),
        containerColor = CanvasBg,
        topBar = {
            if (!showHardMode && selectedTab == 0) {
                DashboardTopBar(locked, onHardMode)
            }
        },
        bottomBar = {
            SiteNavigation(selectedTab) {
                showHardMode = false
                selectedTab = it
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .padding(horizontal = if (selectedTab <= 2) 12.dp else 16.dp)
        ) {
            if (showHardMode) {
                HardModeScreen(
                    timedLocks, forceModeActive, forceRemainingText,
                    sites, apps, keywords, closeHardMode
                )
            } else tabStates.SaveableStateProvider(selectedTab) {
                when (selectedTab) {
                    0 -> ShieldDashboardTab(
                        notificationsGranted = notificationsGranted,
                        accessibilityGuardActive = accessibilityGuardActive,
                        usageGuardRunning = usageGuardRunning,
                        usageAccessGranted = usageAccessGranted,
                        overlayGranted = overlayGranted,
                        forceModeActive = forceModeActive,
                        locked = locked,
                        effectiveLockRemainingText = effectiveLockRemainingText,
                        deviceAdminActive = deviceAdminActive,
                        sites = sites,
                        apps = apps,
                        activeKeywordsCount = keywords.count { it.enabled },
                        viewModel = viewModel,
                        onToggleUsageGuard = onToggleUsageGuard,
                        focusUntilMs = engineConfig.focusSessionUntilMs,
                        onStartFocusSession = viewModel::startFocusSession,
                        onEndFocusSession = {
                            if (!forceModeActive) viewModel.endFocusSession()
                        },
                        onOpenSetupWizard = { showOnboardingWizard = true },
                        onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                        onOpenOverlaySettings = onOpenOverlaySettings,
                        onOpenHardMode = onHardMode
                    )
                    1 -> BlocklistTab(
                        protectPageChange = onProtectedChange,
                        accessibilityGuardActive = accessibilityGuardActive,
                        usageGuardRunning = usageGuardRunning,
                        usageAccessGranted = usageAccessGranted,
                        overlayGranted = overlayGranted,
                        onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                        onOpenOverlaySettings = onOpenOverlaySettings,
                        onOpenUsageAccessSettings = onOpenUsageAccessSettings,
                        sites = sites,
                        apps = apps,
                        installedApps = viewModel.installedApps,
                        keywords = keywords,
                        forceModeActive = forceModeActive,
                        timedLocks = timedLocks,
                        domainInput = newDomainInput,
                        onDomainInputChange = { newDomainInput = it },
                        onAddDomain = { domain, category -> viewModel.addDomain(domain, category) },
                        onToggleSite = { rule ->
                            if (rule.enabled) onProtectedChange { viewModel.toggleSite(rule) }
                            else viewModel.toggleSite(rule)
                        },
                        onVerifyFingerprintForHardBlock = onVerifyFingerprintForHardBlock,
                        onActivateSiteHardBlock = { site, durationMins ->
                            viewModel.activateSiteHardBlock(site, durationMins)
                        },
                        onSetSiteDailyLimit = { rule, minutes -> onProtectedChange { viewModel.setSiteDailyLimit(rule, minutes) } },
                        onToggleSiteForceLock = { rule -> onProtectedChange { viewModel.toggleSiteForceLock(rule) } },
                        onDeleteSite = { rule -> onProtectedChange { viewModel.deleteSite(rule) } },
                        onAddApp = viewModel::addApp,
                        onToggleApp = { rule ->
                            if (rule.enabled) onProtectedChange { viewModel.toggleApp(rule) }
                            else viewModel.toggleApp(rule)
                        },
                        onActivateAppHardBlock = { app, durationMins ->
                            viewModel.activateAppHardBlock(app, durationMins)
                        },
                        onSetAppDailyLimit = { rule, minutes -> onProtectedChange { viewModel.setAppDailyLimit(rule, minutes) } },
                        onToggleAppForceLock = { rule -> onProtectedChange { viewModel.toggleAppForceLock(rule) } },
                        onDeleteApp = { rule -> onProtectedChange { viewModel.deleteApp(rule) } },
                        onAddKeyword = viewModel::addKeyword,
                        onToggleKeyword = { rule ->
                            if (rule.enabled) onProtectedChange { viewModel.toggleKeyword(rule) }
                            else viewModel.toggleKeyword(rule)
                        },
                        onDeleteKeyword = { rule -> onProtectedChange { viewModel.deleteKeyword(rule) } },
                        applyCategory = viewModel::applyCategory,
                        applyAdultPack = viewModel::setAdultPack
                    )
                    2 -> SchedulesTab(
                        schedules = viewModel.schedules.collectAsStateWithLifecycle().value,
                        sites = sites,
                        scheduleOnlyMode = engineConfig.scheduleOnlyMode,
                        forceModeActive = forceModeActive || hardBlockAntiUninstallActive,
                        onToggleScheduleOnlyMode = { onProtectedChange { viewModel.setScheduleOnlyMode(!engineConfig.scheduleOnlyMode) } },
                        onAddSchedule = viewModel::addCustomSchedule,
                        onUpdateSchedule = { rule -> onProtectedChange { viewModel.updateCustomSchedule(rule) } },
                        onToggleSchedule = { rule -> onProtectedChange { viewModel.toggleSchedule(rule) } },
                        onDeleteSchedule = { rule -> onProtectedChange { viewModel.deleteSchedule(rule) } }
                    )
                    else -> SettingsTab(
                        notificationsGranted = notificationsGranted,
                        accessibilityGuardActive = accessibilityGuardActive,
                        usageAccessGranted = usageAccessGranted,
                        overlayGranted = overlayGranted,
                        deviceAdminActive = deviceAdminActive,
                        forceModeActive = forceModeActive,
                        hardBlockAntiUninstallActive = hardBlockAntiUninstallActive,
                        effectiveLockRemainingText = effectiveLockRemainingText,
                        biometricLockEnabled = biometricLockEnabled,
                        settingsFingerprintRequired = settingsFingerprintRequired,
                        lockOnBackground = lockOnBackground,
                        deviceCredentialFallback = deviceCredentialFallback,
                        engineConfig = engineConfig,
                        onToggleBiometricLock = onToggleBiometricLock,
                        onToggleSettingsFingerprint = onToggleSettingsFingerprint,
                        onToggleLockOnBackground = onToggleLockOnBackground,
                        onToggleDeviceFallback = onToggleDeviceFallback,
                        onOpenHardMode = onHardMode,
                        onOpenPrivateDnsSettings = onOpenPrivateDnsSettings,
                        onRequestDeviceAdmin = onRequestDeviceAdmin,
                        onToggleStartOnBoot = viewModel::setStartOnBoot,
                        onToggleScheduleOnlyMode = { enabled -> onProtectedChange { viewModel.setScheduleOnlyMode(enabled) } },
                        onUpdateCustomBlockMessage = viewModel::setCustomBlockMessage,
                        onPreviewBlockScreen = {
                            val nowMs = System.currentTimeMillis()
                            val firstHardSite = sites.firstOrNull { it.hardBlockUntilMs > nowMs }
                            val firstHardApp = apps.firstOrNull { it.hardBlockUntilMs > nowMs }
                            val previewHost = firstHardSite?.domain
                                ?: firstHardApp?.name
                                ?: sites.firstOrNull()?.domain
                                ?: "instagram.com"
                            val previewUntil = firstHardSite?.hardBlockUntilMs
                                ?: firstHardApp?.hardBlockUntilMs
                                ?: 0L
                            val kind = if (firstHardSite == null && firstHardApp != null)
                                BlockedItemKind.APP else BlockedItemKind.WEBSITE
                            onPreviewBlockScreen(previewHost, previewUntil, kind.wireValue)
                        },
                        onSetThemeMode = viewModel::setThemeMode,
                        onOpenSetupWizard = { showOnboardingWizard = true },
                        onClearHistory = { onProtectedChange(viewModel::clearLogs) },
                        onResetDailyUsage = { onProtectedChange(viewModel::resetDailyUsageNow) }
                    )
                }
            }
        }
    }

}

@Composable
private fun SiteNavigation(selectedTab: Int, onSelect: (Int) -> Unit) {
    val tabs = remember {
        listOf("Shield" to LucideIcons.Shield, "Blocklist" to LucideIcons.Globe,
            "Schedule" to LucideIcons.Clock, "Settings" to LucideIcons.Settings)
    }
    Surface(color = CardSurface) {
        Column {
            HorizontalDivider(color = Slate200)
            Row(Modifier.fillMaxWidth().windowInsetsPadding(NavigationBarDefaults.windowInsets)
                .selectableGroup().height(IntrinsicSize.Min)) {
                tabs.forEachIndexed { index, (label, icon) ->
                    val selected = selectedTab == index
                    val tint = if (selected) Teal700 else Slate500
                    Column(
                        modifier = Modifier.weight(1f).fillMaxHeight().heightIn(min = 55.dp)
                            .selectable(selected, role = Role.Tab, onClick = { onSelect(index) })
                            .padding(vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically)
                    ) {
                        Icon(icon, null, Modifier.size(18.dp), tint = tint)
                        Text(label, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = .1.sp,
                            textAlign = TextAlign.Center, color = tint,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                    }
                }
            }
        }
    }
}

private data class HardBlockTargetUi(
    val isApp: Boolean,
    val label: String,
    val sublabel: String,
    val site: BlockedSiteEntity? = null,
    val app: BlockedAppEntity? = null,
    val pack: BuiltInCategoryPack? = null,
    val selection: CategorySelection? = null
)

@Composable
private fun BlocklistTab(
    protectPageChange: (() -> Unit) -> Unit,
    accessibilityGuardActive: Boolean,
    usageGuardRunning: Boolean,
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenUsageAccessSettings: () -> Unit,
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>,
    installedApps: StateFlow<List<InstalledAppInfo>?>,
    keywords: List<BlockedKeywordEntity>,
    forceModeActive: Boolean,
    timedLocks: List<ActiveLock>,
    domainInput: String,
    onDomainInputChange: (String) -> Unit,
    onAddDomain: (String, String) -> Unit,
    onToggleSite: (BlockedSiteEntity) -> Unit,
    onVerifyFingerprintForHardBlock: (String, Int, () -> Unit, (String) -> Unit) -> Unit,
    onActivateSiteHardBlock: (BlockedSiteEntity, Int) -> Unit,
    onSetSiteDailyLimit: (BlockedSiteEntity, Int) -> Unit,
    onToggleSiteForceLock: (BlockedSiteEntity) -> Unit,
    onDeleteSite: (BlockedSiteEntity) -> Unit,
    onAddApp: (String, String, String) -> Unit,
    onToggleApp: (BlockedAppEntity) -> Unit,
    onActivateAppHardBlock: (BlockedAppEntity, Int) -> Unit,
    onSetAppDailyLimit: (BlockedAppEntity, Int) -> Unit,
    onToggleAppForceLock: (BlockedAppEntity) -> Unit,
    onDeleteApp: (BlockedAppEntity) -> Unit,
    onAddKeyword: (String) -> Unit,
    onToggleKeyword: (BlockedKeywordEntity) -> Unit,
    onDeleteKeyword: (BlockedKeywordEntity) -> Unit,
    applyCategory: (CategorySelection, Int?, (Boolean) -> Unit) -> Unit,
    applyAdultPack: (List<String>, Boolean, Int?, (Boolean) -> Unit) -> Unit
) {
    val context = LocalContext.current
    var adultPackEnabled by remember(context, sites) { mutableStateOf(EnginePrefs.isAdultPackEnabled(context)) }
    var adultHardUntilMs by remember(context, sites) { mutableLongStateOf(EnginePrefs.getAdultPackHardUntilMs(context)) }
    var adultForceLocked by remember(context, sites) { mutableStateOf(EnginePrefs.isAdultPackForceLocked(context)) }
    val nowMs by expiryClock(timedLocks)
    val adultLocked = adultHardUntilMs > nowMs || (forceModeActive && adultForceLocked && adultPackEnabled)
    val lockedGroups = (BUILT_IN_PACKS.filter {
        categoryLocked(it.category, sites, apps, keywords, nowMs, forceModeActive)
    }.map { it.category } + if (adultLocked) listOf("Adult") else emptyList()).toSet()
    val colors = MaterialTheme.colorScheme
    var subTab by rememberSaveable { mutableIntStateOf(3) }
    var siteSearch by rememberSaveable { mutableStateOf("") }
    var appSearch by rememberSaveable { mutableStateOf("") }
    var showInstalledPicker by rememberSaveable { mutableStateOf(false) }
    var showCustomAppForm by remember { mutableStateOf(false) }
    var customAppName by remember { mutableStateOf("") }
    var customAppPkg by remember { mutableStateOf("") }
    var keywordInput by remember { mutableStateOf("") }
    var hardBlockTarget by remember { mutableStateOf<HardBlockTargetUi?>(null) }
    var editingRule by remember { mutableStateOf<Pair<Boolean, Long>?>(null) } // (isApp, entityId)
    var lockedNotice by remember { mutableStateOf<Pair<String, String>?>(null) }
    var packId by rememberSaveable { mutableStateOf<String?>(null) }
    val infoPack = BUILT_IN_PACKS.find { it.id == packId }
    var busy by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    fun submit(selection: CategorySelection, minutes: Int? = null) {
        if (busy) return
        busy = true
        applyCategory(selection, minutes) { success ->
            busy = false
            if (success) {
                val label = BUILT_IN_PACKS.find { it.category == selection.category }?.name ?: selection.category
                packId = null
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        if (selection.empty) "$label turned off" else "Saved changes to $label"
                    )
                }
            } else lockedNotice = "Changes not saved" to "Check active locks and try again."
        }
    }
    fun submitAdultPack(keywordsList: List<String>, enable: Boolean, minutes: Int? = null) {
        if (busy) return
        busy = true
        applyAdultPack(keywordsList, enable, minutes) { success ->
            busy = false
            if (success) {
                adultPackEnabled = EnginePrefs.isAdultPackEnabled(context)
                adultHardUntilMs = EnginePrefs.getAdultPackHardUntilMs(context)
                adultForceLocked = EnginePrefs.isAdultPackForceLocked(context)
                packId = null
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        if (enable) "Adult protection enabled (46,158+ websites)" else "Adult protection turned off"
                    )
                }
            } else lockedNotice = "Changes not saved" to "Check active locks and try again."
        }
    }

    var adding by rememberSaveable { mutableStateOf(false) }
    var pendingRemoval by remember { mutableStateOf<Pair<String, () -> Unit>?>(null) }
    val picker = subTab == 1 && showInstalledPicker
    androidx.activity.compose.BackHandler(picker) { showInstalledPicker = false }

    var showPaused by rememberSaveable(subTab) { mutableStateOf(false) }
    Box(Modifier.fillMaxSize()) {
    Column(Modifier.fillMaxSize()) {
        if (!picker) {
            Row(Modifier.fillMaxWidth().heightIn(min = 50.dp).padding(horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("Blocklist", Modifier.weight(1f), fontSize = 24.sp, fontWeight = FontWeight.Bold,
                    letterSpacing = (-.5).sp, color = colors.onSurface)
                if (subTab != 3) Button(
                    onClick = {
                        if (subTab == 1) { appSearch = ""; showInstalledPicker = true }
                        else { showCustomAppForm = false; adding = true }
                    },
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    modifier = Modifier.heightIn(min = 36.dp)
                ) {
                    Icon(LucideIcons.Plus, null, Modifier.size(17.dp))
                    Spacer(Modifier.width(5.dp))
                    Text("Add", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(Modifier.height(6.dp))
            Surface(shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
                Row(Modifier.fillMaxWidth().selectableGroup().padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    listOf(3 to "Categories", 0 to "Websites", 1 to "Apps", 2 to "Keywords").forEach { (index, title) ->
                        val selected = subTab == index
                        Box(Modifier.weight(if (index == 1) .67f else 1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (selected) colors.primaryContainer else Color.Transparent)
                            .selectable(selected, role = Role.Tab, onClick = {
                                if (!selected) { subTab = index; siteSearch = "" }
                            }).heightIn(min = 44.dp), contentAlignment = Alignment.Center) {
                            Text(title, fontSize = 13.sp, textAlign = TextAlign.Center,
                                fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp,
                                color = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant)
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        } else {
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { showInstalledPicker = false }) {
                    Icon(LucideIcons.ArrowLeft, contentDescription = "Back")
                }
                Column(Modifier.weight(1f)) {
                    Text("Select apps", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.onSurface)
                    Text("Tap to add or toggle blocking", fontSize = 12.sp, color = colors.onSurfaceVariant)
                }
                TextButton(onClick = { showCustomAppForm = true; adding = true }) {
                    Text("Manual")
                }
                FilledTonalButton(
                    onClick = { showInstalledPicker = false },
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text("Done")
                }
            }
        }

        if (subTab == 3) {
            val usageReady = accessibilityGuardActive || (usageGuardRunning && usageAccessGranted)
            val hasCategoryApps = apps.any { it.enabled && it.packOwner != null }
            LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
                if (!accessibilityGuardActive) {
                    item("perm_browser") {
                        PermissionWarningBanner(
                            title = "Browser Guard is off",
                            detail = "Enable Accessibility protection to block websites and keywords.",
                            onEnable = onOpenAccessibilitySettings,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                } else if (hasCategoryApps && !usageReady) {
                    item("perm_usage") {
                        PermissionWarningBanner(
                            title = "App monitoring is off",
                            detail = "Enable Usage access to block category apps.",
                            onEnable = onOpenUsageAccessSettings,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                } else if (hasCategoryApps && !overlayGranted) {
                    item("perm_overlay") {
                        PermissionWarningBanner(
                            title = "Display over apps is off",
                            detail = "Enable overlay permission to block category apps.",
                            onEnable = onOpenOverlaySettings,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }
                listOf("protection", "distractions").forEach { group ->
                    item(group) {
                        Text(group.uppercase(), Modifier.padding(horizontal = 5.dp, vertical = 12.dp),
                            fontSize = 12.sp, fontWeight = FontWeight.Bold, color = colors.onSurfaceVariant)
                        Surface(shape = RoundedCornerShape(16.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
                            Column {
                                BUILT_IN_PACKS.filter { it.group == group }.forEachIndexed { i, pack ->
                                    if (i > 0) HorizontalDivider(Modifier.padding(start = 56.dp))
                                    val state = selectedRules(pack.category, sites, apps, keywords)
                                    val allDomains = (pack.domains + sites.filter { it.category == pack.category }.map { it.domain }).toSet()
                                    val reservedSites = sites.filter { it.enabled && it.packOwner != pack.category }.map { it.domain }.toSet()
                                    val totalDomains = (allDomains - reservedSites).size
                                    val adultOn = pack.id == "adult" && (adultPackEnabled || adultHardUntilMs > nowMs)
                                    val effectiveState = if (adultOn) {
                                        state.copy(domains = state.domains + "__adult_asset__")
                                    } else state
                                    CategoryPackRow(pack, effectiveState, totalDomains, pack.category in lockedGroups, adultOn) { packId = pack.id }
                                }
                            }
                        }
                    }
                }
            }
        } else {
        val query = if (picker) appSearch else siteSearch
        androidx.compose.foundation.text.BasicTextField(
            value = query,
            onValueChange = { if (picker) appSearch = it else siteSearch = it },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
            cursorBrush = androidx.compose.ui.graphics.SolidColor(colors.primary),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { input ->
                Surface(shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
                    Row(Modifier.fillMaxWidth().heightIn(min = 44.dp).padding(start = 14.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(LucideIcons.Search, null, Modifier.size(18.dp), tint = colors.onSurfaceVariant)
                        Spacer(Modifier.width(10.dp))
                        Box(Modifier.weight(1f)) {
                            if (query.isEmpty()) Text(if (picker) "Search installed apps" else
                                listOf("Search websites", "Search apps", "Search keywords")[subTab],
                                style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
                            input()
                        }
                        if (query.isNotEmpty()) IconButton(onClick = {
                            if (picker) appSearch = "" else siteSearch = ""
                        }, modifier = Modifier.size(40.dp)) {
                            Icon(LucideIcons.X, "Clear search", Modifier.size(18.dp))
                        }
                    }
                }
            }
        )
        Spacer(Modifier.height(4.dp))

        val installed = if (picker) installedApps.collectAsStateWithLifecycle().value else null
        val byPackage = remember(apps) { apps.associateBy { it.packageName } }
        val search = query.trim()
        val visibleSites = remember(sites, search, subTab) {
            when {
                subTab != 0 -> emptyList()
                search.isEmpty() -> sites
                else -> sites.filter { it.domain.contains(search, true) }
            }
        }
        val visibleApps = remember(apps, search, subTab, picker) {
            when {
                subTab != 1 || picker -> emptyList()
                search.isEmpty() -> apps
                else -> apps.filter { it.name.contains(search, true) || it.packageName.contains(search, true) }
            }
        }
        val visibleFilters = remember(keywords, search, subTab) {
            when {
                subTab != 2 -> emptyList()
                search.isEmpty() -> keywords
                else -> keywords.filter { it.keyword.contains(search, true) }
            }
        }
        val choices = remember(installed, search) {
            if (search.isEmpty()) installed.orEmpty() else installed.orEmpty().filter {
                it.name.contains(search, true) || it.packageName.contains(search, true)
            }
        }

        key(subTab, picker, query.isNotBlank()) {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 28.dp)
            ) {
                if (subTab == 0) {
                    val (activeSites, pausedSites) = visibleSites.partition { it.enabled || it.hardBlockUntilMs > nowMs }

                    if (activeSites.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_sites",
                            title = "ACTIVE · ${activeSites.size}",
                            items = activeSites,
                            itemKey = { "site-${it.id}" }
                        ) { site ->
                            RuleRow(
                                site.domain, null, site.category, site.enabled, site.dailyLimitMinutes,
                                site.usedMinutesToday, site.hardBlockUntilMs, forceModeActive && site.enabled && site.forceLocked,
                                { onToggleSite(site) }, { editingRule = false to site.id },
                                { pendingRemoval = site.domain to { onDeleteSite(site) } }
                            )
                        }
                    }
                    if (pausedSites.isNotEmpty() && query.isBlank()) {
                        item("paused_toggle") {
                            PausedToggle(pausedSites.size, showPaused) { showPaused = !showPaused }
                        }
                    }
                    if (pausedSites.isNotEmpty() && (showPaused || query.isNotBlank())) {
                        blocklistSectionItems(
                            sectionKey = "paused_sites",
                            title = if (query.isBlank()) "" else "PAUSED · ${pausedSites.size}",
                            items = pausedSites,
                            itemKey = { "site-${it.id}" }
                        ) { site ->
                            RuleRow(
                                site.domain, null, site.category, site.enabled, site.dailyLimitMinutes,
                                site.usedMinutesToday, site.hardBlockUntilMs, forceModeActive && site.enabled && site.forceLocked,
                                { onToggleSite(site) }, { editingRule = false to site.id },
                                { pendingRemoval = site.domain to { onDeleteSite(site) } }
                            )
                        }
                    }
                } else if (picker) {
                    if (installed == null) {
                        item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
                    } else if (choices.isEmpty()) {
                        item {
                            BlocklistEmptyState(
                                icon = LucideIcons.SearchX,
                                title = "No matching apps",
                                subtitle = "Try another name or add a package manually.",
                                actionLabel = "Clear search",
                                onAction = { appSearch = "" }
                            )
                        }
                    } else {
                        blocklistSectionItems(
                            sectionKey = "installed_apps",
                            title = "INSTALLED APPS · ${choices.size}",
                            items = choices,
                            itemKey = { "pkg-${it.packageName}" }
                        ) { info ->
                            val existing = byPackage[info.packageName]
                            val toggle = {
                                if (existing == null) onAddApp(info.name, info.packageName, "Custom")
                                else onToggleApp(existing)
                            }
                            RuleRow(
                                info.name, info.packageName, info.packageName, existing?.enabled == true,
                                0, 0, existing?.hardBlockUntilMs ?: 0L,
                                forceModeActive && existing?.enabled == true && existing.forceLocked,
                                toggle, toggle, null
                            )
                        }
                    }
                } else if (subTab == 1) {
                    val (activeApps, pausedApps) = visibleApps.partition { it.enabled || it.hardBlockUntilMs > nowMs }
                    if (activeApps.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_apps",
                            title = "ACTIVE · ${activeApps.size}",
                            items = activeApps,
                            itemKey = { "app-${it.id}" }
                        ) { app ->
                            RuleRow(
                                app.name, app.packageName, app.category, app.enabled, app.dailyLimitMinutes,
                                app.usedMinutesToday, app.hardBlockUntilMs, forceModeActive && app.enabled && app.forceLocked,
                                { onToggleApp(app) }, { editingRule = true to app.id },
                                { pendingRemoval = app.name to { onDeleteApp(app) } }
                            )
                        }
                    }
                    if (pausedApps.isNotEmpty() && query.isBlank()) {
                        item("paused_toggle") {
                            PausedToggle(pausedApps.size, showPaused) { showPaused = !showPaused }
                        }
                    }
                    if (pausedApps.isNotEmpty() && (showPaused || query.isNotBlank())) {
                        blocklistSectionItems(
                            sectionKey = "paused_apps",
                            title = if (query.isBlank()) "" else "PAUSED · ${pausedApps.size}",
                            items = pausedApps,
                            itemKey = { "app-${it.id}" }
                        ) { app ->
                            RuleRow(
                                app.name, app.packageName, app.category, app.enabled, app.dailyLimitMinutes,
                                app.usedMinutesToday, app.hardBlockUntilMs, forceModeActive && app.enabled && app.forceLocked,
                                { onToggleApp(app) }, { editingRule = true to app.id },
                                { pendingRemoval = app.name to { onDeleteApp(app) } }
                            )
                        }
                    }
                } else {
                    item("keyword_info") {
                        Text("Each keyword matches anywhere in a URL. These rules work independently of AI.",
                            Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
                    }
                    val (activeFilters, pausedFilters) = visibleFilters.partition { it.enabled }
                    if (activeFilters.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_filters",
                            title = "ACTIVE · ${activeFilters.size}",
                            items = activeFilters,
                            itemKey = { "kw-${it.id}" }
                        ) { kw ->
                            val remove = { pendingRemoval = kw.keyword to { onDeleteKeyword(kw) } }
                            RuleRow(
                                kw.keyword, null, "Keyword", kw.enabled, 0, 0, kw.hardBlockUntilMs,
                                forceModeActive && kw.enabled && kw.forceLocked,
                                { onToggleKeyword(kw) }, remove, remove
                            )
                        }
                    }
                    if (pausedFilters.isNotEmpty() && query.isBlank()) {
                        item("paused_toggle") {
                            PausedToggle(pausedFilters.size, showPaused) { showPaused = !showPaused }
                        }
                    }
                    if (pausedFilters.isNotEmpty() && (showPaused || query.isNotBlank())) {
                        blocklistSectionItems(
                            sectionKey = "paused_filters",
                            title = if (query.isBlank()) "" else "PAUSED · ${pausedFilters.size}",
                            items = pausedFilters,
                            itemKey = { "kw-${it.id}" }
                        ) { kw ->
                            val remove = { pendingRemoval = kw.keyword to { onDeleteKeyword(kw) } }
                            RuleRow(
                                kw.keyword, null, "Keyword", kw.enabled, 0, 0, kw.hardBlockUntilMs,
                                forceModeActive && kw.enabled && kw.forceLocked,
                                { onToggleKeyword(kw) }, remove, remove
                            )
                        }
                    }
                }

                if (!picker && when (subTab) {
                    0 -> visibleSites.isEmpty() && (search.isNotEmpty() || sites.isEmpty())
                    1 -> visibleApps.isEmpty()
                    else -> visibleFilters.isEmpty()
                }) {
                    item("empty_state") {
                        if (query.isBlank()) {
                            BlocklistEmptyState(
                                icon = when (subTab) {
                                    0 -> LucideIcons.Globe
                                    1 -> LucideIcons.Smartphone
                                    else -> LucideIcons.Hash
                                },
                                title = when (subTab) {
                                    0 -> "No websites blocked"
                                    1 -> "No apps blocked"
                                    else -> "No keyword filters"
                                },
                                subtitle = when (subTab) {
                                    0 -> "Add a domain or choose a category."
                                    1 -> "Choose installed apps to block or set daily time limits."
                                    else -> "Block URLs containing your keywords, even with AI off."
                                },
                                actionLabel = when (subTab) {
                                    0 -> "Add website"
                                    1 -> "Choose apps"
                                    else -> "Add keyword"
                                },
                                onAction = {
                                    if (subTab == 1) { appSearch = ""; showInstalledPicker = true }
                                    else { showCustomAppForm = false; adding = true }
                                }
                            )
                        } else {
                            BlocklistEmptyState(
                                icon = LucideIcons.SearchX,
                                title = "No matches for \"$query\"",
                                subtitle = "Check the spelling or clear your filter.",
                                actionLabel = "Clear filter",
                                onAction = { siteSearch = "" }
                            )
                        }
                    }
                }
            }
        }
    }
    }
    SnackbarHost(
        hostState = snackbarHostState,
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp)
    )
    }
    pendingRemoval?.let { (label, remove) ->
    AlertDialog(onDismissRequest = { pendingRemoval = null }, title = { Text("Remove $label?") },
            text = { Text("This rule will be removed from your blocklist.") },
            dismissButton = { TextButton(onClick = { pendingRemoval = null }) { Text("Cancel") } },
            confirmButton = { TextButton(onClick = { remove(); pendingRemoval = null }) { Text("Remove", color = Red700) } })
    }
    if (adding) AlertDialog(onDismissRequest = { adding = false },
        title = { Text(listOf("Add website", "Add app", "Add keyword")[subTab]) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                when {
                    showCustomAppForm -> {
                        OutlinedTextField(customAppName, { customAppName = it }, label = { Text("App name") }, singleLine = true)
                        OutlinedTextField(customAppPkg, { customAppPkg = it }, label = { Text("Package name") }, singleLine = true)
                    }
                    subTab == 0 -> OutlinedTextField(domainInput, onDomainInputChange, label = { Text("example.com") }, singleLine = true)
                    else -> OutlinedTextField(keywordInput, { keywordInput = it }, label = { Text("Keyword") }, supportingText = { Text("At least 2 characters. Matches anywhere in a URL, even with AI off.") }, singleLine = true)
                }
            }
        },
        dismissButton = { TextButton(onClick = { adding = false }) { Text("Cancel") } },
        confirmButton = {
            Button(enabled = when (subTab) {
                0 -> domainInput.contains('.')
                1 -> customAppName.isNotBlank() && customAppPkg.contains('.')
                else -> keywordInput.trim().length >= 2
            }, onClick = {
                when (subTab) {
                    0 -> onAddDomain(domainInput, "Custom")
                    1 -> { onAddApp(customAppName.trim(), customAppPkg.trim(), "Custom"); customAppName = ""; customAppPkg = "" }
                    else -> { onAddKeyword(keywordInput.trim()); keywordInput = "" }
                }
                if (subTab == 0) onDomainInputChange("")
                siteSearch = ""
                adding = false
            }) { Text("Add") }
        })

    infoPack?.let { pack ->
        if (pack.id == "adult") {
            val filtersByName = remember(keywords) { keywords.associateBy { it.keyword.lowercase() } }
            AdultPackDialog(
                keywords = pack.keywords,
                filtersByName = filtersByName,
                adultEnabled = adultPackEnabled || adultHardUntilMs > nowMs,
                hardUntilMs = adultHardUntilMs,
                nowMs = nowMs,
                forceModeActive = forceModeActive,
                forceLocked = adultForceLocked,
                accessibilityGuardActive = accessibilityGuardActive,
                busy = busy,
                onDismiss = { packId = null },
                onEnableBrowserGuard = onOpenAccessibilitySettings,
                onHardBlock = {
                    hardBlockTarget = HardBlockTargetUi(
                        isApp = false,
                        label = pack.name,
                        sublabel = "46,158+ adult websites & keywords",
                        pack = pack
                    )
                },
                onTogglePack = { enable ->
                    if (!enable) protectPageChange { submitAdultPack(pack.keywords, false) }
                    else submitAdultPack(pack.keywords, true)
                },
                onAddDomain = { host -> onAddDomain(host, "Adult") }
            )
        } else {
            val original = selectedRules(pack.category, sites, apps, keywords)
            CategoryEditor(
                pack = pack,
                original = original,
                installed = installedApps.collectAsStateWithLifecycle().value,
                sites = sites,
                apps = apps,
                filters = keywords,
                locked = pack.category in lockedGroups,
                browserReady = accessibilityGuardActive,
                overlayGranted = overlayGranted,
                usageReady = accessibilityGuardActive || (usageGuardRunning && usageAccessGranted),
                busy = busy,
                back = { packId = null },
                onEnableBrowserGuard = onOpenAccessibilitySettings,
                onEnableOverlay = onOpenOverlaySettings,
                onEnableUsageAccess = onOpenUsageAccessSettings,
                save = { selection ->
                    if (selection.reduces(original)) protectPageChange { submit(selection) }
                    else submit(selection)
                },
                hard = { selection ->
                    hardBlockTarget = HardBlockTargetUi(
                        false, pack.name,
                        selection.statusBadge(pack.domains.size),
                        pack = pack, selection = selection
                    )
                }
            )
        }
    }

    editingRule?.let { (isApp, entityId) ->
        val siteItem = if (!isApp) sites.find { it.id == entityId } else null
        val appItem = if (isApp) apps.find { it.id == entityId } else null
        if (siteItem != null || appItem != null) {
            EditRuleDialog(
                label = siteItem?.domain ?: appItem!!.name,
                sublabel = if (siteItem != null) "${siteItem.category} website" else appItem!!.packageName,
                currentLimitMinutes = siteItem?.dailyLimitMinutes ?: appItem!!.dailyLimitMinutes,
                forceLocked = siteItem?.forceLocked ?: appItem!!.forceLocked,
                canToggleForceLock = !forceModeActive,
                onDismiss = { editingRule = null },
                onSelectLimit = { mins ->
                    siteItem?.let { onSetSiteDailyLimit(it, mins) }
                    appItem?.let { onSetAppDailyLimit(it, mins) }
                },
                onToggleForceLock = {
                    siteItem?.let { onToggleSiteForceLock(it) }
                    appItem?.let { onToggleAppForceLock(it) }
                },
                onOpenHardBlock = {
                    editingRule = null
                    hardBlockTarget = HardBlockTargetUi(
                        isApp = isApp,
                        label = siteItem?.domain ?: appItem!!.name,
                        sublabel = if (siteItem != null) "${siteItem.category} website" else appItem!!.packageName,
                        site = siteItem,
                        app = appItem
                    )
                },
                onDelete = {
                    editingRule = null
                    siteItem?.let { pendingRemoval = it.domain to { onDeleteSite(it) } }
                    appItem?.let { pendingRemoval = it.name to { onDeleteApp(it) } }
                }
            )
        } else {
            editingRule = null
        }
    }

    hardBlockTarget?.let { target ->
        HardBlockConfirmDialog(
            target = target,
            onDismiss = { hardBlockTarget = null },
            onConfirm = { durationMins ->
                hardBlockTarget = null
                onVerifyFingerprintForHardBlock(
                    target.label,
                    durationMins,
                    {
                        if (target.pack?.id == "adult") {
                            submitAdultPack(target.pack.keywords, true, durationMins)
                        } else {
                            target.selection?.let { submit(it, durationMins) }
                        }
                        target.site?.let { onActivateSiteHardBlock(it, durationMins) }
                        target.app?.let { onActivateAppHardBlock(it, durationMins) }
                    },
                    { errorMsg ->
                        lockedNotice = "Fingerprint Verification Required" to
                            "Hard Block was NOT activated for ${target.label}. $errorMsg"
                    }
                )
            }
        )
    }

    lockedNotice?.let { (title, message) ->
    AlertDialog(
            onDismissRequest = { lockedNotice = null },
            containerColor = CardSurface,
            shape = RoundedCornerShape(24.dp),
            title = { Text(title, fontWeight = FontWeight.Bold, color = Slate900) },
            text = { Text(message, fontSize = 13.sp, color = Slate600) },
            confirmButton = {
                Button(
                    onClick = { lockedNotice = null },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Obsidian900, contentColor = Color.White)
                ) {
                    Text("OK")
                }
            }
        )
    }
}

internal fun formatDurationMs(ms: Long): String {
    if (ms <= 0L) return "00:00:00"
    val totalSeconds = ms / 1000L
    val days = totalSeconds / 86400L
    val hours = (totalSeconds % 86400L) / 3600L
    val mins = (totalSeconds % 3600L) / 60L
    val secs = totalSeconds % 60L
    val hh = hours.toString().padStart(2, '0')
    val mm = mins.toString().padStart(2, '0')
    val ss = secs.toString().padStart(2, '0')
    return if (days > 0L) "${days}d ${hh}h ${mm}m ${ss}s" else "$hh:$mm:$ss"
}

private fun formatDurationHuman(totalMinutes: Int): String {
    return when {
        totalMinutes < 60 -> "$totalMinutes min"
        totalMinutes % 1440 == 0 -> {
            val d = totalMinutes / 1440
            if (d == 1) "1 day" else "$d days"
        }
        totalMinutes % 60 == 0 -> {
            val h = totalMinutes / 60
            if (h == 1) "1 hour" else "$h hours"
        }
        else -> {
            val d = totalMinutes / 1440
            val h = (totalMinutes % 1440) / 60
            val m = totalMinutes % 60
            buildList {
                if (d > 0) add("${d}d")
                if (h > 0) add("${h}h")
                if (m > 0) add("${m}m")
            }.joinToString(" ")
        }
    }
}

@Composable
private fun HardBlockConfirmDialog(
    target: HardBlockTargetUi,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    var selectedMinutes by remember { mutableIntStateOf(1440) }
    var useCustom by remember { mutableStateOf(false) }
    var customValue by remember { mutableStateOf("2") }
    var customUnitIndex by remember { mutableIntStateOf(1) } // 0=Min, 1=Hrs, 2=Days
    var acknowledged by remember { mutableStateOf(false) }

    val customNum = customValue.toIntOrNull() ?: 0
    val multiplier = when (customUnitIndex) {
        0 -> 1
        2 -> 1440
        else -> 60
    }
    val effectiveMinutes = if (useCustom) {
        (customNum * multiplier).coerceIn(0, com.siteshield.blocker.data.ForceModePrefs.MAX_LOCK_MINUTES)
    } else {
        selectedMinutes
    }

    val endText = remember(effectiveMinutes) {
        if (effectiveMinutes <= 0) {
            "Enter a valid duration"
        } else {
            val fmt = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault())
            fmt.format(Date(System.currentTimeMillis() + effectiveMinutes * 60_000L))
        }
    }

    val noun = when {
        target.pack != null -> "category pack"
        target.isApp -> "app"
        else -> "website"
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 440.dp)
                .fillMaxHeight(0.92f)
                .heightIn(min = 540.dp, max = 780.dp),
            shape = RoundedCornerShape(30.dp),
            color = Color(0xFFFFFCFE),
            shadowElevation = 20.dp
        ) {
            Box {
                HardBlockConfirmBackdrop(Modifier.fillMaxSize())
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp, vertical = 16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(60.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(Modifier.fillMaxSize()) {
                                val shield = Path().apply {
                                    moveTo(size.width * 0.5f, size.height * 0.04f)
                                    lineTo(size.width * 0.9f, size.height * 0.22f)
                                    lineTo(size.width * 0.86f, size.height * 0.62f)
                                    cubicTo(
                                        size.width * 0.82f, size.height * 0.82f,
                                        size.width * 0.62f, size.height * 0.94f,
                                        size.width * 0.5f, size.height
                                    )
                                    cubicTo(
                                        size.width * 0.38f, size.height * 0.94f,
                                        size.width * 0.18f, size.height * 0.82f,
                                        size.width * 0.14f, size.height * 0.62f
                                    )
                                    lineTo(size.width * 0.1f, size.height * 0.22f)
                                    close()
                                }
                                drawPath(shield, Brush.verticalGradient(listOf(Color(0xFFFF526D), HardModalRose)))
                            }
                            Icon(Icons.Outlined.Lock, contentDescription = null, tint = Color.White, modifier = Modifier.size(26.dp))
                        }
                        Spacer(Modifier.width(14.dp))
                        Box(Modifier.width(1.dp).height(58.dp).background(HardModalBorder))
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                "Confirm Hard Block",
                                color = HardModalInk,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                target.label,
                                color = HardModalRose,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.8f))
                        ) {
                            Icon(LucideIcons.X, contentDescription = "Close", tint = HardModalMuted)
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(17.dp),
                            color = HardModalPink.copy(alpha = 0.72f),
                            border = BorderStroke(1.dp, HardModalRose.copy(alpha = 0.12f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                                    Icon(LucideIcons.Shield, null, tint = HardModalRose, modifier = Modifier.size(38.dp))
                                    Icon(Icons.Outlined.Check, null, tint = Color.White, modifier = Modifier.size(19.dp))
                                }
                                Spacer(Modifier.width(10.dp))
                                Box(Modifier.width(1.dp).height(95.dp).background(HardModalRose.copy(alpha = 0.24f)))
                                Spacer(Modifier.width(12.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        "Verification and uninstall protection",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = HardModalInk
                                    )
                                    Text(
                                        "Verify your identity and approve Device admin to block this $noun. Android requires deactivation before uninstall. You can revoke permission in Android Settings at any time. SiteShield requests release after the last timer ends.",
                                        fontSize = 12.sp,
                                        lineHeight = 18.sp,
                                        color = HardModalMuted
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(LucideIcons.Clock, null, tint = HardModalRose, modifier = Modifier.size(22.dp))
                            Text(
                                "How long do you want to lock it?",
                                modifier = Modifier.weight(1f),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = HardModalInk
                            )
                            Surface(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { useCustom = !useCustom },
                                shape = CircleShape,
                                color = HardModalPink
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(LucideIcons.Settings, null, tint = HardModalRose, modifier = Modifier.size(15.dp))
                                    Text(
                                        if (useCustom) "Presets" else "Custom",
                                        color = HardModalRose,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }

                        if (!useCustom) {
                            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                HARD_BLOCK_DURATION_PRESETS.chunked(4).forEach { rowItems ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        rowItems.forEach { (mins, label) ->
                                            val active = selectedMinutes == mins
                                            Box(Modifier.weight(1f).height(46.dp)) {
                                                Surface(
                                                    shape = RoundedCornerShape(15.dp),
                                                    color = if (active) HardModalRose else Color.White.copy(alpha = 0.82f),
                                                    border = BorderStroke(
                                                        1.dp,
                                                        if (active) HardModalRose else HardModalBorder
                                                    ),
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .clickable {
                                                            selectedMinutes = mins
                                                            useCustom = false
                                                        }
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(
                                                            label,
                                                            fontSize = 12.sp,
                                                            fontWeight = FontWeight.SemiBold,
                                                            color = if (active) Color.White else HardModalInk,
                                                            maxLines = 1
                                                        )
                                                    }
                                                }
                                                if (active) {
                                                    Surface(
                                                        modifier = Modifier
                                                            .align(Alignment.TopEnd)
                                                            .size(21.dp),
                                                        shape = CircleShape,
                                                        color = Color.White,
                                                        border = BorderStroke(1.5.dp, HardModalRose)
                                                    ) {
                                                        Box(contentAlignment = Alignment.Center) {
                                                            Icon(
                                                                Icons.Outlined.Check,
                                                                null,
                                                                tint = HardModalRose,
                                                                modifier = Modifier.size(14.dp)
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                OutlinedTextField(
                                    value = customValue,
                                    onValueChange = { input -> customValue = input.filter { it.isDigit() }.take(4) },
                                    label = { Text("Time", fontSize = 11.sp) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.width(90.dp)
                                )
                                listOf("Min", "Hrs", "Days").forEachIndexed { idx, unitLabel ->
                                    val picked = customUnitIndex == idx
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (picked) HardModalRose else Color.White.copy(alpha = 0.82f),
                                        border = BorderStroke(
                                            1.dp,
                                            if (picked) HardModalRose else HardModalBorder
                                        ),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .clickable { customUnitIndex = idx }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                unitLabel,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (picked) Color.White else HardModalInk
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFF3F2F8).copy(alpha = 0.9f),
                            border = BorderStroke(1.dp, HardModalBorder.copy(alpha = 0.7f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(Icons.Outlined.Event, null, tint = HardModalMuted, modifier = Modifier.size(21.dp))
                                    Text("Lock Duration", fontSize = 12.sp, color = HardModalMuted)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        endText,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = HardModalRose
                                    )
                                    Text(
                                        "(${formatDurationHuman(effectiveMinutes)})",
                                        fontSize = 11.sp,
                                        color = HardModalMuted
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { acknowledged = !acknowledged }
                                .padding(horizontal = 4.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = acknowledged,
                                onCheckedChange = { acknowledged = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = HardModalRose,
                                    uncheckedColor = HardModalMuted
                                )
                            )
                            Text(
                                "I agree to uninstall protection and understand that the timer for ${target.label} cannot be shortened in SiteShield.",
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                                color = HardModalMuted
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f).height(54.dp),
                            shape = RoundedCornerShape(17.dp),
                            border = BorderStroke(1.5.dp, HardModalRose.copy(alpha = 0.28f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = HardModalInk)
                        ) {
                            Text("Cancel", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Button(
                            onClick = {
                                if (acknowledged && effectiveMinutes > 0) onConfirm(effectiveMinutes)
                            },
                            enabled = acknowledged && effectiveMinutes > 0,
                            modifier = Modifier.weight(1f).height(54.dp),
                            shape = RoundedCornerShape(17.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HardModalRose,
                                contentColor = Color.White,
                                disabledContainerColor = HardModalRose.copy(alpha = 0.48f),
                                disabledContentColor = Color.White
                            )
                        ) {
                            Icon(LucideIcons.Shield, null, modifier = Modifier.size(19.dp))
                            Spacer(Modifier.width(7.dp))
                            Text(
                                "Verify & Lock",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HardBlockConfirmBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0x45FFB3CA), Color(0x00FFB3CA)),
                center = Offset(w * 0.94f, h * 0.02f),
                radius = w * 0.58f
            ),
            radius = w * 0.58f,
            center = Offset(w * 0.94f, h * 0.02f)
        )
        fun wave(start: Float, peak: Float, tint: Color) {
            val path = Path().apply {
                moveTo(0f, h * start)
                cubicTo(w * 0.24f, h * (start - 0.035f), w * 0.43f, h * (peak + 0.03f), w * 0.64f, h * peak)
                cubicTo(w * 0.8f, h * (peak - 0.025f), w * 0.88f, h * (start - 0.08f), w, h * (start - 0.12f))
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                path,
                Brush.horizontalGradient(listOf(tint.copy(alpha = 0.02f), tint.copy(alpha = 0.36f)))
            )
        }
        wave(0.98f, 0.93f, Color(0xFFFF8DA9))
        wave(1.0f, 0.96f, Color(0xFFFF5A82))
    }
}

@Composable
private fun PausedToggle(count: Int, expanded: Boolean, onToggle: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Surface(onClick = onToggle, modifier = Modifier.padding(top = 12.dp, bottom = 6.dp),
        shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, colors.outlineVariant)) {
        Row(Modifier.fillMaxWidth().heightIn(min = 48.dp).padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text("Paused", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(" · $count", Modifier.weight(1f), color = colors.onSurfaceVariant, fontSize = 14.sp)
            Icon(if (expanded) LucideIcons.ChevronUp else LucideIcons.ChevronDown,
                if (expanded) "Collapse" else "Expand", Modifier.size(18.dp), tint = colors.primary)
        }
    }
}

@Composable
private fun CategoryPackRow(
    pack: BuiltInCategoryPack,
    state: CategorySelection,
    totalDomains: Int,
    locked: Boolean,
    adultFullProtection: Boolean = false,
    open: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val icon = when (pack.id) {
        "adult" -> LucideIcons.Shield
        "gambling" -> Icons.Outlined.Casino
        "social" -> Icons.Outlined.People
        "gaming" -> Icons.Outlined.SportsEsports
        "shopping" -> Icons.Outlined.ShoppingBag
        "short_video" -> Icons.Outlined.Slideshow
        else -> Icons.Outlined.PlayCircle
    }
    val accent = when (pack.id) {
        "adult" -> Color(0xFFE34063)
        "gambling" -> Color(0xFFD78312)
        "social" -> Color(0xFF6974CE)
        "short_video" -> Color(0xFFE94D8C)
        "gaming" -> Color(0xFF995FD4)
        "shopping" -> Color(0xFFEA7338)
        else -> Color(0xFF3685D8)
    }
    val badgeText = when {
        locked -> "Locked"
        pack.id == "adult" && adultFullProtection -> "46,158+ websites"
        pack.id == "adult" && !state.empty -> state.statusBadge(totalDomains)
        else -> state.statusBadge(totalDomains)
    }
    val badgeBg = when {
        locked -> colors.errorContainer.copy(alpha = .75f)
        state.empty -> Color.Transparent
        else -> colors.primary.copy(alpha = .1f)
    }
    val badgeFg = when {
        locked -> colors.onErrorContainer
        state.empty -> colors.onSurfaceVariant
        else -> colors.primary
    }
    val badgePill: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .widthIn(max = 175.dp)
                .background(badgeBg, CircleShape)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (locked) {
                Icon(LucideIcons.Lock, null, Modifier.size(12.dp), tint = badgeFg)
            }
            Text(
                text = badgeText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = badgeFg,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
    BoxWithConstraints(
        Modifier.fillMaxWidth().clickable(onClick = open).heightIn(min = 60.dp)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        val compact = androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.25f || maxWidth < 340.dp
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(36.dp).background(accent.copy(alpha = .14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(icon, null, Modifier.size(22.dp), tint = accent) }
            Spacer(Modifier.width(10.dp))
            if (compact) {
                Column(Modifier.weight(1f).padding(end = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = pack.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    badgePill()
                }
            } else {
                Text(
                    text = pack.name,
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                badgePill()
                Spacer(Modifier.width(4.dp))
            }
            Icon(LucideIcons.ChevronRight, null, Modifier.size(16.dp), tint = colors.primary)
        }
    }
}

private fun <T> androidx.compose.foundation.lazy.LazyListScope.blocklistSectionItems(
    sectionKey: String,
    title: String,
    items: List<T>,
    itemKey: (T) -> Any,
    rowContent: @Composable (T) -> Unit
) {
    if (title.isNotEmpty()) item(key = "${sectionKey}_header") {
        val colors = MaterialTheme.colorScheme
        Text(
            text = title,
            fontSize = 11.sp,
            letterSpacing = 0.8.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 14.dp, bottom = 6.dp)
        )
    }
    itemsIndexed(items, key = { _, item -> itemKey(item) }, contentType = { _, _ -> "rule" }) { index, item ->
        val colors = MaterialTheme.colorScheme
        val isFirst = index == 0
        val isLast = index == items.lastIndex
        val shape = RoundedCornerShape(
            topStart = if (isFirst) 16.dp else 0.dp,
            topEnd = if (isFirst) 16.dp else 0.dp,
            bottomStart = if (isLast) 16.dp else 0.dp,
            bottomEnd = if (isLast) 16.dp else 0.dp
        )
        Surface(
            shape = shape,
            color = colors.surface,
            modifier = Modifier.fillMaxWidth().clip(shape).background(colors.outlineVariant)
                .padding(start = 1.dp, end = 1.dp, top = if (isFirst) 1.dp else 0.dp,
                    bottom = if (isLast) 1.dp else 0.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                rowContent(item)
                if (!isLast) {
                    HorizontalDivider(
                        color = colors.surfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BlocklistEmptyState(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionLabel: String,
    onAction: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = colors.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = colors.primaryContainer.copy(alpha = 0.6f),
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(26.dp))
                }
            }
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = colors.onSurface)
            Text(
                subtitle,
                fontSize = 13.sp,
                color = colors.onSurfaceVariant,
                lineHeight = 18.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(Modifier.height(2.dp))
            FilledTonalButton(onClick = onAction, shape = RoundedCornerShape(12.dp)) {
                Text(actionLabel)
            }
        }
    }
}

@Composable
private fun EditRuleDialog(
    label: String,
    sublabel: String,
    currentLimitMinutes: Int,
    forceLocked: Boolean,
    canToggleForceLock: Boolean,
    onDismiss: () -> Unit,
    onSelectLimit: (Int) -> Unit,
    onToggleForceLock: () -> Unit,
    onOpenHardBlock: () -> Unit,
    onDelete: () -> Unit
) {
    val limitOptions = LIMIT_PRESETS.filter { it.first >= 0 }
AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Column {
                Text("Edit Block Rule", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
                Text(label, fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = Slate500, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(sublabel, fontSize = 11.sp, color = Slate500, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Block Mode & Daily Allowance", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate700)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Full Standard Block row
                    val isFull = currentLimitMinutes == 0
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isFull) TealSolid else Slate50,
                        border = BorderStroke(1.dp, if (isFull) TealSolid else Slate200),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectLimit(0) }
                    ) {
                        Text(
                            text = "Standard Block (Always Blocked)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isFull) Color.White else Slate700,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                        )
                    }
                    // Daily allowance grid
                    limitOptions.filter { it.first > 0 }.chunked(2).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            row.forEach { (mins, text) ->
                                val picked = currentLimitMinutes == mins
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (picked) TealSolid else CanvasBg,
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onSelectLimit(mins) }
                                ) {
                                    Text(
                                        text = text,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (picked) Color.White else Slate700,
                                        modifier = Modifier.padding(vertical = 10.dp).wrapContentWidth(Alignment.CenterHorizontally)
                                    )
                                }
                            }
                        }
                    }
                }

                // Force Mode membership toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Slate50)
                        .clickable(enabled = canToggleForceLock) { onToggleForceLock() }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Lock during Force Mode", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
                        Text(
                            if (canToggleForceLock) "Prevent pausing or deleting while Force Mode is active"
                            else "Cannot change while Force Mode is active",
                            fontSize = 11.sp,
                            color = Slate500
                        )
                    }
                    Switch(
                        checked = forceLocked,
                        enabled = canToggleForceLock,
                        onCheckedChange = { onToggleForceLock() }
                    )
                }

                // Hard Block shortcut
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Red50,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenHardBlock() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Red100),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Outlined.Lock, contentDescription = null, tint = Red600, modifier = Modifier.size(16.dp))
                            }
                            Column {
                                Text("Hard Block (Lock Timer)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = RedHeading)
                                Text("Timed rule with uninstall protection", fontSize = 10.sp, color = Red700)
                            }
                        }
                        Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = Red600, modifier = Modifier.size(18.dp))
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDelete) {
                Icon(Icons.Outlined.DeleteOutline, contentDescription = null, tint = Red600, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Remove", color = Red600, fontWeight = FontWeight.SemiBold)
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Obsidian900, contentColor = Color.White)
            ) {
                Text("Done")
            }
        }
    )
}

@Composable
private fun SchedulesTab(
    schedules: List<ScheduleRuleEntity>,
    sites: List<BlockedSiteEntity>,
    scheduleOnlyMode: Boolean,
    forceModeActive: Boolean,
    onToggleScheduleOnlyMode: () -> Unit,
    onAddSchedule: (String, String, String, String, String, String) -> Unit,
    onUpdateSchedule: (ScheduleRuleEntity) -> Unit,
    onToggleSchedule: (ScheduleRuleEntity) -> Unit,
    onDeleteSchedule: (ScheduleRuleEntity) -> Unit
) {
    var showForm by remember { mutableStateOf(false) }
    var editingRule by remember { mutableStateOf<ScheduleRuleEntity?>(null) }
    var nameInput by remember { mutableStateOf("") }
    var startInput by remember { mutableStateOf("09:00") }
    var endInput by remember { mutableStateOf("17:00") }
    var selectedDays by remember { mutableStateOf(setOf(1, 2, 3, 4, 5)) }
    var scopeMode by remember { mutableIntStateOf(0) } // 0=All, 1=Categories, 2=Sites
    var selectedCategories by remember { mutableStateOf(setOf<String>()) }
    var selectedDomains by remember { mutableStateOf(setOf<String>()) }

    fun openNew() {
        editingRule = null
        nameInput = ""
        startInput = "09:00"
        endInput = "17:00"
        selectedDays = setOf(1, 2, 3, 4, 5)
        scopeMode = 0
        selectedCategories = emptySet()
        selectedDomains = emptySet()
        showForm = true
    }

    fun openEdit(rule: ScheduleRuleEntity) {
        editingRule = rule
        nameInput = rule.name
        startInput = rule.startTime
        endInput = rule.endTime
        selectedDays = rule.daysCsv.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()
        val customDomains = rule.customDomainsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet()
        val cats = rule.categoriesCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet()
        when {
            customDomains.isNotEmpty() -> {
                scopeMode = 2
                selectedDomains = customDomains
                selectedCategories = emptySet()
            }
            cats.isNotEmpty() -> {
                scopeMode = 1
                selectedCategories = cats
                selectedDomains = emptySet()
            }
            else -> {
                scopeMode = 0
                selectedCategories = emptySet()
                selectedDomains = emptySet()
            }
        }
        showForm = true
    }

    if (!showForm) {
        ScheduleList(schedules, scheduleOnlyMode, forceModeActive, onToggleScheduleOnlyMode,
            ::openNew, ::openEdit, onToggleSchedule)
        return
    }

    androidx.activity.compose.BackHandler { showForm = false }
    val validTimes = scheduleMinute(startInput) != null && scheduleMinute(endInput) != null
    var confirmDelete by remember { mutableStateOf(false) }
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Delete this schedule?") },
            text = { Text(editingRule?.name.orEmpty()) },
            confirmButton = {
                TextButton(enabled = !forceModeActive, onClick = {
                    editingRule?.let(onDeleteSchedule)
                    showForm = false
                }) { Text("Delete", color = Red600) }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("Cancel") } }
        )
    }
    LazyColumn(contentPadding = PaddingValues(vertical = 12.dp)) {
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CardSurface,
                border = BorderStroke(1.dp, Teal300),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (editingRule != null) "Edit Custom Schedule" else "New Custom Schedule",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Slate900
                        )
                        IconButton(onClick = { showForm = false }, modifier = Modifier.size(28.dp)) {
                            Icon(LucideIcons.X, contentDescription = "Close", tint = Slate500)
                        }
                    }

                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("Schedule Name") },
                        placeholder = { Text("e.g. Study Session, Sleep Guard") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Quick Time Presets
                    val presets = listOf(
                        Triple("Morning", "08:00", "12:00"),
                        Triple("Work", "09:00", "17:30"),
                        Triple("Evening", "19:00", "22:00"),
                        Triple("Night", "22:30", "07:00")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                        presets.forEach { (label, s, e) ->
                            val active = startInput == s && endInput == e
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (active) Teal50 else Slate50,
                                border = BorderStroke(1.dp, if (active) Teal700 else Slate200),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        startInput = s
                                        endInput = e
                                    }
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (active) Teal700 else Slate600,
                                    modifier = Modifier.padding(vertical = 8.dp).wrapContentWidth(Alignment.CenterHorizontally)
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = startInput,
                            onValueChange = { startInput = it },
                            label = { Text("Start") },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = endInput,
                            onValueChange = { endInput = it },
                            label = { Text("End") },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    if (!validTimes) {
                        Text("Enter times in 24-hour format, for example 09:00.", color = Red600, fontSize = 12.sp)
                    }
                    if (validTimes && scheduleMinute(startInput)!! > scheduleMinute(endInput)!!) {
                        Text("Ends the next morning. Choose the days it starts.", color = Slate600, fontSize = 12.sp)
                    }
                    // Visual 7-Day Picker
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Repeat Days", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Slate600)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Daily", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Teal700, modifier = Modifier.clickable { selectedDays = setOf(0, 1, 2, 3, 4, 5, 6) })
                            Text("Weekdays", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Teal700, modifier = Modifier.clickable { selectedDays = setOf(1, 2, 3, 4, 5) })
                            Text("Weekends", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Teal700, modifier = Modifier.clickable { selectedDays = setOf(0, 6) })
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.fillMaxWidth()) {
                        DAY_LABELS.forEachIndexed { idx, dayLabel ->
                            val picked = idx in selectedDays
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (picked) TealSolid else Slate50,
                                border = BorderStroke(1.dp, if (picked) TealSolid else Slate200),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp)
                                    .clickable {
                                        selectedDays = if (picked) selectedDays - idx else selectedDays + idx
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = dayLabel,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (picked) Color.White else Slate600
                                    )
                                }
                            }
                        }
                    }

                    // Target Scope Selector
                    Text("Websites to Block in This Period", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Slate600)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                        listOf("All Sites", "Categories", "Pick Sites").forEachIndexed { idx, text ->
                            val picked = scopeMode == idx
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (picked) TealSolid else Slate50,
                                border = BorderStroke(1.dp, if (picked) TealSolid else Slate200),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp)
                                    .clickable { scopeMode = idx }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = if (picked) Color.White else Slate700)
                                }
                            }
                        }
                    }

                    if (scopeMode == 1) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SCHEDULE_CATEGORIES.chunked(3).forEach { rowCats ->
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                                    rowCats.forEach { cat ->
                                        val picked = cat in selectedCategories
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (picked) TealSolid else Slate50,
                                            border = BorderStroke(1.dp, if (picked) TealSolid else Slate200),
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickable {
                                                    selectedCategories = if (picked) selectedCategories - cat else selectedCategories + cat
                                                }
                                        ) {
                                            Text(
                                                text = cat,
                                                fontSize = 11.sp,
                                                color = if (picked) Color.White else Slate700,
                                                modifier = Modifier.padding(vertical = 6.dp).wrapContentWidth(Alignment.CenterHorizontally)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (scopeMode == 2) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(Slate50)
                                .padding(8.dp)
                        ) {
                            sites.take(8).forEach { site ->
                                val domainKey = site.domain.lowercase()
                                val checked = domainKey in selectedDomains
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedDomains = if (checked) selectedDomains - domainKey else selectedDomains + domainKey
                                        }
                                ) {
                                    Checkbox(
                                        checked = checked,
                                        onCheckedChange = {
                                            selectedDomains = if (checked) selectedDomains - domainKey else selectedDomains + domainKey
                                        }
                                    )
                                    Text(site.domain, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { showForm = false }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                            Text("Cancel")
                        }
                        Button(
                            enabled = validTimes && nameInput.isNotBlank() && selectedDays.isNotEmpty() &&
                                (editingRule == null || !forceModeActive) &&
                                (scopeMode != 1 || selectedCategories.isNotEmpty()) &&
                                (scopeMode != 2 || selectedDomains.isNotEmpty()),
                            onClick = {
                                if (nameInput.isNotBlank() && selectedDays.isNotEmpty()) {
                                    val daysCsv = selectedDays.sorted().joinToString(",")
                                    val catsCsv = if (scopeMode == 1) selectedCategories.joinToString(",") else ""
                                    val domsCsv = if (scopeMode == 2) selectedDomains.joinToString(",") else ""
                                    val existing = editingRule
                                    if (existing != null) {
                                        onUpdateSchedule(
                                            existing.copy(
                                                name = nameInput.trim(),
                                                startTime = startInput.trim(),
                                                endTime = endInput.trim(),
                                                daysCsv = daysCsv,
                                                categoriesCsv = catsCsv,
                                                customDomainsCsv = domsCsv
                                            )
                                        )
                                    } else {
                                        onAddSchedule(nameInput.trim(), startInput.trim(), endInput.trim(), daysCsv, catsCsv, domsCsv)
                                    }
                                    showForm = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = TealSolid, contentColor = Color.White),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(if (editingRule != null) "Save Changes" else "Save Schedule")
                        }
                    }
                }
            }
            if (editingRule != null) {
                TextButton(onClick = { confirmDelete = true }, enabled = !forceModeActive,
                    modifier = Modifier.fillMaxWidth()) {
                    Text("Delete schedule", color = Red600)
                }
            }
        }
    }
}

@Composable
private fun SettingsTab(
    notificationsGranted: Boolean,
    accessibilityGuardActive: Boolean,
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    deviceAdminActive: Boolean,
    forceModeActive: Boolean,
    hardBlockAntiUninstallActive: Boolean,
    effectiveLockRemainingText: State<String>,
    biometricLockEnabled: Boolean,
    settingsFingerprintRequired: Boolean,
    lockOnBackground: Boolean,
    deviceCredentialFallback: Boolean,
    engineConfig: EngineConfigSnapshot,
    onToggleBiometricLock: (Boolean) -> Unit,
    onToggleSettingsFingerprint: (Boolean) -> Unit,
    onToggleLockOnBackground: (Boolean) -> Unit,
    onToggleDeviceFallback: (Boolean) -> Unit,
    onOpenHardMode: () -> Unit,
    onOpenPrivateDnsSettings: () -> Unit,
    onRequestDeviceAdmin: () -> Unit,
    onToggleStartOnBoot: (Boolean) -> Unit,
    onToggleScheduleOnlyMode: (Boolean) -> Unit,
    onUpdateCustomBlockMessage: (String) -> Unit,
    onPreviewBlockScreen: () -> Unit,
    onSetThemeMode: (String) -> Unit,
    onOpenSetupWizard: () -> Unit,
    onClearHistory: () -> Unit,
    onResetDailyUsage: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var confirmClearHistory by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var expandedGeneralItem by rememberSaveable { mutableStateOf<String?>(null) }
    var fingerprintExpanded by rememberSaveable { mutableStateOf(false) }
    var customMessageDraft by remember(engineConfig.customBlockMessage) {
        mutableStateOf(engineConfig.customBlockMessage)
    }
    var messageSavedTick by remember { mutableStateOf(false) }
    val anyUninstallLockActive = forceModeActive || hardBlockAntiUninstallActive
    val readyCount = listOf(usageAccessGranted, overlayGranted, accessibilityGuardActive, notificationsGranted).count { it }

    LazyColumn(
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item("settings_header") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Settings",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp,
                        color = colors.onSurface
                    )
                    Text(
                        text = "$readyCount of 4 permissions ready" +
                            if (anyUninstallLockActive) " · Lock active" else "",
                        fontSize = 13.sp,
                        color = if (anyUninstallLockActive) colors.error else colors.onSurfaceVariant
                    )
                }
                FilledTonalButton(
                    onClick = onOpenSetupWizard,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text("Setup", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        item("appearance_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "General",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        SettingsActionRow(
                            icon = LucideIcons.Moon,
                            title = "Theme",
                            subtitle = when (engineConfig.themeMode) {
                                "light" -> "Light"
                                "dark" -> "Dark"
                                else -> "System"
                            },
                            onClick = {
                                expandedGeneralItem = if (expandedGeneralItem == "theme") null else "theme"
                            }
                        )
                        if (expandedGeneralItem == "theme") {
                            Column(
                                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(colors.surfaceVariant.copy(alpha = 0.65f))
                                        .padding(4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    listOf("system" to "System", "light" to "Light", "dark" to "Dark").forEach { (mode, label) ->
                                        val picked = engineConfig.themeMode == mode
                                        Surface(
                                            shape = RoundedCornerShape(9.dp),
                                            color = if (picked) colors.surface else Color.Transparent,
                                            shadowElevation = if (picked) 1.dp else 0.dp,
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickable { onSetThemeMode(mode) }
                                        ) {
                                            Text(
                                                text = label,
                                                fontSize = 12.sp,
                                                fontWeight = if (picked) FontWeight.Bold else FontWeight.Medium,
                                                color = if (picked) colors.primary else colors.onSurfaceVariant,
                                                modifier = Modifier
                                                    .padding(vertical = 8.dp)
                                                    .wrapContentWidth(Alignment.CenterHorizontally)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsActionRow(
                            icon = LucideIcons.MessageSquare,
                            title = "Block screen message",
                            subtitle = "Customize the message shown while blocked",
                            onClick = {
                                expandedGeneralItem = if (expandedGeneralItem == "message") null else "message"
                            }
                        )
                        if (expandedGeneralItem == "message") {
                            Column(
                                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                TextField(
                                    value = customMessageDraft,
                                    onValueChange = {
                                        customMessageDraft = it.take(140)
                                        messageSavedTick = false
                                    },
                                    placeholder = {
                                        Text(
                                            "Stay focused. Your future self will thank you.",
                                            fontSize = 13.sp,
                                            color = colors.onSurfaceVariant
                                        )
                                    },
                                    maxLines = 2,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = colors.surfaceVariant.copy(alpha = 0.55f),
                                        unfocusedContainerColor = colors.surfaceVariant.copy(alpha = 0.45f),
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            onUpdateCustomBlockMessage(customMessageDraft)
                                            onPreviewBlockScreen()
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text("Preview", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                    }
                                    Button(
                                        onClick = {
                                            onUpdateCustomBlockMessage(customMessageDraft)
                                            messageSavedTick = true
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = colors.primary,
                                            contentColor = colors.onPrimary
                                        )
                                    ) {
                                        Text(
                                            if (messageSavedTick) "Saved" else "Save",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 12.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !anyUninstallLockActive || engineConfig.startOnBoot) {
                                    onToggleStartOnBoot(!engineConfig.startOnBoot)
                                }
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(LucideIcons.RotateCcw, contentDescription = null, tint = colors.onSurface, modifier = Modifier.size(21.dp))
                            Spacer(Modifier.width(12.dp))
                            Text(
                                "Start after reboot",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                                color = colors.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = engineConfig.startOnBoot,
                                enabled = !anyUninstallLockActive || engineConfig.startOnBoot,
                                onCheckedChange = {
                                    if (!(anyUninstallLockActive && !it)) onToggleStartOnBoot(it)
                                }
                            )
                        }
                    }
                }
            }
        }

        item("protection_header") {
            Text(
                text = "Protection",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
        item("permissions_card") {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                SettingsActionRow(
                    icon = LucideIcons.Shield,
                    title = "Permissions",
                    subtitle = "Setup · $readyCount of 4 ready",
                    onClick = onOpenSetupWizard
                )
            }
        }

        item("security_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        if (anyUninstallLockActive) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Icon(
                                            LucideIcons.Lock,
                                            contentDescription = null,
                                            tint = colors.error,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            if (forceModeActive) "Hard Mode active" else "Hard Block active",
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 15.sp,
                                            color = colors.onSurface
                                        )
                                    }
                                    Text(
                                        text = effectiveLockRemainingText.value,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = colors.error
                                    )
                                }
                                Text(
                                    text = if (deviceAdminActive) {
                                        "Uninstall protection is automatically active until the timer ends."
                                    } else {
                                        "Your lock timer is running without uninstall protection."
                                    },
                                    fontSize = 12.sp,
                                    lineHeight = 17.sp,
                                    color = colors.onSurfaceVariant
                                )
                                if (!deviceAdminActive) {
                                    OutlinedButton(
                                        onClick = onRequestDeviceAdmin,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Restore uninstall protection", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }

                            HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        }

                        SettingsActionRow(
                            icon = LucideIcons.Fingerprint,
                            title = "Fingerprint security",
                            subtitle = if (biometricLockEnabled) "On" else "Off",
                            onClick = { fingerprintExpanded = !fingerprintExpanded }
                        )
                        if (fingerprintExpanded) {
                            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                                SettingsToggleRow(
                                    "Always Lock on App Open",
                                    "Require fingerprint/PIN every time you enter SiteShield (off = verify only on changes)",
                                    biometricLockEnabled,
                                    onToggleBiometricLock
                                )
                                HorizontalDivider(color = colors.surfaceVariant)
                                SettingsToggleRow("Protection Rules Guard", "Verify before pausing protection, editing rules or clearing history", settingsFingerprintRequired, onToggleSettingsFingerprint)
                                HorizontalDivider(color = colors.surfaceVariant)
                                SettingsToggleRow("Auto-Lock on Background", "Re-lock immediately when leaving SiteShield", lockOnBackground, onToggleLockOnBackground)
                                HorizontalDivider(color = colors.surfaceVariant)
                                SettingsToggleRow("Device PIN Fallback", "Allow Android screen PIN if sensor fails", deviceCredentialFallback, onToggleDeviceFallback)
                            }
                        }
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 12.dp))
                        SettingsActionRow(
                            icon = LucideIcons.Lock,
                            title = "Hard Mode",
                            subtitle = if (anyUninstallLockActive) effectiveLockRemainingText.value else "Off",
                            onClick = onOpenHardMode
                        )
                    }
                }
            }
        }

        item("engine_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Privacy & data",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        SettingsActionRow(
                            icon = LucideIcons.Globe,
                            title = "Private DNS settings",
                            subtitle = "VPN-compatible · zero conflict with phone VPNs",
                            onClick = onOpenPrivateDnsSettings
                        )
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsActionRow(
                            icon = LucideIcons.Shield,
                            title = "Local privacy",
                            subtitle = "Your data stays on this device",
                            onClick = { showPrivacyDialog = true }
                        )
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsActionRow(
                            icon = LucideIcons.Clock,
                            title = "Clear block history",
                            subtitle = "Entries older than 30 days are cleared daily",
                            onClick = { confirmClearHistory = true }
                        )
                    }
                }
            }

        }

        item("more_settings_section") {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "More settings",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SettingsToggleRow(
                        "Block Only During Schedules",
                        "Allow listed websites outside active schedules",
                        engineConfig.scheduleOnlyMode
                    ) {
                        if (!(anyUninstallLockActive && it)) onToggleScheduleOnlyMode(it)
                        }
                    HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                    SettingsActionRow(
                        icon = LucideIcons.RotateCcw,
                        title = "Reset today's allowance",
                        subtitle = "Auto-resets at 00:00 daily",
                        onClick = { if (!forceModeActive) onResetDailyUsage() }
                    )
                    }
            }
        }
        }
    }

    if (confirmClearHistory) {
        AlertDialog(
            onDismissRequest = { confirmClearHistory = false },
            title = { Text("Clear block history?") },
            text = { Text("This permanently removes all block history and resets today’s blocked count. Your rules and timers stay in place.") },
            confirmButton = {
                TextButton(onClick = { confirmClearHistory = false; onClearHistory() }) { Text("Clear history") }
            },
            dismissButton = { TextButton(onClick = { confirmClearHistory = false }) { Text("Cancel") } }
        )
    }
    if (showPrivacyDialog) {
    AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            containerColor = colors.surface,
            shape = RoundedCornerShape(24.dp),
            title = { Text("Local-Only Privacy Disclosure", fontWeight = FontWeight.Bold, color = colors.onSurface) },
            text = {
                Text(
                    "SiteShield runs 100% locally on your device without using any VPN service. UsageStatsManager and Display Over Other Apps block listed native apps and enforce daily time limits, optional AccessibilityService blocks listed websites and keywords inside browsers, and Device admin requires deactivation before uninstall and can be revoked in Android Settings. Zero browsing history or personal data is ever transmitted off your phone.",
                    color = colors.onSurfaceVariant
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text("Got It", color = colors.primary, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }
}

@Composable
private fun SettingsActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = colors.onSurface, modifier = Modifier.size(21.dp))
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = colors.onSurface)
            Text(subtitle, fontSize = 12.sp, color = colors.onSurfaceVariant)
        }
        Icon(LucideIcons.ChevronRight, contentDescription = null, tint = colors.primary, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun PermissionRow(label: String, detail: String, granted: Boolean, onGrant: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(label, fontSize = 16.sp, lineHeight = 21.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
            Text(detail, fontSize = 14.sp, lineHeight = 19.sp, color = Slate600)
        }
        Spacer(Modifier.width(12.dp))
        if (granted) {
            Icon(Icons.Outlined.CheckCircle, null, tint = Teal700, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(4.dp))
            Text("Ready", color = Teal700, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        } else {
            FilledTonalButton(onClick = onGrant, shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(horizontal = 16.dp), modifier = Modifier.heightIn(min = 48.dp)) {
                Text("Allow", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun RestrictedSettingsGuideDialog(
    onDismiss: () -> Unit,
    onOpenAccessibility: () -> Unit,
    onOpenAppInfo: () -> Unit
) {
AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = Teal700,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "How to Unlock Browser Guard",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Slate900
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "If Android shows 'Restricted setting' when enabling Browser Guard, follow these 4 quick steps once:",
                    fontSize = 12.sp,
                    color = Slate600
                )
                GuideStepItem(
                    step = "1",
                    title = "Trigger the popup once",
                    detail = "Tap 'Open Accessibility' below, open Downloaded apps, and tap the greyed-out SiteShield Browser Guard so the 'Restricted setting' popup appears. (Android only reveals the unlock option after this.)"
                )
                GuideStepItem(
                    step = "2",
                    title = "Open SiteShield App Info",
                    detail = "Tap 'Open App Info' below (or long-press the SiteShield icon on your home screen -> App info)."
                )
                GuideStepItem(
                    step = "3",
                    title = "Allow restricted settings",
                    detail = "Tap ⋮ (top-right) -> Allow restricted settings -> verify with fingerprint or PIN. (On Xiaomi/HyperOS/OPPO/Vivo, scroll to the bottom of App info to turn it ON.)"
                )
                GuideStepItem(
                    step = "4",
                    title = "Turn on Browser Guard",
                    detail = "Go back to Accessibility -> Downloaded apps -> SiteShield Browser Guard and switch it ON."
                )
            }
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenAccessibility,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Text("1. Accessibility", fontSize = 11.sp, maxLines = 1)
                    }
                    Button(
                        onClick = onOpenAppInfo,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = TealSolid, contentColor = Color.White),
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Text("2. App Info", fontSize = 11.sp, maxLines = 1)
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Close", fontSize = 12.sp, color = Slate600)
                }
            }
        }
    )
}

@Composable
private fun GuideStepItem(step: String, title: String, detail: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Teal50),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = step,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = Teal700
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
            Text(detail, fontSize = 11.sp, color = Slate600)
        }
    }
}

@Composable
private fun SettingsToggleRow(title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
            Text(subtitle, fontSize = 11.sp, color = Slate500)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun OnboardingWizardScreen(
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    accessibilityGuardActive: Boolean,
    notificationsGranted: Boolean,
    batteryUnrestricted: Boolean,
    onOpenUsageAccess: () -> Unit,
    onOpenOverlay: () -> Unit,
    onOpenAccessibility: () -> Unit,
    onOpenAppInfo: () -> Unit,
    onOpenNotifications: () -> Unit,
    onRequestBattery: () -> Unit,
    canExit: Boolean,
    onFinish: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var step by rememberSaveable { mutableIntStateOf(if (canExit) 4 else 0) }
    var showRestrictedGuide by remember { mutableStateOf(false) }

    if (showRestrictedGuide) {
        RestrictedSettingsGuideDialog(
            onDismiss = { showRestrictedGuide = false },
            onOpenAccessibility = {
                showRestrictedGuide = false
                onOpenAccessibility()
            },
            onOpenAppInfo = {
                showRestrictedGuide = false
                onOpenAppInfo()
            }
        )
    }

    androidx.activity.compose.BackHandler(enabled = step > 0 || canExit) {
        if (canExit) onFinish() else step--
    }

    OnboardingPages(step, onNext = { if (step < 4) step++ else onFinish() }, onSkip = onFinish) {
        val ready = listOf(usageAccessGranted, overlayGranted, accessibilityGuardActive, notificationsGranted).count { it }
        if (canExit && ready < 4) {
            Text("Tap Allow beside a missing permission. In Android settings, select SiteShield and turn on access. Return here to check its status.",
                color = colors.onSurfaceVariant, fontSize = 14.sp)
        }
        Text("$ready of 4 ready", fontWeight = FontWeight.Bold)
        LinearProgressIndicator(progress = { ready / 4f },
            modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape))
        OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = colors.background)) {
            OnboardingPermissionRow(LucideIcons.Clock, "Usage access", if (canExit && !usageAccessGranted) "Turn on Permit usage access" else "Detect blocked apps", usageAccessGranted, onOpenUsageAccess)
            HorizontalDivider(Modifier.padding(horizontal = 12.dp))
            OnboardingPermissionRow(LucideIcons.Layers, "Display over apps", if (canExit && !overlayGranted) "Allow display over other apps" else "Show the block screen", overlayGranted, onOpenOverlay)
            HorizontalDivider(Modifier.padding(horizontal = 12.dp))
            OnboardingPermissionRow(LucideIcons.Globe, "Browser Guard", if (canExit && !accessibilityGuardActive) "Accessibility → Installed apps → SiteShield" else "Block sites and keywords",
                accessibilityGuardActive, onOpenAccessibility,
                if (!accessibilityGuardActive) "Restricted settings help →" else null, { showRestrictedGuide = true })
            HorizontalDivider(Modifier.padding(horizontal = 12.dp))
            OnboardingPermissionRow(LucideIcons.Bell, "Notifications", "Get expiry reminders", notificationsGranted, onOpenNotifications)
        }
        Text("OPTIONAL", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = colors.onSurfaceVariant)
        OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = colors.background)) {
            OnboardingPermissionRow(LucideIcons.Battery, "Unrestricted battery", "Keep protection running", batteryUnrestricted, onRequestBattery)
        }
    }
}

@Composable
private fun OnboardingPermissionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    granted: Boolean,
    onGrant: () -> Unit,
    helperLabel: String? = null,
    onHelperClick: (() -> Unit)? = null
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = colors.primary.copy(alpha = 0.12f),
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = colors.onSurface)
            Text(subtitle, fontSize = 12.sp, color = colors.onSurfaceVariant, lineHeight = 16.sp)
            if (helperLabel != null && onHelperClick != null) {
                Text(
                    helperLabel,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.primary,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .clickable { onHelperClick() }
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        if (granted) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = colors.primaryContainer.copy(alpha = 0.7f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(LucideIcons.Check, contentDescription = null, tint = colors.primary, modifier = Modifier.size(13.dp))
                    Text("Ready", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = colors.onPrimaryContainer)
                }
            }
        } else {
            FilledTonalButton(
                onClick = onGrant,
                shape = RoundedCornerShape(999.dp),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                colors = ButtonDefaults.filledTonalButtonColors(containerColor = colors.primary.copy(alpha = 0.12f), contentColor = colors.primary)
            ) {
                Text("Allow", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun PermissionGroup(
    step: Int,
    usageAccess: Boolean, overlay: Boolean, browser: Boolean, battery: Boolean, admin: Boolean,
    onUsage: () -> Unit, onOverlay: () -> Unit, onBrowser: () -> Unit,
    onBattery: () -> Unit, onGuide: () -> Unit
) {
    Surface(shape = RoundedCornerShape(20.dp), color = CardSurface, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(horizontal = 18.dp, vertical = 6.dp)) {
            if (step == 0) {
                PermissionRow("Usage access", "Identifies the app you open and checks daily limits.", usageAccess, onUsage)
                HorizontalDivider(color = Slate100)
                PermissionRow("Display over other apps", "Shows the block screen when you open a restricted app.", overlay, onOverlay)
            } else if (step == 1) {
                PermissionRow("Browser Guard", "Checks addresses for blocked sites and keywords.", browser, onBrowser)
                HorizontalDivider(color = Slate100)
                TextButton(onClick = onGuide) { Text("Help with restricted settings") }
            } else {
                PermissionRow("Unrestricted battery", "Helps keep the blocker running in the background.", battery, onBattery)
            }
        }
    }
}

@Composable
private fun BiometricLockScreen(
    errorMessage: String?,
    onUnlockClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CanvasBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_siteshield_logo),
                contentDescription = "SiteShield Logo",
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(18.dp))
            )
            Spacer(Modifier.height(20.dp))
            Text(
                text = "SiteShield is Locked",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Slate900
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Verify with fingerprint, face unlock, PIN, or pattern to open SiteShield, change rules, or manage Force Mode.",
                style = MaterialTheme.typography.bodyMedium,
                color = Slate600
            )
            if (!errorMessage.isNullOrBlank()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = Red600
                )
            }
            Spacer(Modifier.height(28.dp))
            Button(
                onClick = onUnlockClick,
                colors = ButtonDefaults.buttonColors(containerColor = TealSolid, contentColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Unlock with Fingerprint / PIN", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RuleRow(
    label: String, pkg: String?, category: String, checked: Boolean, limit: Int, used: Int,
    hardBlockUntilMs: Long, protected: Boolean, toggle: () -> Unit, edit: () -> Unit, remove: (() -> Unit)?
) {
    val colors = MaterialTheme.colorScheme
    val remaining = if (hardBlockUntilMs > System.currentTimeMillis()) {
        (hardBlockUntilMs - clockUntil(hardBlockUntilMs).value).coerceAtLeast(0L)
    } else 0L
    val locked = remaining > 0 || protected
    val active = checked || locked
    val action by rememberUpdatedState(remove)
    val swipe = rememberSwipeToDismissBoxState(confirmValueChange = {
        if (it == SwipeToDismissBoxValue.EndToStart) action?.invoke()
        false
    })
    SwipeToDismissBox(
        swipe,
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = !locked && remove != null,
        backgroundContent = {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Red100)
                    .padding(end = 20.dp),
                Alignment.CenterEnd
            ) {
                Icon(LucideIcons.Trash2, "Remove", tint = colors.error)
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .clickable(enabled = !locked, onClick = edit)
                .heightIn(min = 60.dp).padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (pkg != null) {
                Box(Modifier.alpha(if (active) 1f else 0.45f)) {
                    RuleIcon(label, pkg)
                }
            } else if (category == "Keyword") {
                Text(
                    "#",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (active) colors.primary else colors.onSurfaceVariant
                )
            } else {
                WebsiteIcon(label)
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    label,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (active) colors.onSurface else colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    when {
                        remaining > 0 -> "Hard locked · " + focusCountdown(remaining)
                        protected -> "Locked by Hard Mode"
                        limit > 0 -> "$category · $used/$limit min"
                        else -> category
                    },
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!locked && limit > 0) {
                    val progress = (used.toFloat() / limit.toFloat()).coerceIn(0f, 1f)
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth(0.72f)
                            .height(2.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = if (progress >= 1f) colors.error else colors.primary,
                        trackColor = colors.surfaceVariant
                    )
                }
            }
            if (locked) {
                Icon(
                    LucideIcons.Lock,
                    contentDescription = "Locked",
                    tint = colors.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            } else {
                Switch(checked = checked, onCheckedChange = { toggle() })
            }
        }
    }
}

private val ruleIconCache = android.util.LruCache<String, androidx.compose.ui.graphics.ImageBitmap>(64)

@Composable
internal fun RuleIcon(label: String, pkg: String?) {
    val pm = androidx.compose.ui.platform.LocalContext.current.packageManager
    val cached = remember(pkg) { pkg?.let { ruleIconCache.get(it) } }
    val icon = remember(pkg) { mutableStateOf(cached) }
    LaunchedEffect(pkg, cached) {
        if (pkg != null && icon.value == null) {
            icon.value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    pm.getApplicationIcon(pkg).toBitmap(96, 96).asImageBitmap().also {
                        ruleIconCache.put(pkg, it)
                    }
                } catch (_: android.content.pm.PackageManager.NameNotFoundException) {
                    null
                }
            }
        }
    }
    val colors = listOf(0xFF15685F, 0xFF465494, 0xFF90472C, 0xFF773E74, 0xFF276285)
    val bitmap = icon.value
    if (bitmap != null) Image(bitmap, null, Modifier.size(28.dp))
    else Box(Modifier.size(28.dp).clip(RoundedCornerShape(12.dp))
        .background(Color(colors[Math.floorMod(label.hashCode(), colors.size)])), Alignment.Center) {
        Text(label.removePrefix("www.").take(1).uppercase(), fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
    }
}

// Keep the blocklist private. Known sites use local marks, others use their initial.
@Composable
private fun WebsiteIcon(domain: String) {
    val host = domain.lowercase().removePrefix("www.")
    Box(Modifier.size(26.dp), contentAlignment = Alignment.Center) {
        when (host) {
            "youtube.com", "youtu.be" -> Box(
                Modifier.size(24.dp, 17.dp).background(Color(0xFFFF0000), RoundedCornerShape(5.dp)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Outlined.PlayArrow, null, Modifier.size(15.dp), tint = Color.White) }
            "x.com", "twitter.com" -> Box(
                Modifier.size(24.dp).background(Color.Black, RoundedCornerShape(5.dp)),
                contentAlignment = Alignment.Center
            ) { Text("𝕏", fontSize = 17.sp, lineHeight = 20.sp, color = Color.White) }
            "reddit.com" -> androidx.compose.foundation.Canvas(
                Modifier.size(25.dp).background(Color(0xFFFF4500), CircleShape)
            ) {
                val u = size.width / 24
                fun point(x: Float, y: Float) = androidx.compose.ui.geometry.Offset(x * u, y * u)
                drawLine(Color.White, point(12f, 10f), point(14f, 5f), u)
                drawLine(Color.White, point(14f, 5f), point(18f, 6f), u)
                drawCircle(Color.White, 1.5f * u, point(18f, 6f))
                drawCircle(Color.White, 2f * u, point(5f, 12f))
                drawCircle(Color.White, 2f * u, point(19f, 12f))
                drawOval(Color.White, point(4f, 9f), androidx.compose.ui.geometry.Size(16*u, 10*u))
                val orange = Color(0xFFFF4500)
                drawCircle(orange, 1.25f*u, point(9f, 13f))
                drawCircle(orange, 1.25f*u, point(15f, 13f))
                drawArc(orange, 20f, 140f, false, point(9f, 14f),
                    androidx.compose.ui.geometry.Size(6*u, 3*u),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(u))
            }
            else -> RuleIcon(host, null)
        }
    }
}
