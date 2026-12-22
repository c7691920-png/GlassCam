package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vv extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ sv f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vv(sv svVar, int i) {
        super(0);
        this.e = i;
        this.f = svVar;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                this.f.y0();
                break;
            default:
                sv svVar = this.f;
                if (svVar.d.p) {
                    od1.R(svVar);
                }
                break;
        }
        return ie1.a;
    }
}
