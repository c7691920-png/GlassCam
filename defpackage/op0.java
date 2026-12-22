package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class op0 extends jq0 {
    public static final op0 c = new op0(0, 2, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        ((ex) dk0Var.b(0)).g((uj) dk0Var.b(1));
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        if (eo0.d(i, 0)) {
            return "anchor";
        }
        return eo0.d(i, 1) ? "composition" : super.c(i);
    }
}
