package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class jk0 {
    public static jk0 h;
    public final LayoutDirection a;
    public final vb1 b;
    public final sn c;
    public final fw d;
    public final vb1 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public jk0(LayoutDirection layoutDirection, vb1 vb1Var, sn snVar, fw fwVar) {
        this.a = layoutDirection;
        this.b = vb1Var;
        this.c = snVar;
        this.d = fwVar;
        this.e = k2.x(vb1Var, layoutDirection);
    }

    public final long a(long j, int i) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = kk0.a;
            long jB = hm.b(0, 0, 15);
            sn snVar = this.c;
            float fB = en0.a(str, this.e, jB, snVar, this.d, 1).b();
            float fB2 = en0.a(kk0.b, this.e, hm.b(0, 0, 15), snVar, this.d, 2).b() - fB;
            this.g = fB;
            this.f = fB2;
            f2 = fB2;
            f = fB;
        }
        if (i != 1) {
            int iD = z1.d(f2, i - 1, f);
            i2 = iD >= 0 ? iD : 0;
            int iG = rk.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = rk.i(j);
        }
        return hm.a(rk.j(j), rk.h(j), i2, rk.g(j));
    }
}
