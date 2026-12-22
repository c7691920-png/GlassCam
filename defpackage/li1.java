package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class li1 extends s70 implements ex {
    public final /* synthetic */ mi1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ vs0 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ej0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li1(mi1 mi1Var, int i, vs0 vs0Var, int i2, ej0 ej0Var) {
        super(1);
        this.e = mi1Var;
        this.f = i;
        this.g = vs0Var;
        this.h = i2;
        this.i = ej0Var;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [gx, s70] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        ?? r0 = this.e.s;
        vs0 vs0Var = this.g;
        us0.e((us0) obj, vs0Var, ((s50) r0.f(new z50(wi0.l(this.f - vs0Var.d, this.h - vs0Var.e)), this.i.getLayoutDirection())).a);
        return ie1.a;
    }
}
