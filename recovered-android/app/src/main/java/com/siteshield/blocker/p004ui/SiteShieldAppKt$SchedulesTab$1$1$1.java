package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.VisualTransformation;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.siteshield.blocker.data.BlockedSiteEntity;
import com.siteshield.blocker.data.ScheduleRuleEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$SchedulesTab$1$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<ScheduleRuleEntity> $editingRule$delegate;
    final /* synthetic */ MutableState<String> $endInput$delegate;
    final /* synthetic */ MutableState<String> $nameInput$delegate;
    final /* synthetic */ Function6<String, String, String, String, String, String, Unit> $onAddSchedule;
    final /* synthetic */ Function1<ScheduleRuleEntity, Unit> $onUpdateSchedule;
    final /* synthetic */ MutableIntState $scopeMode$delegate;
    final /* synthetic */ MutableState<Set<String>> $selectedCategories$delegate;
    final /* synthetic */ MutableState<Set<Integer>> $selectedDays$delegate;
    final /* synthetic */ MutableState<Set<String>> $selectedDomains$delegate;
    final /* synthetic */ MutableState<Boolean> $showForm$delegate;
    final /* synthetic */ List<BlockedSiteEntity> $sites;
    final /* synthetic */ MutableState<String> $startInput$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    SiteShieldAppKt$SchedulesTab$1$1$1(MutableState<Boolean> mutableState, MutableState<ScheduleRuleEntity> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Set<Integer>> mutableState6, MutableIntState mutableIntState, MutableState<Set<String>> mutableState7, MutableState<Set<String>> mutableState8, List<BlockedSiteEntity> list, Function1<? super ScheduleRuleEntity, Unit> function1, Function6<? super String, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function6) {
        this.$showForm$delegate = mutableState;
        this.$editingRule$delegate = mutableState2;
        this.$nameInput$delegate = mutableState3;
        this.$startInput$delegate = mutableState4;
        this.$endInput$delegate = mutableState5;
        this.$selectedDays$delegate = mutableState6;
        this.$scopeMode$delegate = mutableIntState;
        this.$selectedCategories$delegate = mutableState7;
        this.$selectedDomains$delegate = mutableState8;
        this.$sites = list;
        this.$onUpdateSchedule = function1;
        this.$onAddSchedule = function6;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
        Object value$iv;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C:SiteShieldApp.kt#5vm9p5");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1337529802, $changed, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3001)");
            }
            if (!SiteShieldAppKt.SchedulesTab$lambda$215(this.$showForm$delegate)) {
                $composer.startReplaceGroup(-1021442642);
                ComposerKt.sourceInformation($composer, "3004@153033L68,3003@152974L13,3002@152936L617");
                ButtonColors buttonColorsM1607buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1607buttonColorsro_MJ88(SiteShieldAppKt.TealSolid, Color.INSTANCE.m3996getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12);
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(14));
                Modifier modifierM831height3ABfNKs = SizeKt.m831height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1774Dp.m6419constructorimpl(46));
                $composer.startReplaceGroup(-1418421928);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                final MutableState<ScheduleRuleEntity> mutableState = this.$editingRule$delegate;
                final MutableState<String> mutableState2 = this.$nameInput$delegate;
                final MutableState<String> mutableState3 = this.$startInput$delegate;
                final MutableState<String> mutableState4 = this.$endInput$delegate;
                final MutableState<Set<Integer>> mutableState5 = this.$selectedDays$delegate;
                final MutableIntState mutableIntState = this.$scopeMode$delegate;
                final MutableState<Set<String>> mutableState6 = this.$selectedCategories$delegate;
                final MutableState<Set<String>> mutableState7 = this.$selectedDomains$delegate;
                final MutableState<Boolean> mutableState8 = this.$showForm$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$SchedulesTab$1$1$1.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableIntState, mutableState6, mutableState7, mutableState8);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.Button((Function0) value$iv, modifierM831height3ABfNKs, false, roundedCornerShapeM1083RoundedCornerShape0680j_4, buttonColorsM1607buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6804getLambda32$app_debug(), $composer, 805306422, 484);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1020350884);
                ComposerKt.sourceInformation($composer, "3017@153683L11,3020@153827L14639,3015@153591L14875");
                SurfaceKt.m2342SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(16)), SiteShieldAppKt.getCardSurface($composer, 0), 0L, 0.0f, 0.0f, BorderStrokeKt.m382BorderStrokecXLIe8U(C1774Dp.m6419constructorimpl(1), SiteShieldAppKt.Teal300), ComposableLambdaKt.rememberComposableLambda(1881855945, true, new C24042(this.$editingRule$delegate, this.$showForm$delegate, this.$nameInput$delegate, this.$startInput$delegate, this.$endInput$delegate, this.$selectedDays$delegate, this.$scopeMode$delegate, this.$selectedCategories$delegate, this.$sites, this.$selectedDomains$delegate, this.$onUpdateSchedule, this.$onAddSchedule), $composer, 54), $composer, 14155782, 56);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $editingRule$delegate, MutableState $nameInput$delegate, MutableState $startInput$delegate, MutableState $endInput$delegate, MutableState $selectedDays$delegate, MutableIntState $scopeMode$delegate, MutableState $selectedCategories$delegate, MutableState $selectedDomains$delegate, MutableState $showForm$delegate) {
        SiteShieldAppKt.SchedulesTab$openNew($editingRule$delegate, $nameInput$delegate, $startInput$delegate, $endInput$delegate, $selectedDays$delegate, $scopeMode$delegate, $selectedCategories$delegate, $selectedDomains$delegate, $showForm$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2 */
    /* JADX INFO: compiled from: SiteShieldApp.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    static final class C24042 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<ScheduleRuleEntity> $editingRule$delegate;
        final /* synthetic */ MutableState<String> $endInput$delegate;
        final /* synthetic */ MutableState<String> $nameInput$delegate;
        final /* synthetic */ Function6<String, String, String, String, String, String, Unit> $onAddSchedule;
        final /* synthetic */ Function1<ScheduleRuleEntity, Unit> $onUpdateSchedule;
        final /* synthetic */ MutableIntState $scopeMode$delegate;
        final /* synthetic */ MutableState<Set<String>> $selectedCategories$delegate;
        final /* synthetic */ MutableState<Set<Integer>> $selectedDays$delegate;
        final /* synthetic */ MutableState<Set<String>> $selectedDomains$delegate;
        final /* synthetic */ MutableState<Boolean> $showForm$delegate;
        final /* synthetic */ List<BlockedSiteEntity> $sites;
        final /* synthetic */ MutableState<String> $startInput$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C24042(MutableState<ScheduleRuleEntity> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Set<Integer>> mutableState6, MutableIntState mutableIntState, MutableState<Set<String>> mutableState7, List<BlockedSiteEntity> list, MutableState<Set<String>> mutableState8, Function1<? super ScheduleRuleEntity, Unit> function1, Function6<? super String, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function6) {
            this.$editingRule$delegate = mutableState;
            this.$showForm$delegate = mutableState2;
            this.$nameInput$delegate = mutableState3;
            this.$startInput$delegate = mutableState4;
            this.$endInput$delegate = mutableState5;
            this.$selectedDays$delegate = mutableState6;
            this.$scopeMode$delegate = mutableIntState;
            this.$selectedCategories$delegate = mutableState7;
            this.$sites = list;
            this.$selectedDomains$delegate = mutableState8;
            this.$onUpdateSchedule = function1;
            this.$onAddSchedule = function6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object value$iv;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            Function0<ComposeUiNode> function5;
            final MutableState<Set<Integer>> mutableState;
            Function0<ComposeUiNode> function6;
            Function0<ComposeUiNode> function7;
            String str;
            String str2;
            MutableIntState mutableIntState;
            MutableState<Set<String>> mutableState2;
            String str3;
            MutableState<Set<String>> mutableState3;
            MutableState<Set<String>> mutableState4;
            String str4;
            String str5;
            final MutableState<Boolean> mutableState5;
            Function0<ComposeUiNode> function8;
            Object value$iv2;
            final MutableState<Set<String>> mutableState6;
            Function0<ComposeUiNode> function9;
            Object value$iv3;
            Function0<ComposeUiNode> function10;
            Function0<ComposeUiNode> function11;
            Object value$iv4;
            final MutableState<Set<String>> mutableState7;
            final MutableIntState mutableIntState2;
            long slate50;
            long slate200;
            Object value$iv5;
            ComposerKt.sourceInformation($composer, "C3021@153849L14599:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1881855945, $changed, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3021)");
            }
            Modifier modifier$iv = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(10));
            final MutableState<ScheduleRuleEntity> mutableState8 = this.$editingRule$delegate;
            final MutableState<Boolean> mutableState9 = this.$showForm$delegate;
            final MutableState<String> mutableState10 = this.$nameInput$delegate;
            final MutableState<String> mutableState11 = this.$startInput$delegate;
            final MutableState<String> mutableState12 = this.$endInput$delegate;
            MutableState<Set<Integer>> mutableState13 = this.$selectedDays$delegate;
            MutableIntState mutableIntState3 = this.$scopeMode$delegate;
            MutableState<Set<String>> mutableState14 = this.$selectedCategories$delegate;
            List<BlockedSiteEntity> list = this.$sites;
            MutableState<Set<String>> mutableState15 = this.$selectedDomains$delegate;
            final Function1<ScheduleRuleEntity, Unit> function12 = this.$onUpdateSchedule;
            final Function6<String, String, String, String, String, String, Unit> function13 = this.$onAddSchedule;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            String str6 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            MutableState<Set<String>> mutableState16 = mutableState15;
            String str7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 153926049, "C3022@153969L857,3040@154962L18,3038@154852L478,3055@155728L1448,3080@157202L953,3100@158228L1069,3112@159322L1518,3139@161014L8,3139@160915L108,3140@161048L1181,3219@166023L2403:SiteShieldApp.kt#5vm9p5");
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            String str8 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            MutableState<Set<String>> mutableState17 = mutableState14;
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
            MutableIntState mutableIntState4 = mutableIntState3;
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            String str9 = "C101@5126L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 2124639890, "C3031@154520L8,3027@154247L311,3033@154608L20,3033@154587L213:SiteShieldApp.kt#5vm9p5");
            TextKt.m2492Text4IGK_g(SiteShieldAppKt.SchedulesTab$lambda$218(mutableState8) != null ? "Edit Custom Schedule" : "New Custom Schedule", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
            $composer.startReplaceGroup(-1594020196);
            String str10 = "CC(remember):SiteShieldApp.kt#9igjgp";
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv6 = $composer.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$2$lambda$1$lambda$0(mutableState9);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) value$iv6, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(28)), false, null, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6805getLambda33$app_debug(), $composer, 196662, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            String strSchedulesTab$lambda$221 = SiteShieldAppKt.SchedulesTab$lambda$221(mutableState10);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(1806098011);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$4$lambda$3(mutableState10, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strSchedulesTab$lambda$221, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SiteShieldAppKt.INSTANCE.m6806getLambda34$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SiteShieldAppKt.INSTANCE.m6807getLambda35$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1083RoundedCornerShape0680j_4, (TextFieldColors) null, $composer, 14156208, 12582912, 0, 6160184);
            List presets = CollectionsKt.listOf((Object[]) new Triple[]{new Triple("Morning", "08:00", "12:00"), new Triple("Work", "09:00", "17:30"), new Triple("Evening", "19:00", "22:00"), new Triple("Night", "22:30", "07:00")});
            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int $changed$iv = 54;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            int $i$f$Row = ((54 >> 3) & 14) | ((54 >> 3) & 112);
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, verticalAlignment$iv2, $composer, $i$f$Row);
            int $changed$iv$iv3 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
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
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            int i6 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i7 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2448_u24lambda_u248 = RowScopeInstance.INSTANCE;
            String str11 = "C:SiteShieldApp.kt#5vm9p5";
            ComposerKt.sourceInformationMarkerStart($composer, 2126253223, "C:SiteShieldApp.kt#5vm9p5");
            $composer.startReplaceGroup(-1593978924);
            ComposerKt.sourceInformation($composer, "*3064@156410L159,3068@156604L516,3058@155995L1125");
            List $this$forEach$iv = presets;
            Iterator it = $this$forEach$iv.iterator();
            while (true) {
                List presets2 = presets;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                Triple triple = (Triple) element$iv;
                final String label = (String) triple.component1();
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String s = (String) triple.component2();
                int $changed$iv2 = $changed$iv;
                final String e = (String) triple.component3();
                int i8 = i6;
                final boolean active = Intrinsics.areEqual(SiteShieldAppKt.SchedulesTab$lambda$224(mutableState11), s) && Intrinsics.areEqual(SiteShieldAppKt.SchedulesTab$lambda$227(mutableState12), e);
                int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                String str12 = str11;
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8));
                if (active) {
                    $composer.startReplaceGroup(1333437133);
                    ComposerKt.sourceInformation($composer, "3060@156130L6");
                    slate50 = SiteShieldAppKt.getTeal50($composer, 0);
                } else {
                    $composer.startReplaceGroup(1333437518);
                    ComposerKt.sourceInformation($composer, "3060@156142L7");
                    slate50 = SiteShieldAppKt.getSlate50($composer, 0);
                }
                $composer.endReplaceGroup();
                long j = slate50;
                String str13 = str9;
                float fM6419constructorimpl = C1774Dp.m6419constructorimpl(1);
                if (active) {
                    $composer.startReplaceGroup(1333440238);
                    ComposerKt.sourceInformation($composer, "3061@156227L7");
                    slate200 = SiteShieldAppKt.getTeal700($composer, 0);
                } else {
                    $composer.startReplaceGroup(1333440655);
                    ComposerKt.sourceInformation($composer, "3061@156240L8");
                    slate200 = SiteShieldAppKt.getSlate200($composer, 0);
                }
                $composer.endReplaceGroup();
                String str14 = str6;
                String str15 = str7;
                BorderStroke borderStrokeM382BorderStrokecXLIe8U = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl, slate200);
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceGroup(1333446246);
                ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
                boolean invalid$iv = $composer.changed(s) | $composer.changed(e);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$8$lambda$7$lambda$6$lambda$5(s, e, mutableState11, mutableState12);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv2;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierWeight$default, false, null, null, (Function0) value$iv5, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_5, j, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1749460470, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$1$3$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        long slate600;
                        ComposerKt.sourceInformation($composer2, "C3069@156642L444:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1749460470, $changed2, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3069)");
                            }
                            long sp = TextUnitKt.getSp(11);
                            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                            if (active) {
                                $composer2.startReplaceGroup(1544794573);
                                ComposerKt.sourceInformation($composer2, "3073@156894L7");
                                slate600 = SiteShieldAppKt.getTeal700($composer2, 0);
                            } else {
                                $composer2.startReplaceGroup(1544794990);
                                ComposerKt.sourceInformation($composer2, "3073@156907L8");
                                slate600 = SiteShieldAppKt.getSlate600($composer2, 0);
                            }
                            $composer2.endReplaceGroup();
                            TextKt.m2492Text4IGK_g(label, SizeKt.wrapContentWidth$default(PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1774Dp.m6419constructorimpl(8), 1, null), Alignment.INSTANCE.getCenterHorizontally(), false, 2, null), slate600, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199728, 0, 131024);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 12582912, 56);
                str6 = str14;
                $this$forEach$iv = $this$forEach$iv2;
                $changed$iv = $changed$iv2;
                presets = presets2;
                i6 = i8;
                $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
                str11 = str12;
                str9 = str13;
                str7 = str15;
            }
            String str16 = str9;
            String str17 = str7;
            String str18 = str11;
            String str19 = str6;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row2 = $changed$iv$iv4 << 6;
            int $changed$iv$iv$iv5 = ($i$f$Row2 & 896) | 6;
            String str20 = str17;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            String str21 = str16;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
            int i10 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2448_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2127665490, "C3083@157407L19,3081@157288L409,3091@157843L17,3089@157726L403:SiteShieldApp.kt#5vm9p5");
            String strSchedulesTab$lambda$224 = SiteShieldAppKt.SchedulesTab$lambda$224(mutableState11);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12));
            Modifier modifierWeight$default2 = RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-1593930629);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv7 = $composer.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$13$lambda$10$lambda$9(mutableState11, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strSchedulesTab$lambda$224, (Function1<? super String, Unit>) value$iv7, modifierWeight$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SiteShieldAppKt.INSTANCE.m6808getLambda36$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1083RoundedCornerShape0680j_6, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 6160312);
            String strSchedulesTab$lambda$227 = SiteShieldAppKt.SchedulesTab$lambda$227(mutableState12);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12));
            Modifier modifierWeight$default3 = RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-1593916679);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv8 = $composer.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$13$lambda$12$lambda$11(mutableState12, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strSchedulesTab$lambda$227, (Function1<? super String, Unit>) value$iv8, modifierWeight$default3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SiteShieldAppKt.INSTANCE.m6809getLambda37$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1083RoundedCornerShape0680j_7, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 6160312);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv4, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv5 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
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
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i12 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 2128871390, "C3105@158584L8,3105@158506L87,3106@158622L649:SiteShieldApp.kt#5vm9p5");
            TextKt.m2492Text4IGK_g("Repeat Days", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv5 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv5, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function5 = constructor6;
                $composer.createNode(function5);
            } else {
                function5 = constructor6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1610543316, "C3107@158787L7,3107@158826L45,3107@158713L159,3108@158982L7,3108@159021L39,3108@158905L156,3109@159171L7,3109@159210L30,3109@159094L147:SiteShieldApp.kt#5vm9p5");
            long sp = TextUnitKt.getSp(11);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            long teal700 = SiteShieldAppKt.getTeal700($composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer.startReplaceGroup(1333523444);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv9 = $composer.rememberedValue();
            if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState13;
                value$iv9 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$21$lambda$20$lambda$15$lambda$14(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
            } else {
                mutableState = mutableState13;
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g("Daily", ClickableKt.m388clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv9, 7, null), teal700, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131024);
            long sp2 = TextUnitKt.getSp(11);
            FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
            long teal701 = SiteShieldAppKt.getTeal700($composer, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            $composer.startReplaceGroup(1333529678);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv10 = $composer.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$21$lambda$20$lambda$17$lambda$16(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv10);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g("Weekdays", ClickableKt.m388clickableXHw0xAI$default(companion2, false, null, null, (Function0) value$iv10, 7, null), teal701, sp2, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131024);
            long sp3 = TextUnitKt.getSp(11);
            FontWeight semiBold3 = FontWeight.INSTANCE.getSemiBold();
            long teal702 = SiteShieldAppKt.getTeal700($composer, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            $composer.startReplaceGroup(1333535717);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            Object value$iv11 = $composer.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$21$lambda$20$lambda$19$lambda$18(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
            }
            $composer.endReplaceGroup();
            TextKt.m2492Text4IGK_g("Weekends", ClickableKt.m388clickableXHw0xAI$default(companion3, false, null, null, (Function0) value$iv11, 7, null), teal702, sp3, (FontStyle) null, semiBold3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131024);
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
            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_5 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(4));
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int $changed$iv3 = 54;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_5, verticalAlignment$iv6, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv7 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default3);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row3 = $changed$iv$iv7 << 6;
            int $changed$iv$iv$iv8 = ($i$f$Row3 & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function6 = constructor7;
                $composer.createNode(function6);
            } else {
                function6 = constructor7;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
            int i16 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
            int i17 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2448_u24lambda_u2425 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2129820641, str18);
            $composer.startReplaceGroup(-1593863753);
            ComposerKt.sourceInformation($composer, "*3122@160061L157,3125@160253L531,3115@159586L1198");
            Iterable $this$forEachIndexed$iv = SiteShieldAppKt.DAY_LABELS;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                final String dayLabel = (String) item$iv;
                final int idx = index$iv;
                int $changed$iv4 = $changed$iv3;
                int $changed$iv$iv$iv9 = $changed$iv$iv$iv8;
                final boolean picked = SiteShieldAppKt.SchedulesTab$lambda$230(mutableState).contains(Integer.valueOf(idx));
                int i18 = i16;
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8));
                $composer.startReplaceGroup(-1593856950);
                ComposerKt.sourceInformation($composer, "3117@159736L7");
                long slate51 = picked ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate50($composer, 0);
                $composer.endReplaceGroup();
                CompositionLocalMap localMap$iv$iv8 = localMap$iv$iv7;
                float fM6419constructorimpl2 = C1774Dp.m6419constructorimpl(1);
                $composer.startReplaceGroup(-1593853749);
                ComposerKt.sourceInformation($composer, "3118@159836L8");
                long slate201 = picked ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate200($composer, 0);
                int compositeKeyHash$iv$iv8 = compositeKeyHash$iv$iv7;
                $composer.endReplaceGroup();
                BorderStroke borderStrokeM382BorderStrokecXLIe8U2 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl2, slate201);
                Modifier modifierM831height3ABfNKs = SizeKt.m831height3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2425, Modifier.INSTANCE, 1.0f, false, 2, null), C1774Dp.m6419constructorimpl(36));
                $composer.startReplaceGroup(1333563076);
                ComposerKt.sourceInformation($composer, str10);
                boolean invalid$iv2 = $composer.changed(picked) | $composer.changed(idx);
                String str22 = str10;
                Object value$iv12 = $composer.rememberedValue();
                if (invalid$iv2 || value$iv12 == Composer.INSTANCE.getEmpty()) {
                    value$iv12 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$25$lambda$24$lambda$23$lambda$22(picked, idx, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv12);
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs, false, null, null, (Function0) value$iv12, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_8, slate51, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U2, ComposableLambdaKt.rememberComposableLambda(-1432210540, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$1$6$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3126@160291L459:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1432210540, $changed2, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3126)");
                            }
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            boolean z = picked;
                            String str23 = dayLabel;
                            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Modifier modifier$iv6 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv8 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(constructor8);
                            } else {
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3452constructorimpl($composer2);
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash8);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i19 = ($changed$iv$iv$iv10 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i20 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -86371380, "C3127@160374L338:SiteShieldApp.kt#5vm9p5");
                            long sp4 = TextUnitKt.getSp(11);
                            FontWeight semiBold4 = FontWeight.INSTANCE.getSemiBold();
                            $composer2.startReplaceGroup(689958474);
                            ComposerKt.sourceInformation($composer2, "3131@160662L8");
                            long jM3996getWhite0d7_KjU = z ? Color.INSTANCE.m3996getWhite0d7_KjU() : SiteShieldAppKt.getSlate600($composer2, 0);
                            $composer2.endReplaceGroup();
                            TextKt.m2492Text4IGK_g(str23, (Modifier) null, jM3996getWhite0d7_KjU, sp4, (FontStyle) null, semiBold4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                str10 = str22;
                $changed$iv3 = $changed$iv4;
                $changed$iv$iv$iv8 = $changed$iv$iv$iv9;
                i16 = i18;
                localMap$iv$iv7 = localMap$iv$iv8;
                compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv8;
            }
            String str23 = str10;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.m2492Text4IGK_g("Websites to Block in This Period", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_6 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int $changed$iv5 = 54;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_6, verticalAlignment$iv7, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv8 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv9 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default4);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row4 = $changed$iv$iv8 << 6;
            int $changed$iv$iv$iv10 = ($i$f$Row4 & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function7 = constructor8;
                $composer.createNode(function7);
            } else {
                function7 = constructor8;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash8);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv10 >> 6) & 14;
            int i20 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
            int i21 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2448_u24lambda_u2429 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2131522386, str18);
            $composer.startReplaceGroup(-1593807711);
            ComposerKt.sourceInformation($composer, "*3150@161817L19,3151@161871L302,3143@161342L831");
            Iterable $this$forEachIndexed$iv3 = CollectionsKt.listOf((Object[]) new String[]{"All Sites", "Categories", "Pick Sites"});
            int $i$f$forEachIndexed = 0;
            int index$iv3 = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv3) {
                int index$iv4 = index$iv3 + 1;
                if (index$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv3;
                final String text = (String) item$iv2;
                final int idx2 = index$iv3;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                int $i$f$forEachIndexed3 = SiteShieldAppKt.SchedulesTab$lambda$233(mutableIntState4);
                int $changed$iv6 = $changed$iv5;
                final boolean picked2 = $i$f$forEachIndexed3 == idx2;
                int $changed$iv$iv$iv11 = $changed$iv$iv$iv10;
                int i22 = i20;
                RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_9 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8));
                $composer.startReplaceGroup(-1593800758);
                ComposerKt.sourceInformation($composer, "3145@161492L7");
                long slate52 = picked2 ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate50($composer, 0);
                $composer.endReplaceGroup();
                CompositionLocalMap localMap$iv$iv10 = localMap$iv$iv9;
                float fM6419constructorimpl3 = C1774Dp.m6419constructorimpl(1);
                $composer.startReplaceGroup(-1593797557);
                ComposerKt.sourceInformation($composer, "3146@161592L8");
                long slate202 = picked2 ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate200($composer, 0);
                int compositeKeyHash$iv$iv10 = compositeKeyHash$iv$iv9;
                $composer.endReplaceGroup();
                BorderStroke borderStrokeM382BorderStrokecXLIe8U3 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl3, slate202);
                Modifier modifierM831height3ABfNKs2 = SizeKt.m831height3ABfNKs(RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null), C1774Dp.m6419constructorimpl(36));
                $composer.startReplaceGroup(1333619130);
                String str24 = str23;
                ComposerKt.sourceInformation($composer, str24);
                boolean invalid$iv3 = $composer.changed(idx2);
                MutableState<Set<Integer>> mutableState18 = mutableState;
                Object value$iv13 = $composer.rememberedValue();
                if (invalid$iv3 || value$iv13 == Composer.INSTANCE.getEmpty()) {
                    mutableIntState2 = mutableIntState4;
                    value$iv13 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$29$lambda$28$lambda$27$lambda$26(idx2, mutableIntState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv13);
                } else {
                    mutableIntState2 = mutableIntState4;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierM831height3ABfNKs2, false, null, null, (Function0) value$iv13, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_9, slate52, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U3, ComposableLambdaKt.rememberComposableLambda(-1381166925, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$1$7$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3152@161909L230:SiteShieldApp.kt#5vm9p5");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1381166925, $changed2, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3152)");
                            }
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            boolean z = picked2;
                            String str25 = text;
                            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Modifier modifier$iv6 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv9 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash9);
                            }
                            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                            int i23 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i24 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -84773423, "C3153@161992L109:SiteShieldApp.kt#5vm9p5");
                            long sp4 = TextUnitKt.getSp(11);
                            FontWeight semiBold4 = FontWeight.INSTANCE.getSemiBold();
                            $composer2.startReplaceGroup(690004234);
                            ComposerKt.sourceInformation($composer2, "3153@162092L8");
                            long jM3996getWhite0d7_KjU = z ? Color.INSTANCE.m3996getWhite0d7_KjU() : SiteShieldAppKt.getSlate700($composer2, 0);
                            $composer2.endReplaceGroup();
                            TextKt.m2492Text4IGK_g(str25, (Modifier) null, jM3996getWhite0d7_KjU, sp4, (FontStyle) null, semiBold4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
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
                mutableIntState4 = mutableIntState2;
                index$iv3 = index$iv4;
                $this$forEachIndexed$iv3 = $this$forEachIndexed$iv4;
                $changed$iv$iv$iv10 = $changed$iv$iv$iv11;
                mutableState = mutableState18;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $changed$iv5 = $changed$iv6;
                localMap$iv$iv9 = localMap$iv$iv10;
                compositeKeyHash$iv$iv9 = compositeKeyHash$iv$iv10;
                str23 = str24;
                i20 = i22;
            }
            MutableIntState mutableIntState5 = mutableIntState4;
            String str25 = str23;
            final MutableState<Set<Integer>> mutableState19 = mutableState;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1806333320);
            ComposerKt.sourceInformation($composer, "3160@162305L1875");
            if (SiteShieldAppKt.SchedulesTab$lambda$233(mutableIntState5) == 1) {
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv9 = (48 << 3) & 112;
                int $i$f$Layout = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
                int compositeKeyHash$iv$iv11 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv12 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function10 = constructor9;
                    $composer.createNode(function10);
                } else {
                    function10 = constructor9;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash9);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = ($changed$iv$iv$iv12 >> 6) & 14;
                int i24 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int $changed2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2132760929, str18);
                $composer.startReplaceGroup(-1593768285);
                ComposerKt.sourceInformation($composer, "*3162@162484L1632");
                Iterable $this$forEach$iv3 = CollectionsKt.chunked(SiteShieldAppKt.SCHEDULE_CATEGORIES, 3);
                int $i$f$forEach = 0;
                for (Object element$iv2 : $this$forEach$iv3) {
                    Iterable rowCats = (List) element$iv2;
                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                    int $i$f$forEach2 = $i$f$forEach;
                    int $changed$iv$iv$iv13 = $changed$iv$iv$iv12;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_7 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(6));
                    int i25 = i24;
                    int $changed3 = $changed2;
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    int $changed$iv7 = 54;
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, str8);
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getTop();
                    int $i$f$Row5 = ((54 >> 3) & 14) | ((54 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_7, verticalAlignment$iv8, $composer, $i$f$Row5);
                    int $changed$iv$iv10 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
                    int compositeKeyHash$iv$iv12 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default5);
                    Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Layout2 = $i$f$Layout;
                    int $i$f$Layout3 = $changed$iv$iv10 << 6;
                    int $changed$iv$iv$iv14 = ($i$f$Layout3 & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function11 = constructor10;
                        $composer.createNode(function11);
                    } else {
                        function11 = constructor10;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m3452constructorimpl($composer);
                    String str26 = str8;
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                        $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                        $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash10);
                    }
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i26 = ($changed$iv$iv$iv14 >> 6) & 14;
                    int i27 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer, -407840262, str21);
                    int i28 = ((54 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 649714761, str18);
                    $composer.startReplaceGroup(1544979442);
                    ComposerKt.sourceInformation($composer, "*3171@163262L199,3174@163508L528,3165@162770L1266");
                    Iterable $this$forEach$iv5 = rowCats;
                    for (Object element$iv3 : $this$forEach$iv5) {
                        Iterable $this$forEach$iv6 = $this$forEach$iv5;
                        final String cat = (String) element$iv3;
                        int $changed$iv8 = $changed$iv7;
                        final boolean picked3 = SiteShieldAppKt.SchedulesTab$lambda$236(mutableState17).contains(cat);
                        int i29 = i27;
                        int $changed$iv$iv$iv15 = $changed$iv$iv$iv14;
                        RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_10 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8));
                        $composer.startReplaceGroup(1544987336);
                        ComposerKt.sourceInformation($composer, "3167@162944L7");
                        long slate53 = picked3 ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate50($composer, 0);
                        $composer.endReplaceGroup();
                        String str27 = str21;
                        float fM6419constructorimpl4 = C1774Dp.m6419constructorimpl(1);
                        $composer.startReplaceGroup(1544990921);
                        ComposerKt.sourceInformation($composer, "3168@163056L8");
                        long slate203 = picked3 ? SiteShieldAppKt.TealSolid : SiteShieldAppKt.getSlate200($composer, 0);
                        MutableIntState mutableIntState6 = mutableIntState5;
                        $composer.endReplaceGroup();
                        BorderStroke borderStrokeM382BorderStrokecXLIe8U4 = BorderStrokeKt.m382BorderStrokecXLIe8U(fM6419constructorimpl4, slate203);
                        RowScope $this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2434 = $this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2433;
                        Modifier modifierWeight$default4 = RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer.startReplaceGroup(690042764);
                        ComposerKt.sourceInformation($composer, str25);
                        boolean invalid$iv4 = $composer.changed(picked3) | $composer.changed(cat);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            mutableState7 = mutableState17;
                            value$iv4 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.m86xa8ecd0e8(picked3, cat, mutableState7);
                                }
                            };
                            $composer.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv3;
                            mutableState7 = mutableState17;
                        }
                        $composer.endReplaceGroup();
                        SurfaceKt.m2342SurfaceT9BRK9s(ClickableKt.m388clickableXHw0xAI$default(modifierWeight$default4, false, null, null, (Function0) value$iv4, 7, null), roundedCornerShapeM1083RoundedCornerShape0680j_10, slate53, 0L, 0.0f, 0.0f, borderStrokeM382BorderStrokecXLIe8U4, ComposableLambdaKt.rememberComposableLambda(-1609695074, true, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$1$8$1$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed4) {
                                ComposerKt.sourceInformation($composer2, "C3175@163558L432:SiteShieldApp.kt#5vm9p5");
                                if (($changed4 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1609695074, $changed4, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3175)");
                                    }
                                    long sp4 = TextUnitKt.getSp(11);
                                    $composer2.startReplaceGroup(-2041358487);
                                    ComposerKt.sourceInformation($composer2, "3178@163787L8");
                                    long jM3996getWhite0d7_KjU = picked3 ? Color.INSTANCE.m3996getWhite0d7_KjU() : SiteShieldAppKt.getSlate700($composer2, 0);
                                    $composer2.endReplaceGroup();
                                    TextKt.m2492Text4IGK_g(cat, SizeKt.wrapContentWidth$default(PaddingKt.m802paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1774Dp.m6419constructorimpl(6), 1, null), Alignment.INSTANCE.getCenterHorizontally(), false, 2, null), jM3996getWhite0d7_KjU, sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3120, 0, 131056);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 12582912, 56);
                        mutableState17 = mutableState7;
                        $this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2433 = $this$invoke_u24lambda_u2448_u24lambda_u2435_u24lambda_u2434_u24lambda_u2434;
                        $this$forEach$iv5 = $this$forEach$iv6;
                        $changed$iv7 = $changed$iv8;
                        i27 = i29;
                        $changed$iv$iv$iv14 = $changed$iv$iv$iv15;
                        str21 = str27;
                        mutableIntState5 = mutableIntState6;
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $this$forEach$iv3 = $this$forEach$iv4;
                    $i$f$forEach = $i$f$forEach2;
                    i24 = i25;
                    $changed$iv$iv$iv12 = $changed$iv$iv$iv13;
                    $changed2 = $changed3;
                    $i$f$Layout = $i$f$Layout2;
                    str8 = str26;
                }
                str = str8;
                str2 = str21;
                mutableIntState = mutableIntState5;
                mutableState2 = mutableState17;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                str = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                str2 = str21;
                mutableIntState = mutableIntState5;
                mutableState2 = mutableState17;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1806396398);
            ComposerKt.sourceInformation($composer, "3193@164511L7,3189@164282L1689");
            if (SiteShieldAppKt.SchedulesTab$lambda$233(mutableIntState) == 2) {
                Modifier modifier$iv7 = PaddingKt.m800padding3ABfNKs(BackgroundKt.m355backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10))), SiteShieldAppKt.getSlate50($composer, 0), null, 2, null), C1774Dp.m6419constructorimpl(8));
                int $changed$iv9 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11 = (0 << 3) & 112;
                int $i$f$Layout4 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
                int compositeKeyHash$iv$iv13 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv13 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function8 = constructor11;
                    $composer.createNode(function8);
                } else {
                    function8 = constructor11;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.m3452constructorimpl($composer);
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv13))) {
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv13), setCompositeKeyHash11);
                }
                Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int $changed$iv10 = ($changed$iv$iv$iv16 >> 6) & 14;
                int i30 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int $changed4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2134968129, str18);
                $composer.startReplaceGroup(-1593697612);
                ComposerKt.sourceInformation($composer, "*3203@165126L187,3199@164858L1049");
                Iterable $this$forEach$iv7 = CollectionsKt.take(list, 8);
                int $i$f$forEach3 = 0;
                for (Object element$iv4 : $this$forEach$iv7) {
                    BlockedSiteEntity site = (BlockedSiteEntity) element$iv4;
                    Iterable $this$forEach$iv8 = $this$forEach$iv7;
                    int $i$f$forEach4 = $i$f$forEach3;
                    final String domainKey = site.getDomain().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(domainKey, "toLowerCase(...)");
                    final boolean checked = SiteShieldAppKt.SchedulesTab$lambda$239(mutableState16).contains(domainKey);
                    int $changed$iv11 = $changed$iv9;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    int $changed$iv12 = $changed$iv10;
                    int i31 = i30;
                    int $changed5 = $changed4;
                    int $i$f$Layout5 = $i$f$Layout4;
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(1333725186);
                    ComposerKt.sourceInformation($composer, str25);
                    boolean invalid$iv5 = $composer.changed(checked) | $composer.changed(domainKey);
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        mutableState6 = mutableState16;
                        value$iv2 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$42$lambda$41$lambda$37$lambda$36(checked, domainKey, mutableState6);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv4;
                        mutableState6 = mutableState16;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierM388clickableXHw0xAI$default = ClickableKt.m388clickableXHw0xAI$default(modifierFillMaxWidth$default6, false, null, null, (Function0) value$iv2, 7, null);
                    MutableState<Set<String>> mutableState20 = mutableState2;
                    String str28 = str;
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, str28);
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                    CompositionLocalMap localMap$iv$iv14 = localMap$iv$iv13;
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv12 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
                    int compositeKeyHash$iv$iv14 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv15 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifierM388clickableXHw0xAI$default);
                    Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    int compositeKeyHash$iv$iv15 = compositeKeyHash$iv$iv13;
                    int $changed$iv$iv$iv17 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, str20);
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function9 = constructor12;
                        $composer.createNode(function9);
                    } else {
                        function9 = constructor12;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.m3452constructorimpl($composer);
                    String str29 = str20;
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv12.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv12.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv14))) {
                        $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv14));
                        $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv14), setCompositeKeyHash12);
                    }
                    Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i32 = ($changed$iv$iv$iv17 >> 6) & 14;
                    String str30 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer, -407840262, str30);
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i33 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 652438018, "C3209@165529L187,3207@165394L364,3213@165799L70:SiteShieldApp.kt#5vm9p5");
                    $composer.startReplaceGroup(1545071073);
                    ComposerKt.sourceInformation($composer, str25);
                    boolean invalid$iv6 = $composer.changed(checked) | $composer.changed(domainKey);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function1() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.m87xc333a754(checked, domainKey, mutableState6, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv5;
                    }
                    $composer.endReplaceGroup();
                    CheckboxKt.Checkbox(checked, (Function1) value$iv3, null, false, null, null, $composer, 0, 60);
                    TextKt.m2492Text4IGK_g(site.getDomain(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 130998);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    mutableState16 = mutableState6;
                    str2 = str30;
                    $this$forEach$iv7 = $this$forEach$iv8;
                    $i$f$forEach3 = $i$f$forEach4;
                    $changed$iv9 = $changed$iv11;
                    $changed4 = $changed5;
                    $changed$iv10 = $changed$iv12;
                    i30 = i31;
                    mutableState2 = mutableState20;
                    localMap$iv$iv13 = localMap$iv$iv14;
                    compositeKeyHash$iv$iv13 = compositeKeyHash$iv$iv15;
                    str20 = str29;
                    str = str28;
                    $i$f$Layout4 = $i$f$Layout5;
                }
                str3 = str20;
                mutableState3 = mutableState2;
                mutableState4 = mutableState16;
                str4 = str;
                str5 = str2;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                str3 = str20;
                mutableState3 = mutableState2;
                mutableState4 = mutableState16;
                str4 = str;
                str5 = str2;
            }
            $composer.endReplaceGroup();
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, str4);
            Modifier modifier$iv8 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv9, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv13 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, str19);
            int compositeKeyHash$iv$iv16 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv16 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
            Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv18 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, str3);
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor13);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.m3452constructorimpl($composer);
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv13.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv16), setCompositeKeyHash13);
            }
            Updater.m3459setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i34 = ($changed$iv$iv$iv18 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str5);
            int i35 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2448_u24lambda_u2447 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2136460872, "C3220@166134L20,3220@166109L192,3247@168040L68,3224@166380L1602,3250@168270L130,3223@166330L2070:SiteShieldApp.kt#5vm9p5");
            $composer.startReplaceGroup(-1593651364);
            ComposerKt.sourceInformation($composer, str25);
            Object value$iv14 = $composer.rememberedValue();
            if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                mutableState5 = mutableState9;
                value$iv14 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$47$lambda$44$lambda$43(mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv14);
            } else {
                mutableState5 = mutableState9;
            }
            $composer.endReplaceGroup();
            ButtonKt.OutlinedButton((Function0) value$iv14, RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2447, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12)), null, null, null, null, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6810getLambda38$app_debug(), $composer, 805306374, 500);
            ButtonColors buttonColorsM1607buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1607buttonColorsro_MJ88(SiteShieldAppKt.TealSolid, Color.INSTANCE.m3996getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12);
            Modifier modifierWeight$default5 = RowScope.weight$default($this$invoke_u24lambda_u2448_u24lambda_u2447, Modifier.INSTANCE, 1.0f, false, 2, null);
            RoundedCornerShape roundedCornerShapeM1083RoundedCornerShape0680j_11 = RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(12));
            $composer.startReplaceGroup(-1593641910);
            ComposerKt.sourceInformation($composer, str25);
            boolean invalid$iv7 = $composer.changed(function12) | $composer.changed(function13);
            Object value$iv15 = $composer.rememberedValue();
            if (invalid$iv7 || value$iv15 == Composer.INSTANCE.getEmpty()) {
                final MutableState<Set<String>> mutableState21 = mutableState4;
                final MutableState<Set<String>> mutableState22 = mutableState3;
                final MutableIntState mutableIntState7 = mutableIntState;
                final MutableState<Boolean> mutableState23 = mutableState5;
                value$iv15 = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$SchedulesTab$1$1$1.C24042.invoke$lambda$48$lambda$47$lambda$46$lambda$45(function12, function13, mutableState10, mutableState19, mutableIntState7, mutableState22, mutableState21, mutableState8, mutableState11, mutableState12, mutableState23);
                    }
                };
                $composer.updateRememberedValue(value$iv15);
            }
            r14.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv15, modifierWeight$default5, false, roundedCornerShapeM1083RoundedCornerShape0680j_11, buttonColorsM1607buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-692754749, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$SchedulesTab$1$1$1$2$1$10$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer2, int $changed6) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer2, "C3251@168304L66:SiteShieldApp.kt#5vm9p5");
                    if (($changed6 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-692754749, $changed6, -1, "com.siteshield.blocker.ui.SchedulesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SiteShieldApp.kt:3251)");
                        }
                        TextKt.m2492Text4IGK_g(SiteShieldAppKt.SchedulesTab$lambda$218(mutableState8) != null ? "Save Changes" : "Save Schedule", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r7.endNode();
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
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
        public static final Unit invoke$lambda$48$lambda$2$lambda$1$lambda$0(MutableState $showForm$delegate) {
            SiteShieldAppKt.SchedulesTab$lambda$216($showForm$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$4$lambda$3(MutableState $nameInput$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $nameInput$delegate.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$8$lambda$7$lambda$6$lambda$5(String $s, String $e, MutableState $startInput$delegate, MutableState $endInput$delegate) {
            $startInput$delegate.setValue($s);
            $endInput$delegate.setValue($e);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$13$lambda$10$lambda$9(MutableState $startInput$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $startInput$delegate.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$13$lambda$12$lambda$11(MutableState $endInput$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $endInput$delegate.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$21$lambda$20$lambda$15$lambda$14(MutableState $selectedDays$delegate) {
            $selectedDays$delegate.setValue(SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 3, 4, 5, 6}));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$21$lambda$20$lambda$17$lambda$16(MutableState $selectedDays$delegate) {
            $selectedDays$delegate.setValue(SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4, 5}));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$21$lambda$20$lambda$19$lambda$18(MutableState $selectedDays$delegate) {
            $selectedDays$delegate.setValue(SetsKt.setOf((Object[]) new Integer[]{0, 6}));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$25$lambda$24$lambda$23$lambda$22(boolean $picked, int $idx, MutableState $selectedDays$delegate) {
            Set setSchedulesTab$lambda$230 = SiteShieldAppKt.SchedulesTab$lambda$230($selectedDays$delegate);
            Integer numValueOf = Integer.valueOf($idx);
            $selectedDays$delegate.setValue($picked ? SetsKt.minus((Set<? extends Integer>) setSchedulesTab$lambda$230, numValueOf) : SetsKt.plus((Set<? extends Integer>) setSchedulesTab$lambda$230, numValueOf));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$29$lambda$28$lambda$27$lambda$26(int $idx, MutableIntState $scopeMode$delegate) {
            $scopeMode$delegate.setIntValue($idx);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda$48$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30 */
        public static final Unit m86xa8ecd0e8(boolean $picked, String $cat, MutableState $selectedCategories$delegate) {
            Set setSchedulesTab$lambda$236 = SiteShieldAppKt.SchedulesTab$lambda$236($selectedCategories$delegate);
            $selectedCategories$delegate.setValue($picked ? SetsKt.minus((Set<? extends String>) setSchedulesTab$lambda$236, $cat) : SetsKt.plus((Set<? extends String>) setSchedulesTab$lambda$236, $cat));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$42$lambda$41$lambda$37$lambda$36(boolean $checked, String $domainKey, MutableState $selectedDomains$delegate) {
            Set setSchedulesTab$lambda$239 = SiteShieldAppKt.SchedulesTab$lambda$239($selectedDomains$delegate);
            $selectedDomains$delegate.setValue($checked ? SetsKt.minus((Set<? extends String>) setSchedulesTab$lambda$239, $domainKey) : SetsKt.plus((Set<? extends String>) setSchedulesTab$lambda$239, $domainKey));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda$48$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38 */
        public static final Unit m87xc333a754(boolean $checked, String $domainKey, MutableState $selectedDomains$delegate, boolean it) {
            Set setSchedulesTab$lambda$239 = SiteShieldAppKt.SchedulesTab$lambda$239($selectedDomains$delegate);
            $selectedDomains$delegate.setValue($checked ? SetsKt.minus((Set<? extends String>) setSchedulesTab$lambda$239, $domainKey) : SetsKt.plus((Set<? extends String>) setSchedulesTab$lambda$239, $domainKey));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$47$lambda$44$lambda$43(MutableState $showForm$delegate) {
            SiteShieldAppKt.SchedulesTab$lambda$216($showForm$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$48$lambda$47$lambda$46$lambda$45(Function1 $onUpdateSchedule, Function6 $onAddSchedule, MutableState $nameInput$delegate, MutableState $selectedDays$delegate, MutableIntState $scopeMode$delegate, MutableState $selectedCategories$delegate, MutableState $selectedDomains$delegate, MutableState $editingRule$delegate, MutableState $startInput$delegate, MutableState $endInput$delegate, MutableState $showForm$delegate) {
            if (!StringsKt.isBlank(SiteShieldAppKt.SchedulesTab$lambda$221($nameInput$delegate)) && !SiteShieldAppKt.SchedulesTab$lambda$230($selectedDays$delegate).isEmpty()) {
                String daysCsv = CollectionsKt.joinToString$default(CollectionsKt.sorted(SiteShieldAppKt.SchedulesTab$lambda$230($selectedDays$delegate)), ",", null, null, 0, null, null, 62, null);
                String catsCsv = SiteShieldAppKt.SchedulesTab$lambda$233($scopeMode$delegate) == 1 ? CollectionsKt.joinToString$default(SiteShieldAppKt.SchedulesTab$lambda$236($selectedCategories$delegate), ",", null, null, 0, null, null, 62, null) : "";
                String domsCsv = SiteShieldAppKt.SchedulesTab$lambda$233($scopeMode$delegate) == 2 ? CollectionsKt.joinToString$default(SiteShieldAppKt.SchedulesTab$lambda$239($selectedDomains$delegate), ",", null, null, 0, null, null, 62, null) : "";
                ScheduleRuleEntity existing = SiteShieldAppKt.SchedulesTab$lambda$218($editingRule$delegate);
                if (existing == null) {
                    $onAddSchedule.invoke(StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$221($nameInput$delegate)).toString(), StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$224($startInput$delegate)).toString(), StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$227($endInput$delegate)).toString(), daysCsv, catsCsv, domsCsv);
                } else {
                    $onUpdateSchedule.invoke(existing.copy((251 & 1) != 0 ? existing.id : 0L, (251 & 2) != 0 ? existing.name : StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$221($nameInput$delegate)).toString(), (251 & 4) != 0 ? existing.enabled : false, (251 & 8) != 0 ? existing.daysCsv : daysCsv, (251 & 16) != 0 ? existing.startTime : StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$224($startInput$delegate)).toString(), (251 & 32) != 0 ? existing.endTime : StringsKt.trim((CharSequence) SiteShieldAppKt.SchedulesTab$lambda$227($endInput$delegate)).toString(), (251 & 64) != 0 ? existing.categoriesCsv : catsCsv, (251 & 128) != 0 ? existing.customDomainsCsv : domsCsv));
                }
                SiteShieldAppKt.SchedulesTab$lambda$216($showForm$delegate, false);
            }
            return Unit.INSTANCE;
        }
    }
}
