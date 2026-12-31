package com.siteshield.blocker.ui.theme

import android.graphics.Color
import android.os.Build
import android.view.Window
import androidx.core.view.WindowCompat

internal fun Window.applySiteShieldSystemBars(darkTheme: Boolean) {
    @Suppress("DEPRECATION")
    statusBarColor = Color.TRANSPARENT
    @Suppress("DEPRECATION")
    navigationBarColor = Color.TRANSPARENT

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        isNavigationBarContrastEnforced = false
    }

    WindowCompat.getInsetsController(this, decorView).apply {
        isAppearanceLightStatusBars = !darkTheme
        isAppearanceLightNavigationBars = !darkTheme
    }
}
