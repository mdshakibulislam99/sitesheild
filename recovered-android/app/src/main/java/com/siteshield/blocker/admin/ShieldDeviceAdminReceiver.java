package com.siteshield.blocker.admin;

import android.app.admin.DeviceAdminReceiver;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.siteshield.blocker.data.ForceModePrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShieldDeviceAdminReceiver.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m89d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, m90d2 = {"Lcom/siteshield/blocker/admin/ShieldDeviceAdminReceiver;", "Landroid/app/admin/DeviceAdminReceiver;", "<init>", "()V", "onDisableRequested", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class ShieldDeviceAdminReceiver extends DeviceAdminReceiver {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ShieldDeviceAdminReceiver.kt */
    @Metadata(m89d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, m90d2 = {"Lcom/siteshield/blocker/admin/ShieldDeviceAdminReceiver$Companion;", "", "<init>", "()V", "getComponentName", "Landroid/content/ComponentName;", "context", "Landroid/content/Context;", "isAdminActive", "", "releaseAdminIfPeriodEnded", "syncAutoReleaseIfUnlocked", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ComponentName getComponentName(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new ComponentName(context.getApplicationContext(), (Class<?>) ShieldDeviceAdminReceiver.class);
        }

        public final boolean isAdminActive(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("device_policy");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
            DevicePolicyManager dpm = (DevicePolicyManager) systemService;
            return dpm.isAdminActive(getComponentName(context));
        }

        public final boolean releaseAdminIfPeriodEnded(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ForceModePrefs.INSTANCE.isAnyLockActive(context)) {
                return false;
            }
            Object systemService = context.getSystemService("device_policy");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
            DevicePolicyManager dpm = (DevicePolicyManager) systemService;
            ComponentName component = getComponentName(context);
            if (dpm.isAdminActive(component)) {
                dpm.removeActiveAdmin(component);
                return true;
            }
            return true;
        }

        public final boolean syncAutoReleaseIfUnlocked(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ForceModePrefs.INSTANCE.clearExpiredLocksIfEnded(context)) {
                return releaseAdminIfPeriodEnded(context);
            }
            return false;
        }
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public CharSequence onDisableRequested(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String remaining = ForceModePrefs.INSTANCE.formatEffectiveLockRemaining(context);
        if (ForceModePrefs.INSTANCE.isForceModeActive(context)) {
            return "Force Mode is active (" + remaining + " remaining). Keep your commitment — uninstall unlocks automatically when the period ends.";
        }
        if (ForceModePrefs.INSTANCE.isHardBlockLockActive(context)) {
            return "An active Hard Block is running (" + remaining + " remaining). SiteShield cannot be uninstalled and Hard Block time cannot be changed until the timer ends.";
        }
        return "No active Force Mode or Hard Block lock. You can now deactivate Device Admin and uninstall SiteShield if desired.";
    }
}
