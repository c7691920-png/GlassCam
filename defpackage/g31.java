package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g31 implements gx {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public g31(bd bdVar, z21 z21Var, o31 o31Var) {
        this.d = 1;
        this.e = bdVar;
        this.f = z21Var;
        this.g = o31Var;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0305  */
    /* JADX WARN: Code duplicated, block: B:72:0x0309  */
    /* JADX WARN: Code duplicated, block: B:77:0x032a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ?? r1;
        Object obj3;
        final int i;
        Object obj4;
        w4 w4Var;
        Object obj5;
        int i2;
        ck ckVar;
        u3 u3Var;
        w4 w4Var2 = nj.a;
        ie1 ie1Var = ie1.a;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.g;
        final int i3 = 2;
        final int i4 = 3;
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    o31 o31Var = (o31) obj8;
                    sjVar.U(-462456145);
                    final z21 z21Var = (z21) obj6;
                    boolean zF = sjVar.f(z21Var);
                    Object objK = sjVar.K();
                    if (zF || objK == w4Var2) {
                        r1 = 0;
                        final boolean z = false ? 1 : 0;
                        ex exVar = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj9) {
                                int i5 = z;
                                Boolean bool = (Boolean) obj9;
                                bool.booleanValue();
                                switch (i5) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar);
                        obj3 = exVar;
                    } else {
                        r1 = 0;
                        obj3 = objK;
                    }
                    sjVar.p(r1);
                    vn0.f("Camera Mode", o31Var.c, (ex) obj3, sjVar, 6);
                    vn0.a(sjVar, r1);
                    sjVar.U(-462449005);
                    boolean zF2 = sjVar.f(z21Var);
                    Object objK2 = sjVar.K();
                    Object obj9 = objK2;
                    if (zF2 || objK2 == w4Var2) {
                        final int i5 = 1;
                        ex exVar2 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj10) {
                                int i6 = i5;
                                Boolean bool = (Boolean) obj10;
                                bool.booleanValue();
                                switch (i6) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar2);
                        obj9 = exVar2;
                    }
                    sjVar.p(false);
                    vn0.f("Creative Controls", o31Var.d, (ex) obj9, sjVar, 6);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462441840);
                    boolean zF3 = sjVar.f(z21Var);
                    Object objK3 = sjVar.K();
                    Object obj10 = objK3;
                    if (zF3 || objK3 == w4Var2) {
                        ex exVar3 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj11) {
                                int i6 = i3;
                                Boolean bool = (Boolean) obj11;
                                bool.booleanValue();
                                switch (i6) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar3);
                        obj10 = exVar3;
                    }
                    sjVar.p(false);
                    vn0.f("Depth Control  (ƒ)", o31Var.e, (ex) obj10, sjVar, 6);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462434579);
                    boolean zF4 = sjVar.f(z21Var);
                    Object objK4 = sjVar.K();
                    Object obj11 = objK4;
                    if (zF4 || objK4 == w4Var2) {
                        ex exVar4 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj12) {
                                int i6 = i4;
                                Boolean bool = (Boolean) obj12;
                                bool.booleanValue();
                                switch (i6) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar4);
                        obj11 = exVar4;
                    }
                    sjVar.p(false);
                    vn0.f("Exposure Adjustment  (EV)", o31Var.f, (ex) obj11, sjVar, 6);
                    vn0.a(sjVar, 0);
                    bd bdVar = (bd) obj7;
                    boolean z2 = bdVar.y;
                    sjVar.U(-462428119);
                    boolean zF5 = sjVar.f(z21Var);
                    Object objK5 = sjVar.K();
                    Object obj12 = objK5;
                    if (zF5 || objK5 == w4Var2) {
                        final int i6 = 4;
                        ex exVar5 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj13) {
                                int i7 = i6;
                                Boolean bool = (Boolean) obj13;
                                bool.booleanValue();
                                switch (i7) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar5);
                        obj12 = exVar5;
                    }
                    sjVar.p(false);
                    vn0.f("Scan QR Codes", z2, (ex) obj12, sjVar, 6);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462421462);
                    boolean zF6 = sjVar.f(z21Var);
                    Object objK6 = sjVar.K();
                    Object obj13 = objK6;
                    if (zF6 || objK6 == w4Var2) {
                        final int i7 = 5;
                        ex exVar6 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj14) {
                                int i8 = i7;
                                Boolean bool = (Boolean) obj14;
                                bool.booleanValue();
                                switch (i8) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar6);
                        obj13 = exVar6;
                    }
                    sjVar.p(false);
                    vn0.f("Show Detected Text", bdVar.z, (ex) obj13, sjVar, 6);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462414709);
                    boolean zF7 = sjVar.f(z21Var);
                    Object objK7 = sjVar.K();
                    if (zF7 || objK7 == w4Var2) {
                        i = 6;
                        ex exVar7 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj14) {
                                int i8 = i;
                                Boolean bool = (Boolean) obj14;
                                bool.booleanValue();
                                switch (i8) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar7);
                        obj4 = exVar7;
                    } else {
                        i = 6;
                        obj4 = objK7;
                    }
                    sjVar.p(false);
                    vn0.f("Lens Correction", bdVar.A, (ex) obj4, sjVar, i);
                    vn0.a(sjVar, 0);
                    sjVar.U(-462407925);
                    boolean zF8 = sjVar.f(z21Var);
                    Object objK8 = sjVar.K();
                    Object obj14 = objK8;
                    if (zF8 || objK8 == w4Var2) {
                        final int i8 = 7;
                        ex exVar8 = new ex() { // from class: f31
                            @Override // defpackage.ex
                            public final Object g(Object obj15) {
                                int i9 = i8;
                                Boolean bool = (Boolean) obj15;
                                bool.booleanValue();
                                switch (i9) {
                                    case 0:
                                        z21Var.f.f("preserve_mode", bool);
                                        break;
                                    case 1:
                                        z21Var.f.f("preserve_creative", bool);
                                        break;
                                    case 2:
                                        z21Var.f.f("preserve_depth", bool);
                                        break;
                                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                        z21Var.f.f("preserve_ev", bool);
                                        break;
                                    case 4:
                                        z21Var.f.f("scan_qr", bool);
                                        break;
                                    case 5:
                                        z21Var.f.f("show_ocr", bool);
                                        break;
                                    case 6:
                                        z21Var.f.f("lens_corr", bool);
                                        break;
                                    default:
                                        z21Var.f.f("open_gate", bool);
                                        break;
                                }
                                return ie1.a;
                            }
                        };
                        sjVar.d0(exVar8);
                        obj14 = exVar8;
                    }
                    sjVar.p(false);
                    vn0.f("OpenGate Resolution", o31Var.g, (ex) obj14, sjVar, 6);
                    vn0.a(sjVar, 0);
                    vn0.c("Import GCam XML Config", "Universal", z21Var.i, sjVar, 54);
                }
                break;
            case 1:
                sj sjVar2 = (sj) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    mk0 mk0Var = mk0.a;
                    float f = 14;
                    pk0 pk0VarA = b.a(mk0Var, f);
                    ih ihVarA = gh.a(z7.b, d2.p, sjVar2, 0);
                    int i9 = sjVar2.P;
                    zr0 zr0VarM = sjVar2.m();
                    pk0 pk0VarZ = f60.z(sjVar2, pk0VarA);
                    lj.b.getClass();
                    ck ckVar2 = kj.b;
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar2);
                    } else {
                        sjVar2.g0();
                    }
                    u3 u3Var2 = kj.e;
                    wk0.H(sjVar2, u3Var2, ihVarA);
                    u3 u3Var3 = kj.d;
                    wk0.H(sjVar2, u3Var3, zr0VarM);
                    u3 u3Var4 = kj.f;
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i9))) {
                        z1.s(i9, sjVar2, i9, u3Var4);
                    }
                    u3 u3Var5 = kj.c;
                    wk0.H(sjVar2, u3Var5, pk0VarZ);
                    FillElement fillElement = c.a;
                    sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar2, 54);
                    int i10 = sjVar2.P;
                    zr0 zr0VarM2 = sjVar2.m();
                    pk0 pk0VarZ2 = f60.z(sjVar2, fillElement);
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar2);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, u3Var2, sy0VarA);
                    wk0.H(sjVar2, u3Var3, zr0VarM2);
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i10))) {
                        z1.s(i10, sjVar2, i10, u3Var4);
                    }
                    wk0.H(sjVar2, u3Var5, pk0VarZ2);
                    d81 d81Var = ae1.a;
                    hb1.b("UI Scale", null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).h, sjVar2, 390, 0, 65530);
                    bd bdVar2 = (bd) obj7;
                    hb1.b(((int) (bdVar2.u * 100)) + "%", null, m51.g, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(d81Var)).h, sjVar2, 384, 0, 65530);
                    sjVar2.p(true);
                    float f2 = (float) 10;
                    en0.b(sjVar2, c.c(mk0Var, f2));
                    float f3 = f2;
                    w4 w4Var3 = w4Var2;
                    mk0 mk0Var2 = mk0Var;
                    bd bdVar3 = bdVar2;
                    List listA0 = mg.a0(new er0(Float.valueOf(0.85f), "85%"), new er0(Float.valueOf(0.9f), "90% Compact"), new er0(Float.valueOf(0.95f), "95%"), new er0(Float.valueOf(1.0f), "100%"), new er0(Float.valueOf(1.05f), "105%"), new er0(Float.valueOf(1.1f), "110%"));
                    pk0 pk0VarP = en0.p(fillElement, en0.z(sjVar2));
                    float f4 = 8;
                    w7 w7Var = new w7(f4);
                    i9 i9Var = d2.n;
                    sy0 sy0VarA2 = ry0.a(w7Var, i9Var, sjVar2, 6);
                    int i11 = sjVar2.P;
                    zr0 zr0VarM3 = sjVar2.m();
                    pk0 pk0VarZ3 = f60.z(sjVar2, pk0VarP);
                    sjVar2.X();
                    if (sjVar2.O) {
                        sjVar2.l(ckVar2);
                    } else {
                        sjVar2.g0();
                    }
                    wk0.H(sjVar2, u3Var2, sy0VarA2);
                    wk0.H(sjVar2, u3Var3, zr0VarM3);
                    if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i11))) {
                        z1.s(i11, sjVar2, i11, u3Var4);
                    }
                    wk0.H(sjVar2, u3Var5, pk0VarZ3);
                    sjVar2.U(1277665186);
                    Iterator it = listA0.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        j9 j9Var = d2.e;
                        z21 z21Var2 = (z21) obj6;
                        it0 it0Var = yi0.f;
                        if (!zHasNext) {
                            w4 w4Var4 = w4Var3;
                            mk0 mk0Var3 = mk0Var2;
                            sjVar2.p(false);
                            sjVar2.p(true);
                            en0.b(sjVar2, c.c(mk0Var3, 12));
                            x7 x7Var = z7.a;
                            sy0 sy0VarA3 = ry0.a(new w7(f4), i9Var, sjVar2, 6);
                            int i12 = sjVar2.P;
                            zr0 zr0VarM4 = sjVar2.m();
                            pk0 pk0VarZ4 = f60.z(sjVar2, mk0Var3);
                            lj.b.getClass();
                            ck ckVar3 = kj.b;
                            sjVar2.X();
                            if (sjVar2.O) {
                                sjVar2.l(ckVar3);
                            } else {
                                sjVar2.g0();
                            }
                            wk0.H(sjVar2, kj.e, sy0VarA3);
                            wk0.H(sjVar2, kj.d, zr0VarM4);
                            u3 u3Var6 = kj.f;
                            if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i12))) {
                                z1.s(i12, sjVar2, i12, u3Var6);
                            }
                            wk0.H(sjVar2, kj.c, pk0VarZ4);
                            sjVar2.U(1277698186);
                            for (LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode : LiquidGlassThemeEngine$OpticalMode.g) {
                                boolean z3 = ((o31) obj8).b.a == liquidGlassThemeEngine$OpticalMode;
                                pk0 pk0VarB = a.b(g60.z(mk0Var3, oy0.a(f)), z3 ? m51.e : m51.c, it0Var);
                                sjVar2.U(639075184);
                                boolean zF9 = sjVar2.f(z21Var2) | sjVar2.f(liquidGlassThemeEngine$OpticalMode);
                                Object objK9 = sjVar2.K();
                                Object obj15 = objK9;
                                if (zF9 || objK9 == w4Var4) {
                                    rb rbVar = new rb(4, z21Var2, liquidGlassThemeEngine$OpticalMode);
                                    sjVar2.d0(rbVar);
                                    obj15 = rbVar;
                                }
                                sjVar2.p(false);
                                float f5 = f3;
                                pk0 pk0VarB2 = b.b(f60.k(pk0VarB, false, (cx) obj15, 7), f5, 6);
                                cj0 cj0VarE = aa.e(j9Var);
                                int i13 = sjVar2.P;
                                zr0 zr0VarM5 = sjVar2.m();
                                pk0 pk0VarZ5 = f60.z(sjVar2, pk0VarB2);
                                lj.b.getClass();
                                ck ckVar4 = kj.b;
                                sjVar2.X();
                                if (sjVar2.O) {
                                    sjVar2.l(ckVar4);
                                } else {
                                    sjVar2.g0();
                                }
                                wk0.H(sjVar2, kj.e, cj0VarE);
                                wk0.H(sjVar2, kj.d, zr0VarM5);
                                u3 u3Var7 = kj.f;
                                if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i13))) {
                                    z1.s(i13, sjVar2, i13, u3Var7);
                                }
                                wk0.H(sjVar2, kj.c, pk0VarZ5);
                                hb1.b(k81.u(liquidGlassThemeEngine$OpticalMode.name()), null, z3 ? sg.b : sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(ae1.a)).o, sjVar2, 0, 0, 65530);
                                sjVar2.p(true);
                                f3 = f5;
                            }
                            sjVar2.p(false);
                            sjVar2.p(true);
                            sjVar2.p(true);
                        } else {
                            er0 er0Var = (er0) it.next();
                            float fFloatValue = ((Number) er0Var.d).floatValue();
                            String str = (String) er0Var.e;
                            bd bdVar4 = bdVar3;
                            mk0 mk0Var4 = mk0Var2;
                            pk0 pk0VarB3 = a.b(g60.z(mk0Var4, oy0.a(16)), (Math.abs(bdVar4.u - fFloatValue) > 0.02f ? 1 : (Math.abs(bdVar4.u - fFloatValue) == 0.02f ? 0 : -1)) < 0 ? m51.g : m51.c, it0Var);
                            sjVar2.U(639042990);
                            boolean zF10 = sjVar2.f(z21Var2) | sjVar2.c(fFloatValue);
                            Object objK10 = sjVar2.K();
                            if (zF10) {
                                w4Var = w4Var3;
                            } else {
                                w4Var = w4Var3;
                                obj5 = objK10;
                                if (objK10 == w4Var) {
                                }
                                sjVar2.p(false);
                                pk0 pk0VarB4 = b.b(f60.k(pk0VarB3, false, (cx) obj5, 7), 12, 7);
                                cj0 cj0VarE2 = aa.e(j9Var);
                                i2 = sjVar2.P;
                                zr0 zr0VarM6 = sjVar2.m();
                                pk0 pk0VarZ6 = f60.z(sjVar2, pk0VarB4);
                                lj.b.getClass();
                                ckVar = kj.b;
                                sjVar2.X();
                                if (sjVar2.O) {
                                    sjVar2.l(ckVar);
                                } else {
                                    sjVar2.g0();
                                }
                                wk0.H(sjVar2, kj.e, cj0VarE2);
                                wk0.H(sjVar2, kj.d, zr0VarM6);
                                u3Var = kj.f;
                                if (sjVar2.O || !g60.p(sjVar2.K(), Integer.valueOf(i2))) {
                                    z1.s(i2, sjVar2, i2, u3Var);
                                }
                                wk0.H(sjVar2, kj.c, pk0VarZ6);
                                hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(ae1.a)).m, sjVar2, 384, 0, 65530);
                                sjVar2.p(true);
                                bdVar3 = bdVar4;
                                w4Var3 = w4Var;
                                mk0Var2 = mk0Var4;
                            }
                            zb zbVar = new zb(z21Var2, fFloatValue, 1);
                            sjVar2.d0(zbVar);
                            obj5 = zbVar;
                            sjVar2.p(false);
                            pk0 pk0VarB5 = b.b(f60.k(pk0VarB3, false, (cx) obj5, 7), 12, 7);
                            cj0 cj0VarE3 = aa.e(j9Var);
                            i2 = sjVar2.P;
                            zr0 zr0VarM7 = sjVar2.m();
                            pk0 pk0VarZ7 = f60.z(sjVar2, pk0VarB5);
                            lj.b.getClass();
                            ckVar = kj.b;
                            sjVar2.X();
                            if (sjVar2.O) {
                                sjVar2.l(ckVar);
                            } else {
                                sjVar2.g0();
                            }
                            wk0.H(sjVar2, kj.e, cj0VarE3);
                            wk0.H(sjVar2, kj.d, zr0VarM7);
                            u3Var = kj.f;
                            if (sjVar2.O) {
                                z1.s(i2, sjVar2, i2, u3Var);
                            } else {
                                z1.s(i2, sjVar2, i2, u3Var);
                            }
                            wk0.H(sjVar2, kj.c, pk0VarZ7);
                            hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar2.k(ae1.a)).m, sjVar2, 384, 0, 65530);
                            sjVar2.p(true);
                            bdVar3 = bdVar4;
                            w4Var3 = w4Var;
                            mk0Var2 = mk0Var4;
                        }
                    }
                }
                break;
            default:
                sj sjVar3 = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar3.B()) {
                    sjVar3.P();
                } else {
                    xi0.a(((ld0) obj8).h ? p51.d : p51.c, null, (zd1) obj6, (ri) obj7, sjVar3, 0);
                }
                break;
        }
        return ie1Var;
    }

    public /* synthetic */ g31(Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.g = obj;
        this.f = obj2;
        this.e = obj3;
    }
}
