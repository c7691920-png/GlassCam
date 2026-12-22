package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fe1 extends f01 {
    public final ThreadLocal h;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public fe1(pl plVar, il ilVar) {
        ge1 ge1Var = ge1.d;
        super(ilVar, plVar.c(ge1Var) == null ? plVar.u(ge1Var) : plVar);
        this.h = new ThreadLocal();
        if (ilVar.m().c(d2.s) instanceof rl) {
            return;
        }
        Object objU = f60.U(plVar, null);
        f60.K(plVar, objU);
        j0(plVar, objU);
    }

    public final boolean i0() {
        boolean z = this.threadLocalIsSet && this.h.get() == null;
        this.h.remove();
        return !z;
    }

    public final void j0(pl plVar, Object obj) {
        this.threadLocalIsSet = true;
        this.h.set(new er0(plVar, obj));
    }

    @Override // defpackage.f01, defpackage.a70
    public final void z(Object obj) {
        if (this.threadLocalIsSet) {
            er0 er0Var = (er0) this.h.get();
            if (er0Var != null) {
                f60.K((pl) er0Var.d, er0Var.e);
            }
            this.h.remove();
        }
        Object objM = vi1.M(obj);
        hl hlVar = this.g;
        pl plVarM = hlVar.m();
        Object objU = f60.U(plVarM, null);
        fe1 fe1VarG = objU != f60.t ? yi0.G(hlVar, plVarM, objU) : null;
        try {
            this.g.o(objM);
        } finally {
            if (fe1VarG == null || fe1VarG.i0()) {
                f60.K(plVarM, objU);
            }
        }
    }
}
