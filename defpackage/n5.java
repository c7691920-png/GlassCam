package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n5 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n5(Object obj, long j, int i) {
        super(0);
        this.e = i;
        this.g = obj;
        this.f = j;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                return ((p31) ((ta) this.g)).b(this.f);
            default:
                je0 je0VarZ0 = ((s80) this.g).a().z0();
                g60.s(je0VarZ0);
                je0VarZ0.b(this.f);
                return ie1.a;
        }
    }
}
