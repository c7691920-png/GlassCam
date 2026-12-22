package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class f5 extends s70 implements ix {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f5(int i, Object obj) {
        super(4);
        this.e = i;
        this.f = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ix
    public final Object d(Object obj, Comparable comparable, Object obj2, Object obj3) {
        switch (this.e) {
            case 0:
                int i = ((tw) obj2).a;
                g5 g5Var = (g5) this.f;
                xd1 xd1VarB = ((hw) g5Var.e).b((gw) obj, (vw) comparable, i, ((uw) obj3).a);
                if (xd1VarB instanceof xd1) {
                    Object obj4 = xd1VarB.d;
                    g60.t(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj4;
                }
                p7 p7Var = new p7(xd1VarB, g5Var.j);
                g5Var.j = p7Var;
                Object obj5 = p7Var.c;
                g60.t(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj5;
            default:
                f90 f90Var = (f90) obj;
                ((Number) comparable).intValue();
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= sjVar.f(f90Var) ? 4 : 2;
                }
                if ((iIntValue & 131) == 130 && sjVar.B()) {
                    sjVar.P();
                } else {
                    ((ri) this.f).e(f90Var, sjVar, Integer.valueOf(iIntValue & 14));
                }
                return ie1.a;
        }
    }
}
