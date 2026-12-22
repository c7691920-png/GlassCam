package defpackage;

import androidx.compose.material3.b;

/* JADX INFO: loaded from: classes.dex */
public final class c51 {
    public final int a;
    public cx b;
    public final hg c;
    public final nr0 d;
    public ex e;
    public final float[] f;
    public final or0 g;
    public boolean h;
    public final nr0 i;
    public final nr0 j;
    public final qr0 k;
    public final b l;
    public final nr0 m;
    public final nr0 n;
    public final b51 o;
    public final qm0 p;

    public c51(float f, int i, cx cxVar, hg hgVar) {
        float[] fArr;
        this.a = i;
        this.b = cxVar;
        this.c = hgVar;
        this.d = en0.t(f);
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.f = fArr;
        this.g = go0.k(0);
        this.i = en0.t(0.0f);
        this.j = en0.t(0.0f);
        this.k = wk0.E(Boolean.FALSE, d2.M);
        this.l = new b(19, this);
        hg hgVar2 = this.c;
        float f2 = hgVar2.a;
        float f3 = hgVar2.b - f2;
        this.m = en0.t(hm.S(0.0f, 0.0f, vn0.m(f3 == 0.0f ? 0.0f : (f - f2) / f3, 0.0f, 1.0f)));
        this.n = en0.t(0.0f);
        this.o = new b51(this);
        this.p = new qm0();
    }

    public final void a(float f) {
        float fG = this.g.g();
        nr0 nr0Var = this.j;
        float f2 = 2;
        float fMax = Math.max(fG - (nr0Var.g() / f2), 0.0f);
        float fMin = Math.min(nr0Var.g() / f2, fMax);
        nr0 nr0Var2 = this.m;
        float fG2 = nr0Var2.g() + f;
        nr0 nr0Var3 = this.n;
        nr0Var2.h(nr0Var3.g() + fG2);
        nr0Var3.h(0.0f);
        float fE = b.e(nr0Var2.g(), fMin, fMax, this.f);
        hg hgVar = this.c;
        float f3 = fMax - fMin;
        float fS = hm.S(hgVar.a, hgVar.b, vn0.m(f3 == 0.0f ? 0.0f : (fE - fMin) / f3, 0.0f, 1.0f));
        if (fS == this.d.g()) {
            return;
        }
        ex exVar = this.e;
        if (exVar != null) {
            exVar.g(Float.valueOf(fS));
        } else {
            c(fS);
        }
    }

    public final float b() {
        hg hgVar = this.c;
        float f = hgVar.a;
        float fG = this.d.g();
        float f2 = hgVar.a;
        float f3 = hgVar.b;
        float fM = vn0.m(fG, f2, f3);
        float f4 = f3 - f;
        return vn0.m(f4 == 0.0f ? 0.0f : (fM - f) / f4, 0.0f, 1.0f);
    }

    public final void c(float f) {
        hg hgVar = this.c;
        float f2 = hgVar.a;
        float f3 = hgVar.b;
        this.d.h(b.e(vn0.m(f, f2, f3), hgVar.a, f3, this.f));
    }
}
