package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class gh {
    public static final ih a = new ih(z7.b, d2.p);

    public static final ih a(y7 y7Var, h9 h9Var, sj sjVar, int i) {
        if (y7Var.equals(z7.b) && h9Var.equals(d2.p)) {
            sjVar.U(345962472);
            sjVar.p(false);
            return a;
        }
        sjVar.U(346016319);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && sjVar.f(y7Var)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !sjVar.f(h9Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objK = sjVar.K();
        if (z3 || objK == nj.a) {
            objK = new ih(y7Var, h9Var);
            sjVar.d0(objK);
        }
        ih ihVar = (ih) objK;
        sjVar.p(false);
        return ihVar;
    }
}
