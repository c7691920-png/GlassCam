package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zo extends s70 implements gx {
    public final /* synthetic */ pk0 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo(pk0 pk0Var, float f, long j, int i) {
        super(2);
        this.e = pk0Var;
        this.f = f;
        this.g = j;
        this.h = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.h | 1);
        long j = this.g;
        wi0.k(this.e, this.f, j, (sj) obj, iO);
        return ie1.a;
    }
}
