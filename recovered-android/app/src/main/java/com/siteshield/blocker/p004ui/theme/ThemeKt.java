package com.siteshield.blocker.p004ui.theme;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m89d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m90d2 = {"SiteShieldLightColors", "Landroidx/compose/material3/ColorScheme;", "SiteShieldDarkColors", "SiteShieldTheme", "", "darkTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_debug"}, m91k = 2, m92mv = {2, 0, 0}, m94xi = 48)
public final class ThemeKt {
    private static final ColorScheme SiteShieldLightColors = ColorSchemeKt.m1734lightColorSchemeCXl9yA$default(ColorKt.Color(4279203438L), ColorKt.Color(4294967295L), ColorKt.Color(4291623921L), ColorKt.Color(4279455306L), 0, ColorKt.Color(4281549141L), ColorKt.Color(4294967295L), 0, 0, 0, 0, 0, 0, ColorKt.Color(4294112503L), ColorKt.Color(4279179050L), ColorKt.Color(4294967295L), ColorKt.Color(4279179050L), ColorKt.Color(4293455346L), ColorKt.Color(4282865001L), 0, 0, 0, ColorKt.Color(4292617766L), ColorKt.Color(4294967295L), 0, 0, ColorKt.Color(4293060848L), 0, 0, 0, 0, 0, 0, 0, 0, 0, -80207984, 15, null);
    private static final ColorScheme SiteShieldDarkColors = ColorSchemeKt.m1730darkColorSchemeCXl9yA$default(ColorKt.Color(4281193663L), ColorKt.Color(4278464302L), ColorKt.Color(4279328345L), ColorKt.Color(4291623921L), 0, ColorKt.Color(4287931320L), ColorKt.Color(4279179050L), 0, 0, 0, 0, 0, 0, ColorKt.Color(4278915356L), ColorKt.Color(4294047225L), ColorKt.Color(4279442475L), ColorKt.Color(4294047225L), ColorKt.Color(4280166715L), ColorKt.Color(4287931320L), 0, 0, 0, ColorKt.Color(4294472049L), ColorKt.Color(4282714634L), 0, 0, ColorKt.Color(4280693576L), 0, 0, 0, 0, 0, 0, 0, 0, 0, -80207984, 15, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SiteShieldTheme$lambda$0(boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        SiteShieldTheme(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SiteShieldTheme(final boolean darkTheme, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1443638633);
        ComposerKt.sourceInformation($composer2, "C(SiteShieldTheme)P(1)50@1660L132:Theme.kt#2fhtjg");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ((i & 1) == 0 && $composer2.changed(darkTheme)) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "47@1593L21");
            if (($changed & 1) != 0 && !$composer2.getDefaultsInvalid()) {
                $composer2.skipToGroupEnd();
                if ((i & 1) != 0) {
                    $dirty &= -15;
                }
            } else if ((i & 1) != 0) {
                darkTheme = DarkThemeKt.isSystemInDarkTheme($composer2, 0);
                $dirty &= -15;
            }
            int $dirty2 = $dirty;
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1443638633, $dirty2, -1, "com.siteshield.blocker.ui.theme.SiteShieldTheme (Theme.kt:49)");
            }
            MaterialThemeKt.MaterialTheme(darkTheme ? SiteShieldDarkColors : SiteShieldLightColors, null, null, content, $composer2, ($dirty2 << 6) & 7168, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.siteshield.blocker.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.SiteShieldTheme$lambda$0(darkTheme, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
