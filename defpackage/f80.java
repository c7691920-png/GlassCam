package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class f80 extends ok0 implements a {
    public hx q;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        return (dj0) this.q.e(ej0Var, zi0Var, new rk(j));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.q + ')';
    }
}
