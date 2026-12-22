package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x8 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ y8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x8(y8 y8Var, int i) {
        super(0);
        this.e = i;
        this.f = y8Var;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                this.f.A0();
                break;
            default:
                y8 y8Var = this.f;
                nk0 nk0Var = y8Var.q;
                g60.t(nk0Var, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((n50) nk0Var).j(y8Var);
                break;
        }
        return ie1.a;
    }
}
