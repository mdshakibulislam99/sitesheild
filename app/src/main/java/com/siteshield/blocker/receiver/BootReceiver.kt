package com.siteshield.blocker.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import com.siteshield.blocker.admin.AdminReleaseWorker
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.usage.DailyResetWorker
import com.siteshield.blocker.usage.UsageGuardService
import com.siteshield.blocker.usage.UsageTracker

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        DailyResetWorker.enqueue(context)
        ForceModePrefs.reconcileAfterBoot(context)
        ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(context)
        if (ForceModePrefs.isAnyLockActive(context)) {
            AdminReleaseWorker.schedule(context)
        }
        if (!EnginePrefs.isStartOnBoot(context) && !ForceModePrefs.isAnyLockActive(context)) return

        // Start foreground App Guard only if Usage Access is granted and Browser Guard (Accessibility) isn't already active
        if (UsageTracker.hasUsageAccessPermission(context) &&
            !UsageTracker.isAccessibilityGuardEnabled(context)
        ) {
            val guardIntent = Intent(context, UsageGuardService::class.java).apply {
                action = UsageGuardService.ACTION_START
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(guardIntent)
            } else {
                context.startService(guardIntent)
            }
        }
    }
}
