package defpackage;

import androidx.compose.ui.node.LayoutNode$UsageByParent;

/* JADX INFO: loaded from: classes.dex */
public final class bj0 {
    public final l80 a;
    public boolean c;
    public boolean d;
    public rk i;
    public final q7 b = new q7(4);
    public final q7 e = new q7(13);
    public final lm0 f = new lm0(new l80[16]);
    public final long g = 1;
    public final lm0 h = new lm0(new aj0[16]);

    public bj0(l80 l80Var) {
        this.a = l80Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(l80 l80Var, rk rkVar) {
        boolean zG0;
        l80 l80Var2 = l80Var.f;
        if (l80Var2 == null) {
            return false;
        }
        s80 s80Var = l80Var.C;
        if (rkVar == null) {
            q80 q80Var = s80Var.s;
            rk rkVar2 = q80Var != null ? q80Var.o : null;
            if (rkVar2 == null || l80Var2 == null) {
                zG0 = false;
            } else {
                g60.s(q80Var);
                zG0 = q80Var.g0(rkVar2.a);
            }
        } else if (l80Var2 != null) {
            q80 q80Var2 = s80Var.s;
            g60.s(q80Var2);
            zG0 = q80Var2.g0(rkVar.a);
        } else {
            zG0 = false;
        }
        l80 l80VarS = l80Var.s();
        if (zG0 && l80VarS != null) {
            if (l80VarS.f == null) {
                l80.R(l80VarS, false, 3);
            } else if (l80Var.q() == LayoutNode$UsageByParent.d) {
                l80.P(l80VarS, false, 3);
            } else if (l80Var.q() == LayoutNode$UsageByParent.e) {
                l80VarS.O(false);
            }
        }
        return zG0;
    }

    public static boolean c(l80 l80Var, rk rkVar) {
        boolean zH0;
        if (rkVar != null) {
            if (l80Var.y == LayoutNode$UsageByParent.f) {
                l80Var.d();
            }
            zH0 = l80Var.C.r.h0(rkVar.a);
        } else {
            r80 r80Var = l80Var.C.r;
            rk rkVar2 = r80Var.l ? new rk(r80Var.g) : null;
            if (rkVar2 != null) {
                if (l80Var.y == LayoutNode$UsageByParent.f) {
                    l80Var.d();
                }
                zH0 = l80Var.C.r.h0(rkVar2.a);
            } else {
                l80Var.getClass();
                zH0 = false;
            }
        }
        l80 l80VarS = l80Var.s();
        if (zH0 && l80VarS != null) {
            LayoutNode$UsageByParent layoutNode$UsageByParent = l80Var.C.r.n;
            if (layoutNode$UsageByParent == LayoutNode$UsageByParent.d) {
                l80.R(l80VarS, false, 3);
            } else if (layoutNode$UsageByParent == LayoutNode$UsageByParent.e) {
                l80VarS.Q(false);
            }
        }
        return zH0;
    }

    public static boolean h(l80 l80Var) {
        return l80Var.C.d && i(l80Var);
    }

    public static boolean i(l80 l80Var) {
        r80 r80Var = l80Var.C.r;
        return r80Var.n == LayoutNode$UsageByParent.d || r80Var.v.e();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z) {
        Object[] objArr;
        q7 q7Var = this.e;
        if (z) {
            lm0 lm0Var = (lm0) q7Var.e;
            lm0Var.g();
            l80 l80Var = this.a;
            lm0Var.b(l80Var);
            l80Var.K = true;
        }
        p3 p3Var = p3.f;
        lm0 lm0Var2 = (lm0) q7Var.e;
        lm0Var2.p(p3Var);
        int i = lm0Var2.f;
        l80[] l80VarArr = (l80[]) q7Var.f;
        if (l80VarArr != null) {
            int length = l80VarArr.length;
            objArr = l80VarArr;
            if (length < i) {
                objArr = new l80[Math.max(16, i)];
            }
        } else {
            objArr = new l80[Math.max(16, i)];
        }
        q7Var.f = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = lm0Var2.d[i2];
        }
        lm0Var2.g();
        for (int i3 = i - 1; -1 < i3; i3--) {
            l80 l80Var2 = objArr[i3];
            g60.s(l80Var2);
            if (l80Var2.K) {
                q7.j(l80Var2);
            }
        }
        q7Var.f = objArr;
    }

    public final void d() {
        lm0 lm0Var = this.h;
        if (lm0Var.l()) {
            int i = lm0Var.f;
            if (i > 0) {
                Object[] objArr = lm0Var.d;
                int i2 = 0;
                do {
                    aj0 aj0Var = (aj0) objArr[i2];
                    if (aj0Var.a.D()) {
                        boolean z = aj0Var.b;
                        boolean z2 = aj0Var.c;
                        l80 l80Var = aj0Var.a;
                        if (z) {
                            l80.P(l80Var, z2, 2);
                        } else {
                            l80.R(l80Var, z2, 2);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            lm0Var.g();
        }
    }

    public final void e(l80 l80Var) {
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (g60.p(l80Var2.F(), Boolean.TRUE) && !l80Var2.L) {
                    if (this.b.i(l80Var2, true)) {
                        l80Var2.G();
                    }
                    e(l80Var2);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void f(l80 l80Var, boolean z) {
        q7 q7Var = this.b;
        if (((hd1) ((q7) (z ? q7Var.e : q7Var.f)).f).isEmpty()) {
            return;
        }
        if (!this.c) {
            g60.Z("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (z ? l80Var.C.g : l80Var.C.d) {
            g60.Y("node not yet measured");
            throw null;
        }
        g(l80Var, z);
    }

    public final void g(l80 l80Var, boolean z) {
        q80 q80Var;
        m80 m80Var;
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        q7 q7Var = this.b;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if ((!z && i(l80Var2)) || (z && (l80Var2.q() == LayoutNode$UsageByParent.d || ((q80Var = l80Var2.C.s) != null && (m80Var = q80Var.s) != null && m80Var.e())))) {
                    boolean zO = g60.O(l80Var2);
                    s80 s80Var = l80Var2.C;
                    if (zO && !z) {
                        if (s80Var.g && q7Var.i(l80Var2, true)) {
                            m(l80Var2, true, false);
                        } else {
                            f(l80Var2, true);
                        }
                    }
                    if ((z ? s80Var.g : s80Var.d) && q7Var.i(l80Var2, z)) {
                        m(l80Var2, z, false);
                    }
                    if (!(z ? s80Var.g : s80Var.d)) {
                        g(l80Var2, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        s80 s80Var2 = l80Var.C;
        if ((z ? s80Var2.g : s80Var2.d) && q7Var.i(l80Var, z)) {
            m(l80Var, z, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0109 A[LOOP:1: B:38:0x0084->B:80:0x0109, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x010c A[EDGE_INSN: B:98:0x010c->B:81:0x010c BREAK  A[LOOP:1: B:38:0x0084->B:80:0x0109], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [ok0] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [ok0] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [lm0] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [lm0] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean j(g3 g3Var) {
        boolean z;
        ok0 ok0Var;
        ?? N;
        l80 l80Var;
        q7 q7Var = this.b;
        l80 l80Var2 = this.a;
        if (!l80Var2.D()) {
            g60.Y("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!l80Var2.E()) {
            g60.Y("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.c) {
            g60.Y("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                if (q7Var.l()) {
                    z = false;
                    while (true) {
                        boolean zL = q7Var.l();
                        q7 q7Var2 = (q7) q7Var.e;
                        if (!zL) {
                            break;
                        }
                        boolean zIsEmpty = ((hd1) q7Var2.f).isEmpty();
                        boolean z2 = !zIsEmpty;
                        if (zIsEmpty) {
                            q7 q7Var3 = (q7) q7Var.f;
                            l80 l80Var3 = (l80) ((hd1) q7Var3.f).first();
                            q7Var3.n(l80Var3);
                            l80Var = l80Var3;
                        } else {
                            l80Var = (l80) ((hd1) q7Var2.f).first();
                            q7Var2.n(l80Var);
                        }
                        boolean zM = m(l80Var, z2, true);
                        if (l80Var == l80Var2 && zM) {
                            z = true;
                        }
                    }
                    if (g3Var != null) {
                        g3Var.a();
                    }
                } else {
                    z = false;
                }
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        } else {
            z = false;
        }
        lm0 lm0Var = this.f;
        int i2 = lm0Var.f;
        if (i2 > 0) {
            Object[] objArr = lm0Var.d;
            int i3 = 0;
            while (true) {
                xj xjVar = ((l80) objArr[i3]).B;
                e50 e50Var = (e50) xjVar.c;
                boolean zH = wn0.h(128);
                if (zH) {
                    ok0Var = e50Var.L;
                } else {
                    ok0Var = e50Var.L.h;
                    if (ok0Var != null) {
                    }
                    i3++;
                    if (i3 >= i2) {
                        break;
                    }
                    i = 0;
                }
                gx0 gx0Var = un0.H;
                ok0 ok0VarD0 = e50Var.D0(zH);
                while (ok0VarD0 != null && (ok0VarD0.g & 128) != 0) {
                    if ((ok0VarD0.f & 128) != 0) {
                        ?? r12 = ok0VarD0;
                        ?? lm0Var2 = 0;
                        while (r12 != 0) {
                            if (r12 instanceof y70) {
                                ((y70) r12).r((e50) xjVar.c);
                            } else {
                                if ((r12.f & 128) != 0 && (r12 instanceof nn)) {
                                    ok0 ok0Var2 = ((nn) r12).r;
                                    N = r12;
                                    lm0Var2 = lm0Var2;
                                    while (ok0Var2 != null) {
                                        if ((ok0Var2.f & 128) != 0) {
                                            i++;
                                            lm0Var2 = lm0Var2;
                                            if (i == 1) {
                                                N = ok0Var2;
                                            } else {
                                                if (lm0Var2 == 0) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var2.b(N);
                                                    N = 0;
                                                }
                                                lm0Var2.b(ok0Var2);
                                            }
                                        }
                                        ok0Var2 = ok0Var2.i;
                                        N = N;
                                        lm0Var2 = lm0Var2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                i = 0;
                                r12 = N;
                                lm0Var2 = lm0Var2;
                            }
                            N = g60.n(lm0Var2);
                            i = 0;
                            r12 = N;
                            lm0Var2 = lm0Var2;
                        }
                    }
                    if (ok0VarD0 == ok0Var) {
                        break;
                    }
                    ok0VarD0 = ok0VarD0.i;
                    i = 0;
                }
                i3++;
                if (i3 >= i2) {
                    break;
                    break;
                }
                i = 0;
            }
        }
        lm0Var.g();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0147 A[EDGE_INSN: B:105:0x0147->B:93:0x0147 BREAK  A[LOOP:0: B:50:0x00bd->B:92:0x0144], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0144 A[LOOP:0: B:50:0x00bd->B:92:0x0144, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [ok0] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [ok0] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [lm0] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [lm0] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, l80] */
    public final void k(l80 l80Var, long j) {
        ok0 ok0Var;
        ?? N;
        if (l80Var.L) {
            return;
        }
        l80 l80Var2 = this.a;
        if (l80Var.equals(l80Var2)) {
            g60.Y("measureAndLayout called on root");
            throw null;
        }
        if (!l80Var2.D()) {
            g60.Y("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!l80Var2.E()) {
            g60.Y("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.c) {
            g60.Y("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = false;
            try {
                q7 q7Var = this.b;
                ((q7) q7Var.e).n(l80Var);
                ((q7) q7Var.f).n(l80Var);
                boolean zB = b(l80Var, new rk(j));
                s80 s80Var = l80Var.C;
                if ((zB || s80Var.h) && g60.p(l80Var.F(), Boolean.TRUE)) {
                    l80Var.G();
                }
                e(l80Var);
                if (l80Var.y == LayoutNode$UsageByParent.f) {
                    l80Var.d();
                }
                boolean zH0 = s80Var.r.h0(j);
                l80 l80VarS = l80Var.s();
                if (zH0 && l80VarS != null) {
                    LayoutNode$UsageByParent layoutNode$UsageByParent = s80Var.r.n;
                    if (layoutNode$UsageByParent == LayoutNode$UsageByParent.d) {
                        l80.R(l80VarS, false, 3);
                    } else if (layoutNode$UsageByParent == LayoutNode$UsageByParent.e) {
                        l80VarS.Q(false);
                    }
                }
                if (s80Var.e && l80Var.E()) {
                    l80Var.N();
                    ((lm0) this.e.e).b(l80Var);
                    l80Var.K = true;
                }
                d();
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        }
        lm0 lm0Var = this.f;
        int i2 = lm0Var.f;
        if (i2 > 0) {
            Object[] objArr = lm0Var.d;
            int i3 = 0;
            while (true) {
                xj xjVar = ((l80) objArr[i3]).B;
                e50 e50Var = (e50) xjVar.c;
                boolean zH = wn0.h(128);
                if (zH) {
                    ok0Var = e50Var.L;
                } else {
                    ok0Var = e50Var.L.h;
                    if (ok0Var != null) {
                    }
                    i3++;
                    if (i3 >= i2) {
                        break;
                    } else {
                        i = 0;
                    }
                }
                gx0 gx0Var = un0.H;
                ok0 ok0VarD0 = e50Var.D0(zH);
                while (ok0VarD0 != null && (ok0VarD0.g & 128) != 0) {
                    if ((ok0VarD0.f & 128) != 0) {
                        ?? lm0Var2 = 0;
                        ?? r11 = ok0VarD0;
                        while (r11 != 0) {
                            if (r11 instanceof y70) {
                                ((y70) r11).r((e50) xjVar.c);
                            } else {
                                if ((r11.f & 128) != 0 && (r11 instanceof nn)) {
                                    ok0 ok0Var2 = ((nn) r11).r;
                                    int i4 = i;
                                    N = r11;
                                    lm0Var2 = lm0Var2;
                                    while (ok0Var2 != null) {
                                        if ((ok0Var2.f & 128) != 0) {
                                            i4++;
                                            lm0Var2 = lm0Var2;
                                            if (i4 == 1) {
                                                N = ok0Var2;
                                            } else {
                                                if (lm0Var2 == 0) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var2.b(N);
                                                    N = 0;
                                                }
                                                lm0Var2.b(ok0Var2);
                                            }
                                        }
                                        ok0Var2 = ok0Var2.i;
                                        N = N;
                                        lm0Var2 = lm0Var2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                i = 0;
                                r11 = N;
                                lm0Var2 = lm0Var2;
                            }
                            N = g60.n(lm0Var2);
                            i = 0;
                            r11 = N;
                            lm0Var2 = lm0Var2;
                        }
                    }
                    if (ok0VarD0 == ok0Var) {
                        break;
                    }
                    ok0VarD0 = ok0VarD0.i;
                    i = 0;
                }
                i3++;
                if (i3 >= i2) {
                    break;
                    break;
                }
                i = 0;
            }
        }
        lm0Var.g();
    }

    public final void l() {
        q7 q7Var = this.b;
        if (q7Var.l()) {
            l80 l80Var = this.a;
            if (!l80Var.D()) {
                g60.Y("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!l80Var.E()) {
                g60.Y("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.c) {
                g60.Y("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if (!((hd1) ((q7) q7Var.e).f).isEmpty()) {
                        if (l80Var.f != null) {
                            o(l80Var, true);
                        } else {
                            n(l80Var);
                        }
                    }
                    o(l80Var, false);
                } finally {
                    this.c = false;
                    this.d = false;
                }
            }
        }
    }

    public final boolean m(l80 l80Var, boolean z, boolean z2) {
        rk rkVar;
        us0 placementScope;
        e50 e50Var;
        l80 l80VarS;
        q80 q80Var;
        m80 m80Var;
        q80 q80Var2;
        m80 m80Var2;
        boolean zB = false;
        if (l80Var.L) {
            return false;
        }
        boolean zE = l80Var.E();
        s80 s80Var = l80Var.C;
        if (zE || s80Var.r.u || h(l80Var) || g60.p(l80Var.F(), Boolean.TRUE) || ((s80Var.g && (l80Var.q() == LayoutNode$UsageByParent.d || ((q80Var2 = s80Var.s) != null && (m80Var2 = q80Var2.s) != null && m80Var2.e()))) || s80Var.r.v.e() || ((q80Var = s80Var.s) != null && (m80Var = q80Var.s) != null && m80Var.e()))) {
            l80 l80Var2 = this.a;
            if (l80Var == l80Var2) {
                rkVar = this.i;
                g60.s(rkVar);
            } else {
                rkVar = null;
            }
            if (z) {
                zB = s80Var.g ? b(l80Var, rkVar) : false;
                if (z2 && ((zB || s80Var.h) && g60.p(l80Var.F(), Boolean.TRUE))) {
                    l80Var.G();
                }
            } else {
                boolean zC = s80Var.d ? c(l80Var, rkVar) : false;
                if (z2 && s80Var.e && (l80Var == l80Var2 || ((l80VarS = l80Var.s()) != null && l80VarS.E() && s80Var.r.u))) {
                    if (l80Var == l80Var2) {
                        if (l80Var.y == LayoutNode$UsageByParent.f) {
                            l80Var.g();
                        }
                        l80 l80VarS2 = l80Var.s();
                        if (l80VarS2 == null || (e50Var = (e50) l80VarS2.B.c) == null || (placementScope = e50Var.l) == null) {
                            placementScope = o80.a(l80Var).getPlacementScope();
                        }
                        us0.f(placementScope, s80Var.r, 0, 0);
                    } else {
                        l80Var.N();
                    }
                    ((lm0) this.e.e).b(l80Var);
                    l80Var.K = true;
                }
                zB = zC;
            }
            d();
        }
        return zB;
    }

    public final void n(l80 l80Var) {
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (i(l80Var2)) {
                    if (g60.O(l80Var2)) {
                        o(l80Var2, true);
                    } else {
                        n(l80Var2);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void o(l80 l80Var, boolean z) {
        rk rkVar;
        if (l80Var.L) {
            return;
        }
        if (l80Var == this.a) {
            rkVar = this.i;
            g60.s(rkVar);
        } else {
            rkVar = null;
        }
        if (z) {
            b(l80Var, rkVar);
        } else {
            c(l80Var, rkVar);
        }
    }

    public final boolean p(l80 l80Var, boolean z) {
        int iOrdinal = l80Var.C.c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            this.h.b(new aj0(l80Var, false, z));
            return false;
        }
        if (iOrdinal != 4) {
            throw new ei();
        }
        s80 s80Var = l80Var.C;
        if (s80Var.d && !z) {
            return false;
        }
        s80Var.d = true;
        if (l80Var.L) {
            return false;
        }
        if (!l80Var.E() && !h(l80Var)) {
            return false;
        }
        l80 l80VarS = l80Var.s();
        if (l80VarS == null || !l80VarS.C.d) {
            this.b.h(l80Var, false);
        }
        return !this.d;
    }

    public final void q(long j) {
        rk rkVar = this.i;
        if (rkVar == null ? false : rk.b(rkVar.a, j)) {
            return;
        }
        if (this.c) {
            g60.Y("updateRootConstraints called while measuring");
            throw null;
        }
        this.i = new rk(j);
        l80 l80Var = this.a;
        l80 l80Var2 = l80Var.f;
        s80 s80Var = l80Var.C;
        if (l80Var2 != null) {
            s80Var.g = true;
        }
        s80Var.d = true;
        this.b.h(l80Var, l80Var2 != null);
    }
}
