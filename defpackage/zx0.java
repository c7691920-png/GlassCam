package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class zx0 {
    public static final d81 a = new d81(ck.C);
    public static final gk b = new gk(d2.M, ck.B);
    public static final dy0 c;
    public static final dy0 d;

    static {
        long j = sg.g;
        c = new dy0(Float.NaN, j, true);
        d = new dy0(Float.NaN, j, false);
    }

    public static final w40 a(float f, sj sjVar, int i, int i2) {
        dy0 dy0Var;
        w40 w40Var;
        boolean z = true;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        long j = sg.g;
        sjVar.U(-1280632857);
        if (((Boolean) sjVar.k(a)).booleanValue()) {
            nd1 nd1Var = ay0.a;
            gm0 gm0VarF = wk0.F(new sg(j), sjVar);
            boolean z3 = (((i & 14) ^ 6) > 4 && sjVar.g(z2)) || (i & 6) == 4;
            if ((((i & 112) ^ 48) <= 32 || !sjVar.c(f)) && (i & 48) != 32) {
                z = false;
            }
            boolean z4 = z3 | z;
            Object objK = sjVar.K();
            if (z4 || objK == nj.a) {
                objK = new ft0(z2, f, gm0VarF);
                sjVar.d0(objK);
            }
            w40Var = (ft0) objK;
        } else {
            if (cp.a(f, Float.NaN) && sg.c(j, j)) {
                dy0Var = z2 ? c : d;
            } else {
                dy0Var = new dy0(f, j, z2);
            }
            w40Var = dy0Var;
        }
        sjVar.p(false);
        return w40Var;
    }
}
