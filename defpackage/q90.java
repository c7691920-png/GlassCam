package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q90 extends s70 implements gx {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q90(ma0 ma0Var, Object obj, int i, Object obj2, int i2) {
        super(2);
        this.i = ma0Var;
        this.f = obj;
        this.g = i;
        this.j = obj2;
        this.h = i2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.h | 1);
                int i = this.g;
                Object obj3 = this.j;
                g60.h((ma0) this.i, this.f, i, obj3, (sj) obj, iO);
                break;
            default:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.h | 1);
                ri riVar = (ri) this.j;
                vi1.e(this.f, this.g, (x90) this.i, riVar, (sj) obj, iO2);
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q90(Object obj, int i, x90 x90Var, ri riVar, int i2) {
        super(2);
        this.f = obj;
        this.g = i;
        this.i = x90Var;
        this.j = riVar;
        this.h = i2;
    }
}
