package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class up0 extends jq0 {
    public static final up0 c = new up0(0, 2, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        f51 f51Var = (f51) dk0Var.b(1);
        j2 j2Var = (j2) dk0Var.b(0);
        h51Var.d();
        j2Var.getClass();
        h51Var.t(f51Var, f51Var.a(j2Var));
        h51Var.j();
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        if (eo0.d(i, 0)) {
            return "anchor";
        }
        return eo0.d(i, 1) ? "from" : super.c(i);
    }
}
