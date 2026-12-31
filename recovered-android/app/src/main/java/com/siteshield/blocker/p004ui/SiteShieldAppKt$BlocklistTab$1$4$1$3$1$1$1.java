package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.HelpOutlineKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.font.GenericFontFamily;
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
import androidx.profileinstaller.ProfileVerifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int $enabledCount;
    final /* synthetic */ boolean $forceModeActive;
    final /* synthetic */ MutableState<HardBlockTargetUi> $hardBlockTarget$delegate;
    final /* synthetic */ long $hardRemainingMs;
    final /* synthetic */ MutableState<BuiltInCategoryPack> $infoPack$delegate;
    final /* synthetic */ boolean $isAllBlocked;
    final /* synthetic */ boolean $isPackHardLocked;
    final /* synthetic */ boolean $isPartial;
    final /* synthetic */ MutableState<Pair<String, String>> $lockedNotice$delegate;
    final /* synthetic */ Function4<List<String>, String, List<String>, Boolean, Unit> $onToggleCategoryPack;
    final /* synthetic */ BuiltInCategoryPack $pack;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1(BuiltInCategoryPack builtInCategoryPack, MutableState<BuiltInCategoryPack> mutableState, boolean z, long j, int i, boolean z2, boolean z3, boolean z4, Function4<? super List<String>, ? super String, ? super List<String>, ? super Boolean, Unit> function4, MutableState<Pair<String, String>> mutableState2, MutableState<HardBlockTargetUi> mutableState3) {
        this.$pack = builtInCategoryPack;
        this.$infoPack$delegate = mutableState;
        this.$isPackHardLocked = z;
        this.$hardRemainingMs = j;
        this.$enabledCount = i;
        this.$isAllBlocked = z2;
        this.$isPartial = z3;
        this.$forceModeActive = z4;
        this.$onToggleCategoryPack = function4;
        this.$lockedNotice$delegate = mutableState2;
        this.$hardBlockTarget$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        String str;
        long jColor;
        long jM3996getWhite0d7_KjU;
        int i;
        Object obj;
        float f;
        long jM3996getWhite0d7_KjU2;
        int i2;
        Object obj2;
        float f2;
        boolean z;
        ComposerKt.sourceInformation($composer, "C1687@80631L8811:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641127845, $changed, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:1687)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            final BuiltInCategoryPack builtInCategoryPack = this.$pack;
            final MutableState<BuiltInCategoryPack> mutableState = this.$infoPack$delegate;
            final boolean z2 = this.$isPackHardLocked;
            final long j = this.$hardRemainingMs;
            int i3 = this.$enabledCount;
            boolean z3 = this.$isAllBlocked;
            boolean z4 = this.$isPartial;
            boolean z5 = this.$forceModeActive;
            final Function4<List<String>, String, List<String>, Boolean, Unit> function4 = this.$onToggleCategoryPack;
            final MutableState<Pair<String, String>> mutableState2 = this.$lockedNotice$delegate;
            final MutableState<HardBlockTargetUi> mutableState3 = this.$hardBlockTarget$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i5 = ((6 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u249 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1432657215, "C1689@80795L19,1694@81159L540,1688@80721L978,1703@81749L7655:SiteShieldApp.kt#5vm9p5");
            $composer.startReplaceGroup(-1154599702);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(builtInCategoryPack);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1.invoke$lambda$9$lambda$1$lambda$0(builtInCategoryPack, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) value$iv, SizeKt.m845size3ABfNKs(PaddingKt.m800padding3ABfNKs($this$invoke_u24lambda_u249.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), C1774Dp.m6419constructorimpl(2)), C1774Dp.m6419constructorimpl(28)), false, null, null, ComposableLambdaKt.rememberComposableLambda(-621261214, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C1695@81213L436:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-621261214, $changed2, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:1695)");
                        }
                        IconKt.m1949Iconww6aTOc(HelpOutlineKt.getHelpOutline(Icons.Outlined.INSTANCE), "See what " + builtInCategoryPack.getName() + " blocks", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), ColorKt.Color(4291548641L), $composer2, 3456, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, ProfileVerifier.CompilationStatus.f194xf2722a21, 28);
            Modifier modifier$iv2 = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(11));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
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
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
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
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i7 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1844249657, "C1704@81846L2057,1730@83956L29,1731@84038L57,1732@84148L29,1733@84230L5124:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv3 = PaddingKt.m804paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, C1774Dp.m6419constructorimpl(24), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((6 >> 3) & 14) | ((6 >> 3) & 112);
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $i$f$Column);
            int $changed$iv$iv3 = (6 << 3) & 112;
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
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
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
            int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i9 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 810981926, "C1705@81953L557,1713@82567L1282:SiteShieldApp.kt#5vm9p5");
            TextKt.m2492Text4IGK_g(builtInCategoryPack.getName(), (Modifier) null, Color.INSTANCE.m3996getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 3120, 120786);
            if (z2) {
                str = "Hard · " + SiteShieldAppKt.formatDurationMs(j);
            } else {
                str = i3 + "/" + builtInCategoryPack.getDomains().size() + " sites";
            }
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            long sp = TextUnitKt.getSp(10);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            if (z2) {
                jColor = ColorKt.Color(4294812847L);
            } else if (z3) {
                jColor = SiteShieldAppKt.Teal300;
            } else {
                jColor = z4 ? ColorKt.Color(4294759245L) : ColorKt.Color(4287931320L);
            }
            TextKt.m2492Text4IGK_g(str, (Modifier) null, jColor, sp, (FontStyle) null, semiBold, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 130962);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
            long jM3996getWhite0d7_KjU3 = Color.INSTANCE.m3996getWhite0d7_KjU();
            DividerKt.m1871HorizontalDivider9IZ8Weo(null, 0.0f, Color.m3957copywmQWz5c(jM3996getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3961getAlphaimpl(jM3996getWhite0d7_KjU3) : 0.1f, (14 & 2) != 0 ? Color.m3965getRedimpl(jM3996getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(jM3996getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(jM3996getWhite0d7_KjU3) : 0.0f), $composer, 384, 3);
            SpacerKt.Spacer(SizeKt.m831height3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv4 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i11 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 813850356, "C1746@85497L1046,1758@86602L1732,1739@84762L3572,1781@88582L660,1779@88392L908:SiteShieldApp.kt#5vm9p5");
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8));
            if (z2) {
                jM3996getWhite0d7_KjU = ColorKt.Color(4294197086L);
                i = 14;
                obj = null;
                f = 0.25f;
            } else {
                jM3996getWhite0d7_KjU = Color.INSTANCE.m3996getWhite0d7_KjU();
                i = 14;
                obj = null;
                f = 0.08f;
            }
            long jM3957copywmQWz5c = Color.m3957copywmQWz5c(jM3996getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3961getAlphaimpl(jM3996getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m3965getRedimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(jM3996getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(jM3996getWhite0d7_KjU) : 0.0f);
            float fM6419constructorimpl = C1774Dp.m6419constructorimpl(1);
            if (z2) {
                jM3996getWhite0d7_KjU2 = ColorKt.Color(4294668677L);
                i2 = 14;
                obj2 = null;
                f2 = 0.7f;
            } else {
                jM3996getWhite0d7_KjU2 = Color.INSTANCE.m3996getWhite0d7_KjU();
                i2 = 14;
                obj2 = null;
                f2 = 0.18f;
            }
            BorderStroke borderStrokeM382BorderStrokecXLIe8U = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl, Color.m3957copywmQWz5c(jM3996getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3961getAlphaimpl(jM3996getWhite0d7_KjU2) : f2, (14 & 2) != 0 ? Color.m3965getRedimpl(jM3996getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3964getGreenimpl(jM3996getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3962getBlueimpl(jM3996getWhite0d7_KjU2) : 0.0f));
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer.startReplaceGroup(1965935915);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(z2) | $composer.changedInstance(builtInCategoryPack) | $composer.changed(j);
            Object value$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                z = z5;
                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1.invoke$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(z2, builtInCategoryPack, j, mutableState2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                z = z5;
            }
            r9.endReplaceGroup();
            SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_4, jM3957copywmQWz5c, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(2001472138, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1$1$3$2$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C1759@86664L1612:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2001472138, $changed2, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:1759)");
                        }
                        Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(7), C1774Dp.m6419constructorimpl(4));
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(3));
                        boolean z6 = z2;
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically2, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv5 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifierM801paddingVpY3zN4);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor5);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3452constructorimpl($composer2);
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i13 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -979399605, "C1764@87153L515,1770@87733L481:SiteShieldApp.kt#5vm9p5");
                        IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), "Hard Mode", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(11)), z6 ? ColorKt.Color(4294888915L) : ColorKt.Color(4293060848L), $composer2, 432, 0);
                        TextKt.m2492Text4IGK_g("Hard", (Modifier) null, z6 ? ColorKt.Color(4294888915L) : ColorKt.Color(4293060848L), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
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
            boolean z6 = z3 || z2;
            $composer.startReplaceGroup(1966034249);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            final boolean z7 = z;
            boolean invalid$iv3 = $composer.changed(z2) | $composer.changedInstance(builtInCategoryPack) | $composer.changed(j) | $composer.changed(z7) | $composer.changed(function4);
            Object value$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return SiteShieldAppKt$BlocklistTab$1$4$1$3$1$1$1.invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(z2, builtInCategoryPack, j, z7, function4, mutableState2, ((Boolean) obj3).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            r13.endReplaceGroup();
            SwitchKt.Switch(z6, (Function1) value$iv3, null, null, false, null, null, r13, 0, 124);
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
    public static final Unit invoke$lambda$9$lambda$1$lambda$0(BuiltInCategoryPack $pack, MutableState $infoPack$delegate) {
        $infoPack$delegate.setValue($pack);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(boolean $isPackHardLocked, BuiltInCategoryPack $pack, long $hardRemainingMs, MutableState $lockedNotice$delegate, MutableState $hardBlockTarget$delegate) {
        if ($isPackHardLocked) {
            $lockedNotice$delegate.setValue(TuplesKt.m97to("Hard Block Locked", $pack.getName() + " is Hard Blocked for " + SiteShieldAppKt.formatDurationMs($hardRemainingMs) + " and cannot be turned off."));
        } else {
            $hardBlockTarget$delegate.setValue(new HardBlockTargetUi(false, $pack.getName(), $pack.getDomains().size() + " domains", null, null, $pack, 24, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(boolean $isPackHardLocked, BuiltInCategoryPack $pack, long $hardRemainingMs, boolean $forceModeActive, Function4 $onToggleCategoryPack, MutableState $lockedNotice$delegate, boolean enable) {
        if ($isPackHardLocked) {
            $lockedNotice$delegate.setValue(TuplesKt.m97to("Hard Block Locked", $pack.getName() + " cannot be turned off for " + SiteShieldAppKt.formatDurationMs($hardRemainingMs) + "."));
        } else if (!$forceModeActive || enable) {
            $onToggleCategoryPack.invoke($pack.getDomains(), $pack.getCategory(), $pack.getKeywords(), Boolean.valueOf(enable));
        }
        return Unit.INSTANCE;
    }
}
