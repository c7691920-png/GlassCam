package defpackage;

import androidx.compose.animation.EnterExitState;

/* JADX INFO: loaded from: classes.dex */
public final class vc1 {
    public final Object a;
    public final Object b;

    public vc1(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public final boolean a(EnterExitState enterExitState, EnterExitState enterExitState2) {
        return enterExitState.equals(this.a) && enterExitState2.equals(this.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vc1) {
            vc1 vc1Var = (vc1) obj;
            if (g60.p(this.a, vc1Var.a)) {
                if (g60.p(this.b, vc1Var.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
