package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.GppMaybeKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.SmartphoneKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.p000ui.graphics.vector.ImageVector;
import androidx.compose.p000ui.layout.ContentScale;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.siteshield.blocker.C2261R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$ShieldDashboardTab$4$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $accessibilityGuardActive;
    final /* synthetic */ int $activeAppsCount;
    final /* synthetic */ int $activeKeywordsCount;
    final /* synthetic */ int $activeSitesCount;
    final /* synthetic */ boolean $anyUninstallLockActive;
    final /* synthetic */ String $effectiveLockRemainingText;
    final /* synthetic */ boolean $forceModeActive;
    final /* synthetic */ boolean $isAnyActive;
    final /* synthetic */ Function0<Unit> $onOpenAccessibilitySettings;
    final /* synthetic */ Function1<Boolean, Unit> $onToggleUsageGuard;
    final /* synthetic */ MutableState<Boolean> $showRestrictedGuide$delegate;
    final /* synthetic */ boolean $usageGuardRunning;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$ShieldDashboardTab$4$1(boolean z, boolean z2, boolean z3, Function1<? super Boolean, Unit> function1, boolean z4, int i, int i2, int i3, Function0<Unit> function0, MutableState<Boolean> mutableState, String str, boolean z5) {
        this.$anyUninstallLockActive = z;
        this.$usageGuardRunning = z2;
        this.$isAnyActive = z3;
        this.$onToggleUsageGuard = function1;
        this.$accessibilityGuardActive = z4;
        this.$activeAppsCount = i;
        this.$activeSitesCount = i2;
        this.$activeKeywordsCount = i3;
        this.$onOpenAccessibilitySettings = function0;
        this.$showRestrictedGuide$delegate = mutableState;
        this.$effectiveLockRemainingText = str;
        this.$forceModeActive = z5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0676  */
    /* JADX WARN: Code duplicated, block: B:101:0x0682  */
    /* JADX WARN: Code duplicated, block: B:104:0x0710  */
    /* JADX WARN: Code duplicated, block: B:105:0x0728  */
    /* JADX WARN: Code duplicated, block: B:108:0x0792  */
    /* JADX WARN: Code duplicated, block: B:111:0x079e  */
    /* JADX WARN: Code duplicated, block: B:112:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:123:0x0841  */
    /* JADX WARN: Code duplicated, block: B:124:0x0892  */
    /* JADX WARN: Code duplicated, block: B:127:0x090e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0915 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0917  */
    /* JADX WARN: Code duplicated, block: B:130:0x091e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0966  */
    /* JADX WARN: Code duplicated, block: B:140:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:143:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:157:0x0b15 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:159:0x0b2d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0b2f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:176:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:177:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:182:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:185:0x0d6f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:197:0x0e78  */
    /* JADX WARN: Code duplicated, block: B:200:0x0e84  */
    /* JADX WARN: Code duplicated, block: B:201:0x0e8a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0f4e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0f51  */
    /* JADX WARN: Code duplicated, block: B:215:0x100f  */
    /* JADX WARN: Code duplicated, block: B:218:0x1037  */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x030e  */
    /* JADX WARN: Code duplicated, block: B:46:0x031a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0320  */
    /* JADX WARN: Code duplicated, block: B:58:0x0436  */
    /* JADX WARN: Code duplicated, block: B:61:0x0442  */
    /* JADX WARN: Code duplicated, block: B:62:0x0448  */
    /* JADX WARN: Code duplicated, block: B:73:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0556 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0558  */
    /* JADX WARN: Code duplicated, block: B:81:0x055d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x055f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0564  */
    /* JADX WARN: Code duplicated, block: B:86:0x0582  */
    /* JADX WARN: Code duplicated, block: B:87:0x058b  */
    /* JADX WARN: Code duplicated, block: B:92:0x060e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0614  */
    /* JADX WARN: Code duplicated, block: B:95:0x0630 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0632  */
    /* JADX WARN: Code duplicated, block: B:97:0x0658  */
    public final void invoke(Composer $composer, int $changed) {
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        long slate500;
        String str;
        long slate900;
        String str2;
        long slate600;
        long slate100;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        long j;
        boolean invalid$iv;
        Object value$iv;
        int compositeKeyHash$iv$iv5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        long jColor;
        boolean invalid$iv2;
        Object value$iv2;
        long amber50;
        Object it$iv;
        Object value$iv3;
        int compositeKeyHash$iv$iv6;
        Function0<ComposeUiNode> constructor6;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        int compositeKeyHash$iv$iv7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv7;
        String str3;
        ComposerKt.sourceInformation($composer, "C705@31588L13352:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1413476416, $changed, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous> (SiteShieldApp.kt:705)");
            }
            final boolean z = this.$anyUninstallLockActive;
            final boolean z2 = this.$usageGuardRunning;
            final boolean z3 = this.$isAnyActive;
            final Function1<Boolean, Unit> function6 = this.$onToggleUsageGuard;
            final boolean z4 = this.$accessibilityGuardActive;
            int i = this.$activeAppsCount;
            int i2 = this.$activeSitesCount;
            int i3 = this.$activeKeywordsCount;
            final Function0<Unit> function7 = this.$onOpenAccessibilitySettings;
            final MutableState<Boolean> mutableState = this.$showRestrictedGuide$delegate;
            String str4 = this.$effectiveLockRemainingText;
            boolean z5 = this.$forceModeActive;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor8);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1043127238, "C706@31613L11822:SiteShieldApp.kt#5vm9p5");
                Modifier modifier$iv2 = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18));
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i7 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1702973677, "C707@31678L3798,774@35498L30,787@36060L42,788@36125L1890,777@35594L2421,823@38037L29,826@38159L5258:SiteShieldApp.kt#5vm9p5");
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv3 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i9 = ((438 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u242 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -161246530, "C712@31923L2248,748@34196L29,749@34250L1204:SiteShieldApp.kt#5vm9p5");
                Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -256451551, "C713@31992L295,719@32316L29,720@32374L647,731@33050L29,732@33108L1037:SiteShieldApp.kt#5vm9p5");
                long sp = TextUnitKt.getSp(11);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                $composer.startReplaceGroup(823016511);
                ComposerKt.sourceInformation($composer, "717@32249L8");
                if (z3) {
                    slate500 = SiteShieldAppKt.Teal300;
                } else {
                    slate500 = SiteShieldAppKt.getSlate500($composer, 0);
                }
                $composer.endReplaceGroup();
                TextKt.m2492Text4IGK_g("Works alongside your VPN", (Modifier) null, slate500, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(3)), $composer, 6);
                if (!z2 && z4) {
                    str = "Protection Active";
                } else if (z2) {
                    str = "App Blocker Active";
                } else if (z4) {
                    str = "Browser Blocker Active";
                } else {
                    str = "Protection Paused";
                }
                long sp2 = TextUnitKt.getSp(20);
                FontWeight bold = FontWeight.INSTANCE.getBold();
                $composer.startReplaceGroup(823039875);
                ComposerKt.sourceInformation($composer, "729@32983L8");
                if (z3) {
                    slate900 = Color.INSTANCE.m3996getWhite0d7_KjU();
                } else {
                    slate900 = SiteShieldAppKt.getSlate900($composer, 0);
                }
                $composer.endReplaceGroup();
                TextKt.m2492Text4IGK_g(str, (Modifier) null, slate900, sp2, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
                if (z2 || !z4) {
                    if (z2) {
                        str2 = "Blocking " + i + " apps. Turn on Browser Blocker below for websites.";
                    } else if (z4) {
                        str2 = "Blocking " + i2 + " websites & " + i3 + " filters inside browsers.";
                    } else {
                        str2 = "Turn on App Blocker or Browser Blocker below to start.";
                    }
                } else {
                    str2 = "Guarding " + i + " apps, " + i2 + " sites & " + i3 + " filters silently.";
                }
                long sp3 = TextUnitKt.getSp(12);
                long sp4 = TextUnitKt.getSp(17);
                $composer.startReplaceGroup(823075657);
                ComposerKt.sourceInformation($composer, "745@34107L8");
                if (z3) {
                    slate600 = ColorKt.Color(4291548641L);
                } else {
                    slate600 = SiteShieldAppKt.getSlate600($composer, 0);
                }
                $composer.endReplaceGroup();
                TextKt.m2492Text4IGK_g(str2, (Modifier) null, slate600, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp4, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12)), $composer, 6);
                Modifier modifierClip = ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(44)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14)));
                $composer.startReplaceGroup(-2083333868);
                ComposerKt.sourceInformation($composer, "753@34507L8");
                if (z3) {
                    long j2 = SiteShieldAppKt.Teal300;
                    slate100 = Color.m3957copywmQWz5c(j2, (14 & 1) != 0 ? Color.m3961getAlphaimpl(j2) : 0.12f, (14 & 2) != 0 ? Color.m3965getRedimpl(j2) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(j2) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(j2) : 0.0f);
                } else {
                    slate100 = SiteShieldAppKt.getSlate100($composer, 0);
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv5 = BackgroundKt.m355backgroundbw27NRU$default(modifierClip, slate100, null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor4;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -253868972, "C:SiteShieldApp.kt#5vm9p5");
                if (z3) {
                    $composer.startReplaceGroup(-253862246);
                    ComposerKt.sourceInformation($composer, "758@34742L51,757@34689L399");
                    ImageKt.Image(PainterResources_androidKt.painterResource(C2261R.drawable.ic_siteshield_logo, $composer, 0), "SiteShield Active", ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(36)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 48, MenuKt.InTransitionDuration);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-253401927);
                    ComposerKt.sourceInformation($composer, "768@35356L8,765@35158L240");
                    IconKt.m1949Iconww6aTOc(GppMaybeKt.getGppMaybe(Icons.Outlined.INSTANCE), "Shield Paused", (Modifier) null, SiteShieldAppKt.getSlate500($composer, 0), $composer, 48, 4);
                    $composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), $composer, 6);
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                if (z2) {
                    j = SiteShieldAppKt.TealSolid;
                } else if (z3) {
                    j = SiteShieldAppKt.Obsidian800;
                } else {
                    j = SiteShieldAppKt.Obsidian900;
                }
                Modifier modifierM831height3ABfNKs = SizeKt.m831height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(46));
                $composer.startReplaceGroup(-637673499);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                invalid$iv = $composer.changed(function6) | $composer.changed(z2);
                Object it$iv2 = $composer.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$4$lambda$3(function6, z2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs, false, null, null, (Function0) value$iv, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(27579417, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function8;
                        Function0<ComposeUiNode> function9;
                        ComposerKt.sourceInformation($composer2, "C789@36151L1842:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(27579417, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:789)");
                            }
                            Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(14), 0.0f, 2, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                            boolean z6 = z2;
                            boolean z7 = z;
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv6 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function8 = constructor9;
                                $composer2.createNode(function8);
                            } else {
                                function8 = constructor9;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash6);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                            int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i15 = ((438 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -251979739, "C796@36522L1071,813@37622L345:SiteShieldApp.kt#5vm9p5");
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv7 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                            Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                            int $i$f$Layout = $changed$iv$iv7 << 6;
                            int $changed$iv$iv$iv7 = ($i$f$Layout & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function9 = constructor10;
                                $composer2.createNode(function9);
                            } else {
                                function9 = constructor10;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash7);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i17 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1397021122, "C806@37286L277:SiteShieldApp.kt#5vm9p5");
                            if (z7 && z6) {
                                $composer2.startReplaceGroup(1397052121);
                                ComposerKt.sourceInformation($composer2, "802@36905L105");
                                IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), Color.INSTANCE.m3996getWhite0d7_KjU(), $composer2, 3504, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1397234463);
                                ComposerKt.sourceInformation($composer2, "804@37088L131");
                                ImageVector smartphone = SmartphoneKt.getSmartphone(Icons.Outlined.INSTANCE);
                                long jM3996getWhite0d7_KjU = Color.INSTANCE.m3996getWhite0d7_KjU();
                                IconKt.m1949Iconww6aTOc(smartphone, (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), Color.m3957copywmQWz5c(jM3996getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3961getAlphaimpl(jM3996getWhite0d7_KjU) : 0.85f, (14 & 2) != 0 ? Color.m3965getRedimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(jM3996getWhite0d7_KjU) : 0.0f), $composer2, 3504, 0);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.m2492Text4IGK_g("App Blocker", (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200070, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            TextKt.m2492Text4IGK_g(z6 ? "ON" : "OFF", (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 130962);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer, 6);
                Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv6 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor5;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor5;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash6);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i15 = ((438 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -154757703, "C842@39015L33,843@39075L2864,831@38419L3520,895@42254L30,896@42311L1084,890@41965L1430:SiteShieldApp.kt#5vm9p5");
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                if (!z4 && z3) {
                    $composer.startReplaceGroup(-2083201045);
                    $composer.endReplaceGroup();
                    jColor = ColorKt.Color(4278464302L);
                } else if (z4) {
                    $composer.startReplaceGroup(-2083198560);
                    ComposerKt.sourceInformation($composer, "835@38687L6");
                    long teal50 = SiteShieldAppKt.getTeal50($composer, 0);
                    $composer.endReplaceGroup();
                    jColor = teal50;
                } else if (z3) {
                    $composer.startReplaceGroup(-2083196827);
                    $composer.endReplaceGroup();
                    jColor = SiteShieldAppKt.Obsidian800;
                } else {
                    $composer.startReplaceGroup(-2083195166);
                    ComposerKt.sourceInformation($composer, "837@38793L8");
                    long canvasBg = SiteShieldAppKt.getCanvasBg($composer, 0);
                    $composer.endReplaceGroup();
                    jColor = canvasBg;
                }
                Modifier modifierM831height3ABfNKs2 = SizeKt.m831height3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), C1774Dp.m6419constructorimpl(46));
                $composer.startReplaceGroup(-2083188037);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                invalid$iv2 = $composer.changed(function7);
                Object it$iv3 = $composer.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$9$lambda$6$lambda$5(function7);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv3;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs2, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_5, jColor, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(2045314398, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$4$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function8;
                        Function0<ComposeUiNode> function9;
                        long slate501;
                        long jColor2;
                        long slate502;
                        ComposerKt.sourceInformation($composer2, "C844@39105L2808:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2045314398, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:844)");
                            }
                            Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(14), 0.0f, 2, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                            boolean z6 = z4;
                            boolean z7 = z3;
                            boolean z8 = z;
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv7 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function8 = constructor9;
                                $composer2.createNode(function8);
                            } else {
                                function8 = constructor9;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash7);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i17 = ((438 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1399736288, "C851@39504L1898,880@41435L448:SiteShieldApp.kt#5vm9p5");
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv8 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                            Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                            int $i$f$Layout = $changed$iv$iv8 << 6;
                            int $changed$iv$iv$iv8 = ($i$f$Layout & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function9 = constructor10;
                                $composer2.createNode(function9);
                            } else {
                                function9 = constructor10;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                                $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                                $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash8);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i19 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 718093728, "C866@40579L789:SiteShieldApp.kt#5vm9p5");
                            if (z8 && z6) {
                                $composer2.startReplaceGroup(718106902);
                                ComposerKt.sourceInformation($composer2, "857@39918L101");
                                IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), SiteShieldAppKt.Teal300, $composer2, 3504, 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(718301644);
                                ComposerKt.sourceInformation($composer2, "859@40105L399");
                                ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
                                if (z6) {
                                    $composer2.startReplaceGroup(718555782);
                                    ComposerKt.sourceInformation($composer2, "862@40363L7");
                                    slate501 = z7 ? SiteShieldAppKt.Teal300 : SiteShieldAppKt.getTeal700($composer2, 0);
                                } else {
                                    $composer2.startReplaceGroup(1408653919);
                                    ComposerKt.sourceInformation($composer2, "862@40377L8");
                                    slate501 = SiteShieldAppKt.getSlate500($composer2, 0);
                                }
                                $composer2.endReplaceGroup();
                                IconKt.m1949Iconww6aTOc(language, (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), slate501, $composer2, 432, 0);
                                $composer2.endReplaceGroup();
                            }
                            if (z6 && z7) {
                                $composer2.startReplaceGroup(1408667240);
                                $composer2.endReplaceGroup();
                                jColor2 = ColorKt.Color(4291623921L);
                            } else if (z6) {
                                $composer2.startReplaceGroup(1408670110);
                                ComposerKt.sourceInformation($composer2, "870@40883L7");
                                long teal700 = SiteShieldAppKt.getTeal700($composer2, 0);
                                $composer2.endReplaceGroup();
                                jColor2 = teal700;
                            } else if (z7) {
                                $composer2.startReplaceGroup(1408672264);
                                $composer2.endReplaceGroup();
                                jColor2 = ColorKt.Color(4291548641L);
                            } else {
                                $composer2.startReplaceGroup(1408674495);
                                ComposerKt.sourceInformation($composer2, "872@41020L8");
                                long slate700 = SiteShieldAppKt.getSlate700($composer2, 0);
                                $composer2.endReplaceGroup();
                                jColor2 = slate700;
                            }
                            TextKt.m2492Text4IGK_g("Browser Blocker", (Modifier) null, jColor2, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 3120, 120786);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            String str5 = z6 ? "ON" : "OFF";
                            if (z6) {
                                $composer2.startReplaceGroup(1401748869);
                                ComposerKt.sourceInformation($composer2, "882@41636L7");
                                slate502 = z7 ? SiteShieldAppKt.Teal300 : SiteShieldAppKt.getTeal700($composer2, 0);
                            } else {
                                $composer2.startReplaceGroup(-370422912);
                                ComposerKt.sourceInformation($composer2, "882@41650L8");
                                slate502 = SiteShieldAppKt.getSlate500($composer2, 0);
                            }
                            $composer2.endReplaceGroup();
                            TextKt.m2492Text4IGK_g(str5, (Modifier) null, slate502, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 130962);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                $composer.startReplaceGroup(-2083090173);
                ComposerKt.sourceInformation($composer, "892@42107L7");
                if (z3) {
                    amber50 = SiteShieldAppKt.Obsidian800;
                } else {
                    amber50 = SiteShieldAppKt.getAmber50($composer, 0);
                }
                long j3 = amber50;
                $composer.endReplaceGroup();
                Modifier modifierM831height3ABfNKs3 = SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(46));
                $composer.startReplaceGroup(-2083084392);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs3, false, null, null, (Function0) value$iv3, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_6, j3, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1553882041, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$4$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        long amber700;
                        long amber701;
                        ComposerKt.sourceInformation($composer2, "C897@42341L1028:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1553882041, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:897)");
                            }
                            Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12), 0.0f, 2, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(4));
                            boolean z6 = z3;
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv7 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(constructor9);
                            } else {
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash7);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i17 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1402808574, "C902@42654L344,908@43031L308:SiteShieldApp.kt#5vm9p5");
                            ImageVector info = InfoKt.getInfo(Icons.Outlined.INSTANCE);
                            $composer2.startReplaceGroup(-370384568);
                            ComposerKt.sourceInformation($composer2, "905@42887L8");
                            if (!z6) {
                                amber700 = SiteShieldAppKt.getAmber700($composer2, 0);
                            } else {
                                amber700 = ColorKt.Color(4294829706L);
                            }
                            $composer2.endReplaceGroup();
                            IconKt.m1949Iconww6aTOc(info, "Unlock Guide", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), amber700, $composer2, 432, 0);
                            long sp5 = TextUnitKt.getSp(12);
                            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                            $composer2.startReplaceGroup(-370371448);
                            ComposerKt.sourceInformation($composer2, "912@43297L8");
                            if (!z6) {
                                amber701 = SiteShieldAppKt.getAmber700($composer2, 0);
                            } else {
                                amber701 = ColorKt.Color(4294829706L);
                            }
                            $composer2.endReplaceGroup();
                            TextKt.m2492Text4IGK_g("Guide", (Modifier) null, amber701, sp5, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-658720355);
                ComposerKt.sourceInformation($composer, "920@43503L1405");
                if (z) {
                    Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(BackgroundKt.m355backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), SiteShieldAppKt.Red950, null, 2, null), C1774Dp.m6419constructorimpl(18), C1774Dp.m6419constructorimpl(11));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    int $changed$iv$iv7 = (438 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifierM801paddingVpY3zN4);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(constructor6);
                    } else {
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3452constructorimpl($composer);
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash7);
                    }
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i17 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1714777051, "C928@43913L639,937@44577L309:SiteShieldApp.kt#5vm9p5");
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier modifier$iv7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv8 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function5 = constructor7;
                        $composer.createNode(function5);
                    } else {
                        function5 = constructor7;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.m3452constructorimpl($composer);
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash8);
                    }
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i19 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -149314134, "C929@44047L111,930@44187L339:SiteShieldApp.kt#5vm9p5");
                    IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), ColorKt.Color(4294472049L), $composer, 3504, 0);
                    if (z5) {
                        str3 = "Force Mode · Uninstall Locked";
                    } else {
                        str3 = "Hard Block · Uninstall Locked";
                    }
                    TextKt.m2492Text4IGK_g(str3, (Modifier) null, ColorKt.Color(4294888138L), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    TextKt.m2492Text4IGK_g(str4, (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 0, 130962);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                }
                $composer.endReplaceGroup();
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
            measurePolicy$iv = measurePolicy$iv2;
            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i21 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1043127238, "C706@31613L11822:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv8 = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv9 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i22 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            int i23 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1702973677, "C707@31678L3798,774@35498L30,787@36060L42,788@36125L1890,777@35594L2421,823@38037L29,826@38159L5258:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv10 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
            int i24 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i25 = ((438 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -161246530, "C712@31923L2248,748@34196L29,749@34250L1204:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv10 = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv11 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
            int i110 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -256451551, "C713@31992L295,719@32316L29,720@32374L647,731@33050L29,732@33108L1037:SiteShieldApp.kt#5vm9p5");
            long sp5 = TextUnitKt.getSp(11);
            FontWeight medium2 = FontWeight.INSTANCE.getMedium();
            $composer.startReplaceGroup(823016511);
            ComposerKt.sourceInformation($composer, "717@32249L8");
            if (z3) {
                slate500 = SiteShieldAppKt.Teal300;
            } else {
                slate500 = SiteShieldAppKt.getSlate500($composer, 0);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g("Works alongside your VPN", (Modifier) null, slate500, sp5, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(3)), $composer, 6);
            if (!z2) {
                if (z2) {
                    str = "App Blocker Active";
                } else if (z4) {
                    str = "Browser Blocker Active";
                } else {
                    str = "Protection Paused";
                }
            } else if (z2) {
                str = "App Blocker Active";
            } else if (z4) {
                str = "Browser Blocker Active";
            } else {
                str = "Protection Paused";
            }
            long sp6 = TextUnitKt.getSp(20);
            FontWeight bold2 = FontWeight.INSTANCE.getBold();
            $composer.startReplaceGroup(823039875);
            ComposerKt.sourceInformation($composer, "729@32983L8");
            if (z3) {
                slate900 = Color.INSTANCE.m3996getWhite0d7_KjU();
            } else {
                slate900 = SiteShieldAppKt.getSlate900($composer, 0);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g(str, (Modifier) null, slate900, sp6, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
            if (z2) {
                if (z2) {
                    str2 = "Blocking " + i + " apps. Turn on Browser Blocker below for websites.";
                } else if (z4) {
                    str2 = "Blocking " + i2 + " websites & " + i3 + " filters inside browsers.";
                } else {
                    str2 = "Turn on App Blocker or Browser Blocker below to start.";
                }
            } else if (z2) {
                str2 = "Blocking " + i + " apps. Turn on Browser Blocker below for websites.";
            } else if (z4) {
                str2 = "Blocking " + i2 + " websites & " + i3 + " filters inside browsers.";
            } else {
                str2 = "Turn on App Blocker or Browser Blocker below to start.";
            }
            long sp7 = TextUnitKt.getSp(12);
            long sp8 = TextUnitKt.getSp(17);
            $composer.startReplaceGroup(823075657);
            ComposerKt.sourceInformation($composer, "745@34107L8");
            if (z3) {
                slate600 = ColorKt.Color(4291548641L);
            } else {
                slate600 = SiteShieldAppKt.getSlate600($composer, 0);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g(str2, (Modifier) null, slate600, sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp8, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12)), $composer, 6);
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(44)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14)));
            $composer.startReplaceGroup(-2083333868);
            ComposerKt.sourceInformation($composer, "753@34507L8");
            if (z3) {
                long j4 = SiteShieldAppKt.Teal300;
                slate100 = Color.m3957copywmQWz5c(j4, (14 & 1) != 0 ? Color.m3961getAlphaimpl(j4) : 0.12f, (14 & 2) != 0 ? Color.m3965getRedimpl(j4) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(j4) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(j4) : 0.0f);
            } else {
                slate100 = SiteShieldAppKt.getSlate100($composer, 0);
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv11 = BackgroundKt.m355backgroundbw27NRU$default(modifierClip2, slate100, null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv12 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor4;
                $composer.createNode(function3);
            } else {
                function3 = constructor4;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash12);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
            int i112 = ($changed$iv$iv$iv12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i113 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -253868972, "C:SiteShieldApp.kt#5vm9p5");
            if (z3) {
                $composer.startReplaceGroup(-253862246);
                ComposerKt.sourceInformation($composer, "758@34742L51,757@34689L399");
                ImageKt.Image(PainterResources_androidKt.painterResource(C2261R.drawable.ic_siteshield_logo, $composer, 0), "SiteShield Active", ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(36)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 48, MenuKt.InTransitionDuration);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-253401927);
                ComposerKt.sourceInformation($composer, "768@35356L8,765@35158L240");
                IconKt.m1949Iconww6aTOc(GppMaybeKt.getGppMaybe(Icons.Outlined.INSTANCE), "Shield Paused", (Modifier) null, SiteShieldAppKt.getSlate500($composer, 0), $composer, 48, 4);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), $composer, 6);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
            if (z2) {
                j = SiteShieldAppKt.TealSolid;
            } else if (z3) {
                j = SiteShieldAppKt.Obsidian800;
            } else {
                j = SiteShieldAppKt.Obsidian900;
            }
            Modifier modifierM831height3ABfNKs4 = SizeKt.m831height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(46));
            $composer.startReplaceGroup(-637673499);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            invalid$iv = $composer.changed(function6) | $composer.changed(z2);
            Object it$iv4 = $composer.rememberedValue();
            if (!invalid$iv) {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$4$lambda$3(function6, z2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$4$lambda$3(function6, z2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs4, false, null, null, (Function0) value$iv, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_7, j, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(27579417, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    Function0<ComposeUiNode> function8;
                    Function0<ComposeUiNode> function9;
                    ComposerKt.sourceInformation($composer2, "C789@36151L1842:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(27579417, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:789)");
                        }
                        Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(14), 0.0f, 2, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                        boolean z6 = z2;
                        boolean z7 = z;
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv13 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function8 = constructor9;
                            $composer2.createNode(function8);
                        } else {
                            function8 = constructor9;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash13);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i114 = ($changed$iv$iv$iv13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i115 = ((438 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, -251979739, "C796@36522L1071,813@37622L345:SiteShieldApp.kt#5vm9p5");
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_5 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_5, centerVertically4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv14 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $i$f$Layout = $changed$iv$iv14 << 6;
                        int $changed$iv$iv$iv14 = ($i$f$Layout & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function9 = constructor10;
                            $composer2.createNode(function9);
                        } else {
                            function9 = constructor10;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                            $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                            $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash14);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i117 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1397021122, "C806@37286L277:SiteShieldApp.kt#5vm9p5");
                        if (z7 && z6) {
                            $composer2.startReplaceGroup(1397052121);
                            ComposerKt.sourceInformation($composer2, "802@36905L105");
                            IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), Color.INSTANCE.m3996getWhite0d7_KjU(), $composer2, 3504, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1397234463);
                            ComposerKt.sourceInformation($composer2, "804@37088L131");
                            ImageVector smartphone = SmartphoneKt.getSmartphone(Icons.Outlined.INSTANCE);
                            long jM3996getWhite0d7_KjU = Color.INSTANCE.m3996getWhite0d7_KjU();
                            IconKt.m1949Iconww6aTOc(smartphone, (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), Color.m3957copywmQWz5c(jM3996getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3961getAlphaimpl(jM3996getWhite0d7_KjU) : 0.85f, (14 & 2) != 0 ? Color.m3965getRedimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(jM3996getWhite0d7_KjU) : 0.0f), $composer2, 3504, 0);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.m2492Text4IGK_g("App Blocker", (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200070, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        TextKt.m2492Text4IGK_g(z6 ? "ON" : "OFF", (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 130962);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer, 6);
            Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv13 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv13 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv12);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor5;
                $composer.createNode(function4);
            } else {
                function4 = constructor5;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash13);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i115 = ((438 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u2410 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -154757703, "C842@39015L33,843@39075L2864,831@38419L3520,895@42254L30,896@42311L1084,890@41965L1430:SiteShieldApp.kt#5vm9p5");
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
            if (!z4) {
                if (z4) {
                    $composer.startReplaceGroup(-2083198560);
                    ComposerKt.sourceInformation($composer, "835@38687L6");
                    long teal51 = SiteShieldAppKt.getTeal50($composer, 0);
                    $composer.endReplaceGroup();
                    jColor = teal51;
                } else if (z3) {
                    $composer.startReplaceGroup(-2083196827);
                    $composer.endReplaceGroup();
                    jColor = SiteShieldAppKt.Obsidian800;
                } else {
                    $composer.startReplaceGroup(-2083195166);
                    ComposerKt.sourceInformation($composer, "837@38793L8");
                    long canvasBg2 = SiteShieldAppKt.getCanvasBg($composer, 0);
                    $composer.endReplaceGroup();
                    jColor = canvasBg2;
                }
            } else if (z4) {
                $composer.startReplaceGroup(-2083198560);
                ComposerKt.sourceInformation($composer, "835@38687L6");
                long teal52 = SiteShieldAppKt.getTeal50($composer, 0);
                $composer.endReplaceGroup();
                jColor = teal52;
            } else if (z3) {
                $composer.startReplaceGroup(-2083196827);
                $composer.endReplaceGroup();
                jColor = SiteShieldAppKt.Obsidian800;
            } else {
                $composer.startReplaceGroup(-2083195166);
                ComposerKt.sourceInformation($composer, "837@38793L8");
                long canvasBg3 = SiteShieldAppKt.getCanvasBg($composer, 0);
                $composer.endReplaceGroup();
                jColor = canvasBg3;
            }
            Modifier modifierM831height3ABfNKs5 = SizeKt.m831height3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2410_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null), C1774Dp.m6419constructorimpl(46));
            $composer.startReplaceGroup(-2083188037);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            invalid$iv2 = $composer.changed(function7);
            Object it$iv5 = $composer.rememberedValue();
            if (!invalid$iv2) {
            }
            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$9$lambda$6$lambda$5(function7);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            $composer.endReplaceGroup();
            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs5, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_8, jColor, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(2045314398, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$4$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    Function0<ComposeUiNode> function8;
                    Function0<ComposeUiNode> function9;
                    long slate501;
                    long jColor2;
                    long slate502;
                    ComposerKt.sourceInformation($composer2, "C844@39105L2808:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2045314398, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:844)");
                        }
                        Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(14), 0.0f, 2, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                        boolean z6 = z4;
                        boolean z7 = z3;
                        boolean z8 = z;
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv14 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function8 = constructor9;
                            $composer2.createNode(function8);
                        } else {
                            function8 = constructor9;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash14);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i117 = ((438 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1399736288, "C851@39504L1898,880@41435L448:SiteShieldApp.kt#5vm9p5");
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_5 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_5, centerVertically4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv15 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv10 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int $i$f$Layout = $changed$iv$iv15 << 6;
                        int $changed$iv$iv$iv15 = ($i$f$Layout & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function9 = constructor10;
                            $composer2.createNode(function9);
                        } else {
                            function9 = constructor10;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                            $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                            $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash15);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                        int i118 = ($changed$iv$iv$iv15 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i119 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 718093728, "C866@40579L789:SiteShieldApp.kt#5vm9p5");
                        if (z8 && z6) {
                            $composer2.startReplaceGroup(718106902);
                            ComposerKt.sourceInformation($composer2, "857@39918L101");
                            IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), SiteShieldAppKt.Teal300, $composer2, 3504, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(718301644);
                            ComposerKt.sourceInformation($composer2, "859@40105L399");
                            ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
                            if (z6) {
                                $composer2.startReplaceGroup(718555782);
                                ComposerKt.sourceInformation($composer2, "862@40363L7");
                                slate501 = z7 ? SiteShieldAppKt.Teal300 : SiteShieldAppKt.getTeal700($composer2, 0);
                            } else {
                                $composer2.startReplaceGroup(1408653919);
                                ComposerKt.sourceInformation($composer2, "862@40377L8");
                                slate501 = SiteShieldAppKt.getSlate500($composer2, 0);
                            }
                            $composer2.endReplaceGroup();
                            IconKt.m1949Iconww6aTOc(language, (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), slate501, $composer2, 432, 0);
                            $composer2.endReplaceGroup();
                        }
                        if (z6 && z7) {
                            $composer2.startReplaceGroup(1408667240);
                            $composer2.endReplaceGroup();
                            jColor2 = ColorKt.Color(4291623921L);
                        } else if (z6) {
                            $composer2.startReplaceGroup(1408670110);
                            ComposerKt.sourceInformation($composer2, "870@40883L7");
                            long teal700 = SiteShieldAppKt.getTeal700($composer2, 0);
                            $composer2.endReplaceGroup();
                            jColor2 = teal700;
                        } else if (z7) {
                            $composer2.startReplaceGroup(1408672264);
                            $composer2.endReplaceGroup();
                            jColor2 = ColorKt.Color(4291548641L);
                        } else {
                            $composer2.startReplaceGroup(1408674495);
                            ComposerKt.sourceInformation($composer2, "872@41020L8");
                            long slate700 = SiteShieldAppKt.getSlate700($composer2, 0);
                            $composer2.endReplaceGroup();
                            jColor2 = slate700;
                        }
                        TextKt.m2492Text4IGK_g("Browser Blocker", (Modifier) null, jColor2, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 3120, 120786);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        String str5 = z6 ? "ON" : "OFF";
                        if (z6) {
                            $composer2.startReplaceGroup(1401748869);
                            ComposerKt.sourceInformation($composer2, "882@41636L7");
                            slate502 = z7 ? SiteShieldAppKt.Teal300 : SiteShieldAppKt.getTeal700($composer2, 0);
                        } else {
                            $composer2.startReplaceGroup(-370422912);
                            ComposerKt.sourceInformation($composer2, "882@41650L8");
                            slate502 = SiteShieldAppKt.getSlate500($composer2, 0);
                        }
                        $composer2.endReplaceGroup();
                        TextKt.m2492Text4IGK_g(str5, (Modifier) null, slate502, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 130962);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_9 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
            $composer.startReplaceGroup(-2083090173);
            ComposerKt.sourceInformation($composer, "892@42107L7");
            if (z3) {
                amber50 = SiteShieldAppKt.Obsidian800;
            } else {
                amber50 = SiteShieldAppKt.getAmber50($composer, 0);
            }
            long j5 = amber50;
            $composer.endReplaceGroup();
            Modifier modifierM831height3ABfNKs6 = SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(46));
            $composer.startReplaceGroup(-2083084392);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$ShieldDashboardTab$4$1.invoke$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv;
            }
            $composer.endReplaceGroup();
            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs6, false, null, null, (Function0) value$iv3, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_9, j5, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1553882041, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$ShieldDashboardTab$4$1$1$1$4$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    long amber700;
                    long amber701;
                    ComposerKt.sourceInformation($composer2, "C897@42341L1028:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1553882041, $changed2, -1, "com.siteshield.blocker.ui.ShieldDashboardTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:897)");
                        }
                        Modifier modifierM802paddingVpY3zN4$default = PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12), 0.0f, 2, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_5 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(4));
                        boolean z6 = z3;
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_5, centerVertically3, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv14 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifierM802paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor9);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash14);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i117 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1402808574, "C902@42654L344,908@43031L308:SiteShieldApp.kt#5vm9p5");
                        ImageVector info = InfoKt.getInfo(Icons.Outlined.INSTANCE);
                        $composer2.startReplaceGroup(-370384568);
                        ComposerKt.sourceInformation($composer2, "905@42887L8");
                        if (!z6) {
                            amber700 = SiteShieldAppKt.getAmber700($composer2, 0);
                        } else {
                            amber700 = ColorKt.Color(4294829706L);
                        }
                        $composer2.endReplaceGroup();
                        IconKt.m1949Iconww6aTOc(info, "Unlock Guide", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), amber700, $composer2, 432, 0);
                        long sp9 = TextUnitKt.getSp(12);
                        FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                        $composer2.startReplaceGroup(-370371448);
                        ComposerKt.sourceInformation($composer2, "912@43297L8");
                        if (!z6) {
                            amber701 = SiteShieldAppKt.getAmber700($composer2, 0);
                        } else {
                            amber701 = ColorKt.Color(4294829706L);
                        }
                        $composer2.endReplaceGroup();
                        TextKt.m2492Text4IGK_g("Guide", (Modifier) null, amber701, sp9, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 12582912, MenuKt.InTransitionDuration);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-658720355);
            ComposerKt.sourceInformation($composer, "920@43503L1405");
            if (z) {
                Modifier modifierM801paddingVpY3zN5 = PaddingKt.m801paddingVpY3zN4(BackgroundKt.m355backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), SiteShieldAppKt.Red950, null, 2, null), C1774Dp.m6419constructorimpl(18), C1774Dp.m6419constructorimpl(11));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv14 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv14 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer, modifierM801paddingVpY3zN5);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor6);
                } else {
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash14);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i117 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1714777051, "C928@43913L639,937@44577L309:SiteShieldApp.kt#5vm9p5");
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_5 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv13 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_5, centerVertically4, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv15 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer, modifier$iv13);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function5 = constructor7;
                    $composer.createNode(function5);
                } else {
                    function5 = constructor7;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv7 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash15);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -149314134, "C929@44047L111,930@44187L339:SiteShieldApp.kt#5vm9p5");
                IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), ColorKt.Color(4294472049L), $composer, 3504, 0);
                if (z5) {
                    str3 = "Force Mode · Uninstall Locked";
                } else {
                    str3 = "Hard Block · Uninstall Locked";
                }
                TextKt.m2492Text4IGK_g(str3, (Modifier) null, ColorKt.Color(4294888138L), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.m2492Text4IGK_g(str4, (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 0, 130962);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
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
    public static final Unit invoke$lambda$13$lambda$10$lambda$4$lambda$3(Function1 $onToggleUsageGuard, boolean $usageGuardRunning) {
        $onToggleUsageGuard.invoke(Boolean.valueOf(!$usageGuardRunning));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$10$lambda$9$lambda$6$lambda$5(Function0 $onOpenAccessibilitySettings) {
        $onOpenAccessibilitySettings.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$10$lambda$9$lambda$8$lambda$7(MutableState $showRestrictedGuide$delegate) {
        SiteShieldAppKt.ShieldDashboardTab$lambda$48($showRestrictedGuide$delegate, true);
        return Unit.INSTANCE;
    }
}
