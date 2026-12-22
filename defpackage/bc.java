package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class bc implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ bd f;
    public final /* synthetic */ nb g;
    public final /* synthetic */ gm0 h;

    public bc(bd bdVar, nb nbVar, gm0 gm0Var, gm0 gm0Var2) {
        this.d = 2;
        this.f = bdVar;
        this.g = nbVar;
        this.h = gm0Var;
        this.e = gm0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:35:0x019e  */
    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        ie1 ie1Var;
        int i;
        Object objK;
        Object objK2;
        final nb nbVar = this.g;
        bd bdVar = this.f;
        final gm0 gm0Var = this.h;
        w4 w4Var = nj.a;
        ie1 ie1Var2 = ie1.a;
        Object obj4 = this.e;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    FillElement fillElement = c.a;
                    pk0 pk0VarA = b.a(fillElement, 16);
                    x7 x7Var = z7.a;
                    ih ihVarA = gh.a(new w7(12), d2.p, sjVar, 6);
                    int i2 = sjVar.P;
                    zr0 zr0VarM = sjVar.m();
                    pk0 pk0VarZ = f60.z(sjVar, pk0VarA);
                    lj.b.getClass();
                    ck ckVar = kj.b;
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar);
                    } else {
                        sjVar.g0();
                    }
                    u3 u3Var = kj.e;
                    wk0.H(sjVar, u3Var, ihVarA);
                    u3 u3Var2 = kj.d;
                    wk0.H(sjVar, u3Var2, zr0VarM);
                    u3 u3Var3 = kj.f;
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i2))) {
                        z1.s(i2, sjVar, i2, u3Var3);
                    }
                    u3 u3Var4 = kj.c;
                    wk0.H(sjVar, u3Var4, pk0VarZ);
                    sy0 sy0VarA = ry0.a(z7.e, d2.n, sjVar, 6);
                    int i3 = sjVar.P;
                    zr0 zr0VarM2 = sjVar.m();
                    pk0 pk0VarZ2 = f60.z(sjVar, fillElement);
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, u3Var, sy0VarA);
                    wk0.H(sjVar, u3Var2, zr0VarM2);
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i3))) {
                        z1.s(i3, sjVar, i3, u3Var3);
                    }
                    wk0.H(sjVar, u3Var4, pk0VarZ2);
                    List list = o51.a;
                    Context context = (Context) obj4;
                    od1.o(o51.b(context, "eis", "STABILIZATION"), bdVar.l != CameraUiStateHolder$StabilizationMode.d, nbVar.f, sjVar, 0);
                    od1.o("FULL RES", bdVar.t, nbVar.i, sjVar, 6);
                    sjVar.U(-1523878649);
                    boolean zF = sjVar.f(nbVar);
                    Object objK3 = sjVar.K();
                    if (zF || objK3 == w4Var) {
                        z = false;
                        final byte b = 0 == true ? 1 : 0;
                        objK3 = new cx() { // from class: ac
                            @Override // defpackage.cx
                            public final Object a() {
                                switch (b) {
                                    case 0:
                                        gm0Var.setValue(Boolean.FALSE);
                                        nbVar.n.a();
                                        break;
                                    default:
                                        gm0Var.setValue(Boolean.FALSE);
                                        nbVar.m.a();
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK3);
                    } else {
                        z = false;
                    }
                    sjVar.p(z);
                    od1.o("LAB", z, (cx) objK3, sjVar, 54);
                    String strB = o51.b(context, "settings", "SETTINGS");
                    sjVar.U(-1523866144);
                    boolean zF2 = sjVar.f(nbVar);
                    Object objK4 = sjVar.K();
                    if (zF2 || objK4 == w4Var) {
                        z2 = true;
                        final boolean z3 = true ? 1 : 0;
                        objK4 = new cx() { // from class: ac
                            @Override // defpackage.cx
                            public final Object a() {
                                switch (z3) {
                                    case 0:
                                        gm0Var.setValue(Boolean.FALSE);
                                        nbVar.n.a();
                                        break;
                                    default:
                                        gm0Var.setValue(Boolean.FALSE);
                                        nbVar.m.a();
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK4);
                    } else {
                        z2 = true;
                    }
                    sjVar.p(false);
                    od1.o(strB, false, (cx) objK4, sjVar, 48);
                    sjVar.p(z2);
                    sjVar.p(z2);
                }
                return ie1Var2;
            case 1:
                sj sjVar2 = (sj) obj2;
                ((Number) obj3).intValue();
                g60.v((w6) obj, "$this$AnimatedVisibility");
                hm.e(c.a, 26, null, false, wi0.W(-815784509, new bc((Context) obj4, this.f, this.g, this.h, 0), sjVar2), sjVar2, 24630, 12);
                return ie1Var2;
            default:
                sj sjVar3 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue2 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                    return ie1Var2;
                }
                mk0 mk0Var = mk0.a;
                FillElement fillElement2 = c.a;
                pk0 pk0VarB = b.b(fillElement2, 16, 10);
                ih ihVarA2 = gh.a(z7.b, d2.q, sjVar3, 48);
                int i4 = sjVar3.P;
                zr0 zr0VarM3 = sjVar3.m();
                pk0 pk0VarZ3 = f60.z(sjVar3, pk0VarB);
                lj.b.getClass();
                ck ckVar2 = kj.b;
                sjVar3.X();
                if (sjVar3.O) {
                    sjVar3.l(ckVar2);
                } else {
                    sjVar3.g0();
                }
                u3 u3Var5 = kj.e;
                wk0.H(sjVar3, u3Var5, ihVarA2);
                u3 u3Var6 = kj.d;
                wk0.H(sjVar3, u3Var6, zr0VarM3);
                u3 u3Var7 = kj.f;
                if (!sjVar3.O) {
                    ie1Var = ie1Var2;
                    if (!g60.p(sjVar3.K(), Integer.valueOf(i4))) {
                    }
                    u3 u3Var8 = kj.c;
                    wk0.H(sjVar3, u3Var8, pk0VarZ3);
                    sy0 sy0VarA2 = ry0.a(z7.e, d2.o, sjVar3, 54);
                    i = sjVar3.P;
                    zr0 zr0VarM4 = sjVar3.m();
                    pk0 pk0VarZ4 = f60.z(sjVar3, fillElement2);
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar2);
                    } else {
                        sjVar3.g0();
                    }
                    wk0.H(sjVar3, u3Var5, sy0VarA2);
                    wk0.H(sjVar3, u3Var6, zr0VarM4);
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i))) {
                        z1.s(i, sjVar3, i, u3Var7);
                    }
                    wk0.H(sjVar3, u3Var8, pk0VarZ4);
                    long j = sg.c;
                    long jO = en0.o(18);
                    vw vwVar = vw.i;
                    sjVar3.U(-1524224853);
                    objK = sjVar3.K();
                    if (objK == w4Var) {
                        objK = new qb(gm0Var, 4);
                        sjVar3.d0(objK);
                    }
                    sjVar3.p(false);
                    float f = 8;
                    float f2 = 2;
                    hb1.b("<", b.b(f60.k(mk0Var, false, (cx) objK, 7), f, f2), j, jO, null, vwVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar3, 200070, 0, 131024);
                    String str = String.format(Locale.US, "DEPTH  ƒ%.1f", Arrays.copyOf(new Object[]{Float.valueOf(bdVar.p)}, 1));
                    d81 d81Var = ae1.a;
                    hb1.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(d81Var)).h, sjVar3, 384, 0, 65530);
                    long j2 = m51.e;
                    vb1 vb1Var = ((zd1) sjVar3.k(d81Var)).m;
                    sjVar3.U(-1524200406);
                    objK2 = sjVar3.K();
                    if (objK2 == w4Var) {
                        objK2 = new qb((gm0) obj4, 5);
                        sjVar3.d0(objK2);
                    }
                    sjVar3.p(false);
                    hb1.b("AI", b.b(f60.k(mk0Var, false, (cx) objK2, 7), f, f2), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar3, 390, 0, 65528);
                    sjVar3.p(true);
                    ex exVar = nbVar.c;
                    hg hgVar = new hg(1.4f, 16.0f);
                    p41 p41Var = p41.a;
                    androidx.compose.material3.b.a(bdVar.p, exVar, null, false, hgVar, 0, null, p41.c(j2, j2, sjVar3), null, sjVar3, 0);
                    sjVar3.p(true);
                    return ie1Var;
                }
                ie1Var = ie1Var2;
                z1.s(i4, sjVar3, i4, u3Var7);
                u3 u3Var9 = kj.c;
                wk0.H(sjVar3, u3Var9, pk0VarZ3);
                sy0 sy0VarA3 = ry0.a(z7.e, d2.o, sjVar3, 54);
                i = sjVar3.P;
                zr0 zr0VarM5 = sjVar3.m();
                pk0 pk0VarZ5 = f60.z(sjVar3, fillElement2);
                sjVar3.X();
                if (sjVar3.O) {
                    sjVar3.l(ckVar2);
                } else {
                    sjVar3.g0();
                }
                wk0.H(sjVar3, u3Var5, sy0VarA3);
                wk0.H(sjVar3, u3Var6, zr0VarM5);
                if (sjVar3.O) {
                    z1.s(i, sjVar3, i, u3Var7);
                } else {
                    z1.s(i, sjVar3, i, u3Var7);
                }
                wk0.H(sjVar3, u3Var9, pk0VarZ5);
                long j3 = sg.c;
                long jO2 = en0.o(18);
                vw vwVar2 = vw.i;
                sjVar3.U(-1524224853);
                objK = sjVar3.K();
                if (objK == w4Var) {
                    objK = new qb(gm0Var, 4);
                    sjVar3.d0(objK);
                }
                sjVar3.p(false);
                float f3 = 8;
                float f4 = 2;
                hb1.b("<", b.b(f60.k(mk0Var, false, (cx) objK, 7), f3, f4), j3, jO2, null, vwVar2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar3, 200070, 0, 131024);
                String str2 = String.format(Locale.US, "DEPTH  ƒ%.1f", Arrays.copyOf(new Object[]{Float.valueOf(bdVar.p)}, 1));
                d81 d81Var2 = ae1.a;
                hb1.b(str2, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(d81Var2)).h, sjVar3, 384, 0, 65530);
                long j4 = m51.e;
                vb1 vb1Var2 = ((zd1) sjVar3.k(d81Var2)).m;
                sjVar3.U(-1524200406);
                objK2 = sjVar3.K();
                if (objK2 == w4Var) {
                    objK2 = new qb((gm0) obj4, 5);
                    sjVar3.d0(objK2);
                }
                sjVar3.p(false);
                hb1.b("AI", b.b(f60.k(mk0Var, false, (cx) objK2, 7), f3, f4), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var2, sjVar3, 390, 0, 65528);
                sjVar3.p(true);
                ex exVar2 = nbVar.c;
                hg hgVar2 = new hg(1.4f, 16.0f);
                p41 p41Var2 = p41.a;
                androidx.compose.material3.b.a(bdVar.p, exVar2, null, false, hgVar2, 0, null, p41.c(j4, j4, sjVar3), null, sjVar3, 0);
                sjVar3.p(true);
                return ie1Var;
        }
    }

    public /* synthetic */ bc(Context context, bd bdVar, nb nbVar, gm0 gm0Var, int i) {
        this.d = i;
        this.e = context;
        this.f = bdVar;
        this.g = nbVar;
        this.h = gm0Var;
    }
}
