package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ux0 extends z81 implements gx {
    public /* synthetic */ Object h;
    public final /* synthetic */ vx0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux0(vx0 vx0Var, hl hlVar) {
        super(2, hlVar);
        this.i = vx0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ux0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ux0 ux0Var = new ux0(this.i, hlVar);
        ux0Var.h = obj;
        return ux0Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        return yi0.y((wl) this.h, null, null, new tx0(this.i, null), 3);
    }
}
