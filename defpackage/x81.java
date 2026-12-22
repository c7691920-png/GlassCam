package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x81 extends s70 implements ex {
    public final /* synthetic */ aw0 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ x6 g;
    public final /* synthetic */ h7 h;
    public final /* synthetic */ c7 i;
    public final /* synthetic */ float j;
    public final /* synthetic */ ex k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(aw0 aw0Var, Object obj, x6 x6Var, h7 h7Var, c7 c7Var, float f, ex exVar) {
        super(1);
        this.e = aw0Var;
        this.f = obj;
        this.g = x6Var;
        this.h = h7Var;
        this.i = c7Var;
        this.j = f;
        this.k = exVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        x6 x6Var = this.g;
        q7 q7VarD = x6Var.d();
        Object objE = x6Var.e();
        w81 w81Var = new w81(this.i, 0);
        a7 a7Var = new a7(this.f, q7VarD, this.h, jLongValue, objE, jLongValue, w81Var);
        k2.n(a7Var, jLongValue, this.j, this.g, this.i, this.k);
        this.e.d = a7Var;
        return ie1.a;
    }
}
