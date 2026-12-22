package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x41 extends z81 implements hx {
    public final /* synthetic */ c51 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x41(c51 c51Var, hl hlVar) {
        super(3, hlVar);
        this.h = c51Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).floatValue();
        x41 x41Var = new x41(this.h, (hl) obj3);
        ie1 ie1Var = ie1.a;
        x41Var.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        this.h.l.a();
        return ie1.a;
    }
}
