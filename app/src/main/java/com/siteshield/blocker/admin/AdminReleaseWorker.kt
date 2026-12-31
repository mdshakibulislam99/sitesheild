package com.siteshield.blocker.admin

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.siteshield.blocker.data.ForceModePrefs
import java.util.concurrent.TimeUnit

/** Backup expiry check when the app and foreground guard are both closed. */
class AdminReleaseWorker(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        if (ForceModePrefs.isAnyLockActive(applicationContext)) {
            schedule(applicationContext)
        } else {
            ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(applicationContext)
        }
        return Result.success()
    }

    companion object {
        fun schedule(context: Context) {
            val delay = ForceModePrefs.getEffectiveLockRemainingMillis(context)
            val work = OneTimeWorkRequestBuilder<AdminReleaseWorker>()
                .setInitialDelay(delay + 1000L, TimeUnit.MILLISECONDS)
                .build()
            WorkManager.getInstance(context).enqueueUniqueWork(
                "siteshield-admin-release", ExistingWorkPolicy.REPLACE, work
            )
            LockExpiryReminderWorker.schedule(context)
        }
    }
}
