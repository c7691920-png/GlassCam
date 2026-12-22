package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sx0 extends z81 implements gx {
    public /* synthetic */ Object h;
    public final /* synthetic */ vx0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx0(vx0 vx0Var, hl hlVar) {
        super(2, hlVar);
        this.i = vx0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((sx0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        sx0 sx0Var = new sx0(this.i, hlVar);
        sx0Var.h = obj;
        return sx0Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        wl wlVar = (wl) this.h;
        vx0 vx0Var = this.i;
        yi0.y(wlVar, null, null, new px0(vx0Var, null), 3);
        yi0.y(wlVar, null, null, new qx0(vx0Var, null), 3);
        return yi0.y(wlVar, null, null, new rx0(vx0Var, null), 3);
    }
}
