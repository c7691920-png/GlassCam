package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class cd1 {
    public static final /* synthetic */ int a = 0;

    static {
        vi1.G(qb1.g);
    }

    public static final ad1 a(Boolean bool, String str, sj sjVar, int i) {
        Object objK = sjVar.K();
        w4 w4Var = nj.a;
        if (objK == w4Var) {
            objK = new ad1(new q7(bool), null, str);
            sjVar.d0(objK);
        }
        ad1 ad1Var = (ad1) objK;
        ad1Var.a(bool, sjVar, (i & 8) | 48 | (i & 14));
        Object objK2 = sjVar.K();
        if (objK2 == w4Var) {
            objK2 = new k61(4, ad1Var);
            sjVar.d0(objK2);
        }
        g60.b(ad1Var, (ex) objK2, sjVar);
        return ad1Var;
    }
}
