package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $accessibilityGuardActive;
    final /* synthetic */ boolean $batteryUnrestricted;
    final /* synthetic */ boolean $deviceAdminActive;
    final /* synthetic */ Function0<Unit> $onOpenAccessibility;
    final /* synthetic */ Function0<Unit> $onOpenOverlay;
    final /* synthetic */ Function0<Unit> $onOpenUsageAccess;
    final /* synthetic */ Function0<Unit> $onRequestBattery;
    final /* synthetic */ Function0<Unit> $onRequestDeviceAdmin;
    final /* synthetic */ boolean $overlayGranted;
    final /* synthetic */ MutableState<Boolean> $showRestrictedGuide$delegate;
    final /* synthetic */ MutableIntState $step$delegate;
    final /* synthetic */ boolean $usageAccessGranted;

    SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3(boolean z, Function0<Unit> function0, boolean z2, Function0<Unit> function1, boolean z3, Function0<Unit> function2, boolean z4, Function0<Unit> function3, boolean z5, Function0<Unit> function4, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
        this.$usageAccessGranted = z;
        this.$onOpenUsageAccess = function0;
        this.$overlayGranted = z2;
        this.$onOpenOverlay = function1;
        this.$accessibilityGuardActive = z3;
        this.$onOpenAccessibility = function2;
        this.$batteryUnrestricted = z4;
        this.$onRequestBattery = function3;
        this.$deviceAdminActive = z5;
        this.$onRequestDeviceAdmin = function4;
        this.$step$delegate = mutableIntState;
        this.$showRestrictedGuide$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0183  */
    /* JADX WARN: Code duplicated, block: B:29:0x0246  */
    /* JADX WARN: Code duplicated, block: B:31:0x0331  */
    /* JADX WARN: Code duplicated, block: B:32:0x033d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0379  */
    /* JADX WARN: Code duplicated, block: B:37:0x0457  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        Object it$iv;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C4184@212600L5210:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-832904370, $changed, -1, "com.siteshield.blocker.ui.OnboardingWizardScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:4184)");
        }
        Modifier modifier$iv = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(20));
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(14));
        boolean z = this.$usageAccessGranted;
        Function0<Unit> function2 = this.$onOpenUsageAccess;
        boolean z2 = this.$overlayGranted;
        Function0<Unit> function3 = this.$onOpenOverlay;
        boolean z3 = this.$accessibilityGuardActive;
        Function0<Unit> function4 = this.$onOpenAccessibility;
        boolean z4 = this.$batteryUnrestricted;
        Function0<Unit> function5 = this.$onRequestBattery;
        boolean z5 = this.$deviceAdminActive;
        Function0<Unit> function6 = this.$onRequestDeviceAdmin;
        MutableIntState mutableIntState = this.$step$delegate;
        final MutableState<Boolean> mutableState = this.$showRestrictedGuide$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
        int $changed$iv$iv = (54 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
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
        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            function1 = function0;
            localMap$iv$iv = localMap$iv$iv2;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 544075189, "C:SiteShieldApp.kt#5vm9p5");
            switch (SiteShieldAppKt.OnboardingWizardScreen$lambda$298(mutableIntState)) {
                case 0:
                    $composer.startReplaceGroup(544000075);
                    ComposerKt.sourceInformation($composer, "4187@212912L7,4187@212801L119,4188@213036L8,4188@212953L92,4193@213400L8,4189@213078L364,4195@213501L8,4195@213475L35,4196@213543L119,4197@213721L8,4197@213695L35,4198@213763L115");
                    TextKt.m2492Text4IGK_g("STEP 1 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 130962);
                    TextKt.m2492Text4IGK_g("Enable App Blocker", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                    TextKt.m2492Text4IGK_g("Grant Usage Access and Display Over Other Apps so SiteShield can block distracting apps without touching your phone's VPN.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 6, 130034);
                    DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer, 0), $composer, 0, 3);
                    $composer2 = $composer;
                    SiteShieldAppKt.PermissionRow("Usage Access", "Detects blocked apps & tracks daily time limits", z, function2, $composer, 54);
                    DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                    SiteShieldAppKt.PermissionRow("Display Over Other Apps", "Shows the block screen over blocked apps", z2, function3, $composer2, 54);
                    $composer2.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    break;
                case 1:
                    $composer.startReplaceGroup(545210067);
                    ComposerKt.sourceInformation($composer, "4201@214087L7,4201@213976L119,4202@214215L8,4202@214128L96,4207@214613L8,4203@214257L398,4209@214714L8,4209@214688L35,4210@214756L139,4213@215052L7,4214@215125L8,4217@215299L30,4211@214928L1557");
                    TextKt.m2492Text4IGK_g("STEP 2 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 130962);
                    TextKt.m2492Text4IGK_g("Enable Browser Blocker", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                    TextKt.m2492Text4IGK_g("Turn on SiteShield Browser Guard in Accessibility so blocked websites and URL keywords are stopped in Chrome, Firefox, Brave, Edge, Samsung Internet & more.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 6, 130034);
                    DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer, 0), $composer, 0, 3);
                    SiteShieldAppKt.PermissionRow("Browser Guard (Accessibility)", "Blocks websites & keywords inside browsers", z3, function4, $composer, 54);
                    RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                    long amber50 = SiteShieldAppKt.getAmber50($composer, 0);
                    BorderStroke borderStrokeM382BorderStrokecXLIe8U = BorderStrokeKt.m382BorderStrokecXLIe8U(C1774Dp.m6419constructorimpl(1), SiteShieldAppKt.getAmber200($composer, 0));
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(1680196288);
                    ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                    it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3.invoke$lambda$2$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_4, amber50, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6837getLambda62$app_debug(), $composer, 12582912, 56);
                    $composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    $composer2 = $composer;
                    break;
                default:
                    $composer2 = $composer;
                    $composer2.startReplaceGroup(547756934);
                    ComposerKt.sourceInformation($composer2, "4234@216697L7,4234@216586L119,4235@216827L8,4235@216738L98,4240@217227L8,4236@216869L400,4242@217328L8,4242@217302L35,4243@217370L126,4244@217555L8,4244@217529L35,4245@217597L135");
                    TextKt.m2492Text4IGK_g("STEP 3 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer2, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 130962);
                    TextKt.m2492Text4IGK_g("Keep Protection Reliable", (Modifier) null, SiteShieldAppKt.getSlate900($composer2, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                    TextKt.m2492Text4IGK_g("Allow unrestricted battery so Android never pauses your shield in the background, and optionally enable Device Admin for Hard Block anti-uninstall protection.", (Modifier) null, SiteShieldAppKt.getSlate600($composer2, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 6, 130034);
                    DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                    SiteShieldAppKt.PermissionRow("Battery Unrestricted", "Prevents Android Doze from stopping protection", z4, function5, $composer2, 54);
                    DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                    SiteShieldAppKt.PermissionRow("Device Admin (Optional)", "Prevents uninstall only while Hard Block is active", z5, function6, $composer2, 54);
                    $composer2.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    break;
            }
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
        function1 = function0;
        localMap$iv$iv = localMap$iv$iv2;
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i3 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
        int i4 = ((54 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 544075189, "C:SiteShieldApp.kt#5vm9p5");
        switch (SiteShieldAppKt.OnboardingWizardScreen$lambda$298(mutableIntState)) {
            case 0:
                $composer.startReplaceGroup(544000075);
                ComposerKt.sourceInformation($composer, "4187@212912L7,4187@212801L119,4188@213036L8,4188@212953L92,4193@213400L8,4189@213078L364,4195@213501L8,4195@213475L35,4196@213543L119,4197@213721L8,4197@213695L35,4198@213763L115");
                TextKt.m2492Text4IGK_g("STEP 1 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 130962);
                TextKt.m2492Text4IGK_g("Enable App Blocker", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                TextKt.m2492Text4IGK_g("Grant Usage Access and Display Over Other Apps so SiteShield can block distracting apps without touching your phone's VPN.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 6, 130034);
                DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer, 0), $composer, 0, 3);
                $composer2 = $composer;
                SiteShieldAppKt.PermissionRow("Usage Access", "Detects blocked apps & tracks daily time limits", z, function2, $composer, 54);
                DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                SiteShieldAppKt.PermissionRow("Display Over Other Apps", "Shows the block screen over blocked apps", z2, function3, $composer2, 54);
                $composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
                break;
            case 1:
                $composer.startReplaceGroup(545210067);
                ComposerKt.sourceInformation($composer, "4201@214087L7,4201@213976L119,4202@214215L8,4202@214128L96,4207@214613L8,4203@214257L398,4209@214714L8,4209@214688L35,4210@214756L139,4213@215052L7,4214@215125L8,4217@215299L30,4211@214928L1557");
                TextKt.m2492Text4IGK_g("STEP 2 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 130962);
                TextKt.m2492Text4IGK_g("Enable Browser Blocker", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                TextKt.m2492Text4IGK_g("Turn on SiteShield Browser Guard in Accessibility so blocked websites and URL keywords are stopped in Chrome, Firefox, Brave, Edge, Samsung Internet & more.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 6, 130034);
                DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer, 0), $composer, 0, 3);
                SiteShieldAppKt.PermissionRow("Browser Guard (Accessibility)", "Blocks websites & keywords inside browsers", z3, function4, $composer, 54);
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                long amber51 = SiteShieldAppKt.getAmber50($composer, 0);
                BorderStroke borderStrokeM382BorderStrokecXLIe8U2 = BorderStrokeKt.m382BorderStrokecXLIe8U(C1774Dp.m6419constructorimpl(1), SiteShieldAppKt.getAmber200($composer, 0));
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1680196288);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$OnboardingWizardScreen$4$1$1$3.invoke$lambda$2$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) value$iv, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_5, amber51, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U2, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6837getLambda62$app_debug(), $composer, 12582912, 56);
                $composer.endReplaceGroup();
                Unit unit5 = Unit.INSTANCE;
                $composer2 = $composer;
                break;
            default:
                $composer2 = $composer;
                $composer2.startReplaceGroup(547756934);
                ComposerKt.sourceInformation($composer2, "4234@216697L7,4234@216586L119,4235@216827L8,4235@216738L98,4240@217227L8,4236@216869L400,4242@217328L8,4242@217302L35,4243@217370L126,4244@217555L8,4244@217529L35,4245@217597L135");
                TextKt.m2492Text4IGK_g("STEP 3 OF 3", (Modifier) null, SiteShieldAppKt.getTeal700($composer2, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 130962);
                TextKt.m2492Text4IGK_g("Keep Protection Reliable", (Modifier) null, SiteShieldAppKt.getSlate900($composer2, 0), TextUnitKt.getSp(21), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                TextKt.m2492Text4IGK_g("Allow unrestricted battery so Android never pauses your shield in the background, and optionally enable Device Admin for Hard Block anti-uninstall protection.", (Modifier) null, SiteShieldAppKt.getSlate600($composer2, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 6, 130034);
                DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                SiteShieldAppKt.PermissionRow("Battery Unrestricted", "Prevents Android Doze from stopping protection", z4, function5, $composer2, 54);
                DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, SiteShieldAppKt.getSlate100($composer2, 0), $composer2, 0, 3);
                SiteShieldAppKt.PermissionRow("Device Admin (Optional)", "Prevents uninstall only while Hard Block is active", z5, function6, $composer2, 54);
                $composer2.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
                break;
        }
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $showRestrictedGuide$delegate) {
        SiteShieldAppKt.OnboardingWizardScreen$lambda$302($showRestrictedGuide$delegate, true);
        return Unit.INSTANCE;
    }
}
