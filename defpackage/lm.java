package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class lm implements vk0 {
    public static final lm d = new lm();
    public static final Choreographer e;

    static {
        fn fnVar = mo.a;
        e = (Choreographer) yi0.E(((r30) ui0.a).i, new km(2, null));
    }

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        return g60.J(this, olVar);
    }

    @Override // defpackage.vk0
    public final Object l(ex exVar, il ilVar) {
        pd pdVar = new pd(1, f60.t(ilVar));
        pdVar.r();
        t5 t5Var = new t5(pdVar, exVar);
        e.postFrameCallback(t5Var);
        pdVar.t(new h2(7, t5Var));
        return pdVar.q();
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        return g60.Q(this, olVar);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return gxVar.f(obj, this);
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        return g60.R(this, plVar);
    }
}
