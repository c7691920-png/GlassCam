package defpackage;

import androidx.compose.foundation.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class xi0 {
    static {
        new gb0(ck.y);
    }

    public static final void a(wg wgVar, w31 w31Var, zd1 zd1Var, ri riVar, sj sjVar, int i) {
        int i2;
        w31 w31Var2;
        sjVar.V(-2127166334);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(wgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.f(zd1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= sjVar.h(riVar) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && sjVar.B()) {
            sjVar.P();
            w31Var2 = w31Var;
        } else {
            sjVar.R();
            if ((i & 1) == 0 || sjVar.z()) {
                w31Var2 = (w31) sjVar.k(x31.a);
            } else {
                sjVar.P();
                w31Var2 = w31Var;
            }
            sjVar.q();
            w40 w40VarA = zx0.a(0.0f, sjVar, 0, 7);
            long j = wgVar.a;
            boolean zE = sjVar.e(j);
            Object objK = sjVar.K();
            if (zE || objK == nj.a) {
                objK = new pb1(j, sg.b(0.4f, j));
                sjVar.d0(objK);
            }
            vi1.c(new dv0[]{xg.a.a(wgVar), e.a.a(w40VarA), fy0.a.a(zh.b), x31.a.a(w31Var2), rb1.a.a((pb1) objK), ae1.a.a(zd1Var)}, wi0.W(-1066563262, new rp(5, zd1Var, riVar), sjVar), sjVar, 56);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new t90(wgVar, w31Var2, zd1Var, riVar, i, 1);
        }
    }
}
