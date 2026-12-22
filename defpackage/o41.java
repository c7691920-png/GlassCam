package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o41 extends s70 implements gx {
    public final /* synthetic */ p41 e;
    public final /* synthetic */ c51 f;
    public final /* synthetic */ pk0 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ i41 i;
    public final /* synthetic */ gx j;
    public final /* synthetic */ hx k;
    public final /* synthetic */ float l;
    public final /* synthetic */ float m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(p41 p41Var, c51 c51Var, pk0 pk0Var, boolean z, i41 i41Var, gx gxVar, hx hxVar, float f, float f2, int i) {
        super(2);
        this.e = p41Var;
        this.f = c51Var;
        this.g = pk0Var;
        this.h = z;
        this.i = i41Var;
        this.j = gxVar;
        this.k = hxVar;
        this.l = f;
        this.m = f2;
        this.n = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.n | 1);
        gx gxVar = this.j;
        hx hxVar = this.k;
        this.e.b(this.f, this.g, this.h, this.i, gxVar, hxVar, this.l, this.m, (sj) obj, iO);
        return ie1.a;
    }
}
