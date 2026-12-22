package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dd1 extends fm0 {
    public final fm0 o;
    public final boolean p;
    public final boolean q;
    public ex r;
    public ex s;
    public final long t;

    public dd1(fm0 fm0Var, ex exVar, ex exVar2, boolean z, boolean z2) {
        ex exVarI;
        ex exVarF;
        super(0, v51.h, x51.l(exVar, (fm0Var == null || (exVarF = fm0Var.f()) == null) ? ((y20) x51.i.get()).e : exVarF, z), x51.b(exVar2, (fm0Var == null || (exVarI = fm0Var.i()) == null) ? ((y20) x51.i.get()).f : exVarI));
        this.o = fm0Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = wi0.y();
    }

    @Override // defpackage.fm0
    public final void A(em0 em0Var) {
        hl0.n();
        throw null;
    }

    @Override // defpackage.fm0
    public final fm0 B(ex exVar, ex exVar2) {
        ex exVarL = x51.l(exVar, this.r, true);
        ex exVarB = x51.b(exVar2, this.s);
        return !this.p ? new dd1(C().B(null, exVarB), exVarL, exVarB, false, true) : C().B(exVarL, exVarB);
    }

    public final fm0 C() {
        fm0 fm0Var = this.o;
        return fm0Var == null ? (fm0) x51.i.get() : fm0Var;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void c() {
        fm0 fm0Var;
        this.c = true;
        if (!this.q || (fm0Var = this.o) == null) {
            return;
        }
        fm0Var.c();
    }

    @Override // defpackage.r51
    public final int d() {
        return C().d();
    }

    @Override // defpackage.r51
    public final v51 e() {
        return C().e();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final ex f() {
        return this.r;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final boolean g() {
        return C().g();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final int h() {
        return C().h();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final ex i() {
        return this.s;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void k() {
        hl0.n();
        throw null;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void l() {
        hl0.n();
        throw null;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void m() {
        C().m();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void n(u71 u71Var) {
        C().n(u71Var);
    }

    @Override // defpackage.r51
    public final void q(int i) {
        hl0.n();
        throw null;
    }

    @Override // defpackage.r51
    public final void r(v51 v51Var) {
        hl0.n();
        throw null;
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void s(int i) {
        C().s(i);
    }

    @Override // defpackage.fm0, defpackage.r51
    public final r51 t(ex exVar) {
        ex exVarL = x51.l(exVar, this.r, true);
        return !this.p ? x51.h(C().t(null), exVarL, true) : C().t(exVarL);
    }

    @Override // defpackage.fm0
    public final vn0 v() {
        return C().v();
    }

    @Override // defpackage.fm0
    public final em0 w() {
        return C().w();
    }

    @Override // defpackage.fm0
    /* JADX INFO: renamed from: x */
    public final ex f() {
        return this.r;
    }
}
