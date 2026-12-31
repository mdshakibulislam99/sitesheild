package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.font.GenericFontFamily;
import androidx.compose.p000ui.text.input.VisualTransformation;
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
import com.siteshield.blocker.data.BlockedSiteEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$BlocklistTab$2$5 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int $enabledCount;
    final /* synthetic */ List<String> $filteredDomains;
    final /* synthetic */ boolean $forceModeActive;
    final /* synthetic */ boolean $isPackHardLocked;
    final /* synthetic */ long $nowMs;
    final /* synthetic */ Function2<String, String, Unit> $onTogglePackDomain;
    final /* synthetic */ BuiltInCategoryPack $pack;
    final /* synthetic */ long $packHardRemainingMs;
    final /* synthetic */ MutableState<String> $packInfoSearch$delegate;
    final /* synthetic */ Map<String, BlockedSiteEntity> $siteByDomain;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$BlocklistTab$2$5(MutableState<String> mutableState, BuiltInCategoryPack builtInCategoryPack, boolean z, long j, int i, List<String> list, Map<String, BlockedSiteEntity> map, long j2, boolean z2, Function2<? super String, ? super String, Unit> function2) {
        this.$packInfoSearch$delegate = mutableState;
        this.$pack = builtInCategoryPack;
        this.$isPackHardLocked = z;
        this.$packHardRemainingMs = j;
        this.$enabledCount = i;
        this.$filteredDomains = list;
        this.$siteByDomain = map;
        this.$nowMs = j2;
        this.$forceModeActive = z2;
        this.$onTogglePackDomain = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0687  */
    /* JADX WARN: Code duplicated, block: B:101:0x0689  */
    /* JADX WARN: Code duplicated, block: B:104:0x0690  */
    /* JADX WARN: Code duplicated, block: B:107:0x0695  */
    /* JADX WARN: Code duplicated, block: B:108:0x0698  */
    /* JADX WARN: Code duplicated, block: B:110:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:114:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:115:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:117:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:118:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x070d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0725  */
    /* JADX WARN: Code duplicated, block: B:124:0x0728  */
    /* JADX WARN: Code duplicated, block: B:125:0x0751  */
    /* JADX WARN: Code duplicated, block: B:128:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:96:0x0678 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x067a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x067c  */
    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        String str;
        long teal700;
        Object value$iv;
        Function0<ComposeUiNode> function1;
        final boolean hardLocked;
        boolean z;
        boolean isBlocked;
        Iterator it;
        final boolean isBlocked2;
        final boolean locked;
        long j;
        long j2;
        final Function2<String, String, Unit> function2;
        boolean invalid$iv;
        Object value$iv2;
        boolean z2;
        Object value$iv3;
        ComposerKt.sourceInformation($composer, "C2241@117779L6711:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1328927008, $changed, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous> (SiteShieldApp.kt:2241)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
            final MutableState<String> mutableState = this.$packInfoSearch$delegate;
            final BuiltInCategoryPack builtInCategoryPack = this.$pack;
            boolean z3 = this.$isPackHardLocked;
            long j3 = this.$packHardRemainingMs;
            int i = this.$enabledCount;
            List<String> list = this.$filteredDomains;
            Map<String, BlockedSiteEntity> map = this.$siteByDomain;
            long j4 = this.$nowMs;
            boolean z4 = this.$forceModeActive;
            Function2<String, String, Unit> function3 = this.$onTogglePackDomain;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Map<String, BlockedSiteEntity> map2 = map;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1134079345, "C2245@117952L1116,2271@119197L23,2272@119260L68,2269@119090L422,2282@119726L21,2278@119534L4938:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i5 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 52175332, "C2254@118430L8,2250@118210L254,2256@118489L557:SiteShieldApp.kt#5vm9p5");
            TextKt.m2492Text4IGK_g("Blocked domains (" + builtInCategoryPack.getDomains().size() + ")", (Modifier) null, SiteShieldAppKt.getSlate700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
            if (z3) {
                str = "Hard · " + SiteShieldAppKt.formatDurationMs(j3);
            } else {
                str = i + "/" + builtInCategoryPack.getDomains().size() + " on";
            }
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            long sp = TextUnitKt.getSp(11);
            FontWeight bold = FontWeight.INSTANCE.getBold();
            if (z3) {
                $composer.startReplaceGroup(-136839775);
                ComposerKt.sourceInformation($composer, "2265@119001L6");
                teal700 = SiteShieldAppKt.getRed700($composer, 0);
            } else {
                $composer.startReplaceGroup(-136839390);
                ComposerKt.sourceInformation($composer, "2265@119013L7");
                teal700 = SiteShieldAppKt.getTeal700($composer, 0);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g(str, (Modifier) null, teal700, sp, (FontStyle) null, bold, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            String strBlocklistTab$lambda$161$lambda$151 = SiteShieldAppKt.BlocklistTab$lambda$161$lambda$151(mutableState);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(794734131);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(mutableState);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$2$lambda$1(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strBlocklistTab$lambda$161$lambda$151, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(122761361, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C2272@119262L64:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(122761361, $changed2, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2272)");
                    }
                    TextKt.m2492Text4IGK_g("Search " + builtInCategoryPack.getDomains().size() + " domains...", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131062);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1083RoundedCornerShape0680j_4, (TextFieldColors) null, $composer, 12583296, 12582912, 0, 6160248);
            Modifier modifier$iv3 = ScrollKt.verticalScroll$default(SizeKt.m833heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1774Dp.m6419constructorimpl(260), 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor3;
                $composer.createNode(function1);
            } else {
                function1 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 53939077, "C:SiteShieldApp.kt#5vm9p5");
            if (list.isEmpty()) {
                $composer.startReplaceGroup(53849951);
                ComposerKt.sourceInformation($composer, "2288@120048L7,2289@120117L8,2291@120225L363,2286@119932L656");
                SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12)), SiteShieldAppKt.getSlate50($composer, 0), 0L, 0.0f, 0.0f, BorderStrokeKt.m382BorderStrokecXLIe8U(C1774Dp.m6419constructorimpl(1), SiteShieldAppKt.getSlate200($composer, 0)), ComposableLambdaKt.rememberComposableLambda(-81017922, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed3) {
                        ComposerKt.sourceInformation($composer2, "C2295@120444L8,2292@120259L299:SiteShieldApp.kt#5vm9p5");
                        if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-81017922, $changed3, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2292)");
                            }
                            TextKt.m2492Text4IGK_g("No domains match '" + SiteShieldAppKt.BlocklistTab$lambda$161$lambda$151(mutableState) + "'", PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(14)), SiteShieldAppKt.getSlate500($composer2, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3120, 0, 131056);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 12582918, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(54644295);
                ComposerKt.sourceInformation($composer, "*2322@122072L238,2327@122345L1579,2305@121119L2805");
                List<String> $this$forEach$iv = list;
                int $i$f$forEach = 0;
                Iterator it2 = $this$forEach$iv.iterator();
                while (it2.hasNext()) {
                    Object element$iv = it2.next();
                    final String domain = (String) element$iv;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    String lowerCase = domain.toLowerCase(Locale.ROOT);
                    int $i$f$forEach2 = $i$f$forEach;
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Map<String, BlockedSiteEntity> map3 = map2;
                    BlockedSiteEntity matched = map3.get(lowerCase);
                    boolean hardLocked2 = matched != null && matched.getHardBlockUntilMs() > j4;
                    if (matched != null) {
                        if (matched.getEnabled()) {
                            map2 = map3;
                            hardLocked = hardLocked2;
                        } else {
                            map2 = map3;
                            hardLocked = hardLocked2;
                            if (hardLocked) {
                            }
                            isBlocked = z;
                            if (hardLocked) {
                                it = it2;
                                isBlocked2 = isBlocked;
                            } else {
                                if (z4) {
                                    if (matched != null) {
                                        it = it2;
                                        z2 = matched.getForceLocked();
                                        if (z2) {
                                            isBlocked2 = isBlocked;
                                            if (isBlocked2) {
                                            }
                                            int $changed3 = $changed2;
                                            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                            if (hardLocked) {
                                                $composer.startReplaceGroup(519274239);
                                                ComposerKt.sourceInformation($composer, "2308@121304L5");
                                                long red50 = SiteShieldAppKt.getRed50($composer, 0);
                                                $composer.endReplaceGroup();
                                                j = red50;
                                            } else if (isBlocked2) {
                                                $composer.startReplaceGroup(519276128);
                                                ComposerKt.sourceInformation($composer, "2309@121363L6");
                                                long teal50 = SiteShieldAppKt.getTeal50($composer, 0);
                                                $composer.endReplaceGroup();
                                                j = teal50;
                                            } else {
                                                $composer.startReplaceGroup(519277889);
                                                ComposerKt.sourceInformation($composer, "2310@121418L7");
                                                long slate50 = SiteShieldAppKt.getSlate50($composer, 0);
                                                $composer.endReplaceGroup();
                                                j = slate50;
                                            }
                                            float fM6419constructorimpl = C1774Dp.m6419constructorimpl(1);
                                            if (hardLocked) {
                                                $composer.startReplaceGroup(519286112);
                                                ComposerKt.sourceInformation($composer, "2315@121675L6");
                                                long red200 = SiteShieldAppKt.getRed200($composer, 0);
                                                $composer.endReplaceGroup();
                                                j2 = red200;
                                            } else if (isBlocked2) {
                                                $composer.startReplaceGroup(519288429);
                                                ComposerKt.sourceInformation($composer, "2316@121739L7");
                                                long teal701 = SiteShieldAppKt.getTeal700($composer, 0);
                                                long jM3957copywmQWz5c = Color.m3957copywmQWz5c(teal701, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal701) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal701) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal701) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal701) : 0.0f);
                                                $composer.endReplaceGroup();
                                                j2 = jM3957copywmQWz5c;
                                            } else {
                                                $composer.startReplaceGroup(519290722);
                                                ComposerKt.sourceInformation($composer, "2317@121819L8");
                                                long slate200 = SiteShieldAppKt.getSlate200($composer, 0);
                                                $composer.endReplaceGroup();
                                                j2 = slate200;
                                            }
                                            BorderStroke borderStrokeM382BorderStrokecXLIe8U = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl, j2);
                                            int $changed$iv$iv4 = $changed$iv$iv3;
                                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            $composer.startReplaceGroup(519299048);
                                            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                            function2 = function3;
                                            invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                            Object it$iv2 = $composer.rememberedValue();
                                            if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv2);
                                            } else {
                                                value$iv2 = it$iv2;
                                            }
                                            $composer.endReplaceGroup();
                                            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_5, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                    invoke(composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer $composer2, int $changed4) {
                                                    boolean z5;
                                                    long slate600;
                                                    String str2;
                                                    long slate500;
                                                    ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                                    if (($changed4 & 3) != 2 || !$composer2.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(811165595, $changed4, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                                        }
                                                        Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                                        boolean z6 = hardLocked;
                                                        boolean z7 = isBlocked2;
                                                        String str3 = domain;
                                                        boolean z8 = locked;
                                                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                        int $changed$iv$iv5 = (438 << 3) & 112;
                                                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                        int $changed$iv$iv$iv4 = (($changed$iv$iv5 << 6) & 896) | 6;
                                                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                        if (!($composer2.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        $composer2.startReusableNode();
                                                        if ($composer2.getInserting()) {
                                                            $composer2.createNode(constructor4);
                                                        } else {
                                                            $composer2.useNode();
                                                        }
                                                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                                        }
                                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                        int i8 = ((438 >> 6) & 112) | 6;
                                                        RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                        ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                                        GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                                        long sp2 = TextUnitKt.getSp(12);
                                                        if (z6) {
                                                            $composer2.startReplaceGroup(1103299998);
                                                            ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                            z5 = false;
                                                            slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                                        } else if (z7) {
                                                            $composer2.startReplaceGroup(1103300864);
                                                            ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                            z5 = false;
                                                            slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                                        } else {
                                                            $composer2.startReplaceGroup(1103301312);
                                                            ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                            z5 = false;
                                                            slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                                        }
                                                        $composer2.endReplaceGroup();
                                                        TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                                        SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                                        if (z8) {
                                                            str2 = "Locked";
                                                        } else {
                                                            str2 = z7 ? "Blocked" : "Off";
                                                        }
                                                        String str4 = str2;
                                                        long sp3 = TextUnitKt.getSp(11);
                                                        FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                                        if (z6) {
                                                            $composer2.startReplaceGroup(1103323582);
                                                            ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                            slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                                        } else if (z7) {
                                                            $composer2.startReplaceGroup(1103324447);
                                                            ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                            slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                                        } else {
                                                            $composer2.startReplaceGroup(1103324864);
                                                            ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                            slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                                        }
                                                        $composer2.endReplaceGroup();
                                                        TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                            }, $composer, 54), $composer, 12582912, 56);
                                            function3 = function2;
                                            $changed$iv$iv3 = $changed$iv$iv4;
                                            $this$forEach$iv = $this$forEach$iv2;
                                            $i$f$forEach = $i$f$forEach2;
                                            $changed2 = $changed3;
                                            it2 = it;
                                            measurePolicy$iv3 = measurePolicy$iv3;
                                        } else {
                                            isBlocked2 = isBlocked;
                                        }
                                    } else {
                                        it = it2;
                                    }
                                    if (z2) {
                                        isBlocked2 = isBlocked;
                                        if (isBlocked2) {
                                        }
                                        int $changed4 = $changed2;
                                        RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                        if (hardLocked) {
                                            $composer.startReplaceGroup(519274239);
                                            ComposerKt.sourceInformation($composer, "2308@121304L5");
                                            long red51 = SiteShieldAppKt.getRed50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = red51;
                                        } else if (isBlocked2) {
                                            $composer.startReplaceGroup(519276128);
                                            ComposerKt.sourceInformation($composer, "2309@121363L6");
                                            long teal51 = SiteShieldAppKt.getTeal50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = teal51;
                                        } else {
                                            $composer.startReplaceGroup(519277889);
                                            ComposerKt.sourceInformation($composer, "2310@121418L7");
                                            long slate51 = SiteShieldAppKt.getSlate50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = slate51;
                                        }
                                        float fM6419constructorimpl2 = C1774Dp.m6419constructorimpl(1);
                                        if (hardLocked) {
                                            $composer.startReplaceGroup(519286112);
                                            ComposerKt.sourceInformation($composer, "2315@121675L6");
                                            long red201 = SiteShieldAppKt.getRed200($composer, 0);
                                            $composer.endReplaceGroup();
                                            j2 = red201;
                                        } else if (isBlocked2) {
                                            $composer.startReplaceGroup(519288429);
                                            ComposerKt.sourceInformation($composer, "2316@121739L7");
                                            long teal702 = SiteShieldAppKt.getTeal700($composer, 0);
                                            long jM3957copywmQWz5c2 = Color.m3957copywmQWz5c(teal702, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal702) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal702) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal702) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal702) : 0.0f);
                                            $composer.endReplaceGroup();
                                            j2 = jM3957copywmQWz5c2;
                                        } else {
                                            $composer.startReplaceGroup(519290722);
                                            ComposerKt.sourceInformation($composer, "2317@121819L8");
                                            long slate201 = SiteShieldAppKt.getSlate200($composer, 0);
                                            $composer.endReplaceGroup();
                                            j2 = slate201;
                                        }
                                        BorderStroke borderStrokeM382BorderStrokecXLIe8U2 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl2, j2);
                                        int $changed$iv$iv5 = $changed$iv$iv3;
                                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        $composer.startReplaceGroup(519299048);
                                        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                        function2 = function3;
                                        invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                        Object it$iv3 = $composer.rememberedValue();
                                        if (invalid$iv) {
                                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                        } else {
                                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                        }
                                        $composer.endReplaceGroup();
                                        SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default3, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_6, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U2, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                invoke(composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer2, int $changed5) {
                                                boolean z5;
                                                long slate600;
                                                String str2;
                                                long slate500;
                                                ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                                if (($changed5 & 3) != 2 || !$composer2.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(811165595, $changed5, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                                    }
                                                    Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                                    boolean z6 = hardLocked;
                                                    boolean z7 = isBlocked2;
                                                    String str3 = domain;
                                                    boolean z8 = locked;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                    int $changed$iv$iv6 = (438 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv4 = (($changed$iv$iv6 << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                    if (!($composer2.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer2.startReusableNode();
                                                    if ($composer2.getInserting()) {
                                                        $composer2.createNode(constructor4);
                                                    } else {
                                                        $composer2.useNode();
                                                    }
                                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                                    }
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                    int i8 = ((438 >> 6) & 112) | 6;
                                                    RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                                    GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                                    long sp2 = TextUnitKt.getSp(12);
                                                    if (z6) {
                                                        $composer2.startReplaceGroup(1103299998);
                                                        ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                                    } else if (z7) {
                                                        $composer2.startReplaceGroup(1103300864);
                                                        ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                                    } else {
                                                        $composer2.startReplaceGroup(1103301312);
                                                        ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                                    }
                                                    $composer2.endReplaceGroup();
                                                    TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                                    SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                                    if (z8) {
                                                        str2 = "Locked";
                                                    } else {
                                                        str2 = z7 ? "Blocked" : "Off";
                                                    }
                                                    String str4 = str2;
                                                    long sp3 = TextUnitKt.getSp(11);
                                                    FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                                    if (z6) {
                                                        $composer2.startReplaceGroup(1103323582);
                                                        ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                        slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                                    } else if (z7) {
                                                        $composer2.startReplaceGroup(1103324447);
                                                        ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                        slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                                    } else {
                                                        $composer2.startReplaceGroup(1103324864);
                                                        ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                        slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                                    }
                                                    $composer2.endReplaceGroup();
                                                    TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                        }, $composer, 54), $composer, 12582912, 56);
                                        function3 = function2;
                                        $changed$iv$iv3 = $changed$iv$iv5;
                                        $this$forEach$iv = $this$forEach$iv2;
                                        $i$f$forEach = $i$f$forEach2;
                                        $changed2 = $changed4;
                                        it2 = it;
                                        measurePolicy$iv3 = measurePolicy$iv3;
                                    } else {
                                        isBlocked2 = isBlocked;
                                    }
                                } else {
                                    it = it2;
                                    isBlocked2 = isBlocked;
                                }
                                locked = false;
                                int $changed5 = $changed2;
                                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                if (hardLocked) {
                                    $composer.startReplaceGroup(519274239);
                                    ComposerKt.sourceInformation($composer, "2308@121304L5");
                                    long red52 = SiteShieldAppKt.getRed50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = red52;
                                } else if (isBlocked2) {
                                    $composer.startReplaceGroup(519276128);
                                    ComposerKt.sourceInformation($composer, "2309@121363L6");
                                    long teal52 = SiteShieldAppKt.getTeal50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = teal52;
                                } else {
                                    $composer.startReplaceGroup(519277889);
                                    ComposerKt.sourceInformation($composer, "2310@121418L7");
                                    long slate52 = SiteShieldAppKt.getSlate50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = slate52;
                                }
                                float fM6419constructorimpl3 = C1774Dp.m6419constructorimpl(1);
                                if (hardLocked) {
                                    $composer.startReplaceGroup(519286112);
                                    ComposerKt.sourceInformation($composer, "2315@121675L6");
                                    long red202 = SiteShieldAppKt.getRed200($composer, 0);
                                    $composer.endReplaceGroup();
                                    j2 = red202;
                                } else if (isBlocked2) {
                                    $composer.startReplaceGroup(519288429);
                                    ComposerKt.sourceInformation($composer, "2316@121739L7");
                                    long teal703 = SiteShieldAppKt.getTeal700($composer, 0);
                                    long jM3957copywmQWz5c3 = Color.m3957copywmQWz5c(teal703, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal703) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal703) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal703) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal703) : 0.0f);
                                    $composer.endReplaceGroup();
                                    j2 = jM3957copywmQWz5c3;
                                } else {
                                    $composer.startReplaceGroup(519290722);
                                    ComposerKt.sourceInformation($composer, "2317@121819L8");
                                    long slate202 = SiteShieldAppKt.getSlate200($composer, 0);
                                    $composer.endReplaceGroup();
                                    j2 = slate202;
                                }
                                BorderStroke borderStrokeM382BorderStrokecXLIe8U3 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl3, j2);
                                int $changed$iv$iv6 = $changed$iv$iv3;
                                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                $composer.startReplaceGroup(519299048);
                                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                function2 = function3;
                                invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                Object it$iv4 = $composer.rememberedValue();
                                if (invalid$iv) {
                                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                } else {
                                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                }
                                $composer.endReplaceGroup();
                                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default4, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_7, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U3, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed6) {
                                        boolean z5;
                                        long slate600;
                                        String str2;
                                        long slate500;
                                        ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                        if (($changed6 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(811165595, $changed6, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                            }
                                            Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            boolean z6 = hardLocked;
                                            boolean z7 = isBlocked2;
                                            String str3 = domain;
                                            boolean z8 = locked;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                            int $changed$iv$iv7 = (438 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv4 = (($changed$iv$iv7 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                $composer2.createNode(constructor4);
                                            } else {
                                                $composer2.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                            }
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            int i8 = ((438 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                            GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                            long sp2 = TextUnitKt.getSp(12);
                                            if (z6) {
                                                $composer2.startReplaceGroup(1103299998);
                                                ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                            } else if (z7) {
                                                $composer2.startReplaceGroup(1103300864);
                                                ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                            } else {
                                                $composer2.startReplaceGroup(1103301312);
                                                ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                            SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                            if (z8) {
                                                str2 = "Locked";
                                            } else {
                                                str2 = z7 ? "Blocked" : "Off";
                                            }
                                            String str4 = str2;
                                            long sp3 = TextUnitKt.getSp(11);
                                            FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                            if (z6) {
                                                $composer2.startReplaceGroup(1103323582);
                                                ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                            } else if (z7) {
                                                $composer2.startReplaceGroup(1103324447);
                                                ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                            } else {
                                                $composer2.startReplaceGroup(1103324864);
                                                ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                }, $composer, 54), $composer, 12582912, 56);
                                function3 = function2;
                                $changed$iv$iv3 = $changed$iv$iv6;
                                $this$forEach$iv = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach2;
                                $changed2 = $changed5;
                                it2 = it;
                                measurePolicy$iv3 = measurePolicy$iv3;
                            }
                            locked = true;
                            int $changed6 = $changed2;
                            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                            if (hardLocked) {
                                $composer.startReplaceGroup(519274239);
                                ComposerKt.sourceInformation($composer, "2308@121304L5");
                                long red53 = SiteShieldAppKt.getRed50($composer, 0);
                                $composer.endReplaceGroup();
                                j = red53;
                            } else if (isBlocked2) {
                                $composer.startReplaceGroup(519276128);
                                ComposerKt.sourceInformation($composer, "2309@121363L6");
                                long teal53 = SiteShieldAppKt.getTeal50($composer, 0);
                                $composer.endReplaceGroup();
                                j = teal53;
                            } else {
                                $composer.startReplaceGroup(519277889);
                                ComposerKt.sourceInformation($composer, "2310@121418L7");
                                long slate53 = SiteShieldAppKt.getSlate50($composer, 0);
                                $composer.endReplaceGroup();
                                j = slate53;
                            }
                            float fM6419constructorimpl4 = C1774Dp.m6419constructorimpl(1);
                            if (hardLocked) {
                                $composer.startReplaceGroup(519286112);
                                ComposerKt.sourceInformation($composer, "2315@121675L6");
                                long red203 = SiteShieldAppKt.getRed200($composer, 0);
                                $composer.endReplaceGroup();
                                j2 = red203;
                            } else if (isBlocked2) {
                                $composer.startReplaceGroup(519288429);
                                ComposerKt.sourceInformation($composer, "2316@121739L7");
                                long teal704 = SiteShieldAppKt.getTeal700($composer, 0);
                                long jM3957copywmQWz5c4 = Color.m3957copywmQWz5c(teal704, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal704) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal704) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal704) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal704) : 0.0f);
                                $composer.endReplaceGroup();
                                j2 = jM3957copywmQWz5c4;
                            } else {
                                $composer.startReplaceGroup(519290722);
                                ComposerKt.sourceInformation($composer, "2317@121819L8");
                                long slate203 = SiteShieldAppKt.getSlate200($composer, 0);
                                $composer.endReplaceGroup();
                                j2 = slate203;
                            }
                            BorderStroke borderStrokeM382BorderStrokecXLIe8U4 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl4, j2);
                            int $changed$iv$iv7 = $changed$iv$iv3;
                            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(519299048);
                            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                            function2 = function3;
                            invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                            Object it$iv5 = $composer.rememberedValue();
                            if (invalid$iv) {
                                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            }
                            $composer.endReplaceGroup();
                            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default5, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_8, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U4, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed7) {
                                    boolean z5;
                                    long slate600;
                                    String str2;
                                    long slate500;
                                    ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                    if (($changed7 & 3) != 2 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(811165595, $changed7, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                        }
                                        Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                        boolean z6 = hardLocked;
                                        boolean z7 = isBlocked2;
                                        String str3 = domain;
                                        boolean z8 = locked;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                        int $changed$iv$iv8 = (438 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv4 = (($changed$iv$iv8 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            $composer2.createNode(constructor4);
                                        } else {
                                            $composer2.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                        }
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i8 = ((438 >> 6) & 112) | 6;
                                        RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                        GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                        long sp2 = TextUnitKt.getSp(12);
                                        if (z6) {
                                            $composer2.startReplaceGroup(1103299998);
                                            ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                        } else if (z7) {
                                            $composer2.startReplaceGroup(1103300864);
                                            ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                        } else {
                                            $composer2.startReplaceGroup(1103301312);
                                            ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                        SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                        if (z8) {
                                            str2 = "Locked";
                                        } else {
                                            str2 = z7 ? "Blocked" : "Off";
                                        }
                                        String str4 = str2;
                                        long sp3 = TextUnitKt.getSp(11);
                                        FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                        if (z6) {
                                            $composer2.startReplaceGroup(1103323582);
                                            ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                            slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                        } else if (z7) {
                                            $composer2.startReplaceGroup(1103324447);
                                            ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                            slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                        } else {
                                            $composer2.startReplaceGroup(1103324864);
                                            ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                            slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                            }, $composer, 54), $composer, 12582912, 56);
                            function3 = function2;
                            $changed$iv$iv3 = $changed$iv$iv7;
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach2;
                            $changed2 = $changed6;
                            it2 = it;
                            measurePolicy$iv3 = measurePolicy$iv3;
                        }
                        z = true;
                        isBlocked = z;
                        if (hardLocked) {
                            if (z4) {
                                if (matched != null) {
                                    it = it2;
                                    if (matched.getForceLocked()) {
                                    }
                                    if (z2) {
                                        isBlocked2 = isBlocked;
                                        if (isBlocked2) {
                                        }
                                        int $changed7 = $changed2;
                                        RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_9 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                        if (hardLocked) {
                                            $composer.startReplaceGroup(519274239);
                                            ComposerKt.sourceInformation($composer, "2308@121304L5");
                                            long red54 = SiteShieldAppKt.getRed50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = red54;
                                        } else if (isBlocked2) {
                                            $composer.startReplaceGroup(519276128);
                                            ComposerKt.sourceInformation($composer, "2309@121363L6");
                                            long teal54 = SiteShieldAppKt.getTeal50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = teal54;
                                        } else {
                                            $composer.startReplaceGroup(519277889);
                                            ComposerKt.sourceInformation($composer, "2310@121418L7");
                                            long slate54 = SiteShieldAppKt.getSlate50($composer, 0);
                                            $composer.endReplaceGroup();
                                            j = slate54;
                                        }
                                        float fM6419constructorimpl5 = C1774Dp.m6419constructorimpl(1);
                                        if (hardLocked) {
                                            $composer.startReplaceGroup(519286112);
                                            ComposerKt.sourceInformation($composer, "2315@121675L6");
                                            long red204 = SiteShieldAppKt.getRed200($composer, 0);
                                            $composer.endReplaceGroup();
                                            j2 = red204;
                                        } else if (isBlocked2) {
                                            $composer.startReplaceGroup(519288429);
                                            ComposerKt.sourceInformation($composer, "2316@121739L7");
                                            long teal705 = SiteShieldAppKt.getTeal700($composer, 0);
                                            long jM3957copywmQWz5c5 = Color.m3957copywmQWz5c(teal705, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal705) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal705) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal705) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal705) : 0.0f);
                                            $composer.endReplaceGroup();
                                            j2 = jM3957copywmQWz5c5;
                                        } else {
                                            $composer.startReplaceGroup(519290722);
                                            ComposerKt.sourceInformation($composer, "2317@121819L8");
                                            long slate204 = SiteShieldAppKt.getSlate200($composer, 0);
                                            $composer.endReplaceGroup();
                                            j2 = slate204;
                                        }
                                        BorderStroke borderStrokeM382BorderStrokecXLIe8U5 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl5, j2);
                                        int $changed$iv$iv8 = $changed$iv$iv3;
                                        Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        $composer.startReplaceGroup(519299048);
                                        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                        function2 = function3;
                                        invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                        Object it$iv6 = $composer.rememberedValue();
                                        if (invalid$iv) {
                                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                        } else {
                                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                        }
                                        $composer.endReplaceGroup();
                                        SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default6, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_9, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U5, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                invoke(composer, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer2, int $changed8) {
                                                boolean z5;
                                                long slate600;
                                                String str2;
                                                long slate500;
                                                ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                                if (($changed8 & 3) != 2 || !$composer2.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(811165595, $changed8, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                                    }
                                                    Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                                    boolean z6 = hardLocked;
                                                    boolean z7 = isBlocked2;
                                                    String str3 = domain;
                                                    boolean z8 = locked;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                    int $changed$iv$iv9 = (438 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv4 = (($changed$iv$iv9 << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                    if (!($composer2.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer2.startReusableNode();
                                                    if ($composer2.getInserting()) {
                                                        $composer2.createNode(constructor4);
                                                    } else {
                                                        $composer2.useNode();
                                                    }
                                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                                    }
                                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                    int i8 = ((438 >> 6) & 112) | 6;
                                                    RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                                    GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                                    long sp2 = TextUnitKt.getSp(12);
                                                    if (z6) {
                                                        $composer2.startReplaceGroup(1103299998);
                                                        ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                                    } else if (z7) {
                                                        $composer2.startReplaceGroup(1103300864);
                                                        ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                                    } else {
                                                        $composer2.startReplaceGroup(1103301312);
                                                        ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                        z5 = false;
                                                        slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                                    }
                                                    $composer2.endReplaceGroup();
                                                    TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                                    SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                                    if (z8) {
                                                        str2 = "Locked";
                                                    } else {
                                                        str2 = z7 ? "Blocked" : "Off";
                                                    }
                                                    String str4 = str2;
                                                    long sp3 = TextUnitKt.getSp(11);
                                                    FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                                    if (z6) {
                                                        $composer2.startReplaceGroup(1103323582);
                                                        ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                        slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                                    } else if (z7) {
                                                        $composer2.startReplaceGroup(1103324447);
                                                        ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                        slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                                    } else {
                                                        $composer2.startReplaceGroup(1103324864);
                                                        ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                        slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                                    }
                                                    $composer2.endReplaceGroup();
                                                    TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                        }, $composer, 54), $composer, 12582912, 56);
                                        function3 = function2;
                                        $changed$iv$iv3 = $changed$iv$iv8;
                                        $this$forEach$iv = $this$forEach$iv2;
                                        $i$f$forEach = $i$f$forEach2;
                                        $changed2 = $changed7;
                                        it2 = it;
                                        measurePolicy$iv3 = measurePolicy$iv3;
                                    } else {
                                        isBlocked2 = isBlocked;
                                    }
                                } else {
                                    it = it2;
                                }
                                if (z2) {
                                    isBlocked2 = isBlocked;
                                    if (isBlocked2) {
                                    }
                                    int $changed8 = $changed2;
                                    RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_10 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                    if (hardLocked) {
                                        $composer.startReplaceGroup(519274239);
                                        ComposerKt.sourceInformation($composer, "2308@121304L5");
                                        long red55 = SiteShieldAppKt.getRed50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = red55;
                                    } else if (isBlocked2) {
                                        $composer.startReplaceGroup(519276128);
                                        ComposerKt.sourceInformation($composer, "2309@121363L6");
                                        long teal55 = SiteShieldAppKt.getTeal50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = teal55;
                                    } else {
                                        $composer.startReplaceGroup(519277889);
                                        ComposerKt.sourceInformation($composer, "2310@121418L7");
                                        long slate55 = SiteShieldAppKt.getSlate50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = slate55;
                                    }
                                    float fM6419constructorimpl6 = C1774Dp.m6419constructorimpl(1);
                                    if (hardLocked) {
                                        $composer.startReplaceGroup(519286112);
                                        ComposerKt.sourceInformation($composer, "2315@121675L6");
                                        long red205 = SiteShieldAppKt.getRed200($composer, 0);
                                        $composer.endReplaceGroup();
                                        j2 = red205;
                                    } else if (isBlocked2) {
                                        $composer.startReplaceGroup(519288429);
                                        ComposerKt.sourceInformation($composer, "2316@121739L7");
                                        long teal706 = SiteShieldAppKt.getTeal700($composer, 0);
                                        long jM3957copywmQWz5c6 = Color.m3957copywmQWz5c(teal706, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal706) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal706) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal706) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal706) : 0.0f);
                                        $composer.endReplaceGroup();
                                        j2 = jM3957copywmQWz5c6;
                                    } else {
                                        $composer.startReplaceGroup(519290722);
                                        ComposerKt.sourceInformation($composer, "2317@121819L8");
                                        long slate205 = SiteShieldAppKt.getSlate200($composer, 0);
                                        $composer.endReplaceGroup();
                                        j2 = slate205;
                                    }
                                    BorderStroke borderStrokeM382BorderStrokecXLIe8U6 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl6, j2);
                                    int $changed$iv$iv9 = $changed$iv$iv3;
                                    Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    $composer.startReplaceGroup(519299048);
                                    ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                    function2 = function3;
                                    invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                    Object it$iv7 = $composer.rememberedValue();
                                    if (invalid$iv) {
                                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                    } else {
                                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                    }
                                    $composer.endReplaceGroup();
                                    SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default7, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_10, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U6, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer2, int $changed9) {
                                            boolean z5;
                                            long slate600;
                                            String str2;
                                            long slate500;
                                            ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                            if (($changed9 & 3) != 2 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(811165595, $changed9, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                                }
                                                Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                                boolean z6 = hardLocked;
                                                boolean z7 = isBlocked2;
                                                String str3 = domain;
                                                boolean z8 = locked;
                                                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                int $changed$iv$iv10 = (438 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv4 = (($changed$iv$iv10 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                if (!($composer2.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer2.startReusableNode();
                                                if ($composer2.getInserting()) {
                                                    $composer2.createNode(constructor4);
                                                } else {
                                                    $composer2.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                                }
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                int i8 = ((438 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                                GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                                long sp2 = TextUnitKt.getSp(12);
                                                if (z6) {
                                                    $composer2.startReplaceGroup(1103299998);
                                                    ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                                } else if (z7) {
                                                    $composer2.startReplaceGroup(1103300864);
                                                    ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                                } else {
                                                    $composer2.startReplaceGroup(1103301312);
                                                    ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                                }
                                                $composer2.endReplaceGroup();
                                                TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                                if (z8) {
                                                    str2 = "Locked";
                                                } else {
                                                    str2 = z7 ? "Blocked" : "Off";
                                                }
                                                String str4 = str2;
                                                long sp3 = TextUnitKt.getSp(11);
                                                FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                                if (z6) {
                                                    $composer2.startReplaceGroup(1103323582);
                                                    ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                    slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                                } else if (z7) {
                                                    $composer2.startReplaceGroup(1103324447);
                                                    ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                    slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                                } else {
                                                    $composer2.startReplaceGroup(1103324864);
                                                    ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                    slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                                }
                                                $composer2.endReplaceGroup();
                                                TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                    }, $composer, 54), $composer, 12582912, 56);
                                    function3 = function2;
                                    $changed$iv$iv3 = $changed$iv$iv9;
                                    $this$forEach$iv = $this$forEach$iv2;
                                    $i$f$forEach = $i$f$forEach2;
                                    $changed2 = $changed8;
                                    it2 = it;
                                    measurePolicy$iv3 = measurePolicy$iv3;
                                } else {
                                    isBlocked2 = isBlocked;
                                }
                            } else {
                                it = it2;
                                isBlocked2 = isBlocked;
                            }
                            locked = false;
                            int $changed9 = $changed2;
                            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_11 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                            if (hardLocked) {
                                $composer.startReplaceGroup(519274239);
                                ComposerKt.sourceInformation($composer, "2308@121304L5");
                                long red56 = SiteShieldAppKt.getRed50($composer, 0);
                                $composer.endReplaceGroup();
                                j = red56;
                            } else if (isBlocked2) {
                                $composer.startReplaceGroup(519276128);
                                ComposerKt.sourceInformation($composer, "2309@121363L6");
                                long teal56 = SiteShieldAppKt.getTeal50($composer, 0);
                                $composer.endReplaceGroup();
                                j = teal56;
                            } else {
                                $composer.startReplaceGroup(519277889);
                                ComposerKt.sourceInformation($composer, "2310@121418L7");
                                long slate56 = SiteShieldAppKt.getSlate50($composer, 0);
                                $composer.endReplaceGroup();
                                j = slate56;
                            }
                            float fM6419constructorimpl7 = C1774Dp.m6419constructorimpl(1);
                            if (hardLocked) {
                                $composer.startReplaceGroup(519286112);
                                ComposerKt.sourceInformation($composer, "2315@121675L6");
                                long red206 = SiteShieldAppKt.getRed200($composer, 0);
                                $composer.endReplaceGroup();
                                j2 = red206;
                            } else if (isBlocked2) {
                                $composer.startReplaceGroup(519288429);
                                ComposerKt.sourceInformation($composer, "2316@121739L7");
                                long teal707 = SiteShieldAppKt.getTeal700($composer, 0);
                                long jM3957copywmQWz5c7 = Color.m3957copywmQWz5c(teal707, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal707) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal707) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal707) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal707) : 0.0f);
                                $composer.endReplaceGroup();
                                j2 = jM3957copywmQWz5c7;
                            } else {
                                $composer.startReplaceGroup(519290722);
                                ComposerKt.sourceInformation($composer, "2317@121819L8");
                                long slate206 = SiteShieldAppKt.getSlate200($composer, 0);
                                $composer.endReplaceGroup();
                                j2 = slate206;
                            }
                            BorderStroke borderStrokeM382BorderStrokecXLIe8U7 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl7, j2);
                            int $changed$iv$iv10 = $changed$iv$iv3;
                            Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(519299048);
                            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                            function2 = function3;
                            invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                            Object it$iv8 = $composer.rememberedValue();
                            if (invalid$iv) {
                                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            }
                            $composer.endReplaceGroup();
                            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default8, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_11, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U7, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed10) {
                                    boolean z5;
                                    long slate600;
                                    String str2;
                                    long slate500;
                                    ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                    if (($changed10 & 3) != 2 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(811165595, $changed10, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                        }
                                        Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                        boolean z6 = hardLocked;
                                        boolean z7 = isBlocked2;
                                        String str3 = domain;
                                        boolean z8 = locked;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                        int $changed$iv$iv11 = (438 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv4 = (($changed$iv$iv11 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            $composer2.createNode(constructor4);
                                        } else {
                                            $composer2.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                        }
                                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                        int i8 = ((438 >> 6) & 112) | 6;
                                        RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                        GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                        long sp2 = TextUnitKt.getSp(12);
                                        if (z6) {
                                            $composer2.startReplaceGroup(1103299998);
                                            ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                        } else if (z7) {
                                            $composer2.startReplaceGroup(1103300864);
                                            ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                        } else {
                                            $composer2.startReplaceGroup(1103301312);
                                            ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                            z5 = false;
                                            slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                        SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                        if (z8) {
                                            str2 = "Locked";
                                        } else {
                                            str2 = z7 ? "Blocked" : "Off";
                                        }
                                        String str4 = str2;
                                        long sp3 = TextUnitKt.getSp(11);
                                        FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                        if (z6) {
                                            $composer2.startReplaceGroup(1103323582);
                                            ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                            slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                        } else if (z7) {
                                            $composer2.startReplaceGroup(1103324447);
                                            ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                            slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                        } else {
                                            $composer2.startReplaceGroup(1103324864);
                                            ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                            slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                            }, $composer, 54), $composer, 12582912, 56);
                            function3 = function2;
                            $changed$iv$iv3 = $changed$iv$iv10;
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach2;
                            $changed2 = $changed9;
                            it2 = it;
                            measurePolicy$iv3 = measurePolicy$iv3;
                        } else {
                            it = it2;
                            isBlocked2 = isBlocked;
                        }
                        locked = true;
                        int $changed10 = $changed2;
                        RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_12 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                        if (hardLocked) {
                            $composer.startReplaceGroup(519274239);
                            ComposerKt.sourceInformation($composer, "2308@121304L5");
                            long red57 = SiteShieldAppKt.getRed50($composer, 0);
                            $composer.endReplaceGroup();
                            j = red57;
                        } else if (isBlocked2) {
                            $composer.startReplaceGroup(519276128);
                            ComposerKt.sourceInformation($composer, "2309@121363L6");
                            long teal57 = SiteShieldAppKt.getTeal50($composer, 0);
                            $composer.endReplaceGroup();
                            j = teal57;
                        } else {
                            $composer.startReplaceGroup(519277889);
                            ComposerKt.sourceInformation($composer, "2310@121418L7");
                            long slate57 = SiteShieldAppKt.getSlate50($composer, 0);
                            $composer.endReplaceGroup();
                            j = slate57;
                        }
                        float fM6419constructorimpl8 = C1774Dp.m6419constructorimpl(1);
                        if (hardLocked) {
                            $composer.startReplaceGroup(519286112);
                            ComposerKt.sourceInformation($composer, "2315@121675L6");
                            long red207 = SiteShieldAppKt.getRed200($composer, 0);
                            $composer.endReplaceGroup();
                            j2 = red207;
                        } else if (isBlocked2) {
                            $composer.startReplaceGroup(519288429);
                            ComposerKt.sourceInformation($composer, "2316@121739L7");
                            long teal708 = SiteShieldAppKt.getTeal700($composer, 0);
                            long jM3957copywmQWz5c8 = Color.m3957copywmQWz5c(teal708, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal708) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal708) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal708) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal708) : 0.0f);
                            $composer.endReplaceGroup();
                            j2 = jM3957copywmQWz5c8;
                        } else {
                            $composer.startReplaceGroup(519290722);
                            ComposerKt.sourceInformation($composer, "2317@121819L8");
                            long slate207 = SiteShieldAppKt.getSlate200($composer, 0);
                            $composer.endReplaceGroup();
                            j2 = slate207;
                        }
                        BorderStroke borderStrokeM382BorderStrokecXLIe8U8 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl8, j2);
                        int $changed$iv$iv11 = $changed$iv$iv3;
                        Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(519299048);
                        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                        function2 = function3;
                        invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                        Object it$iv9 = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        }
                        $composer.endReplaceGroup();
                        SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default9, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_12, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U8, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed11) {
                                boolean z5;
                                long slate600;
                                String str2;
                                long slate500;
                                ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                if (($changed11 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(811165595, $changed11, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                    }
                                    Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                    boolean z6 = hardLocked;
                                    boolean z7 = isBlocked2;
                                    String str3 = domain;
                                    boolean z8 = locked;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    int $changed$iv$iv12 = (438 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv12 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        $composer2.createNode(constructor4);
                                    } else {
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                    }
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    int i8 = ((438 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                    GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                    long sp2 = TextUnitKt.getSp(12);
                                    if (z6) {
                                        $composer2.startReplaceGroup(1103299998);
                                        ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                    } else if (z7) {
                                        $composer2.startReplaceGroup(1103300864);
                                        ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                    } else {
                                        $composer2.startReplaceGroup(1103301312);
                                        ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                    SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                    if (z8) {
                                        str2 = "Locked";
                                    } else {
                                        str2 = z7 ? "Blocked" : "Off";
                                    }
                                    String str4 = str2;
                                    long sp3 = TextUnitKt.getSp(11);
                                    FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                    if (z6) {
                                        $composer2.startReplaceGroup(1103323582);
                                        ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                        slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                    } else if (z7) {
                                        $composer2.startReplaceGroup(1103324447);
                                        ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                        slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                    } else {
                                        $composer2.startReplaceGroup(1103324864);
                                        ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                        slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                        }, $composer, 54), $composer, 12582912, 56);
                        function3 = function2;
                        $changed$iv$iv3 = $changed$iv$iv11;
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        $changed2 = $changed10;
                        it2 = it;
                        measurePolicy$iv3 = measurePolicy$iv3;
                    } else {
                        map2 = map3;
                        hardLocked = hardLocked2;
                    }
                    z = false;
                    isBlocked = z;
                    if (hardLocked) {
                        if (z4) {
                            if (matched != null) {
                                it = it2;
                                if (matched.getForceLocked()) {
                                }
                                if (z2) {
                                    isBlocked2 = isBlocked;
                                    if (isBlocked2) {
                                    }
                                    int $changed11 = $changed2;
                                    RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_13 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                    if (hardLocked) {
                                        $composer.startReplaceGroup(519274239);
                                        ComposerKt.sourceInformation($composer, "2308@121304L5");
                                        long red58 = SiteShieldAppKt.getRed50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = red58;
                                    } else if (isBlocked2) {
                                        $composer.startReplaceGroup(519276128);
                                        ComposerKt.sourceInformation($composer, "2309@121363L6");
                                        long teal58 = SiteShieldAppKt.getTeal50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = teal58;
                                    } else {
                                        $composer.startReplaceGroup(519277889);
                                        ComposerKt.sourceInformation($composer, "2310@121418L7");
                                        long slate58 = SiteShieldAppKt.getSlate50($composer, 0);
                                        $composer.endReplaceGroup();
                                        j = slate58;
                                    }
                                    float fM6419constructorimpl9 = C1774Dp.m6419constructorimpl(1);
                                    if (hardLocked) {
                                        $composer.startReplaceGroup(519286112);
                                        ComposerKt.sourceInformation($composer, "2315@121675L6");
                                        long red208 = SiteShieldAppKt.getRed200($composer, 0);
                                        $composer.endReplaceGroup();
                                        j2 = red208;
                                    } else if (isBlocked2) {
                                        $composer.startReplaceGroup(519288429);
                                        ComposerKt.sourceInformation($composer, "2316@121739L7");
                                        long teal709 = SiteShieldAppKt.getTeal700($composer, 0);
                                        long jM3957copywmQWz5c9 = Color.m3957copywmQWz5c(teal709, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal709) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal709) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal709) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal709) : 0.0f);
                                        $composer.endReplaceGroup();
                                        j2 = jM3957copywmQWz5c9;
                                    } else {
                                        $composer.startReplaceGroup(519290722);
                                        ComposerKt.sourceInformation($composer, "2317@121819L8");
                                        long slate208 = SiteShieldAppKt.getSlate200($composer, 0);
                                        $composer.endReplaceGroup();
                                        j2 = slate208;
                                    }
                                    BorderStroke borderStrokeM382BorderStrokecXLIe8U9 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl9, j2);
                                    int $changed$iv$iv12 = $changed$iv$iv3;
                                    Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    $composer.startReplaceGroup(519299048);
                                    ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                    function2 = function3;
                                    invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                    Object it$iv10 = $composer.rememberedValue();
                                    if (invalid$iv) {
                                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                    } else {
                                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                    }
                                    $composer.endReplaceGroup();
                                    SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default10, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_13, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U9, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer2, int $changed12) {
                                            boolean z5;
                                            long slate600;
                                            String str2;
                                            long slate500;
                                            ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                            if (($changed12 & 3) != 2 || !$composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(811165595, $changed12, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                                }
                                                Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                                boolean z6 = hardLocked;
                                                boolean z7 = isBlocked2;
                                                String str3 = domain;
                                                boolean z8 = locked;
                                                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                                int $changed$iv$iv13 = (438 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv4 = (($changed$iv$iv13 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                if (!($composer2.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer2.startReusableNode();
                                                if ($composer2.getInserting()) {
                                                    $composer2.createNode(constructor4);
                                                } else {
                                                    $composer2.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                                }
                                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                int i8 = ((438 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                                GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                                long sp2 = TextUnitKt.getSp(12);
                                                if (z6) {
                                                    $composer2.startReplaceGroup(1103299998);
                                                    ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                                } else if (z7) {
                                                    $composer2.startReplaceGroup(1103300864);
                                                    ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                                } else {
                                                    $composer2.startReplaceGroup(1103301312);
                                                    ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                    z5 = false;
                                                    slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                                }
                                                $composer2.endReplaceGroup();
                                                TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                                if (z8) {
                                                    str2 = "Locked";
                                                } else {
                                                    str2 = z7 ? "Blocked" : "Off";
                                                }
                                                String str4 = str2;
                                                long sp3 = TextUnitKt.getSp(11);
                                                FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                                if (z6) {
                                                    $composer2.startReplaceGroup(1103323582);
                                                    ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                    slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                                } else if (z7) {
                                                    $composer2.startReplaceGroup(1103324447);
                                                    ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                    slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                                } else {
                                                    $composer2.startReplaceGroup(1103324864);
                                                    ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                    slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                                }
                                                $composer2.endReplaceGroup();
                                                TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                    }, $composer, 54), $composer, 12582912, 56);
                                    function3 = function2;
                                    $changed$iv$iv3 = $changed$iv$iv12;
                                    $this$forEach$iv = $this$forEach$iv2;
                                    $i$f$forEach = $i$f$forEach2;
                                    $changed2 = $changed11;
                                    it2 = it;
                                    measurePolicy$iv3 = measurePolicy$iv3;
                                } else {
                                    isBlocked2 = isBlocked;
                                }
                            } else {
                                it = it2;
                            }
                            if (z2) {
                                isBlocked2 = isBlocked;
                                if (isBlocked2) {
                                }
                                int $changed12 = $changed2;
                                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_14 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                                if (hardLocked) {
                                    $composer.startReplaceGroup(519274239);
                                    ComposerKt.sourceInformation($composer, "2308@121304L5");
                                    long red59 = SiteShieldAppKt.getRed50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = red59;
                                } else if (isBlocked2) {
                                    $composer.startReplaceGroup(519276128);
                                    ComposerKt.sourceInformation($composer, "2309@121363L6");
                                    long teal59 = SiteShieldAppKt.getTeal50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = teal59;
                                } else {
                                    $composer.startReplaceGroup(519277889);
                                    ComposerKt.sourceInformation($composer, "2310@121418L7");
                                    long slate59 = SiteShieldAppKt.getSlate50($composer, 0);
                                    $composer.endReplaceGroup();
                                    j = slate59;
                                }
                                float fM6419constructorimpl10 = C1774Dp.m6419constructorimpl(1);
                                if (hardLocked) {
                                    $composer.startReplaceGroup(519286112);
                                    ComposerKt.sourceInformation($composer, "2315@121675L6");
                                    long red209 = SiteShieldAppKt.getRed200($composer, 0);
                                    $composer.endReplaceGroup();
                                    j2 = red209;
                                } else if (isBlocked2) {
                                    $composer.startReplaceGroup(519288429);
                                    ComposerKt.sourceInformation($composer, "2316@121739L7");
                                    long teal7010 = SiteShieldAppKt.getTeal700($composer, 0);
                                    long jM3957copywmQWz5c10 = Color.m3957copywmQWz5c(teal7010, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal7010) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal7010) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal7010) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal7010) : 0.0f);
                                    $composer.endReplaceGroup();
                                    j2 = jM3957copywmQWz5c10;
                                } else {
                                    $composer.startReplaceGroup(519290722);
                                    ComposerKt.sourceInformation($composer, "2317@121819L8");
                                    long slate209 = SiteShieldAppKt.getSlate200($composer, 0);
                                    $composer.endReplaceGroup();
                                    j2 = slate209;
                                }
                                BorderStroke borderStrokeM382BorderStrokecXLIe8U10 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl10, j2);
                                int $changed$iv$iv13 = $changed$iv$iv3;
                                Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                $composer.startReplaceGroup(519299048);
                                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                                function2 = function3;
                                invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                                Object it$iv11 = $composer.rememberedValue();
                                if (invalid$iv) {
                                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                } else {
                                    value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                }
                                $composer.endReplaceGroup();
                                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default11, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_14, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U10, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed13) {
                                        boolean z5;
                                        long slate600;
                                        String str2;
                                        long slate500;
                                        ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                        if (($changed13 & 3) != 2 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(811165595, $changed13, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                            }
                                            Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            boolean z6 = hardLocked;
                                            boolean z7 = isBlocked2;
                                            String str3 = domain;
                                            boolean z8 = locked;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                            int $changed$iv$iv14 = (438 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv4 = (($changed$iv$iv14 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                $composer2.createNode(constructor4);
                                            } else {
                                                $composer2.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                            }
                                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            int i8 = ((438 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                            GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                            long sp2 = TextUnitKt.getSp(12);
                                            if (z6) {
                                                $composer2.startReplaceGroup(1103299998);
                                                ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                            } else if (z7) {
                                                $composer2.startReplaceGroup(1103300864);
                                                ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                            } else {
                                                $composer2.startReplaceGroup(1103301312);
                                                ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                                z5 = false;
                                                slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                            SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                            if (z8) {
                                                str2 = "Locked";
                                            } else {
                                                str2 = z7 ? "Blocked" : "Off";
                                            }
                                            String str4 = str2;
                                            long sp3 = TextUnitKt.getSp(11);
                                            FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                            if (z6) {
                                                $composer2.startReplaceGroup(1103323582);
                                                ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                                slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                            } else if (z7) {
                                                $composer2.startReplaceGroup(1103324447);
                                                ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                                slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                            } else {
                                                $composer2.startReplaceGroup(1103324864);
                                                ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                                slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                                }, $composer, 54), $composer, 12582912, 56);
                                function3 = function2;
                                $changed$iv$iv3 = $changed$iv$iv13;
                                $this$forEach$iv = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach2;
                                $changed2 = $changed12;
                                it2 = it;
                                measurePolicy$iv3 = measurePolicy$iv3;
                            } else {
                                isBlocked2 = isBlocked;
                            }
                        } else {
                            it = it2;
                            isBlocked2 = isBlocked;
                        }
                        locked = false;
                        int $changed13 = $changed2;
                        RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_15 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                        if (hardLocked) {
                            $composer.startReplaceGroup(519274239);
                            ComposerKt.sourceInformation($composer, "2308@121304L5");
                            long red510 = SiteShieldAppKt.getRed50($composer, 0);
                            $composer.endReplaceGroup();
                            j = red510;
                        } else if (isBlocked2) {
                            $composer.startReplaceGroup(519276128);
                            ComposerKt.sourceInformation($composer, "2309@121363L6");
                            long teal510 = SiteShieldAppKt.getTeal50($composer, 0);
                            $composer.endReplaceGroup();
                            j = teal510;
                        } else {
                            $composer.startReplaceGroup(519277889);
                            ComposerKt.sourceInformation($composer, "2310@121418L7");
                            long slate510 = SiteShieldAppKt.getSlate50($composer, 0);
                            $composer.endReplaceGroup();
                            j = slate510;
                        }
                        float fM6419constructorimpl11 = C1774Dp.m6419constructorimpl(1);
                        if (hardLocked) {
                            $composer.startReplaceGroup(519286112);
                            ComposerKt.sourceInformation($composer, "2315@121675L6");
                            long red2010 = SiteShieldAppKt.getRed200($composer, 0);
                            $composer.endReplaceGroup();
                            j2 = red2010;
                        } else if (isBlocked2) {
                            $composer.startReplaceGroup(519288429);
                            ComposerKt.sourceInformation($composer, "2316@121739L7");
                            long teal7011 = SiteShieldAppKt.getTeal700($composer, 0);
                            long jM3957copywmQWz5c11 = Color.m3957copywmQWz5c(teal7011, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal7011) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal7011) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal7011) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal7011) : 0.0f);
                            $composer.endReplaceGroup();
                            j2 = jM3957copywmQWz5c11;
                        } else {
                            $composer.startReplaceGroup(519290722);
                            ComposerKt.sourceInformation($composer, "2317@121819L8");
                            long slate2010 = SiteShieldAppKt.getSlate200($composer, 0);
                            $composer.endReplaceGroup();
                            j2 = slate2010;
                        }
                        BorderStroke borderStrokeM382BorderStrokecXLIe8U11 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl11, j2);
                        int $changed$iv$iv14 = $changed$iv$iv3;
                        Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(519299048);
                        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                        function2 = function3;
                        invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                        Object it$iv12 = $composer.rememberedValue();
                        if (invalid$iv) {
                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        }
                        $composer.endReplaceGroup();
                        SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default12, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_15, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U11, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed14) {
                                boolean z5;
                                long slate600;
                                String str2;
                                long slate500;
                                ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                                if (($changed14 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(811165595, $changed14, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                    }
                                    Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                    boolean z6 = hardLocked;
                                    boolean z7 = isBlocked2;
                                    String str3 = domain;
                                    boolean z8 = locked;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    int $changed$iv$iv15 = (438 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv15 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        $composer2.createNode(constructor4);
                                    } else {
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                    }
                                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    int i8 = ((438 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                    GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                    long sp2 = TextUnitKt.getSp(12);
                                    if (z6) {
                                        $composer2.startReplaceGroup(1103299998);
                                        ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                    } else if (z7) {
                                        $composer2.startReplaceGroup(1103300864);
                                        ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                    } else {
                                        $composer2.startReplaceGroup(1103301312);
                                        ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                        z5 = false;
                                        slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                    SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                    if (z8) {
                                        str2 = "Locked";
                                    } else {
                                        str2 = z7 ? "Blocked" : "Off";
                                    }
                                    String str4 = str2;
                                    long sp3 = TextUnitKt.getSp(11);
                                    FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                    if (z6) {
                                        $composer2.startReplaceGroup(1103323582);
                                        ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                        slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                    } else if (z7) {
                                        $composer2.startReplaceGroup(1103324447);
                                        ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                        slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                    } else {
                                        $composer2.startReplaceGroup(1103324864);
                                        ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                        slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                        }, $composer, 54), $composer, 12582912, 56);
                        function3 = function2;
                        $changed$iv$iv3 = $changed$iv$iv14;
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        $changed2 = $changed13;
                        it2 = it;
                        measurePolicy$iv3 = measurePolicy$iv3;
                    } else {
                        it = it2;
                        isBlocked2 = isBlocked;
                    }
                    locked = true;
                    int $changed14 = $changed2;
                    RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_16 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
                    if (hardLocked) {
                        $composer.startReplaceGroup(519274239);
                        ComposerKt.sourceInformation($composer, "2308@121304L5");
                        long red511 = SiteShieldAppKt.getRed50($composer, 0);
                        $composer.endReplaceGroup();
                        j = red511;
                    } else if (isBlocked2) {
                        $composer.startReplaceGroup(519276128);
                        ComposerKt.sourceInformation($composer, "2309@121363L6");
                        long teal511 = SiteShieldAppKt.getTeal50($composer, 0);
                        $composer.endReplaceGroup();
                        j = teal511;
                    } else {
                        $composer.startReplaceGroup(519277889);
                        ComposerKt.sourceInformation($composer, "2310@121418L7");
                        long slate511 = SiteShieldAppKt.getSlate50($composer, 0);
                        $composer.endReplaceGroup();
                        j = slate511;
                    }
                    float fM6419constructorimpl12 = C1774Dp.m6419constructorimpl(1);
                    if (hardLocked) {
                        $composer.startReplaceGroup(519286112);
                        ComposerKt.sourceInformation($composer, "2315@121675L6");
                        long red2011 = SiteShieldAppKt.getRed200($composer, 0);
                        $composer.endReplaceGroup();
                        j2 = red2011;
                    } else if (isBlocked2) {
                        $composer.startReplaceGroup(519288429);
                        ComposerKt.sourceInformation($composer, "2316@121739L7");
                        long teal7012 = SiteShieldAppKt.getTeal700($composer, 0);
                        long jM3957copywmQWz5c12 = Color.m3957copywmQWz5c(teal7012, (14 & 1) != 0 ? Color.m3961getAlphaimpl(teal7012) : 0.35f, (14 & 2) != 0 ? Color.m3965getRedimpl(teal7012) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(teal7012) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(teal7012) : 0.0f);
                        $composer.endReplaceGroup();
                        j2 = jM3957copywmQWz5c12;
                    } else {
                        $composer.startReplaceGroup(519290722);
                        ComposerKt.sourceInformation($composer, "2317@121819L8");
                        long slate2011 = SiteShieldAppKt.getSlate200($composer, 0);
                        $composer.endReplaceGroup();
                        j2 = slate2011;
                    }
                    BorderStroke borderStrokeM382BorderStrokecXLIe8U12 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl12, j2);
                    int $changed$iv$iv15 = $changed$iv$iv3;
                    Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(519299048);
                    ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                    function2 = function3;
                    invalid$iv = $composer.changed(locked) | $composer.changed(function2) | $composer.changed(domain) | $composer.changedInstance(builtInCategoryPack);
                    Object it$iv13 = $composer.rememberedValue();
                    if (invalid$iv) {
                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(locked, function2, domain, builtInCategoryPack);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default13, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_16, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U12, ComposableLambdaKt.rememberComposableLambda(811165595, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$1$4$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed15) {
                            boolean z5;
                            long slate600;
                            String str2;
                            long slate500;
                            ComposerKt.sourceInformation($composer2, "C2328@122383L1507:SiteShieldApp.kt#5vm9p5");
                            if (($changed15 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(811165595, $changed15, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2328)");
                                }
                                Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(9));
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                boolean z6 = hardLocked;
                                boolean z7 = isBlocked2;
                                String str3 = domain;
                                boolean z8 = locked;
                                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv16 = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv4 = (($changed$iv$iv16 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    $composer2.createNode(constructor4);
                                } else {
                                    $composer2.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer2);
                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                }
                                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                int i8 = ((438 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer2, -157676290, "C2333@122751L577,2342@123369L28,2343@123438L414:SiteShieldApp.kt#5vm9p5");
                                GenericFontFamily monospace2 = FontFamily.INSTANCE.getMonospace();
                                long sp2 = TextUnitKt.getSp(12);
                                if (z6) {
                                    $composer2.startReplaceGroup(1103299998);
                                    ComposerKt.sourceInformation($composer2, "2337@123025L6");
                                    z5 = false;
                                    slate600 = SiteShieldAppKt.getRed700($composer2, 0);
                                } else if (z7) {
                                    $composer2.startReplaceGroup(1103300864);
                                    ComposerKt.sourceInformation($composer2, "2337@123052L8");
                                    z5 = false;
                                    slate600 = SiteShieldAppKt.getSlate900($composer2, 0);
                                } else {
                                    $composer2.startReplaceGroup(1103301312);
                                    ComposerKt.sourceInformation($composer2, "2337@123066L8");
                                    z5 = false;
                                    slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                                }
                                $composer2.endReplaceGroup();
                                TextKt.m2492Text4IGK_g(str3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), slate600, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) monospace2, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120752);
                                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(8)), $composer2, 6);
                                if (z8) {
                                    str2 = "Locked";
                                } else {
                                    str2 = z7 ? "Blocked" : "Off";
                                }
                                String str4 = str2;
                                long sp3 = TextUnitKt.getSp(11);
                                FontWeight bold2 = FontWeight.INSTANCE.getBold();
                                if (z6) {
                                    $composer2.startReplaceGroup(1103323582);
                                    ComposerKt.sourceInformation($composer2, "2347@123762L6");
                                    slate500 = SiteShieldAppKt.getRed700($composer2, 0);
                                } else if (z7) {
                                    $composer2.startReplaceGroup(1103324447);
                                    ComposerKt.sourceInformation($composer2, "2347@123789L7");
                                    slate500 = SiteShieldAppKt.getTeal700($composer2, 0);
                                } else {
                                    $composer2.startReplaceGroup(1103324864);
                                    ComposerKt.sourceInformation($composer2, "2347@123802L8");
                                    slate500 = SiteShieldAppKt.getSlate500($composer2, 0);
                                }
                                $composer2.endReplaceGroup();
                                TextKt.m2492Text4IGK_g(str4, (Modifier) null, slate500, sp3, (FontStyle) null, bold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                    }, $composer, 54), $composer, 12582912, 56);
                    function3 = function2;
                    $changed$iv$iv3 = $changed$iv$iv15;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    $changed2 = $changed14;
                    it2 = it;
                    measurePolicy$iv3 = measurePolicy$iv3;
                }
                $composer.endReplaceGroup();
            }
            $composer.startReplaceGroup(-136679208);
            ComposerKt.sourceInformation($composer, "2354@124067L29,2356@124216L11,2359@124386L8,2355@124125L299");
            if (!builtInCategoryPack.getKeywords().isEmpty()) {
                SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
                List<String> keywords = builtInCategoryPack.getKeywords();
                $composer.startReplaceGroup(-136672890);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                Object it$iv14 = $composer.rememberedValue();
                if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$5$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SiteShieldAppKt$BlocklistTab$2$5.invoke$lambda$9$lambda$8$lambda$7$lambda$6((String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv14;
                }
                $composer.endReplaceGroup();
                TextKt.m2492Text4IGK_g("URL Keywords: " + CollectionsKt.joinToString$default(keywords, str, null, null, 0, null, (Function1) value$iv3, 30, null), (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130994);
            }
            $composer.endReplaceGroup();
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$2$lambda$1(MutableState $packInfoSearch$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $packInfoSearch$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4$lambda$3(boolean $locked, Function2 $onTogglePackDomain, String $domain, BuiltInCategoryPack $pack) {
        if (!$locked) {
            $onTogglePackDomain.invoke($domain, $pack.getCategory());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invoke$lambda$9$lambda$8$lambda$7$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "*" + it + "*";
    }
}
