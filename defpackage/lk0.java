package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class lk0 extends ok0 implements zj, a {
    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        float f = 0;
        float fJ = vn0.j(((cp) od1.B(this, c60.a)).d, f);
        vs0 vs0VarB = zi0Var.b(j);
        boolean z = this.p && !Float.isNaN(fJ) && Float.compare(fJ, f) > 0;
        int iH = Float.isNaN(fJ) ? 0 : ej0Var.h(fJ);
        int iMax = z ? Math.max(vs0VarB.d, iH) : vs0VarB.d;
        int iMax2 = z ? Math.max(vs0VarB.e, iH) : vs0VarB.e;
        return ej0Var.D(iMax, iMax2, rr.d, new m50(iMax, vs0VarB, iMax2));
    }
}
