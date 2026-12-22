package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;

/* JADX INFO: loaded from: classes.dex */
public final class v6 extends s70 implements hx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6(int i, Object obj, Object obj2) {
        super(3);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x012b  */
    /* JADX WARN: Type inference failed for: r0v8, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ex, s70] */
    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        long jL;
        Typeface typeface;
        switch (this.e) {
            case 0:
                ej0 ej0Var = (ej0) obj;
                vs0 vs0VarB = ((zi0) obj2).b(((rk) obj3).a);
                if (ej0Var.z()) {
                    if (((Boolean) ((s70) this.f).g(((ad1) this.g).d.getValue())).booleanValue()) {
                        jL = wi0.l(vs0VarB.d, vs0VarB.e);
                    } else {
                        jL = 0;
                    }
                } else {
                    jL = wi0.l(vs0VarB.d, vs0VarB.e);
                }
                return ej0Var.D((int) (jL >> 32), (int) (jL & 4294967295L), rr.d, new u6(vs0VarB, 0));
            case 1:
                ot0 ot0Var = (ot0) obj;
                ot0 ot0Var2 = (ot0) obj2;
                long j = ((io0) obj3).a;
                zp zpVar = (zp) this.f;
                if (((Boolean) zpVar.t.g(ot0Var)).booleanValue()) {
                    if (!zpVar.y) {
                        if (zpVar.w == null) {
                            zpVar.w = vi1.a(Integer.MAX_VALUE, 6, null);
                        }
                        zpVar.y = true;
                        yi0.y(zpVar.m0(), null, null, new yp(zpVar, null), 3);
                    }
                    en0.c((df1) this.g, ot0Var);
                    long jG = io0.g(ot0Var2.c, j);
                    ab abVar = zpVar.w;
                    if (abVar != null) {
                        abVar.n(new kp(jG));
                    }
                }
                return ie1.a;
            case 2:
                sj sjVar = (sj) obj2;
                ((Number) obj3).intValue();
                sjVar.U(-353972293);
                x40 x40VarA = ((w40) this.f).a((ol0) this.g, sjVar);
                boolean zF = sjVar.f(x40VarA);
                Object objK = sjVar.K();
                if (zF || objK == nj.a) {
                    objK = new y40(x40VarA);
                    sjVar.d0(objK);
                }
                y40 y40Var = (y40) objK;
                sjVar.p(false);
                return y40Var;
            default:
                x61 x61Var = (x61) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                gw gwVar = x61Var.f;
                vw vwVar = x61Var.c;
                if (vwVar == null) {
                    vwVar = vw.f;
                }
                tw twVar = x61Var.d;
                int i = twVar != null ? twVar.a : 0;
                uw uwVar = x61Var.e;
                int i2 = uwVar != null ? uwVar.a : 1;
                g5 g5Var = (g5) ((f5) this.g).f;
                xd1 xd1VarB = ((hw) g5Var.e).b(gwVar, vwVar, i, i2);
                if (xd1VarB instanceof xd1) {
                    Object obj4 = xd1VarB.d;
                    g60.t(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    p7 p7Var = new p7(xd1VarB, g5Var.j);
                    g5Var.j = p7Var;
                    Object obj5 = p7Var.c;
                    g60.t(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                ((Spannable) this.f).setSpan(new jw(1, typeface), iIntValue, iIntValue2, 33);
                return ie1.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v6(ex exVar, ad1 ad1Var) {
        super(3);
        this.e = 0;
        this.f = (s70) exVar;
        this.g = ad1Var;
    }
}
