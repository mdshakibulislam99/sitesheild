package com.siteshield.blocker.usage

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

object VpnCoexistenceHelper {

    /**
     * Opens SiteShield's Android App Info screen where Android 13/14/15 users unlock
     * Accessibility for sideloaded APKs (⋮ top-right or scroll to bottom on Xiaomi HyperOS -> Allow restricted settings).
     */
    fun openAppInfoForRestrictedSettings(context: Context) {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:${context.packageName}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    /**
     * Opens Android Network / Private DNS settings for optional DNS-over-TLS filtering.
     */
    fun openPrivateDnsSettings(context: Context) {
        val intent = Intent(Settings.ACTION_WIRELESS_SETTINGS).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            context.startActivity(
                Intent(Settings.ACTION_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
        }
    }

    /**
     * Checks whether "Display over other apps" (SYSTEM_ALERT_WINDOW) is granted.
     * Allows UsageGuardService to pop BlockedOverlayActivity over apps & Force Mode screens
     * on Android 10-15 even when Accessibility is disabled.
     */
    fun hasOverlayPermission(context: Context): Boolean {
        return Settings.canDrawOverlays(context)
    }

    fun openOverlayPermissionSettings(context: Context) {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:${context.packageName}")
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            openAppInfoForRestrictedSettings(context)
        }
    }
}
