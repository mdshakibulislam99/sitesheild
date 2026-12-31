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

    // Only Android's successful authentication callback may authorize an action.
    fun authenticate(
        activity: FragmentActivity,
        title: String,
        subtitle: String,
        allowDeviceCredential: Boolean = SecurityPrefs.isDeviceCredentialFallbackAllowed(activity),
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val biometricReady = hasBiometricEnrolled(activity)
        val useDeviceCredential = allowDeviceCredential
        if (!canAuthenticate(activity, useDeviceCredential)) {
            onError(if (useDeviceCredential) "Set up a screen lock or biometrics in Android Settings and try again."
                else "Biometrics unavailable. Check biometric enrollment in Android Settings and try again.")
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

        }

        try {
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

            prompt.authenticate(builder.build())
        } catch (_: Exception) {
            onError("Android verification could not start. Try again.")
        }
    }
}
