package com.siteshield.blocker.admin

import android.app.admin.DeviceAdminReceiver
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import com.siteshield.blocker.data.ForceModePrefs

class ShieldDeviceAdminReceiver : DeviceAdminReceiver() {

    companion object {
        fun getComponentName(context: Context): ComponentName {
            return ComponentName(context.applicationContext, ShieldDeviceAdminReceiver::class.java)
        }

        fun isAdminActive(context: Context): Boolean {
            val dpm = context.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
            return dpm.isAdminActive(getComponentName(context))
        }

        /**
         * Safely removes Device Admin ONLY after both Force Mode and all active Hard Blocks have expired.
         */
        fun releaseAdminIfPeriodEnded(context: Context): Boolean {
            if (ForceModePrefs.isAnyLockActive(context)) return false
            val dpm = context.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
            val component = getComponentName(context)
            if (dpm.isAdminActive(component)) {
                dpm.removeActiveAdmin(component)
            }
            return true
        }

        fun syncAutoReleaseIfUnlocked(context: Context): Boolean {
            if (ForceModePrefs.clearExpiredLocksIfEnded(context)) {
                return releaseAdminIfPeriodEnded(context)
            }
            return false
        }
    }

    override fun onDisableRequested(context: Context, intent: Intent): CharSequence? {
        return if (ForceModePrefs.isAnyLockActive(context)) {
            "Deactivating removes uninstall protection. Your SiteShield timer will continue while installed."
        } else null
    }
}
