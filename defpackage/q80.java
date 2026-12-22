package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class q80 extends vs0 implements zi0, i2, cl0 {
    public boolean i;
    public boolean m;
    public boolean n;
    public rk o;
    public ex q;
    public boolean r;
    public boolean v;
    public Object x;
    public boolean y;
    public final /* synthetic */ s80 z;
    public int j = Integer.MAX_VALUE;
    public int k = Integer.MAX_VALUE;
    public LayoutNode$UsageByParent l = LayoutNode$UsageByParent.f;
    public long p = 0;
    public final m80 s = new m80(this, 1);
    public final lm0 t = new lm0(new q80[16]);
    public boolean u = true;
    public boolean w = true;

    public q80(s80 s80Var) {
        this.z = s80Var;
        this.x = s80Var.r.s;
    }

    @Override // defpackage.i2
    public final e50 B() {
        return (e50) this.z.a.B.c;
    }

    @Override // defpackage.i2
    public final void G() {
        l80.P(this.z.a, false, 7);
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        a0();
        je0 je0VarZ0 = this.z.a().z0();
        g60.s(je0VarZ0);
        return je0VarZ0.H(i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        a0();
        je0 je0VarZ0 = this.z.a().z0();
        g60.s(je0VarZ0);
        return je0VarZ0.K(i);
    }

    @Override // defpackage.vs0
    public final void R(long j, float f, ex exVar) {
        f0(j, exVar);
    }

    public final void U() {
        boolean z = this.r;
        this.r = true;
        s80 s80Var = this.z;
        if (!z && s80Var.g) {
            l80.P(s80Var.a, true, 6);
        }
        lm0 lm0VarV = s80Var.a.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var = (l80) objArr[i2];
                q80 q80Var = l80Var.C.s;
                if (q80Var == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (q80Var.k != Integer.MAX_VALUE) {
                    q80Var.U();
                    l80.S(l80Var);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void W() {
        if (this.r) {
            int i = 0;
            this.r = false;
            lm0 lm0VarV = this.z.a.v();
            int i2 = lm0VarV.f;
            if (i2 > 0) {
                Object[] objArr = lm0VarV.d;
                do {
                    q80 q80Var = ((l80) objArr[i]).C.s;
                    g60.s(q80Var);
                    q80Var.W();
                    i++;
                } while (i < i2);
            }
        }
    }

    public final void Z() {
        lm0 lm0VarV;
        int i;
        s80 s80Var = this.z;
        if (s80Var.q <= 0 || (i = (lm0VarV = s80Var.a.v()).f) <= 0) {
            return;
        }
        Object[] objArr = lm0VarV.d;
        int i2 = 0;
        do {
            l80 l80Var = (l80) objArr[i2];
            s80 s80Var2 = l80Var.C;
            if ((s80Var2.o || s80Var2.p) && !s80Var2.h) {
                l80Var.O(false);
            }
            q80 q80Var = s80Var2.s;
            if (q80Var != null) {
                q80Var.Z();
            }
            i2++;
        } while (i2 < i);
    }

    @Override // defpackage.i2
    public final m80 a() {
        return this.s;
    }

    public final void a0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        s80 s80Var = this.z;
        l80.P(s80Var.a, false, 7);
        l80 l80Var = s80Var.a;
        l80 l80VarS = l80Var.s();
        if (l80VarS == null || l80Var.y != LayoutNode$UsageByParent.f) {
            return;
        }
        int iOrdinal = l80VarS.C.c.ordinal();
        if (iOrdinal != 0) {
            layoutNode$UsageByParent = iOrdinal != 2 ? l80VarS.y : LayoutNode$UsageByParent.e;
        } else {
            layoutNode$UsageByParent = LayoutNode$UsageByParent.d;
        }
        l80Var.y = layoutNode$UsageByParent;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // defpackage.zi0
    public final vs0 b(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        s80 s80Var = this.z;
        l80 l80VarS = s80Var.a.s();
        if ((l80VarS != null ? l80VarS.C.c : null) == LayoutNode$LayoutState.e) {
            s80Var.b = false;
        } else {
            l80 l80VarS2 = s80Var.a.s();
            if ((l80VarS2 != null ? l80VarS2.C.c : null) == LayoutNode$LayoutState.g) {
                s80Var.b = false;
            }
        }
        l80 l80Var = s80Var.a;
        l80 l80VarS3 = l80Var.s();
        LayoutNode$UsageByParent layoutNode$UsageByParent2 = LayoutNode$UsageByParent.f;
        if (l80VarS3 == null) {
            this.l = layoutNode$UsageByParent2;
        } else {
            if (this.l != layoutNode$UsageByParent2 && !l80Var.A) {
                g60.Z("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            s80 s80Var2 = l80VarS3.C;
            int iOrdinal = s80Var2.c.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.d;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + s80Var2.c);
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.e;
            }
            this.l = layoutNode$UsageByParent;
        }
        l80 l80Var2 = s80Var.a;
        if (l80Var2.y == layoutNode$UsageByParent2) {
            l80Var2.d();
        }
        g0(j);
        return this;
    }

    public final void b0() {
        s80 s80Var;
        LayoutNode$LayoutState layoutNode$LayoutState;
        this.y = true;
        l80 l80VarS = this.z.a.s();
        if (!this.r) {
            U();
            if (this.i && l80VarS != null) {
                l80VarS.O(false);
            }
        }
        if (l80VarS == null) {
            this.k = 0;
        } else if (!this.i && ((layoutNode$LayoutState = (s80Var = l80VarS.C).c) == LayoutNode$LayoutState.f || layoutNode$LayoutState == LayoutNode$LayoutState.g)) {
            if (this.k != Integer.MAX_VALUE) {
                g60.Z("Place was called on a node which was placed already");
                throw null;
            }
            int i = s80Var.j;
            this.k = i;
            s80Var.j = i + 1;
        }
        e();
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        a0();
        je0 je0VarZ0 = this.z.a().z0();
        g60.s(je0VarZ0);
        return je0VarZ0.c(i);
    }

    @Override // defpackage.i2
    public final i2 d() {
        s80 s80Var;
        l80 l80VarS = this.z.a.s();
        if (l80VarS == null || (s80Var = l80VarS.C) == null) {
            return null;
        }
        return s80Var.s;
    }

    @Override // defpackage.i2
    public final void e() {
        lm0 lm0VarV;
        int i;
        this.v = true;
        m80 m80Var = this.s;
        m80Var.h();
        s80 s80Var = this.z;
        boolean z = s80Var.h;
        l80 l80Var = s80Var.a;
        if (z && (i = (lm0VarV = l80Var.v()).f) > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (l80Var2.C.g && l80Var2.q() == LayoutNode$UsageByParent.d) {
                    s80 s80Var2 = l80Var2.C;
                    q80 q80Var = s80Var2.s;
                    g60.s(q80Var);
                    q80 q80Var2 = s80Var2.s;
                    rk rkVar = q80Var2 != null ? q80Var2.o : null;
                    g60.s(rkVar);
                    if (q80Var.g0(rkVar.a)) {
                        l80.P(l80Var, false, 7);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        d50 d50Var = B().M;
        g60.s(d50Var);
        if (s80Var.i || (!d50Var.k && s80Var.h)) {
            s80Var.h = false;
            LayoutNode$LayoutState layoutNode$LayoutState = s80Var.c;
            s80Var.c = LayoutNode$LayoutState.g;
            vq0 vq0VarA = o80.a(l80Var);
            s80Var.g(false);
            xq0 snapshotObserver = vq0VarA.getSnapshotObserver();
            u8 u8Var = new u8(this, d50Var, s80Var, 3);
            snapshotObserver.getClass();
            if (l80Var.f != null) {
                snapshotObserver.a(l80Var, snapshotObserver.h, u8Var);
            } else {
                snapshotObserver.a(l80Var, snapshotObserver.e, u8Var);
            }
            s80Var.c = layoutNode$LayoutState;
            if (s80Var.o && d50Var.k) {
                requestLayout();
            }
            s80Var.i = false;
        }
        if (m80Var.b && m80Var.e()) {
            m80Var.g();
        }
        this.v = false;
    }

    public final void f0(long j, ex exVar) {
        s80 s80Var = this.z;
        if (s80Var.a.L) {
            g60.Y("place is called on a deactivated node");
            throw null;
        }
        s80Var.c = LayoutNode$LayoutState.g;
        this.m = true;
        this.y = false;
        if (!s50.a(j, this.p)) {
            if (s80Var.p || s80Var.o) {
                s80Var.h = true;
            }
            Z();
        }
        l80 l80Var = s80Var.a;
        vq0 vq0VarA = o80.a(l80Var);
        if (s80Var.h || !this.r) {
            s80Var.f(false);
            this.s.e = false;
            xq0 snapshotObserver = vq0VarA.getSnapshotObserver();
            p80 p80Var = new p80(s80Var, vq0VarA, j);
            snapshotObserver.getClass();
            if (l80Var.f != null) {
                snapshotObserver.a(l80Var, snapshotObserver.g, p80Var);
            } else {
                snapshotObserver.a(l80Var, snapshotObserver.f, p80Var);
            }
        } else {
            je0 je0VarZ0 = s80Var.a().z0();
            g60.s(je0VarZ0);
            je0VarZ0.r0(s50.c(j, je0VarZ0.h));
            b0();
        }
        this.p = j;
        this.q = exVar;
        s80Var.c = LayoutNode$LayoutState.h;
    }

    @Override // defpackage.i2
    public final boolean g() {
        return this.r;
    }

    public final boolean g0(long j) {
        s80 s80Var = this.z;
        l80 l80Var = s80Var.a;
        if (l80Var.L) {
            g60.Y("measure is called on a deactivated node");
            throw null;
        }
        l80 l80VarS = l80Var.s();
        l80 l80Var2 = s80Var.a;
        l80Var2.A = l80Var2.A || (l80VarS != null && l80VarS.A);
        if (!l80Var2.C.g) {
            rk rkVar = this.o;
            if (rkVar == null ? false : rk.b(rkVar.a, j)) {
                AndroidComposeView androidComposeView = l80Var2.l;
                if (androidComposeView != null) {
                    androidComposeView.k(l80Var2, true);
                }
                l80Var2.T();
                return false;
            }
        }
        this.o = new rk(j);
        T(j);
        this.s.d = false;
        lm0 lm0VarV = l80Var2.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                q80 q80Var = ((l80) objArr[i2]).C.s;
                g60.s(q80Var);
                q80Var.s.getClass();
                i2++;
            } while (i2 < i);
        }
        long jL = this.n ? this.f : wi0.l(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.n = true;
        je0 je0VarZ0 = s80Var.a().z0();
        if (!(je0VarZ0 != null)) {
            g60.Z("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        s80Var.c = LayoutNode$LayoutState.e;
        s80Var.g = false;
        xq0 snapshotObserver = o80.a(l80Var2).getSnapshotObserver();
        n5 n5Var = new n5(s80Var, j, 1);
        snapshotObserver.getClass();
        if (l80Var2.f != null) {
            snapshotObserver.a(l80Var2, snapshotObserver.b, n5Var);
        } else {
            snapshotObserver.a(l80Var2, snapshotObserver.c, n5Var);
        }
        s80Var.h = true;
        s80Var.i = true;
        if (g60.O(l80Var2)) {
            s80Var.e = true;
            s80Var.f = true;
        } else {
            s80Var.d = true;
        }
        s80Var.c = LayoutNode$LayoutState.h;
        S(wi0.l(je0VarZ0.d, je0VarZ0.e));
        return (((int) (jL >> 32)) == je0VarZ0.d && ((int) (4294967295L & jL)) == je0VarZ0.e) ? false : true;
    }

    @Override // defpackage.vs0, defpackage.zi0
    public final Object m() {
        return this.x;
    }

    @Override // defpackage.i2
    public final void o(h2 h2Var) {
        lm0 lm0VarV = this.z.a.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                q80 q80Var = ((l80) objArr[i2]).C.s;
                g60.s(q80Var);
                h2Var.g(q80Var);
                i2++;
            } while (i2 < i);
        }
    }

    @Override // defpackage.cl0
    public final void r(boolean z) {
        je0 je0VarZ0;
        s80 s80Var = this.z;
        je0 je0VarZ1 = s80Var.a().z0();
        if (Boolean.valueOf(z).equals(je0VarZ1 != null ? Boolean.valueOf(je0VarZ1.i) : null) || (je0VarZ0 = s80Var.a().z0()) == null) {
            return;
        }
        je0VarZ0.i = z;
    }

    @Override // defpackage.i2
    public final void requestLayout() {
        this.z.a.O(false);
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        a0();
        je0 je0VarZ0 = this.z.a().z0();
        g60.s(je0VarZ0);
        return je0VarZ0.y(i);
    }
}
