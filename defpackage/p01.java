package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p01 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ q01 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p01(q01 q01Var, int i) {
        super(0);
        this.e = i;
        this.f = q01Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(this.f.a.g() > 0);
            default:
                q01 q01Var = this.f;
                return Boolean.valueOf(q01Var.a.g() < q01Var.d.g());
        }
    }
}
