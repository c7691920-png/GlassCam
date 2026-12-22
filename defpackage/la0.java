package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class la0 extends s70 implements gx {
    public final /* synthetic */ ma0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la0(ma0 ma0Var, int i, Object obj, int i2) {
        super(2);
        this.e = ma0Var;
        this.f = i;
        this.g = obj;
        this.h = i2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iO = eo0.o(this.h | 1);
        int i = this.f;
        Object obj3 = this.g;
        this.e.a(i, obj3, (sj) obj, iO);
        return ie1.a;
    }
}
