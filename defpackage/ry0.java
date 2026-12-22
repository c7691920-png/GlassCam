package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ry0 {
    public static final sy0 a = new sy0(z7.a, d2.n);

    public static final sy0 a(v7 v7Var, i9 i9Var, sj sjVar, int i) {
        if (g60.p(v7Var, z7.a) && i9Var.equals(d2.n)) {
            sjVar.U(-849081669);
            sjVar.p(false);
            return a;
        }
        sjVar.U(-849030798);
        boolean z = (((i & 112) ^ 48) > 32 && sjVar.f(i9Var)) || (i & 48) == 32;
        Object objK = sjVar.K();
        if (z || objK == nj.a) {
            objK = new sy0(v7Var, i9Var);
            sjVar.d0(objK);
        }
        sy0 sy0Var = (sy0) objK;
        sjVar.p(false);
        return sy0Var;
    }
}
