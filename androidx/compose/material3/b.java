package androidx.compose.material3;

import androidx.compose.foundation.d;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.a91;
import defpackage.aa;
import defpackage.c51;
import defpackage.c60;
import defpackage.cj0;
import defpackage.ck;
import defpackage.cx;
import defpackage.d2;
import defpackage.d51;
import defpackage.d81;
import defpackage.dk;
import defpackage.eq;
import defpackage.ex;
import defpackage.f60;
import defpackage.g60;
import defpackage.hg;
import defpackage.hm;
import defpackage.hx;
import defpackage.i41;
import defpackage.iv0;
import defpackage.j1;
import defpackage.j9;
import defpackage.jt0;
import defpackage.kj;
import defpackage.lj;
import defpackage.mk0;
import defpackage.nj;
import defpackage.ol0;
import defpackage.p41;
import defpackage.pk0;
import defpackage.q41;
import defpackage.r41;
import defpackage.s41;
import defpackage.sj;
import defpackage.t41;
import defpackage.t6;
import defpackage.u3;
import defpackage.u41;
import defpackage.v41;
import defpackage.v50;
import defpackage.w4;
import defpackage.wg;
import defpackage.wi0;
import defpackage.wk0;
import defpackage.x41;
import defpackage.xg;
import defpackage.y11;
import defpackage.yr;
import defpackage.z1;
import defpackage.z41;
import defpackage.zr0;
import defpackage.zu0;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final float a = d51.d;
    public static final float b;
    public static final long c;
    public static final float d;
    public static final float e;

    static {
        float f = d51.c;
        b = f;
        c = (((long) Float.floatToRawIntBits(d51.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        d = d51.a;
        e = 2;
    }

    public static final void a(float f, ex exVar, pk0 pk0Var, boolean z, hg hgVar, int i, cx cxVar, i41 i41Var, ol0 ol0Var, sj sjVar, int i2) {
        int i3;
        pk0 pk0Var2;
        ol0 ol0Var2;
        boolean z2;
        int i4;
        cx cxVar2;
        pk0 pk0Var3;
        int i5;
        cx cxVar3;
        boolean z3;
        ol0 ol0Var3;
        sjVar.V(-202044027);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.c(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.h(exVar) ? 32 : 16;
        }
        int i6 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i6 |= sjVar.f(hgVar) ? 16384 : 8192;
        }
        int i7 = i6 | 1769472;
        if ((12582912 & i2) == 0) {
            i7 |= sjVar.f(i41Var) ? 8388608 : 4194304;
        }
        int i8 = i7 | 100663296;
        if ((38347923 & i8) == 38347922 && sjVar.B()) {
            sjVar.P();
            pk0Var3 = pk0Var;
            z3 = z;
            i5 = i;
            cxVar3 = cxVar;
            ol0Var3 = ol0Var;
        } else {
            sjVar.R();
            if ((i2 & 1) == 0 || sjVar.z()) {
                mk0 mk0Var = mk0.a;
                Object objK = sjVar.K();
                if (objK == nj.a) {
                    objK = new ol0();
                    sjVar.d0(objK);
                }
                pk0Var2 = mk0Var;
                ol0Var2 = (ol0) objK;
                z2 = true;
                i4 = 0;
                cxVar2 = null;
            } else {
                sjVar.P();
                pk0Var2 = pk0Var;
                z2 = z;
                i4 = i;
                cxVar2 = cxVar;
                ol0Var2 = ol0Var;
            }
            sjVar.q();
            int i9 = i8 >> 6;
            b(f, exVar, pk0Var2, z2, cxVar2, i41Var, ol0Var2, i4, wi0.W(308249025, new r41(ol0Var2, i41Var, z2), sjVar), wi0.W(-1843234110, new s41(i41Var, z2), sjVar), hgVar, sjVar, (i8 & 14) | 905969664 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i9) | (458752 & i9) | (i9 & 3670016) | ((i8 << 6) & 29360128), (i8 >> 12) & 14);
            pk0Var3 = pk0Var2;
            i5 = i4;
            cxVar3 = cxVar2;
            z3 = z2;
            ol0Var3 = ol0Var2;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new t41(f, exVar, pk0Var3, z3, hgVar, i5, cxVar3, i41Var, ol0Var3, i2);
        }
    }

    public static final void b(float f, ex exVar, pk0 pk0Var, boolean z, cx cxVar, i41 i41Var, ol0 ol0Var, int i, hx hxVar, hx hxVar2, hg hgVar, sj sjVar, int i2, int i3) {
        int i4;
        int i5;
        sjVar.V(1191170377);
        if ((i2 & 6) == 0) {
            i4 = (sjVar.c(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= sjVar.h(exVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= sjVar.f(pk0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= sjVar.g(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= sjVar.h(cxVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= sjVar.f(i41Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= sjVar.f(ol0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= sjVar.d(i) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= sjVar.h(hxVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= sjVar.h(hxVar2) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (sjVar.f(hgVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            sjVar.R();
            if ((i2 & 1) != 0 && !sjVar.z()) {
                sjVar.P();
            }
            sjVar.q();
            boolean z2 = ((29360128 & i4) == 8388608) | ((((i5 & 14) ^ 6) > 4 && sjVar.f(hgVar)) || (i5 & 6) == 4);
            Object objK = sjVar.K();
            if (z2 || objK == nj.a) {
                objK = new c51(f, i, cxVar, hgVar);
                sjVar.d0(objK);
            }
            c51 c51Var = (c51) objK;
            c51Var.b = cxVar;
            c51Var.e = exVar;
            c51Var.c(f);
            int i6 = ((i4 >> 3) & 1008) | ((i4 >> 6) & 57344);
            int i7 = i4 >> 9;
            c(c51Var, pk0Var, z, null, ol0Var, hxVar, hxVar2, sjVar, i6 | (458752 & i7) | (i7 & 3670016));
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new u41(f, exVar, pk0Var, z, cxVar, i41Var, ol0Var, i, hxVar, hxVar2, hgVar, i2, i3);
        }
    }

    public static final void c(c51 c51Var, pk0 pk0Var, boolean z, i41 i41Var, ol0 ol0Var, hx hxVar, hx hxVar2, sj sjVar, int i) {
        int i2;
        int i3;
        i41 i41VarE;
        i41 i41Var2;
        sjVar.V(-1303883986);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(c51Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(pk0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= sjVar.f(ol0Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= sjVar.h(hxVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= sjVar.h(hxVar2) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && sjVar.B()) {
            sjVar.P();
            i41Var2 = i41Var;
        } else {
            sjVar.R();
            if ((i & 1) == 0 || sjVar.z()) {
                p41 p41Var = p41.a;
                i3 = i2 & (-7169);
                i41VarE = p41.e((wg) sjVar.k(xg.a));
            } else {
                sjVar.P();
                i3 = i2 & (-7169);
                i41VarE = i41Var;
            }
            sjVar.q();
            if (c51Var.a < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            int i4 = i3 >> 3;
            d(pk0Var, c51Var, z, ol0Var, hxVar, hxVar2, sjVar, (i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            i41Var2 = i41VarE;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new q41(c51Var, pk0Var, z, i41Var2, ol0Var, hxVar, hxVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:73:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x020c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:95:0x0247  */
    public static final void d(pk0 pk0Var, c51 c51Var, boolean z, ol0 ol0Var, hx hxVar, hx hxVar2, sj sjVar, int i) {
        int i2;
        pk0 suspendPointerInputElement;
        w4 w4Var;
        int i3;
        ck ckVar;
        u3 u3Var;
        boolean zH;
        Object objK;
        int i4;
        int i5;
        int i6 = 1;
        sjVar.V(1390990089);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(pk0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.h(c51Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= sjVar.f(ol0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= sjVar.h(hxVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= sjVar.h(hxVar2) ? 131072 : 65536;
        }
        int i7 = i2;
        if ((i7 & 74899) == 74898 && sjVar.B()) {
            sjVar.P();
        } else {
            c51Var.h = sjVar.k(dk.l) == LayoutDirection.e;
            mk0 mk0Var = mk0.a;
            if (z) {
                z41 z41Var = new z41(c51Var, null);
                jt0 jt0Var = a91.a;
                suspendPointerInputElement = new SuspendPointerInputElement(c51Var, ol0Var, z41Var, 4);
            } else {
                suspendPointerInputElement = mk0Var;
            }
            boolean z2 = c51Var.h;
            boolean zBooleanValue = ((Boolean) c51Var.k.getValue()).booleanValue();
            boolean zH2 = sjVar.h(c51Var);
            Object objK2 = sjVar.K();
            w4 w4Var2 = nj.a;
            if (zH2 || objK2 == w4Var2) {
                objK2 = new x41(c51Var, null);
                sjVar.d0(objK2);
            }
            DraggableElement draggableElement = new DraggableElement(c51Var, z, ol0Var, zBooleanValue, eq.a, (hx) objK2, z2);
            d81 d81Var = c60.a;
            pk0 pk0VarE = androidx.compose.foundation.layout.c.e(pk0Var.h(MinimumInteractiveModifier.a), b, a);
            yr yrVar = new yr(i6, c51Var, z);
            AtomicInteger atomicInteger = y11.a;
            pk0 pk0VarH = pk0VarE.h(new AppendedSemanticsElement(yrVar, false)).h(j1.b);
            float fG = c51Var.d.g();
            hg hgVar = c51Var.c;
            pk0 pk0VarH2 = d.a(pk0VarH.h(new AppendedSemanticsElement(new zu0(fG, new hg(hgVar.a, hgVar.b), c51Var.a), true)), z, ol0Var).h(suspendPointerInputElement).h(draggableElement);
            boolean zH3 = sjVar.h(c51Var);
            Object objK3 = sjVar.K();
            if (zH3) {
                w4Var = w4Var2;
            } else {
                w4Var = w4Var2;
                if (objK3 == w4Var) {
                }
                cj0 cj0Var = (cj0) objK3;
                i3 = sjVar.P;
                zr0 zr0VarM = sjVar.m();
                pk0 pk0VarZ = f60.z(sjVar, pk0VarH2);
                lj.b.getClass();
                ckVar = kj.b;
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                u3 u3Var2 = kj.e;
                wk0.H(sjVar, u3Var2, cj0Var);
                u3 u3Var3 = kj.d;
                wk0.H(sjVar, u3Var3, zr0VarM);
                u3Var = kj.f;
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i3))) {
                    z1.s(i3, sjVar, i3, u3Var);
                }
                u3 u3Var4 = kj.c;
                wk0.H(sjVar, u3Var4, pk0VarZ);
                pk0 pk0VarI = androidx.compose.foundation.layout.c.i(androidx.compose.ui.layout.a.b(SliderComponents.d));
                zH = sjVar.h(c51Var);
                objK = sjVar.K();
                if (zH || objK == w4Var) {
                    objK = new v41(c51Var, 0);
                    sjVar.d0(objK);
                }
                pk0 pk0VarD = androidx.compose.ui.layout.a.d(pk0VarI, (ex) objK);
                j9 j9Var = d2.e;
                cj0 cj0VarE = aa.e(j9Var);
                i4 = sjVar.P;
                zr0 zr0VarM2 = sjVar.m();
                pk0 pk0VarZ2 = f60.z(sjVar, pk0VarD);
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var2, cj0VarE);
                wk0.H(sjVar, u3Var3, zr0VarM2);
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                    z1.s(i4, sjVar, i4, u3Var);
                }
                wk0.H(sjVar, u3Var4, pk0VarZ2);
                int i8 = (i7 >> 3) & 14;
                hxVar.e(c51Var, sjVar, Integer.valueOf(((i7 >> 9) & 112) | i8));
                sjVar.p(true);
                pk0 pk0VarB = androidx.compose.ui.layout.a.b(SliderComponents.e);
                cj0 cj0VarE2 = aa.e(j9Var);
                i5 = sjVar.P;
                zr0 zr0VarM3 = sjVar.m();
                pk0 pk0VarZ3 = f60.z(sjVar, pk0VarB);
                sjVar.X();
                if (sjVar.O) {
                    sjVar.l(ckVar);
                } else {
                    sjVar.g0();
                }
                wk0.H(sjVar, u3Var2, cj0VarE2);
                wk0.H(sjVar, u3Var3, zr0VarM3);
                if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                    z1.s(i5, sjVar, i5, u3Var);
                }
                wk0.H(sjVar, u3Var4, pk0VarZ3);
                hxVar2.e(c51Var, sjVar, Integer.valueOf(((i7 >> 12) & 112) | i8));
                sjVar.p(true);
                sjVar.p(true);
            }
            objK3 = new a(c51Var);
            sjVar.d0(objK3);
            cj0 cj0Var2 = (cj0) objK3;
            i3 = sjVar.P;
            zr0 zr0VarM4 = sjVar.m();
            pk0 pk0VarZ4 = f60.z(sjVar, pk0VarH2);
            lj.b.getClass();
            ckVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            u3 u3Var5 = kj.e;
            wk0.H(sjVar, u3Var5, cj0Var2);
            u3 u3Var6 = kj.d;
            wk0.H(sjVar, u3Var6, zr0VarM4);
            u3Var = kj.f;
            if (sjVar.O) {
                z1.s(i3, sjVar, i3, u3Var);
            } else {
                z1.s(i3, sjVar, i3, u3Var);
            }
            u3 u3Var7 = kj.c;
            wk0.H(sjVar, u3Var7, pk0VarZ4);
            pk0 pk0VarI2 = androidx.compose.foundation.layout.c.i(androidx.compose.ui.layout.a.b(SliderComponents.d));
            zH = sjVar.h(c51Var);
            objK = sjVar.K();
            if (zH) {
                objK = new v41(c51Var, 0);
                sjVar.d0(objK);
            } else {
                objK = new v41(c51Var, 0);
                sjVar.d0(objK);
            }
            pk0 pk0VarD2 = androidx.compose.ui.layout.a.d(pk0VarI2, (ex) objK);
            j9 j9Var2 = d2.e;
            cj0 cj0VarE3 = aa.e(j9Var2);
            i4 = sjVar.P;
            zr0 zr0VarM5 = sjVar.m();
            pk0 pk0VarZ5 = f60.z(sjVar, pk0VarD2);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var5, cj0VarE3);
            wk0.H(sjVar, u3Var6, zr0VarM5);
            if (sjVar.O) {
                z1.s(i4, sjVar, i4, u3Var);
            } else {
                z1.s(i4, sjVar, i4, u3Var);
            }
            wk0.H(sjVar, u3Var7, pk0VarZ5);
            int i9 = (i7 >> 3) & 14;
            hxVar.e(c51Var, sjVar, Integer.valueOf(((i7 >> 9) & 112) | i9));
            sjVar.p(true);
            pk0 pk0VarB2 = androidx.compose.ui.layout.a.b(SliderComponents.e);
            cj0 cj0VarE4 = aa.e(j9Var2);
            i5 = sjVar.P;
            zr0 zr0VarM6 = sjVar.m();
            pk0 pk0VarZ6 = f60.z(sjVar, pk0VarB2);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var5, cj0VarE4);
            wk0.H(sjVar, u3Var6, zr0VarM6);
            if (sjVar.O) {
                z1.s(i5, sjVar, i5, u3Var);
            } else {
                z1.s(i5, sjVar, i5, u3Var);
            }
            wk0.H(sjVar, u3Var7, pk0VarZ6);
            hxVar2.e(c51Var, sjVar, Integer.valueOf(((i7 >> 12) & 112) | i9));
            sjVar.p(true);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new t6(pk0Var, c51Var, z, ol0Var, hxVar, hxVar2, i);
        }
    }

    public static final float e(float f, float f2, float f3, float[] fArr) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(hm.S(f2, f3, f4) - f);
                int i = new v50(1, length, 1).e;
                boolean z = 1 <= i;
                int i2 = z ? 1 : i;
                while (z) {
                    if (i2 != i) {
                        i2++;
                    } else {
                        if (!z) {
                            throw new NoSuchElementException();
                        }
                        z = false;
                        i2 = i2;
                    }
                    float f5 = fArr[i2];
                    float fAbs2 = Math.abs(hm.S(f2, f3, f5) - f);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f4 = f5;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? hm.S(f2, f3, fValueOf.floatValue()) : f;
    }
}
