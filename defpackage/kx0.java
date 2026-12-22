package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kx0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ lx0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx0(lx0 lx0Var, int i) {
        super(1);
        this.e = i;
        this.f = lx0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                lx0 lx0Var = this.f;
                return Double.valueOf(lx0Var.n.b(vn0.l(dDoubleValue, lx0Var.e, lx0Var.f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                lx0 lx0Var2 = this.f;
                return Double.valueOf(vn0.l(lx0Var2.k.b(dDoubleValue2), lx0Var2.e, lx0Var2.f));
        }
    }
}
