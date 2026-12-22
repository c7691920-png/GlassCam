package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y20 extends fm0 {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public y20(int i, v51 v51Var) {
        ex w20Var;
        synchronized (x51.b) {
            ?? r1 = x51.h;
            g60.v(r1, "<this>");
            w20Var = (ex) (r1.size() == 1 ? r1.get(0) : null);
            w20Var = w20Var == null ? new w20(0, r1) : w20Var;
        }
        super(i, v51Var, null, w20Var);
    }

    @Override // defpackage.fm0
    public final fm0 B(ex exVar, ex exVar2) {
        return (fm0) ((r51) x51.f(new w51(0, new x20(exVar, exVar2, 0))));
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void c() {
        synchronized (x51.b) {
            int i = this.d;
            if (i >= 0) {
                x51.u(i);
                this.d = -1;
            }
        }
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
        x51.a();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final r51 t(ex exVar) {
        return (r51) x51.f(new w51(0, new h2(11, exVar)));
    }

    @Override // defpackage.fm0
    public final vn0 v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
