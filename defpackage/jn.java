package defpackage;

import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class jn implements h11 {
    public final s70 a;
    public final in b = new in(this);
    public final qm0 c = new qm0();
    public final qr0 d;
    public final qr0 e;
    public final qr0 f;

    /* JADX WARN: Multi-variable type inference failed */
    public jn(ex exVar) {
        this.a = (s70) exVar;
        Boolean bool = Boolean.FALSE;
        d2 d2Var = d2.M;
        this.d = wk0.E(bool, d2Var);
        this.e = wk0.E(bool, d2Var);
        this.f = wk0.E(bool, d2Var);
    }

    @Override // defpackage.h11
    public final Object a(MutatePriority mutatePriority, gx gxVar, il ilVar) {
        Object objX = wi0.x(new hn(this, mutatePriority, gxVar, null), ilVar);
        return objX == CoroutineSingletons.d ? objX : ie1.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ex, s70] */
    @Override // defpackage.h11
    public final float c(float f) {
        return ((Number) this.a.g(Float.valueOf(f))).floatValue();
    }

    @Override // defpackage.h11
    public final boolean e() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }
}
