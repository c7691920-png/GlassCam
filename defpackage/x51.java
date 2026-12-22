package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class x51 {
    public static final p7 a = new p7(9);
    public static final Object b = new Object();
    public static v51 c;
    public static int d;
    public static final au0 e;
    public static final pl0 f;
    public static Object g;
    public static Object h;
    public static final AtomicReference i;
    public static final r51 j;
    public static final k8 k;

    static {
        v51 v51Var = v51.h;
        c = v51Var;
        d = 2;
        au0 au0Var = new au0();
        au0Var.c = new int[16];
        au0Var.d = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        au0Var.e = iArr;
        e = au0Var;
        pl0 pl0Var = new pl0();
        pl0Var.e = new int[16];
        pl0Var.f = new xg1[16];
        f = pl0Var;
        qr qrVar = qr.d;
        g = qrVar;
        h = qrVar;
        int i4 = d;
        d = i4 + 1;
        y20 y20Var = new y20(i4, v51Var);
        c = c.e(y20Var.b);
        AtomicReference atomicReference = new AtomicReference(y20Var);
        i = atomicReference;
        j = (r51) atomicReference.get();
        k = new k8(0);
    }

    public static final void a() {
        f(yz0.t);
    }

    public static final ex b(ex exVar, ex exVar2) {
        if (exVar == null || exVar2 == null || exVar == exVar2) {
            return exVar == null ? exVar2 : exVar;
        }
        return new x20(exVar, exVar2, 2);
    }

    public static final HashMap c(fm0 fm0Var, fm0 fm0Var2, v51 v51Var) {
        long[] jArr;
        int i2;
        v51 v51Var2;
        long[] jArr2;
        em0 em0VarW = fm0Var2.w();
        int iD = fm0Var.d();
        if (em0VarW != null) {
            v51 v51VarD = fm0Var2.e().e(fm0Var2.d()).d(fm0Var2.j);
            Object[] objArr = em0VarW.b;
            long[] jArr3 = em0VarW.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i3 = 0;
            HashMap map = null;
            while (true) {
                long j2 = jArr3[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j2) < 128) {
                            u71 u71Var = (u71) objArr[(i3 << 3) + i6];
                            w71 w71VarA = u71Var.a();
                            w71 w71VarS = s(w71VarA, iD, v51Var);
                            if (w71VarS == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                w71 w71VarS2 = s(w71VarA, iD, v51VarD);
                                if (w71VarS2 != null && !w71VarS.equals(w71VarS2)) {
                                    w71 w71VarS3 = s(w71VarA, fm0Var2.d(), fm0Var2.e());
                                    if (w71VarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    w71 w71VarC = u71Var.c(w71VarS2, w71VarS, w71VarS3);
                                    if (w71VarC != null) {
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(w71VarS, w71VarC);
                                        map = map;
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j2 >>= 8;
                        i6++;
                        i4 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        v51VarD = v51VarD;
                    }
                    jArr = jArr3;
                    i2 = iD;
                    v51Var2 = v51VarD;
                    if (i5 == i4) {
                    }
                    return map;
                }
                jArr = jArr3;
                i2 = iD;
                v51Var2 = v51VarD;
                if (i3 == length) {
                    return map;
                }
                i3++;
                jArr3 = jArr;
                iD = i2;
                v51VarD = v51Var2;
            }
        }
        return null;
    }

    public static final void d(r51 r51Var) {
        int i2;
        if (c.c(r51Var.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(r51Var.d());
        sb.append(", disposed=");
        sb.append(r51Var.c);
        sb.append(", applied=");
        fm0 fm0Var = r51Var instanceof fm0 ? (fm0) r51Var : null;
        sb.append(fm0Var != null ? Boolean.valueOf(fm0Var.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (b) {
            au0 au0Var = e;
            i2 = au0Var.a > 0 ? ((int[]) au0Var.c)[0] : -1;
        }
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final v51 e(v51 v51Var, int i2, int i3) {
        while (i2 < i3) {
            v51Var = v51Var.e(i2);
            i2++;
        }
        return v51Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public static final Object f(ex exVar) {
        Object obj;
        em0 em0Var;
        Object objV;
        r51 r51Var = j;
        g60.t(r51Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (b) {
            try {
                obj = i.get();
                em0Var = ((y20) obj).h;
                if (em0Var != null) {
                    k.addAndGet(1);
                }
                objV = v((r51) obj, exVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (em0Var != null) {
            try {
                ?? r4 = g;
                int size = r4.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((gx) r4.get(i2)).f(new d01(em0Var), obj);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (b) {
            g();
            if (em0Var != null) {
                Object[] objArr = em0Var.b;
                long[] jArr = em0Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((u71) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        pl0 pl0Var = f;
        int i2 = pl0Var.d;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            xg1 xg1Var = ((xg1[]) pl0Var.f)[i3];
            Object obj = xg1Var != null ? xg1Var.get() : null;
            if (obj != null && p((u71) obj)) {
                if (i4 != i3) {
                    ((xg1[]) pl0Var.f)[i4] = xg1Var;
                    int[] iArr = (int[]) pl0Var.e;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((xg1[]) pl0Var.f)[i5] = null;
            ((int[]) pl0Var.e)[i5] = 0;
        }
        if (i4 != i2) {
            pl0Var.d = i4;
        }
    }

    public static final r51 h(r51 r51Var, ex exVar, boolean z) {
        boolean z2 = r51Var instanceof fm0;
        if (z2 || r51Var == null) {
            return new dd1(z2 ? (fm0) r51Var : null, exVar, null, false, z);
        }
        return new ed1(r51Var, exVar, z);
    }

    public static final w71 i(w71 w71Var) {
        w71 w71VarS;
        r51 r51VarK = k();
        w71 w71VarS2 = s(w71Var, r51VarK.d(), r51VarK.e());
        if (w71VarS2 != null) {
            return w71VarS2;
        }
        synchronized (b) {
            r51 r51VarK2 = k();
            w71VarS = s(w71Var, r51VarK2.d(), r51VarK2.e());
        }
        if (w71VarS != null) {
            return w71VarS;
        }
        r();
        throw null;
    }

    public static final w71 j(w71 w71Var, r51 r51Var) {
        w71 w71VarS = s(w71Var, r51Var.d(), r51Var.e());
        if (w71VarS != null) {
            return w71VarS;
        }
        r();
        throw null;
    }

    public static final r51 k() {
        r51 r51Var = (r51) a.g();
        return r51Var == null ? (r51) i.get() : r51Var;
    }

    public static final ex l(ex exVar, ex exVar2, boolean z) {
        if (!z) {
            exVar2 = null;
        }
        if (exVar == null || exVar2 == null || exVar == exVar2) {
            return exVar == null ? exVar2 : exVar;
        }
        return new x20(exVar, exVar2, 1);
    }

    public static final w71 m(w71 w71Var, u71 u71Var) {
        int i2 = d;
        au0 au0Var = e;
        if (au0Var.a > 0) {
            i2 = ((int[]) au0Var.c)[0];
        }
        int i3 = i2 - 1;
        v51 v51Var = v51.h;
        w71 w71Var2 = null;
        w71 w71Var3 = null;
        for (w71 w71VarA = u71Var.a(); w71VarA != null; w71VarA = w71VarA.b) {
            int i4 = w71VarA.a;
            if (i4 != 0) {
                if (i4 != 0 && i4 <= i3 && !v51Var.c(i4)) {
                    if (w71Var3 != null) {
                        if (w71VarA.a >= w71Var3.a) {
                            w71Var2 = w71Var3;
                            break;
                        }
                        break;
                    }
                    w71Var3 = w71VarA;
                }
            }
            w71Var2 = w71VarA;
            break;
        }
        if (w71Var2 != null) {
            w71Var2.a = Integer.MAX_VALUE;
            return w71Var2;
        }
        w71 w71VarB = w71Var.b();
        w71VarB.a = Integer.MAX_VALUE;
        w71VarB.b = u71Var.a();
        u71Var.b(w71VarB);
        return w71VarB;
    }

    public static final void n(r51 r51Var, u71 u71Var) {
        r51Var.s(r51Var.h() + 1);
        ex exVarI = r51Var.i();
        if (exVarI != null) {
            exVarI.g(u71Var);
        }
    }

    public static final w71 o(w71 w71Var, v71 v71Var, r51 r51Var, w71 w71Var2) {
        w71 w71VarM;
        if (r51Var.g()) {
            r51Var.n(v71Var);
        }
        int iD = r51Var.d();
        if (w71Var2.a == iD) {
            return w71Var2;
        }
        synchronized (b) {
            w71VarM = m(w71Var, v71Var);
        }
        w71VarM.a = iD;
        if (w71Var2.a != 1) {
            r51Var.n(v71Var);
        }
        return w71VarM;
    }

    public static final boolean p(u71 u71Var) {
        w71 w71Var;
        int i2 = d;
        au0 au0Var = e;
        if (au0Var.a > 0) {
            i2 = ((int[]) au0Var.c)[0];
        }
        w71 w71Var2 = null;
        w71 w71VarA = null;
        int i3 = 0;
        for (w71 w71VarA2 = u71Var.a(); w71VarA2 != null; w71VarA2 = w71VarA2.b) {
            int i4 = w71VarA2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (w71Var2 == null) {
                    i3++;
                    w71Var2 = w71VarA2;
                } else {
                    if (i4 < w71Var2.a) {
                        w71Var = w71Var2;
                        w71Var2 = w71VarA2;
                    } else {
                        w71Var = w71VarA2;
                    }
                    if (w71VarA == null) {
                        w71VarA = u71Var.a();
                        w71 w71Var3 = w71VarA;
                        while (true) {
                            if (w71VarA == null) {
                                w71VarA = w71Var3;
                                break;
                            }
                            int i5 = w71VarA.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (w71Var3.a < i5) {
                                w71Var3 = w71VarA;
                            }
                            w71VarA = w71VarA.b;
                        }
                    }
                    w71Var2.a = 0;
                    w71Var2.a(w71VarA);
                    w71Var2 = w71Var;
                }
            }
        }
        return i3 > 1;
    }

    public static final void q(u71 u71Var) {
        if (p(u71Var)) {
            pl0 pl0Var = f;
            int i2 = pl0Var.d;
            int iIdentityHashCode = System.identityHashCode(u71Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = pl0Var.d - 1;
                int i5 = 0;
                while (true) {
                    if (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        int i7 = ((int[]) pl0Var.e)[i6];
                        if (i7 >= iIdentityHashCode) {
                            if (i7 <= iIdentityHashCode) {
                                xg1 xg1Var = ((xg1[]) pl0Var.f)[i6];
                                if (u71Var != (xg1Var != null ? xg1Var.get() : null)) {
                                    int i8 = i6 - 1;
                                    while (true) {
                                        if (-1 >= i8 || ((int[]) pl0Var.e)[i8] != iIdentityHashCode) {
                                            int i9 = pl0Var.d;
                                            i8 = i6 + 1;
                                            while (true) {
                                                if (i8 >= i9) {
                                                    i8 = -(pl0Var.d + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) pl0Var.e)[i8] != iIdentityHashCode) {
                                                        i8 = -(i8 + 1);
                                                        break;
                                                    }
                                                    xg1 xg1Var2 = ((xg1[]) pl0Var.f)[i8];
                                                    if ((xg1Var2 != null ? xg1Var2.get() : null) == u71Var) {
                                                        break;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        } else {
                                            xg1 xg1Var3 = ((xg1[]) pl0Var.f)[i8];
                                            if ((xg1Var3 != null ? xg1Var3.get() : null) == u71Var) {
                                                break;
                                            } else {
                                                i8--;
                                            }
                                        }
                                    }
                                    i3 = i8;
                                    break;
                                }
                                i3 = i6;
                                break;
                            }
                            i4 = i6 - 1;
                        } else {
                            i5 = i6 + 1;
                        }
                    } else {
                        i3 = -(i5 + 1);
                        break;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            xg1[] xg1VarArr = (xg1[]) pl0Var.f;
            int length = xg1VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                xg1[] xg1VarArr2 = new xg1[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                j8.Y(xg1VarArr, xg1VarArr2, i12, i10, i2);
                j8.a0((xg1[]) pl0Var.f, xg1VarArr2, 0, i10, 6);
                j8.X(i12, i10, i2, (int[]) pl0Var.e, iArr);
                j8.Z(0, i10, 6, (int[]) pl0Var.e, iArr);
                pl0Var.f = xg1VarArr2;
                pl0Var.e = iArr;
            } else {
                int i13 = i10 + 1;
                j8.Y(xg1VarArr, xg1VarArr, i13, i10, i2);
                int[] iArr2 = (int[]) pl0Var.e;
                j8.X(i13, i10, i2, iArr2, iArr2);
            }
            ((xg1[]) pl0Var.f)[i10] = new xg1(u71Var);
            ((int[]) pl0Var.e)[i10] = iIdentityHashCode;
            pl0Var.d++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final w71 s(w71 w71Var, int i2, v51 v51Var) {
        w71 w71Var2 = null;
        while (w71Var != null) {
            int i3 = w71Var.a;
            if (i3 != 0 && i3 <= i2 && !v51Var.c(i3) && (w71Var2 == null || w71Var2.a < w71Var.a)) {
                w71Var2 = w71Var;
            }
            w71Var = w71Var.b;
        }
        if (w71Var2 != null) {
            return w71Var2;
        }
        return null;
    }

    public static final w71 t(w71 w71Var, u71 u71Var) {
        w71 w71VarS;
        r51 r51VarK = k();
        ex exVarF = r51VarK.f();
        if (exVarF != null) {
            exVarF.g(u71Var);
        }
        w71 w71VarS2 = s(w71Var, r51VarK.d(), r51VarK.e());
        if (w71VarS2 != null) {
            return w71VarS2;
        }
        synchronized (b) {
            r51 r51VarK2 = k();
            w71 w71VarA = u71Var.a();
            g60.t(w71VarA, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            w71VarS = s(w71VarA, r51VarK2.d(), r51VarK2.e());
            if (w71VarS == null) {
                r();
                throw null;
            }
        }
        return w71VarS;
    }

    public static final void u(int i2) {
        int i3;
        au0 au0Var = e;
        int i4 = ((int[]) au0Var.e)[i2];
        au0Var.b(i4, au0Var.a - 1);
        au0Var.a--;
        int[] iArr = (int[]) au0Var.c;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            au0Var.b(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) au0Var.c;
        int i8 = au0Var.a >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < au0Var.a && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                au0Var.b(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                au0Var.b(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) au0Var.e)[i2] = au0Var.b;
        au0Var.b = i2;
    }

    public static final Object v(r51 r51Var, ex exVar) {
        Object objG = exVar.g(c.b(r51Var.d()));
        synchronized (b) {
            int i2 = d;
            d = i2 + 1;
            v51 v51VarB = c.b(r51Var.d());
            c = v51VarB;
            i.set(new y20(i2, v51VarB));
            r51Var.c();
            c = c.e(i2);
        }
        return objG;
    }

    public static final w71 w(w71 w71Var, u71 u71Var, r51 r51Var) {
        w71 w71VarS;
        if (r51Var.g()) {
            r51Var.n(u71Var);
        }
        int iD = r51Var.d();
        w71 w71VarS2 = s(w71Var, iD, r51Var.e());
        if (w71VarS2 == null) {
            r();
            throw null;
        }
        if (w71VarS2.a == r51Var.d()) {
            return w71VarS2;
        }
        synchronized (b) {
            w71VarS = s(u71Var.a(), iD, r51Var.e());
            if (w71VarS == null) {
                r();
                throw null;
            }
            if (w71VarS.a != iD) {
                w71 w71VarM = m(w71VarS, u71Var);
                w71VarM.a(w71VarS);
                w71VarM.a = r51Var.d();
                w71VarS = w71VarM;
            }
        }
        if (w71VarS2.a != 1) {
            r51Var.n(u71Var);
        }
        return w71VarS;
    }
}
