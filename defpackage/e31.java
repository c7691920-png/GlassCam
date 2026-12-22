package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e31 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ kx h;

    public /* synthetic */ e31(Object obj, Object obj2, kx kxVar, int i, int i2) {
        this.d = i2;
        this.f = obj;
        this.g = obj2;
        this.h = kxVar;
        this.e = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        sj sjVar = (sj) obj;
        Integer num = (Integer) obj2;
        switch (this.d) {
            case 0:
                num.intValue();
                vn0.c((String) this.f, (String) this.g, (cx) this.h, sjVar, eo0.o(this.e | 1));
                break;
            default:
                num.getClass();
                int iO = eo0.o(this.e | 1);
                p51.a((ld0) this.f, (Float) this.g, (ri) this.h, sjVar, iO);
                break;
        }
        return ie1.a;
    }
}
