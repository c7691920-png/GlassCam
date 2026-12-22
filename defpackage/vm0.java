package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vm0 extends rl implements ln {
    public final /* synthetic */ ln f;
    public final rl g;
    public final String h;

    /* JADX WARN: Multi-variable type inference failed */
    public vm0(rl rlVar, String str) {
        ln lnVar = rlVar instanceof ln ? (ln) rlVar : null;
        this.f = lnVar == null ? sm.a : lnVar;
        this.g = rlVar;
        this.h = str;
    }

    @Override // defpackage.ln
    public final void d(long j, pd pdVar) {
        this.f.d(j, pdVar);
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        this.g.f(plVar, runnable);
    }

    @Override // defpackage.rl
    public final boolean i(pl plVar) {
        return this.g.i(plVar);
    }

    @Override // defpackage.rl
    public final String toString() {
        return this.h;
    }
}
