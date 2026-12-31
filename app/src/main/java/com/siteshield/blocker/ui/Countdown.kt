package com.siteshield.blocker.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.produceState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay

/** Refresh on resume and stop ticking as soon as the last visible deadline passes. */
@Composable
internal fun clockUntil(deadlineMs: Long): State<Long> {
    val owner = LocalLifecycleOwner.current
    return produceState(System.currentTimeMillis(), owner, deadlineMs) {
        owner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                val now = System.currentTimeMillis()
                value = now
                if (now >= deadlineMs) break
                delay(minOf(1_000L, deadlineMs - now))
            }
        }
    }
}
