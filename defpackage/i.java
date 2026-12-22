package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i extends z81 implements gx {
    public final /* synthetic */ dg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(dg dgVar, hl hlVar) {
        super(2, hlVar);
        this.h = dgVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        i iVar = (i) h((hl) obj2, (wl) obj);
        ie1 ie1Var = ie1.a;
        iVar.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new i(this.h, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        dg dgVar = this.h;
        if (dgVar.D == null) {
            a40 a40Var = new a40();
            ol0 ol0Var = dgVar.s;
            if (ol0Var != null) {
                yi0.y(dgVar.m0(), null, null, new c(ol0Var, a40Var, null), 3);
            }
            dgVar.D = a40Var;
        }
        return ie1.a;
    }
}
