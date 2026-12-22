package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class si implements hx {
    public static final si e = new si(0);
    public static final si f = new si(1);
    public static final si g = new si(2);
    public static final si h = new si(3);
    public static final si i = new si(4);
    public static final si j = new si(5);
    public static final si k = new si(6);
    public static final si l = new si(7);
    public final /* synthetic */ int d;

    public /* synthetic */ si(int i2) {
        this.d = i2;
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
                    FillElement fillElement = c.b;
                    cj0 cj0VarE = aa.e(d2.i);
                    int i2 = sjVar.P;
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
                    if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i2))) {
                        z1.s(i2, sjVar, i2, u3Var);
                    }
                    wk0.H(sjVar, kj.c, pk0VarZ);
                    hb1.b("▣", null, sg.c, en0.o(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar, 3462, 0, 131058);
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
                    FillElement fillElement2 = c.b;
                    cj0 cj0VarE2 = aa.e(d2.i);
                    int i3 = sjVar2.P;
                    zr0 zr0VarM2 = sjVar2.m();
                    pk0 pk0VarZ2 = f60.z(sjVar2, fillElement2);
                    lj.b.getClass();
                    ck ckVar2 = kj.b;
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar2);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, kj.e, cj0VarE2);
                    wk0.H(sjVar2, kj.d, zr0VarM2);
                    u3 u3Var2 = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i3))) {
                        z1.s(i3, sjVar2, i3, u3Var2);
                    }
                    wk0.H(sjVar2, kj.c, pk0VarZ2);
                    hb1.b("ƒ", null, m51.e, en0.o(18), null, vw.i, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar2, 200070, 0, 131026);
                    sjVar2.p(true);
                }
                break;
            case 2:
                sj sjVar3 = (sj) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue3 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    FillElement fillElement3 = c.b;
                    cj0 cj0VarE3 = aa.e(d2.i);
                    int i4 = sjVar3.P;
                    zr0 zr0VarM3 = sjVar3.m();
                    pk0 pk0VarZ3 = f60.z(sjVar3, fillElement3);
                    lj.b.getClass();
                    ck ckVar3 = kj.b;
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar3);
                    } else {
                        sjVar3.g0();
                    }
                    wk0.H(sjVar3, kj.e, cj0VarE3);
                    wk0.H(sjVar3, kj.d, zr0VarM3);
                    u3 u3Var3 = kj.f;
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i4))) {
                        z1.s(i4, sjVar3, i4, u3Var3);
                    }
                    wk0.H(sjVar3, kj.c, pk0VarZ3);
                    hb1.b("⟳", null, sg.c, en0.o(20), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar3, 3462, 0, 131058);
                    sjVar3.p(true);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                sj sjVar4 = (sj) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue4 & 17) == 16 && sjVar4.B()) {
                    sjVar4.P();
                } else {
                    FillElement fillElement4 = c.b;
                    cj0 cj0VarE4 = aa.e(d2.i);
                    int i5 = sjVar4.P;
                    zr0 zr0VarM4 = sjVar4.m();
                    pk0 pk0VarZ4 = f60.z(sjVar4, fillElement4);
                    lj.b.getClass();
                    ck ckVar4 = kj.b;
                    sjVar4.X();
                    if (sjVar4.O) {
                        sjVar4.l(ckVar4);
                    } else {
                        sjVar4.g0();
                    }
                    wk0.H(sjVar4, kj.e, cj0VarE4);
                    wk0.H(sjVar4, kj.d, zr0VarM4);
                    u3 u3Var4 = kj.f;
                    if (sjVar4.O || !g60.p(sjVar4.K(), Integer.valueOf(i5))) {
                        z1.s(i5, sjVar4, i5, u3Var4);
                    }
                    wk0.H(sjVar4, kj.c, pk0VarZ4);
                    hb1.b("<", null, sg.c, en0.o(18), null, vw.i, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar4, 200070, 0, 131026);
                    sjVar4.p(true);
                }
                break;
            case 4:
                sj sjVar5 = (sj) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue5 & 17) == 16 && sjVar5.B()) {
                    sjVar5.P();
                } else {
                    hb1.b("Export .cube", b.b(mk0.a, 12, 7), m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar5.k(ae1.a)).m, sjVar5, 438, 0, 65528);
                }
                break;
            case 5:
                sj sjVar6 = (sj) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue6 & 17) == 16 && sjVar6.B()) {
                    sjVar6.P();
                } else {
                    hb1.b("Done", b.b(mk0.a, 14, 6), m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar6.k(ae1.a)).m, sjVar6, 438, 0, 65528);
                }
                break;
            case 6:
                sj sjVar7 = (sj) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue7 & 17) == 16 && sjVar7.B()) {
                    sjVar7.P();
                } else {
                    FillElement fillElement5 = c.b;
                    cj0 cj0VarE5 = aa.e(d2.i);
                    int i6 = sjVar7.P;
                    zr0 zr0VarM5 = sjVar7.m();
                    pk0 pk0VarZ5 = f60.z(sjVar7, fillElement5);
                    lj.b.getClass();
                    ck ckVar5 = kj.b;
                    sjVar7.X();
                    if (sjVar7.O) {
                        sjVar7.l(ckVar5);
                    } else {
                        sjVar7.g0();
                    }
                    wk0.H(sjVar7, kj.e, cj0VarE5);
                    wk0.H(sjVar7, kj.d, zr0VarM5);
                    u3 u3Var5 = kj.f;
                    if (sjVar7.O || !g60.p(sjVar7.K(), Integer.valueOf(i6))) {
                        z1.s(i6, sjVar7, i6, u3Var5);
                    }
                    wk0.H(sjVar7, kj.c, pk0VarZ5);
                    hb1.b("<", null, sg.c, en0.o(18), null, vw.i, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar7, 200070, 0, 131026);
                    sjVar7.p(true);
                }
                break;
            default:
                sj sjVar8 = (sj) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue8 & 17) == 16 && sjVar8.B()) {
                    sjVar8.P();
                } else {
                    FillElement fillElement6 = c.b;
                    cj0 cj0VarE6 = aa.e(d2.i);
                    int i7 = sjVar8.P;
                    zr0 zr0VarM6 = sjVar8.m();
                    pk0 pk0VarZ6 = f60.z(sjVar8, fillElement6);
                    lj.b.getClass();
                    ck ckVar6 = kj.b;
                    sjVar8.X();
                    if (sjVar8.O) {
                        sjVar8.l(ckVar6);
                    } else {
                        sjVar8.g0();
                    }
                    wk0.H(sjVar8, kj.e, cj0VarE6);
                    wk0.H(sjVar8, kj.d, zr0VarM6);
                    u3 u3Var6 = kj.f;
                    if (sjVar8.O || !g60.p(sjVar8.K(), Integer.valueOf(i7))) {
                        z1.s(i7, sjVar8, i7, u3Var6);
                    }
                    wk0.H(sjVar8, kj.c, pk0VarZ6);
                    hb1.b("<", null, sg.c, en0.o(18), null, vw.i, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sjVar8, 200070, 0, 131026);
                    sjVar8.p(true);
                }
                break;
        }
        return ie1.a;
    }
}
