package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$BlocklistTab$2$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $forceModeActive;
    final /* synthetic */ MutableState<HardBlockTargetUi> $hardBlockTarget$delegate;
    final /* synthetic */ MutableState<BuiltInCategoryPack> $infoPack$delegate;
    final /* synthetic */ boolean $isAllBlocked;
    final /* synthetic */ boolean $isPackHardLocked;
    final /* synthetic */ Function4<List<String>, String, List<String>, Boolean, Unit> $onToggleCategoryPack;
    final /* synthetic */ BuiltInCategoryPack $pack;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$BlocklistTab$2$3(boolean z, MutableState<BuiltInCategoryPack> mutableState, BuiltInCategoryPack builtInCategoryPack, boolean z2, boolean z3, Function4<? super List<String>, ? super String, ? super List<String>, ? super Boolean, Unit> function4, MutableState<HardBlockTargetUi> mutableState2) {
        this.$isPackHardLocked = z;
        this.$infoPack$delegate = mutableState;
        this.$pack = builtInCategoryPack;
        this.$isAllBlocked = z2;
        this.$forceModeActive = z3;
        this.$onToggleCategoryPack = function4;
        this.$hardBlockTarget$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        ComposerKt.sourceInformation($composer, "C:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-706210427, $changed, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous> (SiteShieldApp.kt:2366)");
        }
        if (this.$isPackHardLocked) {
            $composer.startReplaceGroup(1112606092);
            ComposerKt.sourceInformation($composer, "2369@124707L70,2368@124638L19,2367@124596L337");
            ButtonColors buttonColorsM1607buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1607buttonColorsro_MJ88(SiteShieldAppKt.Obsidian900, Color.INSTANCE.m3996getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
            $composer.startReplaceGroup(-1072486448);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            final MutableState<BuiltInCategoryPack> mutableState = this.$infoPack$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$2$3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv3, null, false, roundedCornerShapeM1083RoundedCornerShape0680j_4, buttonColorsM1607buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6794getLambda23$app_debug(), $composer, 805306374, 486);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(1113048307);
            ComposerKt.sourceInformation($composer, "2375@124979L2346");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
            final BuiltInCategoryPack builtInCategoryPack = this.$pack;
            final boolean z = this.$isAllBlocked;
            final boolean z2 = this.$forceModeActive;
            final Function4<List<String>, String, List<String>, Boolean, Unit> function4 = this.$onToggleCategoryPack;
            final MutableState<BuiltInCategoryPack> mutableState2 = this.$infoPack$delegate;
            final MutableState<HardBlockTargetUi> mutableState3 = this.$hardBlockTarget$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1127159835, "C2386@125588L6,2387@125685L6,2387@125649L43,2377@125115L415,2376@125061L1123,2401@126564L197,2396@126255L255,2407@126948L355,2395@126209L1094:SiteShieldApp.kt#5vm9p5");
            BorderStroke borderStrokeM382BorderStrokecXLIe8U = BorderStrokeKt.m382BorderStrokecXLIe8U(C1774Dp.m6419constructorimpl(1), SiteShieldAppKt.getRed200($composer, 0));
            ButtonColors buttonColorsM1617outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1617outlinedButtonColorsro_MJ88(0L, SiteShieldAppKt.getRed700($composer, 0), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
            PaddingValues paddingValuesM794PaddingValuesYgX7TsA = PaddingKt.m794PaddingValuesYgX7TsA(C1774Dp.m6419constructorimpl(10), C1774Dp.m6419constructorimpl(8));
            $composer.startReplaceGroup(794923899);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(builtInCategoryPack);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$2$3.invoke$lambda$6$lambda$3$lambda$2(builtInCategoryPack, mutableState2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            $composer.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) value$iv, null, false, roundedCornerShapeM1083RoundedCornerShape0680j_5, buttonColorsM1617outlinedButtonColorsro_MJ88, null, borderStrokeM382BorderStrokecXLIe8U, paddingValuesM794PaddingValuesYgX7TsA, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6795getLambda24$app_debug(), $composer, 817889280, 294);
            ButtonColors buttonColorsM1607buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m1607buttonColorsro_MJ88(z ? SiteShieldAppKt.Obsidian900 : SiteShieldAppKt.TealSolid, Color.INSTANCE.m3996getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 48, 12);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10));
            PaddingValues paddingValuesM794PaddingValuesYgX7TsA2 = PaddingKt.m794PaddingValuesYgX7TsA(C1774Dp.m6419constructorimpl(12), C1774Dp.m6419constructorimpl(8));
            $composer.startReplaceGroup(794960219);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(z2) | $composer.changed(z) | $composer.changed(function4) | $composer.changedInstance(builtInCategoryPack);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$2$3.invoke$lambda$6$lambda$5$lambda$4(z2, z, function4, builtInCategoryPack);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            $composer.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv2, null, false, roundedCornerShapeM1083RoundedCornerShape0680j_6, buttonColorsM1607buttonColorsro_MJ89, null, null, paddingValuesM794PaddingValuesYgX7TsA2, null, ComposableLambdaKt.rememberComposableLambda(-2063159411, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$2$3$2$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer2, int $changed2) {
                    String str;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer2, "C2408@126978L299:SiteShieldApp.kt#5vm9p5");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2063159411, $changed2, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:2408)");
                        }
                        if (z) {
                            str = "Turn Off";
                        } else {
                            str = "Block " + builtInCategoryPack.getDomains().size();
                        }
                        TextKt.m2492Text4IGK_g(str, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3072, 122838);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 817889280, 358);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $infoPack$delegate) {
        $infoPack$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$3$lambda$2(BuiltInCategoryPack $pack, MutableState $infoPack$delegate, MutableState $hardBlockTarget$delegate) {
        $infoPack$delegate.setValue(null);
        $hardBlockTarget$delegate.setValue(new HardBlockTargetUi(false, $pack.getName(), $pack.getDomains().size() + " domains", null, null, $pack, 24, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(boolean $forceModeActive, boolean $isAllBlocked, Function4 $onToggleCategoryPack, BuiltInCategoryPack $pack) {
        if (!$forceModeActive || !$isAllBlocked) {
            $onToggleCategoryPack.invoke($pack.getDomains(), $pack.getCategory(), $pack.getKeywords(), Boolean.valueOf(!$isAllBlocked));
        }
        return Unit.INSTANCE;
    }
}
