package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class nk extends ok {
    public final lx0 e;
    public final lx0 f;
    public final float[] g;

    public nk(lx0 lx0Var, lx0 lx0Var2, int i) {
        float[] fArrT;
        super(lx0Var2, lx0Var, lx0Var2, null);
        this.e = lx0Var;
        this.f = lx0Var2;
        yg1 yg1Var = lx0Var2.d;
        yg1 yg1Var2 = lx0Var.d;
        boolean zU = hm.u(yg1Var2, yg1Var);
        float[] fArrT2 = lx0Var.i;
        float[] fArrR = lx0Var2.j;
        if (zU) {
            fArrT = hm.T(fArrR, fArrT2);
        } else {
            float[] fArrA = yg1Var2.a();
            yg1 yg1Var3 = lx0Var2.d;
            float[] fArrA2 = yg1Var3.a();
            yg1 yg1Var4 = hm.j;
            boolean zU2 = hm.u(yg1Var2, yg1Var4);
            float[] fArr = hm.m;
            float[] fArr2 = v1.c.b;
            if (!zU2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                g60.u(fArrCopyOf, "copyOf(this, size)");
                fArrT2 = hm.T(hm.t(fArr2, fArrA, fArrCopyOf), fArrT2);
            }
            if (!hm.u(yg1Var3, yg1Var4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                g60.u(fArrCopyOf2, "copyOf(this, size)");
                fArrR = hm.R(hm.T(hm.t(fArr2, fArrA2, fArrCopyOf2), lx0Var2.i));
            }
            fArrT = hm.T(fArrR, i == 3 ? hm.U(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrT2) : fArrT2);
        }
        this.g = fArrT;
    }

    @Override // defpackage.ok
    public final long a(long j) {
        float fH = sg.h(j);
        float fG = sg.g(j);
        float fE = sg.e(j);
        float fD = sg.d(j);
        hx0 hx0Var = this.e.p;
        float fB = (float) hx0Var.b(fH);
        float fB2 = (float) hx0Var.b(fG);
        float fB3 = (float) hx0Var.b(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fB3) + (fArr[3] * fB2) + (fArr[0] * fB);
        float f2 = (fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB);
        float f3 = (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
        lx0 lx0Var = this.f;
        float fB4 = (float) lx0Var.m.b(f);
        double d = f2;
        hx0 hx0Var2 = lx0Var.m;
        return wi0.c(fB4, (float) hx0Var2.b(d), (float) hx0Var2.b(f3), fD, lx0Var);
    }
}
