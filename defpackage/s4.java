package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends s70 implements gx {
    public final /* synthetic */ pk0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ ex j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(pk0 pk0Var, boolean z, long j, int i, boolean z2, ex exVar, int i2) {
        super(2);
        this.e = pk0Var;
        this.f = z;
        this.g = j;
        this.h = i;
        this.i = z2;
        this.j = exVar;
        this.k = i2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.k | 1);
        long j = this.g;
        int i = this.h;
        od1.i(this.e, this.f, j, i, this.i, this.j, (sj) obj, iO);
        return ie1.a;
    }
}
