package com.siteshield.blocker.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.core.view.WindowCompat
import com.siteshield.blocker.accessibility.BrowserAccessibilityService
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.ui.theme.SiteShieldTheme
import com.siteshield.blocker.ui.theme.applySiteShieldSystemBars

class BlockedOverlayActivity : ComponentActivity() {

    companion object {
        const val EXTRA_BLOCKED_HOST = "extra_blocked_host"
        const val EXTRA_MATCHED_RULE = "extra_matched_rule"
        const val EXTRA_IS_FORCE_TAMPER = "extra_is_force_tamper"
        const val EXTRA_ITEM_HARD_BLOCK_UNTIL = "extra_item_hard_block_until"
        const val EXTRA_IS_PREVIEW = "extra_is_preview"
        const val EXTRA_BLOCK_KIND = "extra_block_kind"
        const val EXTRA_IS_PERMANENTLY_BLOCKED = "extra_is_permanently_blocked"
        const val EXTRA_SOURCE_PACKAGE = "extra_source_package"
        const val EXTRA_RETURN_TO_HOME = "extra_return_to_home"
        const val EXTRA_PRESENTATION_ID = "extra_presentation_id"

        @Volatile
        var isForeground: Boolean = false
            private set
    }

    override fun onStart() {
        super.onStart()
        isForeground = true
        val requestId = intent.getLongExtra(EXTRA_PRESENTATION_ID, BlockedScreenRequest.NO_ID)
        if (!BlockedScreenRequest.activityStarted(requestId)) {
            isForeground = false
            finish()
            return
        }
        OverlayBlockerWindow.dismiss(this)
    }

    override fun onStop() {
        isForeground = false
        super.onStop()
        if (returnToPreviousScreenOnStop) {
            returnToPreviousScreenOnStop = false
            if (!BrowserAccessibilityService.returnToPreviousScreen()) {
                startHome()
            }
        }
    }

    private var returnToPreviousScreenOnStop = false

    private fun startHome() {
        val homeIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        startActivity(homeIntent)
    }

    private fun returnToSource(sourcePackage: String?) {
        val returnToHome = intent.getBooleanExtra(EXTRA_RETURN_TO_HOME, false) ||
            intent.getBooleanExtra(EXTRA_IS_FORCE_TAMPER, false)
        val requestId = intent.getLongExtra(EXTRA_PRESENTATION_ID, BlockedScreenRequest.NO_ID)
        BlockedScreenRequest.dismiss(requestId)
        val blockedHost = intent.getStringExtra(EXTRA_BLOCKED_HOST)
        val blockKind = intent.getStringExtra(EXTRA_BLOCK_KIND)
        val isWebsiteBlock = blockKind == BlockedItemKind.WEBSITE.wireValue || blockKind == BlockedItemKind.KEYWORD.wireValue
        BlockScreenDismissal.returningToSource(
            sourcePackage,
            packageName,
            host = blockedHost.takeIf { isWebsiteBlock }
        )
        if (!returnToHome) {
            returnToPreviousScreenOnStop = true
            finish()
            return
        }
        startHome()
        finish()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // SINGLE_TOP can deliver a different blocked item to the visible activity.
        setIntent(intent)
        recreate()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        if (com.siteshield.blocker.security.SecurityPrefs.isAppLockEnabled(this)) {
            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE)
        }
        val isPreview = intent.getBooleanExtra(EXTRA_IS_PREVIEW, false)
        val sourcePackage = intent.getStringExtra(EXTRA_SOURCE_PACKAGE)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (isPreview) finish() else returnToSource(sourcePackage)
            }
        })

        val isForceTamper = intent.getBooleanExtra(EXTRA_IS_FORCE_TAMPER, false)
        val blockKind = BlockedItemKind.fromWireValue(
            intent.getStringExtra(EXTRA_BLOCK_KIND),
            isForceTamper
        )
        val permanentlyBlocked = intent.getBooleanExtra(EXTRA_IS_PERMANENTLY_BLOCKED, false)
        val itemHardBlockUntil = intent.getLongExtra(EXTRA_ITEM_HARD_BLOCK_UNTIL, 0L)
        val customMessage = EnginePrefs.getCustomBlockMessage(this)
        val themePref = EnginePrefs.getThemeMode(this)
        setContent {
            val isDark = when (themePref) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }
            SideEffect {
                window.applySiteShieldSystemBars(isDark)
            }

            SiteShieldTheme(darkTheme = isDark) {
                BlockedScreen(
                    kind = blockKind,
                    subject = intent.getStringExtra(EXTRA_BLOCKED_HOST).orEmpty(),
                    permanent = permanentlyBlocked,
                    itemUntil = itemHardBlockUntil,
                    customMessage = customMessage,
                    isPreview = isPreview,
                    isDark = isDark,
                    returnToHome = intent.getBooleanExtra(EXTRA_RETURN_TO_HOME, false) || isForceTamper,
                    onReturn = {
                        if (isPreview) finish() else returnToSource(sourcePackage)
                    }
                )
            }
        }
    }
}
