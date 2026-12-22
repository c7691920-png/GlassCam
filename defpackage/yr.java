package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yr extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr(int i, Object obj, boolean z) {
        super(1);
        this.e = i;
        this.f = z;
        this.g = obj;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        Object obj2 = this.g;
        ie1 ie1Var = ie1.a;
        boolean z = this.f;
        switch (this.e) {
            case 0:
                gx0 gx0Var = (gx0) obj;
                boolean z2 = !z && ((Boolean) ((cx) obj2).a()).booleanValue();
                if (gx0Var.s != z2) {
                    gx0Var.d |= 16384;
                    gx0Var.s = z2;
                }
                break;
            default:
                x11 x11Var = (x11) obj;
                if (!z) {
                    k70[] k70VarArr = h21.a;
                    x11Var.c(f21.i, ie1Var);
                }
                v41 v41Var = new v41((c51) obj2, 1);
                k70[] k70VarArr2 = h21.a;
                x11Var.c(w11.g, new k0(null, v41Var));
                break;
        }
        return ie1Var;
    }
}
