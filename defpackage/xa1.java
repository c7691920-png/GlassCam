package defpackage;

import androidx.compose.ui.node.a;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xa1 extends ok0 implements a, mq, z11 {
    public d1 A;
    public ex B;
    public Map C;
    public il0 D;
    public wa1 E;
    public va1 F;
    public k7 q;
    public vb1 r;
    public fw s;
    public ex t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public List y;
    public ex z;

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        il0 il0VarZ0 = z0(ej0Var);
        LayoutDirection layoutDirection = ej0Var.getLayoutDirection();
        boolean z = true;
        if (il0VarZ0.g > 1) {
            jk0 jk0Var = il0VarZ0.i;
            vb1 vb1Var = il0VarZ0.b;
            rn rnVar = il0VarZ0.k;
            g60.s(rnVar);
            jk0 jk0VarF = od1.F(jk0Var, layoutDirection, vb1Var, rnVar, il0VarZ0.c);
            il0VarZ0.i = jk0VarF;
            j = jk0VarF.a(j, il0VarZ0.g);
        }
        kb1 kb1Var = il0VarZ0.n;
        if (kb1Var == null) {
            il0VarZ0.n = il0VarZ0.e(layoutDirection, j, il0VarZ0.b(j, layoutDirection));
        } else {
            fl0 fl0Var = kb1Var.b;
            if (fl0Var.a.b()) {
                il0VarZ0.n = il0VarZ0.e(layoutDirection, j, il0VarZ0.b(j, layoutDirection));
            } else {
                jb1 jb1Var = kb1Var.a;
                if (layoutDirection != jb1Var.h) {
                    il0VarZ0.n = il0VarZ0.e(layoutDirection, j, il0VarZ0.b(j, layoutDirection));
                } else {
                    long j2 = jb1Var.j;
                    if (!rk.b(j, j2) && (rk.h(j) != rk.h(j2) || rk.g(j) < fl0Var.e || fl0Var.c)) {
                        il0VarZ0.n = il0VarZ0.e(layoutDirection, j, il0VarZ0.b(j, layoutDirection));
                    } else {
                        kb1 kb1Var2 = il0VarZ0.n;
                        g60.s(kb1Var2);
                        if (rk.b(j, kb1Var2.a.j)) {
                            z = false;
                        } else {
                            kb1 kb1Var3 = il0VarZ0.n;
                            g60.s(kb1Var3);
                            il0VarZ0.n = il0VarZ0.e(layoutDirection, j, kb1Var3.b);
                        }
                    }
                }
            }
        }
        kb1 kb1Var4 = il0VarZ0.n;
        if (kb1Var4 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        kb1Var4.b.a.b();
        if (z) {
            g60.S(this, 2).H0();
            ex exVar = this.t;
            if (exVar != null) {
                exVar.g(kb1Var4);
            }
            Map linkedHashMap = this.C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(g2.a, Integer.valueOf(Math.round(kb1Var4.d)));
            linkedHashMap.put(g2.b, Integer.valueOf(Math.round(kb1Var4.e)));
            this.C = linkedHashMap;
        }
        ex exVar2 = this.z;
        if (exVar2 != null) {
            exVar2.g(kb1Var4.f);
        }
        long j3 = kb1Var4.c;
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        int iMin = Math.min(i, 262142);
        int iMin2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int iJ = hm.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        vs0 vs0VarB = zi0Var.b(hm.a(iMin, iMin2, Math.min(iJ, i2), i2 != Integer.MAX_VALUE ? Math.min(iJ, i2) : Integer.MAX_VALUE));
        Map map = this.C;
        g60.s(map);
        return ej0Var.D(i, i2, map, new u6(vs0VarB, 6));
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

    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:90:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        List list;
        if (this.p) {
            rd rdVarH = n80Var.d.e.h();
            kb1 kb1Var = z0(n80Var).n;
            if (kb1Var == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j = kb1Var.c;
            float f = (int) (j >> 32);
            fl0 fl0Var = kb1Var.b;
            boolean z = ((f > fl0Var.d ? 1 : (f == fl0Var.d ? 0 : -1)) < 0 || fl0Var.c || (((float) ((int) (j & 4294967295L))) > fl0Var.e ? 1 : (((float) ((int) (j & 4294967295L))) == fl0Var.e ? 0 : -1)) < 0) && !wk0.w(this.u, 3);
            if (z) {
                vv0 vv0VarB = wk0.b(0L, go0.a((int) (j >> 32), (int) (j & 4294967295L)));
                rdVarH.f();
                rd.d(rdVarH, vv0VarB);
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
                    fl0.a(fl0Var, rdVarH, taVarG, this.r.a.a.a(), r31Var2, ya1Var2, g60Var2);
                } else {
                    d1 d1Var = this.A;
                    long jW = d1Var != null ? d1Var.w() : sg.g;
                    if (jW == 16) {
                        jW = this.r.b() != 16 ? this.r.b() : sg.b;
                    }
                    long j2 = jW;
                    rdVarH.f();
                    ArrayList arrayList = fl0Var.h;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        hr0 hr0Var = (hr0) arrayList.get(i);
                        hr0Var.a.e(rdVarH, j2, r31Var2, ya1Var2, g60Var2, 3);
                        rdVarH.o(0.0f, hr0Var.a.b());
                        i++;
                        size = size;
                        arrayList = arrayList;
                    }
                    rdVarH.a();
                }
                if (z) {
                    rdVarH.a();
                }
                va1 va1Var = this.F;
                if (va1Var != null && va1Var.c) {
                    list = this.y;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                k7 k7Var = this.q;
                int length = k7Var.a.length();
                List list2 = k7Var.d;
                if (list2 == null) {
                    list = this.y;
                    if (list != null) {
                        return;
                    } else {
                        return;
                    }
                }
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    j7 j7Var = (j7) list2.get(i2);
                    if ((j7Var.a instanceof ec0) && l7.b(0, length, j7Var.b, j7Var.c)) {
                    }
                }
                list = this.y;
                if (list != null || list.isEmpty()) {
                    return;
                }
                n80Var.a();
            } catch (Throwable th) {
                if (z) {
                    rdVarH.a();
                }
                throw th;
            }
        }
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        wa1 wa1Var = this.E;
        if (wa1Var == null) {
            wa1Var = new wa1(this, 0);
            this.E = wa1Var;
        }
        k7 k7Var = this.q;
        k70[] k70VarArr = h21.a;
        x11Var.c(f21.s, od1.L(k7Var));
        va1 va1Var = this.F;
        if (va1Var != null) {
            k7 k7Var2 = va1Var.b;
            i21 i21Var = f21.t;
            k70[] k70VarArr2 = h21.a;
            k70 k70Var = k70VarArr2[14];
            i21Var.a(x11Var, k7Var2);
            boolean z = va1Var.c;
            i21 i21Var2 = f21.u;
            k70 k70Var2 = k70VarArr2[15];
            i21Var2.a(x11Var, Boolean.valueOf(z));
        }
        x11Var.c(w11.j, new k0(null, new wa1(this, 1)));
        x11Var.c(w11.k, new k0(null, new wa1(this, 2)));
        x11Var.c(w11.l, new k0(null, new b(22, this)));
        x11Var.c(w11.a, new k0(null, wa1Var));
    }

    public final il0 y0() {
        if (this.D == null) {
            this.D = new il0(this.q, this.r, this.s, this.u, this.v, this.w, this.x, this.y);
        }
        il0 il0Var = this.D;
        g60.s(il0Var);
        return il0Var;
    }

    public final il0 z0(rn rnVar) {
        il0 il0Var;
        va1 va1Var = this.F;
        if (va1Var != null && va1Var.c && (il0Var = va1Var.d) != null) {
            il0Var.c(rnVar);
            return il0Var;
        }
        il0 il0VarY0 = y0();
        il0VarY0.c(rnVar);
        return il0VarY0;
    }
}
