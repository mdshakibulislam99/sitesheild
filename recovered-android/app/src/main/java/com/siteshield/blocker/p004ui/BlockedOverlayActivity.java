package com.siteshield.blocker.p004ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.layout.ContentScale;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.font.GenericFontFamily;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.WindowCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.siteshield.blocker.C2261R;
import com.siteshield.blocker.MainActivity;
import com.siteshield.blocker.data.EnginePrefs;
import com.siteshield.blocker.data.ForceModePrefs;
import com.siteshield.blocker.p004ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BlockedOverlayActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m89d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002"}, m90d2 = {"Lcom/siteshield/blocker/ui/BlockedOverlayActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "goHomeAndFinish", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_debug", "nowMs", ""}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class BlockedOverlayActivity extends ComponentActivity {
    public static final int $stable = 0;
    public static final String EXTRA_BLOCKED_HOST = "extra_blocked_host";
    public static final String EXTRA_IS_FORCE_TAMPER = "extra_is_force_tamper";
    public static final String EXTRA_IS_PREVIEW = "extra_is_preview";
    public static final String EXTRA_ITEM_HARD_BLOCK_UNTIL = "extra_item_hard_block_until";
    public static final String EXTRA_MATCHED_RULE = "extra_matched_rule";

    /* JADX INFO: Access modifiers changed from: private */
    public final void goHomeAndFinish() {
        Intent homeIntent = new Intent("android.intent.action.MAIN");
        homeIntent.addCategory("android.intent.category.HOME");
        homeIntent.setFlags(268435456);
        startActivity(homeIntent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final boolean isPreview = getIntent().getBooleanExtra(EXTRA_IS_PREVIEW, false);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (!isPreview) {
                    this.goHomeAndFinish();
                } else {
                    this.finish();
                }
            }
        });
        String stringExtra = getIntent().getStringExtra(EXTRA_BLOCKED_HOST);
        if (stringExtra == null) {
            stringExtra = "Blocked Item";
        }
        String blockedHost = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(EXTRA_MATCHED_RULE);
        String matchedRule = stringExtra2 == null ? blockedHost : stringExtra2;
        boolean isForceTamper = getIntent().getBooleanExtra(EXTRA_IS_FORCE_TAMPER, false);
        long itemHardBlockUntil = getIntent().getLongExtra(EXTRA_ITEM_HARD_BLOCK_UNTIL, 0L);
        String customMessage = EnginePrefs.INSTANCE.getCustomBlockMessage(this);
        String themePref = EnginePrefs.INSTANCE.getThemeMode(this);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(220185545, true, new C23332(themePref, itemHardBlockUntil, this, isForceTamper, blockedHost, matchedRule, customMessage, isPreview)), 1, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2 */
    /* JADX INFO: compiled from: BlockedOverlayActivity.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    static final class C23332 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $blockedHost;
        final /* synthetic */ String $customMessage;
        final /* synthetic */ boolean $isForceTamper;
        final /* synthetic */ boolean $isPreview;
        final /* synthetic */ long $itemHardBlockUntil;
        final /* synthetic */ String $matchedRule;
        final /* synthetic */ String $themePref;
        final /* synthetic */ BlockedOverlayActivity this$0;

        C23332(String str, long j, BlockedOverlayActivity blockedOverlayActivity, boolean z, String str2, String str3, String str4, boolean z2) {
            this.$themePref = str;
            this.$itemHardBlockUntil = j;
            this.this$0 = blockedOverlayActivity;
            this.$isForceTamper = z;
            this.$blockedHost = str2;
            this.$matchedRule = str3;
            this.$customMessage = str4;
            this.$isPreview = z2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            final boolean isDark;
            Object value$iv;
            BlockedOverlayActivity$onCreate$2$1$1 value$iv2;
            final String activeCountdownLabel;
            final String activeCountdownText;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C74@3042L59,75@3135L152,75@3114L173,100@4413L458,100@4402L469,111@4921L7596,111@4885L7632:BlockedOverlayActivity.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(220185545, $changed, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous> (BlockedOverlayActivity.kt:69)");
                }
                String str = this.$themePref;
                $composer.startReplaceGroup(2145289966);
                ComposerKt.sourceInformation($composer, "72@2981L21");
                if (Intrinsics.areEqual(str, "dark")) {
                    isDark = true;
                } else {
                    isDark = Intrinsics.areEqual(str, "light") ? false : DarkThemeKt.isSystemInDarkTheme($composer, 0);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(2145295259);
                ComposerKt.sourceInformation($composer, "CC(remember):BlockedOverlayActivity.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                MutableLongState nowMs$delegate = (MutableLongState) value$iv;
                $composer.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                $composer.startReplaceGroup(2145298328);
                ComposerKt.sourceInformation($composer, "CC(remember):BlockedOverlayActivity.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new BlockedOverlayActivity$onCreate$2$1$1(nowMs$delegate, null);
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer, 6);
                final long itemHardRemaining = RangesKt.coerceAtLeast(this.$itemHardBlockUntil - invoke$lambda$1(nowMs$delegate), 0L);
                long focusRemaining = EnginePrefs.INSTANCE.getFocusSessionRemainingMs(this.this$0, invoke$lambda$1(nowMs$delegate));
                long lockRemaining = ForceModePrefs.INSTANCE.getEffectiveLockRemainingMillis(this.this$0);
                if (itemHardRemaining > 0) {
                    activeCountdownLabel = "Hard Block Remaining";
                } else if (this.$isForceTamper && lockRemaining > 0) {
                    activeCountdownLabel = "Uninstall Lock Remaining";
                } else if (focusRemaining > 0) {
                    activeCountdownLabel = "Focus Session Remaining";
                } else {
                    activeCountdownLabel = lockRemaining > 0 ? "Commitment Remaining" : null;
                }
                if (itemHardRemaining > 0) {
                    activeCountdownText = ForceModePrefs.INSTANCE.formatMillis(itemHardRemaining);
                } else if (this.$isForceTamper && lockRemaining > 0) {
                    activeCountdownText = ForceModePrefs.INSTANCE.formatMillis(lockRemaining);
                } else if (focusRemaining > 0) {
                    activeCountdownText = ForceModePrefs.INSTANCE.formatMillis(focusRemaining);
                } else {
                    activeCountdownText = lockRemaining > 0 ? ForceModePrefs.INSTANCE.formatMillis(lockRemaining) : null;
                }
                $composer.startReplaceGroup(2145339530);
                ComposerKt.sourceInformation($composer, "CC(remember):BlockedOverlayActivity.kt#9igjgp");
                boolean invalid$iv = $composer.changed(isDark) | $composer.changed(this.this$0);
                final BlockedOverlayActivity blockedOverlayActivity = this.this$0;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BlockedOverlayActivity.C23332.invoke$lambda$5$lambda$4(isDark, blockedOverlayActivity);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer.endReplaceGroup();
                EffectsKt.SideEffect((Function0) value$iv3, $composer, 0);
                final boolean z = this.$isForceTamper;
                final String str2 = this.$blockedHost;
                final String str3 = this.$matchedRule;
                final String str4 = this.$customMessage;
                final boolean z2 = this.$isPreview;
                final BlockedOverlayActivity blockedOverlayActivity2 = this.this$0;
                ThemeKt.SiteShieldTheme(isDark, ComposableLambdaKt.rememberComposableLambda(-935081828, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.2.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C114@5045L11,115@5086L7417,112@4939L7564:BlockedOverlayActivity.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-935081828, $changed2, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous>.<anonymous> (BlockedOverlayActivity.kt:112)");
                            }
                            SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getBackground(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(512456567, true, new AnonymousClass1(z, itemHardRemaining, str2, str3, activeCountdownLabel, activeCountdownText, str4, z2, blockedOverlayActivity2), $composer2, 54), $composer2, 12582918, 122);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: BlockedOverlayActivity.kt */
                    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ String $activeCountdownLabel;
                        final /* synthetic */ String $activeCountdownText;
                        final /* synthetic */ String $blockedHost;
                        final /* synthetic */ String $customMessage;
                        final /* synthetic */ boolean $isForceTamper;
                        final /* synthetic */ boolean $isPreview;
                        final /* synthetic */ long $itemHardRemaining;
                        final /* synthetic */ String $matchedRule;
                        final /* synthetic */ BlockedOverlayActivity this$0;

                        AnonymousClass1(boolean z, long j, String str, String str2, String str3, String str4, String str5, boolean z2, BlockedOverlayActivity blockedOverlayActivity) {
                            this.$isForceTamper = z;
                            this.$itemHardRemaining = j;
                            this.$blockedHost = str;
                            this.$matchedRule = str2;
                            this.$activeCountdownLabel = str3;
                            this.$activeCountdownText = str4;
                            this.$customMessage = str5;
                            this.$isPreview = z2;
                            this.this$0 = blockedOverlayActivity;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            String str;
                            Composer $composer2;
                            Object value$iv;
                            Object value$iv2;
                            ComposerKt.sourceInformation($composer, "C116@5108L7377:BlockedOverlayActivity.kt#5vm9p5");
                            if (($changed & 3) == 2 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(512456567, $changed, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (BlockedOverlayActivity.kt:116)");
                            }
                            Modifier modifier$iv = PaddingKt.m800padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(28));
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                            final boolean z = this.$isForceTamper;
                            final long j = this.$itemHardRemaining;
                            String str2 = this.$blockedHost;
                            String str3 = this.$matchedRule;
                            final String str4 = this.$activeCountdownLabel;
                            final String str5 = this.$activeCountdownText;
                            final String str6 = this.$customMessage;
                            final boolean z2 = this.$isPreview;
                            final BlockedOverlayActivity blockedOverlayActivity = this.this$0;
                            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3452constructorimpl($composer);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i2 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 163729716, "C147@6774L30,154@7170L10,148@6829L507,169@7951L30,176@8301L10,177@8373L11,170@8006L479,231@11369L30,233@11470L50,238@11754L121,232@11424L451:BlockedOverlayActivity.kt#5vm9p5");
                            if (z || j > 0) {
                                $composer.startReplaceGroup(163582496);
                                ComposerKt.sourceInformation($composer, "126@5642L11,124@5512L781");
                                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(18));
                                long error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                                SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(64)), roundedCornerShapeM1083RoundedCornerShape0680j_4, Color.m3957copywmQWz5c(error, (14 & 1) != 0 ? Color.m3961getAlphaimpl(error) : 0.14f, (14 & 2) != 0 ? Color.m3965getRedimpl(error) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(error) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(error) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableSingletons$BlockedOverlayActivityKt.INSTANCE.m6777getLambda1$app_debug(), $composer, 12582918, MenuKt.InTransitionDuration);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(164405949);
                                ComposerKt.sourceInformation($composer, "140@6404L51,139@6355L368");
                                ImageKt.Image(PainterResources_androidKt.painterResource(C2261R.drawable.ic_siteshield_logo, $composer, 0), "SiteShield", ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(64)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(16))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 48, MenuKt.InTransitionDuration);
                                $composer.endReplaceGroup();
                            }
                            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(20)), $composer, 6);
                            if (z) {
                                str = str2;
                            } else {
                                str = j > 0 ? "Hard Blocked by SiteShield" : "Blocked by SiteShield";
                            }
                            TextKt.m2492Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6301boximpl(TextAlign.INSTANCE.m6308getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, ProfileVerifier.CompilationStatus.f194xf2722a21, 0, 64990);
                            $composer.startReplaceGroup(-687399950);
                            ComposerKt.sourceInformation($composer, "159@7411L29,163@7648L11,164@7721L10,160@7469L431");
                            if (z) {
                                $composer2 = $composer;
                            } else {
                                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
                                $composer2 = $composer;
                                TextKt.m2492Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, TextAlign.m6301boximpl(TextAlign.INSTANCE.m6308getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer2, ProfileVerifier.CompilationStatus.f194xf2722a21, 0, 64922);
                            }
                            $composer2.endReplaceGroup();
                            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10)), $composer2, 6);
                            TextKt.m2492Text4IGK_g(z ? str3 : "Blocked using rule \"" + str3 + "\".", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6301boximpl(TextAlign.INSTANCE.m6308getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65018);
                            $composer2.startReplaceGroup(-687361829);
                            ComposerKt.sourceInformation($composer2, "182@8606L30,185@8795L11,187@8913L1458,183@8665L1706");
                            if (str4 != null && r18 != 0) {
                                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), $composer2, 6);
                                SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(467846739, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed2) {
                                        long j2;
                                        ComposerKt.sourceInformation($composer3, "C188@8947L1394:BlockedOverlayActivity.kt#5vm9p5");
                                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(467846739, $changed2, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BlockedOverlayActivity.kt:188)");
                                        }
                                        Modifier modifier$iv2 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18), C1774Dp.m6419constructorimpl(14));
                                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                                        String str7 = str4;
                                        long j3 = j;
                                        boolean z3 = z;
                                        String str8 = str5;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                        int $changed$iv$iv2 = (390 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            $composer3.createNode(constructor2);
                                        } else {
                                            $composer3.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3452constructorimpl($composer3);
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                        }
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i4 = ((390 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -2010721498, "C196@9484L11,192@9217L333,198@9587L29,199@9653L654:BlockedOverlayActivity.kt#5vm9p5");
                                        TextKt.m2492Text4IGK_g(str7, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                                        SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer3, 6);
                                        GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                                        long sp = TextUnitKt.getSp(24);
                                        FontWeight bold = FontWeight.INSTANCE.getBold();
                                        if (j3 > 0 || z3) {
                                            $composer3.startReplaceGroup(-2009952048);
                                            ComposerKt.sourceInformation($composer3, "205@10083L11");
                                            long error2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError();
                                            $composer3.endReplaceGroup();
                                            j2 = error2;
                                        } else {
                                            $composer3.startReplaceGroup(-2009827986);
                                            ComposerKt.sourceInformation($composer3, "207@10208L11");
                                            long primary = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                                            $composer3.endReplaceGroup();
                                            j2 = primary;
                                        }
                                        TextKt.m2492Text4IGK_g(str8, (Modifier) null, j2, sp, (FontStyle) null, bold, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54), $composer2, 12582918, MenuKt.InTransitionDuration);
                            }
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(-687301611);
                            ComposerKt.sourceInformation($composer2, "215@10485L30,218@10674L11,220@10819L498,216@10544L773");
                            if (!StringsKt.isBlank(str6)) {
                                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(14)), $composer2, 6);
                                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(16));
                                long surfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant();
                                SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1083RoundedCornerShape0680j_5, Color.m3957copywmQWz5c(surfaceVariant, (14 & 1) != 0 ? Color.m3961getAlphaimpl(surfaceVariant) : 0.65f, (14 & 2) != 0 ? Color.m3965getRedimpl(surfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(surfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(surfaceVariant) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1343720462, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1$1$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed2) {
                                        ComposerKt.sourceInformation($composer3, "C223@10982L10,224@11063L11,221@10853L434:BlockedOverlayActivity.kt#5vm9p5");
                                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1343720462, $changed2, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BlockedOverlayActivity.kt:221)");
                                        }
                                        TextKt.m2492Text4IGK_g("\"" + str6 + "\"", PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18), C1774Dp.m6419constructorimpl(14)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6301boximpl(TextAlign.INSTANCE.m6308getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 48, 0, 65016);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54), $composer2, 12582918, MenuKt.InTransitionDuration);
                            }
                            $composer2.endReplaceGroup();
                            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(26)), $composer2, 6);
                            $composer2.startReplaceGroup(-687268977);
                            ComposerKt.sourceInformation($composer2, "CC(remember):BlockedOverlayActivity.kt#9igjgp");
                            boolean invalid$iv = $composer2.changed(z2) | $composer2.changed(blockedOverlayActivity);
                            Composer $this$cache$iv = $composer2;
                            Object it$iv = $this$cache$iv.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return BlockedOverlayActivity.C23332.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(z2, blockedOverlayActivity);
                                    }
                                };
                                $this$cache$iv.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer2.endReplaceGroup();
                            ButtonKt.Button((Function0) value$iv, SizeKt.m831height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(50)), false, RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14)), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1311559343, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1$1$4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Button, Composer $composer3, int $changed2) {
                                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                    ComposerKt.sourceInformation($composer3, "C239@11784L65:BlockedOverlayActivity.kt#5vm9p5");
                                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1311559343, $changed2, -1, "com.siteshield.blocker.ui.BlockedOverlayActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BlockedOverlayActivity.kt:239)");
                                    }
                                    TextKt.m2492Text4IGK_g(z2 ? "Close Preview" : "Return to Home Screen", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54), $composer2, 805306416, 500);
                            $composer2.startReplaceGroup(-687254704);
                            ComposerKt.sourceInformation($composer2, "242@11946L29,244@12058L193,243@12004L433");
                            if (!z2) {
                                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                $composer2.startReplaceGroup(-687250018);
                                ComposerKt.sourceInformation($composer2, "CC(remember):BlockedOverlayActivity.kt#9igjgp");
                                boolean invalid$iv2 = $composer2.changed(blockedOverlayActivity);
                                Composer $this$cache$iv2 = $composer2;
                                Object it$iv2 = $this$cache$iv2.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$3$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BlockedOverlayActivity.C23332.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(blockedOverlayActivity);
                                        }
                                    };
                                    $this$cache$iv2.updateRememberedValue(value$iv2);
                                } else {
                                    value$iv2 = it$iv2;
                                }
                                $composer2.endReplaceGroup();
                                ButtonKt.TextButton((Function0) value$iv2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$BlockedOverlayActivityKt.INSTANCE.m6778getLambda2$app_debug(), $composer2, 805306416, 508);
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$1$lambda$0(boolean $isPreview, BlockedOverlayActivity this$0) {
                            if ($isPreview) {
                                this$0.finish();
                            } else {
                                this$0.goHomeAndFinish();
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(BlockedOverlayActivity this$0) {
                            this$0.startActivity(new Intent(this$0, (Class<?>) MainActivity.class));
                            this$0.finish();
                            return Unit.INSTANCE;
                        }
                    }
                }, $composer, 54), $composer, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        private static final long invoke$lambda$1(MutableLongState $nowMs$delegate) {
            MutableLongState $this$getValue$iv = $nowMs$delegate;
            return $this$getValue$iv.getLongValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(boolean $isDark, BlockedOverlayActivity this$0) {
            int barColor;
            if ($isDark) {
                barColor = ColorKt.m4013toArgb8_81llA(ColorKt.Color(4278915356L));
            } else {
                barColor = ColorKt.m4013toArgb8_81llA(ColorKt.Color(4294112503L));
            }
            this$0.getWindow().setStatusBarColor(barColor);
            WindowCompat.getInsetsController(this$0.getWindow(), this$0.getWindow().getDecorView()).setAppearanceLightStatusBars(!$isDark);
            return Unit.INSTANCE;
        }
    }
}
