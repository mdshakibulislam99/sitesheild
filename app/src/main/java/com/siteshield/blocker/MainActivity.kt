package com.siteshield.blocker

import android.Manifest
import android.app.admin.DevicePolicyManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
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
import androidx.compose.ui.graphics.toArgb
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.siteshield.blocker.accessibility.BrowserAccessibilityService
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.security.BiometricAuthManager
import com.siteshield.blocker.security.SecurityPrefs
import com.siteshield.blocker.ui.BlockedOverlayActivity
import com.siteshield.blocker.ui.MainViewModel
import com.siteshield.blocker.ui.SiteShieldApp
import com.siteshield.blocker.ui.theme.SiteShieldTheme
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
    private val forceModeActive = mutableStateOf(false)
    private val forceRemainingText = mutableStateOf("00:00:00")
    private val hardBlockAntiUninstallActive = mutableStateOf(false)
    private val effectiveLockRemainingText = mutableStateOf("00:00:00")
    private val forceRecoveryNote = mutableStateOf("")
    private val biometricLockEnabled = mutableStateOf(true)
    private val forceModeFingerprintRequired = mutableStateOf(true)
    private val settingsFingerprintRequired = mutableStateOf(true)
    private val lockOnBackground = mutableStateOf(true)
    private val deviceCredentialFallback = mutableStateOf(true)
    private val isAppUnlocked = mutableStateOf(false)
    private val biometricError = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ForceModePrefs.reconcileAfterBoot(applicationContext)
        ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(applicationContext)
        DailyResetWorker.enqueue(applicationContext)
        refreshSystemStates()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1001
            )
        }
        isAppUnlocked.value = !com.siteshield.blocker.data.EnginePrefs.isOnboardingCompleted(this) || !biometricLockEnabled.value

        setContent {
            val engineCfg by viewModel.engineConfig.collectAsStateWithLifecycle()
            val darkTheme = when (engineCfg.themeMode) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }

            SideEffect {
                val statusBarBg = if (darkTheme) {
                    androidx.compose.ui.graphics.Color(0xFF0B111C).toArgb()
                } else {
                    androidx.compose.ui.graphics.Color(0xFFF2F4F7).toArgb()
                }
                @Suppress("DEPRECATION")
                window.statusBarColor = statusBarBg
                WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = !darkTheme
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
                    forceModeActive = forceModeActive.value,
                    forceRemainingText = forceRemainingText,
                    hardBlockAntiUninstallActive = hardBlockAntiUninstallActive.value,
                    effectiveLockRemainingText = effectiveLockRemainingText,
                    forceRecoveryNote = forceRecoveryNote.value,
                    biometricLockEnabled = biometricLockEnabled.value,
                    forceModeFingerprintRequired = forceModeFingerprintRequired.value,
                    settingsFingerprintRequired = settingsFingerprintRequired.value,
                    lockOnBackground = lockOnBackground.value,
                    deviceCredentialFallback = deviceCredentialFallback.value,
                    isAppUnlocked = isAppUnlocked.value,
                    biometricError = biometricError.value,
                    onRequestUnlock = { promptAppUnlock() },
                    onToggleBiometricLock = { enable ->
                        guardDisableWithFingerprint(enable, "App Lock") {
                            SecurityPrefs.setAppLockEnabled(this, enable)
                            biometricLockEnabled.value = enable
                        }
                    },
                    onToggleForceModeFingerprint = { required ->
                        guardDisableWithFingerprint(required, "Force Mode Guard") {
                            SecurityPrefs.setForceModeFingerprintRequired(this, required)
                            forceModeFingerprintRequired.value = required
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
                        guardDisableWithFingerprint(allowed, "Device PIN Fallback") {
                            SecurityPrefs.setDeviceCredentialFallbackAllowed(this, allowed)
                            deviceCredentialFallback.value = allowed
                        }
                    },
                    onToggleUsageGuard = { enable ->
                        if (!enable && ForceModePrefs.isAnyLockActive(this)) return@SiteShieldApp
                        if (!enable && SecurityPrefs.isSettingsFingerprintRequired(this)) {
                            BiometricAuthManager.authenticate(
                                activity = this,
                                title = "Verify Fingerprint",
                                subtitle = "Confirm owner identity before pausing App & Force Guard.",
                                onSuccess = { launchUsageGuardService(start = false) }
                            )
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
                    onActivateForceMode = { durationMins, note ->
                        activateForceModeWithFingerprint(durationMins, note) {
                            refreshSystemStates()
                        }
                    },
                    onExtendForceMode = { extraMins ->
                        extendForceModeWithFingerprint(extraMins) {
                            refreshSystemStates()
                        }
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
                    onRequestDeviceAdmin = {
                        if (ForceModePrefs.isAnyLockActive(this)) {
                            withUninstallProtection { refreshSystemStates() }
                        }
                    },
                    onRequestIgnoreBattery = {
                        UsageTracker.openBatteryOptimizationSettings(this)
                    },
                    onPreviewBlockScreen = { previewHost, previewHardBlockUntil ->
                        val previewIntent = Intent(this, BlockedOverlayActivity::class.java).apply {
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
        BiometricAuthManager.authenticate(
            activity = this,
            title = "Verify Fingerprint",
            subtitle = "Confirm owner identity before disabling $label.",
            onSuccess = onApply
        )
    }

    override fun onResume() {
        super.onResume()
        ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(this)
        ShieldDeviceAdminReceiver.releaseAdminIfPeriodEnded(this)
        refreshSystemStates()
        if (usageAccessActive.value) {
            launchUsageGuardService(start = true)
        }
        if (com.siteshield.blocker.data.EnginePrefs.isOnboardingCompleted(this) &&
            biometricLockEnabled.value &&
            !isAppUnlocked.value
        ) {
            promptAppUnlock()
        }
    }

    override fun onStop() {
        super.onStop()
        if (!isChangingConfigurations &&
            com.siteshield.blocker.data.EnginePrefs.isOnboardingCompleted(this) &&
            SecurityPrefs.isAppLockEnabled(this) &&
            SecurityPrefs.isLockOnBackground(this)
        ) {
            isAppUnlocked.value = false
        }
    }

    private fun promptAppUnlock() {
        biometricError.value = null
        val allowFallback = SecurityPrefs.isDeviceCredentialFallbackAllowed(this) ||
            (!BiometricAuthManager.hasBiometricEnrolled(this) && BiometricAuthManager.isDeviceSecure(this))
        if (!BiometricAuthManager.canAuthenticate(this, allowFallback)) {
            isAppUnlocked.value = true
            return
        }
        BiometricAuthManager.authenticate(
            activity = this,
            title = "Unlock SiteShield",
            subtitle = "Use your fingerprint, face, PIN, or pattern to open SiteShield.",
            allowDeviceCredential = allowFallback,
            onSuccess = {
                biometricError.value = null
                isAppUnlocked.value = true
            },
            onError = { msg ->
                biometricError.value = msg
            }
        )
    }

    fun activateForceModeWithFingerprint(
        durationMinutes: Long,
        recoveryNote: String,
        onActivated: () -> Unit
    ) {
        val runActivation = {
            ForceModePrefs.activateForceMode(this, durationMinutes, recoveryNote)
            forceModeActive.value = true
            forceRemainingText.value = ForceModePrefs.formatRemaining(this)
            forceRecoveryNote.value = recoveryNote

            if (UsageTracker.hasUsageAccessPermission(this)) {
                launchUsageGuardService(start = true)
            }
            onActivated()
        }

        if (!SecurityPrefs.isForceModeFingerprintRequired(this)) {
            withUninstallProtection(runActivation)
            return
        }

        BiometricAuthManager.authenticate(
            activity = this,
            title = "Verify Identity for Force Mode",
            subtitle = "Confirm your timed commitment. Android Device Admin approval is also required.",
            allowDeviceCredential = true,
            onSuccess = { withUninstallProtection(runActivation) }
        )
    }

    fun extendForceModeWithFingerprint(extraMinutes: Long, onExtended: () -> Unit) {
        if (!SecurityPrefs.isForceModeFingerprintRequired(this)) {
            withUninstallProtection {
                ForceModePrefs.extendForceMode(this, extraMinutes)
                onExtended()
            }
            return
        }
        BiometricAuthManager.authenticate(
            activity = this,
            title = "Verify Identity to Extend Lock",
            subtitle = "Use fingerprint, face, PIN, or pattern before extending Force Mode duration.",
            allowDeviceCredential = true,
            onSuccess = {
                withUninstallProtection {
                    ForceModePrefs.extendForceMode(this, extraMinutes)
                    onExtended()
                }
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
            allowDeviceCredential = true,
            requireVerification = true,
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
        forceModeActive.value = ForceModePrefs.isForceModeActive(this)
        forceRemainingText.value = ForceModePrefs.formatRemaining(this)
        hardBlockAntiUninstallActive.value = ForceModePrefs.isHardBlockLockActive(this)
        effectiveLockRemainingText.value = ForceModePrefs.formatEffectiveLockRemaining(this)
        forceRecoveryNote.value = ForceModePrefs.getRecoveryNote(this)
        biometricLockEnabled.value = SecurityPrefs.isAppLockEnabled(this)
        forceModeFingerprintRequired.value = SecurityPrefs.isForceModeFingerprintRequired(this)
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

    private fun isBrowserGuardEnabled(): Boolean {
        val enabledServices = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        val expectedComponent = "$packageName/${BrowserAccessibilityService::class.java.name}"
        val splitter = TextUtils.SimpleStringSplitter(':')
        splitter.setString(enabledServices)
        while (splitter.hasNext()) {
            if (splitter.next().equals(expectedComponent, ignoreCase = true)) {
                return true
            }
        }
        return false
    }

    private fun launchUsageGuardService(start: Boolean) {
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
