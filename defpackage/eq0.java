package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eq0 extends jq0 {
    public static final eq0 c = new eq0(1, 0, 2);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        int iA = dk0Var.a(0);
        int iO = h51Var.o();
        int i = h51Var.v;
        int iE = h51Var.E(h51Var.p(i), h51Var.b);
        int iF = h51Var.f(h51Var.p(i + 1), h51Var.b);
        for (int iMax = Math.max(iE, iF - iA); iMax < iF; iMax++) {
            Object obj = h51Var.c[h51Var.g(iMax)];
            if (obj instanceof gw0) {
                xjVar.h(((gw0) obj).a, iO - iMax, -1, -1);
            } else if (obj instanceof iv0) {
                ((iv0) obj).d();
            }
        }
        hm.c0(iA > 0);
        int i2 = h51Var.v;
        int iE2 = h51Var.E(h51Var.p(i2), h51Var.b);
        int iF2 = h51Var.f(h51Var.p(i2 + 1), h51Var.b) - iA;
        hm.c0(iF2 >= iE2);
        h51Var.C(iF2, iA, i2);
        int i3 = h51Var.i;
        if (i3 >= iE2) {
            h51Var.i = i3 - iA;
        }
    }

    @Override // defpackage.jq0
    public final String b(int i) {
        return vn0.o(i, 0) ? "count" : super.b(i);
    }
}
