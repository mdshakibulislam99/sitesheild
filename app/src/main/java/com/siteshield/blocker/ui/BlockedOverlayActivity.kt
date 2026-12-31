package com.siteshield.blocker.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.siteshield.blocker.MainActivity
import com.siteshield.blocker.R
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.ui.theme.SiteShieldTheme

class BlockedOverlayActivity : ComponentActivity() {

    companion object {
        const val EXTRA_BLOCKED_HOST = "extra_blocked_host"
        const val EXTRA_MATCHED_RULE = "extra_matched_rule"
        const val EXTRA_IS_FORCE_TAMPER = "extra_is_force_tamper"
        const val EXTRA_ITEM_HARD_BLOCK_UNTIL = "extra_item_hard_block_until"
        const val EXTRA_IS_PREVIEW = "extra_is_preview"

        @Volatile
        var isForeground: Boolean = false
            private set
    }

    override fun onStart() {
        super.onStart()
        isForeground = true
        OverlayBlockerWindow.dismiss(this)
    }

    override fun onStop() {
        isForeground = false
        super.onStop()
    }

    private fun goHomeAndFinish() {
        val homeIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        startActivity(homeIntent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val isPreview = intent.getBooleanExtra(EXTRA_IS_PREVIEW, false)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (isPreview) finish() else goHomeAndFinish()
            }
        })

        val blockedHost = intent.getStringExtra(EXTRA_BLOCKED_HOST) ?: "Blocked Item"
        val matchedRule = intent.getStringExtra(EXTRA_MATCHED_RULE) ?: blockedHost
        val isForceTamper = intent.getBooleanExtra(EXTRA_IS_FORCE_TAMPER, false)
        val itemHardBlockUntil = intent.getLongExtra(EXTRA_ITEM_HARD_BLOCK_UNTIL, 0L)
        val customMessage = EnginePrefs.getCustomBlockMessage(this)
        val themePref = EnginePrefs.getThemeMode(this)
        val countdownEnd = maxOf(
            itemHardBlockUntil, EnginePrefs.getFocusSessionUntilMs(this),
            System.currentTimeMillis() + ForceModePrefs.getEffectiveLockRemainingMillis(this)
        )

        setContent {
            val isDark = when (themePref) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }
            val nowMs by clockUntil(countdownEnd)

            val itemHardRemaining = (itemHardBlockUntil - nowMs).coerceAtLeast(0L)
            val focusRemaining = EnginePrefs.getFocusSessionRemainingMs(this@BlockedOverlayActivity, nowMs)
            val lockRemaining = ForceModePrefs.getEffectiveLockRemainingMillis(this@BlockedOverlayActivity)
            val activeCountdownLabel = when {
                itemHardRemaining > 0L -> "Hard Block Remaining"
                isForceTamper && lockRemaining > 0L -> "Uninstall Lock Remaining"
                focusRemaining > 0L -> "Focus Session Remaining"
                lockRemaining > 0L -> "Commitment Remaining"
                else -> null
            }
            val activeCountdownText = when {
                itemHardRemaining > 0L -> ForceModePrefs.formatMillis(itemHardRemaining)
                isForceTamper && lockRemaining > 0L -> ForceModePrefs.formatMillis(lockRemaining)
                focusRemaining > 0L -> ForceModePrefs.formatMillis(focusRemaining)
                lockRemaining > 0L -> ForceModePrefs.formatMillis(lockRemaining)
                else -> null
            }

            SideEffect {
                val barColor = if (isDark) {
                    androidx.compose.ui.graphics.Color(0xFF0B111C).toArgb()
                } else {
                    androidx.compose.ui.graphics.Color(0xFFF2F4F7).toArgb()
                }
                @Suppress("DEPRECATION")
                window.statusBarColor = barColor
                WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = !isDark
            }

            SiteShieldTheme(darkTheme = isDark) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .safeDrawingPadding()
                            .verticalScroll(rememberScrollState())
                            .padding(28.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (isForceTamper || itemHardRemaining > 0L) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                                modifier = Modifier.size(64.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Outlined.Lock,
                                        contentDescription = "Locked",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.ic_siteshield_logo),
                                contentDescription = "SiteShield",
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            )
                        }
                        Spacer(Modifier.height(20.dp))
                        Text(
                            text = when {
                                isForceTamper -> blockedHost
                                itemHardRemaining > 0L -> "Hard Blocked by SiteShield"
                                else -> "Blocked by SiteShield"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        if (!isForceTamper) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = blockedHost,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (isForceTamper) {
                                matchedRule
                            } else {
                                "Blocked using rule \"$matchedRule\"."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        if (activeCountdownLabel != null && activeCountdownText != null) {
                            Spacer(Modifier.height(18.dp))
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = activeCountdownLabel,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = activeCountdownText,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (itemHardRemaining > 0L || isForceTamper) {
                                            MaterialTheme.colorScheme.error
                                        } else {
                                            MaterialTheme.colorScheme.primary
                                        }
                                    )
                                }
                            }
                        }

                        if (customMessage.isNotBlank()) {
                            Spacer(Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "\"$customMessage\"",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(26.dp))
                        Button(
                            onClick = { if (isPreview) finish() else goHomeAndFinish() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(if (isPreview) "Close Preview" else "Return to Home Screen")
                        }
                        if (!isPreview) {
                            Spacer(Modifier.height(8.dp))
                            TextButton(
                                onClick = {
                                    startActivity(Intent(this@BlockedOverlayActivity, MainActivity::class.java))
                                    finish()
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Open SiteShield")
                            }
                        }
                    }
                }
            }
        }
    }
}
