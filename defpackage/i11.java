package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class i11 extends ok0 implements a {
    public q01 q;
    public boolean r;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        hm.s(j, Orientation.e);
        vs0 vs0VarB = zi0Var.b(rk.a(Integer.MAX_VALUE, rk.g(j), 5, j));
        int i = vs0VarB.d;
        int iH = rk.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = vs0VarB.e;
        int iG = rk.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = vs0VarB.d - i;
        q01 q01Var = this.q;
        or0 or0Var = q01Var.d;
        or0 or0Var2 = q01Var.a;
        or0Var.h(i3);
        r51 r51VarM = en0.m();
        ex exVarF = r51VarM != null ? r51VarM.f() : null;
        r51 r51VarS = en0.s(r51VarM);
        try {
            if (or0Var2.g() > i3) {
                or0Var2.h(i3);
            }
            en0.A(r51VarM, r51VarS, exVarF);
            this.q.b.h(i);
            return ej0Var.D(i, i2, rr.d, new hv0(this, i3, vs0VarB, 1));
        } catch (Throwable th) {
            en0.A(r51VarM, r51VarS, exVarF);
            throw th;
        }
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
        return zi0Var.c(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.a
    public final int e(he0 he0Var, zi0 zi0Var, int i) {
        return zi0Var.K(Integer.MAX_VALUE);
    }
}
