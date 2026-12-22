package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xp0 extends jq0 {
    public static final xp0 c = new xp0(3, 0, 2);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        ((l80) p7Var.c).H(dk0Var.a(0), dk0Var.a(1), dk0Var.a(2));
    }

    @Override // defpackage.jq0
    public final String b(int i) {
        if (vn0.o(i, 0)) {
            return "from";
        }
        if (vn0.o(i, 1)) {
            return "to";
        }
        return vn0.o(i, 2) ? "count" : super.b(i);
    }
}
