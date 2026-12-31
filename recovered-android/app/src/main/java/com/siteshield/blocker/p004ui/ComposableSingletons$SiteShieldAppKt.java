package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.ChevronRightKt;
import androidx.compose.material.icons.outlined.CloseKt;
import androidx.compose.material.icons.outlined.DeleteOutlineKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.outlined.FingerprintKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material.icons.outlined.ScheduleKt;
import androidx.compose.material.icons.outlined.SearchKt;
import androidx.compose.material.icons.outlined.SettingsKt;
import androidx.compose.material.icons.outlined.ShieldKt;
import androidx.compose.material.icons.outlined.VisibilityKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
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
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.siteshield.blocker.data.DefaultSeedData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
public final class ComposableSingletons$SiteShieldAppKt {
    public static final ComposableSingletons$SiteShieldAppKt INSTANCE = new ComposableSingletons$SiteShieldAppKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f305lambda1 = ComposableLambdaKt.composableLambdaInstance(-108704528, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C435@18202L58:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-108704528, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-1.<anonymous> (SiteShieldApp.kt:435)");
            }
            IconKt.m1949Iconww6aTOc(ShieldKt.getShield(Icons.Outlined.INSTANCE), "Shield", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f316lambda2 = ComposableLambdaKt.composableLambdaInstance(1680043379, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C436@18294L64:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1680043379, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-2.<anonymous> (SiteShieldApp.kt:436)");
            }
            TextKt.m2492Text4IGK_g("Shield", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f327lambda3 = ComposableLambdaKt.composableLambdaInstance(1224107545, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C442@18587L59:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1224107545, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-3.<anonymous> (SiteShieldApp.kt:442)");
            }
            IconKt.m1949Iconww6aTOc(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), "Sites", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f338lambda4 = ComposableLambdaKt.composableLambdaInstance(-2071039524, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C443@18680L63:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2071039524, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-4.<anonymous> (SiteShieldApp.kt:443)");
            }
            TextKt.m2492Text4IGK_g("Sites", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f349lambda5 = ComposableLambdaKt.composableLambdaInstance(-1868722760, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C449@18972L62:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1868722760, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-5.<anonymous> (SiteShieldApp.kt:449)");
            }
            IconKt.m1949Iconww6aTOc(ScheduleKt.getSchedule(Icons.Outlined.INSTANCE), "Schedule", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f360lambda6 = ComposableLambdaKt.composableLambdaInstance(-868902533, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C450@19068L66:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-868902533, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-6.<anonymous> (SiteShieldApp.kt:450)");
            }
            TextKt.m2492Text4IGK_g("Schedule", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f366lambda7 = ComposableLambdaKt.composableLambdaInstance(-666585769, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C456@19363L62:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-666585769, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-7.<anonymous> (SiteShieldApp.kt:456)");
            }
            IconKt.m1949Iconww6aTOc(SettingsKt.getSettings(Icons.Outlined.INSTANCE), "Settings", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-8, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f367lambda8 = ComposableLambdaKt.composableLambdaInstance(333234458, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-8$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C457@19459L66:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(333234458, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-8.<anonymous> (SiteShieldApp.kt:457)");
            }
            TextKt.m2492Text4IGK_g("Settings", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-9, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f368lambda9 = ComposableLambdaKt.composableLambdaInstance(1816213957, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-9$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C1083@51999L6,1083@51927L79:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1816213957, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-9.<anonymous> (SiteShieldApp.kt:1083)");
                }
                TextKt.m2492Text4IGK_g("End", (Modifier) null, SiteShieldAppKt.getRed600($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-10, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f306lambda10 = ComposableLambdaKt.composableLambdaInstance(-1485466380, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-10$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1312@62588L115:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1485466380, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-10.<anonymous> (SiteShieldApp.kt:1312)");
                }
                IconKt.m1949Iconww6aTOc(AddKt.getAdd(Icons.Outlined.INSTANCE), "Block Website", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), Color.INSTANCE.m3996getWhite0d7_KjU(), $composer, 3504, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-11, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f307lambda11 = ComposableLambdaKt.composableLambdaInstance(-802544989, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-11$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1586@74660L53:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-802544989, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-11.<anonymous> (SiteShieldApp.kt:1586)");
            }
            TextKt.m2492Text4IGK_g("Add domain (e.g. twitch.tv)", (Modifier) null, 0L, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-12, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f308lambda12 = ComposableLambdaKt.composableLambdaInstance(-113967206, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-12$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C1597@75254L13:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-113967206, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-12.<anonymous> (SiteShieldApp.kt:1597)");
            }
            TextKt.m2492Text4IGK_g("Block", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-13, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f309lambda13 = ComposableLambdaKt.composableLambdaInstance(-848172033, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-13$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1604@75522L51:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-848172033, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-13.<anonymous> (SiteShieldApp.kt:1604)");
            }
            TextKt.m2492Text4IGK_g("Filter listed websites...", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-14, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f310lambda14 = ComposableLambdaKt.composableLambdaInstance(2045903774, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-14$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1605@75613L87:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2045903774, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-14.<anonymous> (SiteShieldApp.kt:1605)");
            }
            IconKt.m1949Iconww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-15, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f311lambda15 = ComposableLambdaKt.composableLambdaInstance(-462706681, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-15$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1937@98575L87:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-462706681, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-15.<anonymous> (SiteShieldApp.kt:1937)");
            }
            IconKt.m1949Iconww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-16, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f312lambda16 = ComposableLambdaKt.composableLambdaInstance(1724319254, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-16$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1956@99659L31:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1724319254, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-16.<anonymous> (SiteShieldApp.kt:1956)");
            }
            TextKt.m2492Text4IGK_g("App name (e.g. Threads)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-17, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f313lambda17 = ComposableLambdaKt.composableLambdaInstance(-1096526849, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-17$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C1963@100062L31:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1096526849, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-17.<anonymous> (SiteShieldApp.kt:1963)");
            }
            TextKt.m2492Text4IGK_g("com.instagram.barcelona", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-18, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f314lambda18 = ComposableLambdaKt.composableLambdaInstance(-1611930945, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-18$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C1980@101093L23:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1611930945, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-18.<anonymous> (SiteShieldApp.kt:1980)");
            }
            TextKt.m2492Text4IGK_g("Add Android App", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-19, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f315lambda19 = ComposableLambdaKt.composableLambdaInstance(-1986941173, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-19$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2162@113317L55:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1986941173, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-19.<anonymous> (SiteShieldApp.kt:2162)");
            }
            TextKt.m2492Text4IGK_g("Keyword (e.g. shorts, casino)", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-20, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f317lambda20 = ComposableLambdaKt.composableLambdaInstance(1302798324, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-20$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C2178@114385L11:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1302798324, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-20.<anonymous> (SiteShieldApp.kt:2178)");
            }
            TextKt.m2492Text4IGK_g("Add", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-21, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f318lambda21 = ComposableLambdaKt.composableLambdaInstance(-355131632, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-21$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2200@116016L8,2200@115935L123:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-355131632, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-21.<anonymous> (SiteShieldApp.kt:2200)");
                }
                IconKt.m1949Iconww6aTOc(DeleteOutlineKt.getDeleteOutline(Icons.Outlined.INSTANCE), "Remove keyword", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), SiteShieldAppKt.getSlate500($composer, 0), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-22, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f319lambda22 = ComposableLambdaKt.composableLambdaInstance(-382881762, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-22$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C2421@127549L8,2421@127527L31:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-382881762, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-22.<anonymous> (SiteShieldApp.kt:2421)");
                }
                TextKt.m2492Text4IGK_g("Close", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-23, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f320lambda23 = ComposableLambdaKt.composableLambdaInstance(1837889498, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-23$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C2372@124885L26:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1837889498, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-23.<anonymous> (SiteShieldApp.kt:2372)");
            }
            TextKt.m2492Text4IGK_g("Done", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 3072, 122878);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-24, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f321lambda24 = ComposableLambdaKt.composableLambdaInstance(831859787, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-24$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C2391@125909L85,2392@126023L28,2393@126080L78:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(831859787, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-24.<anonymous> (SiteShieldApp.kt:2391)");
                }
                IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(14)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
                TextKt.m2492Text4IGK_g("Hard", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 3072, 122838);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-25, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f322lambda25 = ComposableLambdaKt.composableLambdaInstance(1920634516, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-25$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C2500@130876L10:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920634516, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-25.<anonymous> (SiteShieldApp.kt:2500)");
            }
            TextKt.m2492Text4IGK_g("OK", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-26, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f323lambda26 = ComposableLambdaKt.composableLambdaInstance(763567354, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-26$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C2761@142575L92,2762@142684L28,2763@142729L246:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(763567354, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-26.<anonymous> (SiteShieldApp.kt:2761)");
                }
                IconKt.m1949Iconww6aTOc(FingerprintKt.getFingerprint(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
                TextKt.m2492Text4IGK_g("Verify & Lock", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6358getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 3120, 120790);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-27, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f324lambda27 = ComposableLambdaKt.composableLambdaInstance(581125643, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-27$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C2747@142054L8,2747@142031L32:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(581125643, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-27.<anonymous> (SiteShieldApp.kt:2747)");
                }
                TextKt.m2492Text4IGK_g("Cancel", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-28, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f325lambda28 = ComposableLambdaKt.composableLambdaInstance(671087277, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-28$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C2675@138446L30:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(671087277, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-28.<anonymous> (SiteShieldApp.kt:2675)");
            }
            TextKt.m2492Text4IGK_g("Time", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-29, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f326lambda29 = ComposableLambdaKt.composableLambdaInstance(-1280489998, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-29$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C2928@150280L12:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280489998, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-29.<anonymous> (SiteShieldApp.kt:2928)");
            }
            TextKt.m2492Text4IGK_g("Done", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-30, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f328lambda30 = ComposableLambdaKt.composableLambdaInstance(-880059005, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-30$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C2917@149811L6,2917@149742L109,2918@149868L28,2919@149936L6,2919@149913L64:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-880059005, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-30.<anonymous> (SiteShieldApp.kt:2917)");
                }
                IconKt.m1949Iconww6aTOc(DeleteOutlineKt.getDeleteOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), SiteShieldAppKt.getRed600($composer, 0), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
                TextKt.m2492Text4IGK_g("Remove", (Modifier) null, SiteShieldAppKt.getRed600($composer, 0), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131034);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-31, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f329lambda31 = ComposableLambdaKt.composableLambdaInstance(1856699468, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-31$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            ComposerKt.sourceInformation($composer, "C2886@148059L1552:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1856699468, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-31.<anonymous> (SiteShieldApp.kt:2886)");
                }
                Modifier modifierM801paddingVpY3zN4 = PaddingKt.m801paddingVpY3zN4(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12), C1774Dp.m6419constructorimpl(10));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM801paddingVpY3zN4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i2 = ((438 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1220453738, "C2891@148348L1108,2910@149549L6,2910@149481L108:SiteShieldApp.kt#5vm9p5");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(10));
                Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Layout = $changed$iv$iv2 << 6;
                int $changed$iv$iv$iv2 = ($i$f$Layout & 896) | 6;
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
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1994325237, "C2900@148847L6,2896@148625L493,2905@149147L283:SiteShieldApp.kt#5vm9p5");
                Modifier modifier$iv = BackgroundKt.m355backgroundbw27NRU$default(ClipKt.clip(SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(30)), RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(8))), SiteShieldAppKt.getRed100($composer, 0), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1862136147, "C2903@149048L6,2903@148988L100:SiteShieldApp.kt#5vm9p5");
                IconKt.m1949Iconww6aTOc(LockKt.getLock(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), SiteShieldAppKt.getRed600($composer, 0), $composer, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor4;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor4;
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
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1861934275, "C2906@149276L10,2906@149188L99,2907@149393L6,2907@149320L80:SiteShieldApp.kt#5vm9p5");
                TextKt.m2492Text4IGK_g("Hard Block (Lock Timer)", (Modifier) null, SiteShieldAppKt.getRedHeading($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                TextKt.m2492Text4IGK_g("Locks rule & uninstall until time ends", (Modifier) null, SiteShieldAppKt.getRed700($composer, 0), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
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
                IconKt.m1949Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), SiteShieldAppKt.getRed600($composer, 0), $composer, 432, 0);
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
    });

    /* JADX INFO: renamed from: lambda-32, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f330lambda32 = ComposableLambdaKt.composableLambdaInstance(1508784853, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-32$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3010@153317L84,3011@153422L28,3012@153471L64:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1508784853, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-32.<anonymous> (SiteShieldApp.kt:3010)");
                }
                IconKt.m1949Iconww6aTOc(AddKt.getAdd(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
                TextKt.m2492Text4IGK_g("Create Custom Schedule", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131038);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-33, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f331lambda33 = ComposableLambdaKt.composableLambdaInstance(1746553714, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-33$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3034@154761L8,3034@154697L73:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1746553714, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-33.<anonymous> (SiteShieldApp.kt:3034)");
                }
                IconKt.m1949Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), "Close", (Modifier) null, SiteShieldAppKt.getSlate500($composer, 0), $composer, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-34, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f332lambda34 = ComposableLambdaKt.composableLambdaInstance(1131377465, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-34$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3041@155020L21:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1131377465, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-34.<anonymous> (SiteShieldApp.kt:3041)");
            }
            TextKt.m2492Text4IGK_g("Schedule Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-35, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f333lambda35 = ComposableLambdaKt.composableLambdaInstance(1370243898, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-35$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3042@155089L39:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1370243898, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-35.<anonymous> (SiteShieldApp.kt:3042)");
            }
            TextKt.m2492Text4IGK_g("e.g. Study Session, Sleep Guard", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-36, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f334lambda36 = ComposableLambdaKt.composableLambdaInstance(-624434467, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-36$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3084@157470L13:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-624434467, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-36.<anonymous> (SiteShieldApp.kt:3084)");
            }
            TextKt.m2492Text4IGK_g("Start", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-37, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f335lambda37 = ComposableLambdaKt.composableLambdaInstance(-1408506426, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-37$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3092@157904L11:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1408506426, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-37.<anonymous> (SiteShieldApp.kt:3092)");
            }
            TextKt.m2492Text4IGK_g("End", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-38, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f336lambda38 = ComposableLambdaKt.composableLambdaInstance(888450817, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-38$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3221@166257L14:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(888450817, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-38.<anonymous> (SiteShieldApp.kt:3221)");
            }
            TextKt.m2492Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-39, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f337lambda39 = ComposableLambdaKt.composableLambdaInstance(-975276887, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-39$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3335@172500L8,3335@172438L104:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975276887, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-39.<anonymous> (SiteShieldApp.kt:3335)");
                }
                IconKt.m1949Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), "Edit", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(17)), SiteShieldAppKt.getSlate500($composer, 0), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-40, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f339lambda40 = ComposableLambdaKt.composableLambdaInstance(396310816, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-40$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3338@172812L8,3338@172739L115:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(396310816, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-40.<anonymous> (SiteShieldApp.kt:3338)");
                }
                IconKt.m1949Iconww6aTOc(DeleteOutlineKt.getDeleteOutline(Icons.Outlined.INSTANCE), "Delete", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(17)), SiteShieldAppKt.getSlate500($composer, 0), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-41, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f340lambda41 = ComposableLambdaKt.composableLambdaInstance(-40070095, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-41$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3461@178725L8,3458@178544L284,3464@178857L28,3465@178954L8,3465@178914L49:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-40070095, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-41.<anonymous> (SiteShieldApp.kt:3458)");
                }
                IconKt.m1949Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), "Unlock Guide", SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(13)), SiteShieldAppKt.getAmber700($composer, 0), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(3)), $composer, 6);
                TextKt.m2492Text4IGK_g("Guide", (Modifier) null, SiteShieldAppKt.getAmber700($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-42, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f341lambda42 = ComposableLambdaKt.composableLambdaInstance(1520870607, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-42$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3481@180076L31:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1520870607, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-42.<anonymous> (SiteShieldApp.kt:3481)");
            }
            TextKt.m2492Text4IGK_g("Grant", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-43, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f342lambda43 = ComposableLambdaKt.composableLambdaInstance(1344704940, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-43$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3493@180696L84:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1344704940, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-43.<anonymous> (SiteShieldApp.kt:3493)");
            }
            TextKt.m2492Text4IGK_g("Open 3-Step Setup Wizard", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-44, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f343lambda44 = ComposableLambdaKt.composableLambdaInstance(737016597, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-44$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3576@184978L7,3576@184912L107,3577@185048L28,3578@185181L7,3578@185105L84:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(737016597, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-44.<anonymous> (SiteShieldApp.kt:3576)");
                }
                IconKt.m1949Iconww6aTOc(VisibilityKt.getVisibility(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(15)), SiteShieldAppKt.getTeal700($composer, 0), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(4)), $composer, 6);
                TextKt.m2492Text4IGK_g("Preview", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-45, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f344lambda45 = ComposableLambdaKt.composableLambdaInstance(-1738184131, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-45$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3594@185901L72:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1738184131, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-45.<anonymous> (SiteShieldApp.kt:3594)");
            }
            TextKt.m2492Text4IGK_g(DefaultSeedData.CUSTOM_BLOCK_MESSAGE, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-46, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f345lambda46 = ComposableLambdaKt.composableLambdaInstance(1802586405, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-46$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3637@188039L69:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1802586405, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-46.<anonymous> (SiteShieldApp.kt:3637)");
            }
            TextKt.m2492Text4IGK_g("Optional: Open Android Private DNS Settings", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-47, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f346lambda47 = ComposableLambdaKt.composableLambdaInstance(-1032466943, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-47$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3721@193090L8,3721@193035L64:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1032466943, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-47.<anonymous> (SiteShieldApp.kt:3721)");
                }
                TextKt.m2492Text4IGK_g("Release Device Admin (Allow Uninstall)", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-48, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f347lambda48 = ComposableLambdaKt.composableLambdaInstance(952343849, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-48$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C3777@195777L88,3778@195890L28,3779@195943L40:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(952343849, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-48.<anonymous> (SiteShieldApp.kt:3777)");
                }
                IconKt.m1949Iconww6aTOc(RefreshKt.getRefresh(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(16)), 0L, $composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m850width3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(6)), $composer, 6);
                TextKt.m2492Text4IGK_g("Reset Today's Allowance Counters", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-49, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f348lambda49 = ComposableLambdaKt.composableLambdaInstance(-24498882, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-49$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3786@196310L7,3786@196259L59:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-24498882, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-49.<anonymous> (SiteShieldApp.kt:3786)");
                }
                TextKt.m2492Text4IGK_g("Read Local-Only Privacy Disclosure", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-50, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f350lambda50 = ComposableLambdaKt.composableLambdaInstance(1515521682, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-50$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3807@197408L7,3807@197385L65:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1515521682, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-50.<anonymous> (SiteShieldApp.kt:3807)");
                }
                TextKt.m2492Text4IGK_g("Got It", (Modifier) null, SiteShieldAppKt.getTeal700($composer, 0), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131034);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-51, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f351lambda51 = ComposableLambdaKt.composableLambdaInstance(-1681217109, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-51$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3798@196689L8,3798@196613L85:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1681217109, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-51.<anonymous> (SiteShieldApp.kt:3798)");
            }
            TextKt.m2492Text4IGK_g("Local-Only Privacy Disclosure", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-52, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f352lambda52 = ComposableLambdaKt.composableLambdaInstance(-1823496950, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-52$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3802@197223L8,3800@196739L510:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1823496950, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-52.<anonymous> (SiteShieldApp.kt:3800)");
                }
                TextKt.m2492Text4IGK_g("SiteShield runs 100% locally on your device without using any VPN service. UsageStatsManager and Display Over Other Apps block listed native apps and enforce daily time limits, optional AccessibilityService blocks listed websites and keywords inside browsers, and Device Admin locks uninstall only while your Force Mode or Hard Block timer is running. Zero browsing history or personal data is ever transmitted off your phone.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-53, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f353lambda53 = ComposableLambdaKt.composableLambdaInstance(293971318, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-53$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C3890@201062L14:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293971318, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-53.<anonymous> (SiteShieldApp.kt:3890)");
            }
            TextKt.m2492Text4IGK_g("Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-54, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f354lambda54 = ComposableLambdaKt.composableLambdaInstance(-1981427097, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-54$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3881@200754L26:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1981427097, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-54.<anonymous> (SiteShieldApp.kt:3881)");
            }
            TextKt.m2492Text4IGK_g("Recovery Intention", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-55, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f355lambda55 = ComposableLambdaKt.composableLambdaInstance(-331638691, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-55$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C3931@202821L31:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331638691, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-55.<anonymous> (SiteShieldApp.kt:3931)");
            }
            TextKt.m2492Text4IGK_g("Grant", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-56, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f356lambda56 = ComposableLambdaKt.composableLambdaInstance(1598370450, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-56$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4013@206203L56:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1598370450, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-56.<anonymous> (SiteShieldApp.kt:4013)");
            }
            TextKt.m2492Text4IGK_g("1. Accessibility", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 3072, 122870);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-57, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f357lambda57 = ComposableLambdaKt.composableLambdaInstance(841422480, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-57$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C4022@206731L51:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(841422480, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-57.<anonymous> (SiteShieldApp.kt:4022)");
            }
            TextKt.m2492Text4IGK_g("2. App Info", (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 3072, 122870);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-58, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f358lambda58 = ComposableLambdaKt.composableLambdaInstance(808337657, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-58$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4029@207033L8,4029@206993L49:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(808337657, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-58.<anonymous> (SiteShieldApp.kt:4029)");
                }
                TextKt.m2492Text4IGK_g("Close", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-59, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f359lambda59 = ComposableLambdaKt.composableLambdaInstance(880434378, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-59$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3948@203205L618:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(880434378, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-59.<anonymous> (SiteShieldApp.kt:3948)");
                }
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv = (432 << 3) & 112;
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1817582859, "C3955@203508L7,3952@203373L213,3962@203783L8,3958@203603L206:SiteShieldApp.kt#5vm9p5");
                IconKt.m1949Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(20)), SiteShieldAppKt.getTeal700($composer, 0), $composer, 432, 0);
                TextKt.m2492Text4IGK_g("How to Unlock Browser Guard", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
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
    });

    /* JADX INFO: renamed from: lambda-60, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f361lambda60 = ComposableLambdaKt.composableLambdaInstance(-13500533, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-60$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3968@203923L21,3967@203864L1635:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-13500533, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-60.<anonymous> (SiteShieldApp.kt:3967)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1168845491, "C3974@204247L8,3971@204045L228,3976@204290L347,3981@204654L246,3986@204917L313,3991@205247L238:SiteShieldApp.kt#5vm9p5");
                TextKt.m2492Text4IGK_g("If Android shows 'Restricted setting' when enabling Browser Guard, follow these 4 quick steps once:", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                SiteShieldAppKt.GuideStepItem("1", "Trigger the popup once", "Tap 'Open Accessibility' below, open Downloaded apps, and tap the greyed-out SiteShield Browser Guard so the 'Restricted setting' popup appears. (Android only reveals the unlock option after this.)", $composer, 438);
                SiteShieldAppKt.GuideStepItem("2", "Open SiteShield App Info", "Tap 'Open App Info' below (or long-press the SiteShield icon on your home screen -> App info).", $composer, 438);
                SiteShieldAppKt.GuideStepItem("3", "Allow restricted settings", "Tap ⋮ (top-right) -> Allow restricted settings -> verify with fingerprint or PIN. (On Xiaomi/HyperOS/OPPO/Vivo, scroll to the bottom of App info to turn it ON.)", $composer, 438);
                SiteShieldAppKt.GuideStepItem("4", "Turn on Browser Guard", "Go back to Accessibility -> Downloaded apps -> SiteShield Browser Guard and switch it ON.", $composer, 438);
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
    });

    /* JADX INFO: renamed from: lambda-61, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f362lambda61 = ComposableLambdaKt.composableLambdaInstance(1305166536, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-61$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C4161@211747L8,4161@211708L48:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1305166536, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-61.<anonymous> (SiteShieldApp.kt:4161)");
                }
                TextKt.m2492Text4IGK_g("Skip", (Modifier) null, SiteShieldAppKt.getSlate500($composer, 0), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-62, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f363lambda62 = ComposableLambdaKt.composableLambdaInstance(1652069888, false, new Function2<Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-62$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C4219@215402L1049:SiteShieldApp.kt#5vm9p5");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1652069888, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-62.<anonymous> (SiteShieldApp.kt:4219)");
                }
                Modifier modifierM800padding3ABfNKs = PaddingKt.m800padding3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(12));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM680spacedBy0680j_4 = Arrangement.INSTANCE.m680spacedBy0680j_4(C1774Dp.m6419constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM680spacedBy0680j_4, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM800padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i2 = ((438 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 670952947, "C4224@215803L8,4224@215743L102,4225@215886L376,4229@216371L8,4229@216303L110:SiteShieldApp.kt#5vm9p5");
                IconKt.m1949Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), SiteShieldAppKt.getAmber700($composer, 0), $composer, 432, 0);
                Modifier modifier$iv = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                int $i$f$Row = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Row);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1977968807, "C4226@216071L8,4226@215971L109,4227@216211L8,4227@216125L95:SiteShieldApp.kt#5vm9p5");
                TextKt.m2492Text4IGK_g("Greyed out or 'Restricted setting'?", (Modifier) null, SiteShieldAppKt.getSlate900($composer, 0), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
                TextKt.m2492Text4IGK_g("Tap here for the 4-step Android 13–15 unlock guide.", (Modifier) null, SiteShieldAppKt.getSlate600($composer, 0), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                IconKt.m1949Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Outlined.INSTANCE), (String) null, SizeKt.m845size3ABfNKs(Modifier.INSTANCE, C1774Dp.m6419constructorimpl(18)), SiteShieldAppKt.getAmber700($composer, 0), $composer, 432, 0);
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
    });

    /* JADX INFO: renamed from: lambda-63, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f364lambda63 = ComposableLambdaKt.composableLambdaInstance(1929406702, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-63$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            ComposerKt.sourceInformation($composer, "C4264@218348L46:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1929406702, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-63.<anonymous> (SiteShieldApp.kt:4264)");
            }
            TextKt.m2492Text4IGK_g("Back", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-64, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f365lambda64 = ComposableLambdaKt.composableLambdaInstance(-39181393, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt$lambda-64$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            ComposerKt.sourceInformation($composer, "C4340@221110L71:SiteShieldApp.kt#5vm9p5");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-39181393, $changed, -1, "com.siteshield.blocker.ui.ComposableSingletons$SiteShieldAppKt.lambda-64.<anonymous> (SiteShieldApp.kt:4340)");
            }
            TextKt.m2492Text4IGK_g("Unlock with Fingerprint / PIN", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6779getLambda1$app_debug() {
        return f305lambda1;
    }

    /* JADX INFO: renamed from: getLambda-10$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6780getLambda10$app_debug() {
        return f306lambda10;
    }

    /* JADX INFO: renamed from: getLambda-11$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6781getLambda11$app_debug() {
        return f307lambda11;
    }

    /* JADX INFO: renamed from: getLambda-12$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6782getLambda12$app_debug() {
        return f308lambda12;
    }

    /* JADX INFO: renamed from: getLambda-13$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6783getLambda13$app_debug() {
        return f309lambda13;
    }

    /* JADX INFO: renamed from: getLambda-14$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6784getLambda14$app_debug() {
        return f310lambda14;
    }

    /* JADX INFO: renamed from: getLambda-15$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6785getLambda15$app_debug() {
        return f311lambda15;
    }

    /* JADX INFO: renamed from: getLambda-16$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6786getLambda16$app_debug() {
        return f312lambda16;
    }

    /* JADX INFO: renamed from: getLambda-17$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6787getLambda17$app_debug() {
        return f313lambda17;
    }

    /* JADX INFO: renamed from: getLambda-18$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6788getLambda18$app_debug() {
        return f314lambda18;
    }

    /* JADX INFO: renamed from: getLambda-19$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6789getLambda19$app_debug() {
        return f315lambda19;
    }

    /* JADX INFO: renamed from: getLambda-2$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6790getLambda2$app_debug() {
        return f316lambda2;
    }

    /* JADX INFO: renamed from: getLambda-20$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6791getLambda20$app_debug() {
        return f317lambda20;
    }

    /* JADX INFO: renamed from: getLambda-21$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6792getLambda21$app_debug() {
        return f318lambda21;
    }

    /* JADX INFO: renamed from: getLambda-22$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6793getLambda22$app_debug() {
        return f319lambda22;
    }

    /* JADX INFO: renamed from: getLambda-23$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6794getLambda23$app_debug() {
        return f320lambda23;
    }

    /* JADX INFO: renamed from: getLambda-24$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6795getLambda24$app_debug() {
        return f321lambda24;
    }

    /* JADX INFO: renamed from: getLambda-25$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6796getLambda25$app_debug() {
        return f322lambda25;
    }

    /* JADX INFO: renamed from: getLambda-26$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6797getLambda26$app_debug() {
        return f323lambda26;
    }

    /* JADX INFO: renamed from: getLambda-27$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6798getLambda27$app_debug() {
        return f324lambda27;
    }

    /* JADX INFO: renamed from: getLambda-28$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6799getLambda28$app_debug() {
        return f325lambda28;
    }

    /* JADX INFO: renamed from: getLambda-29$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6800getLambda29$app_debug() {
        return f326lambda29;
    }

    /* JADX INFO: renamed from: getLambda-3$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6801getLambda3$app_debug() {
        return f327lambda3;
    }

    /* JADX INFO: renamed from: getLambda-30$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6802getLambda30$app_debug() {
        return f328lambda30;
    }

    /* JADX INFO: renamed from: getLambda-31$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6803getLambda31$app_debug() {
        return f329lambda31;
    }

    /* JADX INFO: renamed from: getLambda-32$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6804getLambda32$app_debug() {
        return f330lambda32;
    }

    /* JADX INFO: renamed from: getLambda-33$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6805getLambda33$app_debug() {
        return f331lambda33;
    }

    /* JADX INFO: renamed from: getLambda-34$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6806getLambda34$app_debug() {
        return f332lambda34;
    }

    /* JADX INFO: renamed from: getLambda-35$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6807getLambda35$app_debug() {
        return f333lambda35;
    }

    /* JADX INFO: renamed from: getLambda-36$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6808getLambda36$app_debug() {
        return f334lambda36;
    }

    /* JADX INFO: renamed from: getLambda-37$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6809getLambda37$app_debug() {
        return f335lambda37;
    }

    /* JADX INFO: renamed from: getLambda-38$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6810getLambda38$app_debug() {
        return f336lambda38;
    }

    /* JADX INFO: renamed from: getLambda-39$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6811getLambda39$app_debug() {
        return f337lambda39;
    }

    /* JADX INFO: renamed from: getLambda-4$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6812getLambda4$app_debug() {
        return f338lambda4;
    }

    /* JADX INFO: renamed from: getLambda-40$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6813getLambda40$app_debug() {
        return f339lambda40;
    }

    /* JADX INFO: renamed from: getLambda-41$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6814getLambda41$app_debug() {
        return f340lambda41;
    }

    /* JADX INFO: renamed from: getLambda-42$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6815getLambda42$app_debug() {
        return f341lambda42;
    }

    /* JADX INFO: renamed from: getLambda-43$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6816getLambda43$app_debug() {
        return f342lambda43;
    }

    /* JADX INFO: renamed from: getLambda-44$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6817getLambda44$app_debug() {
        return f343lambda44;
    }

    /* JADX INFO: renamed from: getLambda-45$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6818getLambda45$app_debug() {
        return f344lambda45;
    }

    /* JADX INFO: renamed from: getLambda-46$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6819getLambda46$app_debug() {
        return f345lambda46;
    }

    /* JADX INFO: renamed from: getLambda-47$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6820getLambda47$app_debug() {
        return f346lambda47;
    }

    /* JADX INFO: renamed from: getLambda-48$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6821getLambda48$app_debug() {
        return f347lambda48;
    }

    /* JADX INFO: renamed from: getLambda-49$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6822getLambda49$app_debug() {
        return f348lambda49;
    }

    /* JADX INFO: renamed from: getLambda-5$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6823getLambda5$app_debug() {
        return f349lambda5;
    }

    /* JADX INFO: renamed from: getLambda-50$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6824getLambda50$app_debug() {
        return f350lambda50;
    }

    /* JADX INFO: renamed from: getLambda-51$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6825getLambda51$app_debug() {
        return f351lambda51;
    }

    /* JADX INFO: renamed from: getLambda-52$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6826getLambda52$app_debug() {
        return f352lambda52;
    }

    /* JADX INFO: renamed from: getLambda-53$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6827getLambda53$app_debug() {
        return f353lambda53;
    }

    /* JADX INFO: renamed from: getLambda-54$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6828getLambda54$app_debug() {
        return f354lambda54;
    }

    /* JADX INFO: renamed from: getLambda-55$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6829getLambda55$app_debug() {
        return f355lambda55;
    }

    /* JADX INFO: renamed from: getLambda-56$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6830getLambda56$app_debug() {
        return f356lambda56;
    }

    /* JADX INFO: renamed from: getLambda-57$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6831getLambda57$app_debug() {
        return f357lambda57;
    }

    /* JADX INFO: renamed from: getLambda-58$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6832getLambda58$app_debug() {
        return f358lambda58;
    }

    /* JADX INFO: renamed from: getLambda-59$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6833getLambda59$app_debug() {
        return f359lambda59;
    }

    /* JADX INFO: renamed from: getLambda-6$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6834getLambda6$app_debug() {
        return f360lambda6;
    }

    /* JADX INFO: renamed from: getLambda-60$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6835getLambda60$app_debug() {
        return f361lambda60;
    }

    /* JADX INFO: renamed from: getLambda-61$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6836getLambda61$app_debug() {
        return f362lambda61;
    }

    /* JADX INFO: renamed from: getLambda-62$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6837getLambda62$app_debug() {
        return f363lambda62;
    }

    /* JADX INFO: renamed from: getLambda-63$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6838getLambda63$app_debug() {
        return f364lambda63;
    }

    /* JADX INFO: renamed from: getLambda-64$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6839getLambda64$app_debug() {
        return f365lambda64;
    }

    /* JADX INFO: renamed from: getLambda-7$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6840getLambda7$app_debug() {
        return f366lambda7;
    }

    /* JADX INFO: renamed from: getLambda-8$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6841getLambda8$app_debug() {
        return f367lambda8;
    }

    /* JADX INFO: renamed from: getLambda-9$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6842getLambda9$app_debug() {
        return f368lambda9;
    }
}
