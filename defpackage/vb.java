package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vb implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vb(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        mk0 mk0Var = mk0.a;
        ie1 ie1Var = ie1.a;
        Object obj4 = this.e;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    FillElement fillElement = c.b;
                    cj0 cj0VarE = aa.e(d2.i);
                    int i = sjVar.P;
                    zr0 zr0VarM = sjVar.m();
                    pk0 pk0VarZ = f60.z(sjVar, fillElement);
                    lj.b.getClass();
                    ck ckVar = kj.b;
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, kj.e, cj0VarE);
                    wk0.H(sjVar, kj.d, zr0VarM);
                    u3 u3Var = kj.f;
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i))) {
                        z1.s(i, sjVar, i, u3Var);
                    }
                    wk0.H(sjVar, kj.c, pk0VarZ);
                    hb1.b("AI", null, ((Boolean) ((gm0) obj4).getValue()).booleanValue() ? m51.e : sg.c, 0L, null, vw.i, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, 196614, 0, 65498);
                    sjVar.p(true);
                }
                break;
            case 1:
                sj sjVar2 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue2 & 17) == 16 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    hb1.b((String) obj4, b.b(mk0Var, 14, 7), m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(ae1.a)).m, sjVar2, 432, 0, 65528);
                }
                break;
            case 2:
                sj sjVar3 = (sj) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    List<er0> listA0 = mg.a0(new er0(0, "Neutral"), new er0(1, "Kodak Gold"), new er0(2, "Teal Orange"), new er0(3, "Fuji Classic"), new er0(4, "Cinema Flat"));
                    pk0 pk0VarP = en0.p(mk0Var, en0.z(sjVar3));
                    x7 x7Var = z7.a;
                    sy0 sy0VarA = ry0.a(new w7(8), d2.n, sjVar3, 6);
                    int i2 = sjVar3.P;
                    zr0 zr0VarM2 = sjVar3.m();
                    pk0 pk0VarZ2 = f60.z(sjVar3, pk0VarP);
                    lj.b.getClass();
                    ck ckVar2 = kj.b;
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar2);
                    } else {
                        sjVar3.g0();
                    }
                    wk0.H(sjVar3, kj.e, sy0VarA);
                    wk0.H(sjVar3, kj.d, zr0VarM2);
                    u3 u3Var2 = kj.f;
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i2))) {
                        z1.s(i2, sjVar3, i2, u3Var2);
                    }
                    wk0.H(sjVar3, kj.c, pk0VarZ2);
                    sjVar3.U(-911397822);
                    for (er0 er0Var : listA0) {
                        int iIntValue4 = ((Number) er0Var.d).intValue();
                        String str = (String) er0Var.e;
                        pk0 pk0VarB = androidx.compose.foundation.a.b(g60.z(mk0Var, oy0.a(14)), m51.c, yi0.f);
                        sjVar3.U(376615964);
                        ex exVar = (ex) obj4;
                        boolean zF = sjVar3.f(exVar) | sjVar3.d(iIntValue4);
                        Object objK = sjVar3.K();
                        if (zF || objK == nj.a) {
                            objK = new vs(iIntValue4, exVar);
                            sjVar3.d0(objK);
                        }
                        sjVar3.p(false);
                        pk0 pk0VarB2 = b.b(f60.k(pk0VarB, false, (cx) objK, 7), 12, 7);
                        cj0 cj0VarE2 = aa.e(d2.e);
                        int i3 = sjVar3.P;
                        zr0 zr0VarM3 = sjVar3.m();
                        pk0 pk0VarZ3 = f60.z(sjVar3, pk0VarB2);
                        lj.b.getClass();
                        ck ckVar3 = kj.b;
                        sjVar3.X();
                        if (sjVar3.O) {
                            sjVar3.l(ckVar3);
                        } else {
                            sjVar3.g0();
                        }
                        wk0.H(sjVar3, kj.e, cj0VarE2);
                        wk0.H(sjVar3, kj.d, zr0VarM3);
                        u3 u3Var3 = kj.f;
                        if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i3))) {
                            z1.s(i3, sjVar3, i3, u3Var3);
                        }
                        wk0.H(sjVar3, kj.c, pk0VarZ3);
                        sj sjVar4 = sjVar3;
                        hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(ae1.a)).n, sjVar4, 384, 0, 65530);
                        sjVar4.p(true);
                        sjVar3 = sjVar4;
                    }
                    sj sjVar5 = sjVar3;
                    sjVar5.p(false);
                    sjVar5.p(true);
                }
                break;
            default:
                sj sjVar6 = (sj) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue5 & 17) == 16 && sjVar6.B()) {
                    sjVar6.P();
                } else {
                    hb1.b(String.valueOf(((l20) obj4).a), b.b(mk0Var, 12, 6), m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar6.k(ae1.a)).m, sjVar6, 432, 0, 65528);
                }
                break;
        }
        return ie1Var;
    }
}
