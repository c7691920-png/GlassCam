package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ed1 extends r51 {
    public final r51 e;
    public final boolean f;
    public ex g;
    public final long h;

    public ed1(r51 r51Var, ex exVar, boolean z) {
        ex exVarF;
        super(0, v51.h);
        this.e = r51Var;
        this.f = z;
        this.g = x51.l(exVar, (r51Var == null || (exVarF = r51Var.f()) == null) ? ((y20) x51.i.get()).e : exVarF, false);
        this.h = wi0.y();
    }

    @Override // defpackage.r51
    public final void c() {
        r51 r51Var;
        this.c = true;
        if (!this.f || (r51Var = this.e) == null) {
            return;
        }
        r51Var.c();
    }

    @Override // defpackage.r51
    public final int d() {
        return u().d();
    }

    @Override // defpackage.r51
    public final v51 e() {
        return u().e();
    }

    @Override // defpackage.r51
    public final ex f() {
        return this.g;
    }

    @Override // defpackage.r51
    public final boolean g() {
        return u().g();
    }

    @Override // defpackage.r51
    public final ex i() {
        return null;
    }

    @Override // defpackage.r51
    public final void k() {
        hl0.n();
        throw null;
    }

    @Override // defpackage.r51
    public final void l() {
        hl0.n();
        throw null;
    }

    @Override // defpackage.r51
    public final void m() {
        u().m();
    }

    @Override // defpackage.r51
    public final void n(u71 u71Var) {
        u().n(u71Var);
    }

    @Override // defpackage.r51
    public final r51 t(ex exVar) {
        return x51.h(u().t(null), x51.l(exVar, this.g, true), true);
    }

    public final r51 u() {
        r51 r51Var = this.e;
        return r51Var == null ? (r51) x51.i.get() : r51Var;
    }
}
