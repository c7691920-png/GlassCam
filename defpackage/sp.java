package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sp extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ zp f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sp(zp zpVar, int i) {
        super(0);
        this.e = i;
        this.f = zpVar;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                ab abVar = this.f.w;
                if (abVar != null) {
                    abVar.n(ip.a);
                }
                return ie1.a;
            default:
                return Boolean.valueOf(!this.f.I0());
        }
    }
}
