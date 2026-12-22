package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a11 extends z81 implements gx {
    public /* synthetic */ Object h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a11(long j, hl hlVar) {
        super(2, hlVar);
        this.i = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        a11 a11Var = (a11) h((hl) obj2, (m11) obj);
        ie1 ie1Var = ie1.a;
        a11Var.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        a11 a11Var = new a11(this.i, hlVar);
        a11Var.h = obj;
        return a11Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        p11 p11Var = ((m11) this.h).a;
        p11.a(p11Var, p11Var.h, this.i, 1);
        return ie1.a;
    }
}
