package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ev0 extends r51 {
    public final ex e;
    public int f;

    public ev0(int i, v51 v51Var, ex exVar) {
        super(i, v51Var);
        this.e = exVar;
        this.f = 1;
    }

    @Override // defpackage.r51
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (x51.b) {
            int i = this.d;
            if (i >= 0) {
                x51.u(i);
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
        this.f++;
    }

    @Override // defpackage.r51
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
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
        x51.d(this);
        return new zm0(this.b, this.a, x51.l(exVar, this.e, true), this);
    }
}
