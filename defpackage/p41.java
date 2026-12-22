package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.c;
import androidx.compose.material3.b;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class p41 {
    public static final p41 a = new p41();
    public static final float b;
    public static final float c;
    public static final h5 d;

    static {
        float f = d51.e;
        b = f;
        c = f;
        d = yi0.c();
    }

    public static i41 c(long j, long j2, sj sjVar) {
        long j3 = sg.g;
        i41 i41VarE = e((wg) sjVar.k(xg.a));
        long j4 = j != 16 ? j : i41VarE.a;
        long j5 = j2 != 16 ? j2 : i41VarE.b;
        long j6 = j3 != 16 ? j3 : i41VarE.c;
        long j7 = j3 != 16 ? j3 : i41VarE.d;
        long j8 = j3 != 16 ? j3 : i41VarE.e;
        long j9 = j3 != 16 ? j3 : i41VarE.f;
        long j10 = j3 != 16 ? j3 : i41VarE.g;
        long j11 = j3 != 16 ? j3 : i41VarE.h;
        long j12 = j3 != 16 ? j3 : i41VarE.i;
        if (j3 == 16) {
            j3 = i41VarE.j;
        }
        return new i41(j4, j5, j6, j7, j8, j9, j10, j11, j12, j3);
    }

    public static void d(nq nqVar, long j, long j2, long j3, float f, float f2) {
        long jC = f60.c(f, f);
        long jC2 = f60.c(f2, f2);
        vv0 vv0VarB = wk0.b(wk0.a(io0.d(j), 0.0f), go0.a(g41.d(j2), g41.b(j2)));
        my0 my0Var = new my0(vv0VarB.a, vv0VarB.b, vv0VarB.c, vv0VarB.d, jC, jC2, jC2, jC);
        h5 h5Var = d;
        tr0.a(h5Var, my0Var);
        nq.j0(nqVar, h5Var, j3, null, 60);
        h5Var.a.rewind();
    }

    public static i41 e(wg wgVar) {
        i41 i41Var = wgVar.K;
        if (i41Var != null) {
            return i41Var;
        }
        float f = d51.a;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.g;
        long jA = xg.a(wgVar, colorSchemeKeyTokens);
        long jA2 = xg.a(wgVar, colorSchemeKeyTokens);
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.h;
        long jA3 = xg.a(wgVar, colorSchemeKeyTokens2);
        long jA4 = xg.a(wgVar, colorSchemeKeyTokens2);
        long jA5 = xg.a(wgVar, colorSchemeKeyTokens);
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.e;
        i41 i41Var2 = new i41(jA, jA2, jA3, jA4, jA5, wi0.u(sg.b(0.38f, xg.a(wgVar, colorSchemeKeyTokens3)), wgVar.p), sg.b(0.38f, xg.a(wgVar, colorSchemeKeyTokens3)), sg.b(0.12f, xg.a(wgVar, colorSchemeKeyTokens3)), sg.b(0.12f, xg.a(wgVar, colorSchemeKeyTokens3)), sg.b(0.38f, xg.a(wgVar, colorSchemeKeyTokens3)));
        wgVar.K = i41Var2;
        return i41Var2;
    }

    public final void a(ol0 ol0Var, pk0 pk0Var, i41 i41Var, boolean z, long j, sj sjVar, int i) {
        int i2;
        pk0 pk0Var2;
        long j2;
        long jFloatToRawIntBits;
        pk0 pk0Var3;
        long j3;
        sjVar.V(-290277409);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(ol0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= sjVar.f(i41Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= sjVar.g(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i) == 0) {
            i4 |= sjVar.f(this) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && sjVar.B()) {
            sjVar.P();
            pk0Var3 = pk0Var;
            j3 = j;
        } else {
            sjVar.R();
            if ((i & 1) == 0 || sjVar.z()) {
                pk0Var2 = mk0.a;
                j2 = b.c;
            } else {
                sjVar.P();
                pk0Var2 = pk0Var;
                j2 = j;
            }
            sjVar.q();
            Object objK = sjVar.K();
            w4 w4Var = nj.a;
            if (objK == w4Var) {
                objK = new n61();
                sjVar.d0(objK);
            }
            n61 n61Var = (n61) objK;
            boolean z2 = (i4 & 14) == 4;
            Object objK2 = sjVar.K();
            if (z2 || objK2 == w4Var) {
                objK2 = new k41(ol0Var, n61Var, null);
                sjVar.d0(objK2);
            }
            g60.d(sjVar, (gx) objK2, ol0Var);
            if (n61Var.isEmpty()) {
                jFloatToRawIntBits = j2;
            } else {
                jFloatToRawIntBits = (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L))))) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) / 2)) << 32);
            }
            pk0 pk0VarD = a.d(c.g(pk0Var2, jFloatToRawIntBits), ol0Var);
            long j4 = z ? i41Var.a : i41Var.f;
            float f = d51.a;
            en0.b(sjVar, a.b(pk0VarD, j4, x31.a(sjVar)));
            pk0Var3 = pk0Var2;
            j3 = j2;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new l41(this, ol0Var, pk0Var3, i41Var, z, j3, i);
        }
    }

    public final void b(c51 c51Var, pk0 pk0Var, boolean z, i41 i41Var, gx gxVar, hx hxVar, float f, float f2, sj sjVar, int i) {
        int i2;
        int i3;
        pk0 pk0Var2;
        hx hxVar2;
        float f3;
        float f4;
        gx gxVar2;
        gx gxVar3;
        pk0 pk0Var3;
        pk0 pk0Var4;
        sj sjVar2;
        hx hxVar3;
        float f5;
        float f6;
        pk0 pk0Var5;
        gx gxVar4;
        sjVar.V(49984771);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(c51Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= sjVar.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= sjVar.f(i41Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = i4 | 14352384;
        if ((100663296 & i) == 0) {
            i5 |= sjVar.f(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i5) == 38347922 && sjVar.B()) {
            sjVar.P();
            pk0Var5 = pk0Var;
            gxVar4 = gxVar;
            hxVar3 = hxVar;
            f5 = f;
            f6 = f2;
        } else {
            sjVar.R();
            int i6 = i & 1;
            w4 w4Var = nj.a;
            if (i6 == 0 || sjVar.z()) {
                mk0 mk0Var = mk0.a;
                boolean z2 = ((i5 & 896) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && sjVar.f(i41Var)) || (i5 & 3072) == 2048);
                Object objK = sjVar.K();
                if (z2 || objK == w4Var) {
                    objK = new m41(i41Var, z);
                    sjVar.d0(objK);
                }
                gx gxVar5 = (gx) objK;
                i3 = i5 & (-57345);
                pk0Var2 = mk0Var;
                hxVar2 = h1.g;
                f3 = b.d;
                f4 = b.e;
                gxVar2 = gxVar5;
            } else {
                sjVar.P();
                i3 = i5 & (-57345);
                pk0Var2 = pk0Var;
                gxVar2 = gxVar;
                hxVar2 = hxVar;
                f3 = f;
                f4 = f2;
            }
            sjVar.q();
            long jA = i41Var.a(z, false);
            pk0 pk0Var6 = pk0Var2;
            long jA2 = i41Var.a(z, true);
            long j = z ? i41Var.e : i41Var.j;
            long j2 = z ? i41Var.c : i41Var.h;
            pk0 pk0VarC = c.c(pk0Var6.h(c.a), b.a);
            float f7 = sjVar.k(dk.l) == LayoutDirection.e ? 180.0f : 0.0f;
            if (f7 != 0.0f) {
                pk0VarC = androidx.compose.ui.graphics.a.b(pk0VarC, 0.0f, 0.0f, f7, null, false, 130815);
            }
            pk0 pk0Var7 = pk0VarC;
            boolean zH = sjVar.h(c51Var) | sjVar.e(jA) | sjVar.e(jA2) | sjVar.e(j) | sjVar.e(j2) | ((i3 & 3670016) == 1048576) | ((29360128 & i3) == 8388608);
            gx gxVar6 = gxVar2;
            boolean zF = ((i3 & 458752) == 131072) | zH | sjVar.f(gxVar6);
            Object objK2 = sjVar.K();
            if (zF || objK2 == w4Var) {
                gxVar3 = gxVar6;
                pk0Var3 = pk0Var6;
                pk0Var4 = pk0Var7;
                sjVar2 = sjVar;
                n41 n41Var = new n41(c51Var, jA, jA2, j, j2, f3, f4, gxVar3, hxVar2);
                sjVar2.d0(n41Var);
                objK2 = n41Var;
            } else {
                pk0Var3 = pk0Var6;
                gxVar3 = gxVar6;
                pk0Var4 = pk0Var7;
                sjVar2 = sjVar;
            }
            f60.b(pk0Var4, (ex) objK2, sjVar2, 0);
            hxVar3 = hxVar2;
            f5 = f3;
            f6 = f4;
            pk0Var5 = pk0Var3;
            gxVar4 = gxVar3;
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new o41(this, c51Var, pk0Var5, z, i41Var, gxVar4, hxVar3, f5, f6, i);
        }
    }
}
