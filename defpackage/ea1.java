package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ea1 extends z81 implements gx {
    public final /* synthetic */ hu0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(hu0 hu0Var, hl hlVar) {
        super(2, hlVar);
        this.h = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ea1 ea1Var = (ea1) h((hl) obj2, (wl) obj);
        ie1 ie1Var = ie1.a;
        ea1Var.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ea1(this.h, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        hu0 hu0Var = this.h;
        hu0Var.e = true;
        hu0Var.g.d(null);
        return ie1.a;
    }
}
