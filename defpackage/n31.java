package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class n31 implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ o31 e;

    public /* synthetic */ n31(o31 o31Var, int i) {
        this.d = i;
        this.e = o31Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        String str;
        int i = 1;
        mk0 mk0Var = mk0.a;
        ie1 ie1Var = ie1.a;
        o31 o31Var = this.e;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    vn0.b("CAMERA IDs (ALL & HIDDEN LENSES)", sjVar, 6);
                    vn0.d(wi0.W(-1819668431, new m31(0, o31Var), sjVar), sjVar, 6);
                }
                break;
            case 1:
                sj sjVar2 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((a) obj, "$this$LiquidGlassSurface");
                if ((iIntValue2 & 17) == 16 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    pk0 pk0VarA = b.a(mk0Var, 16);
                    x7 x7Var = z7.a;
                    ih ihVarA = gh.a(new w7(6), d2.p, sjVar2, 6);
                    int i2 = sjVar2.P;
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
                    wk0.H(sjVar2, kj.e, ihVarA);
                    wk0.H(sjVar2, kj.d, zr0VarM);
                    u3 u3Var = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i2))) {
                        z1.s(i2, sjVar2, i2, u3Var);
                    }
                    wk0.H(sjVar2, kj.c, pk0VarZ);
                    d81 d81Var = ae1.a;
                    hb1.b("Smooth Camera v6.0", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).g, sjVar2, 390, 0, 65530);
                    hb1.b("Engineered by EllioWz & AmiaXf · Kotlin Compose + C++17 Core + Rust GLES 3.0 ISP", null, m51.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).l, sjVar2, 390, 0, 65530);
                    wm0 wm0Var = o31Var.o;
                    if (wm0Var != null) {
                        str = String.format(Locale.US, "Rust GPU ABI 0x%08x · GLES3=%s · 3D LUT=%s · TFLite C=%s · Sensor Tier=%d", Arrays.copyOf(new Object[]{Integer.valueOf(wm0Var.a), Boolean.valueOf(wm0Var.d), Boolean.valueOf(wm0Var.e), Boolean.valueOf(wm0Var.f), Integer.valueOf(wm0Var.h)}, 5));
                    } else {
                        str = "BuildSeal: " + (yh.isSealIntact() ? "VERIFIED" : "PENDING") + " · ABIs: arm64-v8a / armeabi-v7a / x86";
                    }
                    hb1.b(str, null, m51.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).o, sjVar2, 384, 0, 65530);
                    sjVar2.p(true);
                }
                break;
            default:
                sj sjVar3 = (sj) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    vn0.b("DEVICE INSPECTOR & ABOUT", sjVar3, 6);
                    hm.e(c.a, 22, null, false, wi0.W(-701471654, new n31(o31Var, i), sjVar3), sjVar3, 24630, 12);
                    en0.b(sjVar3, c.c(mk0Var, 24));
                }
                break;
        }
        return ie1Var;
    }
}
