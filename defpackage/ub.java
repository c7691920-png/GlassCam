package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ub implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ub(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        w4 w4Var = nj.a;
        final int i = 4;
        mk0 mk0Var = mk0.a;
        final int i2 = 0;
        ie1 ie1Var = ie1.a;
        Object obj4 = this.f;
        Object obj5 = this.e;
        final int i3 = 6;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    pk0 pk0VarB = b.b(mk0Var, 12, 7);
                    i9 i9Var = d2.o;
                    x7 x7Var = z7.a;
                    sy0 sy0VarA = ry0.a(new w7(6), i9Var, sjVar, 54);
                    int i4 = sjVar.P;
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
                    wk0.H(sjVar, kj.e, sy0VarA);
                    wk0.H(sjVar, kj.d, zr0VarM);
                    u3 u3Var = kj.f;
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                        z1.s(i4, sjVar, i4, u3Var);
                    }
                    wk0.H(sjVar, kj.c, pk0VarZ);
                    String strP = z1.p(new StringBuilder(), (String) obj5, " RES");
                    d81 d81Var = ae1.a;
                    hb1.b(strP, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).m, sjVar, 384, 0, 65530);
                    hb1.b(z1.p(new StringBuilder(), (String) obj4, " FPS"), null, m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).n, sjVar, 384, 0, 65530);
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
                    float f = 4;
                    pk0 pk0VarB2 = b.b(mk0Var, 6, f);
                    x7 x7Var2 = z7.a;
                    sy0 sy0VarA2 = ry0.a(new w7(f), d2.n, sjVar2, 6);
                    int i5 = sjVar2.P;
                    zr0 zr0VarM2 = sjVar2.m();
                    pk0 pk0VarZ2 = f60.z(sjVar2, pk0VarB2);
                    lj.b.getClass();
                    ck ckVar2 = kj.b;
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar2);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, kj.e, sy0VarA2);
                    wk0.H(sjVar2, kj.d, zr0VarM2);
                    u3 u3Var2 = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i5))) {
                        z1.s(i5, sjVar2, i5, u3Var2);
                    }
                    wk0.H(sjVar2, kj.c, pk0VarZ2);
                    float f2 = 1.0f;
                    List listA0 = mg.a0(Float.valueOf(0.6f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(5.0f));
                    sjVar2.U(-1524152101);
                    Iterator it = listA0.iterator();
                    while (it.hasNext()) {
                        float fFloatValue = ((Number) it.next()).floatValue();
                        boolean z = Math.abs(((bd) obj5).d - fFloatValue) < 0.15f;
                        String strValueOf = fFloatValue < f2 ? String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1)) : String.valueOf((int) fFloatValue);
                        pk0 pk0VarB3 = androidx.compose.foundation.a.b(g60.z(c.f(32), oy0.a), z ? wi0.e(3425446958L) : sg.f, yi0.f);
                        sjVar2.U(-1567192660);
                        nb nbVar = (nb) obj4;
                        boolean zF = sjVar2.f(nbVar) | sjVar2.c(fFloatValue);
                        Object objK = sjVar2.K();
                        if (zF || objK == w4Var) {
                            objK = new zb(nbVar, fFloatValue, 0);
                            sjVar2.d0(objK);
                        }
                        sjVar2.p(false);
                        pk0 pk0VarK = f60.k(pk0VarB3, false, (cx) objK, 7);
                        cj0 cj0VarE = aa.e(d2.i);
                        int i6 = sjVar2.P;
                        zr0 zr0VarM3 = sjVar2.m();
                        pk0 pk0VarZ3 = f60.z(sjVar2, pk0VarK);
                        lj.b.getClass();
                        ck ckVar3 = kj.b;
                        sjVar2.X();
                        if (sjVar2.O) {
                            sjVar2.l(ckVar3);
                        } else {
                            sjVar2.g0();
                        }
                        wk0.H(sjVar2, kj.e, cj0VarE);
                        wk0.H(sjVar2, kj.d, zr0VarM3);
                        u3 u3Var3 = kj.f;
                        if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i6))) {
                            z1.s(i6, sjVar2, i6, u3Var3);
                        }
                        wk0.H(sjVar2, kj.c, pk0VarZ3);
                        hb1.b(z ? strValueOf + "×" : strValueOf, null, z ? m51.e : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(ae1.a)).o, sjVar2, 0, 0, 65530);
                        sjVar2.p(true);
                        f2 = 1.0f;
                    }
                    sjVar2.p(false);
                    sjVar2.p(true);
                }
                break;
            case 2:
                sj sjVar3 = (sj) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    pk0 pk0VarA = b.a(androidx.compose.foundation.a.b(g60.z(c.a, oy0.a(20)), m51.b, yi0.f), 14);
                    x7 x7Var3 = z7.a;
                    ih ihVarA = gh.a(new w7(4), d2.p, sjVar3, 6);
                    int i7 = sjVar3.P;
                    zr0 zr0VarM4 = sjVar3.m();
                    pk0 pk0VarZ4 = f60.z(sjVar3, pk0VarA);
                    lj.b.getClass();
                    ck ckVar4 = kj.b;
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar4);
                    } else {
                        sjVar3.g0();
                    }
                    wk0.H(sjVar3, kj.e, ihVarA);
                    wk0.H(sjVar3, kj.d, zr0VarM4);
                    u3 u3Var4 = kj.f;
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i7))) {
                        z1.s(i7, sjVar3, i7, u3Var4);
                    }
                    wk0.H(sjVar3, kj.c, pk0VarZ4);
                    final at atVar = (at) obj5;
                    float f3 = atVar.c;
                    hg hgVar = new hg(0.5f, 1.5f);
                    long jE = wi0.e(4294919482L);
                    sjVar3.U(-911251840);
                    final ex exVar = (ex) obj4;
                    boolean zF2 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK2 = sjVar3.K();
                    if (zF2 || objK2 == w4Var) {
                        objK2 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i2) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK2);
                    }
                    sjVar3.p(false);
                    f60.e("Red Gain", f3, hgVar, jE, (ex) objK2, sjVar3, 3078);
                    hg hgVar2 = new hg(0.5f, 1.5f);
                    long j = m51.h;
                    sjVar3.U(-911245790);
                    boolean zF3 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK3 = sjVar3.K();
                    if (zF3 || objK3 == w4Var) {
                        final int i8 = 3;
                        objK3 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i8) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK3);
                    }
                    sjVar3.p(false);
                    f60.e("Green Gain", atVar.d, hgVar2, j, (ex) objK3, sjVar3, 3078);
                    hg hgVar3 = new hg(0.5f, 1.5f);
                    long j2 = m51.g;
                    sjVar3.U(-911239775);
                    boolean zF4 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK4 = sjVar3.K();
                    if (zF4 || objK4 == w4Var) {
                        objK4 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK4);
                    }
                    sjVar3.p(false);
                    f60.e("Blue Gain", atVar.e, hgVar3, j2, (ex) objK4, sjVar3, 3078);
                    hg hgVar4 = new hg(0.0f, 2.0f);
                    long j3 = m51.e;
                    sjVar3.U(-911233629);
                    boolean zF5 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK5 = sjVar3.K();
                    if (zF5 || objK5 == w4Var) {
                        final int i9 = 5;
                        objK5 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i9) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK5);
                    }
                    sjVar3.p(false);
                    f60.e("Saturation", atVar.f, hgVar4, j3, (ex) objK5, sjVar3, 3078);
                    hg hgVar5 = new hg(0.5f, 1.6f);
                    long j4 = sg.c;
                    sjVar3.U(-911228031);
                    boolean zF6 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK6 = sjVar3.K();
                    if (zF6 || objK6 == w4Var) {
                        objK6 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i3) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK6);
                    }
                    sjVar3.p(false);
                    f60.e("Contrast", atVar.g, hgVar5, j4, (ex) objK6, sjVar3, 3078);
                    hg hgVar6 = new hg(-0.35f, 0.35f);
                    sjVar3.U(-911222269);
                    boolean zF7 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK7 = sjVar3.K();
                    if (zF7 || objK7 == w4Var) {
                        final int i10 = 7;
                        objK7 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i10) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK7);
                    }
                    sjVar3.p(false);
                    f60.e("Brightness", atVar.h, hgVar6, j4, (ex) objK7, sjVar3, 3078);
                    hg hgVar7 = new hg(-0.5f, 0.5f);
                    long jE2 = wi0.e(4294942474L);
                    sjVar3.U(-911216126);
                    boolean zF8 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK8 = sjVar3.K();
                    if (zF8 || objK8 == w4Var) {
                        final int i11 = 8;
                        objK8 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i11) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK8);
                    }
                    sjVar3.p(false);
                    f60.e("HSL Warmth / Tint", atVar.i, hgVar7, jE2, (ex) objK8, sjVar3, 3078);
                    hg hgVar8 = new hg(0.0f, 2.0f);
                    sjVar3.U(-911210624);
                    boolean zF9 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK9 = sjVar3.K();
                    if (zF9 || objK9 == w4Var) {
                        final int i12 = 9;
                        objK9 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i12) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK9);
                    }
                    sjVar3.p(false);
                    f60.e("Sharpen", atVar.j, hgVar8, j4, (ex) objK9, sjVar3, 3078);
                    hg hgVar9 = new hg(0.5f, 1.6f);
                    sjVar3.U(-911204122);
                    boolean zF10 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK10 = sjVar3.K();
                    if (zF10 || objK10 == w4Var) {
                        final int i13 = 10;
                        objK10 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i13) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK10);
                    }
                    sjVar3.p(false);
                    f60.e("SmoothISP Shadow Lift", atVar.k, hgVar9, j2, (ex) objK10, sjVar3, 3078);
                    hg hgVar10 = new hg(0.6f, 1.5f);
                    sjVar3.U(-911197239);
                    boolean zF11 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK11 = sjVar3.K();
                    if (zF11 || objK11 == w4Var) {
                        final int i14 = 1;
                        objK11 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i14) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK11);
                    }
                    sjVar3.p(false);
                    f60.e("SmoothISP Highlight Roll", atVar.l, hgVar10, j2, (ex) objK11, sjVar3, 3078);
                    hg hgVar11 = new hg(0.4f, 1.6f);
                    sjVar3.U(-911190685);
                    boolean zF12 = sjVar3.f(exVar) | sjVar3.h(atVar);
                    Object objK12 = sjVar3.K();
                    if (zF12 || objK12 == w4Var) {
                        final int i15 = 2;
                        objK12 = new ex() { // from class: zs
                            @Override // defpackage.ex
                            public final Object g(Object obj6) {
                                Float f4 = (Float) obj6;
                                switch (i15) {
                                    case 0:
                                        exVar.g(at.a(atVar, null, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8187));
                                        break;
                                    case 1:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 6143));
                                        break;
                                    case 2:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 4095));
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        exVar.g(at.a(atVar, null, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8183));
                                        break;
                                    case 4:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8175));
                                        break;
                                    case 5:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8159));
                                        break;
                                    case 6:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8127));
                                        break;
                                    case 7:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8063));
                                        break;
                                    case 8:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 7935));
                                        break;
                                    case 9:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 0.0f, 7679));
                                        break;
                                    default:
                                        exVar.g(at.a(atVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f4.floatValue(), 0.0f, 0.0f, 7167));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar3.d0(objK12);
                    }
                    sjVar3.p(false);
                    f60.e("SmoothISP Clarity", atVar.m, hgVar11, j2, (ex) objK12, sjVar3, 3078);
                    sjVar3.p(true);
                    en0.b(sjVar3, c.c(mk0Var, 24));
                }
                break;
            default:
                sj sjVar4 = (sj) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue4 & 17) == 16 && sjVar4.B()) {
                    sjVar4.P();
                } else {
                    vn0.b("EXPERIMENTAL LAB & LANGUAGE", sjVar4, 6);
                    vn0.d(wi0.W(-1569567152, new j31((z21) obj5, (o31) obj4), sjVar4), sjVar4, 6);
                }
                break;
        }
        return ie1Var;
    }
}
