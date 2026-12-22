package defpackage;

import java.util.Arrays;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public class a41 extends i0 implements su, tu, nx {
    public final int h;
    public final int i;
    public final BufferOverflow j;
    public Object[] k;
    public long l;
    public long m;
    public int n;
    public int o;

    public a41(int i, int i2, BufferOverflow bufferOverflow) {
        this.h = i;
        this.i = i2;
        this.j = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [tu] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [a41] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [tu] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [j0] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [b41] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [b41] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00af -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0093
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void k(defpackage.a41 r8, defpackage.tu r9, defpackage.hl r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.z31
            if (r0 == 0) goto L13
            r0 = r10
            z31 r0 = (defpackage.z31) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            z31 r0 = new z31
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.d
            int r2 = r0.m
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            r60 r8 = r0.j
            b41 r9 = r0.i
            tu r2 = r0.h
            a41 r5 = r0.g
            defpackage.k2.B(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb5
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            r60 r8 = r0.j
            b41 r9 = r0.i
            tu r2 = r0.h
            a41 r5 = r0.g
            defpackage.k2.B(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            b41 r9 = r0.i
            tu r8 = r0.h
            a41 r2 = r0.g
            defpackage.k2.B(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb5
        L5e:
            defpackage.k2.B(r10)
            j0 r10 = r8.a()
            b41 r10 = (defpackage.b41) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            pl r2 = r0.e     // Catch: java.lang.Throwable -> Lb2
            defpackage.g60.s(r2)     // Catch: java.lang.Throwable -> Lb2
            d2 r5 = defpackage.d2.B     // Catch: java.lang.Throwable -> Lb2
            nl r2 = r2.c(r5)     // Catch: java.lang.Throwable -> Lb2
            r60 r2 = (defpackage.r60) r2     // Catch: java.lang.Throwable -> Lb2
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.t(r9)     // Catch: java.lang.Throwable -> L38
            jr r6 = defpackage.f60.s     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.g = r5     // Catch: java.lang.Throwable -> L38
            r0.h = r2     // Catch: java.lang.Throwable -> L38
            r0.i = r9     // Catch: java.lang.Throwable -> L38
            r0.j = r8     // Catch: java.lang.Throwable -> L38
            r0.m = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.i(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            return
        L93:
            if (r8 == 0) goto La1
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.g()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La1:
            r0.g = r5     // Catch: java.lang.Throwable -> L38
            r0.h = r2     // Catch: java.lang.Throwable -> L38
            r0.i = r9     // Catch: java.lang.Throwable -> L38
            r0.j = r8     // Catch: java.lang.Throwable -> L38
            r0.m = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.b(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb5:
            r5.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.k(a41, tu, hl):void");
    }

    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        hl[] hlVarArrN;
        y31 y31Var;
        if (q(obj)) {
            return ie1.a;
        }
        pd pdVar = new pd(1, f60.t(hlVar));
        pdVar.r();
        hl[] hlVarArrN2 = wi0.a;
        synchronized (this) {
            try {
                if (r(obj)) {
                    pdVar.o(ie1.a);
                    hlVarArrN = n(hlVarArrN2);
                    y31Var = null;
                } else {
                    y31 y31Var2 = new y31(this, ((long) (this.n + this.o)) + o(), obj, pdVar);
                    m(y31Var2);
                    this.o++;
                    if (this.i == 0) {
                        hlVarArrN2 = n(hlVarArrN2);
                    }
                    hlVarArrN = hlVarArrN2;
                    y31Var = y31Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (y31Var != null) {
            pdVar.u(new ld(2, y31Var));
        }
        for (hl hlVar2 : hlVarArrN) {
            if (hlVar2 != null) {
                hlVar2.o(ie1.a);
            }
        }
        Object objQ = pdVar.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        if (objQ != coroutineSingletons) {
            objQ = ie1.a;
        }
        return objQ == coroutineSingletons ? objQ : ie1.a;
    }

    @Override // defpackage.su
    public final Object c(tu tuVar, hl hlVar) throws Throwable {
        k(this, tuVar, hlVar);
        return CoroutineSingletons.d;
    }

    @Override // defpackage.i0
    public final j0 d() {
        b41 b41Var = new b41();
        b41Var.a = -1L;
        return b41Var;
    }

    @Override // defpackage.nx
    public final su e(pl plVar, int i, BufferOverflow bufferOverflow) {
        return ((i == 0 || i == -3) && bufferOverflow == BufferOverflow.d) ? this : new qe(this, plVar, i, bufferOverflow);
    }

    @Override // defpackage.i0
    public final j0[] f() {
        return new b41[2];
    }

    public final Object i(b41 b41Var, z31 z31Var) {
        pd pdVar = new pd(1, f60.t(z31Var));
        pdVar.r();
        synchronized (this) {
            if (s(b41Var) < 0) {
                b41Var.b = pdVar;
            } else {
                pdVar.o(ie1.a);
            }
        }
        Object objQ = pdVar.q();
        return objQ == CoroutineSingletons.d ? objQ : ie1.a;
    }

    public final void j() {
        if (this.i != 0 || this.o > 1) {
            Object[] objArr = this.k;
            g60.s(objArr);
            while (this.o > 0) {
                long jO = o();
                int i = this.n;
                int i2 = this.o;
                if (objArr[((int) ((jO + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != f60.s) {
                    return;
                }
                this.o = i2 - 1;
                f60.f(objArr, o() + ((long) (this.n + this.o)), null);
            }
        }
    }

    public final void l() {
        j0[] j0VarArr;
        Object[] objArr = this.k;
        g60.s(objArr);
        f60.f(objArr, o(), null);
        this.n--;
        long jO = o() + 1;
        if (this.l < jO) {
            this.l = jO;
        }
        if (this.m < jO) {
            if (this.e != 0 && (j0VarArr = this.d) != null) {
                for (j0 j0Var : j0VarArr) {
                    if (j0Var != null) {
                        b41 b41Var = (b41) j0Var;
                        long j = b41Var.a;
                        if (j >= 0 && j < jO) {
                            b41Var.a = jO;
                        }
                    }
                }
            }
            this.m = jO;
        }
    }

    public final void m(Object obj) {
        int i = this.n + this.o;
        Object[] objArrP = this.k;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i >= objArrP.length) {
            objArrP = p(objArrP, i, objArrP.length * 2);
        }
        f60.f(objArrP, o() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [hl[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final hl[] n(hl[] hlVarArr) {
        j0[] j0VarArr;
        b41 b41Var;
        pd pdVar;
        int length = hlVarArr.length;
        if (this.e != 0 && (j0VarArr = this.d) != null) {
            int length2 = j0VarArr.length;
            int i = 0;
            hlVarArr = hlVarArr;
            while (i < length2) {
                j0 j0Var = j0VarArr[i];
                if (j0Var != null && (pdVar = (b41Var = (b41) j0Var).b) != null && s(b41Var) >= 0) {
                    int length3 = hlVarArr.length;
                    hlVarArr = hlVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) hlVarArr, Math.max(2, hlVarArr.length * 2));
                        g60.u(objArrCopyOf, "copyOf(...)");
                        hlVarArr = objArrCopyOf;
                    }
                    ((hl[]) hlVarArr)[length] = pdVar;
                    b41Var.b = null;
                    length++;
                }
                i++;
                hlVarArr = hlVarArr;
            }
        }
        return (hl[]) hlVarArr;
    }

    public final long o() {
        return Math.min(this.m, this.l);
    }

    public final Object[] p(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.k = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jO = o();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + jO;
            f60.f(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        int i;
        boolean z;
        hl[] hlVarArrN = wi0.a;
        synchronized (this) {
            if (r(obj)) {
                hlVarArrN = n(hlVarArrN);
                z = true;
            } else {
                z = false;
            }
        }
        for (hl hlVar : hlVarArrN) {
            if (hlVar != null) {
                hlVar.o(ie1.a);
            }
        }
        return z;
    }

    public final boolean r(Object obj) {
        int i = this.e;
        int i2 = this.h;
        if (i == 0) {
            if (i2 != 0) {
                m(obj);
                int i3 = this.n + 1;
                this.n = i3;
                if (i3 > i2) {
                    l();
                }
                this.m = o() + ((long) this.n);
            }
            return true;
        }
        int i4 = this.n;
        int i5 = this.i;
        if (i4 >= i5 && this.m <= this.l) {
            int iOrdinal = this.j.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return true;
                }
                throw new ei();
            }
        }
        m(obj);
        int i6 = this.n + 1;
        this.n = i6;
        if (i6 > i5) {
            l();
        }
        long jO = o() + ((long) this.n);
        long j = this.l;
        if (((int) (jO - j)) > i2) {
            u(j + 1, this.m, o() + ((long) this.n), o() + ((long) this.n) + ((long) this.o));
        }
        return true;
    }

    public final long s(b41 b41Var) {
        long j = b41Var.a;
        if (j < o() + ((long) this.n)) {
            return j;
        }
        if (this.i <= 0 && j <= o() && this.o != 0) {
            return j;
        }
        return -1L;
    }

    public final Object t(b41 b41Var) {
        Object obj;
        hl[] hlVarArrV = wi0.a;
        synchronized (this) {
            try {
                long jS = s(b41Var);
                if (jS < 0) {
                    obj = f60.s;
                } else {
                    long j = b41Var.a;
                    Object[] objArr = this.k;
                    g60.s(objArr);
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof y31) {
                        obj2 = ((y31) obj2).f;
                    }
                    b41Var.a = jS + 1;
                    Object obj3 = obj2;
                    hlVarArrV = v(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (hl hlVar : hlVarArrV) {
            if (hlVar != null) {
                hlVar.o(ie1.a);
            }
        }
        return obj;
    }

    public final void u(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.k;
            g60.s(objArr);
            f60.f(objArr, jO, null);
        }
        this.l = j;
        this.m = j2;
        this.n = (int) (j3 - jMin);
        this.o = (int) (j4 - j3);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final hl[] v(long j) {
        long j2;
        long j3;
        hl[] hlVarArr;
        long j4;
        long jMax;
        Object[] objArr;
        long j5;
        j0[] j0VarArr;
        long j6 = this.m;
        hl[] hlVarArr2 = wi0.a;
        if (j > j6) {
            return hlVarArr2;
        }
        long jO = o();
        long j7 = ((long) this.n) + jO;
        int i = this.i;
        if (i == 0 && this.o > 0) {
            j7++;
        }
        if (this.e != 0 && (j0VarArr = this.d) != null) {
            for (j0 j0Var : j0VarArr) {
                if (j0Var != null) {
                    long j8 = ((b41) j0Var).a;
                    if (j8 >= 0 && j8 < j7) {
                        j7 = j8;
                    }
                }
            }
        }
        if (j7 <= this.m) {
            return hlVarArr2;
        }
        long jO2 = o() + ((long) this.n);
        int iMin = this.e > 0 ? Math.min(this.o, i - ((int) (jO2 - j7))) : this.o;
        long j9 = ((long) this.o) + jO2;
        jr jrVar = f60.s;
        if (iMin > 0) {
            hlVarArr2 = new hl[iMin];
            Object[] objArr2 = this.k;
            g60.s(objArr2);
            j2 = j7;
            long j10 = jO2;
            long j11 = j10;
            int i2 = 0;
            while (true) {
                if (j11 >= j9) {
                    j3 = j9;
                    hlVarArr = hlVarArr2;
                    jO2 = j10;
                    break;
                }
                j3 = j9;
                Object obj = objArr2[((int) j11) & (objArr2.length - 1)];
                if (obj != jrVar) {
                    g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    y31 y31Var = (y31) obj;
                    int i3 = i2 + 1;
                    hlVarArr2[i2] = y31Var.g;
                    f60.f(objArr2, j11, jrVar);
                    f60.f(objArr2, j10, y31Var.f);
                    j5 = 1;
                    jO2 = j10 + 1;
                    if (i3 < iMin) {
                        j10 = jO2;
                        i2 = i3;
                    }
                } else {
                    j5 = 1;
                }
                j11 += j5;
                j9 = j3;
            }
            int i4 = (int) (jO2 - jO);
            if (this.e == 0) {
                j4 = jO2;
            } else {
                j4 = j2;
            }
            jMax = Math.max(this.l, jO2 - ((long) Math.min(this.h, i4)));
            if (i == 0 && jMax < j3) {
                objArr = this.k;
                g60.s(objArr);
                if (g60.p(objArr[((int) jMax) & (objArr.length - 1)], jrVar)) {
                    jO2++;
                    jMax++;
                }
            }
            u(jMax, j4, jO2, j3);
            j();
            if (hlVarArr.length == 0) {
                return hlVarArr;
            }
            return n(hlVarArr);
        }
        j2 = j7;
        j3 = j9;
        hlVarArr = hlVarArr2;
        int i5 = (int) (jO2 - jO);
        if (this.e == 0) {
            j4 = jO2;
        } else {
            j4 = j2;
        }
        jMax = Math.max(this.l, jO2 - ((long) Math.min(this.h, i5)));
        if (i == 0) {
            objArr = this.k;
            g60.s(objArr);
            if (g60.p(objArr[((int) jMax) & (objArr.length - 1)], jrVar)) {
                jO2++;
                jMax++;
            }
        }
        u(jMax, j4, jO2, j3);
        j();
        if (hlVarArr.length == 0) {
            return hlVarArr;
        }
        return n(hlVarArr);
    }
}
