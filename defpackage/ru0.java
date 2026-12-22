package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ru0 extends o implements su0, le {
    public final ab g;

    public ru0(pl plVar, ab abVar) {
        super(plVar, true);
        this.g = abVar;
    }

    @Override // defpackage.a70
    public final void C(CancellationException cancellationException) {
        this.g.i(cancellationException, true);
        A(cancellationException);
    }

    @Override // defpackage.a70, defpackage.r60
    public final void a(CancellationException cancellationException) {
        Object obj = a70.d.get(this);
        if (obj instanceof di) {
            return;
        }
        if ((obj instanceof z60) && ((z60) obj).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new s60(E(), null, this);
        }
        C(cancellationException);
    }

    @Override // defpackage.gv0
    public final Object d(z81 z81Var) {
        return this.g.d(z81Var);
    }

    @Override // defpackage.o21
    public final Object f(hl hlVar, Object obj) {
        return this.g.f(hlVar, obj);
    }

    @Override // defpackage.o
    public final void f0(Throwable th, boolean z) {
        if (this.g.i(th, false) || z) {
            return;
        }
        vi1.A(this.f, th);
    }

    @Override // defpackage.o
    public final void g0(Object obj) {
        this.g.i(null, false);
    }

    @Override // defpackage.gv0
    public final ya iterator() {
        ab abVar = this.g;
        abVar.getClass();
        return new ya(abVar);
    }

    @Override // defpackage.gv0
    public final Object j() {
        return this.g.j();
    }

    @Override // defpackage.o21
    public final Object n(Object obj) {
        return this.g.n(obj);
    }
}
