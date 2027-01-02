package com.siteshield.blocker

import android.Manifest
import android.app.admin.DevicePolicyManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import com.siteshield.blocker.admin.AdminReleaseWorker
import com.siteshield.blocker.admin.ProtectionConsent
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.security.BiometricAuthManager
import com.siteshield.blocker.security.SecurityPrefs
import com.siteshield.blocker.ui.BlockedOverlayActivity
import com.siteshield.blocker.ui.MainViewModel
import com.siteshield.blocker.ui.SiteShieldApp
import com.siteshield.blocker.ui.theme.SiteShieldTheme
import com.siteshield.blocker.ui.theme.applySiteShieldSystemBars
import com.siteshield.blocker.usage.DailyResetWorker
import com.siteshield.blocker.usage.UsageGuardService
import com.siteshield.blocker.usage.UsageTracker
import com.siteshield.blocker.usage.VpnCoexistenceHelper
import kotlinx.coroutines.delay

class MainActivity : FragmentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private val accessibilityActive = mutableStateOf(false)
    private val usageAccessActive = mutableStateOf(false)
    private val overlayActive = mutableStateOf(false)
    private val deviceAdminActive = mutableStateOf(false)
    private val batteryUnrestricted = mutableStateOf(false)
    private var notificationRequestSent = false
    private val notificationsActive = mutableStateOf(true)
    private val forceModeActive = mutableStateOf(false)
    private val forceRemainingText = mutableStateOf("00:00:00")
    private val hardBlockAntiUninstallActive = mutableStateOf(false)
    private val effectiveLockRemainingText = mutableStateOf("00:00:00")
    private val biometricLockEnabled = mutableStateOf(true)
    private val settingsFingerprintRequired = mutableStateOf(true)
    private val lockOnBackground = mutableStateOf(true)
    private val deviceCredentialFallback = mutableStateOf(true)
    private val isAppUnlocked = mutableStateOf(false)
    private val biometricError = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        ForceModePrefs.reconcileAfterBoot(applicationContext)
        ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(applicationContext)
        DailyResetWorker.enqueue(applicationContext)
        refreshSystemStates()
        isAppUnlocked.value = !biometricLockEnabled.value

        setContent {
            val engineCfg by viewModel.engineConfig.collectAsStateWithLifecycle()
            val darkTheme = when (engineCfg.themeMode) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }

            SideEffect {
                window.applySiteShieldSystemBars(darkTheme)
            }

            val accessibilityConnected by com.siteshield.blocker.accessibility.BrowserAccessibilityService.connectedState.collectAsStateWithLifecycle()
            LaunchedEffect(accessibilityConnected) {
                refreshSystemStates()
            }

            val needsLockTicker = forceModeActive.value || hardBlockAntiUninstallActive.value
            LaunchedEffect(needsLockTicker) {
                if (!needsLockTicker) return@LaunchedEffect
                lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    while (forceModeActive.value || hardBlockAntiUninstallActive.value) {
                        if (ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(this@MainActivity)) {
                            deviceAdminActive.value = ShieldDeviceAdminReceiver.isAdminActive(this@MainActivity)
                        }
                        val force = ForceModePrefs.getRemainingMillis(this@MainActivity)
                        val hard = ForceModePrefs.getHardBlockRemainingMillis(this@MainActivity)
                        forceModeActive.value = force > 0L
                        hardBlockAntiUninstallActive.value = hard > 0L
                        forceRemainingText.value = ForceModePrefs.formatMillis(force)
                        effectiveLockRemainingText.value = ForceModePrefs.formatMillis(maxOf(force, hard))
                        delay(1000L)
                    }
                }
            }

            SiteShieldTheme(darkTheme = darkTheme) {
                SiteShieldApp(
                    viewModel = viewModel,
                    accessibilityGuardActive = accessibilityActive.value,
                    usageAccessGranted = usageAccessActive.value,
                    overlayGranted = overlayActive.value,
                    deviceAdminActive = deviceAdminActive.value,
                    batteryUnrestricted = batteryUnrestricted.value,
                    notificationsGranted = notificationsActive.value,
                    forceModeActive = forceModeActive.value,
                    forceRemainingText = forceRemainingText,
                    hardBlockAntiUninstallActive = hardBlockAntiUninstallActive.value,
                    effectiveLockRemainingText = effectiveLockRemainingText,
                    biometricLockEnabled = biometricLockEnabled.value,
                    settingsFingerprintRequired = settingsFingerprintRequired.value,
                    lockOnBackground = lockOnBackground.value,
                    deviceCredentialFallback = deviceCredentialFallback.value,
                    isAppUnlocked = isAppUnlocked.value,
                    biometricError = biometricError.value,
                    onProtectedChange = ::guardRuleChange,
                    onRequestUnlock = { promptAppUnlock() },
                    onToggleBiometricLock = { enable ->
                        verifyOwner("Confirm the App Lock change.") {
                            SecurityPrefs.setAppLockEnabled(this, enable)
                            biometricLockEnabled.value = enable
                            updateCaptureProtection(enable)
                        }
                    },
                    onToggleSettingsFingerprint = { required ->
                        guardDisableWithFingerprint(required, "Protection Rules Guard") {
                            SecurityPrefs.setSettingsFingerprintRequired(this, required)
                            settingsFingerprintRequired.value = required
                        }
                    },
                    onToggleLockOnBackground = { enabled ->
                        guardDisableWithFingerprint(enabled, "Auto-Lock on Background") {
                            SecurityPrefs.setLockOnBackground(this, enabled)
                            lockOnBackground.value = enabled
                        }
                    },
                    onToggleDeviceFallback = { allowed ->
                        verifyOwner("Confirm the device PIN fallback change.", allowPin = false) {
                            SecurityPrefs.setDeviceCredentialFallbackAllowed(this, allowed)
                            deviceCredentialFallback.value = allowed
                        }
                    },
                    onToggleUsageGuard = { enable ->
                        if (!enable && ForceModePrefs.isAnyLockActive(this)) return@SiteShieldApp
                        if (!enable && SecurityPrefs.isSettingsFingerprintRequired(this)) {
                            verifyOwner("Confirm before pausing App Guard.") {
                                if (!ForceModePrefs.isAnyLockActive(this)) launchUsageGuardService(start = false)
                            }
                            return@SiteShieldApp
                        }
                        if (enable && !UsageTracker.hasUsageAccessPermission(this)) {
                            UsageTracker.openUsageAccessSettings(this)
                            return@SiteShieldApp
                        }
                        launchUsageGuardService(start = enable)
                        if (enable && !VpnCoexistenceHelper.hasOverlayPermission(this)) {
                            VpnCoexistenceHelper.openOverlayPermissionSettings(this)
                        }
                    },
                    onVerifyFingerprintForHardBlock = { label, durationMins, onVerified, onRejected ->
                        verifyFingerprintForHardBlock(label, durationMins, onVerified, onRejected)
                    },
                    onReleaseDeviceAdmin = {
                        releaseDeviceAdminAfterPeriod()
                    },
                    onOpenAccessibilitySettings = {
                        startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                    },
                    onOpenAppInfoRestrictedSettings = {
                        VpnCoexistenceHelper.openAppInfoForRestrictedSettings(this)
                    },
                    onOpenOverlaySettings = {
                        VpnCoexistenceHelper.openOverlayPermissionSettings(this)
                    },
                    onOpenPrivateDnsSettings = {
                        VpnCoexistenceHelper.openPrivateDnsSettings(this)
                    },
                    onOpenUsageAccessSettings = {
                        UsageTracker.openUsageAccessSettings(this)
                    },
                    onOpenNotificationSettings = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                            !notificationRequestSent &&
                            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                        ) {
                            notificationRequestSent = true
                            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
                        } else {
                            startActivity(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                                putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
                            })
                        }
                    },
                    onRequestDeviceAdmin = {
                        if (ForceModePrefs.isAnyLockActive(this)) {
                            withUninstallProtection { refreshSystemStates() }
                        }
                    },
                    onRequestIgnoreBattery = {
                        UsageTracker.openBatteryOptimizationSettings(this)
                    },
                    onPreviewBlockScreen = { previewHost, previewHardBlockUntil, previewKind ->
                        val previewIntent = Intent(this, BlockedOverlayActivity::class.java).apply {
                            putExtra(BlockedOverlayActivity.EXTRA_BLOCK_KIND, previewKind)
                            putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, previewHost)
                            putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, previewHost)
                            putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false)
                            putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, previewHardBlockUntil)
                            putExtra(BlockedOverlayActivity.EXTRA_IS_PREVIEW, true)
                        }
                        startActivity(previewIntent)
                    }
                )
            }
        }
    }

    private fun guardDisableWithFingerprint(enabling: Boolean, label: String, onApply: () -> Unit) {
        if (enabling) {
            onApply()
            return
        }
        verifyOwner("Confirm before disabling $label.", action = onApply)
    }

    private fun guardRuleChange(action: () -> Unit) {
        if (SecurityPrefs.isSettingsFingerprintRequired(this)) {
            verifyOwner("Confirm this protected change.", action = action)
        } else action()
    }

    private fun verifyOwner(
        message: String,
        allowPin: Boolean = SecurityPrefs.isDeviceCredentialFallbackAllowed(this),
        action: () -> Unit
    ) {
        if (!BiometricAuthManager.canAuthenticate(this, allowPin)) {
            android.app.AlertDialog.Builder(this)
                .setTitle("Verification needed")
                .setMessage(if (allowPin)
                    "This change is protected. Set up a device PIN, password, pattern or biometrics in Android settings, then try again."
                    else "This change requires biometrics. Enroll a fingerprint or face in Android settings, then try again.")
                .setPositiveButton("Open settings") { _, _ ->
                    val intent = Intent(Settings.ACTION_SECURITY_SETTINGS)
                    startActivity(if (intent.resolveActivity(packageManager) != null) intent else Intent(Settings.ACTION_SETTINGS))
                }
                .setNegativeButton("Cancel", null)
                .show()
            return
        }
        BiometricAuthManager.authenticate(this, "Verify identity", message,
            allowDeviceCredential = allowPin, onSuccess = action,
            onError = { Toast.makeText(this, it, Toast.LENGTH_LONG).show() })
    }

    private fun updateCaptureProtection(enabled: Boolean) {
        val secure = android.view.WindowManager.LayoutParams.FLAG_SECURE
        if (enabled) window.addFlags(secure) else window.clearFlags(secure)
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshUsageDay()
        ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(this)
        ShieldDeviceAdminReceiver.releaseAdminIfPeriodEnded(this)
        refreshSystemStates()
        if (usageAccessActive.value) {
            launchUsageGuardService(start = true)
        }
        if (biometricLockEnabled.value &&
            !isAppUnlocked.value
        ) {
            promptAppUnlock()
        }
    }

    override fun onStop() {
        super.onStop()
        if (!isChangingConfigurations &&
            SecurityPrefs.isAppLockEnabled(this) &&
            SecurityPrefs.isLockOnBackground(this)
        ) {
            isAppUnlocked.value = false
        }
    }

    private fun promptAppUnlock() {
        biometricError.value = null
        BiometricAuthManager.authenticate(
            activity = this,
            title = "Unlock SiteShield",
            subtitle = "Use your fingerprint, face, PIN, or pattern to open SiteShield.",
            onSuccess = {
                biometricError.value = null
                isAppUnlocked.value = true
            },
            onError = { msg ->
                biometricError.value = msg
            }
        )
    }

    /**
     * Mandatory owner verification before activating a timed Hard Block.
     * Supports Fingerprint, Face Unlock, PIN, Pattern, or Password automatically.
     * Without device verification, Hard Block CANNOT be turned on.
     * Device admin consent must also succeed before starting the timer.
     */
    fun verifyFingerprintForHardBlock(
        label: String,
        durationMinutes: Int,
        onVerified: () -> Unit,
        onRejected: (String) -> Unit
    ) {
        BiometricAuthManager.authenticate(
            activity = this,
            title = "Verify Identity to Hard Block",
            subtitle = "Confirm Hard Block for $label. Android Device Admin approval is also required.",
            onSuccess = {
                withUninstallProtection {
                    val until = System.currentTimeMillis() + durationMinutes.coerceAtLeast(1) * 60_000L
                    ForceModePrefs.registerHardBlockLockUntil(this, until)
                    onVerified()
                    refreshSystemStates()
                    if (UsageTracker.hasUsageAccessPermission(this)) {
                        launchUsageGuardService(start = true)
                    }
                }
            },
            onError = { err ->
                onRejected(err)
            }
        )
    }

    private fun refreshSystemStates() {
        accessibilityActive.value = isBrowserGuardEnabled()
        usageAccessActive.value = UsageTracker.hasUsageAccessPermission(this)
        overlayActive.value = VpnCoexistenceHelper.hasOverlayPermission(this)
        deviceAdminActive.value = ShieldDeviceAdminReceiver.isAdminActive(this)
        batteryUnrestricted.value = UsageTracker.isBatteryUnrestricted(this)
        notificationsActive.value = androidx.core.app.NotificationManagerCompat.from(this).areNotificationsEnabled()
        forceModeActive.value = ForceModePrefs.isForceModeActive(this)
        forceRemainingText.value = ForceModePrefs.formatRemaining(this)
        hardBlockAntiUninstallActive.value = ForceModePrefs.isHardBlockLockActive(this)
        effectiveLockRemainingText.value = ForceModePrefs.formatEffectiveLockRemaining(this)
        biometricLockEnabled.value = SecurityPrefs.isAppLockEnabled(this)
        updateCaptureProtection(biometricLockEnabled.value)
        settingsFingerprintRequired.value = SecurityPrefs.isSettingsFingerprintRequired(this)
        lockOnBackground.value = SecurityPrefs.isLockOnBackground(this)
        deviceCredentialFallback.value = SecurityPrefs.isDeviceCredentialFallbackAllowed(this)
    }

    private val consent = ProtectionConsent()
    private val adminPrompt = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val active = ShieldDeviceAdminReceiver.isAdminActive(this)
        deviceAdminActive.value = active
        if (!consent.complete(result.resultCode == RESULT_OK, active)) {
            // The owner declined, or Android recreated the Activity during the prompt.
            if (active) ShieldDeviceAdminReceiver.releaseAdminIfPeriodEnded(this)
            Toast.makeText(this, "Setup cancelled. No timer was started or extended.", Toast.LENGTH_LONG).show()
        }
    }

    private fun withUninstallProtection(activate: () -> Unit) {
        val active = ShieldDeviceAdminReceiver.isAdminActive(this)
        deviceAdminActive.value = active
        consent.request(active, launch = {
            val intent = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN).apply {
                putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, ShieldDeviceAdminReceiver.getComponentName(this@MainActivity))
                putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION, getString(R.string.device_admin_description))
            }
            try {
                adminPrompt.launch(intent)
            } catch (error: RuntimeException) {
                consent.complete(false, false)
                Toast.makeText(this, "Device admin is unavailable. No timer was changed.", Toast.LENGTH_LONG).show()
            }
        }) {
            activate()
            AdminReleaseWorker.schedule(applicationContext)
        }
    }

    fun releaseDeviceAdminAfterPeriod(): Boolean {
        val released = ShieldDeviceAdminReceiver.releaseAdminIfPeriodEnded(this)
        refreshSystemStates()
        return released
    }

    private fun isBrowserGuardEnabled(): Boolean = UsageTracker.isAccessibilityGuardEnabled(this)

    private fun launchUsageGuardService(start: Boolean) {
        if (start && isBrowserGuardEnabled()) {
            if (UsageGuardService.isRunning.value) {
                startService(Intent(this, UsageGuardService::class.java).apply {
                    action = UsageGuardService.ACTION_STOP
                })
            }
            return
        }
        if (!start && !UsageGuardService.isRunning.value) return
        val intent = Intent(this, UsageGuardService::class.java).apply {
            action = if (start) UsageGuardService.ACTION_START else UsageGuardService.ACTION_STOP
        }
        if (start && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
    }
}
