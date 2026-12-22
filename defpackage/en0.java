package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.foundation.f;
import androidx.compose.ui.focus.FocusStateImpl;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class en0 {
    public en0() {
        new ConcurrentHashMap();
    }

    public static void A(r51 r51Var, r51 r51Var2, ex exVar) {
        if (r51Var != r51Var2) {
            r51Var2.getClass();
            r51.p(r51Var);
            r51Var2.c();
        } else if (r51Var instanceof dd1) {
            ((dd1) r51Var).r = exVar;
        } else if (r51Var instanceof ed1) {
            ((ed1) r51Var).g = exVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + r51Var).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ad  */
    public static final boolean B(sv svVar, sv svVar2, int i, a6 a6Var) {
        ok0 ok0Var;
        xj xjVar;
        if (svVar.z0() != FocusStateImpl.e) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new sv[16];
        ok0 ok0Var2 = svVar.d;
        if (!ok0Var2.p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var3 = ok0Var2.i;
        if (ok0Var3 == null) {
            g60.i(lm0Var, ok0Var2);
        } else {
            lm0Var.b(ok0Var3);
        }
        int i2 = 0;
        while (lm0Var.l()) {
            ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                g60.i(lm0Var, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var2 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar3 = (sv) ok0VarN;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                    g60.u(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i2] = svVar3;
                                i2 = i3;
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i4 = 0;
                                for (ok0 ok0Var4 = ((nn) ok0VarN).r; ok0Var4 != null; ok0Var4 = ok0Var4.i) {
                                    if ((ok0Var4.f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ok0VarN = ok0Var4;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var2.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var2.b(ok0Var4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var2);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
        p3 p3Var = p3.e;
        g60.v(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i2, p3Var);
        if (ev.a(i, 1)) {
            int i5 = new v50(0, i2 - 1, 1).e;
            if (i5 >= 0) {
                boolean z = false;
                int i6 = 0;
                while (true) {
                    if (z) {
                        sv svVar4 = (sv) objArrCopyOf[i6];
                        if (g60.N(svVar4) && k(svVar4, a6Var)) {
                            return true;
                        }
                    }
                    if (g60.p(objArrCopyOf[i6], svVar2)) {
                        z = true;
                    }
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            if (!ev.a(i, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i7 = new v50(0, i2 - 1, 1).e;
            if (i7 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        sv svVar5 = (sv) objArrCopyOf[i7];
                        if (g60.N(svVar5) && e(svVar5, a6Var)) {
                            return true;
                        }
                    }
                    if (g60.p(objArrCopyOf[i7], svVar2)) {
                        z2 = true;
                    }
                    if (i7 == 0) {
                        break;
                    }
                    i7--;
                }
            }
        }
        if (!ev.a(i, 1) && svVar.y0().a) {
            ok0 ok0Var5 = svVar.d;
            if (!ok0Var5.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            ok0 ok0Var6 = ok0Var5.h;
            l80 l80VarU = g60.U(svVar);
            while (l80VarU != null) {
                if ((((ok0) l80VarU.B.f).g & 1024) != 0) {
                    while (ok0Var6 != null) {
                        if ((ok0Var6.f & 1024) != 0) {
                            ok0 ok0VarN2 = ok0Var6;
                            lm0 lm0Var3 = null;
                            while (ok0VarN2 != null) {
                                if (ok0VarN2 instanceof sv) {
                                    ok0Var = ok0VarN2;
                                    if (ok0Var != null) {
                                        return ((Boolean) a6Var.g(svVar)).booleanValue();
                                    }
                                } else {
                                    if ((ok0VarN2.f & 1024) != 0 && (ok0VarN2 instanceof nn)) {
                                        int i8 = 0;
                                        for (ok0 ok0Var7 = ((nn) ok0VarN2).r; ok0Var7 != null; ok0Var7 = ok0Var7.i) {
                                            if ((ok0Var7.f & 1024) != 0) {
                                                i8++;
                                                if (i8 == 1) {
                                                    ok0VarN2 = ok0Var7;
                                                } else {
                                                    if (lm0Var3 == null) {
                                                        lm0Var3 = new lm0(new ok0[16]);
                                                    }
                                                    if (ok0VarN2 != null) {
                                                        lm0Var3.b(ok0VarN2);
                                                        ok0VarN2 = null;
                                                    }
                                                    lm0Var3.b(ok0Var7);
                                                }
                                            }
                                        }
                                        if (i8 == 1) {
                                        }
                                    }
                                    ok0VarN2 = g60.n(lm0Var3);
                                }
                            }
                        }
                        ok0Var6 = ok0Var6.h;
                    }
                }
                l80VarU = l80VarU.s();
                ok0Var6 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
            }
            ok0Var = null;
            if (ok0Var != null) {
                return ((Boolean) a6Var.g(svVar)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[PHI: r18
  0x0070: PHI (r18v2 long) = (r18v1 long), (r18v4 long) binds: [B:29:0x0062, B:33:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[LOOP:0: B:24:0x0053->B:38:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:57:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0020 A[SYNTHETIC] */
    public static final long C(String str, long j, long j2, long j3) {
        String property;
        int i;
        long j4;
        long j5;
        Long lValueOf;
        Long l;
        int iDigit;
        long j6;
        long j7;
        long j8;
        int i2 = m91.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        wi0.t(10);
        int length = property.length();
        if (length != 0) {
            int i3 = 0;
            char cCharAt = property.charAt(0);
            long j9 = -9223372036854775807L;
            if (g60.A(cCharAt, 48) < 0) {
                if (length != 1) {
                    if (cCharAt == '+') {
                        i = 0;
                        i3 = 1;
                        j4 = 0;
                        j5 = -256204778801521550L;
                        while (true) {
                            if (i3 >= length) {
                                if (i != 0) {
                                    lValueOf = Long.valueOf(j4);
                                } else {
                                    lValueOf = Long.valueOf(-j4);
                                }
                                l = lValueOf;
                                break;
                            }
                            iDigit = Character.digit((int) property.charAt(i3), 10);
                            if (iDigit >= 0) {
                                if (j4 >= j5) {
                                    j6 = j4 * ((long) 10);
                                    j7 = iDigit;
                                    if (j6 < j9 + j7) {
                                        j4 = j6 - j7;
                                        i3++;
                                    }
                                } else if (j5 == -256204778801521550L) {
                                    j5 = j9 / ((long) 10);
                                    if (j4 >= j5) {
                                        j6 = j4 * ((long) 10);
                                        j7 = iDigit;
                                        if (j6 < j9 + j7) {
                                            j4 = j6 - j7;
                                            i3++;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (cCharAt == '-') {
                        j9 = Long.MIN_VALUE;
                        i3 = 1;
                        i = i3;
                        j4 = 0;
                        j5 = -256204778801521550L;
                        while (true) {
                            if (i3 >= length) {
                                if (i != 0) {
                                    lValueOf = Long.valueOf(j4);
                                } else {
                                    lValueOf = Long.valueOf(-j4);
                                }
                                l = lValueOf;
                                break;
                            }
                            iDigit = Character.digit((int) property.charAt(i3), 10);
                            if (iDigit >= 0) {
                                if (j4 >= j5) {
                                    j6 = j4 * ((long) 10);
                                    j7 = iDigit;
                                    if (j6 < j9 + j7) {
                                        j4 = j6 - j7;
                                        i3++;
                                    }
                                } else if (j5 == -256204778801521550L) {
                                    j5 = j9 / ((long) 10);
                                    if (j4 >= j5) {
                                        j6 = j4 * ((long) 10);
                                        j7 = iDigit;
                                        if (j6 < j9 + j7) {
                                            j4 = j6 - j7;
                                            i3++;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
            } else {
                i = i3;
                j4 = 0;
                j5 = -256204778801521550L;
                while (true) {
                    if (i3 >= length) {
                        if (i != 0) {
                            lValueOf = Long.valueOf(j4);
                        } else {
                            lValueOf = Long.valueOf(-j4);
                        }
                        l = lValueOf;
                        break;
                    }
                    iDigit = Character.digit((int) property.charAt(i3), 10);
                    if (iDigit >= 0) {
                        if (j4 >= j5) {
                            j6 = j4 * ((long) 10);
                            j7 = iDigit;
                            if (j6 < j9 + j7) {
                                j4 = j6 - j7;
                                i3++;
                            }
                        } else if (j5 == -256204778801521550L) {
                            j5 = j9 / ((long) 10);
                            if (j4 >= j5) {
                                j6 = j4 * ((long) 10);
                                j7 = iDigit;
                                if (j6 < j9 + j7) {
                                    j4 = j6 - j7;
                                    i3++;
                                }
                            }
                        }
                    }
                }
            }
            l = null;
            break;
        } else {
            l = null;
            break;
        }
        if (l == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = l.longValue();
        if (j2 <= jLongValue) {
            j8 = j3;
            if (jLongValue <= j8) {
                return jLongValue;
            }
        } else {
            j8 = j3;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j8 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int D(int i, int i2, int i3, int i4, String str) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return (int) C(str, i, i2, i3);
    }

    public static c5 a(String str, vb1 vb1Var, long j, sn snVar, fw fwVar, int i) {
        qr qrVar = qr.d;
        return new c5(new g5(str, vb1Var, qrVar, qrVar, fwVar, snVar), i, false, j);
    }

    public static final void b(sj sjVar, pk0 pk0Var) {
        z9 z9Var = z9.d;
        int i = sjVar.P;
        pk0 pk0VarZ = f60.z(sjVar, pk0Var);
        zr0 zr0VarM = sjVar.m();
        lj.b.getClass();
        ck ckVar = kj.b;
        p7 p7Var = sjVar.a;
        sjVar.X();
        if (sjVar.O) {
            sjVar.l(ckVar);
        } else {
            sjVar.g0();
        }
        wk0.H(sjVar, kj.e, z9Var);
        wk0.H(sjVar, kj.d, zr0VarM);
        wk0.H(sjVar, kj.c, pk0VarZ);
        u3 u3Var = kj.f;
        if (sjVar.O || !g60.p(sjVar.K(), Integer.valueOf(i))) {
            z1.s(i, sjVar, i, u3Var);
        }
        sjVar.p(true);
    }

    public static final void c(df1 df1Var, ot0 ot0Var) {
        boolean zH = vn0.h(ot0Var);
        me0 me0Var = df1Var.b;
        me0 me0Var2 = df1Var.a;
        if (zH) {
            fm[] fmVarArr = (fm[]) me0Var2.e;
            j8.c0(fmVarArr, 0, fmVarArr.length);
            me0Var2.c = 0;
            fm[] fmVarArr2 = (fm[]) me0Var.e;
            j8.c0(fmVarArr2, 0, fmVarArr2.length);
            me0Var.c = 0;
            df1Var.c = 0L;
        }
        boolean zI = vn0.i(ot0Var);
        long j = ot0Var.b;
        if (!zI) {
            List list = ot0Var.k;
            if (list == null) {
                list = qr.d;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                v30 v30Var = (v30) list.get(i);
                long j2 = v30Var.a;
                long j3 = v30Var.c;
                me0Var2.a(io0.d(j3), j2);
                me0Var.a(io0.e(j3), j2);
            }
            long j4 = ot0Var.l;
            me0Var2.a(io0.d(j4), j);
            me0Var.a(io0.e(j4), j);
        }
        if (vn0.i(ot0Var) && j - df1Var.c > 40) {
            fm[] fmVarArr3 = (fm[]) me0Var2.e;
            j8.c0(fmVarArr3, 0, fmVarArr3.length);
            me0Var2.c = 0;
            fm[] fmVarArr4 = (fm[]) me0Var.e;
            j8.c0(fmVarArr4, 0, fmVarArr4.length);
            me0Var.c = 0;
            df1Var.c = 0L;
        }
        df1Var.c = j;
    }

    public static float d(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float fC = z1.C(f, f6, (((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3), 0.5f);
        return fC < 0.0f ? -fC : fC;
    }

    public static final boolean e(sv svVar, a6 a6Var) {
        int iOrdinal = svVar.z0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv svVarK = g60.K(svVar);
                if (svVarK == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = svVarK.z0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new ei();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (!e(svVarK, a6Var) && !l(svVar, svVarK, 2, a6Var) && (!svVarK.y0().a || !((Boolean) a6Var.g(svVarK)).booleanValue())) {
                        return false;
                    }
                }
                return l(svVar, svVarK, 2, a6Var);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new ei();
                }
                if (!w(svVar, a6Var)) {
                    if (!(svVar.y0().a ? ((Boolean) a6Var.g(svVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return w(svVar, a6Var);
    }

    public static final int f(float f) {
        return ((int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f))) * (-1);
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    public static final float i(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final boolean k(sv svVar, a6 a6Var) {
        int iOrdinal = svVar.z0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv svVarK = g60.K(svVar);
                if (svVarK != null) {
                    return k(svVarK, a6Var) || l(svVar, svVarK, 1, a6Var);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return svVar.y0().a ? ((Boolean) a6Var.g(svVar)).booleanValue() : x(svVar, a6Var);
                }
                throw new ei();
            }
        }
        return x(svVar, a6Var);
    }

    public static final boolean l(sv svVar, sv svVar2, int i, a6 a6Var) {
        if (B(svVar, svVar2, i, a6Var)) {
            return true;
        }
        Boolean bool = (Boolean) vi1.N(svVar, i, new wn(svVar, svVar2, i, a6Var, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static r51 m() {
        return (r51) x51.a.g();
    }

    public static final long n(double d) {
        return v((float) d, 4294967296L);
    }

    public static final long o(int i) {
        return v(i, 4294967296L);
    }

    public static pk0 p(pk0 pk0Var, q01 q01Var) {
        return f60.m(pk0Var, new f(q01Var, false, null, true));
    }

    public static final boolean q(long j) {
        yb1[] yb1VarArr = xb1.b;
        return (j & 1095216660480L) == 0;
    }

    public static r21 r(gx gxVar) {
        r21 r21Var = new r21();
        r21Var.f = f60.o(r21Var, r21Var, gxVar);
        return r21Var;
    }

    public static r51 s(r51 r51Var) {
        if (r51Var instanceof dd1) {
            dd1 dd1Var = (dd1) r51Var;
            if (dd1Var.t == wi0.y()) {
                dd1Var.r = null;
                return r51Var;
            }
        }
        if (r51Var instanceof ed1) {
            ed1 ed1Var = (ed1) r51Var;
            if (ed1Var.h == wi0.y()) {
                ed1Var.g = null;
                return r51Var;
            }
        }
        r51 r51VarH = x51.h(r51Var, null, false);
        r51VarH.j();
        return r51VarH;
    }

    public static final nr0 t(float f) {
        int i = u1.b;
        nr0 nr0Var = new nr0();
        y51 y51Var = new y51(f);
        if (x51.a.g() != null) {
            y51 y51Var2 = new y51(f);
            y51Var2.a = 1;
            y51Var.b = y51Var2;
        }
        nr0Var.e = y51Var;
        return nr0Var;
    }

    public static Object u(ex exVar, cx cxVar) {
        r51 dd1Var;
        if (exVar == null) {
            return cxVar.a();
        }
        r51 r51Var = (r51) x51.a.g();
        if (r51Var instanceof dd1) {
            dd1 dd1Var2 = (dd1) r51Var;
            if (dd1Var2.t == wi0.y()) {
                ex exVar2 = dd1Var2.r;
                ex exVar3 = dd1Var2.s;
                try {
                    ((dd1) r51Var).r = x51.l(exVar, exVar2, true);
                    ((dd1) r51Var).s = x51.b(null, exVar3);
                    return cxVar.a();
                } finally {
                    dd1Var2.r = exVar2;
                    dd1Var2.s = exVar3;
                }
            }
        }
        if (r51Var == null || (r51Var instanceof fm0)) {
            dd1Var = new dd1(r51Var instanceof fm0 ? (fm0) r51Var : null, exVar, null, true, false);
        } else {
            if (exVar == null) {
                return cxVar.a();
            }
            dd1Var = r51Var.t(exVar);
        }
        try {
            r51 r51VarJ = dd1Var.j();
            try {
                Object objA = cxVar.a();
                r51.p(r51VarJ);
                dd1Var.c();
                return objA;
            } catch (Throwable th) {
                r51.p(r51VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            dd1Var.c();
            throw th2;
        }
    }

    public static final long v(float f, long j) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f)) & 4294967295L);
        yb1[] yb1VarArr = xb1.b;
        return jFloatToIntBits;
    }

    public static final boolean w(sv svVar, a6 a6Var) {
        Object[] objArrCopyOf = new sv[16];
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var, ok0Var);
        } else {
            lm0Var.b(ok0Var2);
        }
        int i = 0;
        while (lm0Var.l()) {
            ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                g60.i(lm0Var, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var2 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                int i2 = i + 1;
                                if (objArrCopyOf.length < i2) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                                    g60.u(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i] = svVar2;
                                i = i2;
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i3 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var2.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var2.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var2);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
        p3 p3Var = p3.e;
        g60.v(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i, p3Var);
        if (i > 0) {
            int i4 = i - 1;
            do {
                sv svVar3 = (sv) objArrCopyOf[i4];
                if (g60.N(svVar3) && e(svVar3, a6Var)) {
                    return true;
                }
                i4--;
            } while (i4 >= 0);
        }
        return false;
    }

    public static final boolean x(sv svVar, a6 a6Var) {
        Object[] objArrCopyOf = new sv[16];
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var, ok0Var);
        } else {
            lm0Var.b(ok0Var2);
        }
        int i = 0;
        while (lm0Var.l()) {
            ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0VarN.g & 1024) == 0) {
                g60.i(lm0Var, ok0VarN);
            } else {
                while (ok0VarN != null) {
                    if ((ok0VarN.f & 1024) != 0) {
                        lm0 lm0Var2 = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                int i2 = i + 1;
                                if (objArrCopyOf.length < i2) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                                    g60.u(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i] = svVar2;
                                i = i2;
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i3 = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var2.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var2.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var2);
                        }
                        break;
                    }
                    ok0VarN = ok0VarN.i;
                }
            }
        }
        p3 p3Var = p3.e;
        g60.v(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i, p3Var);
        if (i <= 0) {
            return false;
        }
        int i4 = 0;
        do {
            sv svVar3 = (sv) objArrCopyOf[i4];
            if (g60.N(svVar3) && k(svVar3, a6Var)) {
                return true;
            }
            i4++;
        } while (i4 < i);
        return false;
    }

    public static final void y(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            g60.Y("At least one point must be provided");
            throw null;
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            g60.v(fArr8, "<this>");
            g60.v(fArr7, "destination");
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fI = i(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fI);
                }
            }
            float fSqrt = (float) Math.sqrt(i(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : i(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fI2 = i(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fI2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fI2 / fArr11[i14];
        }
    }

    public static final q01 z(sj sjVar) {
        Object[] objArr = new Object[0];
        q7 q7Var = q01.i;
        boolean zD = sjVar.d(0);
        Object objK = sjVar.K();
        if (zD || objK == nj.a) {
            objK = new k01(0);
            sjVar.d0(objK);
        }
        return (q01) hl0.k(objArr, q7Var, (cx) objK, sjVar, 0);
    }

    public abstract Typeface g(Context context, yw[] ywVarArr);

    public yw j(yw[] ywVarArr) {
        yw ywVar = null;
        int i = Integer.MAX_VALUE;
        for (yw ywVar2 : ywVarArr) {
            int iAbs = (ywVar2.d ? 1 : 0) + (Math.abs(ywVar2.c - 400) * 2);
            if (ywVar == null || i > iAbs) {
                ywVar = ywVar2;
                i = iAbs;
            }
        }
        return ywVar;
    }
}
