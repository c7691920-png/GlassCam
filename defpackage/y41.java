package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y41 extends z81 implements hx {
    public /* synthetic */ long h;
    public final /* synthetic */ c51 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y41(c51 c51Var, hl hlVar) {
        super(3, hlVar);
        this.i = c51Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        long j = ((io0) obj2).a;
        y41 y41Var = new y41(this.i, (hl) obj3);
        y41Var.h = j;
        ie1 ie1Var = ie1.a;
        y41Var.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        long j = this.h;
        c51 c51Var = this.i;
        c51Var.n.h((c51Var.h ? c51Var.g.g() - io0.d(j) : io0.d(j)) - c51Var.m.g());
        return ie1.a;
    }
}
