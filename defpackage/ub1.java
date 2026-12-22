package defpackage;

import androidx.compose.ui.node.a;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ub1 extends ok0 implements a, mq, z11 {
    public tb1 A;
    public sb1 B;
    public String q;
    public vb1 r;
    public fw s;
    public int t;
    public boolean u;
    public int v;
    public int w;
    public d1 x;
    public Map y;
    public kr0 z;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        long jA;
        boolean z;
        jr0 jr0Var;
        kr0 kr0VarZ0 = z0(ej0Var);
        LayoutDirection layoutDirection = ej0Var.getLayoutDirection();
        if (kr0VarZ0.g > 1) {
            jk0 jk0Var = kr0VarZ0.m;
            vb1 vb1Var = kr0VarZ0.b;
            rn rnVar = kr0VarZ0.i;
            g60.s(rnVar);
            jk0 jk0VarF = od1.F(jk0Var, layoutDirection, vb1Var, rnVar, kr0VarZ0.c);
            kr0VarZ0.m = jk0VarF;
            jA = jk0VarF.a(j, kr0VarZ0.g);
        } else {
            jA = j;
        }
        c5 c5Var = kr0VarZ0.j;
        if (c5Var == null || (jr0Var = kr0VarZ0.n) == null || jr0Var.b() || layoutDirection != kr0VarZ0.o || (!rk.b(jA, kr0VarZ0.p) && (rk.h(jA) != rk.h(kr0VarZ0.p) || rk.g(jA) < c5Var.b() || c5Var.d.d))) {
            c5 c5VarB = kr0VarZ0.b(jA, layoutDirection);
            kr0VarZ0.p = jA;
            long jX = hm.x(jA, wi0.l(eo0.b(c5VarB.c()), eo0.b(c5VarB.b())));
            kr0VarZ0.l = jX;
            kr0VarZ0.k = !wk0.w(kr0VarZ0.d, 3) && (((float) ((int) (jX >> 32))) < c5VarB.c() || ((float) ((int) (jX & 4294967295L))) < c5VarB.b());
            kr0VarZ0.j = c5VarB;
            z = true;
        } else {
            if (!rk.b(jA, kr0VarZ0.p)) {
                c5 c5Var2 = kr0VarZ0.j;
                g60.s(c5Var2);
                long jX2 = hm.x(jA, wi0.l(eo0.b(Math.min(c5Var2.a.i.b(), c5Var2.c())), eo0.b(c5Var2.b())));
                kr0VarZ0.l = jX2;
                kr0VarZ0.k = !wk0.w(kr0VarZ0.d, 3) && (((float) ((int) (jX2 >> 32))) < c5Var2.c() || ((float) ((int) (jX2 & 4294967295L))) < c5Var2.b());
                kr0VarZ0.p = jA;
            }
            z = false;
        }
        jr0 jr0Var2 = kr0VarZ0.n;
        if (jr0Var2 != null) {
            jr0Var2.b();
        }
        c5 c5Var3 = kr0VarZ0.j;
        g60.s(c5Var3);
        long j2 = kr0VarZ0.l;
        if (z) {
            g60.S(this, 2).H0();
            Map linkedHashMap = this.y;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            z30 z30Var = g2.a;
            ib1 ib1Var = c5Var3.d;
            linkedHashMap.put(z30Var, Integer.valueOf(Math.round(ib1Var.c(0))));
            linkedHashMap.put(g2.b, Integer.valueOf(Math.round(ib1Var.c(ib1Var.f - 1))));
            this.y = linkedHashMap;
        }
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        int iMin = Math.min(i, 262142);
        int iMin2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int iJ = hm.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        vs0 vs0VarB = zi0Var.b(hm.a(iMin, iMin2, Math.min(iJ, i2), i2 != Integer.MAX_VALUE ? Math.min(iJ, i2) : Integer.MAX_VALUE));
        Map map = this.y;
        g60.s(map);
        return ej0Var.D(i, i2, map, new u6(vs0VarB, 7));
    }

    @Override // androidx.compose.ui.node.a
    public final int a(he0 he0Var, zi0 zi0Var, int i) {
        return eo0.b(z0(he0Var).d(he0Var.getLayoutDirection()).c());
    }

    @Override // androidx.compose.ui.node.a
    public final int b(he0 he0Var, zi0 zi0Var, int i) {
        return eo0.b(z0(he0Var).d(he0Var.getLayoutDirection()).a());
    }

    @Override // androidx.compose.ui.node.a
    public final int d(he0 he0Var, zi0 zi0Var, int i) {
        return z0(he0Var).a(i, he0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.a
    public final int e(he0 he0Var, zi0 zi0Var, int i) {
        return z0(he0Var).a(i, he0Var.getLayoutDirection());
    }

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        if (this.p) {
            kr0 kr0VarZ0 = z0(n80Var);
            c5 c5Var = kr0VarZ0.j;
            if (c5Var == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.z + ", textSubstitution=" + this.B + ')').toString());
            }
            rd rdVarH = n80Var.d.e.h();
            boolean z = kr0VarZ0.k;
            if (z) {
                long j = kr0VarZ0.l;
                rdVarH.f();
                rdVarH.n(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                x61 x61Var = this.r.a;
                ya1 ya1Var = x61Var.m;
                if (ya1Var == null) {
                    ya1Var = ya1.b;
                }
                ya1 ya1Var2 = ya1Var;
                r31 r31Var = x61Var.n;
                if (r31Var == null) {
                    r31Var = r31.d;
                }
                r31 r31Var2 = r31Var;
                g60 g60Var = x61Var.o;
                if (g60Var == null) {
                    g60Var = bu.q;
                }
                g60 g60Var2 = g60Var;
                ta taVarG = x61Var.a.g();
                if (taVarG != null) {
                    c5Var.f(rdVarH, taVarG, this.r.a.a.a(), r31Var2, ya1Var2, g60Var2, 3);
                } else {
                    d1 d1Var = this.x;
                    long jW = d1Var != null ? d1Var.w() : sg.g;
                    if (jW == 16) {
                        jW = this.r.b() != 16 ? this.r.b() : sg.b;
                    }
                    c5Var.e(rdVarH, jW, r31Var2, ya1Var2, g60Var2, 3);
                }
            } finally {
                if (z) {
                    rdVarH.a();
                }
            }
        }
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        tb1 tb1Var = this.A;
        if (tb1Var == null) {
            tb1Var = new tb1(this, 0);
            this.A = tb1Var;
        }
        k7 k7Var = new k7(this.q, null, null, null);
        k70[] k70VarArr = h21.a;
        x11Var.c(f21.s, od1.L(k7Var));
        sb1 sb1Var = this.B;
        if (sb1Var != null) {
            boolean z = sb1Var.c;
            i21 i21Var = f21.u;
            k70[] k70VarArr2 = h21.a;
            k70 k70Var = k70VarArr2[15];
            i21Var.a(x11Var, Boolean.valueOf(z));
            k7 k7Var2 = new k7(sb1Var.b, null, null, null);
            i21 i21Var2 = f21.t;
            k70 k70Var2 = k70VarArr2[14];
            i21Var2.a(x11Var, k7Var2);
        }
        x11Var.c(w11.j, new k0(null, new tb1(this, 1)));
        x11Var.c(w11.k, new k0(null, new tb1(this, 2)));
        x11Var.c(w11.l, new k0(null, new b(24, this)));
        x11Var.c(w11.a, new k0(null, tb1Var));
    }

    public final kr0 y0() {
        if (this.z == null) {
            this.z = new kr0(this.q, this.r, this.s, this.t, this.u, this.v, this.w);
        }
        kr0 kr0Var = this.z;
        g60.s(kr0Var);
        return kr0Var;
    }

    public final kr0 z0(rn rnVar) {
        kr0 kr0Var;
        sb1 sb1Var = this.B;
        if (sb1Var != null && sb1Var.c && (kr0Var = sb1Var.d) != null) {
            kr0Var.c(rnVar);
            return kr0Var;
        }
        kr0 kr0VarY0 = y0();
        kr0VarY0.c(rnVar);
        return kr0VarY0;
    }
}
