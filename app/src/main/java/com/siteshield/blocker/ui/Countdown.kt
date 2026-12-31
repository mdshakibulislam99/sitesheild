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

/** Local wall time for both scenic cards. Stop while hidden and refresh on resume. */
@Composable
internal fun localMinute(): State<java.time.LocalDateTime> {
    val owner = LocalLifecycleOwner.current
    return produceState(java.time.LocalDateTime.now(), owner) {
        owner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (true) {
                value = java.time.LocalDateTime.now()
                delay(60_000L - System.currentTimeMillis() % 60_000L)
            }
        }
    }
}

/** Lists only change membership at expiry. Visible timer labels have their own clocks. */
@Composable
internal fun expiryClock(locks: List<ActiveLock>): State<Long> {
    val owner = LocalLifecycleOwner.current
    return produceState(System.currentTimeMillis(), owner, locks) {
        owner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                val now = System.currentTimeMillis()
                value = now
                val next = locks.firstOrNull { it.untilMs > now } ?: break
                delay(next.untilMs - now)
            }
        }
    }
}
