package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zm0 extends r51 {
    public final ex e;
    public final r51 f;

    public zm0(int i, v51 v51Var, ex exVar, r51 r51Var) {
        super(i, v51Var);
        this.e = exVar;
        this.f = r51Var;
        r51Var.k();
    }

    @Override // defpackage.r51
    public final void c() {
        if (this.c) {
            return;
        }
        int i = this.b;
        r51 r51Var = this.f;
        if (i != r51Var.d()) {
            a();
        }
        r51Var.l();
        this.c = true;
        synchronized (x51.b) {
            int i2 = this.d;
            if (i2 >= 0) {
                x51.u(i2);
                this.d = -1;
            }
        }
    }

    @Override // defpackage.r51
    public final ex f() {
        return this.e;
    }

    @Override // defpackage.r51
    public final boolean g() {
        return true;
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
    }

    @Override // defpackage.r51
    public final void n(u71 u71Var) {
        p7 p7Var = x51.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.r51
    public final r51 t(ex exVar) {
        return new zm0(this.b, this.a, x51.l(exVar, this.e, true), this.f);
    }
}
