package com.siteshield.blocker.usage

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import com.siteshield.blocker.MainActivity
import com.siteshield.blocker.accessibility.systemManagementPackages
import com.siteshield.blocker.R
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver
import com.siteshield.blocker.data.AppDatabase
import com.siteshield.blocker.data.BlockerRepository
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.ui.BlockScreenDismissal
import com.siteshield.blocker.ui.BlockedItemKind
import com.siteshield.blocker.ui.BlockedOverlayActivity
import com.siteshield.blocker.ui.BlockedScreenRequest
import com.siteshield.blocker.ui.OverlayBlockerWindow
import com.siteshield.blocker.ui.isPermanentlyForceBlocked
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Primary 100% VPN-Free & Accessibility-Free Foreground App & Force Guard:
 * - Never touches Android's VPN slot (your external VPN stays connected 24/7).
 * - Blocks listed native apps immediately using UsageStatsManager + Display Over Other Apps.
 * - Never interferes with Play Store or installing new apps/browsers.
 */
class UsageGuardService : Service() {

    companion object {
        const val ACTION_START = "com.siteshield.blocker.START_USAGE_GUARD"
        const val ACTION_STOP = "com.siteshield.blocker.STOP_USAGE_GUARD"
        private const val OLD_CHANNEL_ID = "siteshield_usage_guard_channel"
        private const val CHANNEL_ID = "siteshield_usage_guard_silent"
        private const val NOTIFICATION_ID = 1002

        private val _isRunning = MutableStateFlow(false)
        val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var monitorJob: Job? = null
    private lateinit var repository: BlockerRepository

    private val interactive = MutableStateFlow(false)
    private val displayReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            interactive.value = intent.action == Intent.ACTION_SCREEN_ON
        }
    }

    override fun onCreate() {
        super.onCreate()
        registerReceiver(displayReceiver, IntentFilter().apply {
            addAction(Intent.ACTION_SCREEN_ON)
            addAction(Intent.ACTION_SCREEN_OFF)
        })
        interactive.value = getSystemService(PowerManager::class.java).isInteractive
        repository = BlockerRepository(AppDatabase.getInstance(applicationContext))
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP -> {
                if (ForceModePrefs.isAnyLockActive(applicationContext) &&
                    !UsageTracker.isAccessibilityGuardEnabled(applicationContext)
                ) {
                    return START_STICKY
                }
                stopGuard()
                return START_NOT_STICKY
            }
            else -> {
                if (UsageTracker.isAccessibilityGuardEnabled(applicationContext)) {
                    stopGuard()
                    return START_NOT_STICKY
                }
                startGuard()
                return START_STICKY
            }
        }
    }

    private fun startGuard() {
        if (_isRunning.value) return
        if (!UsageTracker.hasUsageAccessPermission(this) ||
            UsageTracker.isAccessibilityGuardEnabled(this)
        ) {
            stopSelf()
            return
        }
        createNotificationChannel()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(
                NOTIFICATION_ID,
                buildNotification(),
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            startForeground(NOTIFICATION_ID, buildNotification())
        }
        _isRunning.value = true

        monitorJob = scope.launch {
            val usm = getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
            val enabledApps = repository.enabledApps(this)
            val event = UsageEvents.Event()
            var visit = ForegroundVisit()
            var lastBlockedTimestamp = 0L
            var lastQueryEnd = System.currentTimeMillis() - 2 * 60 * 60_000L

            while (isActive && _isRunning.value) {
                try {
                    ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(applicationContext)
                    if (!interactive.value) {
                        // Keep the final lock expiry check, without polling UsageStats while asleep.
                        val remaining = ForceModePrefs.getEffectiveLockRemainingMillis(applicationContext)
                        if (remaining > 0L) {
                            withTimeoutOrNull(remaining) { interactive.first { it } }
                        } else {
                            interactive.first { it }
                        }
                        continue
                    }
                    if (enabledApps.value.isEmpty()) {
                        // Wake immediately for a new rule, and still release expired admin locks.
                        val remaining = ForceModePrefs.getEffectiveLockRemainingMillis(applicationContext)
                        val waitMs = if (remaining > 0L) minOf(remaining, 30_000L) else 30_000L
                        withTimeoutOrNull(waitMs) { enabledApps.first { it.isNotEmpty() } }
                        visit = ForegroundVisit()
                        lastQueryEnd = System.currentTimeMillis() - 2 * 60 * 60_000L
                        continue
                    }
                    val now = System.currentTimeMillis()
                    if (now < lastQueryEnd) {
                        visit = ForegroundVisit()
                        lastQueryEnd = now - 60_000L
                    }
                    val minLookback = if (visit.packageName == null) 2 * 60 * 60_000L else 15_000L
                    val queryStart = (lastQueryEnd - 500L).coerceAtLeast(now - minLookback)
                    val events = usm.queryEvents(queryStart, now)
                    while (events.hasNextEvent()) {
                        events.getNextEvent(event)
                        if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED) {
                            visit.resumed(event.packageName, event.timeStamp)
                        }
                    }
                    lastQueryEnd = now

                    val pkg = visit.packageName
                    if (!pkg.isNullOrBlank() && BlockScreenDismissal.shouldSuppress(pkg, packageName)) {
                        delay(400L)
                        continue
                    }
                    if (!pkg.isNullOrBlank() && pkg != packageName && pkg !in systemManagementPackages) {
                        // Native Android App Blocking (never interferes with Play Store or installing new apps/browsers;
                        // SiteShield uninstall protection is enforced specifically for SiteShield via Device Admin & Browser Guard)
                        val blockedApp = enabledApps.value[pkg.lowercase()]
                        val elapsed = SystemClock.elapsedRealtime()
                        if (blockedApp != null &&
                            !BlockedOverlayActivity.isForeground &&
                            !OverlayBlockerWindow.isShowing &&
                            elapsed - lastBlockedTimestamp > 1100L &&
                            repository.shouldBlockApp(applicationContext, blockedApp)
                        ) {
                            lastBlockedTimestamp = elapsed
                            visit.recordOnce { scope.launch { repository.recordAppIntercept(blockedApp) } }
                            launchOverlay(
                                host = blockedApp.name,
                                rule = blockedApp.packageName,
                                isForceTamper = false,
                                itemHardBlockUntilMs = blockedApp.hardBlockUntilMs,
                                sourcePackage = pkg,
                                blockKind = BlockedItemKind.APP.wireValue,
                                permanentlyBlocked = isPermanentlyForceBlocked(
                                    blockedApp.forceLocked,
                                    blockedApp.hardBlockUntilMs,
                                    System.currentTimeMillis()
                                )
                            )
                        }
                    }
                } catch (_: SecurityException) {
                    // Usage Access can be revoked while the service is running.
                    if (!UsageTracker.hasUsageAccessPermission(this@UsageGuardService)) {
                        stopSelf()
                        break
                    }
                } catch (e: RuntimeException) {
                    if (!isActive) throw e
                    android.util.Log.w("UsageGuard", "Foreground check failed", e)
                    delay(1_000L)
                }
                delay(400L)
            }
        }
    }

    private fun launchOverlay(
        host: String,
        rule: String,
        isForceTamper: Boolean,
        itemHardBlockUntilMs: Long = 0L,
        sourcePackage: String,
        blockKind: String = if (isForceTamper) {
            BlockedItemKind.FORCE_MODE.wireValue
        } else {
            BlockedItemKind.APP.wireValue
        },
        permanentlyBlocked: Boolean = false
    ) {
        val requestId = BlockedScreenRequest.begin()
        val blockIntent = Intent(applicationContext, BlockedOverlayActivity::class.java).apply {
            addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP or
                    Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            )
            putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, host)
            putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, rule)
            putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, isForceTamper)
            putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, itemHardBlockUntilMs)
            putExtra(BlockedOverlayActivity.EXTRA_BLOCK_KIND, blockKind)
            putExtra(BlockedOverlayActivity.EXTRA_IS_PERMANENTLY_BLOCKED, permanentlyBlocked)
            putExtra(BlockedOverlayActivity.EXTRA_SOURCE_PACKAGE, sourcePackage)
            putExtra(BlockedOverlayActivity.EXTRA_RETURN_TO_HOME, true)
            putExtra(BlockedOverlayActivity.EXTRA_PRESENTATION_ID, requestId)
        }
        startActivity(blockIntent)
        // Fallback for OEMs (e.g., Xiaomi MIUI / HyperOS) that silently block background startActivity()
        // unless "Display pop-up windows while running in the background" is enabled.
        scope.launch {
            delay(250L)
            if (!BlockedOverlayActivity.isForeground &&
                VpnCoexistenceHelper.hasOverlayPermission(applicationContext) &&
                BlockedScreenRequest.shouldShowFallback(requestId)
            ) {
                OverlayBlockerWindow.show(
                    context = applicationContext,
                    blockedHost = host,
                    isForceTamper = isForceTamper,
                    itemHardBlockUntilMs = itemHardBlockUntilMs,
                    blockKind = blockKind,
                    permanentlyBlocked = permanentlyBlocked,
                    sourcePackage = sourcePackage,
                    returnToHome = true,
                    presentationId = requestId
                )
            }
        }
    }

    private fun stopGuard() {
        _isRunning.value = false
        monitorJob?.cancel()
        OverlayBlockerWindow.dismiss(applicationContext)
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() {
        stopGuard()
        scope.cancel()
        unregisterReceiver(displayReceiver)
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)
            manager.deleteNotificationChannel(OLD_CHANNEL_ID)
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Background App Guard",
                NotificationManager.IMPORTANCE_MIN
            ).apply {
                description = "Required by Android while App Blocker runs in the background"
                setShowBadge(false)
                lockscreenVisibility = Notification.VISIBILITY_SECRET
            }
            manager.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(): Notification {
        val openIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("SiteShield Protection Active")
            .setContentText("Background guard running")
            .setSmallIcon(R.drawable.ic_stat_siteshield)
            .setOngoing(true)
            .setSilent(true)
            .setPriority(NotificationCompat.PRIORITY_MIN)
            .setVisibility(NotificationCompat.VISIBILITY_SECRET)
            .setContentIntent(openIntent)
            .build()
    }
}
