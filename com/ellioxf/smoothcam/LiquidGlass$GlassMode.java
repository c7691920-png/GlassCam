package com.ellioxf.smoothcam;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$GlassMode {
    public static final LiquidGlass$GlassMode d;
    public static final LiquidGlass$GlassMode e;
    public static final LiquidGlass$GlassMode f;
    public static final /* synthetic */ LiquidGlass$GlassMode[] g;

    static {
        LiquidGlass$GlassMode liquidGlass$GlassMode = new LiquidGlass$GlassMode("LIQUID_GLASS", 0);
        d = liquidGlass$GlassMode;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = new LiquidGlass$GlassMode("BLUR_ONLY", 1);
        e = liquidGlass$GlassMode2;
        LiquidGlass$GlassMode liquidGlass$GlassMode3 = new LiquidGlass$GlassMode("OFF", 2);
        f = liquidGlass$GlassMode3;
        g = new LiquidGlass$GlassMode[]{liquidGlass$GlassMode, liquidGlass$GlassMode2, liquidGlass$GlassMode3};
    }

    public static LiquidGlass$GlassMode valueOf(String str) {
        return (LiquidGlass$GlassMode) Enum.valueOf(LiquidGlass$GlassMode.class, str);
    }

    public static LiquidGlass$GlassMode[] values() {
        return (LiquidGlass$GlassMode[]) g.clone();
    }
}
