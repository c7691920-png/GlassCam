package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lp0 extends jq0 {
    public static final lp0 c = new lp0(0, 2, 1);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        j2 j2Var = (j2) dk0Var.b(0);
        Object objB = dk0Var.b(1);
        if (objB instanceof gw0) {
            ((ArrayList) xjVar.c).add(((gw0) objB).a);
        }
        if (h51Var.n != 0) {
            hm.v("Can only append a slot if not current inserting");
            throw null;
        }
        int i = h51Var.i;
        int i2 = h51Var.j;
        int iC = h51Var.c(j2Var);
        int iF = h51Var.f(h51Var.p(iC + 1), h51Var.b);
        h51Var.i = iF;
        h51Var.j = iF;
        h51Var.s(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        h51Var.c[iF] = objB;
        h51Var.i = i;
        h51Var.j = i2;
    }

    @Override // defpackage.jq0
    public final String c(int i) {
        if (eo0.d(i, 0)) {
            return "anchor";
        }
        return eo0.d(i, 1) ? "value" : super.c(i);
    }
}
