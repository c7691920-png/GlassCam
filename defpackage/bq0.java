package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bq0 extends jq0 {
    public static final bq0 c;

    static {
        int i = 0;
        c = new bq0(i, i, 3);
    }

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        if (h51Var.n != 0) {
            hm.v("Cannot reset when inserting");
            throw null;
        }
        h51Var.z();
        h51Var.t = 0;
        h51Var.u = h51Var.m() - h51Var.h;
        h51Var.i = 0;
        h51Var.j = 0;
        h51Var.o = 0;
    }
}
