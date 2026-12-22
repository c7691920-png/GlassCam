package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class h41 extends ok0 implements a {
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jY0 = y0(ej0Var);
        if (this.u) {
            jA = hm.a(vn0.n(rk.j(jY0), rk.j(j), rk.h(j)), vn0.n(rk.h(jY0), rk.j(j), rk.h(j)), vn0.n(rk.i(jY0), rk.i(j), rk.g(j)), vn0.n(rk.g(jY0), rk.i(j), rk.g(j)));
        } else {
            if (cp.a(this.q, Float.NaN)) {
                iJ = rk.j(j);
                int iH2 = rk.h(jY0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = rk.j(jY0);
            }
            if (cp.a(this.s, Float.NaN)) {
                iH = rk.h(j);
                int iJ2 = rk.j(jY0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = rk.h(jY0);
            }
            if (cp.a(this.r, Float.NaN)) {
                i = rk.i(j);
                int iG2 = rk.g(jY0);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = rk.i(jY0);
            }
            if (cp.a(this.t, Float.NaN)) {
                iG = rk.g(j);
                int i2 = rk.i(jY0);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = rk.g(jY0);
            }
            jA = hm.a(iJ, iH, i, iG);
        }
        vs0 vs0VarB = zi0Var.b(jA);
        return ej0Var.D(vs0VarB.d, vs0VarB.e, rr.d, new u6(vs0VarB, 5));
    }

    @Override // androidx.compose.ui.node.a
    public final int a(he0 he0Var, zi0 zi0Var, int i) {
        long jY0 = y0(he0Var);
        return rk.f(jY0) ? rk.h(jY0) : hm.z(jY0, zi0Var.H(i));
    }

    @Override // androidx.compose.ui.node.a
    public final int b(he0 he0Var, zi0 zi0Var, int i) {
        long jY0 = y0(he0Var);
        return rk.f(jY0) ? rk.h(jY0) : hm.z(jY0, zi0Var.y(i));
    }

    @Override // androidx.compose.ui.node.a
    public final int d(he0 he0Var, zi0 zi0Var, int i) {
        long jY0 = y0(he0Var);
        return rk.e(jY0) ? rk.g(jY0) : hm.y(jY0, zi0Var.c(i));
    }

    @Override // androidx.compose.ui.node.a
    public final int e(he0 he0Var, zi0 zi0Var, int i) {
        long jY0 = y0(he0Var);
        return rk.e(jY0) ? rk.g(jY0) : hm.y(jY0, zi0Var.K(i));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long y0(e60 e60Var) {
        int iH;
        int iH2;
        int iH3;
        int i = 0;
        if (cp.a(this.s, Float.NaN)) {
            iH = Integer.MAX_VALUE;
        } else {
            iH = e60Var.h(this.s);
            if (iH < 0) {
                iH = 0;
            }
        }
        if (cp.a(this.t, Float.NaN)) {
            iH2 = Integer.MAX_VALUE;
        } else {
            iH2 = e60Var.h(this.t);
            if (iH2 < 0) {
                iH2 = 0;
            }
        }
        if (cp.a(this.q, Float.NaN)) {
            iH3 = 0;
        } else {
            iH3 = e60Var.h(this.q);
            if (iH3 > iH) {
                iH3 = iH;
            }
            if (iH3 < 0) {
                iH3 = 0;
            }
            if (iH3 == Integer.MAX_VALUE) {
                iH3 = 0;
            }
        }
        if (!cp.a(this.r, Float.NaN)) {
            int iH4 = e60Var.h(this.r);
            if (iH4 > iH2) {
                iH4 = iH2;
            }
            if (iH4 < 0) {
                iH4 = 0;
            }
            if (iH4 != Integer.MAX_VALUE) {
                i = iH4;
            }
        }
        return hm.a(iH3, iH, i, iH2);
    }
}
