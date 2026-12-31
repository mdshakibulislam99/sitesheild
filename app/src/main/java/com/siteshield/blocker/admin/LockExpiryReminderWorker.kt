package com.siteshield.blocker.admin

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.siteshield.blocker.MainActivity
import com.siteshield.blocker.R
import com.siteshield.blocker.data.ForceModePrefs
import java.util.concurrent.TimeUnit

/**
 * Notifies the user 2 days before an active Force Mode or Hard Block lock expires
 * so they can extend it (up to the 30-day maximum) if desired.
 */
class LockExpiryReminderWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        val remaining = ForceModePrefs.getEffectiveLockRemainingMillis(applicationContext)
        if (remaining <= 0L) return Result.success()

        if (remaining > REMINDER_LEAD_MS + 60_000L) {
            schedule(applicationContext)
            return Result.success()
        }

        showExpiryNotification(applicationContext, remaining)
        return Result.success()
    }

    private fun showExpiryNotification(context: Context, remainingMs: Long) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Lock Expiry Reminders",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Reminds you 2 days before Hard Block or Force Mode expires."
        }
        manager.createNotificationChannel(channel)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val remainingText = ForceModePrefs.formatMillis(remainingMs)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_siteshield)
            .setContentTitle("Protection lock expires in 2 days")
            .setContentText("Ends in $remainingText. Tap to extend up to 30 days.")
            .setStyle(
                NotificationCompat.BigTextStyle().bigText(
                    "Your Force Mode / Hard Block protection ends in $remainingText. Open SiteShield to extend it (up to 30 days max) if you want to stay locked."
                )
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(NOTIFICATION_ID, notification)
    }

    companion object {
        private const val WORK_NAME = "siteshield-lock-expiry-reminder"
        private const val CHANNEL_ID = "siteshield_lock_expiry"
        private const val NOTIFICATION_ID = 4202
        const val REMINDER_LEAD_MS = 2L * 24L * 60L * 60L * 1000L

        fun schedule(context: Context) {
            val remaining = ForceModePrefs.getEffectiveLockRemainingMillis(context)
            val wm = WorkManager.getInstance(context.applicationContext)
            val delayMs = ForceModePrefs.computeReminderDelayMs(remaining, REMINDER_LEAD_MS)
            if (delayMs == null) {
                wm.cancelUniqueWork(WORK_NAME)
                return
            }
            val work = OneTimeWorkRequestBuilder<LockExpiryReminderWorker>()
                .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
                .build()
            wm.enqueueUniqueWork(WORK_NAME, ExistingWorkPolicy.REPLACE, work)
        }
    }
}
