package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l41 extends s70 implements gx {
    public final /* synthetic */ p41 e;
    public final /* synthetic */ ol0 f;
    public final /* synthetic */ pk0 g;
    public final /* synthetic */ i41 h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(p41 p41Var, ol0 ol0Var, pk0 pk0Var, i41 i41Var, boolean z, long j, int i) {
        super(2);
        this.e = p41Var;
        this.f = ol0Var;
        this.g = pk0Var;
        this.h = i41Var;
        this.i = z;
        this.j = j;
        this.k = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.k | 1);
        pk0 pk0Var = this.g;
        i41 i41Var = this.h;
        this.e.a(this.f, pk0Var, i41Var, this.i, this.j, (sj) obj, iO);
        return ie1.a;
    }
}
