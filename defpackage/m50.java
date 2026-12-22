package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m50 extends s70 implements ex {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ int f;
    public final /* synthetic */ vs0 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m50(int i, vs0 vs0Var, int i2) {
        super(1);
        this.f = i;
        this.g = vs0Var;
        this.h = i2;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                us0.d((us0) obj, this.g, this.f, this.h);
                break;
            default:
                vs0 vs0Var = this.g;
                us0.d((us0) obj, vs0Var, yi0.C((this.f - vs0Var.d) / 2.0f), yi0.C((this.h - vs0Var.e) / 2.0f));
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m50(vs0 vs0Var, int i, int i2) {
        super(1);
        this.g = vs0Var;
        this.f = i;
        this.h = i2;
    }
}
