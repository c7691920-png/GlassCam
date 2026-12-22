package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j31 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ z21 f;

    public /* synthetic */ j31(int i, bd bdVar, z21 z21Var) {
        this.d = i;
        this.e = bdVar;
        this.f = z21Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        boolean z;
        Object obj3;
        ie1 ie1Var = ie1.a;
        w4 w4Var = nj.a;
        Object obj4 = this.e;
        mk0 mk0Var = mk0.a;
        final z21 z21Var = this.f;
        final int i = 2;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    float f = 14;
                    pk0 pk0VarA = b.a(mk0Var, f);
                    x7 x7Var = z7.a;
                    ih ihVarA = gh.a(new w7(10), d2.p, sjVar, 6);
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
                    pk0 pk0VarP = en0.p(mk0Var, en0.z(sjVar));
                    float f2 = 8;
                    w7 w7Var = new w7(f2);
                    i9 i9Var = d2.n;
                    sy0 sy0VarA = ry0.a(w7Var, i9Var, sjVar, 6);
                    int i3 = sjVar.P;
                    float f3 = f2;
                    zr0 zr0VarM2 = sjVar.m();
                    pk0 pk0VarZ2 = f60.z(sjVar, pk0VarP);
                    sjVar.X();
                    i9 i9Var2 = i9Var;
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
                    sjVar.U(1277751455);
                    Iterator it = CameraUiStateHolder$StabilizationMode.g.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        j9 j9Var = d2.e;
                        it0 it0Var = yi0.f;
                        int i4 = 12;
                        bd bdVar = (bd) obj4;
                        if (!zHasNext) {
                            sjVar.p(false);
                            sjVar.p(true);
                            x7 x7Var2 = z7.a;
                            sy0 sy0VarA2 = ry0.a(new w7(f3), i9Var2, sjVar, 6);
                            int i5 = sjVar.P;
                            zr0 zr0VarM3 = sjVar.m();
                            pk0 pk0VarZ3 = f60.z(sjVar, mk0Var);
                            lj.b.getClass();
                            ck ckVar2 = kj.b;
                            sjVar.X();
                            if (sjVar.O) {
                                sjVar.l(ckVar2);
                            } else {
                                sjVar.g0();
                            }
                            wk0.H(sjVar, kj.e, sy0VarA2);
                            wk0.H(sjVar, kj.d, zr0VarM3);
                            u3 u3Var5 = kj.f;
                            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                                z1.s(i5, sjVar, i5, u3Var5);
                            }
                            wk0.H(sjVar, kj.c, pk0VarZ3);
                            sjVar.U(1277788945);
                            for (CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode : CameraUiStateHolder$HorizonLockMode.f) {
                                pk0 pk0VarB = a.b(g60.z(mk0Var, oy0.a(f)), bdVar.m == cameraUiStateHolder$HorizonLockMode ? m51.g : m51.c, it0Var);
                                sjVar.U(639165834);
                                boolean zF = sjVar.f(z21Var) | sjVar.f(bdVar) | sjVar.f(cameraUiStateHolder$HorizonLockMode);
                                Object objK = sjVar.K();
                                Object obj5 = objK;
                                if (zF || objK == w4Var) {
                                    i31 i31Var = new i31(z21Var, bdVar, cameraUiStateHolder$HorizonLockMode);
                                    sjVar.d0(i31Var);
                                    obj5 = i31Var;
                                }
                                sjVar.p(false);
                                pk0 pk0VarB2 = b.b(f60.k(pk0VarB, false, (cx) obj5, 7), i4, 6);
                                cj0 cj0VarE = aa.e(j9Var);
                                int i6 = sjVar.P;
                                zr0 zr0VarM4 = sjVar.m();
                                pk0 pk0VarZ4 = f60.z(sjVar, pk0VarB2);
                                lj.b.getClass();
                                ck ckVar3 = kj.b;
                                sjVar.X();
                                if (sjVar.O) {
                                    sjVar.l(ckVar3);
                                } else {
                                    sjVar.g0();
                                }
                                wk0.H(sjVar, kj.e, cj0VarE);
                                wk0.H(sjVar, kj.d, zr0VarM4);
                                u3 u3Var6 = kj.f;
                                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i6))) {
                                    z1.s(i6, sjVar, i6, u3Var6);
                                }
                                wk0.H(sjVar, kj.c, pk0VarZ4);
                                hb1.b("Horizon ".concat(k81.u(cameraUiStateHolder$HorizonLockMode.name())), null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, 384, 0, 65530);
                                sjVar.p(true);
                                bdVar = bdVar;
                                i4 = 12;
                            }
                            sjVar.p(false);
                            sjVar.p(true);
                            sjVar.p(true);
                        } else {
                            CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode = (CameraUiStateHolder$StabilizationMode) it.next();
                            boolean z2 = bdVar.l == cameraUiStateHolder$StabilizationMode;
                            pk0 pk0VarB3 = a.b(g60.z(mk0Var, oy0.a(f)), z2 ? m51.e : m51.c, it0Var);
                            sjVar.U(639128391);
                            boolean zF2 = sjVar.f(z21Var) | sjVar.f(cameraUiStateHolder$StabilizationMode) | sjVar.f(bdVar);
                            Object objK2 = sjVar.K();
                            Object obj6 = objK2;
                            if (zF2 || objK2 == w4Var) {
                                i31 i31Var2 = new i31(z21Var, cameraUiStateHolder$StabilizationMode, bdVar);
                                sjVar.d0(i31Var2);
                                obj6 = i31Var2;
                            }
                            sjVar.p(false);
                            pk0 pk0VarB4 = b.b(f60.k(pk0VarB3, false, (cx) obj6, 7), 12, 6);
                            cj0 cj0VarE2 = aa.e(j9Var);
                            int i7 = sjVar.P;
                            zr0 zr0VarM5 = sjVar.m();
                            pk0 pk0VarZ5 = f60.z(sjVar, pk0VarB4);
                            lj.b.getClass();
                            ck ckVar4 = kj.b;
                            sjVar.X();
                            if (sjVar.O) {
                                sjVar.l(ckVar4);
                            } else {
                                sjVar.g0();
                            }
                            wk0.H(sjVar, kj.e, cj0VarE2);
                            wk0.H(sjVar, kj.d, zr0VarM5);
                            u3 u3Var7 = kj.f;
                            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i7))) {
                                z1.s(i7, sjVar, i7, u3Var7);
                            }
                            wk0.H(sjVar, kj.c, pk0VarZ5);
                            hb1.b(k81.u(cameraUiStateHolder$StabilizationMode.name()), null, z2 ? sg.b : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).n, sjVar, 0, 0, 65530);
                            sjVar.p(true);
                            f3 = f3;
                            i9Var2 = i9Var2;
                        }
                    }
                }
                break;
            case 1:
                sj sjVar2 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    pk0 pk0VarA2 = b.a(mk0Var, 14);
                    ih ihVarA2 = gh.a(z7.b, d2.p, sjVar2, 0);
                    int i8 = sjVar2.P;
                    zr0 zr0VarM6 = sjVar2.m();
                    pk0 pk0VarZ6 = f60.z(sjVar2, pk0VarA2);
                    lj.b.getClass();
                    ck ckVar5 = kj.b;
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar5);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, kj.e, ihVarA2);
                    wk0.H(sjVar2, kj.d, zr0VarM6);
                    u3 u3Var8 = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i8))) {
                        z1.s(i8, sjVar2, i8, u3Var8);
                    }
                    wk0.H(sjVar2, kj.c, pk0VarZ6);
                    final bd bdVar2 = (bd) obj4;
                    boolean z3 = bdVar2.v;
                    sjVar2.U(1593456077);
                    boolean zF3 = sjVar2.f(z21Var) | sjVar2.f(bdVar2);
                    Object objK3 = sjVar2.K();
                    if (zF3 || objK3 == w4Var) {
                        z = false;
                        final boolean z4 = false ? 1 : 0;
                        ex exVar = new ex() { // from class: l31
                            @Override // defpackage.ex
                            public final Object g(Object obj7) {
                                switch (z4) {
                                    case 0:
                                        Boolean bool = (Boolean) obj7;
                                        bool.booleanValue();
                                        hx hxVar = z21Var.d;
                                        bd bdVar3 = bdVar2;
                                        hxVar.e(bool, Integer.valueOf(bdVar3.w), Integer.valueOf(bdVar3.x));
                                        break;
                                    case 1:
                                        z21Var.d.e(Boolean.TRUE, Integer.valueOf((int) ((Float) obj7).floatValue()), Integer.valueOf(bdVar2.x));
                                        break;
                                    default:
                                        z21Var.d.e(Boolean.TRUE, Integer.valueOf(bdVar2.w), Integer.valueOf((int) ((Float) obj7).floatValue()));
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar2.d0(exVar);
                        obj3 = exVar;
                    } else {
                        z = false;
                        obj3 = objK3;
                    }
                    sjVar2.p(z);
                    vn0.f("Enable Haptics", z3, (ex) obj3, sjVar2, 6);
                    sjVar2.U(1593462457);
                    if (bdVar2.v) {
                        en0.b(sjVar2, c.c(mk0Var, 6));
                        StringBuilder sb = new StringBuilder("Intensity: ");
                        int i9 = bdVar2.w;
                        String strO = z1.o(sb, i9, "%");
                        d81 d81Var = ae1.a;
                        vb1 vb1Var = ((zd1) sjVar2.k(d81Var)).l;
                        long j = m51.j;
                        hb1.b(strO, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar2, 384, 0, 65530);
                        float f4 = i9;
                        sjVar2.U(1593477843);
                        boolean zF4 = sjVar2.f(z21Var) | sjVar2.f(bdVar2);
                        Object objK4 = sjVar2.K();
                        Object obj7 = objK4;
                        if (zF4 || objK4 == w4Var) {
                            final int i10 = 1;
                            ex exVar2 = new ex() { // from class: l31
                                @Override // defpackage.ex
                                public final Object g(Object obj8) {
                                    switch (i10) {
                                        case 0:
                                            Boolean bool = (Boolean) obj8;
                                            bool.booleanValue();
                                            hx hxVar = z21Var.d;
                                            bd bdVar3 = bdVar2;
                                            hxVar.e(bool, Integer.valueOf(bdVar3.w), Integer.valueOf(bdVar3.x));
                                            break;
                                        case 1:
                                            z21Var.d.e(Boolean.TRUE, Integer.valueOf((int) ((Float) obj8).floatValue()), Integer.valueOf(bdVar2.x));
                                            break;
                                        default:
                                            z21Var.d.e(Boolean.TRUE, Integer.valueOf(bdVar2.w), Integer.valueOf((int) ((Float) obj8).floatValue()));
                                            break;
                                    }
                                    return ie1.a;
                                }
                            };
                            sjVar2.d0(exVar2);
                            obj7 = exVar2;
                        }
                        ex exVar3 = (ex) obj7;
                        sjVar2.p(false);
                        hg hgVar = new hg(5.0f, 100.0f);
                        p41 p41Var = p41.a;
                        long j2 = m51.g;
                        androidx.compose.material3.b.a(f4, exVar3, null, false, hgVar, 0, null, p41.c(j2, j2, sjVar2), null, sjVar2, 0);
                        StringBuilder sb2 = new StringBuilder("Duration: ");
                        int i11 = bdVar2.x;
                        hb1.b(z1.o(sb2, i11, " ms"), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).l, sjVar2, 384, 0, 65530);
                        float f5 = i11;
                        sjVar2.U(1593502033);
                        boolean zF5 = sjVar2.f(z21Var) | sjVar2.f(bdVar2);
                        Object objK5 = sjVar2.K();
                        Object obj8 = objK5;
                        if (zF5 || objK5 == w4Var) {
                            ex exVar4 = new ex() { // from class: l31
                                @Override // defpackage.ex
                                public final Object g(Object obj9) {
                                    switch (i) {
                                        case 0:
                                            Boolean bool = (Boolean) obj9;
                                            bool.booleanValue();
                                            hx hxVar = z21Var.d;
                                            bd bdVar3 = bdVar2;
                                            hxVar.e(bool, Integer.valueOf(bdVar3.w), Integer.valueOf(bdVar3.x));
                                            break;
                                        case 1:
                                            z21Var.d.e(Boolean.TRUE, Integer.valueOf((int) ((Float) obj9).floatValue()), Integer.valueOf(bdVar2.x));
                                            break;
                                        default:
                                            z21Var.d.e(Boolean.TRUE, Integer.valueOf(bdVar2.w), Integer.valueOf((int) ((Float) obj9).floatValue()));
                                            break;
                                    }
                                    return ie1.a;
                                }
                            };
                            sjVar2.d0(exVar4);
                            obj8 = exVar4;
                        }
                        sjVar2.p(false);
                        androidx.compose.material3.b.a(f5, (ex) obj8, null, false, new hg(4.0f, 60.0f), 0, null, p41.c(j2, j2, sjVar2), null, sjVar2, 0);
                    }
                    sjVar2.p(false);
                    sjVar2.p(true);
                }
                break;
            default:
                sj sjVar3 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    vn0.c("Experimental LUT & SmoothISP Studio", "Open >", z21Var.h, sjVar3, 54);
                    vn0.a(sjVar3, 0);
                    float f6 = 14;
                    pk0 pk0VarA3 = b.a(mk0Var, f6);
                    ih ihVarA3 = gh.a(z7.b, d2.p, sjVar3, 0);
                    int i12 = sjVar3.P;
                    zr0 zr0VarM7 = sjVar3.m();
                    pk0 pk0VarZ7 = f60.z(sjVar3, pk0VarA3);
                    lj.b.getClass();
                    ck ckVar6 = kj.b;
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar6);
                    } else {
                        sjVar3.g0();
                    }
                    u3 u3Var9 = kj.e;
                    wk0.H(sjVar3, u3Var9, ihVarA3);
                    u3 u3Var10 = kj.d;
                    wk0.H(sjVar3, u3Var10, zr0VarM7);
                    u3 u3Var11 = kj.f;
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i12))) {
                        z1.s(i12, sjVar3, i12, u3Var11);
                    }
                    u3 u3Var12 = kj.c;
                    wk0.H(sjVar3, u3Var12, pk0VarZ7);
                    hb1.b("Language (26 Locales)", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(ae1.a)).h, sjVar3, 390, 0, 65530);
                    float f7 = 8;
                    en0.b(sjVar3, c.c(mk0Var, f7));
                    pk0 pk0VarP2 = en0.p(mk0Var, en0.z(sjVar3));
                    sy0 sy0VarA3 = ry0.a(new w7(f7), d2.n, sjVar3, 6);
                    int i13 = sjVar3.P;
                    zr0 zr0VarM8 = sjVar3.m();
                    pk0 pk0VarZ8 = f60.z(sjVar3, pk0VarP2);
                    sjVar3.X();
                    if (sjVar3.O) {
                        sjVar3.l(ckVar6);
                    } else {
                        sjVar3.g0();
                    }
                    wk0.H(sjVar3, u3Var9, sy0VarA3);
                    wk0.H(sjVar3, u3Var10, zr0VarM8);
                    if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i13))) {
                        z1.s(i13, sjVar3, i13, u3Var11);
                    }
                    wk0.H(sjVar3, u3Var12, pk0VarZ8);
                    sjVar3.U(1277945953);
                    for (n51 n51Var : o51.a) {
                        pk0 pk0VarB5 = a.b(g60.z(mk0Var, oy0.a(f6)), g60.p(((o31) obj4).h, n51Var.a) ? m51.g : m51.c, yi0.f);
                        sjVar3.U(639323285);
                        boolean zF6 = sjVar3.f(z21Var) | sjVar3.f(n51Var);
                        Object objK6 = sjVar3.K();
                        Object obj9 = objK6;
                        if (zF6 || objK6 == w4Var) {
                            rb rbVar = new rb(5, z21Var, n51Var);
                            sjVar3.d0(rbVar);
                            obj9 = rbVar;
                        }
                        sjVar3.p(false);
                        pk0 pk0VarB6 = b.b(f60.k(pk0VarB5, false, (cx) obj9, 7), 10, 6);
                        cj0 cj0VarE3 = aa.e(d2.e);
                        int i14 = sjVar3.P;
                        zr0 zr0VarM9 = sjVar3.m();
                        pk0 pk0VarZ9 = f60.z(sjVar3, pk0VarB6);
                        lj.b.getClass();
                        ck ckVar7 = kj.b;
                        sjVar3.X();
                        if (sjVar3.O) {
                            sjVar3.l(ckVar7);
                        } else {
                            sjVar3.g0();
                        }
                        wk0.H(sjVar3, kj.e, cj0VarE3);
                        wk0.H(sjVar3, kj.d, zr0VarM9);
                        u3 u3Var13 = kj.f;
                        if (sjVar3.O || !g60.p(sjVar3.K(), Integer.valueOf(i14))) {
                            z1.s(i14, sjVar3, i14, u3Var13);
                        }
                        wk0.H(sjVar3, kj.c, pk0VarZ9);
                        hb1.b(n51Var.b, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar3.k(ae1.a)).n, sjVar3, 384, 0, 65530);
                        sjVar3.p(true);
                    }
                    sjVar3.p(false);
                    sjVar3.p(true);
                    sjVar3.p(true);
                }
                break;
        }
        return ie1Var;
    }

    public j31(z21 z21Var, o31 o31Var) {
        this.d = 2;
        this.f = z21Var;
        this.e = o31Var;
    }
}
