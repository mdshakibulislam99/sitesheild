package com.siteshield.blocker.usage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VpnCoexistenceHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, m90d2 = {"Lcom/siteshield/blocker/usage/VpnCoexistenceHelper;", "", "<init>", "()V", "openAppInfoForRestrictedSettings", "", "context", "Landroid/content/Context;", "openPrivateDnsSettings", "hasOverlayPermission", "", "openOverlayPermissionSettings", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class VpnCoexistenceHelper {
    public static final int $stable = 0;
    public static final VpnCoexistenceHelper INSTANCE = new VpnCoexistenceHelper();

    private VpnCoexistenceHelper() {
    }

    public final void openAppInfoForRestrictedSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public final void openPrivateDnsSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.WIRELESS_SETTINGS");
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            Intent $this$openPrivateDnsSettings_u24lambda_u242 = new Intent("android.settings.SETTINGS");
            $this$openPrivateDnsSettings_u24lambda_u242.addFlags(268435456);
            context.startActivity($this$openPrivateDnsSettings_u24lambda_u242);
        }
    }

    public final boolean hasOverlayPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Settings.canDrawOverlays(context);
    }

    public final void openOverlayPermissionSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            openAppInfoForRestrictedSettings(context);
        }
    }
}
