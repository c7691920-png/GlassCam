package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class m9 extends ok0 implements a {
    public ex q;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        vs0 vs0VarB = zi0Var.b(j);
        return ej0Var.D(vs0VarB.d, vs0VarB.e, rr.d, new f4(6, vs0VarB, this));
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.q + ')';
    }
}
