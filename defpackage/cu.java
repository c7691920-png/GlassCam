package defpackage;

import androidx.compose.foundation.layout.Direction;
import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class cu extends ok0 implements a {
    public Direction q;
    public float r;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        int iJ;
        int iH;
        int iG;
        int iN;
        if (!rk.d(j) || this.q == Direction.d) {
            iJ = rk.j(j);
            iH = rk.h(j);
        } else {
            iJ = vn0.n(Math.round(rk.h(j) * this.r), rk.j(j), rk.h(j));
            iH = iJ;
        }
        if (!rk.c(j) || this.q == Direction.e) {
            int i = rk.i(j);
            iG = rk.g(j);
            iN = i;
        } else {
            iN = vn0.n(Math.round(rk.g(j) * this.r), rk.i(j), rk.g(j));
            iG = iN;
        }
        vs0 vs0VarB = zi0Var.b(hm.a(iJ, iH, iN, iG));
        return ej0Var.D(vs0VarB.d, vs0VarB.e, rr.d, new u6(vs0VarB, 3));
    }
}
