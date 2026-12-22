package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c31 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c31(int i, int i2, Object obj) {
        this.d = i2;
        this.f = obj;
        this.e = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        sj sjVar = (sj) obj;
        Integer num = (Integer) obj2;
        switch (this.d) {
            case 0:
                num.intValue();
                vn0.b((String) this.f, sjVar, eo0.o(this.e | 1));
                break;
            default:
                num.getClass();
                vn0.d((ri) this.f, sjVar, eo0.o(this.e | 1));
                break;
        }
        return ie1.a;
    }
}
