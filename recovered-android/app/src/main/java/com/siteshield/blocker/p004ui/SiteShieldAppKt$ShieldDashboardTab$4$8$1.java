package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FingerprintKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.ScheduleKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.vector.ImageVector;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
final class SiteShieldAppKt$ShieldDashboardTab$4$8$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int $activeNowSchedulesCount;
    final /* synthetic */ boolean $biometricLockEnabled;
    final /* synthetic */ int $enabledSchedulesCount;
    final /* synthetic */ boolean $forceModeActive;
    final /* synthetic */ String $forceRemainingText;
    final /* synthetic */ Function1<Integer, Unit> $onNavigateTab;
    final /* synthetic */ Function0<Unit> $onOpenForceMode;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$ShieldDashboardTab$4$8$1(boolean z, String str, Function0<Unit> function0, boolean z2, Function1<? super Integer, Unit> function1, int i, int i2) {
        this.$forceModeActive = z;
        this.$forceRemainingText = str;
        this.$onOpenForceMode = function0;
        this.$biometricLockEnabled = z2;
        this.$onNavigateTab = function1;
        this.$activeNowSchedulesCount = i;
        this.$enabledSchedulesCount = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        long slate700;
        long slate100;
        long slate500;
        long slate501;
        Object value$iv;
        Object value$iv2;
        ComposerKt.sourceInformation($composer, "C1332@63381L2001:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1646937654, $changed, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:1332)");
            }
            boolean z = this.$forceModeActive;
            String str = this.$forceRemainingText;
            Function0<Unit> function1 = this.$onOpenForceMode;
            boolean z2 = this.$biometricLockEnabled;
            final Function1<Integer, Unit> function2 = this.$onNavigateTab;
            int i = this.$activeNowSchedulesCount;
            int i2 = this.$enabledSchedulesCount;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = str;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1734148486, "C1333@63410L636,1343@64093L8,1343@64067L84,1346@64280L7,1347@64322L6,1352@64652L20,1344@64172L522,1354@64741L8,1354@64715L84,1357@64925L8,1358@64968L8,1362@65278L8,1363@65322L20,1355@64820L544:SiteShieldApp.kt#5vm9p5");
            ImageVector lock = LockKt.getLock(Icons.Outlined.INSTANCE);
            if (z) {
                $composer.startReplaceGroup(-636794431);
                ComposerKt.sourceInformation($composer, "1335@63532L6");
                slate700 = SiteShieldAppKt.getRed700($composer, 0);
            } else {
                $composer.startReplaceGroup(-636794045);
                ComposerKt.sourceInformation($composer, "1335@63544L8");
                slate700 = SiteShieldAppKt.getSlate700($composer, 0);
            }
            $composer.endReplaceGroup();
            if (z) {
                $composer.startReplaceGroup(-636792000);
                ComposerKt.sourceInformation($composer, "1336@63608L5");
                slate100 = SiteShieldAppKt.getRed50($composer, 0);
            } else {
                $composer.startReplaceGroup(-636791645);
                ComposerKt.sourceInformation($composer, "1336@63619L8");
                slate100 = SiteShieldAppKt.getSlate100($composer, 0);
            }
            $composer.endReplaceGroup();
            String str3 = z ? "Uninstall locked until timer ends" : "Lock app against uninstall";
            if (!z) {
                str2 = "Set up";
            }
            if (z) {
                $composer.startReplaceGroup(-636780959);
                ComposerKt.sourceInformation($composer, "1340@63953L6");
                slate500 = SiteShieldAppKt.getRed700($composer, 0);
            } else {
                $composer.startReplaceGroup(-636780573);
                ComposerKt.sourceInformation($composer, "1340@63965L8");
                slate500 = SiteShieldAppKt.getSlate500($composer, 0);
            }
            $composer.endReplaceGroup();
            SiteShieldAppKt.m6858SafeguardRowdCO4xhs(lock, slate700, slate100, "Force Mode", str3, str2, slate500, function1, $composer, 3072);
            DividerKt.m1871HorizontalDivider9IZ8Weo(PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(14), 0.0f, 2, null), 0.0f, SiteShieldAppKt.getCanvasBg($composer, 0), $composer, 6, 2);
            ImageVector fingerprint = FingerprintKt.getFingerprint(Icons.Outlined.INSTANCE);
            long teal700 = SiteShieldAppKt.getTeal700($composer, 0);
            long teal50 = SiteShieldAppKt.getTeal50($composer, 0);
            String str4 = z2 ? "On" : "Off";
            if (z2) {
                $composer.startReplaceGroup(-636760414);
                ComposerKt.sourceInformation($composer, "1351@64595L7");
                slate501 = SiteShieldAppKt.getTeal700($composer, 0);
            } else {
                $composer.startReplaceGroup(-636759997);
                ComposerKt.sourceInformation($composer, "1351@64608L8");
                slate501 = SiteShieldAppKt.getSlate500($composer, 0);
            }
            $composer.endReplaceGroup();
            long j = slate501;
            $composer.startReplaceGroup(-636758577);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function2);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$8$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$ShieldDashboardTab$4$8$1.invoke$lambda$4$lambda$1$lambda$0(function2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            SiteShieldAppKt.m6858SafeguardRowdCO4xhs(fingerprint, teal700, teal50, "Device Lock", "Fingerprint, PIN, or pattern access", str4, j, (Function0) value$iv, $composer, 27648);
            DividerKt.m1871HorizontalDivider9IZ8Weo(PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(14), 0.0f, 2, null), 0.0f, SiteShieldAppKt.getCanvasBg($composer, 0), $composer, 6, 2);
            ImageVector schedule = ScheduleKt.getSchedule(Icons.Outlined.INSTANCE);
            long slate701 = SiteShieldAppKt.getSlate700($composer, 0);
            long slate101 = SiteShieldAppKt.getSlate100($composer, 0);
            String str5 = i > 0 ? i + " active right now" : "Scheduled blocking windows";
            String str6 = i2 + " active";
            long slate600 = SiteShieldAppKt.getSlate600($composer, 0);
            $composer.startReplaceGroup(-636737137);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(function2);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$8$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$ShieldDashboardTab$4$8$1.invoke$lambda$4$lambda$3$lambda$2(function2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceGroup();
            SiteShieldAppKt.m6858SafeguardRowdCO4xhs(schedule, slate701, slate101, "Schedules", str5, str6, slate600, (Function0) value$iv2, $composer, 3072);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 $onNavigateTab) {
        $onNavigateTab.invoke(3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 $onNavigateTab) {
        $onNavigateTab.invoke(2);
        return Unit.INSTANCE;
    }
}
