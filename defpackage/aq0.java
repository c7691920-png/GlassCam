package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aq0 extends jq0 {
    public static final aq0 c = new aq0(2, 0, 2);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        ((l80) p7Var.c).L(dk0Var.a(0), dk0Var.a(1));
    }

    @Override // defpackage.jq0
    public final String b(int i) {
        if (vn0.o(i, 0)) {
            return "removeIndex";
        }
        return vn0.o(i, 1) ? "count" : super.b(i);
    }
}
