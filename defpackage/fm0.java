package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class fm0 extends r51 {
    public static final int[] n = new int[0];
    public final ex e;
    public final ex f;
    public int g;
    public em0 h;
    public ArrayList i;
    public v51 j;
    public int[] k;
    public int l;
    public boolean m;

    public fm0(int i, v51 v51Var, ex exVar, ex exVar2) {
        super(i, v51Var);
        this.e = exVar;
        this.f = exVar2;
        this.j = v51.h;
        this.k = n;
        this.l = 1;
    }

    public void A(em0 em0Var) {
        this.h = em0Var;
    }

    public fm0 B(ex exVar, ex exVar2) {
        ym0 ym0Var;
        if (this.c) {
            k2.z("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            k2.A("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = x51.b;
        synchronized (obj) {
            int i = x51.d;
            x51.d = i + 1;
            x51.c = x51.c.e(i);
            v51 v51VarE = e();
            r(v51VarE.e(i));
            ym0Var = new ym0(i, x51.e(v51VarE, d() + 1, i), x51.l(exVar, f(), true), x51.b(exVar2, i()), this);
        }
        if (!this.m && !this.c) {
            int iD = d();
            synchronized (obj) {
                int i2 = x51.d;
                x51.d = i2 + 1;
                q(i2);
                x51.c = x51.c.e(d());
            }
            r(x51.e(e(), iD + 1, d()));
        }
        return ym0Var;
    }

    @Override // defpackage.r51
    public final void b() {
        x51.c = x51.c.b(d()).a(this.j);
    }

    @Override // defpackage.r51
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (x51.b) {
            int i = this.d;
            if (i >= 0) {
                x51.u(i);
                this.d = -1;
            }
        }
        l();
    }

    @Override // defpackage.r51
    public boolean g() {
        return false;
    }

    @Override // defpackage.r51
    public int h() {
        return this.g;
    }

    @Override // defpackage.r51
    public ex i() {
        return this.f;
    }

    @Override // defpackage.r51
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[LOOP:0: B:19:0x0030->B:36:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[EDGE_INSN: B:44:0x0088->B:39:0x0088 BREAK  A[LOOP:0: B:19:0x0030->B:36:0x007f], SYNTHETIC] */
    @Override // defpackage.r51
    public void l() {
        int i = this.l;
        if (!(i > 0)) {
            k2.z("no pending nested snapshots");
            throw null;
        }
        int i2 = i - 1;
        this.l = i2;
        if (i2 != 0 || this.m) {
            return;
        }
        em0 em0VarW = w();
        if (em0VarW != null) {
            if (this.m) {
                k2.A("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = em0VarW.b;
            long[] jArr = em0VarW.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                for (w71 w71VarA = ((u71) objArr[(i3 << 3) + i5]).a(); w71VarA != null; w71VarA = w71VarA.b) {
                                    int i6 = w71VarA.a;
                                    if (i6 == iD || lg.h0(this.j, Integer.valueOf(i6))) {
                                        w71VarA.a = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.r51
    public void m() {
        if (this.m || this.c) {
            return;
        }
        u();
    }

    @Override // defpackage.r51
    public void n(u71 u71Var) {
        em0 em0VarW = w();
        if (em0VarW == null) {
            int i = b01.a;
            em0VarW = new em0();
            A(em0VarW);
        }
        em0VarW.a(u71Var);
    }

    @Override // defpackage.r51
    public final void o() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            x51.u(this.k[i]);
        }
        int i2 = this.d;
        if (i2 >= 0) {
            x51.u(i2);
            this.d = -1;
        }
    }

    @Override // defpackage.r51
    public void s(int i) {
        this.g = i;
    }

    @Override // defpackage.r51
    public r51 t(ex exVar) {
        zm0 zm0Var;
        if (this.c) {
            k2.z("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            k2.A("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = x51.b;
        synchronized (obj) {
            int i = x51.d;
            x51.d = i + 1;
            x51.c = x51.c.e(i);
            zm0Var = new zm0(i, x51.e(e(), iD + 1, i), x51.l(exVar, f(), true), this);
        }
        if (!this.m && !this.c) {
            int iD2 = d();
            synchronized (obj) {
                int i2 = x51.d;
                x51.d = i2 + 1;
                q(i2);
                x51.c = x51.c.e(d());
            }
            r(x51.e(e(), iD2 + 1, d()));
        }
        return zm0Var;
    }

    public final void u() {
        z(d());
        if (this.m || this.c) {
            return;
        }
        int iD = d();
        synchronized (x51.b) {
            int i = x51.d;
            x51.d = i + 1;
            q(i);
            x51.c = x51.c.e(d());
        }
        r(x51.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[Catch: all -> 0x0114, LOOP:2: B:48:0x00ea->B:60:0x011f, LOOP_END, TryCatch #0 {all -> 0x0114, blocks: (B:43:0x00ce, B:45:0x00e0, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0108, B:57:0x0117, B:60:0x011f, B:62:0x0127, B:65:0x0131, B:67:0x013b, B:69:0x0145, B:71:0x014d, B:72:0x0158, B:78:0x0165, B:79:0x0168, B:81:0x016c, B:83:0x0173, B:84:0x017f), top: B:92:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0125 A[EDGE_INSN: B:98:0x0125->B:61:0x0125 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public vn0 v() {
        HashMap mapC;
        em0 em0Var;
        ?? r4;
        em0 em0VarW = w();
        if (em0VarW != null) {
            AtomicReference atomicReference = x51.i;
            mapC = x51.c((fm0) atomicReference.get(), this, x51.c.b(((y20) atomicReference.get()).b));
        } else {
            mapC = null;
        }
        qr qrVar = qr.d;
        synchronized (x51.b) {
            try {
                x51.d(this);
                if (em0VarW == null || em0VarW.d == 0) {
                    b();
                    y20 y20Var = (y20) x51.i.get();
                    x51.v(y20Var, yz0.u);
                    em0Var = y20Var.h;
                    if (em0Var == null || !em0Var.h()) {
                        em0Var = null;
                        r4 = qrVar;
                    } else {
                        r4 = x51.g;
                    }
                } else {
                    y20 y20Var2 = (y20) x51.i.get();
                    vn0 vn0VarY = y(x51.d, mapC, x51.c.b(y20Var2.b));
                    if (!vn0VarY.equals(t51.a)) {
                        return vn0VarY;
                    }
                    b();
                    x51.v(y20Var2, yz0.u);
                    em0Var = y20Var2.h;
                    A(null);
                    y20Var2.h = null;
                    r4 = x51.g;
                }
                this.m = true;
                if (em0Var != null) {
                    d01 d01Var = new d01(em0Var);
                    if (!em0Var.g()) {
                        int size = r4.size();
                        for (int i = 0; i < size; i++) {
                            ((gx) r4.get(i)).f(d01Var, this);
                        }
                    }
                }
                if (em0VarW != null && em0VarW.h()) {
                    d01 d01Var2 = new d01(em0VarW);
                    int size2 = r4.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((gx) r4.get(i2)).f(d01Var2, this);
                    }
                }
                synchronized (x51.b) {
                    try {
                        o();
                        x51.g();
                        if (em0Var != null) {
                            Object[] objArr = em0Var.b;
                            long[] jArr = em0Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                while (true) {
                                    long j = jArr[i3];
                                    long[] jArr2 = jArr;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j & 255) < 128) {
                                                x51.q((u71) objArr[(i3 << 3) + i5]);
                                            }
                                            j >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 != length) {
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                        }
                        if (em0VarW != null) {
                            Object[] objArr2 = em0VarW.b;
                            long[] jArr3 = em0VarW.a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j2 = jArr3[i6];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j2 & 255) < 128) {
                                                x51.q((u71) objArr2[(i6 << 3) + i8]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                    }
                                    if (i6 == length2) {
                                        break;
                                    }
                                    i6++;
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                x51.q((u71) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return t51.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public em0 w() {
        return this.h;
    }

    @Override // defpackage.r51
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ex f() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[LOOP:3: B:75:0x017a->B:76:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final vn0 y(int i, HashMap map, v51 v51Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListN0;
        ArrayList arrayList3;
        int size;
        int i2;
        ArrayList arrayList4;
        int size2;
        int i3;
        u71 u71Var;
        w71 w71Var;
        v51 v51Var2;
        Object[] objArr;
        long[] jArr;
        v51 v51Var3;
        int i4;
        w71 w71VarS;
        w71 w71VarC;
        v51 v51VarD = e().e(d()).d(this.j);
        em0 em0VarW = w();
        g60.s(em0VarW);
        Object[] objArr2 = em0VarW.b;
        long[] jArr2 = em0VarW.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            arrayList3 = null;
            arrayListN0 = null;
            while (true) {
                long j = jArr2[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j & 255) < 128) {
                            u71 u71Var2 = (u71) objArr2[(i5 << 3) + i8];
                            w71 w71VarA = u71Var2.a();
                            w71 w71VarS2 = x51.s(w71VarA, i, v51Var);
                            if (w71VarS2 == null || (w71VarS = x51.s(w71VarA, d(), v51VarD)) == null) {
                                v51Var3 = v51VarD;
                            } else {
                                v51Var3 = v51VarD;
                                if (w71VarS.a != 1 && !w71VarS2.equals(w71VarS)) {
                                    w71 w71VarS3 = x51.s(w71VarA, d(), e());
                                    if (w71VarS3 == null) {
                                        x51.r();
                                        throw null;
                                    }
                                    if (map == null || (w71VarC = (w71) map.get(w71VarS2)) == null) {
                                        w71VarC = u71Var2.c(w71VarS, w71VarS2, w71VarS3);
                                    }
                                    if (w71VarC == null) {
                                        return new s51();
                                    }
                                    if (!w71VarC.equals(w71VarS3)) {
                                        if (w71VarC.equals(w71VarS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new er0(u71Var2, w71VarS2.b()));
                                            if (arrayListN0 == null) {
                                                arrayListN0 = new ArrayList();
                                            }
                                            arrayListN0.add(u71Var2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!w71VarC.equals(w71VarS) ? new er0(u71Var2, w71VarC) : new er0(u71Var2, w71VarS.b()));
                                        }
                                    }
                                }
                            }
                            i4 = 8;
                        } else {
                            v51Var3 = v51VarD;
                            i4 = i6;
                        }
                        j >>= i4;
                        i8++;
                        i6 = i4;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        v51VarD = v51Var3;
                    }
                    v51Var2 = v51VarD;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i7 != i6) {
                        break;
                    }
                } else {
                    v51Var2 = v51VarD;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i5 != length) {
                    i5++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    v51VarD = v51Var2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListN0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i3 = 0; i3 < size2; i3++) {
                    er0 er0Var = (er0) arrayList3.get(i3);
                    u71Var = (u71) er0Var.d;
                    w71Var = (w71) er0Var.e;
                    w71Var.a = d();
                    synchronized (x51.b) {
                        w71Var.b = u71Var.a();
                        u71Var.b(w71Var);
                    }
                }
            }
            if (arrayListN0 != null) {
                size = arrayListN0.size();
                for (i2 = 0; i2 < size; i2++) {
                    em0VarW.j((u71) arrayListN0.get(i2));
                }
                arrayList4 = this.i;
                if (arrayList4 != null) {
                    arrayListN0 = lg.n0(arrayList4, arrayListN0);
                }
                this.i = arrayListN0;
            }
            return t51.a;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListN0 = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i3 < size2) {
                er0 er0Var2 = (er0) arrayList3.get(i3);
                u71Var = (u71) er0Var2.d;
                w71Var = (w71) er0Var2.e;
                w71Var.a = d();
                synchronized (x51.b) {
                    w71Var.b = u71Var.a();
                    u71Var.b(w71Var);
                }
            }
        }
        if (arrayListN0 != null) {
            size = arrayListN0.size();
            while (i2 < size) {
                em0VarW.j((u71) arrayListN0.get(i2));
            }
            arrayList4 = this.i;
            if (arrayList4 != null) {
                arrayListN0 = lg.n0(arrayList4, arrayListN0);
            }
            this.i = arrayListN0;
        }
        return t51.a;
    }

    public final void z(int i) {
        synchronized (x51.b) {
            this.j = this.j.e(i);
        }
    }
}
