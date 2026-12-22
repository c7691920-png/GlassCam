package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class zq0 extends ok0 implements a {
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        int iH = ej0Var.h(this.s) + ej0Var.h(this.q);
        int iH2 = ej0Var.h(this.t) + ej0Var.h(this.r);
        vs0 vs0VarB = zi0Var.b(hm.W(j, -iH, -iH2));
        return ej0Var.D(hm.z(j, vs0VarB.d + iH), hm.y(j, vs0VarB.e + iH2), rr.d, new a6(this, vs0VarB, ej0Var, 6));
    }
}
