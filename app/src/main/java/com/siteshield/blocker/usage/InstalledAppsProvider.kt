package com.siteshield.blocker.usage

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager

data class InstalledAppInfo(
    val name: String,
    val packageName: String
)

object InstalledAppsProvider {

    fun loadLaunchableApps(context: Context): List<InstalledAppInfo> {
        val pm: PackageManager = context.packageManager
        val mainIntent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        val resolved = pm.queryIntentActivities(mainIntent, 0)
        return resolved
            .mapNotNull { info ->
                val pkg = info.activityInfo?.packageName ?: return@mapNotNull null
                if (pkg == context.packageName) return@mapNotNull null
                val label = info.loadLabel(pm)?.toString()?.trim().orEmpty()
                if (label.isBlank()) return@mapNotNull null
                InstalledAppInfo(name = label, packageName = pkg)
            }
            .distinctBy { it.packageName }
            .sortedBy { it.name.lowercase() }
    }
}
