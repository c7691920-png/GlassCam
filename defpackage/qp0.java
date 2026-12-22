package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qp0 extends jq0 {
    public static final qp0 c;

    static {
        int i = 0;
        c = new qp0(i, i, 3);
    }

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        g60.t(p7Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        while (true) {
            int i = h51Var.v;
            if ((i < 0 && h51Var.u > 0) || i == 0) {
                break;
            }
            h51Var.D();
            int i2 = h51Var.v;
            if (wk0.i(h51Var.p(i2), h51Var.b)) {
                p7Var.z();
            }
            h51Var.i();
        }
        h51Var.i();
    }
}
