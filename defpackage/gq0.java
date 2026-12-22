package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gq0 extends jq0 {
    public static final gq0 c = new gq0(0, 2, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        ((gx) dk0Var.b(1)).f(p7Var.i(), dk0Var.b(0));
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        if (eo0.d(i, 0)) {
            return "value";
        }
        return eo0.d(i, 1) ? "block" : super.c(i);
    }
}
