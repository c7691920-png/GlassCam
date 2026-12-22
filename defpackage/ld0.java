package defpackage;

import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;

/* JADX INFO: loaded from: classes.dex */
public final class ld0 {
    public final LiquidGlassThemeEngine$OpticalMode a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;

    public ld0(LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode, int i, int i2, int i3, float f, float f2, int i4, boolean z, boolean z2) {
        g60.v(liquidGlassThemeEngine$OpticalMode, "mode");
        this.a = liquidGlassThemeEngine$OpticalMode;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
        this.f = f2;
        this.g = i4;
        this.h = z;
        this.i = z2;
    }

    public static ld0 a(ld0 ld0Var, LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode, int i, int i2, int i3, float f, int i4, boolean z, boolean z2, int i5) {
        LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = (i5 & 1) != 0 ? ld0Var.a : liquidGlassThemeEngine$OpticalMode;
        int i6 = (i5 & 2) != 0 ? ld0Var.b : i;
        int i7 = (i5 & 4) != 0 ? ld0Var.c : i2;
        int i8 = (i5 & 8) != 0 ? ld0Var.d : i3;
        float f2 = (i5 & 16) != 0 ? ld0Var.e : f;
        float f3 = ld0Var.f;
        int i9 = (i5 & 64) != 0 ? ld0Var.g : i4;
        boolean z3 = (i5 & 128) != 0 ? ld0Var.h : z;
        boolean z4 = (i5 & 256) != 0 ? ld0Var.i : z2;
        ld0Var.getClass();
        g60.v(liquidGlassThemeEngine$OpticalMode2, "mode");
        return new ld0(liquidGlassThemeEngine$OpticalMode2, i6, i7, i8, f2, f3, i9, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld0)) {
            return false;
        }
        ld0 ld0Var = (ld0) obj;
        return this.a == ld0Var.a && this.b == ld0Var.b && this.c == ld0Var.c && this.d == ld0Var.d && Float.compare(this.e, ld0Var.e) == 0 && Float.compare(this.f, ld0Var.f) == 0 && this.g == ld0Var.g && this.h == ld0Var.h && this.i == ld0Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + r71.b(r71.a(this.g, z1.g(this.f, z1.g(this.e, r71.a(this.d, r71.a(this.c, r71.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.h);
    }

    public final String toString() {
        return "GlassThemeState(mode=" + this.a + ", quality=" + this.b + ", blurStrength=" + this.c + ", refractionStrength=" + this.d + ", uiScale=" + this.e + ", animScale=" + this.f + ", bouncinessPct=" + this.g + ", lightTheme=" + this.h + ", agslBroken=" + this.i + ")";
    }

    public /* synthetic */ ld0() {
        this(LiquidGlassThemeEngine$OpticalMode.d, 50, 55, 55, 1.0f, 0.96f, 52, false, false);
    }
}
