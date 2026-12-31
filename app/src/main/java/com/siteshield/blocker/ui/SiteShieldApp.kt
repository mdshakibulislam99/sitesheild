package com.siteshield.blocker.ui

import androidx.core.graphics.drawable.toBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.siteshield.blocker.R
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedKeywordEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.EngineConfigSnapshot
import com.siteshield.blocker.data.ScheduleRuleEntity
import com.siteshield.blocker.usage.InstalledAppInfo
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.StateFlow

private val IsDarkTheme: Boolean
    @Composable get() = MaterialTheme.colorScheme.background.red < 0.2f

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

private data class BuiltInCategoryPack(
    val id: String,
    val name: String,
    val category: String,
    val group: String, // "protection" or "distractions"
    val description: String,
    val scopeNote: String,
    val domains: List<String>,
    val keywords: List<String> = emptyList()
)

private val BUILT_IN_PACKS = listOf(
    BuiltInCategoryPack(
        id = "adult",
        name = "Adult & Porn",
        category = "Adult",
        group = "protection",
        description = "Porn, adult video portals, live cams & explicit keywords.",
        scopeNote = "Independent · Social media and everyday browsing stay open",
        domains = listOf(
            "pornhub.com", "xvideos.com", "xnxx.com", "xhamster.com", "redtube.com",
            "youporn.com", "onlyfans.com", "chaturbate.com", "spankbang.com", "stripchat.com",
            "brazzers.com", "tube8.com", "eporner.com", "xtube.com", "livejasmin.com",
            "cam4.com", "bongacams.com", "myfreecams.com", "tnaflix.com", "drtuber.com",
            "beeg.com", "txxx.com", "hclips.com", "vporn.com"
        ),
        keywords = listOf("porn", "xxx", "nsfw", "hentai", "xvideo", "redtube", "chaturbate", "camgirl")
    ),
    BuiltInCategoryPack(
        id = "gambling",
        name = "Gambling",
        category = "Gambling",
        group = "protection",
        description = "Online casinos, sportsbooks, poker & betting networks.",
        scopeNote = "Independent · Targets gambling and betting websites only",
        domains = listOf(
            "bet365.com", "draftkings.com", "fanduel.com", "stake.com", "pokerstars.com",
            "betway.com", "888casino.com", "1xbet.com", "williamhill.com", "betmgm.com",
            "caesars.com", "bovada.lv", "unibet.com", "ladbrokes.com", "paddypower.com",
            "betfair.com", "bwin.com", "22bet.com", "parimatch.com", "roobet.com"
        ),
        keywords = listOf("casino", "betting", "sportsbook", "roulette", "blackjack", "slots", "wager")
    ),
    BuiltInCategoryPack(
        id = "social",
        name = "Social Media",
        category = "Social",
        group = "distractions",
        description = "Social feeds, timelines, forums & image boards.",
        scopeNote = "Separate option · Toggle without touching Adult or Gambling",
        domains = listOf(
            "instagram.com", "facebook.com", "x.com", "twitter.com",
            "snapchat.com", "threads.net", "reddit.com", "pinterest.com",
            "tumblr.com", "bsky.app", "mastodon.social", "quora.com",
            "9gag.com", "imgur.com", "weibo.com", "vk.com"
        )
    ),
    BuiltInCategoryPack(
        id = "short_video",
        name = "Short Video",
        category = "Short Video",
        group = "distractions",
        description = "TikTok, vertical short-video feeds, Reels & Shorts.",
        scopeNote = "Separate option · Keeps regular social sites independent",
        domains = listOf(
            "tiktok.com", "kwai.com", "likee.video", "triller.co",
            "mojapp.in", "josh.in", "sharechat.com", "douyin.com",
            "clapperapp.com", "rednote.com"
        ),
        keywords = listOf("shorts", "reels", "tiktok", "fyp", "foryou")
    ),
    BuiltInCategoryPack(
        id = "video",
        name = "Video & Streaming",
        category = "Video",
        group = "distractions",
        description = "Long-form video platforms, anime & TV streaming.",
        scopeNote = "Separate option · Independent from Short Video & Social Media",
        domains = listOf(
            "youtube.com", "netflix.com", "hulu.com", "disneyplus.com", "primevideo.com",
            "vimeo.com", "max.com", "peacocktv.com", "paramountplus.com", "crunchyroll.com",
            "dailymotion.com", "pluto.tv", "tubitv.com", "rumble.com"
        )
    ),
    BuiltInCategoryPack(
        id = "gaming",
        name = "Gaming & Streams",
        category = "Gaming",
        group = "distractions",
        description = "Live game streams, storefronts & browser game hubs.",
        scopeNote = "Separate option · Targets gaming portals only",
        domains = listOf(
            "twitch.tv", "steampowered.com", "ign.com", "poki.com", "chess.com",
            "kick.com", "roblox.com", "crazygames.com", "miniclip.com", "epicgames.com",
            "lichess.org", "kongregate.com", "itch.io", "gamespot.com"
        )
    ),
    BuiltInCategoryPack(
        id = "shopping",
        name = "Online Shopping",
        category = "Shopping",
        group = "distractions",
        description = "Global retail marketplaces, fast fashion & e-commerce.",
        scopeNote = "Separate option · Targets shopping marketplaces only",
        domains = listOf(
            "amazon.com", "ebay.com", "temu.com", "aliexpress.com", "shein.com",
            "etsy.com", "walmart.com", "target.com", "bestbuy.com", "flipkart.com",
            "shopee.com", "wish.com", "asos.com", "zara.com"
        )
    )
)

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
    forceModeActive: Boolean,
    forceRemainingText: State<String>,
    hardBlockAntiUninstallActive: Boolean,
    effectiveLockRemainingText: State<String>,
    forceRecoveryNote: String,
    biometricLockEnabled: Boolean,
    forceModeFingerprintRequired: Boolean,
    settingsFingerprintRequired: Boolean,
    lockOnBackground: Boolean,
    deviceCredentialFallback: Boolean,
    isAppUnlocked: Boolean,
    biometricError: String?,
    onRequestUnlock: () -> Unit,
    onToggleBiometricLock: (Boolean) -> Unit,
    onToggleForceModeFingerprint: (Boolean) -> Unit,
    onToggleSettingsFingerprint: (Boolean) -> Unit,
    onToggleLockOnBackground: (Boolean) -> Unit,
    onToggleDeviceFallback: (Boolean) -> Unit,
    onToggleUsageGuard: (Boolean) -> Unit,
    onVerifyFingerprintForHardBlock: (String, Int, () -> Unit, (String) -> Unit) -> Unit,
    onActivateForceMode: (Long, String) -> Unit,
    onExtendForceMode: (Long) -> Unit,
    onReleaseDeviceAdmin: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenAppInfoRestrictedSettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenPrivateDnsSettings: () -> Unit,
    onOpenUsageAccessSettings: () -> Unit,
    onRequestDeviceAdmin: () -> Unit,
    onRequestIgnoreBattery: () -> Unit,
    onPreviewBlockScreen: (String, Long) -> Unit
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
    var showForceModeDialog by remember { mutableStateOf(false) }
    var showOnboardingWizard by rememberSaveable { mutableStateOf(false) }

    if (!engineConfig.onboardingCompleted || showOnboardingWizard) {
        OnboardingWizardScreen(
            usageAccessGranted = usageAccessGranted,
            overlayGranted = overlayGranted,
            accessibilityGuardActive = accessibilityGuardActive,
            batteryUnrestricted = batteryUnrestricted,
            deviceAdminActive = deviceAdminActive,
            onOpenUsageAccess = onOpenUsageAccessSettings,
            onOpenOverlay = onOpenOverlaySettings,
            onOpenAccessibility = onOpenAccessibilitySettings,
            onOpenAppInfo = onOpenAppInfoRestrictedSettings,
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
    val schedules by viewModel.schedules.collectAsStateWithLifecycle()
    val activeHardBlocks = remember(sites, apps, hardBlockAntiUninstallActive) {
        val now = System.currentTimeMillis()
        val siteLocks = sites.filter { it.hardBlockUntilMs > now }.map {
            ActiveLock(it.domain, "Website", it.hardBlockUntilMs)
        }
        val appLocks = apps.filter { it.hardBlockUntilMs > now }.map {
            ActiveLock(it.name, "App", it.hardBlockUntilMs)
        }
        (siteLocks + appLocks).sortedBy { it.untilMs }
    }

    val tabStates = rememberSaveableStateHolder()
    val topTitle = when (selectedTab) {
        0 -> "SiteShield"
        1 -> "Blocklist"
        2 -> "Schedules"
        else -> "Settings"
    }

    val navItemColors = NavigationBarItemDefaults.colors(
        indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
        selectedIconColor = Teal700,
        selectedTextColor = Teal700,
        unselectedIconColor = Slate500,
        unselectedTextColor = Slate500
    )

    Scaffold(
        modifier = Modifier.imePadding(),
        containerColor = CanvasBg,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (selectedTab == 0) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_siteshield_logo),
                                contentDescription = "SiteShield",
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                        }
                        Text(
                            text = topTitle,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp,
                            color = Slate900
                        )
                    }
                },
                actions = {
                    if (selectedTab == 0) {
                        TextButton(onClick = { showOnboardingWizard = true }, modifier = Modifier.padding(end = 8.dp)) {
                            Icon(Icons.Outlined.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Setup")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CanvasBg)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = CardSurface, tonalElevation = 0.dp) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(LucideIcons.Shield, contentDescription = "Shield") },
                    label = { Text("Shield", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                    colors = navItemColors
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(LucideIcons.Globe, contentDescription = "Blocklist") },
                    label = { Text("Blocklist", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                    colors = navItemColors
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(LucideIcons.Clock, contentDescription = "Schedule") },
                    label = { Text("Schedule", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                    colors = navItemColors
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(LucideIcons.Settings, contentDescription = "Settings") },
                    label = { Text("Settings", fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                    colors = navItemColors
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            tabStates.SaveableStateProvider(selectedTab) {
                when (selectedTab) {
                    0 -> ShieldDashboardTab(
                        accessibilityGuardActive = accessibilityGuardActive,
                        usageGuardRunning = usageGuardRunning,
                        forceModeActive = forceModeActive,
                        forceRemainingText = forceRemainingText,
                        hardBlockAntiUninstallActive = hardBlockAntiUninstallActive,
                        effectiveLockRemainingText = effectiveLockRemainingText,
                        activeHardBlocks = activeHardBlocks,
                        deviceAdminActive = deviceAdminActive,
                        onRestoreProtection = onRequestDeviceAdmin,
                        overlayGranted = overlayGranted,
                        biometricLockEnabled = biometricLockEnabled,
                        activeSitesCount = sites.count { it.enabled },
                        activeAppsCount = apps.count { it.enabled },
                        activeKeywordsCount = keywords.count { it.enabled },
                        enabledSchedulesCount = schedules.count { it.enabled },
                        activeNowSchedulesCount = schedules.count { isRuleActiveNow(it) },
                        viewModel = viewModel,
                        streak = viewModel.streak.collectAsStateWithLifecycle().value,
                        logs = viewModel.logs.collectAsStateWithLifecycle().value,
                        domainInput = newDomainInput,
                        onDomainInputChange = { newDomainInput = it },
                        onAddDomain = {
                            if (newDomainInput.isNotBlank()) {
                                viewModel.addDomain(newDomainInput)
                                newDomainInput = ""
                            }
                        },
                        onCheckInStreak = viewModel::checkInRecoveryStreak,
                        onToggleUsageGuard = onToggleUsageGuard,
                        focusUntilMs = engineConfig.focusSessionUntilMs,
                        onStartFocusSession = { mins ->
                            viewModel.startFocusSession(mins)
                            if (!usageGuardRunning) onToggleUsageGuard(true)
                        },
                        onEndFocusSession = {
                            if (!forceModeActive) viewModel.endFocusSession()
                        },
                        onOpenSetupWizard = { showOnboardingWizard = true },
                        onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                        onOpenOverlaySettings = onOpenOverlaySettings,
                        onOpenForceMode = { showForceModeDialog = true },
                        onNavigateTab = { selectedTab = it }
                    )
                    1 -> BlocklistTab(
                        sites = sites,
                        apps = apps,
                        installedApps = viewModel.installedApps,
                        keywords = keywords,
                        forceModeActive = forceModeActive,
                        lastDeadlineMs = activeHardBlocks.lastOrNull()?.untilMs ?: 0L,
                        domainInput = newDomainInput,
                        onDomainInputChange = { newDomainInput = it },
                        onAddDomain = {
                            if (newDomainInput.isNotBlank()) {
                                viewModel.addDomain(newDomainInput)
                                newDomainInput = ""
                            }
                        },
                        onToggleSite = viewModel::toggleSite,
                        onVerifyFingerprintForHardBlock = onVerifyFingerprintForHardBlock,
                        onActivateSiteHardBlock = { site, durationMins ->
                            viewModel.activateSiteHardBlock(site, durationMins)
                        },
                        onSetSiteDailyLimit = viewModel::setSiteDailyLimit,
                        onToggleSiteForceLock = viewModel::toggleSiteForceLock,
                        onDeleteSite = viewModel::deleteSite,
                        onAddApp = viewModel::addApp,
                        onToggleApp = viewModel::toggleApp,
                        onActivateAppHardBlock = { app, durationMins ->
                            viewModel.activateAppHardBlock(app, durationMins)
                        },
                        onSetAppDailyLimit = viewModel::setAppDailyLimit,
                        onToggleAppForceLock = viewModel::toggleAppForceLock,
                        onDeleteApp = viewModel::deleteApp,
                        onAddKeyword = viewModel::addKeyword,
                        onToggleKeyword = viewModel::toggleKeyword,
                        onDeleteKeyword = viewModel::deleteKeyword,
                        onToggleCategoryPack = viewModel::toggleCategoryPack,
                        onActivateCategoryPackHardBlock = { domains, category, kws, durationMins ->
                            viewModel.activateCategoryPackHardBlock(domains, category, kws, durationMins)
                        },
                        onTogglePackDomain = viewModel::togglePackDomain
                    )
                    2 -> SchedulesTab(
                        schedules = schedules,
                        sites = sites,
                        scheduleOnlyMode = engineConfig.scheduleOnlyMode,
                        forceModeActive = forceModeActive || hardBlockAntiUninstallActive,
                        onToggleScheduleOnlyMode = { viewModel.setScheduleOnlyMode(!engineConfig.scheduleOnlyMode) },
                        onAddSchedule = viewModel::addCustomSchedule,
                        onUpdateSchedule = viewModel::updateCustomSchedule,
                        onToggleSchedule = viewModel::toggleSchedule,
                        onDeleteSchedule = viewModel::deleteSchedule
                    )
                    else -> SettingsTab(
                        accessibilityGuardActive = accessibilityGuardActive,
                        usageAccessGranted = usageAccessGranted,
                        overlayGranted = overlayGranted,
                        deviceAdminActive = deviceAdminActive,
                        batteryUnrestricted = batteryUnrestricted,
                        forceModeActive = forceModeActive,
                        hardBlockAntiUninstallActive = hardBlockAntiUninstallActive,
                        effectiveLockRemainingText = effectiveLockRemainingText,
                        biometricLockEnabled = biometricLockEnabled,
                        forceModeFingerprintRequired = forceModeFingerprintRequired,
                        settingsFingerprintRequired = settingsFingerprintRequired,
                        lockOnBackground = lockOnBackground,
                        deviceCredentialFallback = deviceCredentialFallback,
                        engineConfig = engineConfig,
                        onToggleBiometricLock = onToggleBiometricLock,
                        onToggleForceModeFingerprint = onToggleForceModeFingerprint,
                        onToggleSettingsFingerprint = onToggleSettingsFingerprint,
                        onToggleLockOnBackground = onToggleLockOnBackground,
                        onToggleDeviceFallback = onToggleDeviceFallback,
                        onOpenForceMode = { showForceModeDialog = true },
                        onReleaseDeviceAdmin = onReleaseDeviceAdmin,
                        onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                        onOpenAppInfoRestrictedSettings = onOpenAppInfoRestrictedSettings,
                        onOpenOverlaySettings = onOpenOverlaySettings,
                        onOpenPrivateDnsSettings = onOpenPrivateDnsSettings,
                        onOpenUsageAccessSettings = onOpenUsageAccessSettings,
                        onRequestDeviceAdmin = onRequestDeviceAdmin,
                        onRequestIgnoreBattery = onRequestIgnoreBattery,
                        onToggleStartOnBoot = viewModel::setStartOnBoot,
                        onToggleScheduleOnlyMode = viewModel::setScheduleOnlyMode,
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
                            onPreviewBlockScreen(previewHost, previewUntil)
                        },
                        onSetThemeMode = viewModel::setThemeMode,
                        onOpenSetupWizard = { showOnboardingWizard = true },
                        onResetDailyUsage = viewModel::resetDailyUsageNow
                    )
                }
            }
        }
    }

    if (showForceModeDialog) {
        ForceModeDialog(
            forceModeActive = forceModeActive,
            forceRemainingText = forceRemainingText.value,
            initialNote = forceRecoveryNote,
            onDismiss = { showForceModeDialog = false },
            onActivate = { mins, note ->
                onActivateForceMode(mins, note)
                showForceModeDialog = false
            },
            onExtend = { extraMins ->
                onExtendForceMode(extraMins)
                showForceModeDialog = false
            }
        )
    }
}

private data class HardBlockTargetUi(
    val isApp: Boolean,
    val label: String,
    val sublabel: String,
    val site: BlockedSiteEntity? = null,
    val app: BlockedAppEntity? = null,
    val pack: BuiltInCategoryPack? = null
)

@Composable
private fun BlocklistTab(
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>,
    installedApps: StateFlow<List<InstalledAppInfo>?>,
    keywords: List<BlockedKeywordEntity>,
    forceModeActive: Boolean,
    lastDeadlineMs: Long,
    domainInput: String,
    onDomainInputChange: (String) -> Unit,
    onAddDomain: () -> Unit,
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
    onToggleCategoryPack: (List<String>, String, List<String>, Boolean) -> Unit,
    onActivateCategoryPackHardBlock: (List<String>, String, List<String>, Int) -> Unit,
    onTogglePackDomain: (String, String) -> Unit
) {
    val nowMs by clockUntil(lastDeadlineMs)
    val colors = MaterialTheme.colorScheme
    var subTab by rememberSaveable { mutableIntStateOf(0) }
    var siteSearch by rememberSaveable { mutableStateOf("") }
    var showCategories by rememberSaveable { mutableStateOf(false) }
    var appSearch by rememberSaveable { mutableStateOf("") }
    var showInstalledPicker by rememberSaveable { mutableStateOf(false) }
    var showCustomAppForm by remember { mutableStateOf(false) }
    var customAppName by remember { mutableStateOf("") }
    var customAppPkg by remember { mutableStateOf("") }
    var keywordInput by remember { mutableStateOf("") }
    var hardBlockTarget by remember { mutableStateOf<HardBlockTargetUi?>(null) }
    var editingRule by remember { mutableStateOf<Pair<Boolean, Long>?>(null) } // (isApp, entityId)
    var lockedNotice by remember { mutableStateOf<Pair<String, String>?>(null) }
    var infoPack by remember { mutableStateOf<BuiltInCategoryPack?>(null) }

    var adding by rememberSaveable { mutableStateOf(false) }
    var pendingRemoval by remember { mutableStateOf<Pair<String, () -> Unit>?>(null) }
    val picker = subTab == 1 && showInstalledPicker
    androidx.activity.compose.BackHandler(picker) { showInstalledPicker = false }

    val activeTotal = sites.count { it.enabled || it.hardBlockUntilMs > nowMs } +
        apps.count { it.enabled || it.hardBlockUntilMs > nowMs } +
        keywords.count { it.enabled }
    val lockedTotal = sites.count { it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked) } +
        apps.count { it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked) } +
        keywords.count { forceModeActive && it.forceLocked }

    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(Modifier.height(8.dp))

        if (!picker) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Blocklist",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp,
                        color = colors.onSurface
                    )
                    Text(
                        text = buildString {
                            append("$activeTotal active")
                            if (lockedTotal > 0) append(" · $lockedTotal locked")
                        },
                        fontSize = 13.sp,
                        color = if (lockedTotal > 0) colors.error else colors.onSurfaceVariant
                    )
                }
                Button(
                    onClick = {
                        if (subTab == 1) { appSearch = ""; showInstalledPicker = true }
                        else { showCustomAppForm = false; adding = true }
                    },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary,
                        contentColor = colors.onPrimary
                    )
                ) {
                    Icon(LucideIcons.Plus, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(5.dp))
                    Text(
                        listOf("Add site", "Add app", "Add filter")[subTab],
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Column(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    SegmentedTabButton(
                        selected = subTab == 0,
                        label = "Sites",
                        count = sites.count { it.enabled },
                        icon = Icons.Outlined.Language,
                        onClick = { subTab = 0; siteSearch = ""; showInstalledPicker = false },
                        modifier = Modifier.weight(1f)
                    )
                    SegmentedTabButton(
                        selected = subTab == 1,
                        label = "Apps",
                        count = apps.count { it.enabled },
                        icon = Icons.Outlined.Smartphone,
                        onClick = { subTab = 1; siteSearch = ""; showInstalledPicker = false },
                        modifier = Modifier.weight(1f)
                    )
                    SegmentedTabButton(
                        selected = subTab == 2,
                        label = "Filters",
                        count = keywords.count { it.enabled },
                        icon = Icons.Outlined.Tag,
                        onClick = { subTab = 2; siteSearch = ""; showInstalledPicker = false },
                        modifier = Modifier.weight(1f)
                    )
                }
                HorizontalDivider(color = colors.outlineVariant)
            }
            Spacer(Modifier.height(12.dp))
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

        val query = if (picker) appSearch else siteSearch
        TextField(
            value = query,
            onValueChange = { if (picker) appSearch = it else siteSearch = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colors.surfaceVariant.copy(alpha = 0.55f),
                unfocusedContainerColor = colors.surfaceVariant.copy(alpha = 0.45f),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            ),
            placeholder = {
                Text(
                    if (picker) "Filter installed apps..."
                    else "Filter ${listOf("sites", "apps", "filters")[subTab]}...",
                    fontSize = 14.sp,
                    color = colors.onSurfaceVariant
                )
            },
            leadingIcon = {
                Icon(LucideIcons.Search, null, tint = colors.onSurfaceVariant, modifier = Modifier.size(18.dp))
            },
            trailingIcon = {
                if (query.isNotBlank()) {
                    IconButton(onClick = { if (picker) appSearch = "" else siteSearch = "" }) {
                        Icon(LucideIcons.X, "Clear search", modifier = Modifier.size(18.dp))
                    }
                }
            }
        )
        Spacer(Modifier.height(14.dp))

        val siteByDomain = remember(sites) { sites.associateBy { it.domain.lowercase() } }
        val installed = if (picker) installedApps.collectAsStateWithLifecycle().value else null
        val byPackage = remember(apps) { apps.associateBy { it.packageName } }
        val visibleSites = remember(sites, query) { sites.filter { it.domain.contains(query.trim(), true) } }
        val visibleApps = remember(apps, query) {
            apps.filter { it.name.contains(query.trim(), true) || it.packageName.contains(query.trim(), true) }
        }
        val visibleFilters = remember(keywords, query) { keywords.filter { it.keyword.contains(query.trim(), true) } }

        key(subTab, picker) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 28.dp)
            ) {
                if (subTab == 0) {
                    if (siteSearch.isBlank()) {
                        item("categories_section") {
                            val activePacksCount = BUILT_IN_PACKS.count { pack ->
                                pack.domains.isNotEmpty() && pack.domains.all { dom ->
                                    val r = siteByDomain[dom.lowercase()]
                                    r != null && (r.enabled || r.hardBlockUntilMs > nowMs)
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = colors.surface,
                                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { showCategories = !showCategories }
                                            .padding(horizontal = 16.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            LucideIcons.LayoutGrid,
                                            contentDescription = null,
                                            tint = colors.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(10.dp))
                                        Text(
                                            "Protection packs",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = colors.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            if (activePacksCount > 0) "$activePacksCount of ${BUILT_IN_PACKS.size} on"
                                            else "${BUILT_IN_PACKS.size} packs",
                                            fontSize = 12.sp,
                                            color = if (activePacksCount > 0) colors.primary else colors.onSurfaceVariant
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Icon(
                                            if (showCategories) LucideIcons.ChevronUp else LucideIcons.ChevronDown,
                                            contentDescription = if (showCategories) "Hide packs" else "Show packs",
                                            tint = colors.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    if (showCategories) {
                                        HorizontalDivider(color = colors.outlineVariant.copy(alpha = 0.6f))
                                        BUILT_IN_PACKS.forEachIndexed { idx, pack ->
                                            val rules = remember(pack, siteByDomain) {
                                                pack.domains.mapNotNull { siteByDomain[it.lowercase()] }
                                            }
                                            val enabledCount = rules.count { it.enabled || it.hardBlockUntilMs > nowMs }
                                            val allEnabled = enabledCount == pack.domains.size
                                            val lockedUntil = if (rules.size == pack.domains.size)
                                                rules.minOfOrNull { it.hardBlockUntilMs } ?: 0L else 0L
                                            val locked = lockedUntil > nowMs
                                            CategoryPackRow(
                                                pack = pack,
                                                enabledCount = enabledCount,
                                                allEnabled = allEnabled,
                                                locked = locked,
                                                lockedRemainingMs = (lockedUntil - nowMs).coerceAtLeast(0L),
                                                forceModeBlocked = forceModeActive && allEnabled,
                                                onOpenDetails = { infoPack = pack },
                                                onTogglePack = {
                                                    onToggleCategoryPack(pack.domains, pack.category, pack.keywords, it)
                                                },
                                                onHardBlockClick = {
                                                    if (locked) {
                                                        lockedNotice = "Hard Block active" to
                                                            "${pack.name} is locked for ${formatDurationMs(lockedUntil - nowMs)}."
                                                    } else {
                                                        hardBlockTarget = HardBlockTargetUi(
                                                            false, pack.name, "${pack.domains.size} domains", pack = pack
                                                        )
                                                    }
                                                }
                                            )
                                            if (idx < BUILT_IN_PACKS.lastIndex) {
                                                HorizontalDivider(
                                                    color = colors.surfaceVariant,
                                                    modifier = Modifier.padding(horizontal = 16.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    val activeSites = visibleSites.filter { it.enabled || it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked) }
                    val pausedSites = visibleSites.filter { !(it.enabled || it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked)) }

                    if (activeSites.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_sites",
                            title = "ACTIVE · ${activeSites.size}",
                            items = activeSites,
                            itemKey = { "site-${it.id}" }
                        ) { site ->
                            RuleRow(
                                site.domain, null, site.category, site.enabled, site.dailyLimitMinutes,
                                site.usedMinutesToday, site.hardBlockUntilMs, forceModeActive && site.forceLocked,
                                { onToggleSite(site) }, { editingRule = false to site.id },
                                { pendingRemoval = site.domain to { onDeleteSite(site) } }
                            )
                        }
                    }
                    if (pausedSites.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "paused_sites",
                            title = "PAUSED · ${pausedSites.size}",
                            items = pausedSites,
                            itemKey = { "site-${it.id}" }
                        ) { site ->
                            RuleRow(
                                site.domain, null, site.category, site.enabled, site.dailyLimitMinutes,
                                site.usedMinutesToday, site.hardBlockUntilMs, forceModeActive && site.forceLocked,
                                { onToggleSite(site) }, { editingRule = false to site.id },
                                { pendingRemoval = site.domain to { onDeleteSite(site) } }
                            )
                        }
                    }
                } else if (picker) {
                    val choices = installed.orEmpty().filter {
                        it.name.contains(query.trim(), true) || it.packageName.contains(query.trim(), true)
                    }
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
                                forceModeActive && existing?.forceLocked == true,
                                toggle, toggle, null
                            )
                        }
                    }
                } else if (subTab == 1) {
                    val activeApps = visibleApps.filter { it.enabled || it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked) }
                    val pausedApps = visibleApps.filter { !(it.enabled || it.hardBlockUntilMs > nowMs || (forceModeActive && it.forceLocked)) }
                    if (activeApps.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_apps",
                            title = "ACTIVE · ${activeApps.size}",
                            items = activeApps,
                            itemKey = { "app-${it.id}" }
                        ) { app ->
                            RuleRow(
                                app.name, app.packageName, app.category, app.enabled, app.dailyLimitMinutes,
                                app.usedMinutesToday, app.hardBlockUntilMs, forceModeActive && app.forceLocked,
                                { onToggleApp(app) }, { editingRule = true to app.id },
                                { pendingRemoval = app.name to { onDeleteApp(app) } }
                            )
                        }
                    }
                    if (pausedApps.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "paused_apps",
                            title = "PAUSED · ${pausedApps.size}",
                            items = pausedApps,
                            itemKey = { "app-${it.id}" }
                        ) { app ->
                            RuleRow(
                                app.name, app.packageName, app.category, app.enabled, app.dailyLimitMinutes,
                                app.usedMinutesToday, app.hardBlockUntilMs, forceModeActive && app.forceLocked,
                                { onToggleApp(app) }, { editingRule = true to app.id },
                                { pendingRemoval = app.name to { onDeleteApp(app) } }
                            )
                        }
                    }
                } else {
                    val activeFilters = visibleFilters.filter { it.enabled || (forceModeActive && it.forceLocked) }
                    val pausedFilters = visibleFilters.filter { !(it.enabled || (forceModeActive && it.forceLocked)) }
                    if (activeFilters.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "active_filters",
                            title = "ACTIVE · ${activeFilters.size}",
                            items = activeFilters,
                            itemKey = { "kw-${it.id}" }
                        ) { kw ->
                            val remove = { pendingRemoval = kw.keyword to { onDeleteKeyword(kw) } }
                            RuleRow(
                                kw.keyword, null, "Keyword", kw.enabled, 0, 0, 0L,
                                forceModeActive && kw.forceLocked,
                                { onToggleKeyword(kw) }, remove, remove
                            )
                        }
                    }
                    if (pausedFilters.isNotEmpty()) {
                        blocklistSectionItems(
                            sectionKey = "paused_filters",
                            title = "PAUSED · ${pausedFilters.size}",
                            items = pausedFilters,
                            itemKey = { "kw-${it.id}" }
                        ) { kw ->
                            val remove = { pendingRemoval = kw.keyword to { onDeleteKeyword(kw) } }
                            RuleRow(
                                kw.keyword, null, "Keyword", kw.enabled, 0, 0, 0L,
                                forceModeActive && kw.forceLocked,
                                { onToggleKeyword(kw) }, remove, remove
                            )
                        }
                    }
                }

                if (!picker && when (subTab) {
                    0 -> visibleSites.isEmpty()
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
                                    0 -> "Add a domain or enable a protection pack above."
                                    1 -> "Choose installed apps to block or set daily time limits."
                                    else -> "Block any URL or page containing specific keywords."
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
                    else -> OutlinedTextField(keywordInput, { keywordInput = it }, label = { Text("Keyword") }, singleLine = true)
                }
            }
        },
        dismissButton = { TextButton(onClick = { adding = false }) { Text("Cancel") } },
        confirmButton = {
            Button(enabled = when (subTab) {
                0 -> domainInput.contains('.')
                1 -> customAppName.isNotBlank() && customAppPkg.contains('.')
                else -> keywordInput.isNotBlank()
            }, onClick = {
                when (subTab) {
                    0 -> onAddDomain()
                    1 -> { onAddApp(customAppName.trim(), customAppPkg.trim(), "Custom"); customAppName = ""; customAppPkg = "" }
                    else -> { onAddKeyword(keywordInput.trim()); keywordInput = "" }
                }
                siteSearch = ""
                adding = false
            }) { Text("Add") }
        })

    infoPack?.let { pack ->
        var packInfoSearch by remember(pack.id) { mutableStateOf("") }
        val siteByDomain = remember(sites) { sites.associateBy { it.domain.lowercase() } }
        val enabledCount = pack.domains.count { dom ->
            val s = siteByDomain[dom.lowercase()]
            s != null && (s.enabled || s.hardBlockUntilMs > nowMs)
        }
        val hardSites = pack.domains.mapNotNull { dom -> siteByDomain[dom.lowercase()] }
            .filter { it.hardBlockUntilMs > nowMs }
        val isPackHardLocked = hardSites.size == pack.domains.size && pack.domains.isNotEmpty()
        val packHardRemainingMs = if (isPackHardLocked) {
            (hardSites.minOf { it.hardBlockUntilMs } - nowMs).coerceAtLeast(0L)
        } else 0L
        val isAllBlocked = enabledCount == pack.domains.size
        val filteredDomains = pack.domains.filter { dom ->
            packInfoSearch.isBlank() || dom.contains(packInfoSearch.trim(), ignoreCase = true)
        }

    AlertDialog(
            onDismissRequest = { infoPack = null },
            containerColor = CardSurface,
            shape = RoundedCornerShape(24.dp),
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(pack.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
                    Text(pack.scopeNote, fontSize = 11.sp, color = Slate500)
                }
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Blocked domains (${pack.domains.size})",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate700
                        )
                        Text(
                            text = if (isPackHardLocked) {
                                "Hard · ${formatDurationMs(packHardRemainingMs)}"
                            } else {
                                "$enabledCount/${pack.domains.size} on"
                            },
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isPackHardLocked) Red700 else Teal700
                        )
                    }

                    OutlinedTextField(
                        value = packInfoSearch,
                        onValueChange = { packInfoSearch = it },
                        placeholder = { Text("Search ${pack.domains.size} domains...", fontSize = 12.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 260.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (filteredDomains.isEmpty()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Slate50,
                                border = BorderStroke(1.dp, Slate200),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "No domains match '$packInfoSearch'",
                                    fontSize = 12.sp,
                                    color = Slate500,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        } else {
                            filteredDomains.forEach { domain ->
                                val matched = siteByDomain[domain.lowercase()]
                                val hardLocked = matched != null && matched.hardBlockUntilMs > nowMs
                                val isBlocked = matched != null && (matched.enabled || hardLocked)
                                val locked = hardLocked || (forceModeActive && matched?.forceLocked == true && isBlocked)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = when {
                                        hardLocked -> Red50
                                        isBlocked -> Teal50
                                        else -> Slate50
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            hardLocked -> Red200
                                            isBlocked -> Teal700.copy(alpha = 0.35f)
                                            else -> Slate200
                                        }
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (!locked) {
                                                onTogglePackDomain(domain, pack.category)
                                            }
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = domain,
                                            fontFamily = FontFamily.Monospace,
                                            fontSize = 12.sp,
                                            color = if (hardLocked) Red700 else if (isBlocked) Slate900 else Slate600,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = if (locked) "Locked" else if (isBlocked) "Blocked" else "Off",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (hardLocked) Red700 else if (isBlocked) Teal700 else Slate500
                                        )
                                    }
                                }
                            }
                        }
                        if (pack.keywords.isNotEmpty()) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "URL Keywords: " + pack.keywords.joinToString(" · ") { "*$it*" },
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                color = Slate600
                            )
                        }
                    }
                }
            },
            confirmButton = {
                if (isPackHardLocked) {
                    Button(
                        onClick = { infoPack = null },
                        colors = ButtonDefaults.buttonColors(containerColor = Obsidian900, contentColor = Color.White),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Done", maxLines = 1)
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = {
                                infoPack = null
                                hardBlockTarget = HardBlockTargetUi(
                                    isApp = false,
                                    label = pack.name,
                                    sublabel = "${pack.domains.size} domains",
                                    pack = pack
                                )
                            },
                            border = BorderStroke(1.dp, Red200),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Red700),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp)
                        ) {
                            Icon(Icons.Outlined.Lock, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Hard", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                        }
                        Button(
                            enabled = !(forceModeActive && isAllBlocked),
                            onClick = { onToggleCategoryPack(pack.domains, pack.category, pack.keywords, !isAllBlocked) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isAllBlocked) Obsidian900 else TealSolid,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = if (isAllBlocked) "Turn Off" else "Block ${pack.domains.size}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                        }
                    }
                }
            },
            dismissButton = if (isPackHardLocked) null else {
                {
                    TextButton(onClick = { infoPack = null }) {
                        Text("Close", color = Slate600)
                    }
                }
            }
        )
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
                        target.pack?.let { p ->
                            onActivateCategoryPackHardBlock(p.domains, p.category, p.keywords, durationMins)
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

AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = Red700, modifier = Modifier.size(20.dp))
                Column {
                    Text("Confirm Hard Block", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
                    Text(target.label, fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = Red700, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Red50,
                    border = BorderStroke(1.dp, Red200)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            "Verification and uninstall protection",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = RedHeading
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            "Verify your identity and approve Device admin to block this $noun. Android requires deactivation before uninstall. You can revoke permission in Android Settings at any time. SiteShield requests release after the last timer ends.",
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = Red700
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("How long do you want to lock it?", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Slate900)
                    Text(
                        text = if (useCustom) "Presets" else "Custom",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Teal700,
                        modifier = Modifier.clickable { useCustom = !useCustom }
                    )
                }

                if (!useCustom) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        HARD_BLOCK_DURATION_PRESETS.chunked(4).forEach { rowItems ->
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                                rowItems.forEach { (mins, label) ->
                                    val active = selectedMinutes == mins
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (active) RedSolid else Slate50,
                                        border = BorderStroke(1.dp, if (active) RedSolid else Slate200),
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable { selectedMinutes = mins }
                                    ) {
                                        Text(
                                            text = label,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (active) Color.White else Slate700,
                                            modifier = Modifier
                                                .padding(vertical = 8.dp)
                                                .wrapContentWidth(Alignment.CenterHorizontally)
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = customValue,
                            onValueChange = { input -> customValue = input.filter { it.isDigit() }.take(4) },
                            label = { Text("Time", fontSize = 11.sp) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.width(86.dp)
                        )
                        listOf("Min", "Hrs", "Days").forEachIndexed { idx, unitLabel ->
                            val picked = customUnitIndex == idx
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (picked) RedSolid else Slate50,
                                border = BorderStroke(1.dp, if (picked) RedSolid else Slate200),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clickable { customUnitIndex = idx }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = unitLabel,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (picked) Color.White else Slate700
                                    )
                                }
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Slate50,
                    border = BorderStroke(1.dp, Slate200),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (effectiveMinutes > 0) "Lock (${formatDurationHuman(effectiveMinutes)})" else "Locked until",
                            fontSize = 11.sp,
                            color = Slate600
                        )
                        Text(endText, fontFamily = FontFamily.Monospace, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Slate900)
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { acknowledged = !acknowledged }
                ) {
                    Checkbox(
                        checked = acknowledged,
                        onCheckedChange = { acknowledged = it }
                    )
                    Text(
                        text = "I agree to uninstall protection and understand that the timer for ${target.label} cannot be shortened in SiteShield.",
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                        color = Slate700
                    )
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Slate600)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (acknowledged && effectiveMinutes > 0) {
                        onConfirm(effectiveMinutes)
                    }
                },
                enabled = acknowledged && effectiveMinutes > 0,
                colors = ButtonDefaults.buttonColors(containerColor = RedSolid, contentColor = Color.White),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Outlined.Fingerprint, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Verify & Lock",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    )
}

@Composable
private fun SegmentedTabButton(
    selected: Boolean,
    label: String,
    count: Int,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .clickable { onClick() }
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(bottom = 10.dp)
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) colors.onSurface else colors.onSurfaceVariant,
                maxLines = 1
            )
            if (count > 0) {
                Spacer(Modifier.width(5.dp))
                Text(
                    text = count.toString(),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    color = if (selected) colors.primary else colors.onSurfaceVariant
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(if (selected) colors.primary else Color.Transparent)
        )
    }
}

@Composable
private fun CategoryPackRow(
    pack: BuiltInCategoryPack,
    enabledCount: Int,
    allEnabled: Boolean,
    locked: Boolean,
    lockedRemainingMs: Long,
    forceModeBlocked: Boolean,
    onOpenDetails: () -> Unit,
    onTogglePack: (Boolean) -> Unit,
    onHardBlockClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpenDetails() }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(
                    when {
                        locked -> colors.error
                        allEnabled -> colors.primary
                        enabledCount > 0 -> colors.primary.copy(alpha = 0.45f)
                        else -> colors.outlineVariant
                    }
                )
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                pack.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = if (locked) "Locked · ${formatDurationMs(lockedRemainingMs)}"
                else "$enabledCount of ${pack.domains.size} sites",
                fontSize = 12.sp,
                color = if (locked) colors.error else colors.onSurfaceVariant
            )
        }
        IconButton(
            onClick = onHardBlockClick,
            modifier = Modifier.size(34.dp)
        ) {
            Icon(
                if (locked) LucideIcons.Lock else LucideIcons.LockOpen,
                contentDescription = "Hard block ${pack.name}",
                tint = if (locked) colors.error else colors.onSurfaceVariant,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(Modifier.width(4.dp))
        Switch(
            checked = allEnabled,
            enabled = !locked && !forceModeBlocked,
            onCheckedChange = onTogglePack
        )
    }
}

private fun <T> androidx.compose.foundation.lazy.LazyListScope.blocklistSectionItems(
    sectionKey: String,
    title: String,
    items: List<T>,
    itemKey: (T) -> Any,
    rowContent: @Composable (T) -> Unit
) {
    item(key = "${sectionKey}_header") {
        val colors = MaterialTheme.colorScheme
        Text(
            text = title,
            fontSize = 11.sp,
            letterSpacing = 0.8.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 4.dp)
        )
    }
    itemsIndexed(items, key = { _, item -> itemKey(item) }) { index, item ->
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
            border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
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

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 12.dp)
    ) {
        item {
            if (!showForm) {
                Button(
                    onClick = { openNew() },
                    colors = ButtonDefaults.buttonColors(containerColor = TealSolid, contentColor = Color.White),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                ) {
                    Icon(LucideIcons.Plus, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("New schedule", fontWeight = FontWeight.SemiBold)
                }
            } else {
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
            }
        }

        // Schedule-Only Mode Card
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CardSurface,
                border = BorderStroke(1.dp, Slate200),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Block only during schedules", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Slate900)
                        Text(
                            text = if (scheduleOnlyMode) "Websites are allowed outside active time windows." else "Listed websites stay blocked 24/7.",
                            fontSize = 11.sp,
                            color = Slate500
                        )
                    }
                    Switch(
                        checked = scheduleOnlyMode,
                        onCheckedChange = { if (!forceModeActive) onToggleScheduleOnlyMode() }
                    )
                }
            }
        }

        items(schedules, key = { it.id }) { rule ->
            val activeNow = isRuleActiveNow(rule)
            val daysText = rule.daysCsv.split(",").mapNotNull { it.trim().toIntOrNull() }.mapNotNull { DAY_LABELS.getOrNull(it) }.joinToString(", ")
            val scopeText = when {
                rule.customDomainsCsv.isNotBlank() -> rule.customDomainsCsv
                rule.categoriesCsv.isNotBlank() -> rule.categoriesCsv
                else -> "All websites"
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CardSurface,
                border = BorderStroke(1.dp, Slate200)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(rule.name, modifier = Modifier.weight(1f, fill = false), fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Slate900)
                                if (activeNow) {
                                    Text("Active now", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Teal700)
                                }
                            }
                            Text("${rule.startTime} – ${rule.endTime}", fontSize = 15.sp, color = Slate600)
                        }
                        Switch(
                            checked = rule.enabled,
                            onCheckedChange = { if (!(forceModeActive && rule.enabled)) onToggleSchedule(rule) }
                        )
                    }
                    HorizontalDivider(color = Slate100, modifier = Modifier.padding(vertical = 8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "$daysText\n${scopeText.replace(",", ", ")}",
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = Slate600,
                            modifier = Modifier.weight(1f)
                        )
                        Row {
                            IconButton(onClick = { if (!forceModeActive) openEdit(rule) }, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = Slate500, modifier = Modifier.size(17.dp))
                            }
                            IconButton(onClick = { if (!forceModeActive) onDeleteSchedule(rule) }, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Outlined.DeleteOutline, contentDescription = "Delete", tint = Slate500, modifier = Modifier.size(17.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsTab(
    accessibilityGuardActive: Boolean,
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    deviceAdminActive: Boolean,
    batteryUnrestricted: Boolean,
    forceModeActive: Boolean,
    hardBlockAntiUninstallActive: Boolean,
    effectiveLockRemainingText: State<String>,
    biometricLockEnabled: Boolean,
    forceModeFingerprintRequired: Boolean,
    settingsFingerprintRequired: Boolean,
    lockOnBackground: Boolean,
    deviceCredentialFallback: Boolean,
    engineConfig: EngineConfigSnapshot,
    onToggleBiometricLock: (Boolean) -> Unit,
    onToggleForceModeFingerprint: (Boolean) -> Unit,
    onToggleSettingsFingerprint: (Boolean) -> Unit,
    onToggleLockOnBackground: (Boolean) -> Unit,
    onToggleDeviceFallback: (Boolean) -> Unit,
    onOpenForceMode: () -> Unit,
    onReleaseDeviceAdmin: () -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onOpenAppInfoRestrictedSettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenPrivateDnsSettings: () -> Unit,
    onOpenUsageAccessSettings: () -> Unit,
    onRequestDeviceAdmin: () -> Unit,
    onRequestIgnoreBattery: () -> Unit,
    onToggleStartOnBoot: (Boolean) -> Unit,
    onToggleScheduleOnlyMode: (Boolean) -> Unit,
    onUpdateCustomBlockMessage: (String) -> Unit,
    onPreviewBlockScreen: () -> Unit,
    onSetThemeMode: (String) -> Unit,
    onOpenSetupWizard: () -> Unit,
    onResetDailyUsage: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showRestrictedGuide by remember { mutableStateOf(false) }
    var customMessageDraft by remember(engineConfig.customBlockMessage) {
        mutableStateOf(engineConfig.customBlockMessage)
    }
    var messageSavedTick by remember { mutableStateOf(false) }
    val anyUninstallLockActive = forceModeActive || hardBlockAntiUninstallActive
    val readyCount = listOf(usageAccessGranted, overlayGranted, accessibilityGuardActive).count { it }

    if (showRestrictedGuide) {
        RestrictedSettingsGuideDialog(
            onDismiss = { showRestrictedGuide = false },
            onOpenAccessibility = {
                showRestrictedGuide = false
                onOpenAccessibilitySettings()
            },
            onOpenAppInfo = {
                showRestrictedGuide = false
                onOpenAppInfoRestrictedSettings()
            }
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(top = 8.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item("settings_header") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Settings",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp,
                        color = colors.onSurface
                    )
                    Text(
                        text = "$readyCount of 3 permissions ready" +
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

        item("permissions_header") {
            Text(
                text = "PERMISSIONS · $readyCount/3",
                fontSize = 11.sp,
                letterSpacing = 0.8.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }
        items(3, key = { "permission-$it" }) { step ->
            if (step == 2) {
                Text(
                    text = "OPTIONAL",
                    fontSize = 11.sp,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
                )
            }
            PermissionGroup(
                step, usageAccessGranted, overlayGranted, accessibilityGuardActive,
                batteryUnrestricted, deviceAdminActive, onOpenUsageAccessSettings, onOpenOverlaySettings,
                onOpenAccessibilitySettings, onRequestIgnoreBattery,
                onGuide = { showRestrictedGuide = true }
            )
        }

        // Appearance & Block Screen
        item("appearance_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "APPEARANCE & BLOCK SCREEN",
                    fontSize = 11.sp,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(LucideIcons.Moon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(18.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Theme", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = colors.onSurface)
                                    Text("Follow system or choose Light / Dark", fontSize = 12.sp, color = colors.onSurfaceVariant)
                                }
                            }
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

                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))

                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Icon(LucideIcons.MessageSquare, contentDescription = null, tint = colors.primary, modifier = Modifier.size(18.dp))
                                    Text("Block screen message", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = colors.onSurface)
                                }
                                TextButton(
                                    onClick = {
                                        onUpdateCustomBlockMessage(customMessageDraft)
                                        onPreviewBlockScreen()
                                    },
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Icon(LucideIcons.Eye, contentDescription = null, tint = colors.primary, modifier = Modifier.size(15.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text("Preview", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = colors.primary)
                                }
                            }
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
                            Button(
                                onClick = {
                                    onUpdateCustomBlockMessage(customMessageDraft)
                                    messageSavedTick = true
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (messageSavedTick) "Saved to block screen" else "Save message",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Security & Locks
        item("security_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "SECURITY & LOCKS",
                    fontSize = 11.sp,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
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
                                        tint = if (anyUninstallLockActive) colors.error else colors.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text("Uninstall protection", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = colors.onSurface)
                                }
                                Text(
                                    text = if (deviceAdminActive) "On" else "Off",
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (anyUninstallLockActive) colors.error else colors.onSurfaceVariant
                                )
                            }
                            Text(
                                text = when {
                                    deviceAdminActive -> "Deactivate Device admin in Android Settings before uninstalling. SiteShield requests release after the last timer ends."
                                    anyUninstallLockActive -> "Your timer is running without uninstall protection."
                                    else -> "Hard Block and Force Mode ask for Device admin before the timer starts."
                                },
                                fontSize = 12.sp,
                                lineHeight = 17.sp,
                                color = colors.onSurfaceVariant
                            )
                            if (anyUninstallLockActive) {
                                Text(
                                    "Time remaining · ${effectiveLockRemainingText.value}",
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.SemiBold,
                                    color = colors.error
                                )
                                if (!deviceAdminActive) {
                                    TextButton(onClick = onRequestDeviceAdmin, contentPadding = PaddingValues(0.dp)) {
                                        Text("Restore uninstall protection")
                                    }
                                }
                            }
                            OutlinedButton(
                                onClick = onOpenForceMode,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (forceModeActive) "Extend Force Mode timer" else "Configure Force Mode",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            if (!anyUninstallLockActive && deviceAdminActive) {
                                TextButton(onClick = onReleaseDeviceAdmin, modifier = Modifier.fillMaxWidth()) {
                                    Text("Release Device Admin (Allow Uninstall)", color = colors.onSurfaceVariant, fontSize = 12.sp)
                                }
                            }
                        }

                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))

                        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(vertical = 4.dp)
                            ) {
                                Icon(LucideIcons.Fingerprint, contentDescription = null, tint = colors.primary, modifier = Modifier.size(18.dp))
                                Text("Fingerprint security", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = colors.onSurface)
                            }
                            Spacer(Modifier.height(4.dp))
                            SettingsToggleRow(
                                "Always Lock on App Open",
                                "Require fingerprint/PIN every time you enter SiteShield (off = verify only on changes)",
                                biometricLockEnabled,
                                onToggleBiometricLock
                            )
                            HorizontalDivider(color = colors.surfaceVariant)
                            SettingsToggleRow("Force Mode Guard", "Require fingerprint to start or extend Force Mode", forceModeFingerprintRequired, onToggleForceModeFingerprint)
                            HorizontalDivider(color = colors.surfaceVariant)
                            SettingsToggleRow("Protection Rules Guard", "Require fingerprint to pause Guard or delete rules", settingsFingerprintRequired, onToggleSettingsFingerprint)
                            HorizontalDivider(color = colors.surfaceVariant)
                            SettingsToggleRow("Auto-Lock on Background", "Re-lock immediately when leaving SiteShield", lockOnBackground, onToggleLockOnBackground)
                            HorizontalDivider(color = colors.surfaceVariant)
                            SettingsToggleRow("Device PIN Fallback", "Allow Android screen PIN if sensor fails", deviceCredentialFallback, onToggleDeviceFallback)
                        }
                    }
                }
            }
        }

        // Engine & System
        item("engine_section") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "ENGINE & SYSTEM",
                    fontSize = 11.sp,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                            SettingsToggleRow("Auto-Start After Reboot", "Restore App & Force Guard automatically on boot", engineConfig.startOnBoot) {
                                if (!(anyUninstallLockActive && !it)) onToggleStartOnBoot(it)
                            }
                            HorizontalDivider(color = colors.surfaceVariant)
                            SettingsToggleRow("Block Only During Schedules", "Allow listed websites outside active schedules", engineConfig.scheduleOnlyMode) {
                                if (!(anyUninstallLockActive && it)) onToggleScheduleOnlyMode(it)
                            }
                        }
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsActionRow(
                            icon = LucideIcons.Globe,
                            title = "Private DNS settings",
                            subtitle = "VPN-compatible · zero conflict with phone VPNs",
                            onClick = onOpenPrivateDnsSettings
                        )
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsActionRow(
                            icon = LucideIcons.RotateCcw,
                            title = "Reset today's allowance",
                            subtitle = "Auto-resets at 00:00 daily",
                            onClick = { if (!forceModeActive) onResetDailyUsage() }
                        )
                        HorizontalDivider(color = colors.surfaceVariant, modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsActionRow(
                            icon = LucideIcons.Shield,
                            title = "Local-only privacy",
                            subtitle = "100% on-device · zero data leaves your phone",
                            onClick = { showPrivacyDialog = true }
                        )
                    }
                }
            }
        }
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
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = colors.onSurface)
            Text(subtitle, fontSize = 12.sp, color = colors.onSurfaceVariant)
        }
        Icon(LucideIcons.ChevronRight, contentDescription = null, tint = colors.onSurfaceVariant, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun ForceModeDialog(
    forceModeActive: Boolean,
    forceRemainingText: String,
    initialNote: String,
    onDismiss: () -> Unit,
    onActivate: (Long, String) -> Unit,
    onExtend: (Long) -> Unit
) {
    val durations = listOf(60L to "1 Hour", 360L to "6 Hours", 1440L to "24 Hours", 4320L to "3 Days", 10080L to "7 Days", 43200L to "30 Days")
    var selectedMinutes by remember { mutableLongStateOf(1440L) }
    var noteInput by remember { mutableStateOf(initialNote) }

    val context = androidx.compose.ui.platform.LocalContext.current
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    fun checkNotifications(): Boolean =
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            androidx.core.content.ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
        } else true

    var notificationsGranted by remember { mutableStateOf(checkNotifications()) }
    DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                notificationsGranted = checkNotifications()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = if (forceModeActive) "Extend Force Mode" else "Activate Force Mode",
                fontWeight = FontWeight.Bold,
                color = Slate900
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (forceModeActive) {
                        "Time remaining · $forceRemainingText. Extending is capped at 30 days max from now; you will be reminded 2 days before expiry."
                    } else {
                        "Approve Device admin to start (max 30 days). You will receive a notification 2 days before expiry if you want to extend."
                    },
                    fontSize = 12.sp,
                    color = Slate600
                )
                if (!notificationsGranted) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Amber50,
                        border = BorderStroke(1.dp, Amber200),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Notifications are off — enable them to get the 2-day expiry reminder.",
                                fontSize = 11.sp,
                                color = Amber700,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(
                                onClick = {
                                    val intent = android.content.Intent(
                                        android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS
                                    ).putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, context.packageName)
                                    context.startActivity(intent)
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                            ) {
                                Text("Enable", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    durations.chunked(3).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            row.forEach { (mins, label) ->
                                val picked = selectedMinutes == mins
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (picked) TealSolid else Slate50,
                                    border = BorderStroke(1.dp, if (picked) TealSolid else Slate200),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedMinutes = mins }
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (picked) Color.White else Slate700,
                                        modifier = Modifier.padding(vertical = 8.dp).wrapContentWidth(Alignment.CenterHorizontally)
                                    )
                                }
                            }
                        }
                    }
                }
                if (!forceModeActive) {
                    OutlinedTextField(
                        value = noteInput,
                        onValueChange = { noteInput = it },
                        label = { Text("Recovery Intention") },
                        singleLine = false,
                        maxLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (forceModeActive) onExtend(selectedMinutes)
                    else onActivate(selectedMinutes, noteInput)
                },
                colors = ButtonDefaults.buttonColors(containerColor = RedSolid, contentColor = Color.White)
            ) {
                Text(if (forceModeActive) "Extend Lock" else "Enable protection")
            }
        }
    )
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

private fun isRuleActiveNow(rule: ScheduleRuleEntity): Boolean {
    if (!rule.enabled) return false
    val cal = Calendar.getInstance()
    val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1
    val activeDays = rule.daysCsv.split(",").mapNotNull { it.trim().toIntOrNull() }
    if (dayOfWeek !in activeDays) return false

    fun toMins(hhmm: String): Int {
        val parts = hhmm.split(":")
        val h = parts.getOrNull(0)?.toIntOrNull() ?: 0
        val m = parts.getOrNull(1)?.toIntOrNull() ?: 0
        return h * 60 + m
    }
    val nowM = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
    val startM = toMins(rule.startTime)
    val endM = toMins(rule.endTime)
    return if (startM <= endM) nowM in startM..endM else (nowM >= startM || nowM <= endM)
}

@Composable
private fun OnboardingWizardScreen(
    usageAccessGranted: Boolean,
    overlayGranted: Boolean,
    accessibilityGuardActive: Boolean,
    batteryUnrestricted: Boolean,
    deviceAdminActive: Boolean,
    onOpenUsageAccess: () -> Unit,
    onOpenOverlay: () -> Unit,
    onOpenAccessibility: () -> Unit,
    onOpenAppInfo: () -> Unit,
    onRequestBattery: () -> Unit,
    canExit: Boolean,
    onFinish: () -> Unit
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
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
        if (step > 0) step-- else onFinish()
    }
    val titles = listOf("Block apps", "Block websites", "Extra options")
    val descriptions = listOf(
        "SiteShield needs two permissions to block apps. Both work alongside your VPN.",
        "Turn on SiteShield Browser Guard in Android Accessibility to check website addresses and block matching rules.",
        "These permissions are optional. You can change them later in Settings."
    )
    Surface(modifier = Modifier.fillMaxSize(), color = CanvasBg) {
        Column(Modifier.safeDrawingPadding().padding(horizontal = 20.dp)) {
            Row(Modifier.fillMaxWidth().heightIn(min = 64.dp), verticalAlignment = Alignment.CenterVertically) {
                Image(painterResource(R.drawable.ic_siteshield_logo), null, Modifier.size(32.dp))
                Spacer(Modifier.width(10.dp))
                Text("SiteShield", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                TextButton(onClick = onFinish) { Text(if (canExit) "Close" else "Skip") }
            }
            key(step) {
                Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)) {
                    ScenicHeader(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(start = 20.dp, top = 26.dp, end = 74.dp, bottom = 26.dp)) {
                            Text("STEP ${step + 1} OF 3", color = Color(0xFFBAE7DB), fontSize = 12.sp,
                                fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(titles[step], fontWeight = FontWeight.Bold, fontSize = 26.sp,
                                lineHeight = 32.sp, color = Color.White)
                            Spacer(Modifier.height(18.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                repeat(3) { index ->
                                    Box(Modifier.width(36.dp).height(4.dp).clip(CircleShape)
                                        .background(if (index <= step) Teal300 else Color.White.copy(alpha = .26f)))
                                }
                            }
                        }
                    }
                    Text(descriptions[step], fontSize = 16.sp, lineHeight = 23.sp, color = Slate700)
                    PermissionGroup(step, usageAccessGranted, overlayGranted, accessibilityGuardActive,
                        batteryUnrestricted, deviceAdminActive, onOpenUsageAccess, onOpenOverlay, onOpenAccessibility,
                        onRequestBattery, onGuide = { showRestrictedGuide = true })
                }
            }
            Row(Modifier.fillMaxWidth().padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                if (step > 0) {
                    OutlinedButton(onClick = { step-- }, shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.heightIn(min = 54.dp)) { Text("Back") }
                }
                Button(onClick = { if (step < 2) step++ else onFinish() },
                    shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).heightIn(min = 54.dp)) {
                    Text(if (step == 2) "Finish" else "Continue", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Outlined.ArrowForward, null, modifier = Modifier.size(18.dp))
                }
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
                HorizontalDivider(color = Slate100)
                Text(if (admin) "Uninstall protection is on. You can revoke Device admin in Android Settings."
                    else "For uninstall protection, start a Hard Block or Force Mode and approve Android’s Device admin prompt.",
                    fontSize = 14.sp, lineHeight = 20.sp, color = Slate600, modifier = Modifier.padding(vertical = 14.dp))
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
    val nowMs by if (hardBlockUntilMs > System.currentTimeMillis()) {
        clockUntil(hardBlockUntilMs)
    } else {
        remember { mutableLongStateOf(0L) }
    }
    val remaining = (hardBlockUntilMs - nowMs).coerceAtLeast(0L)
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
                .background(if (locked) Red50.copy(alpha = 0.65f) else colors.surface)
                .clickable(enabled = !locked, onClick = edit)
                .padding(horizontal = 16.dp, vertical = 12.dp),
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
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                locked -> colors.error
                                active -> colors.primary
                                else -> colors.outlineVariant
                            }
                        )
                )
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
                        remaining > 0 -> "Hard locked · " + formatDurationMs(remaining)
                        protected -> "Locked by Hard Mode"
                        limit > 0 -> "$category · $used/$limit min"
                        else -> category
                    },
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = if (locked) colors.error else colors.onSurfaceVariant,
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
                    tint = colors.error,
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
private fun RuleIcon(label: String, pkg: String?) {
    val pm = androidx.compose.ui.platform.LocalContext.current.packageManager
    val cached = remember(pkg) { pkg?.let { ruleIconCache.get(it) } }
    val icon by produceState(cached, pkg) {
        if (pkg != null && value == null) {
            value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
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
    val bitmap = icon
    if (bitmap != null) Image(bitmap, null, Modifier.size(40.dp))
    else Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp))
        .background(Color(colors[Math.floorMod(label.hashCode(), colors.size)])), Alignment.Center) {
        Text(label.removePrefix("www.").take(1).uppercase(), fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
    }
}
