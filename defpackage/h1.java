package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends s70 implements hx {
    public static final h1 f = new h1(3, 0);
    public static final h1 g = new h1(3, 1);
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(int i, int i2) {
        super(i);
        this.e = i2;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        w4 w4Var = nj.a;
        int i = 0;
        switch (this.e) {
            case 0:
                ej0 ej0Var = (ej0) obj;
                long j = ((rk) obj3).a;
                int iH = ej0Var.h(j1.a);
                int i2 = iH * 2;
                vs0 vs0VarB = ((zi0) obj2).b(hm.W(j, i2, 0));
                int i3 = vs0VarB.e;
                return ej0Var.D(vs0VarB.d - i2, i3, rr.d, new g1(iH, i, vs0VarB));
            case 1:
                nq nqVar = (nq) obj;
                nqVar.Y(((sg) obj3).a, nqVar.J(p41.c) / 2.0f, (120 & 4) != 0 ? nqVar.t() : ((io0) obj2).a, 1.0f, bu.q, null, 3);
                return ie1.a;
            case 2:
                sj sjVar = (sj) obj2;
                ((Number) obj3).intValue();
                sjVar.U(359872873);
                WeakHashMap weakHashMap = xh1.u;
                xh1 xh1VarK = it0.k(sjVar);
                boolean zF = sjVar.f(xh1VarK);
                Object objK = sjVar.K();
                if (zF || objK == w4Var) {
                    objK = new n50(xh1VarK.e);
                    sjVar.d0(objK);
                }
                n50 n50Var = (n50) objK;
                sjVar.p(false);
                return n50Var;
            default:
                sj sjVar2 = (sj) obj2;
                ((Number) obj3).intValue();
                sjVar2.U(359872873);
                WeakHashMap weakHashMap2 = xh1.u;
                xh1 xh1VarK2 = it0.k(sjVar2);
                boolean zF2 = sjVar2.f(xh1VarK2);
                Object objK2 = sjVar2.K();
                if (zF2 || objK2 == w4Var) {
                    objK2 = new n50(xh1VarK2.f);
                    sjVar2.d0(objK2);
                }
                n50 n50Var2 = (n50) objK2;
                sjVar2.p(false);
                return n50Var2;
        }
    }
}
