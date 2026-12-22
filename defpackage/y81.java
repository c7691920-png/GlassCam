package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y81 extends s70 implements ex {
    public final /* synthetic */ aw0 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ x6 g;
    public final /* synthetic */ c7 h;
    public final /* synthetic */ ex i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(aw0 aw0Var, float f, x6 x6Var, c7 c7Var, ex exVar) {
        super(1);
        this.e = aw0Var;
        this.f = f;
        this.g = x6Var;
        this.h = c7Var;
        this.i = exVar;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.e.d;
        g60.s(obj2);
        k2.n((a7) obj2, jLongValue, this.f, this.g, this.h, this.i);
        return ie1.a;
    }
}
