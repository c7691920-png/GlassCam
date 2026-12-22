package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r80 extends vs0 implements zi0, i2, cl0 {
    public float A;
    public boolean B;
    public ex C;
    public float E;
    public final z2 F;
    public boolean G;
    public final /* synthetic */ s80 H;
    public boolean i;
    public boolean l;
    public boolean m;
    public ex p;
    public float q;
    public Object s;
    public boolean t;
    public boolean u;
    public boolean y;
    public int j = Integer.MAX_VALUE;
    public int k = Integer.MAX_VALUE;
    public LayoutNode$UsageByParent n = LayoutNode$UsageByParent.f;
    public long o = 0;
    public boolean r = true;
    public final m80 v = new m80(this, 0);
    public final lm0 w = new lm0(new r80[16]);
    public boolean x = true;
    public final b z = new b(6, this);
    public long D = 0;

    public r80(s80 s80Var) {
        this.H = s80Var;
        this.F = new z2(8, s80Var, this);
    }

    @Override // defpackage.i2
    public final e50 B() {
        return (e50) this.H.a.B.c;
    }

    @Override // defpackage.i2
    public final void G() {
        l80.R(this.H.a, false, 7);
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        b0();
        return this.H.a().H(i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        b0();
        return this.H.a().K(i);
    }

    @Override // defpackage.vs0
    public final void R(long j, float f, ex exVar) {
        us0 placementScope;
        this.u = true;
        boolean zA = s50.a(j, this.o);
        s80 s80Var = this.H;
        if (!zA || this.G) {
            if (s80Var.m || s80Var.l || this.G) {
                s80Var.e = true;
                this.G = false;
            }
            a0();
        }
        if (g60.O(s80Var.a)) {
            un0 un0Var = s80Var.a().q;
            l80 l80Var = s80Var.a;
            if (un0Var == null || (placementScope = un0Var.l) == null) {
                placementScope = o80.a(l80Var).getPlacementScope();
            }
            q80 q80Var = s80Var.s;
            g60.s(q80Var);
            l80 l80VarS = l80Var.s();
            if (l80VarS != null) {
                l80VarS.C.j = 0;
            }
            q80Var.k = Integer.MAX_VALUE;
            us0.d(placementScope, q80Var, (int) (j >> 32), (int) (4294967295L & j));
        }
        q80 q80Var2 = s80Var.s;
        if (q80Var2 == null || q80Var2.m) {
            g0(j, f, exVar);
        } else {
            g60.Z("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    public final List U() {
        s80 s80Var = this.H;
        s80Var.a.Y();
        boolean z = this.x;
        lm0 lm0Var = this.w;
        if (!z) {
            return lm0Var.f();
        }
        l80 l80Var = s80Var.a;
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (lm0Var.f <= i2) {
                    lm0Var.b(l80Var2.C.r);
                } else {
                    r80 r80Var = l80Var2.C.r;
                    Object[] objArr2 = lm0Var.d;
                    Object obj = objArr2[i2];
                    objArr2[i2] = r80Var;
                }
                i2++;
            } while (i2 < i);
        }
        lm0Var.o(((im0) l80Var.n()).d.f, lm0Var.f);
        this.x = false;
        return lm0Var.f();
    }

    public final void W() {
        boolean z = this.t;
        this.t = true;
        l80 l80Var = this.H.a;
        if (!z) {
            s80 s80Var = l80Var.C;
            if (s80Var.d) {
                l80.R(l80Var, true, 6);
            } else if (s80Var.g) {
                l80.P(l80Var, true, 6);
            }
        }
        xj xjVar = l80Var.B;
        un0 un0Var = ((e50) xjVar.c).p;
        for (un0 un0Var2 = (un0) xjVar.d; !g60.p(un0Var2, un0Var) && un0Var2 != null; un0Var2 = un0Var2.p) {
            if (un0Var2.F) {
                un0Var2.H0();
            }
        }
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (l80Var2.t() != Integer.MAX_VALUE) {
                    l80Var2.C.r.W();
                    l80.S(l80Var2);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void Z() {
        if (this.t) {
            int i = 0;
            this.t = false;
            s80 s80Var = this.H;
            xj xjVar = s80Var.a.B;
            un0 un0Var = ((e50) xjVar.c).p;
            for (un0 un0Var2 = (un0) xjVar.d; !g60.p(un0Var2, un0Var) && un0Var2 != null; un0Var2 = un0Var2.p) {
                if (un0Var2.G != null) {
                    un0Var2.T0(null, false);
                    un0Var2.o.Q(false);
                }
            }
            lm0 lm0VarV = s80Var.a.v();
            int i2 = lm0VarV.f;
            if (i2 > 0) {
                Object[] objArr = lm0VarV.d;
                do {
                    ((l80) objArr[i]).C.r.Z();
                    i++;
                } while (i < i2);
            }
        }
    }

    @Override // defpackage.i2
    public final m80 a() {
        return this.v;
    }

    public final void a0() {
        lm0 lm0VarV;
        int i;
        s80 s80Var = this.H;
        if (s80Var.n <= 0 || (i = (lm0VarV = s80Var.a.v()).f) <= 0) {
            return;
        }
        Object[] objArr = lm0VarV.d;
        int i2 = 0;
        do {
            l80 l80Var = (l80) objArr[i2];
            s80 s80Var2 = l80Var.C;
            if ((s80Var2.l || s80Var2.m) && !s80Var2.e) {
                l80Var.Q(false);
            }
            s80Var2.r.a0();
            i2++;
        } while (i2 < i);
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        s80 s80Var = this.H;
        l80 l80Var = s80Var.a;
        LayoutNode$UsageByParent layoutNode$UsageByParent2 = l80Var.y;
        LayoutNode$UsageByParent layoutNode$UsageByParent3 = LayoutNode$UsageByParent.f;
        if (layoutNode$UsageByParent2 == layoutNode$UsageByParent3) {
            l80Var.d();
        }
        if (g60.O(s80Var.a)) {
            q80 q80Var = s80Var.s;
            g60.s(q80Var);
            q80Var.l = layoutNode$UsageByParent3;
            q80Var.b(j);
        }
        l80 l80Var2 = s80Var.a;
        l80 l80VarS = l80Var2.s();
        if (l80VarS == null) {
            this.n = layoutNode$UsageByParent3;
        } else {
            if (this.n != layoutNode$UsageByParent3 && !l80Var2.A) {
                g60.Z("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            s80 s80Var2 = l80VarS.C;
            int iOrdinal = s80Var2.c.ordinal();
            if (iOrdinal == 0) {
                layoutNode$UsageByParent = LayoutNode$UsageByParent.d;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + s80Var2.c);
                }
                layoutNode$UsageByParent = LayoutNode$UsageByParent.e;
            }
            this.n = layoutNode$UsageByParent;
        }
        h0(j);
        return this;
    }

    public final void b0() {
        LayoutNode$UsageByParent layoutNode$UsageByParent;
        s80 s80Var = this.H;
        l80.R(s80Var.a, false, 7);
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

    @Override // defpackage.zi0
    public final int c(int i) {
        b0();
        return this.H.a().c(i);
    }

    @Override // defpackage.i2
    public final i2 d() {
        s80 s80Var;
        l80 l80VarS = this.H.a.s();
        if (l80VarS == null || (s80Var = l80VarS.C) == null) {
            return null;
        }
        return s80Var.r;
    }

    @Override // defpackage.i2
    public final void e() {
        lm0 lm0VarV;
        int i;
        boolean zH0;
        this.y = true;
        m80 m80Var = this.v;
        m80Var.h();
        s80 s80Var = this.H;
        boolean z = s80Var.e;
        l80 l80Var = s80Var.a;
        if (z && (i = (lm0VarV = l80Var.v()).f) > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                s80 s80Var2 = l80Var2.C;
                if (s80Var2.d) {
                    r80 r80Var = s80Var2.r;
                    if (r80Var.n == LayoutNode$UsageByParent.d) {
                        rk rkVar = r80Var.l ? new rk(r80Var.g) : null;
                        if (rkVar != null) {
                            if (l80Var2.y == LayoutNode$UsageByParent.f) {
                                l80Var2.d();
                            }
                            zH0 = l80Var2.C.r.h0(rkVar.a);
                        } else {
                            zH0 = false;
                        }
                        if (zH0) {
                            l80.R(l80Var, false, 7);
                        }
                    }
                }
                i2++;
            } while (i2 < i);
        }
        if (s80Var.f || (!B().k && s80Var.e)) {
            s80Var.e = false;
            LayoutNode$LayoutState layoutNode$LayoutState = s80Var.c;
            s80Var.c = LayoutNode$LayoutState.f;
            s80Var.e(false);
            xq0 snapshotObserver = o80.a(l80Var).getSnapshotObserver();
            snapshotObserver.a(l80Var, snapshotObserver.e, this.z);
            s80Var.c = layoutNode$LayoutState;
            if (B().k && s80Var.l) {
                requestLayout();
            }
            s80Var.f = false;
        }
        if (m80Var.b && m80Var.e()) {
            m80Var.g();
        }
        this.y = false;
    }

    public final void f0() {
        this.B = true;
        s80 s80Var = this.H;
        l80 l80VarS = s80Var.a.s();
        float f = B().A;
        xj xjVar = s80Var.a.B;
        un0 un0Var = (un0) xjVar.d;
        while (un0Var != ((e50) xjVar.c)) {
            g60.t(un0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            h80 h80Var = (h80) un0Var;
            f += h80Var.A;
            un0Var = h80Var.p;
        }
        if (f != this.A) {
            this.A = f;
            if (l80VarS != null) {
                l80VarS.J();
            }
            if (l80VarS != null) {
                l80VarS.y();
            }
        }
        if (!this.t) {
            if (l80VarS != null) {
                l80VarS.y();
            }
            W();
            if (this.i && l80VarS != null) {
                l80VarS.Q(false);
            }
        }
        if (l80VarS == null) {
            this.k = 0;
        } else if (!this.i) {
            s80 s80Var2 = l80VarS.C;
            if (s80Var2.c == LayoutNode$LayoutState.f) {
                if (this.k != Integer.MAX_VALUE) {
                    g60.Z("Place was called on a node which was placed already");
                    throw null;
                }
                int i = s80Var2.k;
                this.k = i;
                s80Var2.k = i + 1;
            }
        }
        e();
    }

    @Override // defpackage.i2
    public final boolean g() {
        return this.t;
    }

    public final void g0(long j, float f, ex exVar) {
        s80 s80Var = this.H;
        l80 l80Var = s80Var.a;
        if (l80Var.L) {
            g60.Y("place is called on a deactivated node");
            throw null;
        }
        s80Var.c = LayoutNode$LayoutState.f;
        this.o = j;
        this.q = f;
        this.p = exVar;
        this.m = true;
        this.B = false;
        vq0 vq0VarA = o80.a(l80Var);
        if (s80Var.e || !this.t) {
            this.v.e = false;
            s80Var.d(false);
            this.C = exVar;
            this.D = j;
            this.E = f;
            xq0 snapshotObserver = vq0VarA.getSnapshotObserver();
            snapshotObserver.a(s80Var.a, snapshotObserver.f, this.F);
        } else {
            un0 un0VarA = s80Var.a();
            un0VarA.O0(s50.c(j, un0VarA.h), f, exVar);
            f0();
        }
        s80Var.c = LayoutNode$LayoutState.h;
    }

    public final boolean h0(long j) {
        s80 s80Var = this.H;
        l80 l80Var = s80Var.a;
        if (l80Var.L) {
            g60.Y("measure is called on a deactivated node");
            throw null;
        }
        vq0 vq0VarA = o80.a(l80Var);
        l80 l80Var2 = s80Var.a;
        l80 l80VarS = l80Var2.s();
        boolean z = true;
        l80Var2.A = l80Var2.A || (l80VarS != null && l80VarS.A);
        if (!l80Var2.C.d && rk.b(this.g, j)) {
            ((AndroidComposeView) vq0VarA).k(l80Var2, false);
            l80Var2.T();
            return false;
        }
        this.v.d = false;
        lm0 lm0VarV = l80Var2.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                ((l80) objArr[i2]).C.r.v.getClass();
                i2++;
            } while (i2 < i);
        }
        this.l = true;
        long j2 = s80Var.a().f;
        T(j);
        LayoutNode$LayoutState layoutNode$LayoutState = s80Var.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.h;
        if (layoutNode$LayoutState != layoutNode$LayoutState2) {
            g60.Z("layout state is not idle before measure starts");
            throw null;
        }
        LayoutNode$LayoutState layoutNode$LayoutState3 = LayoutNode$LayoutState.d;
        s80Var.c = layoutNode$LayoutState3;
        s80Var.d = false;
        s80Var.t = j;
        xq0 snapshotObserver = o80.a(l80Var2).getSnapshotObserver();
        snapshotObserver.a(l80Var2, snapshotObserver.c, s80Var.u);
        if (s80Var.c == layoutNode$LayoutState3) {
            s80Var.e = true;
            s80Var.f = true;
            s80Var.c = layoutNode$LayoutState2;
        }
        if (z50.a(s80Var.a().f, j2) && s80Var.a().d == this.d && s80Var.a().e == this.e) {
            z = false;
        }
        S(wi0.l(s80Var.a().d, s80Var.a().e));
        return z;
    }

    @Override // defpackage.vs0, defpackage.zi0
    public final Object m() {
        return this.s;
    }

    @Override // defpackage.i2
    public final void o(h2 h2Var) {
        lm0 lm0VarV = this.H.a.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                h2Var.g(((l80) objArr[i2]).C.r);
                i2++;
            } while (i2 < i);
        }
    }

    @Override // defpackage.cl0
    public final void r(boolean z) {
        s80 s80Var = this.H;
        boolean z2 = s80Var.a().i;
        if (z != z2) {
            s80Var.a().i = z2;
            this.G = true;
        }
    }

    @Override // defpackage.i2
    public final void requestLayout() {
        this.H.a.Q(false);
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        b0();
        return this.H.a().y(i);
    }
}
