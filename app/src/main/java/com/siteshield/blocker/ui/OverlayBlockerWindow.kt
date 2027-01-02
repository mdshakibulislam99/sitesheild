package com.siteshield.blocker.ui

import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.View
import android.view.WindowManager
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import com.siteshield.blocker.accessibility.BrowserAccessibilityService
import com.siteshield.blocker.ui.theme.SiteShieldTheme
import com.siteshield.blocker.data.EnginePrefs

/**
 * WindowManager TYPE_APPLICATION_OVERLAY fallback for devices (such as Xiaomi MIUI / HyperOS)
 * that block background startActivity() calls even when Display Over Other Apps is granted.
 */
internal object OverlayBlockerWindow {
    private val mainHandler = Handler(Looper.getMainLooper())
    // Service windows have no Activity to provide Compose lifecycle and saved state.
    private class OverlayOwner : SavedStateRegistryOwner {
        override val lifecycle = LifecycleRegistry(this)
        private val controller = SavedStateRegistryController.create(this)
        override val savedStateRegistry get() = controller.savedStateRegistry

        init {
            controller.performRestore(null)
            lifecycle.currentState = Lifecycle.State.RESUMED
        }
    }

    private var currentOwner: OverlayOwner? = null
    private var currentView: View? = null

    @Volatile
    var isShowing: Boolean = false
        private set

    fun show(
        context: Context,
        blockedHost: String,
        isForceTamper: Boolean,
        itemHardBlockUntilMs: Long = 0L,
        sourcePackage: String,
        blockKind: String = if (isForceTamper) {
            BlockedItemKind.FORCE_MODE.wireValue
        } else {
            BlockedItemKind.WEBSITE.wireValue
        },
        permanentlyBlocked: Boolean = false,
        returnToHome: Boolean = isForceTamper,
        presentationId: Long = BlockedScreenRequest.NO_ID
    ) {
        val appCtx = context.applicationContext
        if (!Settings.canDrawOverlays(appCtx)) return
        mainHandler.post {
            dismissInternal(appCtx)
            val wm = appCtx.getSystemService(Context.WINDOW_SERVICE) as? WindowManager ?: return@post

            val isDark = when (EnginePrefs.getThemeMode(appCtx)) {
                "dark" -> true
                "light" -> false
                else -> (appCtx.resources.configuration.uiMode and
                    android.content.res.Configuration.UI_MODE_NIGHT_MASK) ==
                    android.content.res.Configuration.UI_MODE_NIGHT_YES
            }
            fun returnToSource() {
                val shouldReturnHome = returnToHome || isForceTamper
                BlockedScreenRequest.dismiss(presentationId)
                val isWebsiteBlock = blockKind == BlockedItemKind.WEBSITE.wireValue || blockKind == BlockedItemKind.KEYWORD.wireValue
                BlockScreenDismissal.returningToSource(
                    sourcePackage,
                    appCtx.packageName,
                    host = blockedHost.takeIf { isWebsiteBlock }
                )
                if (shouldReturnHome) {
                    val homeIntent = Intent(Intent.ACTION_MAIN).apply {
                        addCategory(Intent.CATEGORY_HOME)
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    appCtx.startActivity(homeIntent)
                } else {
                    dismissInternal(appCtx)
                    if (!BrowserAccessibilityService.returnToPreviousScreen()) {
                        val homeIntent = Intent(Intent.ACTION_MAIN).apply {
                            addCategory(Intent.CATEGORY_HOME)
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK
                        }
                        appCtx.startActivity(homeIntent)
                    }
                }
                dismissInternal(appCtx)
            }

            val owner = OverlayOwner()
            val container = ComposeView(appCtx).apply {
                setViewTreeLifecycleOwner(owner)
                setViewTreeSavedStateRegistryOwner(owner)
                isFocusableInTouchMode = true
                setOnKeyListener { _, code, event ->
                    if (code != android.view.KeyEvent.KEYCODE_BACK) false else {
                        if (event.action == android.view.KeyEvent.ACTION_UP) returnToSource()
                        true
                    }
                }
                setContent {
                    SiteShieldTheme(darkTheme = isDark) {
                        BlockedScreen(
                            kind = BlockedItemKind.fromWireValue(blockKind, isForceTamper),
                            subject = blockedHost,
                            permanent = permanentlyBlocked,
                            itemUntil = itemHardBlockUntilMs,
                            customMessage = EnginePrefs.getCustomBlockMessage(appCtx),
                            isPreview = false,
                            isDark = isDark,
                            returnToHome = returnToHome,
                            onReturn = ::returnToSource
                        )
                    }
                }
            }
            val overlayType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                @Suppress("DEPRECATION")
                WindowManager.LayoutParams.TYPE_SYSTEM_ALERT
            }
            val lp = WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT,
                overlayType,
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT
            )
            if (com.siteshield.blocker.security.SecurityPrefs.isAppLockEnabled(appCtx)) {
                lp.flags = lp.flags or WindowManager.LayoutParams.FLAG_SECURE
            }
            try {
                wm.addView(container, lp)
                currentOwner = owner
                currentView = container
                isShowing = true
            } catch (_: RuntimeException) {
                owner.lifecycle.currentState = Lifecycle.State.DESTROYED
                currentView = null
                isShowing = false
            }
        }
    }

    fun dismiss(context: Context) {
        val appCtx = context.applicationContext
        mainHandler.post { dismissInternal(appCtx) }
    }

    private fun dismissInternal(context: Context) {
        val existing = currentView ?: run {
            isShowing = false
            return
        }
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as? WindowManager
        try {
            wm?.removeViewImmediate(existing)
        } catch (_: RuntimeException) {
        } finally {
            currentOwner?.lifecycle?.currentState = Lifecycle.State.DESTROYED
            currentOwner = null
            currentView = null
            isShowing = false
        }
    }
}
