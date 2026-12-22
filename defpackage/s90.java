package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s90 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ gm0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s90(gm0 gm0Var, int i) {
        super(0);
        this.e = i;
        this.f = gm0Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                return (ma0) ((cx) this.f.getValue()).a();
            case 1:
                return new ka0((ex) this.f.getValue());
            default:
                return (nx0) this.f.getValue();
        }
    }
}
