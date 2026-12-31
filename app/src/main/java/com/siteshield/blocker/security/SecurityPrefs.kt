package com.siteshield.blocker.security

import android.content.Context
import com.siteshield.blocker.data.DefaultSeedData

object SecurityPrefs {
    private const val PREFS_NAME = "siteshield_security_prefs"
    private const val KEY_APP_LOCK = "fingerprint_app_lock_enabled"
    private const val KEY_FORCE_MODE_GUARD = "require_fingerprint_for_force_mode"
    private const val KEY_SETTINGS_GUARD = "require_fingerprint_for_settings"
    private const val KEY_DEVICE_FALLBACK = "allow_device_credential_fallback"
    private const val KEY_LOCK_ON_BG = "lock_on_background"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isAppLockEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_APP_LOCK, DefaultSeedData.FINGERPRINT_APP_LOCK_ENABLED)

    fun isForceModeFingerprintRequired(context: Context): Boolean =
        prefs(context).getBoolean(KEY_FORCE_MODE_GUARD, DefaultSeedData.REQUIRE_FINGERPRINT_FOR_FORCE_MODE)

    fun isSettingsFingerprintRequired(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SETTINGS_GUARD, DefaultSeedData.REQUIRE_FINGERPRINT_FOR_SETTINGS)

    fun isDeviceCredentialFallbackAllowed(context: Context): Boolean =
        prefs(context).getBoolean(KEY_DEVICE_FALLBACK, DefaultSeedData.ALLOW_DEVICE_CREDENTIAL_FALLBACK)

    fun isLockOnBackground(context: Context): Boolean =
        prefs(context).getBoolean(KEY_LOCK_ON_BG, DefaultSeedData.LOCK_ON_BACKGROUND)

    fun setAppLockEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_APP_LOCK, enabled).apply()
    }

    fun setForceModeFingerprintRequired(context: Context, required: Boolean) {
        prefs(context).edit().putBoolean(KEY_FORCE_MODE_GUARD, required).apply()
    }

    fun setSettingsFingerprintRequired(context: Context, required: Boolean) {
        prefs(context).edit().putBoolean(KEY_SETTINGS_GUARD, required).apply()
    }

    fun setLockOnBackground(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_LOCK_ON_BG, enabled).apply()
    }

    fun setDeviceCredentialFallbackAllowed(context: Context, allowed: Boolean) {
        prefs(context).edit().putBoolean(KEY_DEVICE_FALLBACK, allowed).apply()
    }
}
