package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class io extends ko implements xl, hl {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(io.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final rl g;
    public final il h;
    public Object i;
    public final Object j;

    public io(rl rlVar, il ilVar) {
        super(-1);
        this.g = rlVar;
        this.h = ilVar;
        this.i = wi0.c;
        this.j = f60.N(ilVar.m());
    }

    @Override // defpackage.ko
    public final hl c() {
        return this;
    }

    @Override // defpackage.ko
    public final Object g() {
        Object obj = this.i;
        this.i = wi0.c;
        return obj;
    }

    @Override // defpackage.xl
    public final xl i() {
        return this.h;
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.h.m();
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        Throwable thA = fx0.a(obj);
        Object diVar = thA == null ? obj : new di(thA, false);
        il ilVar = this.h;
        pl plVarM = ilVar.m();
        rl rlVar = this.g;
        if (rlVar.i(plVarM)) {
            this.i = diVar;
            this.f = 0;
            rlVar.f(ilVar.m(), this);
            return;
        }
        js jsVarA = ac1.a();
        if (jsVarA.x()) {
            this.i = diVar;
            this.f = 0;
            jsVarA.n(this);
            return;
        }
        jsVarA.w(true);
        try {
            pl plVarM2 = ilVar.m();
            Object objU = f60.U(plVarM2, this.j);
            try {
                ilVar.o(obj);
                f60.K(plVarM2, objU);
                while (jsVarA.z()) {
                }
            } catch (Throwable th) {
                f60.K(plVarM2, objU);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2);
            } finally {
                jsVarA.m(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.g + ", " + hm.g0(this.h) + ']';
    }
}
