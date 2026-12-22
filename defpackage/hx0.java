package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hx0 implements ap {
    public final /* synthetic */ int a;
    public final /* synthetic */ lx0 b;

    public /* synthetic */ hx0(lx0 lx0Var, int i) {
        this.a = i;
        this.b = lx0Var;
    }

    @Override // defpackage.ap
    public final double b(double d) {
        switch (this.a) {
            case 0:
                lx0 lx0Var = this.b;
                return vn0.l(lx0Var.k.b(d), lx0Var.e, lx0Var.f);
            default:
                lx0 lx0Var2 = this.b;
                return lx0Var2.n.b(vn0.l(d, lx0Var2.e, lx0Var2.f));
        }
    }
}
