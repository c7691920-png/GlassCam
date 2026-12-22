package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class q01 implements h11 {
    public static final q7 i;
    public final or0 a;
    public float e;
    public final or0 b = go0.k(0);
    public final ol0 c = new ol0();
    public final or0 d = go0.k(Integer.MAX_VALUE);
    public final jn f = new jn(new h2(24, this));
    public final xn g = wk0.u(new p01(this, 1));
    public final xn h = wk0.u(new p01(this, 0));

    static {
        wz0 wz0Var = wz0.x;
        yz0 yz0Var = yz0.q;
        int i2 = vz0.a;
        i = new q7(16, wz0Var, yz0Var);
    }

    public q01(int i2) {
        this.a = go0.k(i2);
    }

    @Override // defpackage.h11
    public final Object a(MutatePriority mutatePriority, gx gxVar, il ilVar) {
        Object objA = this.f.a(mutatePriority, gxVar, ilVar);
        return objA == CoroutineSingletons.d ? objA : ie1.a;
    }

    @Override // defpackage.h11
    public final boolean b() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // defpackage.h11
    public final float c(float f) {
        return this.f.c(f);
    }

    @Override // defpackage.h11
    public final boolean d() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.h11
    public final boolean e() {
        return this.f.e();
    }
}
