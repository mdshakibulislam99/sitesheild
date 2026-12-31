package com.siteshield.blocker;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.siteshield.blocker.accessibility.BrowserAccessibilityService;
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver;
import com.siteshield.blocker.data.EngineConfigSnapshot;
import com.siteshield.blocker.data.ForceModePrefs;
import com.siteshield.blocker.p004ui.BlockedOverlayActivity;
import com.siteshield.blocker.p004ui.MainViewModel;
import com.siteshield.blocker.p004ui.SiteShieldAppKt;
import com.siteshield.blocker.p004ui.theme.ThemeKt;
import com.siteshield.blocker.security.BiometricAuthManager;
import com.siteshield.blocker.security.SecurityPrefs;
import com.siteshield.blocker.usage.DailyResetWorker;
import com.siteshield.blocker.usage.UsageGuardService;
import com.siteshield.blocker.usage.UsageTracker;
import com.siteshield.blocker.usage.VpnCoexistenceHelper;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m89d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J&\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0&H\u0002J\b\u0010'\u001a\u00020\u001fH\u0014J\b\u0010(\u001a\u00020\u001fH\u0014J\b\u0010)\u001a\u00020\u001fH\u0002J$\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0&J\u001c\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020,2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f0&J8\u00102\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010+\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f0&2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001f06J\b\u00107\u001a\u00020\u001fH\u0002J\u0006\u00108\u001a\u00020\u001fJ\u0006\u00109\u001a\u00020\fJ\b\u0010:\u001a\u00020\fH\u0002J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006=²\u0006\n\u0010>\u001a\u00020?X\u008a\u0084\u0002"}, m90d2 = {"Lcom/siteshield/blocker/MainActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "viewModel", "Lcom/siteshield/blocker/ui/MainViewModel;", "getViewModel", "()Lcom/siteshield/blocker/ui/MainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "accessibilityActive", "Landroidx/compose/runtime/MutableState;", "", "usageAccessActive", "overlayActive", "deviceAdminActive", "batteryUnrestricted", "forceModeActive", "forceRemainingText", "", "hardBlockAntiUninstallActive", "effectiveLockRemainingText", "forceRecoveryNote", "biometricLockEnabled", "forceModeFingerprintRequired", "settingsFingerprintRequired", "lockOnBackground", "deviceCredentialFallback", "isAppUnlocked", "biometricError", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "guardDisableWithFingerprint", "enabling", "label", "onApply", "Lkotlin/Function0;", "onResume", "onStop", "promptAppUnlock", "activateForceModeWithFingerprint", "durationMinutes", "", "recoveryNote", "onActivated", "extendForceModeWithFingerprint", "extraMinutes", "onExtended", "verifyFingerprintForHardBlock", "", "onVerified", "onRejected", "Lkotlin/Function1;", "refreshSystemStates", "requestDeviceAdminForForceMode", "releaseDeviceAdminAfterPeriod", "isBrowserGuardEnabled", "launchUsageGuardService", "start", "app_debug", "engineCfg", "Lcom/siteshield/blocker/data/EngineConfigSnapshot;"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class MainActivity extends FragmentActivity {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private final MutableState<Boolean> accessibilityActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<Boolean> usageAccessActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<Boolean> overlayActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<Boolean> deviceAdminActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<Boolean> batteryUnrestricted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<Boolean> forceModeActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<String> forceRemainingText = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("00:00:00", null, 2, null);
    private final MutableState<Boolean> hardBlockAntiUninstallActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<String> effectiveLockRemainingText = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("00:00:00", null, 2, null);
    private final MutableState<String> forceRecoveryNote = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    private final MutableState<Boolean> biometricLockEnabled = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private final MutableState<Boolean> forceModeFingerprintRequired = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private final MutableState<Boolean> settingsFingerprintRequired = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private final MutableState<Boolean> lockOnBackground = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private final MutableState<Boolean> deviceCredentialFallback = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    private final MutableState<Boolean> isAppUnlocked = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final MutableState<String> biometricError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    public MainActivity() {
        final MainActivity $this$viewModels_u24default$iv = this;
        final Function0 extrasProducer$iv = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(MainViewModel.class), new Function0<ViewModelStore>() { // from class: com.siteshield.blocker.MainActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return $this$viewModels_u24default$iv.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.siteshield.blocker.MainActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return $this$viewModels_u24default$iv.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.siteshield.blocker.MainActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function0 = extrasProducer$iv;
                return (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) ? $this$viewModels_u24default$iv.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MainViewModel getViewModel() {
        return (MainViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ForceModePrefs forceModePrefs = ForceModePrefs.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        forceModePrefs.reconcileAfterBoot(applicationContext);
        ShieldDeviceAdminReceiver.Companion companion = ShieldDeviceAdminReceiver.INSTANCE;
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        companion.syncAutoReleaseIfUnlocked(applicationContext2);
        DailyResetWorker.Companion companion2 = DailyResetWorker.INSTANCE;
        Context applicationContext3 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        companion2.enqueue(applicationContext3);
        refreshSystemStates();
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, PointerIconCompat.TYPE_CONTEXT_MENU);
        }
        this.isAppUnlocked.setValue(Boolean.valueOf(!this.biometricLockEnabled.getValue().booleanValue()));
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1325026745, true, new C22601()), 1, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.MainActivity$onCreate$1 */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    static final class C22601 implements Function2<Composer, Integer, Unit> {
        C22601() {
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        private static final EngineConfigSnapshot invoke$lambda$0(State<EngineConfigSnapshot> state) {
            Object thisObj$iv = state.getValue();
            return (EngineConfigSnapshot) thisObj$iv;
        }

        public final void invoke(Composer $composer, int $changed) {
            final boolean darkTheme;
            Object value$iv;
            MainActivity$onCreate$1$2$1 value$iv2;
            ComposerKt.sourceInformation($composer, "C80@3649L29,87@3884L470,87@3873L481,99@4494L1141,99@4462L1173,116@5688L6933,116@5649L6972:MainActivity.kt#mr4eh");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1325026745, $changed, -1, "com.siteshield.blocker.MainActivity.onCreate.<anonymous> (MainActivity.kt:80)");
                }
                State engineCfg$delegate = FlowExtKt.collectAsStateWithLifecycle(MainActivity.this.getViewModel().getEngineConfig(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
                String themeMode = invoke$lambda$0(engineCfg$delegate).getThemeMode();
                $composer.startReplaceGroup(1884828851);
                ComposerKt.sourceInformation($composer, "84@3824L21");
                if (Intrinsics.areEqual(themeMode, "dark")) {
                    darkTheme = true;
                } else {
                    darkTheme = Intrinsics.areEqual(themeMode, "light") ? false : DarkThemeKt.isSystemInDarkTheme($composer, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1884834833);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = $composer.changed(darkTheme) | $composer.changedInstance(MainActivity.this);
                final MainActivity mainActivity = MainActivity.this;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivity.C22601.invoke$lambda$2$lambda$1(darkTheme, mainActivity);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                EffectsKt.SideEffect((Function0) value$iv, $composer, 0);
                boolean needsLockTicker = ((Boolean) MainActivity.this.forceModeActive.getValue()).booleanValue() || ((Boolean) MainActivity.this.hardBlockAntiUninstallActive.getValue()).booleanValue();
                Boolean boolValueOf = Boolean.valueOf(needsLockTicker);
                $composer.startReplaceGroup(1884855024);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(needsLockTicker) | $composer.changedInstance(MainActivity.this);
                MainActivity mainActivity2 = MainActivity.this;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new MainActivity$onCreate$1$2$1(needsLockTicker, mainActivity2, null);
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer, 0);
                ThemeKt.SiteShieldTheme(darkTheme, ComposableLambdaKt.rememberComposableLambda(-1904182714, true, new AnonymousClass3(MainActivity.this), $composer, 54), $composer, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(boolean $darkTheme, MainActivity this$0) {
            int statusBarBg;
            if ($darkTheme) {
                statusBarBg = ColorKt.m4013toArgb8_81llA(ColorKt.Color(4278915356L));
            } else {
                statusBarBg = ColorKt.m4013toArgb8_81llA(ColorKt.Color(4294112503L));
            }
            this$0.getWindow().setStatusBarColor(statusBarBg);
            WindowCompat.getInsetsController(this$0.getWindow(), this$0.getWindow().getDecorView()).setAppearanceLightStatusBars(!$darkTheme);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.siteshield.blocker.MainActivity$onCreate$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
        static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MainActivity this$0;

            AnonymousClass3(MainActivity mainActivity) {
                this.this$0 = mainActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                Object value$iv;
                Object value$iv2;
                Object value$iv3;
                Object value$iv4;
                Object value$iv5;
                Object value$iv6;
                Object value$iv7;
                Object value$iv8;
                Object value$iv9;
                Object value$iv10;
                Object value$iv11;
                Object value$iv12;
                Object value$iv13;
                Object value$iv14;
                Object value$iv15;
                Object value$iv16;
                Object value$iv17;
                ComposerKt.sourceInformation($composer, "C136@6998L21,137@7065L271,143@7389L309,149@7750L313,155@8112L288,161@8447L307,167@8797L1189,187@10042L169,190@10255L200,195@10497L180,200@10722L79,203@10853L109,206@11018L107,209@11171L104,212@11324L97,215@11471L90,218@11606L80,221@11733L98,224@11876L713,117@5706L6901:MainActivity.kt#mr4eh");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1904182714, $changed, -1, "com.siteshield.blocker.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:117)");
                    }
                    MainViewModel viewModel = this.this$0.getViewModel();
                    boolean zBooleanValue = ((Boolean) this.this$0.accessibilityActive.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) this.this$0.usageAccessActive.getValue()).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) this.this$0.overlayActive.getValue()).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) this.this$0.deviceAdminActive.getValue()).booleanValue();
                    boolean zBooleanValue5 = ((Boolean) this.this$0.batteryUnrestricted.getValue()).booleanValue();
                    boolean zBooleanValue6 = ((Boolean) this.this$0.forceModeActive.getValue()).booleanValue();
                    String str = (String) this.this$0.forceRemainingText.getValue();
                    boolean zBooleanValue7 = ((Boolean) this.this$0.hardBlockAntiUninstallActive.getValue()).booleanValue();
                    String str2 = (String) this.this$0.effectiveLockRemainingText.getValue();
                    String str3 = (String) this.this$0.forceRecoveryNote.getValue();
                    boolean zBooleanValue8 = ((Boolean) this.this$0.biometricLockEnabled.getValue()).booleanValue();
                    boolean zBooleanValue9 = ((Boolean) this.this$0.forceModeFingerprintRequired.getValue()).booleanValue();
                    boolean zBooleanValue10 = ((Boolean) this.this$0.settingsFingerprintRequired.getValue()).booleanValue();
                    boolean zBooleanValue11 = ((Boolean) this.this$0.lockOnBackground.getValue()).booleanValue();
                    boolean zBooleanValue12 = ((Boolean) this.this$0.deviceCredentialFallback.getValue()).booleanValue();
                    boolean zBooleanValue13 = ((Boolean) this.this$0.isAppUnlocked.getValue()).booleanValue();
                    String str4 = (String) this.this$0.biometricError.getValue();
                    $composer.startReplaceGroup(1837289743);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity = this.this$0;
                    Object value$iv18 = $composer.rememberedValue();
                    if (invalid$iv || value$iv18 == Composer.INSTANCE.getEmpty()) {
                        value$iv18 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$1$lambda$0(mainActivity);
                            }
                        };
                        $composer.updateRememberedValue(value$iv18);
                    }
                    Function0 function0 = (Function0) value$iv18;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837292137);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity2 = this.this$0;
                    Object value$iv19 = $composer.rememberedValue();
                    if (invalid$iv2 || value$iv19 == Composer.INSTANCE.getEmpty()) {
                        value$iv19 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$4$lambda$3(mainActivity2, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv19);
                    }
                    Function1 function1 = (Function1) value$iv19;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837302543);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity3 = this.this$0;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$7$lambda$6(mainActivity3, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    Function1 function2 = (Function1) value$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837314099);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv4 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity4 = this.this$0;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$10$lambda$9(mainActivity4, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    Function1 function3 = (Function1) value$iv2;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837325658);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv5 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity5 = this.this$0;
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$13$lambda$12(mainActivity5, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv3;
                    }
                    Function1 function4 = (Function1) value$iv3;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837336397);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv6 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity6 = this.this$0;
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv6 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$16$lambda$15(mainActivity6, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv4;
                    }
                    Function1 function5 = (Function1) value$iv4;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837348479);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv7 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity7 = this.this$0;
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv7 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$19$lambda$18(mainActivity7, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv5;
                    }
                    Function1 function6 = (Function1) value$iv5;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837387299);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv8 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity8 = this.this$0;
                    Object it$iv6 = $composer.rememberedValue();
                    if (invalid$iv8 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function4() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$21$lambda$20(mainActivity8, (String) obj, ((Integer) obj2).intValue(), (Function0) obj3, (Function1) obj4);
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv6;
                    }
                    Function4 function7 = (Function4) value$iv6;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837394146);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv9 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity9 = this.this$0;
                    Object it$iv7 = $composer.rememberedValue();
                    if (invalid$iv9 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                        value$iv7 = new Function2() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$24$lambda$23(mainActivity9, ((Long) obj).longValue(), (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = it$iv7;
                    }
                    Function2 function8 = (Function2) value$iv7;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837401870);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv10 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity10 = this.this$0;
                    Object it$iv8 = $composer.rememberedValue();
                    if (invalid$iv10 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function1() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$27$lambda$26(mainActivity10, ((Long) obj).longValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv8;
                    }
                    Function1 function9 = (Function1) value$iv8;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837408969);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv11 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity11 = this.this$0;
                    Object it$iv9 = $composer.rememberedValue();
                    if (invalid$iv11 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                        value$iv9 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$29$lambda$28(mainActivity11);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                    } else {
                        value$iv9 = it$iv9;
                    }
                    Function0 function10 = (Function0) value$iv9;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837413191);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv12 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity12 = this.this$0;
                    Object it$iv10 = $composer.rememberedValue();
                    if (invalid$iv12 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                        value$iv10 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$31$lambda$30(mainActivity12);
                            }
                        };
                        $composer.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = it$iv10;
                    }
                    Function0 function11 = (Function0) value$iv10;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837418469);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv13 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity13 = this.this$0;
                    Object it$iv11 = $composer.rememberedValue();
                    if (invalid$iv13 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                        value$iv11 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$33$lambda$32(mainActivity13);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                    } else {
                        value$iv11 = it$iv11;
                    }
                    Function0 function12 = (Function0) value$iv11;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837423362);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv14 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity14 = this.this$0;
                    Object it$iv12 = $composer.rememberedValue();
                    if (invalid$iv14 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                        value$iv12 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$35$lambda$34(mainActivity14);
                            }
                        };
                        $composer.updateRememberedValue(value$iv12);
                    } else {
                        value$iv12 = it$iv12;
                    }
                    Function0 function13 = (Function0) value$iv12;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837428251);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv15 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity15 = this.this$0;
                    Object it$iv13 = $composer.rememberedValue();
                    if (invalid$iv15 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                        value$iv13 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$37$lambda$36(mainActivity15);
                            }
                        };
                        $composer.updateRememberedValue(value$iv13);
                    } else {
                        value$iv13 = it$iv13;
                    }
                    Function0 function14 = (Function0) value$iv13;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837432948);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv16 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity16 = this.this$0;
                    Object it$iv14 = $composer.rememberedValue();
                    if (invalid$iv16 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                        value$iv14 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$39$lambda$38(mainActivity16);
                            }
                        };
                        $composer.updateRememberedValue(value$iv14);
                    } else {
                        value$iv14 = it$iv14;
                    }
                    Function0 function15 = (Function0) value$iv14;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837437258);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv17 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity17 = this.this$0;
                    Object it$iv15 = $composer.rememberedValue();
                    if (invalid$iv17 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                        value$iv15 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$41$lambda$40(mainActivity17);
                            }
                        };
                        $composer.updateRememberedValue(value$iv15);
                    } else {
                        value$iv15 = it$iv15;
                    }
                    Function0 function16 = (Function0) value$iv15;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837441340);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv18 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity18 = this.this$0;
                    Object it$iv16 = $composer.rememberedValue();
                    if (invalid$iv18 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                        value$iv16 = new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$43$lambda$42(mainActivity18);
                            }
                        };
                        $composer.updateRememberedValue(value$iv16);
                    } else {
                        value$iv16 = it$iv16;
                    }
                    Function0 function17 = (Function0) value$iv16;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1837446531);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv19 = $composer.changedInstance(this.this$0);
                    final MainActivity mainActivity19 = this.this$0;
                    Object it$iv17 = $composer.rememberedValue();
                    if (invalid$iv19 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                        value$iv17 = new Function2() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainActivity.C22601.AnonymousClass3.invoke$lambda$46$lambda$45(mainActivity19, (String) obj, ((Long) obj2).longValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv17);
                    } else {
                        value$iv17 = it$iv17;
                    }
                    $composer.endReplaceGroup();
                    SiteShieldAppKt.SiteShieldApp(viewModel, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, str, zBooleanValue7, str2, str3, zBooleanValue8, zBooleanValue9, zBooleanValue10, zBooleanValue11, zBooleanValue12, zBooleanValue13, str4, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, (Function2) value$iv17, $composer, 0, 0, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MainActivity this$0) {
                this$0.promptAppUnlock();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(final MainActivity this$0, final boolean enable) {
                this$0.guardDisableWithFingerprint(enable, "App Lock", new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$4$lambda$3$lambda$2(this$0, enable);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2(MainActivity this$0, boolean $enable) {
                SecurityPrefs.INSTANCE.setAppLockEnabled(this$0, $enable);
                this$0.biometricLockEnabled.setValue(Boolean.valueOf($enable));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(final MainActivity this$0, final boolean required) {
                this$0.guardDisableWithFingerprint(required, "Force Mode Guard", new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5(this$0, required);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5(MainActivity this$0, boolean $required) {
                SecurityPrefs.INSTANCE.setForceModeFingerprintRequired(this$0, $required);
                this$0.forceModeFingerprintRequired.setValue(Boolean.valueOf($required));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(final MainActivity this$0, final boolean required) {
                this$0.guardDisableWithFingerprint(required, "Protection Rules Guard", new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$10$lambda$9$lambda$8(this$0, required);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9$lambda$8(MainActivity this$0, boolean $required) {
                SecurityPrefs.INSTANCE.setSettingsFingerprintRequired(this$0, $required);
                this$0.settingsFingerprintRequired.setValue(Boolean.valueOf($required));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$12(final MainActivity this$0, final boolean enabled) {
                this$0.guardDisableWithFingerprint(enabled, "Auto-Lock on Background", new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$13$lambda$12$lambda$11(this$0, enabled);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$12$lambda$11(MainActivity this$0, boolean $enabled) {
                SecurityPrefs.INSTANCE.setLockOnBackground(this$0, $enabled);
                this$0.lockOnBackground.setValue(Boolean.valueOf($enabled));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15(final MainActivity this$0, final boolean allowed) {
                this$0.guardDisableWithFingerprint(allowed, "Device PIN Fallback", new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$16$lambda$15$lambda$14(this$0, allowed);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15$lambda$14(MainActivity this$0, boolean $allowed) {
                SecurityPrefs.INSTANCE.setDeviceCredentialFallbackAllowed(this$0, $allowed);
                this$0.deviceCredentialFallback.setValue(Boolean.valueOf($allowed));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$19$lambda$18(final MainActivity this$0, boolean enable) {
                if (!enable && ForceModePrefs.INSTANCE.isAnyLockActive(this$0)) {
                    return Unit.INSTANCE;
                }
                if (!enable && SecurityPrefs.INSTANCE.isSettingsFingerprintRequired(this$0)) {
                    MainActivity mainActivity = this$0;
                    BiometricAuthManager.INSTANCE.authenticate(mainActivity, "Verify Fingerprint", "Confirm owner identity before pausing App & Force Guard.", (88 & 8) != 0 ? SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(mainActivity) : false, (88 & 16) != 0 ? false : false, new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivity.C22601.AnonymousClass3.invoke$lambda$19$lambda$18$lambda$17(this$0);
                        }
                    }, (88 & 64) != 0 ? new Function1() { // from class: com.siteshield.blocker.security.BiometricAuthManager$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BiometricAuthManager.authenticate$lambda$0((String) obj);
                        }
                    } : null);
                    return Unit.INSTANCE;
                }
                if (!enable || UsageTracker.INSTANCE.hasUsageAccessPermission(this$0)) {
                    this$0.launchUsageGuardService(enable);
                    if (enable && !VpnCoexistenceHelper.INSTANCE.hasOverlayPermission(this$0)) {
                        VpnCoexistenceHelper.INSTANCE.openOverlayPermissionSettings(this$0);
                    }
                    return Unit.INSTANCE;
                }
                UsageTracker.INSTANCE.openUsageAccessSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$19$lambda$18$lambda$17(MainActivity this$0) {
                this$0.launchUsageGuardService(false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$21$lambda$20(MainActivity this$0, String label, int durationMins, Function0 onVerified, Function1 onRejected) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(onVerified, "onVerified");
                Intrinsics.checkNotNullParameter(onRejected, "onRejected");
                this$0.verifyFingerprintForHardBlock(label, durationMins, onVerified, onRejected);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$24$lambda$23(final MainActivity this$0, long durationMins, String note) {
                Intrinsics.checkNotNullParameter(note, "note");
                this$0.activateForceModeWithFingerprint(durationMins, note, new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$24$lambda$23$lambda$22(this$0);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$24$lambda$23$lambda$22(MainActivity this$0) {
                this$0.refreshSystemStates();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$27$lambda$26(final MainActivity this$0, long extraMins) {
                this$0.extendForceModeWithFingerprint(extraMins, new Function0() { // from class: com.siteshield.blocker.MainActivity$onCreate$1$3$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.C22601.AnonymousClass3.invoke$lambda$27$lambda$26$lambda$25(this$0);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$27$lambda$26$lambda$25(MainActivity this$0) {
                this$0.refreshSystemStates();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$29$lambda$28(MainActivity this$0) {
                this$0.releaseDeviceAdminAfterPeriod();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$31$lambda$30(MainActivity this$0) {
                this$0.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$33$lambda$32(MainActivity this$0) {
                VpnCoexistenceHelper.INSTANCE.openAppInfoForRestrictedSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$35$lambda$34(MainActivity this$0) {
                VpnCoexistenceHelper.INSTANCE.openOverlayPermissionSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$37$lambda$36(MainActivity this$0) {
                VpnCoexistenceHelper.INSTANCE.openPrivateDnsSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$39$lambda$38(MainActivity this$0) {
                UsageTracker.INSTANCE.openUsageAccessSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$41$lambda$40(MainActivity this$0) {
                this$0.requestDeviceAdminForForceMode();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$43$lambda$42(MainActivity this$0) {
                UsageTracker.INSTANCE.openBatteryOptimizationSettings(this$0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$46$lambda$45(MainActivity this$0, String previewHost, long previewHardBlockUntil) {
                Intrinsics.checkNotNullParameter(previewHost, "previewHost");
                Intent previewIntent = new Intent(this$0, (Class<?>) BlockedOverlayActivity.class);
                previewIntent.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, previewHost);
                previewIntent.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, previewHost);
                previewIntent.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                previewIntent.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, previewHardBlockUntil);
                previewIntent.putExtra(BlockedOverlayActivity.EXTRA_IS_PREVIEW, true);
                this$0.startActivity(previewIntent);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void guardDisableWithFingerprint(boolean enabling, String label, Function0<Unit> onApply) {
        if (enabling) {
            onApply.invoke();
        } else {
            MainActivity mainActivity = this;
            BiometricAuthManager.INSTANCE.authenticate(mainActivity, "Verify Fingerprint", "Confirm owner identity before disabling " + label + ".", (88 & 8) != 0 ? SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(mainActivity) : false, (88 & 16) != 0 ? false : false, onApply, (88 & 64) != 0 ? new Function1() { // from class: com.siteshield.blocker.security.BiometricAuthManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiometricAuthManager.authenticate$lambda$0((String) obj);
                }
            } : null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshSystemStates();
        if (this.usageAccessActive.getValue().booleanValue()) {
            launchUsageGuardService(true);
        }
        if (this.biometricLockEnabled.getValue().booleanValue() && !this.isAppUnlocked.getValue().booleanValue()) {
            promptAppUnlock();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (!isChangingConfigurations() && SecurityPrefs.INSTANCE.isAppLockEnabled(this) && SecurityPrefs.INSTANCE.isLockOnBackground(this)) {
            this.isAppUnlocked.setValue(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void promptAppUnlock() {
        this.biometricError.setValue(null);
        boolean allowFallback = SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(this) || (!BiometricAuthManager.INSTANCE.hasBiometricEnrolled(this) && BiometricAuthManager.INSTANCE.isDeviceSecure(this));
        if (!BiometricAuthManager.INSTANCE.canAuthenticate(this, allowFallback)) {
            this.isAppUnlocked.setValue(true);
        } else {
            MainActivity mainActivity = this;
            BiometricAuthManager.INSTANCE.authenticate(mainActivity, "Unlock SiteShield", "Use your fingerprint, face, PIN, or pattern to open SiteShield.", (88 & 8) != 0 ? SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(mainActivity) : allowFallback, (88 & 16) != 0 ? false : false, new Function0() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.promptAppUnlock$lambda$0(this.f$0);
                }
            }, (88 & 64) != 0 ? new Function1() { // from class: com.siteshield.blocker.security.BiometricAuthManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiometricAuthManager.authenticate$lambda$0((String) obj);
                }
            } : new Function1() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.promptAppUnlock$lambda$1(this.f$0, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit promptAppUnlock$lambda$0(MainActivity this$0) {
        this$0.biometricError.setValue(null);
        this$0.isAppUnlocked.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit promptAppUnlock$lambda$1(MainActivity this$0, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this$0.biometricError.setValue(msg);
        return Unit.INSTANCE;
    }

    public final void activateForceModeWithFingerprint(final long durationMinutes, final String recoveryNote, final Function0<Unit> onActivated) {
        Intrinsics.checkNotNullParameter(recoveryNote, "recoveryNote");
        Intrinsics.checkNotNullParameter(onActivated, "onActivated");
        Function0 runActivation = new Function0() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.activateForceModeWithFingerprint$lambda$2(this.f$0, durationMinutes, recoveryNote, onActivated);
            }
        };
        if (!SecurityPrefs.INSTANCE.isForceModeFingerprintRequired(this)) {
            runActivation.invoke();
        } else {
            MainActivity mainActivity = this;
            BiometricAuthManager.INSTANCE.authenticate(mainActivity, "Verify Identity for Force Mode", "Use fingerprint, face, PIN, or pattern to lock SiteShield against uninstall.", (88 & 8) != 0 ? SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(mainActivity) : true, (88 & 16) != 0 ? false : false, runActivation, (88 & 64) != 0 ? new Function1() { // from class: com.siteshield.blocker.security.BiometricAuthManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiometricAuthManager.authenticate$lambda$0((String) obj);
                }
            } : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit activateForceModeWithFingerprint$lambda$2(MainActivity this$0, long $durationMinutes, String $recoveryNote, Function0 $onActivated) {
        ForceModePrefs.INSTANCE.activateForceMode(this$0, $durationMinutes, $recoveryNote);
        this$0.forceModeActive.setValue(true);
        this$0.forceRemainingText.setValue(ForceModePrefs.INSTANCE.formatRemaining(this$0));
        this$0.forceRecoveryNote.setValue($recoveryNote);
        if (UsageTracker.INSTANCE.hasUsageAccessPermission(this$0)) {
            this$0.launchUsageGuardService(true);
        }
        if (!ShieldDeviceAdminReceiver.INSTANCE.isAdminActive(this$0)) {
            this$0.requestDeviceAdminForForceMode();
        } else if (!UsageTracker.INSTANCE.hasUsageAccessPermission(this$0)) {
            UsageTracker.INSTANCE.openUsageAccessSettings(this$0);
        } else if (!VpnCoexistenceHelper.INSTANCE.hasOverlayPermission(this$0)) {
            VpnCoexistenceHelper.INSTANCE.openOverlayPermissionSettings(this$0);
        }
        $onActivated.invoke();
        return Unit.INSTANCE;
    }

    public final void extendForceModeWithFingerprint(final long extraMinutes, final Function0<Unit> onExtended) {
        Intrinsics.checkNotNullParameter(onExtended, "onExtended");
        if (!SecurityPrefs.INSTANCE.isForceModeFingerprintRequired(this)) {
            ForceModePrefs.INSTANCE.extendForceMode(this, extraMinutes);
            onExtended.invoke();
        } else {
            MainActivity mainActivity = this;
            BiometricAuthManager.INSTANCE.authenticate(mainActivity, "Verify Identity to Extend Lock", "Use fingerprint, face, PIN, or pattern before extending Force Mode duration.", (88 & 8) != 0 ? SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(mainActivity) : true, (88 & 16) != 0 ? false : false, new Function0() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.extendForceModeWithFingerprint$lambda$3(this.f$0, extraMinutes, onExtended);
                }
            }, (88 & 64) != 0 ? new Function1() { // from class: com.siteshield.blocker.security.BiometricAuthManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiometricAuthManager.authenticate$lambda$0((String) obj);
                }
            } : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extendForceModeWithFingerprint$lambda$3(MainActivity this$0, long $extraMinutes, Function0 $onExtended) {
        ForceModePrefs.INSTANCE.extendForceMode(this$0, $extraMinutes);
        $onExtended.invoke();
        return Unit.INSTANCE;
    }

    public final void verifyFingerprintForHardBlock(String label, final int durationMinutes, final Function0<Unit> onVerified, final Function1<? super String, Unit> onRejected) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onVerified, "onVerified");
        Intrinsics.checkNotNullParameter(onRejected, "onRejected");
        BiometricAuthManager.INSTANCE.authenticate(this, "Verify Identity to Hard Block", "Use fingerprint, face, PIN, or pattern to Hard Block " + label + ". Time cannot be changed and SiteShield cannot be uninstalled until it finishes.", true, true, new Function0() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.verifyFingerprintForHardBlock$lambda$4(durationMinutes, this, onVerified);
            }
        }, new Function1() { // from class: com.siteshield.blocker.MainActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.verifyFingerprintForHardBlock$lambda$5(onRejected, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit verifyFingerprintForHardBlock$lambda$4(int $durationMinutes, MainActivity this$0, Function0 $onVerified) {
        long until = System.currentTimeMillis() + (((long) RangesKt.coerceAtLeast($durationMinutes, 1)) * 60000);
        ForceModePrefs.INSTANCE.registerHardBlockLockUntil(this$0, until);
        this$0.hardBlockAntiUninstallActive.setValue(true);
        this$0.effectiveLockRemainingText.setValue(ForceModePrefs.INSTANCE.formatEffectiveLockRemaining(this$0));
        $onVerified.invoke();
        if (UsageTracker.INSTANCE.hasUsageAccessPermission(this$0)) {
            this$0.launchUsageGuardService(true);
        }
        if (!ShieldDeviceAdminReceiver.INSTANCE.isAdminActive(this$0)) {
            this$0.requestDeviceAdminForForceMode();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit verifyFingerprintForHardBlock$lambda$5(Function1 $onRejected, String err) {
        Intrinsics.checkNotNullParameter(err, "err");
        $onRejected.invoke(err);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshSystemStates() {
        this.accessibilityActive.setValue(Boolean.valueOf(isBrowserGuardEnabled()));
        this.usageAccessActive.setValue(Boolean.valueOf(UsageTracker.INSTANCE.hasUsageAccessPermission(this)));
        this.overlayActive.setValue(Boolean.valueOf(VpnCoexistenceHelper.INSTANCE.hasOverlayPermission(this)));
        this.deviceAdminActive.setValue(Boolean.valueOf(ShieldDeviceAdminReceiver.INSTANCE.isAdminActive(this)));
        this.batteryUnrestricted.setValue(Boolean.valueOf(UsageTracker.INSTANCE.isBatteryUnrestricted(this)));
        this.forceModeActive.setValue(Boolean.valueOf(ForceModePrefs.INSTANCE.isForceModeActive(this)));
        this.forceRemainingText.setValue(ForceModePrefs.INSTANCE.formatRemaining(this));
        this.hardBlockAntiUninstallActive.setValue(Boolean.valueOf(ForceModePrefs.INSTANCE.isHardBlockLockActive(this)));
        this.effectiveLockRemainingText.setValue(ForceModePrefs.INSTANCE.formatEffectiveLockRemaining(this));
        this.forceRecoveryNote.setValue(ForceModePrefs.INSTANCE.getRecoveryNote(this));
        this.biometricLockEnabled.setValue(Boolean.valueOf(SecurityPrefs.INSTANCE.isAppLockEnabled(this)));
        this.forceModeFingerprintRequired.setValue(Boolean.valueOf(SecurityPrefs.INSTANCE.isForceModeFingerprintRequired(this)));
        this.settingsFingerprintRequired.setValue(Boolean.valueOf(SecurityPrefs.INSTANCE.isSettingsFingerprintRequired(this)));
        this.lockOnBackground.setValue(Boolean.valueOf(SecurityPrefs.INSTANCE.isLockOnBackground(this)));
        this.deviceCredentialFallback.setValue(Boolean.valueOf(SecurityPrefs.INSTANCE.isDeviceCredentialFallbackAllowed(this)));
    }

    public final void requestDeviceAdminForForceMode() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", ShieldDeviceAdminReceiver.INSTANCE.getComponentName(this));
        intent.putExtra("android.app.extra.ADD_EXPLANATION", getString(C2261R.string.device_admin_description));
        startActivity(intent);
    }

    public final boolean releaseDeviceAdminAfterPeriod() {
        boolean released = ShieldDeviceAdminReceiver.INSTANCE.releaseAdminIfPeriodEnded(this);
        refreshSystemStates();
        return released;
    }

    private final boolean isBrowserGuardEnabled() {
        String enabledServices = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
        if (enabledServices == null) {
            return false;
        }
        String expectedComponent = getPackageName() + "/" + BrowserAccessibilityService.class.getName();
        TextUtils.SimpleStringSplitter splitter = new TextUtils.SimpleStringSplitter(':');
        splitter.setString(enabledServices);
        while (splitter.hasNext()) {
            if (StringsKt.equals(splitter.next(), expectedComponent, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchUsageGuardService(boolean start) {
        Intent intent = new Intent(this, (Class<?>) UsageGuardService.class);
        intent.setAction(start ? UsageGuardService.ACTION_START : UsageGuardService.ACTION_STOP);
        if (start) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }
}
