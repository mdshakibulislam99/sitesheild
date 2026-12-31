package com.siteshield.blocker.ui

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.ForceModePrefs

/**
 * WindowManager TYPE_APPLICATION_OVERLAY fallback for devices (such as Xiaomi MIUI / HyperOS)
 * that block background startActivity() calls even when Display Over Other Apps is granted.
 */
internal object OverlayBlockerWindow {
    private val mainHandler = Handler(Looper.getMainLooper())
    private var currentView: View? = null

    @Volatile
    var isShowing: Boolean = false
        private set

    fun show(
        context: Context,
        blockedHost: String,
        matchedRule: String,
        isForceTamper: Boolean,
        itemHardBlockUntilMs: Long = 0L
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
            val bgColor = if (isDark) Color.parseColor("#0B111C") else Color.parseColor("#F2F4F7")
            val cardColor = if (isDark) Color.parseColor("#131C2B") else Color.WHITE
            val textColor = if (isDark) Color.parseColor("#F1F5F9") else Color.parseColor("#0F172A")
            val mutedColor = if (isDark) Color.parseColor("#94A3B8") else Color.parseColor("#475569")
            val accentColor = if (isDark) Color.parseColor("#2DD4BF") else Color.parseColor("#0F766E")
            val errorColor = if (isDark) Color.parseColor("#F87171") else Color.parseColor("#DC2626")

            val density = appCtx.resources.displayMetrics.density
            fun dp(v: Int) = (v * density).toInt()

            val root = LinearLayout(appCtx).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setBackgroundColor(bgColor)
                setPadding(dp(28), dp(48), dp(28), dp(48))
                isFocusableInTouchMode = true
                setOnKeyListener { _, keyCode, event ->
                    if (keyCode == android.view.KeyEvent.KEYCODE_BACK &&
                        event.action == android.view.KeyEvent.ACTION_UP
                    ) {
                        dismissInternal(appCtx)
                        val homeIntent = Intent(Intent.ACTION_MAIN).apply {
                            addCategory(Intent.CATEGORY_HOME)
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK
                        }
                        appCtx.startActivity(homeIntent)
                        true
                    } else {
                        false
                    }
                }
            }

            val title = TextView(appCtx).apply {
                text = when {
                    isForceTamper -> blockedHost
                    itemHardBlockUntilMs > System.currentTimeMillis() -> "Hard Blocked by SiteShield"
                    else -> "Blocked by SiteShield"
                }
                textSize = 22f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(textColor)
                gravity = Gravity.CENTER
            }
            root.addView(title)

            if (!isForceTamper) {
                val hostView = TextView(appCtx).apply {
                    text = blockedHost
                    textSize = 15f
                    typeface = Typeface.MONOSPACE
                    setTextColor(errorColor)
                    gravity = Gravity.CENTER
                    setPadding(0, dp(8), 0, 0)
                }
                root.addView(hostView)
            }

            val ruleView = TextView(appCtx).apply {
                text = if (isForceTamper) matchedRule else "Blocked using rule \"$matchedRule\"."
                textSize = 13f
                setTextColor(mutedColor)
                gravity = Gravity.CENTER
                setPadding(0, dp(10), 0, 0)
            }
            root.addView(ruleView)

            val remainingMs = maxOf(
                (itemHardBlockUntilMs - System.currentTimeMillis()).coerceAtLeast(0L),
                EnginePrefs.getFocusSessionRemainingMs(appCtx),
                ForceModePrefs.getEffectiveLockRemainingMillis(appCtx)
            )
            if (remainingMs > 0L) {
                val timerCard = LinearLayout(appCtx).apply {
                    orientation = LinearLayout.VERTICAL
                    gravity = Gravity.CENTER
                    background = GradientDrawable().apply {
                        setColor(cardColor)
                        cornerRadius = dp(16).toFloat()
                    }
                    setPadding(dp(18), dp(14), dp(18), dp(14))
                }
                val timerParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = dp(18) }
                timerCard.addView(TextView(appCtx).apply {
                    text = "Protection Remaining"
                    textSize = 11f
                    setTextColor(mutedColor)
                    gravity = Gravity.CENTER
                })
                timerCard.addView(TextView(appCtx).apply {
                    text = ForceModePrefs.formatMillis(remainingMs)
                    textSize = 22f
                    typeface = Typeface.MONOSPACE
                    setTextColor(errorColor)
                    gravity = Gravity.CENTER
                    setPadding(0, dp(4), 0, 0)
                })
                root.addView(timerCard, timerParams)
            }

            val msg = EnginePrefs.getCustomBlockMessage(appCtx)
            if (msg.isNotBlank()) {
                val msgView = TextView(appCtx).apply {
                    text = "\"$msg\""
                    textSize = 14f
                    setTextColor(textColor)
                    gravity = Gravity.CENTER
                    setPadding(dp(16), dp(18), dp(16), 0)
                }
                root.addView(msgView)
            }

            val homeBtn = Button(appCtx).apply {
                text = "Return to Home Screen"
                textSize = 15f
                isAllCaps = false
                setTextColor(if (isDark) Color.parseColor("#042F2E") else Color.WHITE)
                background = GradientDrawable().apply {
                    setColor(accentColor)
                    cornerRadius = dp(14).toFloat()
                }
                setOnClickListener {
                    dismissInternal(appCtx)
                    val homeIntent = Intent(Intent.ACTION_MAIN).apply {
                        addCategory(Intent.CATEGORY_HOME)
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    appCtx.startActivity(homeIntent)
                }
            }
            val btnParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(50)
            ).apply { topMargin = dp(24) }
            root.addView(homeBtn, btnParams)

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
            try {
                wm.addView(root, lp)
                currentView = root
                isShowing = true
            } catch (_: RuntimeException) {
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
            currentView = null
            isShowing = false
        }
    }
}
