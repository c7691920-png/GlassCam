package androidx.compose.material3;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.e;
import defpackage.aa;
import defpackage.c60;
import defpackage.ch;
import defpackage.cj0;
import defpackage.ck;
import defpackage.d2;
import defpackage.d81;
import defpackage.ex;
import defpackage.f60;
import defpackage.g60;
import defpackage.gx;
import defpackage.h91;
import defpackage.hy0;
import defpackage.i91;
import defpackage.iv0;
import defpackage.j91;
import defpackage.kj;
import defpackage.lj;
import defpackage.mk0;
import defpackage.nd1;
import defpackage.nj;
import defpackage.ol0;
import defpackage.pk0;
import defpackage.q51;
import defpackage.sg;
import defpackage.sj;
import defpackage.t31;
import defpackage.u3;
import defpackage.v61;
import defpackage.vi1;
import defpackage.wk0;
import defpackage.x31;
import defpackage.z1;
import defpackage.zk;
import defpackage.zr0;
import defpackage.zx0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final q51 f;
    public static final nd1 g;

    static {
        float f2 = j91.b;
        a = f2;
        b = j91.g;
        c = j91.f;
        float f3 = j91.d;
        d = f3;
        e = (f3 - f2) / 2;
        f = new q51();
        g = new nd1(100, (ch) null, 6);
    }

    public static final void a(boolean z, ex exVar, pk0 pk0Var, gx gxVar, boolean z2, h91 h91Var, ol0 ol0Var, sj sjVar, int i) {
        int i2;
        boolean z3;
        gx gxVar2;
        ol0 ol0Var2;
        pk0 pk0Var2;
        ol0 ol0Var3;
        pk0 pk0Var3;
        gx gxVar3;
        boolean z4;
        ol0 ol0Var4;
        sjVar.V(1580463220);
        if ((i & 6) == 0) {
            i2 = i | (sjVar.g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.h(exVar) ? 32 : 16;
        }
        int i3 = i2 | 28032;
        if ((i & 196608) == 0) {
            i3 |= sjVar.f(h91Var) ? 131072 : 65536;
        }
        int i4 = i3 | 1572864;
        if ((599187 & i4) == 599186 && sjVar.B()) {
            sjVar.P();
            pk0Var3 = pk0Var;
            gxVar3 = gxVar;
            z4 = z2;
            ol0Var4 = ol0Var;
        } else {
            sjVar.R();
            int i5 = i & 1;
            pk0 pk0VarA = mk0.a;
            if (i5 == 0 || sjVar.z()) {
                z3 = true;
                gxVar2 = null;
                ol0Var2 = null;
                pk0Var2 = pk0VarA;
            } else {
                sjVar.P();
                pk0Var2 = pk0Var;
                gxVar2 = gxVar;
                z3 = z2;
                ol0Var2 = ol0Var;
            }
            sjVar.q();
            sjVar.U(783532531);
            if (ol0Var2 == null) {
                Object objK = sjVar.K();
                if (objK == nj.a) {
                    objK = new ol0();
                    sjVar.d0(objK);
                }
                ol0Var3 = (ol0) objK;
            } else {
                ol0Var3 = ol0Var2;
            }
            sjVar.p(false);
            if (exVar != null) {
                d81 d81Var = c60.a;
                pk0VarA = androidx.compose.foundation.selection.a.a(MinimumInteractiveModifier.a, z, ol0Var3, z3, new hy0(), exVar);
            }
            pk0 pk0VarD = androidx.compose.foundation.layout.c.d(androidx.compose.foundation.layout.c.h(pk0Var2.h(pk0VarA)), c, d);
            float f2 = j91.a;
            int i6 = i4 << 3;
            int i7 = i4 >> 6;
            b(pk0VarD, z, z3, h91Var, gxVar2, ol0Var3, x31.a(sjVar), sjVar, (i6 & 57344) | (i6 & 112) | (i7 & 896) | (i7 & 7168));
            pk0Var3 = pk0Var2;
            gxVar3 = gxVar2;
            z4 = z3;
            ol0Var4 = ol0Var2;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new i91(z, exVar, pk0Var3, gxVar3, z4, h91Var, ol0Var4, i);
        }
    }

    public static final void b(pk0 pk0Var, boolean z, boolean z2, h91 h91Var, gx gxVar, ol0 ol0Var, t31 t31Var, sj sjVar, int i) {
        int i2;
        long j;
        long j2;
        int i3;
        long j3;
        long j4;
        sjVar.V(-1594099146);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(pk0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= sjVar.f(h91Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= sjVar.h(gxVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= sjVar.f(ol0Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= sjVar.f(t31Var) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && sjVar.B()) {
            sjVar.P();
        } else {
            if (z2) {
                j = z ? h91Var.b : h91Var.f;
            } else {
                j = z ? h91Var.j : h91Var.n;
            }
            if (z2) {
                j2 = z ? h91Var.a : h91Var.e;
            } else {
                j2 = z ? h91Var.i : h91Var.m;
            }
            float f2 = j91.a;
            t31 t31VarA = x31.a(sjVar);
            float f3 = j91.e;
            if (z2) {
                i3 = i2;
                j3 = z ? h91Var.c : h91Var.g;
            } else {
                i3 = i2;
                j3 = z ? h91Var.k : h91Var.o;
            }
            pk0 pk0VarB = androidx.compose.foundation.a.b(pk0Var.h(new BorderModifierNodeElement(f3, new v61(j3), t31VarA)), j, t31VarA);
            cj0 cj0VarE = aa.e(d2.e);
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
            u3 u3Var = kj.e;
            wk0.H(sjVar, u3Var, cj0VarE);
            u3 u3Var2 = kj.d;
            wk0.H(sjVar, u3Var2, zr0VarM);
            u3 u3Var3 = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var3);
            }
            u3 u3Var4 = kj.c;
            wk0.H(sjVar, u3Var4, pk0VarZ);
            pk0 pk0VarB2 = androidx.compose.foundation.a.b(e.a(androidx.compose.foundation.layout.a.a.a(d2.h).h(new ThumbElement(ol0Var, z)), ol0Var, zx0.a(j91.c / 2, sjVar, 54, 4)), j2, t31Var);
            cj0 cj0VarE2 = aa.e(d2.i);
            int i5 = sjVar.P;
            zr0 zr0VarM2 = sjVar.m();
            pk0 pk0VarZ2 = f60.z(sjVar, pk0VarB2);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(ckVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, cj0VarE2);
            wk0.H(sjVar, u3Var2, zr0VarM2);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                z1.s(i5, sjVar, i5, u3Var3);
            }
            wk0.H(sjVar, u3Var4, pk0VarZ2);
            sjVar.U(1163457794);
            if (gxVar != null) {
                if (z2) {
                    j4 = z ? h91Var.d : h91Var.h;
                } else {
                    j4 = z ? h91Var.l : h91Var.p;
                }
                vi1.b(zk.a.a(new sg(j4)), gxVar, sjVar, ((i3 >> 9) & 112) | 8);
            }
            sjVar.p(false);
            sjVar.p(true);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new i91(pk0Var, z, z2, h91Var, gxVar, ol0Var, t31Var, i);
        }
    }
}
