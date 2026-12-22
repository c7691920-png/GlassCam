package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n01 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ o01 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n01(o01 o01Var, int i) {
        super(0);
        this.e = i;
        this.f = o01Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                return Float.valueOf(this.f.q.a.g());
            default:
                return Float.valueOf(this.f.q.d.g());
        }
    }
}
