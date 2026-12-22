package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ys implements hx {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ or0 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public ys(wq wqVar, or0 or0Var, gm0 gm0Var) {
        this.f = wqVar;
        this.e = or0Var;
        this.g = gm0Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        boolean z;
        Object obj6;
        sj sjVar;
        boolean z2;
        or0 or0Var;
        ie1 ie1Var = ie1.a;
        Object obj7 = this.f;
        Object obj8 = this.g;
        w4 w4Var = nj.a;
        or0 or0Var2 = this.e;
        switch (this.d) {
            case 0:
                sj sjVar2 = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue & 17) == 16 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    pk0 pk0VarA = b.a(a.b(g60.z(c.c(c.a, 190), oy0.a(20)), m51.b, yi0.f), 14);
                    cj0 cj0VarE = aa.e(d2.e);
                    int i = sjVar2.P;
                    zr0 zr0VarM = sjVar2.m();
                    pk0 pk0VarZ = f60.z(sjVar2, pk0VarA);
                    lj.b.getClass();
                    ck ckVar = kj.b;
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, kj.e, cj0VarE);
                    wk0.H(sjVar2, kj.d, zr0VarM);
                    u3 u3Var = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i))) {
                        z1.s(i, sjVar2, i, u3Var);
                    }
                    wk0.H(sjVar2, kj.c, pk0VarZ);
                    FillElement fillElement = c.b;
                    at atVar = (at) obj7;
                    List list = atVar.b;
                    sjVar2.U(-911359727);
                    ex exVar = (ex) obj8;
                    boolean zH = sjVar2.h(atVar) | sjVar2.f(exVar);
                    Object objK = sjVar2.K();
                    if (zH || objK == w4Var) {
                        obj4 = null;
                        xs xsVar = new xs(or0Var2, atVar, exVar, null);
                        sjVar2.d0(xsVar);
                        obj5 = xsVar;
                    } else {
                        obj4 = null;
                        obj5 = objK;
                    }
                    sjVar2.p(false);
                    jt0 jt0Var = a91.a;
                    pk0 pk0VarH = fillElement.h(new SuspendPointerInputElement(list, obj4, (gx) obj5, 6));
                    sjVar2.U(-911324190);
                    boolean zH2 = sjVar2.h(atVar);
                    Object objK2 = sjVar2.K();
                    if (zH2 || objK2 == w4Var) {
                        z = true;
                        ed edVar = new ed(1, atVar, or0Var2);
                        sjVar2.d0(edVar);
                        obj6 = edVar;
                    } else {
                        z = true;
                        obj6 = objK2;
                    }
                    sjVar2.p(false);
                    f60.b(pk0VarH, (ex) obj6, sjVar2, 0);
                    sjVar2.p(z);
                }
                return ie1Var;
            default:
                sj sjVar3 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((androidx.compose.foundation.layout.a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue2 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                    return ie1Var;
                }
                mk0 mk0Var = mk0.a;
                pk0 pk0VarA2 = b.a(mk0Var, 14);
                ih ihVarA = gh.a(z7.b, d2.p, sjVar3, 0);
                int i2 = sjVar3.P;
                zr0 zr0VarM2 = sjVar3.m();
                pk0 pk0VarZ2 = f60.z(sjVar3, pk0VarA2);
                lj.b.getClass();
                ck ckVar2 = kj.b;
                sjVar3.X();
                if (sjVar3.O) {
                    sjVar3.l(ckVar2);
                } else {
                    sjVar3.g0();
                }
                u3 u3Var2 = kj.e;
                wk0.H(sjVar3, u3Var2, ihVarA);
                u3 u3Var3 = kj.d;
                wk0.H(sjVar3, u3Var3, zr0VarM2);
                u3 u3Var4 = kj.f;
                if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i2))) {
                    z1.s(i2, sjVar3, i2, u3Var4);
                }
                u3 u3Var5 = kj.c;
                wk0.H(sjVar3, u3Var5, pk0VarZ2);
                int iG = or0Var2.g();
                i9 i9Var = d2.n;
                final gm0 gm0Var = (gm0) obj8;
                final wq wqVar = (wq) obj7;
                if (iG == 0) {
                    sjVar = sjVar3;
                    sjVar.U(-1097040147);
                    float f = ((xq) gm0Var.getValue()).a;
                    hg hgVar = new hg(-1.0f, 1.0f);
                    sjVar.U(934444938);
                    boolean zH3 = sjVar.h(wqVar);
                    Object objK3 = sjVar.K();
                    if (zH3 || objK3 == w4Var) {
                        z2 = false;
                        final boolean z3 = false ? 1 : 0;
                        objK3 = new ex() { // from class: h20
                            @Override // defpackage.ex
                            public final Object g(Object obj9) {
                                Float f2 = (Float) obj9;
                                switch (z3) {
                                    case 0:
                                        float fFloatValue = f2.floatValue();
                                        gm0 gm0Var2 = gm0Var;
                                        wi0.j(wqVar, gm0Var2, xq.a((xq) gm0Var2.getValue(), fFloatValue, 0.0f, 0.0f, 0.0f, 0, 126));
                                        break;
                                    case 1:
                                        float fFloatValue2 = f2.floatValue();
                                        gm0 gm0Var3 = gm0Var;
                                        wi0.j(wqVar, gm0Var3, xq.a((xq) gm0Var3.getValue(), 0.0f, fFloatValue2, 0.0f, 0.0f, 0, 125));
                                        break;
                                    case 2:
                                        float fFloatValue3 = f2.floatValue();
                                        gm0 gm0Var4 = gm0Var;
                                        wi0.j(wqVar, gm0Var4, xq.a((xq) gm0Var4.getValue(), 0.0f, 0.0f, fFloatValue3, 0.0f, 0, 123));
                                        break;
                                    default:
                                        float fFloatValue4 = f2.floatValue();
                                        gm0 gm0Var5 = gm0Var;
                                        wi0.j(wqVar, gm0Var5, xq.a((xq) gm0Var5.getValue(), 0.0f, 0.0f, 0.0f, fFloatValue4, 0, 95));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK3);
                    } else {
                        z2 = false;
                    }
                    sjVar.p(z2);
                    wi0.h("Exposure", f, hgVar, (ex) objK3, sjVar, 6);
                    float f2 = ((xq) gm0Var.getValue()).b;
                    hg hgVar2 = new hg(-1.0f, 1.0f);
                    sjVar.U(934450602);
                    boolean zH4 = sjVar.h(wqVar);
                    Object objK4 = sjVar.K();
                    if (zH4 || objK4 == w4Var) {
                        final int i3 = 1;
                        objK4 = new ex() { // from class: h20
                            @Override // defpackage.ex
                            public final Object g(Object obj9) {
                                Float f3 = (Float) obj9;
                                switch (i3) {
                                    case 0:
                                        float fFloatValue = f3.floatValue();
                                        gm0 gm0Var2 = gm0Var;
                                        wi0.j(wqVar, gm0Var2, xq.a((xq) gm0Var2.getValue(), fFloatValue, 0.0f, 0.0f, 0.0f, 0, 126));
                                        break;
                                    case 1:
                                        float fFloatValue2 = f3.floatValue();
                                        gm0 gm0Var3 = gm0Var;
                                        wi0.j(wqVar, gm0Var3, xq.a((xq) gm0Var3.getValue(), 0.0f, fFloatValue2, 0.0f, 0.0f, 0, 125));
                                        break;
                                    case 2:
                                        float fFloatValue3 = f3.floatValue();
                                        gm0 gm0Var4 = gm0Var;
                                        wi0.j(wqVar, gm0Var4, xq.a((xq) gm0Var4.getValue(), 0.0f, 0.0f, fFloatValue3, 0.0f, 0, 123));
                                        break;
                                    default:
                                        float fFloatValue4 = f3.floatValue();
                                        gm0 gm0Var5 = gm0Var;
                                        wi0.j(wqVar, gm0Var5, xq.a((xq) gm0Var5.getValue(), 0.0f, 0.0f, 0.0f, fFloatValue4, 0, 95));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK4);
                    }
                    sjVar.p(false);
                    wi0.h("Contrast", f2, hgVar2, (ex) objK4, sjVar, 6);
                    float f3 = ((xq) gm0Var.getValue()).c;
                    hg hgVar3 = new hg(-1.0f, 1.0f);
                    sjVar.U(934456396);
                    boolean zH5 = sjVar.h(wqVar);
                    Object objK5 = sjVar.K();
                    if (zH5 || objK5 == w4Var) {
                        final int i4 = 2;
                        objK5 = new ex() { // from class: h20
                            @Override // defpackage.ex
                            public final Object g(Object obj9) {
                                Float f4 = (Float) obj9;
                                switch (i4) {
                                    case 0:
                                        float fFloatValue = f4.floatValue();
                                        gm0 gm0Var2 = gm0Var;
                                        wi0.j(wqVar, gm0Var2, xq.a((xq) gm0Var2.getValue(), fFloatValue, 0.0f, 0.0f, 0.0f, 0, 126));
                                        break;
                                    case 1:
                                        float fFloatValue2 = f4.floatValue();
                                        gm0 gm0Var3 = gm0Var;
                                        wi0.j(wqVar, gm0Var3, xq.a((xq) gm0Var3.getValue(), 0.0f, fFloatValue2, 0.0f, 0.0f, 0, 125));
                                        break;
                                    case 2:
                                        float fFloatValue3 = f4.floatValue();
                                        gm0 gm0Var4 = gm0Var;
                                        wi0.j(wqVar, gm0Var4, xq.a((xq) gm0Var4.getValue(), 0.0f, 0.0f, fFloatValue3, 0.0f, 0, 123));
                                        break;
                                    default:
                                        float fFloatValue4 = f4.floatValue();
                                        gm0 gm0Var5 = gm0Var;
                                        wi0.j(wqVar, gm0Var5, xq.a((xq) gm0Var5.getValue(), 0.0f, 0.0f, 0.0f, fFloatValue4, 0, 95));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK5);
                    }
                    sjVar.p(false);
                    wi0.h("Saturation", f3, hgVar3, (ex) objK5, sjVar, 6);
                    sjVar.p(false);
                } else if (iG == 1) {
                    sjVar = sjVar3;
                    sjVar.U(-1096461098);
                    sy0 sy0VarA = ry0.a(new w7(8), i9Var, sjVar, 6);
                    int i5 = sjVar.P;
                    zr0 zr0VarM3 = sjVar.m();
                    pk0 pk0VarZ3 = f60.z(sjVar, mk0Var);
                    sjVar.X();
                    if (sjVar.O) {
                        sjVar.l(ckVar2);
                    } else {
                        sjVar.g0();
                    }
                    wk0.H(sjVar, u3Var2, sy0VarA);
                    wk0.H(sjVar, u3Var3, zr0VarM3);
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                        z1.s(i5, sjVar, i5, u3Var4);
                    }
                    wk0.H(sjVar, u3Var5, pk0VarZ3);
                    sjVar.U(-51095725);
                    final int i6 = 0;
                    for (Object obj9 : mg.a0("Original", "Vivid", "Dramatic", "Noir", "Mono")) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            mg.d0();
                            throw null;
                        }
                        String str = (String) obj9;
                        boolean z4 = ((xq) gm0Var.getValue()).g == i6;
                        sjVar.U(-989650438);
                        boolean zH6 = sjVar.h(wqVar) | sjVar.d(i6);
                        Object objK6 = sjVar.K();
                        if (zH6 || objK6 == w4Var) {
                            objK6 = new cx() { // from class: i20
                                @Override // defpackage.cx
                                public final Object a() {
                                    gm0 gm0Var2 = gm0Var;
                                    wi0.j(wqVar, gm0Var2, xq.a((xq) gm0Var2.getValue(), 0.0f, 0.0f, 0.0f, 0.0f, i6, 63));
                                    return ie1.a;
                                }
                            };
                            sjVar.d0(objK6);
                        }
                        sjVar.p(false);
                        wi0.a(str, true, z4, (cx) objK6, sjVar, 48, 0);
                        i6 = i7;
                    }
                    sjVar.p(false);
                    sjVar.p(true);
                    sjVar.p(false);
                } else if (iG != 2) {
                    sjVar3.U(-1095714060);
                    sjVar = sjVar3;
                    hb1.b("Markup & Draw layer ready", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(ae1.a)).k, sjVar, 390, 0, 65530);
                    sjVar.p(false);
                } else {
                    sjVar = sjVar3;
                    sjVar.U(-1095960541);
                    float f4 = ((xq) gm0Var.getValue()).f;
                    hg hgVar4 = new hg(-45.0f, 45.0f);
                    sjVar.U(934480527);
                    boolean zH7 = sjVar.h(wqVar);
                    Object objK7 = sjVar.K();
                    if (zH7 || objK7 == w4Var) {
                        final int i8 = 3;
                        objK7 = new ex() { // from class: h20
                            @Override // defpackage.ex
                            public final Object g(Object obj10) {
                                Float f5 = (Float) obj10;
                                switch (i8) {
                                    case 0:
                                        float fFloatValue = f5.floatValue();
                                        gm0 gm0Var2 = gm0Var;
                                        wi0.j(wqVar, gm0Var2, xq.a((xq) gm0Var2.getValue(), fFloatValue, 0.0f, 0.0f, 0.0f, 0, 126));
                                        break;
                                    case 1:
                                        float fFloatValue2 = f5.floatValue();
                                        gm0 gm0Var3 = gm0Var;
                                        wi0.j(wqVar, gm0Var3, xq.a((xq) gm0Var3.getValue(), 0.0f, fFloatValue2, 0.0f, 0.0f, 0, 125));
                                        break;
                                    case 2:
                                        float fFloatValue3 = f5.floatValue();
                                        gm0 gm0Var4 = gm0Var;
                                        wi0.j(wqVar, gm0Var4, xq.a((xq) gm0Var4.getValue(), 0.0f, 0.0f, fFloatValue3, 0.0f, 0, 123));
                                        break;
                                    default:
                                        float fFloatValue4 = f5.floatValue();
                                        gm0 gm0Var5 = gm0Var;
                                        wi0.j(wqVar, gm0Var5, xq.a((xq) gm0Var5.getValue(), 0.0f, 0.0f, 0.0f, fFloatValue4, 0, 95));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(objK7);
                    }
                    sjVar.p(false);
                    wi0.h("Straighten (°)", f4, hgVar4, (ex) objK7, sjVar, 6);
                    sjVar.p(false);
                }
                en0.b(sjVar, c.c(mk0Var, 8));
                FillElement fillElement2 = c.a;
                sy0 sy0VarA2 = ry0.a(z7.d, i9Var, sjVar, 6);
                int i9 = sjVar.P;
                zr0 zr0VarM4 = sjVar.m();
                pk0 pk0VarZ4 = f60.z(sjVar, fillElement2);
                lj.b.getClass();
                ck ckVar3 = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar3);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, kj.e, sy0VarA2);
                wk0.H(sjVar, kj.d, zr0VarM4);
                u3 u3Var6 = kj.f;
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i9))) {
                    z1.s(i9, sjVar, i9, u3Var6);
                }
                wk0.H(sjVar, kj.c, pk0VarZ4);
                sjVar.U(-51058882);
                int i10 = 0;
                for (Object obj10 : mg.a0("Adjust", "Filters", "Crop", "Markup")) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        mg.d0();
                        throw null;
                    }
                    String str2 = (String) obj10;
                    boolean z5 = or0Var2.g() == i10;
                    sjVar.U(-989613835);
                    boolean zD = sjVar.d(i10);
                    Object objK8 = sjVar.K();
                    if (zD || objK8 == w4Var) {
                        or0Var = or0Var2;
                        objK8 = new vs(i10, or0Var);
                        sjVar.d0(objK8);
                    } else {
                        or0Var = or0Var2;
                    }
                    sjVar.p(false);
                    wi0.a(str2, true, z5, (cx) objK8, sjVar, 48, 0);
                    or0Var2 = or0Var;
                    i10 = i11;
                }
                sjVar.p(false);
                sjVar.p(true);
                sjVar.p(true);
                return ie1Var;
        }
    }

    public ys(at atVar, ex exVar, or0 or0Var) {
        this.f = atVar;
        this.g = exVar;
        this.e = or0Var;
    }
}
