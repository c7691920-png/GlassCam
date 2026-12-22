package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zb implements cx {
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zb(Object obj, float f, int i) {
        this.d = i;
        this.f = obj;
        this.e = f;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                ((nb) this.f).b.g(Float.valueOf(this.e));
                break;
            default:
                ((z21) this.f).b.g(Float.valueOf(this.e));
                break;
        }
        return ie1.a;
    }
}
