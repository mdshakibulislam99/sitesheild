package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.SmartphoneKt;
import androidx.compose.material.icons.outlined.TagKt;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.Updater;
import com.siteshield.blocker.data.BlockedAppEntity;
import com.siteshield.blocker.data.BlockedKeywordEntity;
import com.siteshield.blocker.data.BlockedSiteEntity;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$BlocklistTab$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ List<BlockedAppEntity> $apps;
    final /* synthetic */ List<BlockedKeywordEntity> $keywords;
    final /* synthetic */ List<BlockedSiteEntity> $sites;
    final /* synthetic */ MutableIntState $subTab$delegate;

    SiteShieldAppKt$BlocklistTab$1$1(List<BlockedSiteEntity> list, List<BlockedAppEntity> list2, List<BlockedKeywordEntity> list3, MutableIntState mutableIntState) {
        this.$sites = list;
        this.$apps = list2;
        this.$keywords = list3;
        this.$subTab$delegate = mutableIntState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        int count$iv;
        int i;
        Object value$iv;
        int i2;
        Object value$iv2;
        ComposerKt.sourceInformation($composer, "C1550@73132L1126:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(399308521, $changed, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous> (SiteShieldApp.kt:1550)");
        }
        Modifier modifier$iv = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4));
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(4));
        Iterable iterable = this.$sites;
        Iterable iterable2 = this.$apps;
        Iterable iterable3 = this.$keywords;
        final MutableIntState mutableIntState = this.$subTab$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
        int $changed$iv$iv = (54 << 3) & 112;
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
        int i3 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        int i4 = ((54 >> 6) & 112) | 6;
        RowScope $this$invoke_u24lambda_u249 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, -1178603684, "C1556@73480L14,1551@73241L323,1564@73820L14,1559@73581L323,1572@74160L14,1567@73921L323:SiteShieldApp.kt#5vm9p5");
        boolean z = SiteShieldAppKt.BlocklistTab$lambda$76(mutableIntState) == 0;
        Iterable $this$count$iv = iterable;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                BlockedSiteEntity it = (BlockedSiteEntity) element$iv;
                if (it.getEnabled() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
        $composer.startReplaceGroup(793271178);
        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
        Object value$iv3 = $composer.rememberedValue();
        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SiteShieldAppKt$BlocklistTab$1$1.invoke$lambda$9$lambda$2$lambda$1(mutableIntState);
                }
            };
            $composer.updateRememberedValue(value$iv3);
        }
        $composer.endReplaceGroup();
        SiteShieldAppKt.SegmentedTabButton(z, "Sites", count$iv, language, (Function0) value$iv3, RowScope.weight$default($this$invoke_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 24624, 0);
        boolean z2 = SiteShieldAppKt.BlocklistTab$lambda$76(mutableIntState) == 1;
        Iterable $this$count$iv2 = iterable2;
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            i = 0;
        } else {
            int count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                BlockedAppEntity it2 = (BlockedAppEntity) element$iv2;
                if (it2.getEnabled() && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv2;
        }
        ImageVector smartphone = SmartphoneKt.getSmartphone(Icons.Outlined.INSTANCE);
        $composer.startReplaceGroup(793282058);
        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SiteShieldAppKt$BlocklistTab$1$1.invoke$lambda$9$lambda$5$lambda$4(mutableIntState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        SiteShieldAppKt.SegmentedTabButton(z2, "Apps", i, smartphone, (Function0) value$iv, RowScope.weight$default($this$invoke_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 24624, 0);
        boolean z3 = SiteShieldAppKt.BlocklistTab$lambda$76(mutableIntState) == 2;
        Iterable $this$count$iv3 = iterable3;
        if (($this$count$iv3 instanceof Collection) && ((Collection) $this$count$iv3).isEmpty()) {
            i2 = 0;
        } else {
            int count$iv3 = 0;
            for (Object element$iv3 : $this$count$iv3) {
                BlockedKeywordEntity it3 = (BlockedKeywordEntity) element$iv3;
                if (it3.getEnabled() && (count$iv3 = count$iv3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i2 = count$iv3;
        }
        ImageVector tag = TagKt.getTag(Icons.Outlined.INSTANCE);
        $composer.startReplaceGroup(793292938);
        ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SiteShieldAppKt$BlocklistTab$1$1.invoke$lambda$9$lambda$8$lambda$7(mutableIntState);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        $composer.endReplaceGroup();
        SiteShieldAppKt.SegmentedTabButton(z3, "Filters", i2, tag, (Function0) value$iv2, RowScope.weight$default($this$invoke_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 24624, 0);
        ComposerKt.sourceInformationMarkerEnd($composer);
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
    public static final Unit invoke$lambda$9$lambda$2$lambda$1(MutableIntState $subTab$delegate) {
        $subTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$5$lambda$4(MutableIntState $subTab$delegate) {
        $subTab$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7(MutableIntState $subTab$delegate) {
        $subTab$delegate.setIntValue(2);
        return Unit.INSTANCE;
    }
}
