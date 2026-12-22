package defpackage;

import androidx.compose.animation.EnterExitState;
import androidx.compose.ui.node.a;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class cs extends ok0 implements a {
    public ad1 q;
    public uc1 r;
    public uc1 s;
    public ds t;
    public ns u;
    public cx v;
    public wr w;
    public long x = y6.a;
    public j9 y;
    public final bs z;

    public cs(ad1 ad1Var, uc1 uc1Var, uc1 uc1Var2, ds dsVar, ns nsVar, cx cxVar, wr wrVar) {
        this.q = ad1Var;
        this.r = uc1Var;
        this.s = uc1Var2;
        this.t = dsVar;
        this.u = nsVar;
        this.v = cxVar;
        this.w = wrVar;
        hm.b(0, 0, 15);
        this.z = new bs(this, 0);
        new bs(this, 1);
    }

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        long jA;
        tc1 tc1VarA = null;
        if (this.q.c() == this.q.d.getValue()) {
            this.y = null;
        } else if (this.y == null) {
            j9 j9VarY0 = y0();
            if (j9VarY0 == null) {
                j9VarY0 = d2.e;
            }
            this.y = j9VarY0;
        }
        boolean z = ej0Var.z();
        rr rrVar = rr.d;
        if (z) {
            vs0 vs0VarB = zi0Var.b(j);
            long jL = wi0.l(vs0VarB.d, vs0VarB.e);
            this.x = jL;
            return ej0Var.D((int) (jL >> 32), (int) (4294967295L & jL), rrVar, new u6(vs0VarB, 1));
        }
        if (!((Boolean) this.v.a()).booleanValue()) {
            vs0 vs0VarB2 = zi0Var.b(j);
            return ej0Var.D(vs0VarB2.d, vs0VarB2.e, rrVar, new u6(vs0VarB2, 2));
        }
        wr wrVar = this.w;
        uc1 uc1Var = wrVar.a;
        ds dsVar = wrVar.c;
        ns nsVar = wrVar.d;
        tc1 tc1VarA2 = uc1Var != null ? uc1Var.a(new xr(dsVar, nsVar, 0), new xr(dsVar, nsVar, 1)) : null;
        wrVar.b.c();
        a6 a6Var = new a6(tc1VarA2, (Object) null, (Object) null, 3);
        vs0 vs0VarB3 = zi0Var.b(j);
        long jL2 = wi0.l(vs0VarB3.d, vs0VarB3.e);
        long j2 = !z50.a(this.x, y6.a) ? this.x : jL2;
        uc1 uc1Var2 = this.r;
        if (uc1Var2 != null) {
            tc1VarA = uc1Var2.a(this.z, new as(this, j2, 0));
        }
        if (tc1VarA != null) {
            jL2 = ((z50) tc1VarA.getValue()).a;
        }
        long jX = hm.x(j, jL2);
        uc1 uc1Var3 = this.s;
        long j3 = uc1Var3 != null ? ((s50) uc1Var3.a(i1.B, new as(this, j2, 1)).getValue()).a : 0L;
        j9 j9Var = this.y;
        if (j9Var != null) {
            jA = j9Var.a(j2, jX, LayoutDirection.d);
        } else {
            jA = 0;
        }
        return ej0Var.D((int) (jX >> 32), (int) (4294967295L & jX), rrVar, new q9(vs0VarB3, s50.c(jA, 0L), j3, a6Var, 1));
    }

    @Override // androidx.compose.ui.node.a
    public final int a(he0 he0Var, zi0 zi0Var, int i) {
        return zi0Var.H(i);
    }

    @Override // androidx.compose.ui.node.a
    public final int b(he0 he0Var, zi0 zi0Var, int i) {
        return zi0Var.y(i);
    }

    @Override // androidx.compose.ui.node.a
    public final int d(he0 he0Var, zi0 zi0Var, int i) {
        return zi0Var.c(i);
    }

    @Override // androidx.compose.ui.node.a
    public final int e(he0 he0Var, zi0 zi0Var, int i) {
        return zi0Var.K(i);
    }

    @Override // defpackage.ok0
    public final void q0() {
        this.x = y6.a;
    }

    public final j9 y0() {
        this.q.f().a(EnterExitState.d, EnterExitState.e);
        return null;
    }
}
