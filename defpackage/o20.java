package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o20 {
    public static final o20 y = new o20("", "Default", "SmoothCam", 0, 0);
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public float f = 1.0f;
    public float g = 1.0f;
    public float h = 1.0f;
    public float i = 1.0f;
    public float j = 1.0f;
    public float k = 1.0f;
    public float l = 1.0f;
    public float m = 1.0f;
    public float n = 0.0f;
    public float o = 0.0f;
    public float p = 0.0f;
    public float q = 0.0f;
    public float r = 0.0f;
    public int s = -1;
    public int t = 0;
    public int u = 95;
    public Boolean v = null;
    public Boolean w = null;
    public int x = 0;

    public o20(String str, String str2, String str3, int i, int i2) {
        this.a = str == null ? "" : str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
    }

    public final String a() {
        if (!b()) {
            return "SmoothISP Pro Gen-3 Advanced";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        if (Math.abs(this.f - 1.0f) > 0.02f) {
            sb.append(String.format(Locale.US, " · Sharp %.2f×", Float.valueOf(this.f)));
        }
        if (Math.abs(this.g - 1.0f) > 0.02f) {
            sb.append(String.format(Locale.US, " · Sat %.2f×", Float.valueOf(this.g)));
        }
        if (Math.abs(this.i - 1.0f) > 0.02f) {
            sb.append(String.format(Locale.US, " · Con %.2f×", Float.valueOf(this.i)));
        }
        if (Math.abs(this.k - 1.0f) > 0.03f) {
            sb.append(String.format(Locale.US, " · Shd %.2f×", Float.valueOf(this.k)));
        }
        if (Math.abs(this.m - 1.0f) > 0.03f) {
            sb.append(String.format(Locale.US, " · NR %.2f×", Float.valueOf(this.m)));
        }
        if (Math.abs(this.r) >= 0.05f) {
            sb.append(String.format(Locale.US, " · EV %+.1f", Float.valueOf(this.r)));
        }
        if (this.t >= 3) {
            sb.append(" · HDR ");
            sb.append(this.t);
            sb.append("f");
        }
        if (this.u != 95) {
            sb.append(" · JPG ");
            sb.append(this.u);
            sb.append("%");
        }
        sb.append(" (");
        sb.append(this.e);
        sb.append("/");
        return z1.o(sb, this.d, " keys)");
    }

    public final boolean b() {
        String str = this.a;
        return (str == null || str.isEmpty()) ? false : true;
    }
}
