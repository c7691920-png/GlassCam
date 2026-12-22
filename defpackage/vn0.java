package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public abstract class vn0 implements zf1 {
    public static final void a(sj sjVar, final int i) {
        sjVar.V(1572456716);
        if (i == 0 && sjVar.B()) {
            sjVar.P();
        } else {
            wi0.k(b.c(mk0.a, 14, 0.0f, 2), (float) 0.6d, m51.l, sjVar, 438);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: d31
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    vn0.a((sj) obj, eo0.o(i | 1));
                    return ie1.a;
                }
            };
        }
    }

    public static final void b(String str, sj sjVar, int i) {
        int i2;
        sjVar.V(370231355);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            float f = 6;
            hb1.b(str, b.d(mk0.a, f, f, 6), m51.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).o, sjVar, (i2 & 14) | 432, 0, 65528);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new c31(i, 0, str);
        }
    }

    public static final void c(String str, String str2, cx cxVar, sj sjVar, int i) {
        int i2;
        sjVar.V(1524650978);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(cxVar) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            pk0 pk0VarB = b.b(f60.k(c.a, false, cxVar, 7), 14, 13);
            sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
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
            d81 d81Var = ae1.a;
            hb1.b(str, null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).h, sjVar, (i3 & 14) | 384, 0, 65530);
            hb1.b(str2, null, m51.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(d81Var)).k, sjVar, ((i3 >> 3) & 14) | 384, 0, 65530);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new e31(str, str2, cxVar, i, 0);
        }
    }

    public static final void d(ri riVar, sj sjVar, int i) {
        int i2;
        sjVar.V(2126590915);
        if ((i & 6) == 0) {
            i2 = (sjVar.h(riVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && sjVar.B()) {
            sjVar.P();
        } else {
            pk0 pk0VarB = a.b(g60.z(c.a, oy0.a(20)), m51.b, yi0.f);
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int i3 = sjVar.P;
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
            wk0.H(sjVar, kj.e, ihVarA);
            wk0.H(sjVar, kj.d, zr0VarM);
            u3 u3Var = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i3))) {
                z1.s(i3, sjVar, i3, u3Var);
            }
            wk0.H(sjVar, kj.c, pk0VarZ);
            riVar.f(sjVar, Integer.valueOf(i2 & 14));
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new c31(i, 1, riVar);
        }
    }

    public static final void e(final o31 o31Var, final z21 z21Var, sj sjVar, final int i) {
        int i2;
        sjVar.V(-177008555);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(o31Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.f(z21Var) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && sjVar.B()) {
            sjVar.P();
        } else {
            sjVar.R();
            if ((i & 1) != 0 && !sjVar.z()) {
                sjVar.P();
            }
            sjVar.q();
            Context context = (Context) sjVar.k(i4.b);
            FillElement fillElement = c.b;
            pk0 pk0VarJ = hl0.j(hl0.l(a.b(fillElement, m51.a, yi0.f)));
            ih ihVarA = gh.a(z7.b, d2.p, sjVar, 0);
            int i4 = sjVar.P;
            zr0 zr0VarM = sjVar.m();
            pk0 pk0VarZ = f60.z(sjVar, pk0VarJ);
            lj.b.getClass();
            cx cxVar = kj.b;
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(cxVar);
            } else {
                sjVar.g0();
            }
            u3 u3Var = kj.e;
            wk0.H(sjVar, u3Var, ihVarA);
            u3 u3Var2 = kj.d;
            wk0.H(sjVar, u3Var2, zr0VarM);
            u3 u3Var3 = kj.f;
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i4))) {
                z1.s(i4, sjVar, i4, u3Var3);
            }
            u3 u3Var4 = kj.c;
            wk0.H(sjVar, u3Var4, pk0VarZ);
            float f = 16;
            pk0 pk0VarB = b.b(c.a, f, 12);
            sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
            int i5 = sjVar.P;
            zr0 zr0VarM2 = sjVar.m();
            pk0 pk0VarZ2 = f60.z(sjVar, pk0VarB);
            sjVar.X();
            if (sjVar.O) {
                sjVar.l(cxVar);
            } else {
                sjVar.g0();
            }
            wk0.H(sjVar, u3Var, sy0VarA);
            wk0.H(sjVar, u3Var2, zr0VarM2);
            if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i5))) {
                z1.s(i5, sjVar, i5, u3Var3);
            }
            wk0.H(sjVar, u3Var4, pk0VarZ2);
            float f2 = 38;
            hm.e(f60.k(c.f(f2), false, z21Var.a, 7), 20, null, false, yi.a, sjVar, 24624, 12);
            hb1.b(o51.b(context, "settings", "Settings"), null, sg.c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((zd1) sjVar.k(ae1.a)).g, sjVar, 384, 0, 65530);
            en0.b(sjVar, c.f(f2));
            sjVar.p(true);
            pk0 pk0VarC = b.c(fillElement, f, 0.0f, 2);
            w7 w7Var = new w7(14);
            sjVar.U(2137088216);
            boolean z = (i3 & 14) == 4;
            boolean z2 = (((i3 & 112) ^ 48) > 32 && sjVar.f(z21Var)) || (i3 & 48) == 32;
            final bd bdVar = o31Var.a;
            boolean zF = z2 | z | sjVar.f(bdVar);
            Object objK = sjVar.K();
            if (zF || objK == nj.a) {
                objK = new ex() { // from class: a31
                    @Override // defpackage.ex
                    public final Object g(Object obj) {
                        ka0 ka0Var = (ka0) obj;
                        g60.v(ka0Var, "$this$LazyColumn");
                        o31 o31Var2 = o31Var;
                        z21 z21Var2 = z21Var;
                        bd bdVar2 = bdVar;
                        ka0.c(ka0Var, new ri(-813468789, new h31(o31Var2, z21Var2, bdVar2), true));
                        ka0.c(ka0Var, new ri(-1201303244, new h31(bdVar2, z21Var2, o31Var2), true));
                        ka0.c(ka0Var, new ri(-951201965, new k31(0, bdVar2, z21Var2), true));
                        ka0.c(ka0Var, new ri(-701100686, new k31(1, bdVar2, z21Var2), true));
                        ka0.c(ka0Var, new ri(-450999407, new n31(o31Var2, 0), true));
                        ka0.c(ka0Var, new ri(-200898128, new ub(3, z21Var2, o31Var2), true));
                        ka0.c(ka0Var, new ri(49203151, new n31(o31Var2, 2), true));
                        return ie1.a;
                    }
                };
                sjVar.d0(objK);
            }
            sjVar.p(false);
            od1.l(pk0VarC, null, null, false, w7Var, null, null, false, (ex) objK, sjVar, 24582);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new gx() { // from class: b31
                @Override // defpackage.gx
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iO = eo0.o(i | 1);
                    vn0.e(o31Var, z21Var, (sj) obj, iO);
                    return ie1.a;
                }
            };
        }
    }

    public static final void f(String str, boolean z, ex exVar, sj sjVar, int i) {
        int i2;
        sjVar.V(-1610618996);
        if ((i & 6) == 0) {
            i2 = (sjVar.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= sjVar.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= sjVar.h(exVar) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            pk0 pk0VarB = b.b(c.a, 14, 10);
            sy0 sy0VarA = ry0.a(z7.e, d2.o, sjVar, 54);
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
            vb1 vb1Var = ((zd1) sjVar.k(ae1.a)).h;
            long j = sg.c;
            hb1.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, vb1Var, sjVar, (14 & i3) | 384, 0, 65530);
            long j2 = m51.h;
            long j3 = sg.f;
            float f = j91.a;
            long jB = xg.b(ColorSchemeKeyTokens.d, sjVar);
            ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.f;
            long jB2 = xg.b(colorSchemeKeyTokens, sjVar);
            ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.j;
            long jB3 = xg.b(colorSchemeKeyTokens2, sjVar);
            long jB4 = xg.b(colorSchemeKeyTokens, sjVar);
            long jB5 = xg.b(colorSchemeKeyTokens2, sjVar);
            long jB6 = sg.b(1.0f, xg.b(ColorSchemeKeyTokens.i, sjVar));
            d81 d81Var = xg.a;
            long jU = wi0.u(jB6, ((wg) sjVar.k(d81Var)).p);
            ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.e;
            androidx.compose.material3.c.a(z, exVar, null, null, false, new h91(j, j2, j3, jB, jB2, jB3, jB4, jB5, jU, wi0.u(sg.b(0.12f, xg.b(colorSchemeKeyTokens3, sjVar)), ((wg) sjVar.k(d81Var)).p), j3, wi0.u(sg.b(0.38f, xg.b(colorSchemeKeyTokens3, sjVar)), ((wg) sjVar.k(d81Var)).p), wi0.u(sg.b(0.38f, xg.b(colorSchemeKeyTokens3, sjVar)), ((wg) sjVar.k(d81Var)).p), wi0.u(sg.b(0.12f, xg.b(colorSchemeKeyTokens2, sjVar)), ((wg) sjVar.k(d81Var)).p), wi0.u(sg.b(0.12f, xg.b(colorSchemeKeyTokens3, sjVar)), ((wg) sjVar.k(d81Var)).p), wi0.u(sg.b(0.38f, xg.b(colorSchemeKeyTokens2, sjVar)), ((wg) sjVar.k(d81Var)).p)), null, sjVar, (i3 >> 3) & 126);
            sjVar.p(true);
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new tb(str, z, exVar, i, 3);
        }
    }

    public static final ok0 g(mn mnVar, int i) {
        ok0 ok0Var = ((ok0) mnVar).d.i;
        if (ok0Var == null || (ok0Var.g & i) == 0) {
            return null;
        }
        while (ok0Var != null) {
            int i2 = ok0Var.f;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return ok0Var;
            }
            ok0Var = ok0Var.i;
        }
        return null;
    }

    public static final boolean h(ot0 ot0Var) {
        return !ot0Var.h && ot0Var.d;
    }

    public static final boolean i(ot0 ot0Var) {
        return ot0Var.h && !ot0Var.d;
    }

    public static float j(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static float k(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static double l(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float m(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int n(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final boolean o(int i, int i2) {
        return i == i2;
    }

    public static final boolean p(int i, int i2) {
        return i == i2;
    }

    public static final boolean q(ot0 ot0Var, long j) {
        long j2 = ot0Var.c;
        float fD = io0.d(j2);
        float fE = io0.e(j2);
        return fD < 0.0f || fD > ((float) ((int) (j >> 32))) || fE < 0.0f || fE > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean r(my0 my0Var) {
        float fB = ll.b(my0Var.e);
        long j = my0Var.e;
        if (fB == ll.c(j)) {
            float fB2 = ll.b(j);
            long j2 = my0Var.f;
            if (fB2 == ll.b(j2) && ll.b(j) == ll.c(j2)) {
                float fB3 = ll.b(j);
                long j3 = my0Var.g;
                if (fB3 == ll.b(j3) && ll.b(j) == ll.c(j3)) {
                    float fB4 = ll.b(j);
                    long j4 = my0Var.h;
                    if (fB4 == ll.b(j4) && ll.b(j) == ll.c(j4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static MappedByteBuffer s(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final long t(ot0 ot0Var, boolean z) {
        long jG = io0.g(ot0Var.c, ot0Var.g);
        if (z || !ot0Var.b()) {
            return jG;
        }
        return 0L;
    }

    public static final void u(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(wi0.d0(j)), i, i2, 33);
        }
    }

    public static final void v(Spannable spannable, long j, rn rnVar, int i, int i2) {
        long jB = xb1.b(j);
        if (yb1.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(yi0.C(rnVar.L(j)), false), i, i2, 33);
        } else if (yb1.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(xb1.c(j)), i, i2, 33);
        }
    }

    public static t50 w(v50 v50Var) {
        g60.v(v50Var, "<this>");
        return new t50(v50Var.d, v50Var.e, v50Var.f > 0 ? 2 : -2);
    }

    public static v50 x(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new v50(i, i2 - 1, 1);
        }
        v50 v50Var = v50.g;
        return v50.g;
    }
}
