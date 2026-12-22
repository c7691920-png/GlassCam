package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p81 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ q81 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p81(q81 q81Var, int i) {
        super(2);
        this.e = i;
        this.f = q81Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                this.f.a().e = (vj) obj2;
                break;
            case 1:
                b90 b90VarA = this.f.a();
                ((l80) obj).W(new y80(b90VarA, (gx) obj2, b90VarA.s));
                break;
            default:
                l80 l80Var = (l80) obj;
                b90 b90Var = l80Var.D;
                q81 q81Var = this.f;
                if (b90Var == null) {
                    b90Var = new b90(l80Var, q81Var.a);
                    l80Var.D = b90Var;
                }
                q81Var.b = b90Var;
                q81Var.a().b();
                b90 b90VarA2 = q81Var.a();
                q7 q7Var = b90VarA2.f;
                q7 q7Var2 = q81Var.a;
                if (q7Var != q7Var2) {
                    b90VarA2.f = q7Var2;
                    b90VarA2.d(false);
                    l80.R(b90VarA2.d, false, 7);
                }
                break;
        }
        return ie1.a;
    }
}
