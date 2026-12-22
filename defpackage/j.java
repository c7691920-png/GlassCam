package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j extends z81 implements gx {
    public final /* synthetic */ dg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(dg dgVar, hl hlVar) {
        super(2, hlVar);
        this.h = dgVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        j jVar = (j) h((hl) obj2, (wl) obj);
        ie1 ie1Var = ie1.a;
        jVar.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new j(this.h, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        dg dgVar = this.h;
        a40 a40Var = dgVar.D;
        if (a40Var != null) {
            b40 b40Var = new b40(a40Var);
            ol0 ol0Var = dgVar.s;
            if (ol0Var != null) {
                yi0.y(dgVar.m0(), null, null, new d(ol0Var, b40Var, null), 3);
            }
            dgVar.D = null;
        }
        return ie1.a;
    }
}
