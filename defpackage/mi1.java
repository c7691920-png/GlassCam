package defpackage;

import androidx.compose.foundation.layout.Direction;
import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class mi1 extends ok0 implements a {
    public Direction q;
    public boolean r;
    public s70 s;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        Direction direction = this.q;
        Direction direction2 = Direction.d;
        int iJ = direction != direction2 ? 0 : rk.j(j);
        Direction direction3 = this.q;
        Direction direction4 = Direction.e;
        vs0 vs0VarB = zi0Var.b(hm.a(iJ, (this.q == direction2 || !this.r) ? rk.h(j) : Integer.MAX_VALUE, direction3 == direction4 ? rk.i(j) : 0, (this.q == direction4 || !this.r) ? rk.g(j) : Integer.MAX_VALUE));
        int iN = vn0.n(vs0VarB.d, rk.j(j), rk.h(j));
        int iN2 = vn0.n(vs0VarB.e, rk.i(j), rk.g(j));
        return ej0Var.D(iN, iN2, rr.d, new li1(this, iN, vs0VarB, iN2, ej0Var));
    }
}
