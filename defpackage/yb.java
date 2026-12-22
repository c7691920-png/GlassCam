package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;

/* JADX INFO: loaded from: classes.dex */
public final class yb implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ nb f;
    public final /* synthetic */ bd g;

    public /* synthetic */ yb(boolean z, nb nbVar, bd bdVar, int i) {
        this.d = i;
        this.e = z;
        this.f = nbVar;
        this.g = bdVar;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    mk0 mk0Var = mk0.a;
                    float f = 8;
                    pk0 pk0VarB = b.b(c.a, 12, f);
                    sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
                    int i = sjVar.P;
                    zr0 zr0VarM = sjVar.m();
                    pk0 pk0VarZ = f60.z(sjVar, pk0VarB);
                    lj.b.getClass();
                    ck ckVar = kj.b;
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar);
                    } else {
                        sjVar.g0();
                    }
                    u3 u3Var = kj.e;
                    wk0.H(sjVar, u3Var, sy0VarA);
                    u3 u3Var2 = kj.d;
                    wk0.H(sjVar, u3Var2, zr0VarM);
                    u3 u3Var3 = kj.f;
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i))) {
                        z1.s(i, sjVar, i, u3Var3);
                    }
                    u3 u3Var4 = kj.c;
                    wk0.H(sjVar, u3Var4, pk0VarZ);
                    sy0 sy0VarA2 = ry0.a(new w7(f), d2.n, sjVar, 6);
                    int i2 = sjVar.P;
                    zr0 zr0VarM2 = sjVar.m();
                    pk0 pk0VarZ2 = f60.z(sjVar, mk0Var);
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, u3Var, sy0VarA2);
                    wk0.H(sjVar, u3Var2, zr0VarM2);
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i2))) {
                        z1.s(i2, sjVar, i2, u3Var3);
                    }
                    wk0.H(sjVar, u3Var4, pk0VarZ2);
                    bd bdVar = this.g;
                    boolean z = bdVar.q == 1;
                    sjVar.U(-1567444752);
                    final nb nbVar = this.f;
                    boolean zF = sjVar.f(nbVar);
                    Object objK = sjVar.K();
                    w4 w4Var = nj.a;
                    if (zF || objK == w4Var) {
                        final int i3 = 0;
                        objK = new cx() { // from class: xb
                            @Override // defpackage.cx
                            public final Object a() {
                                switch (i3) {
                                    case 0:
                                        nbVar.d.g(1);
                                        break;
                                    default:
                                        nbVar.d.g(0);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK);
                    }
                    sjVar.p(false);
                    od1.p("Depth Anything V2", z, (cx) objK, sjVar, 6);
                    boolean z2 = bdVar.q == 0;
                    sjVar.U(-1567436112);
                    boolean zF2 = sjVar.f(nbVar);
                    Object objK2 = sjVar.K();
                    if (zF2 || objK2 == w4Var) {
                        final int i4 = 1;
                        objK2 = new cx() { // from class: xb
                            @Override // defpackage.cx
                            public final Object a() {
                                switch (i4) {
                                    case 0:
                                        nbVar.d.g(1);
                                        break;
                                    default:
                                        nbVar.d.g(0);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK2);
                    }
                    sjVar.p(false);
                    od1.p("MiDaS", z2, (cx) objK2, sjVar, 6);
                    sjVar.p(true);
                    od1.p("DEPTH", this.e, nbVar.e, sjVar, 6);
                    sjVar.p(true);
                }
                break;
            default:
                sj sjVar2 = (sj) obj2;
                ((Number) obj3).intValue();
                g60.v((w6) obj, "$this$AnimatedVisibility");
                hm.e(b.b(mk0.a, 14, 4).h(c.a), 18, null, false, wi0.W(516830521, new yb(this.e, this.f, this.g, 0), sjVar2), sjVar2, 24630, 12);
                break;
        }
        return ie1.a;
    }
}
