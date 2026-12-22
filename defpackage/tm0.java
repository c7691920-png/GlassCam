package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class tm0 implements nd, tg1 {
    public final pd d;
    public final Object e;
    public final /* synthetic */ um0 f;

    public tm0(um0 um0Var, pd pdVar, Object obj) {
        this.f = um0Var;
        this.d = pdVar;
        this.e = obj;
    }

    @Override // defpackage.nd
    public final void B(Object obj) {
        this.d.B(obj);
    }

    @Override // defpackage.nd
    public final boolean G(Throwable th) {
        return this.d.G(th);
    }

    @Override // defpackage.tg1
    public final void a(s11 s11Var, int i) {
        this.d.a(s11Var, i);
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.d.h;
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        this.d.o(obj);
    }

    @Override // defpackage.nd
    public final void w(Object obj, hx hxVar) {
        ie1 ie1Var = ie1.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = um0.g;
        um0 um0Var = this.f;
        atomicReferenceFieldUpdater.set(um0Var, this.e);
        ed edVar = new ed(4, um0Var, this);
        pd pdVar = this.d;
        pdVar.C(ie1Var, pdVar.f, new od(0, edVar));
    }

    @Override // defpackage.nd
    public final jr y(Object obj, hx hxVar) {
        um0 um0Var = this.f;
        xa xaVar = new xa(1, um0Var, this);
        jr jrVarY = this.d.y((ie1) obj, xaVar);
        if (jrVarY != null) {
            um0.g.set(um0Var, this.e);
        }
        return jrVarY;
    }
}
