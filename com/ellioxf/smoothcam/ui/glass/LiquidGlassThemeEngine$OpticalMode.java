package com.ellioxf.smoothcam.ui.glass;

import defpackage.es;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlassThemeEngine$OpticalMode {
    public static final LiquidGlassThemeEngine$OpticalMode d;
    public static final LiquidGlassThemeEngine$OpticalMode e;
    public static final /* synthetic */ LiquidGlassThemeEngine$OpticalMode[] f;
    public static final /* synthetic */ es g;

    static {
        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = new LiquidGlassThemeEngine$OpticalMode("LIQUID_GLASS", 0);
        d = liquidGlassThemeEngine$OpticalMode;
        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = new LiquidGlassThemeEngine$OpticalMode("BLUR_ONLY", 1);
        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode3 = new LiquidGlassThemeEngine$OpticalMode("OFF", 2);
        e = liquidGlassThemeEngine$OpticalMode3;
        LiquidGlassThemeEngine$OpticalMode[] liquidGlassThemeEngine$OpticalModeArr = {liquidGlassThemeEngine$OpticalMode, liquidGlassThemeEngine$OpticalMode2, liquidGlassThemeEngine$OpticalMode3};
        f = liquidGlassThemeEngine$OpticalModeArr;
        g = new es(liquidGlassThemeEngine$OpticalModeArr);
    }

    public static LiquidGlassThemeEngine$OpticalMode valueOf(String str) {
        return (LiquidGlassThemeEngine$OpticalMode) Enum.valueOf(LiquidGlassThemeEngine$OpticalMode.class, str);
    }

    public static LiquidGlassThemeEngine$OpticalMode[] values() {
        return (LiquidGlassThemeEngine$OpticalMode[]) f.clone();
    }
}
