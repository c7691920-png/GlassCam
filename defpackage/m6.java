package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class m6 {
    public static final c71 a = vi1.O(0.0f, 0.0f, null, 7);

    static {
        Object obj = ng1.a;
        go0.a(0.5f, 0.5f);
        wk0.a(0.5f, 0.5f);
    }

    public static final m71 a(float f, c71 c71Var, String str, sj sjVar) {
        Object obj = nj.a;
        if (c71Var == a) {
            sjVar.U(1125598679);
            boolean zC = sjVar.c(0.01f);
            Object objK = sjVar.K();
            if (zC || objK == obj) {
                objK = vi1.O(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                sjVar.d0(objK);
            }
            c71Var = (c71) objK;
            sjVar.p(false);
        } else {
            sjVar.U(1125708605);
            sjVar.p(false);
        }
        Object objValueOf = Float.valueOf(f);
        q7 q7Var = xe1.a;
        Float fValueOf = Float.valueOf(0.01f);
        Object objK2 = sjVar.K();
        if (objK2 == obj) {
            objK2 = wk0.E(null, d2.M);
            sjVar.d0(objK2);
        }
        gm0 gm0Var = (gm0) objK2;
        Object objK3 = sjVar.K();
        if (objK3 == obj) {
            objK3 = new j6(objValueOf, q7Var, fValueOf);
            sjVar.d0(objK3);
        }
        j6 j6Var = (j6) objK3;
        gm0 gm0VarF = wk0.F(null, sjVar);
        if (c71Var != null && !g60.p(c71Var.c, fValueOf)) {
            c71Var = new c71(c71Var.a, c71Var.b, fValueOf);
        }
        gm0 gm0VarF2 = wk0.F(c71Var, sjVar);
        Object objK4 = sjVar.K();
        if (objK4 == obj) {
            objK4 = vi1.a(-1, 6, null);
            sjVar.d0(objK4);
        }
        le leVar = (le) objK4;
        boolean zH = sjVar.h(leVar) | sjVar.h(objValueOf);
        Object objK5 = sjVar.K();
        if (zH || objK5 == obj) {
            objK5 = new z2(3, leVar, objValueOf);
            sjVar.d0(objK5);
        }
        g60.g((cx) objK5, sjVar);
        boolean zH2 = sjVar.h(leVar) | sjVar.h(j6Var) | sjVar.f(gm0VarF2) | sjVar.f(gm0VarF);
        Object objK6 = sjVar.K();
        if (zH2 || objK6 == obj) {
            objK6 = new l6(leVar, j6Var, gm0VarF2, gm0VarF, null);
            sjVar.d0(objK6);
        }
        g60.d(sjVar, (gx) objK6, leVar);
        m71 m71Var = (m71) gm0Var.getValue();
        return m71Var == null ? j6Var.c : m71Var;
    }
}
