package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class iq extends zp {
    public c51 A;
    public Orientation B;
    public boolean C;
    public hx D;
    public hx E;
    public boolean F;

    @Override // defpackage.zp
    public final Object F0(xp xpVar, yp ypVar) {
        c51 c51Var = this.A;
        fq fqVar = new fq(xpVar, this, null);
        c51Var.getClass();
        Object objX = wi0.x(new a51(c51Var, fqVar, null), ypVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        ie1 ie1Var = ie1.a;
        if (objX != coroutineSingletons) {
            objX = ie1Var;
        }
        return objX == coroutineSingletons ? objX : ie1Var;
    }

    @Override // defpackage.zp
    public final void G0(long j) {
        if (!this.p || g60.p(this.D, eq.a)) {
            return;
        }
        yi0.y(m0(), null, null, new gq(this, j, null), 3);
    }

    @Override // defpackage.zp
    public final void H0(long j) {
        if (!this.p || g60.p(this.E, eq.b)) {
            return;
        }
        yi0.y(m0(), null, null, new hq(this, j, null), 3);
    }

    @Override // defpackage.zp
    public final boolean I0() {
        return this.C;
    }
}
