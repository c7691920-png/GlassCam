package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tb implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ kx g;
    public final /* synthetic */ int h;

    public /* synthetic */ tb(String str, boolean z, kx kxVar, int i, int i2) {
        this.d = i2;
        this.e = str;
        this.f = z;
        this.g = kxVar;
        this.h = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        int i = this.d;
        sj sjVar = (sj) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                od1.q(this.e, this.f, (cx) this.g, sjVar, eo0.o(this.h | 1));
                break;
            case 1:
                od1.o(this.e, this.f, (cx) this.g, sjVar, eo0.o(this.h | 1));
                break;
            case 2:
                od1.p(this.e, this.f, (cx) this.g, sjVar, eo0.o(this.h | 1));
                break;
            default:
                vn0.f(this.e, this.f, (ex) this.g, sjVar, eo0.o(this.h | 1));
                break;
        }
        return ie1.a;
    }
}
