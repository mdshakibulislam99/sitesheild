package com.siteshield.blocker.security

import android.app.KeyguardManager
import android.content.Context
import android.os.Build
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

object BiometricAuthManager {

    fun isDeviceSecure(context: Context): Boolean {
        val km = context.getSystemService(Context.KEYGUARD_SERVICE) as? KeyguardManager
        return km?.isDeviceSecure == true
    }

    fun hasBiometricEnrolled(context: Context): Boolean {
        val manager = BiometricManager.from(context)
        return manager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
                BiometricManager.Authenticators.BIOMETRIC_WEAK
        ) == BiometricManager.BIOMETRIC_SUCCESS
    }

    fun canAuthenticate(context: Context, allowDeviceCredential: Boolean): Boolean {
        val biometricOk = hasBiometricEnrolled(context)
        if (!allowDeviceCredential) {
            return biometricOk
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val manager = BiometricManager.from(context)
            val combined = manager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or
                    BiometricManager.Authenticators.BIOMETRIC_WEAK or
                    BiometricManager.Authenticators.DEVICE_CREDENTIAL
            )
            if (combined == BiometricManager.BIOMETRIC_SUCCESS) return true
        }
        return biometricOk || isDeviceSecure(context)
    }

    /**
     * Launches the Android system verification prompt (Fingerprint, Face Unlock, PIN, Pattern, or Password).
     * Automatically falls back to Device PIN / Pattern / Password whenever fingerprint/biometric is not available.
     * When requireVerification = true (e.g. Hard Block), activation is strictly rejected if no device lock
     * (fingerprint, face, PIN, pattern, or password) is set up or if verification is cancelled/fails.
     */
    fun authenticate(
        activity: FragmentActivity,
        title: String,
        subtitle: String,
        allowDeviceCredential: Boolean = SecurityPrefs.isDeviceCredentialFallbackAllowed(activity),
        requireVerification: Boolean = false,
        onSuccess: () -> Unit,
        onError: (String) -> Unit = {}
    ) {
        val biometricReady = hasBiometricEnrolled(activity)
        val deviceLockReady = isDeviceSecure(activity)
        // If fingerprint/biometric isn't available on the phone, automatically fall back to PIN/Pattern/Password
        val useDeviceCredential = allowDeviceCredential || (!biometricReady && deviceLockReady)

        if (!canAuthenticate(activity, useDeviceCredential)) {
            if (requireVerification) {
                onError("Device verification is required. Set up a fingerprint, face unlock, PIN, pattern, or password in Android Settings before activating Hard Block.")
            } else {
                onSuccess()
            }
            return
        }

        val executor = ContextCompat.getMainExecutor(activity)
        val callback = object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                onSuccess()
            }

            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                super.onAuthenticationError(errorCode, errString)
                onError(errString.toString())
            }

            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                if (!requireVerification) {
                    onError("Verification failed. Access denied.")
                }
            }
        }

        val prompt = BiometricPrompt(activity, executor, callback)
        val builder = BiometricPrompt.PromptInfo.Builder()
            .setTitle(title)
            .setSubtitle(subtitle)
            .setConfirmationRequired(true)

        if (useDeviceCredential) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val authenticators = if (biometricReady) {
                    BiometricManager.Authenticators.BIOMETRIC_STRONG or
                        BiometricManager.Authenticators.BIOMETRIC_WEAK or
                        BiometricManager.Authenticators.DEVICE_CREDENTIAL
                } else {
                    BiometricManager.Authenticators.DEVICE_CREDENTIAL
                }
                builder.setAllowedAuthenticators(authenticators)
            } else {
                @Suppress("DEPRECATION")
                builder.setDeviceCredentialAllowed(true)
            }
        } else {
            builder.setAllowedAuthenticators(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or
                    BiometricManager.Authenticators.BIOMETRIC_WEAK
            )
            builder.setNegativeButtonText("Cancel")
        }

        try {
            prompt.authenticate(builder.build())
        } catch (_: Exception) {
            if (requireVerification) {
                onError("Unable to open Android device security prompt. Hard Block was not activated.")
            } else {
                onSuccess()
            }
        }
    }
}
