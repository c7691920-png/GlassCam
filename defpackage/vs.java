package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs implements cx {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vs(int i, ex exVar) {
        this.f = exVar;
        this.e = i;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.d) {
            case 0:
                ((ex) this.f).g(Integer.valueOf(this.e));
                break;
            default:
                ((or0) this.f).h(this.e);
                break;
        }
        return ie1.a;
    }

    public /* synthetic */ vs(int i, or0 or0Var) {
        this.e = i;
        this.f = or0Var;
    }
}
