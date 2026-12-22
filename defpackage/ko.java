package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ko extends pa1 {
    public int f;

    public ko(int i) {
        super(0L, false);
        this.f = i;
    }

    public void b(CancellationException cancellationException) {
    }

    public abstract hl c();

    public Throwable d(Object obj) {
        di diVar = obj instanceof di ? (di) obj : null;
        if (diVar != null) {
            return diVar.a;
        }
        return null;
    }

    public Object e(Object obj) {
        return obj;
    }

    public final void f(Throwable th) {
        vi1.A(c().m(), new yl("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            hl hlVarC = c();
            g60.t(hlVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            io ioVar = (io) hlVarC;
            il ilVar = ioVar.h;
            Object obj = ioVar.j;
            pl plVarM = ilVar.m();
            Object objU = f60.U(plVarM, obj);
            r60 r60Var = null;
            fe1 fe1VarG = objU != f60.t ? yi0.G(ilVar, plVarM, objU) : null;
            try {
                pl plVarM2 = ilVar.m();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null && od1.J(this.f)) {
                    r60Var = (r60) plVarM2.c(d2.B);
                }
                if (r60Var != null && !r60Var.b()) {
                    CancellationException cancellationExceptionG = r60Var.g();
                    b(cancellationExceptionG);
                    ilVar.o(k2.m(cancellationExceptionG));
                } else if (thD != null) {
                    ilVar.o(k2.m(thD));
                } else {
                    ilVar.o(e(objG));
                }
            } finally {
                if (fe1VarG == null || fe1VarG.i0()) {
                    f60.K(plVarM, objU);
                }
            }
        } catch (Throwable th) {
            f(th);
        }
    }
}
