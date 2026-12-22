package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class np0 extends jq0 {
    public static final np0 c = new np0(0, 1, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        g60.t(p7Var, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        for (Object obj : (Object[]) dk0Var.b(0)) {
            p7Var.f(obj);
        }
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        return eo0.d(i, 0) ? "nodes" : super.c(i);
    }
}
