package defpackage;

import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class vg1 {
    public final LiquidGlass$GlassMode a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final String k;
    public final String l;
    public final int m;
    public final int n;
    public final int o;
    public final String p;

    public vg1(LiquidGlass$GlassMode liquidGlass$GlassMode, int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, int i6, String str4, String str5, int i7, int i8, int i9, String str6) {
        int i10 = i6;
        this.a = liquidGlass$GlassMode;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = str != null ? str : "";
        this.h = str2 != null ? str2 : "";
        this.i = str3 != null ? str3 : "";
        this.j = (i10 < 0 || i10 > 15) ? 0 : i10;
        this.k = str4 != null ? str4 : "";
        this.l = str5 != null ? str5 : "";
        this.m = Math.max(60, Math.min(160, i7));
        this.n = Math.max(50, Math.min(100, i8));
        this.o = Math.max(0, Math.min(100, i9));
        this.p = (str6 == null || str6.trim().isEmpty()) ? "Indonesia" : str6.trim();
    }

    public final boolean a() {
        SimpleDateFormat simpleDateFormat = wg1.a;
        int i = this.j;
        return (i == 0 || i == 15 || i == 5 || i == 6 || i == 7 || i == 8) ? false : true;
    }
}
