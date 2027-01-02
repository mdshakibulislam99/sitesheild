package com.siteshield.blocker.usage

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.siteshield.blocker.data.AppDatabase
import com.siteshield.blocker.data.BlockerRepository
import java.util.Calendar
import java.util.concurrent.TimeUnit

class DailyResetWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val repository = BlockerRepository(AppDatabase.getInstance(applicationContext))
        repository.ensureUsageDay(applicationContext)
        AppDatabase.getInstance(applicationContext).blockedSiteDao()
            .deleteLogsBefore(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(30))
        return Result.success()
    }

    companion object {
        private const val WORK_NAME = "siteshield_midnight_allowance_reset"

        fun enqueue(context: Context) {
            val now = Calendar.getInstance()
            val nextMidnight = Calendar.getInstance().apply {
                add(Calendar.DAY_OF_YEAR, 1)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val initialDelayMs = (nextMidnight.timeInMillis - now.timeInMillis).coerceAtLeast(60_000L)

            val request = PeriodicWorkRequestBuilder<DailyResetWorker>(24, TimeUnit.HOURS)
                .setInitialDelay(initialDelayMs, TimeUnit.MILLISECONDS)
                .build()

            WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }
}
