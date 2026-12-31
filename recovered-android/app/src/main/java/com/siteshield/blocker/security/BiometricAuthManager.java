package com.siteshield.blocker.security;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricAuthManager.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005JV\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u0016¨\u0006\u0017"}, m90d2 = {"Lcom/siteshield/blocker/security/BiometricAuthManager;", "", "<init>", "()V", "isDeviceSecure", "", "context", "Landroid/content/Context;", "hasBiometricEnrolled", "canAuthenticate", "allowDeviceCredential", "authenticate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "title", "", "subtitle", "requireVerification", "onSuccess", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class BiometricAuthManager {
    public static final int $stable = 0;
    public static final BiometricAuthManager INSTANCE = new BiometricAuthManager();

    private BiometricAuthManager() {
    }

    public final boolean isDeviceSecure(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager km = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        return km != null && km.isDeviceSecure();
    }

    public final boolean hasBiometricEnrolled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricManager manager = BiometricManager.from(context);
        Intrinsics.checkNotNullExpressionValue(manager, "from(...)");
        return manager.canAuthenticate(255) == 0;
    }

    public final boolean canAuthenticate(Context context, boolean allowDeviceCredential) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean biometricOk = hasBiometricEnrolled(context);
        if (!allowDeviceCredential) {
            return biometricOk;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            BiometricManager manager = BiometricManager.from(context);
            Intrinsics.checkNotNullExpressionValue(manager, "from(...)");
            int combined = manager.canAuthenticate(33023);
            if (combined == 0) {
                return true;
            }
        }
        return biometricOk || isDeviceSecure(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authenticate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void authenticate(FragmentActivity activity, String title, String subtitle, boolean allowDeviceCredential, final boolean requireVerification, final Function0<Unit> onSuccess, final Function1<? super String, Unit> onError) {
        int authenticators;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        boolean biometricReady = hasBiometricEnrolled(activity);
        boolean deviceLockReady = isDeviceSecure(activity);
        boolean useDeviceCredential = allowDeviceCredential || (!biometricReady && deviceLockReady);
        if (!canAuthenticate(activity, useDeviceCredential)) {
            if (requireVerification) {
                onError.invoke("Device verification is required. Set up a fingerprint, face unlock, PIN, pattern, or password in Android Settings before activating Hard Block.");
                return;
            } else {
                onSuccess.invoke();
                return;
            }
        }
        Executor executor = ContextCompat.getMainExecutor(activity);
        Intrinsics.checkNotNullExpressionValue(executor, "getMainExecutor(...)");
        BiometricPrompt prompt = new BiometricPrompt(activity, executor, new BiometricPrompt.AuthenticationCallback() { // from class: com.siteshield.blocker.security.BiometricAuthManager$authenticate$callback$1
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                onSuccess.invoke();
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                onError.invoke(errString.toString());
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                if (!requireVerification) {
                    onError.invoke("Verification failed. Access denied.");
                }
            }
        });
        BiometricPrompt.PromptInfo.Builder builder = new BiometricPrompt.PromptInfo.Builder().setTitle(title).setSubtitle(subtitle).setConfirmationRequired(true);
        Intrinsics.checkNotNullExpressionValue(builder, "setConfirmationRequired(...)");
        if (useDeviceCredential) {
            if (Build.VERSION.SDK_INT >= 30) {
                if (biometricReady) {
                    authenticators = 33023;
                } else {
                    authenticators = 32768;
                }
                builder.setAllowedAuthenticators(authenticators);
            } else {
                builder.setDeviceCredentialAllowed(true);
            }
        } else {
            builder.setAllowedAuthenticators(255);
            builder.setNegativeButtonText("Cancel");
        }
        try {
            prompt.authenticate(builder.build());
        } catch (Exception e) {
            if (requireVerification) {
                onError.invoke("Unable to open Android device security prompt. Hard Block was not activated.");
            } else {
                onSuccess.invoke();
            }
        }
    }
}
