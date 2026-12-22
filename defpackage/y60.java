package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y60 extends w60 {
    public final a70 h;
    public final z60 i;
    public final df j;
    public final Object k;

    public y60(a70 a70Var, z60 z60Var, df dfVar, Object obj) {
        this.h = a70Var;
        this.i = z60Var;
        this.j = dfVar;
        this.k = obj;
    }

    @Override // defpackage.w60
    public final boolean k() {
        return false;
    }

    @Override // defpackage.w60
    public final void l(Throwable th) {
        df dfVar = this.j;
        a70 a70Var = this.h;
        a70Var.getClass();
        df dfVarV = a70.V(dfVar);
        z60 z60Var = this.i;
        Object obj = this.k;
        if (dfVarV == null || !a70Var.e0(z60Var, dfVarV, obj)) {
            z60Var.d.e(new qd0(2), 2);
            df dfVarV2 = a70.V(dfVar);
            if (dfVarV2 == null || !a70Var.e0(z60Var, dfVarV2, obj)) {
                a70Var.x(a70Var.J(z60Var, obj));
            }
        }
    }
}
