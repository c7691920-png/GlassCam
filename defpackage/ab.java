package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public class ab implements le {
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(ab.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(ab.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(ab.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(ab.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(ab.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(ab.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(ab.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(ab.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(ab.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int d;
    public final ex e;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public ab(int i2, ex exVar) {
        this.d = i2;
        this.e = exVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(z1.m("Invalid channel capacity: ", i2, ", should be >=0").toString());
        }
        ye yeVar = cb.a;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = h.get(this);
        ye yeVar2 = new ye(0L, null, this, 3);
        this.sendSegment$volatile = yeVar2;
        this.receiveSegment$volatile = yeVar2;
        if (x()) {
            yeVar2 = cb.a;
            g60.t(yeVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = yeVar2;
        this._closeCause$volatile = cb.s;
    }

    public static boolean C(Object obj) {
        if (obj instanceof nd) {
            g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return cb.a((nd) obj, ie1.a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final ye b(ab abVar, long j2, ye yeVar) {
        Object objG;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        abVar.getClass();
        ye yeVar2 = cb.a;
        bb bbVar = bb.l;
        loop0: while (true) {
            objG = g60.G(yeVar, j2, bbVar);
            if (!go0.h(objG)) {
                s11 s11VarG = go0.g(objG);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                    s11 s11Var = (s11) atomicReferenceFieldUpdater.get(abVar);
                    if (s11Var.c >= s11VarG.c) {
                        break loop0;
                    }
                    if (!s11VarG.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(abVar, s11Var, s11VarG)) {
                            if (!s11Var.e()) {
                                break loop0;
                            }
                            s11Var.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(abVar) == s11Var);
                    if (s11VarG.e()) {
                        s11VarG.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zH = go0.h(objG);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        if (zH) {
            abVar.l();
            if (yeVar.c * ((long) cb.b) >= atomicLongFieldUpdater2.get(abVar)) {
                return null;
            }
            yeVar.a();
            return null;
        }
        ye yeVar3 = (ye) go0.g(objG);
        long j5 = yeVar3.c;
        if (j5 <= j2) {
            return yeVar3;
        }
        long j6 = ((long) cb.b) * j5;
        do {
            atomicLongFieldUpdater = f;
            j3 = atomicLongFieldUpdater.get(abVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(abVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
        if (j5 * ((long) cb.b) >= atomicLongFieldUpdater2.get(abVar)) {
            return null;
        }
        yeVar3.a();
        return null;
    }

    public static final void c(ab abVar, Object obj, pd pdVar) {
        ex exVar = abVar.e;
        if (exVar != null) {
            k2.i(exVar, obj, pdVar.h);
        }
        pdVar.o(k2.m(abVar.s()));
    }

    public static final int e(ab abVar, ye yeVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        abVar.getClass();
        yeVar.m(i2, obj);
        if (z) {
            return abVar.E(yeVar, i2, obj, j2, obj2, z);
        }
        Object objK = yeVar.k(i2);
        if (objK == null) {
            if (abVar.h(j2)) {
                if (yeVar.j(i2, null, cb.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (yeVar.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof tg1) {
            yeVar.m(i2, null);
            if (abVar.B(objK, obj)) {
                yeVar.n(i2, cb.i);
                return 0;
            }
            jr jrVar = cb.k;
            if (yeVar.f.getAndSet((i2 * 2) + 1, jrVar) != jrVar) {
                yeVar.l(i2, true);
            }
            return 5;
        }
        return abVar.E(yeVar, i2, obj, j2, obj2, z);
    }

    public static void u(ab abVar) {
        abVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        if ((atomicLongFieldUpdater.addAndGet(abVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(abVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(tg1 tg1Var, boolean z) {
        if (tg1Var instanceof nd) {
            ((hl) tg1Var).o(k2.m(z ? r() : s()));
            return;
        }
        if (!(tg1Var instanceof ya)) {
            throw new IllegalStateException(("Unexpected waiter: " + tg1Var).toString());
        }
        ya yaVar = (ya) tg1Var;
        pd pdVar = yaVar.e;
        g60.s(pdVar);
        yaVar.e = null;
        yaVar.d = cb.l;
        Throwable thQ = yaVar.f.q();
        if (thQ == null) {
            pdVar.o(Boolean.FALSE);
        } else {
            pdVar.o(k2.m(thQ));
        }
    }

    public final boolean B(Object obj, Object obj2) {
        if (!(obj instanceof ya)) {
            if (obj instanceof nd) {
                g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return cb.a((nd) obj, obj2, this.e != null ? g() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        ya yaVar = (ya) obj;
        pd pdVar = yaVar.e;
        g60.s(pdVar);
        yaVar.e = null;
        yaVar.d = obj2;
        Boolean bool = Boolean.TRUE;
        ex exVar = yaVar.f.e;
        return cb.a(pdVar, bool, exVar != null ? new xa(0, exVar, obj2) : null);
    }

    public final Object D(ye yeVar, int i2, long j2, Object obj) {
        Object objK = yeVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = yeVar.f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return cb.n;
                }
                if (yeVar.j(i2, objK, obj)) {
                    o();
                    return cb.m;
                }
            }
        } else if (objK == cb.d && yeVar.j(i2, objK, cb.i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            yeVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = yeVar.k(i2);
            if (objK2 == null || objK2 == cb.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (yeVar.j(i2, objK2, cb.h)) {
                        o();
                        return cb.o;
                    }
                } else {
                    if (obj == null) {
                        return cb.n;
                    }
                    if (yeVar.j(i2, objK2, obj)) {
                        o();
                        return cb.m;
                    }
                }
            } else {
                if (objK2 != cb.d) {
                    jr jrVar = cb.j;
                    if (objK2 != jrVar && objK2 != cb.h) {
                        if (objK2 == cb.l) {
                            o();
                            return cb.o;
                        }
                        if (objK2 != cb.g && yeVar.j(i2, objK2, cb.f)) {
                            boolean z = objK2 instanceof ug1;
                            if (z) {
                                objK2 = ((ug1) objK2).a;
                            }
                            if (C(objK2)) {
                                yeVar.n(i2, cb.i);
                                o();
                                Object obj3 = atomicReferenceArray.get(i2 * 2);
                                yeVar.m(i2, null);
                                return obj3;
                            }
                            yeVar.n(i2, jrVar);
                            yeVar.h();
                            if (z) {
                                o();
                            }
                            return cb.o;
                        }
                    }
                    return cb.o;
                }
                if (yeVar.j(i2, objK2, cb.i)) {
                    o();
                    Object obj4 = atomicReferenceArray.get(i2 * 2);
                    yeVar.m(i2, null);
                    return obj4;
                }
            }
        }
    }

    public final int E(ye yeVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objK = yeVar.k(i2);
            if (objK == null) {
                if (!h(j2) || z) {
                    if (z) {
                        if (yeVar.j(i2, null, cb.j)) {
                            yeVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (yeVar.j(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (yeVar.j(i2, null, cb.d)) {
                    return 1;
                }
            } else {
                if (objK != cb.e) {
                    jr jrVar = cb.k;
                    if (objK == jrVar) {
                        yeVar.m(i2, null);
                        return 5;
                    }
                    if (objK == cb.h) {
                        yeVar.m(i2, null);
                        return 5;
                    }
                    if (objK == cb.l) {
                        yeVar.m(i2, null);
                        l();
                        return 4;
                    }
                    yeVar.m(i2, null);
                    if (objK instanceof ug1) {
                        objK = ((ug1) objK).a;
                    }
                    if (B(objK, obj)) {
                        yeVar.n(i2, cb.i);
                        return 0;
                    }
                    if (yeVar.f.getAndSet((i2 * 2) + 1, jrVar) == jrVar) {
                        return 5;
                    }
                    yeVar.l(i2, true);
                    return 5;
                }
                if (yeVar.j(i2, objK, cb.d)) {
                    return 1;
                }
            }
        }
    }

    public final void F(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (x()) {
            return;
        }
        do {
            atomicLongFieldUpdater = h;
        } while (atomicLongFieldUpdater.get(this) <= j2);
        int i2 = cb.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = i;
            if (i3 >= i2) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    long j6 = atomicLongFieldUpdater2.get(this);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, j7 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j8 = atomicLongFieldUpdater.get(this);
            if (j8 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // defpackage.gv0
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [pd] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [ab, java.lang.Object] */
    @Override // defpackage.gv0
    public final Object d(z81 z81Var) throws Throwable {
        ye yeVar;
        ?? r15;
        pd pdVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        ye yeVar2 = (ye) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            if (v(atomicLongFieldUpdater.get(this), true)) {
                Throwable thR = r();
                int i2 = f71.a;
                throw thR;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j2 = cb.b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (yeVar2.c != j3) {
                ye yeVarP = p(j3, yeVar2);
                if (yeVarP == null) {
                    continue;
                } else {
                    yeVar = yeVarP;
                }
            } else {
                yeVar = yeVar2;
            }
            Object objD = D(yeVar, i3, andIncrement, null);
            jr jrVar = cb.m;
            if (objD == jrVar) {
                throw new IllegalStateException("unexpected");
            }
            jr jrVar2 = cb.o;
            if (objD == jrVar2) {
                if (andIncrement < t()) {
                    yeVar.a();
                }
                yeVar2 = yeVar;
            } else {
                if (objD != cb.n) {
                    yeVar.a();
                    return objD;
                }
                pd pdVarO = hm.O(f60.t(z81Var));
                try {
                    Object objD2 = D(yeVar, i3, andIncrement, pdVarO);
                    try {
                        if (objD2 != jrVar) {
                            pdVar = pdVarO;
                            za zaVarG = null;
                            ex exVar = this.e;
                            if (objD2 == jrVar2) {
                                if (andIncrement < t()) {
                                    yeVar.a();
                                }
                                ye yeVar3 = (ye) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (v(atomicLongFieldUpdater.get(this), true)) {
                                        pdVar.o(k2.m(r()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j4 = cb.b;
                                    long j5 = andIncrement2 / j4;
                                    int i4 = (int) (andIncrement2 % j4);
                                    if (yeVar3.c != j5) {
                                        ye yeVarP2 = p(j5, yeVar3);
                                        if (yeVarP2 != null) {
                                            yeVar3 = yeVarP2;
                                        }
                                    }
                                    ex exVar2 = exVar;
                                    objD2 = D(yeVar3, i4, andIncrement2, pdVar);
                                    if (objD2 == cb.m) {
                                        pdVar.a(yeVar3, i4);
                                        break;
                                    }
                                    if (objD2 == cb.o) {
                                        if (andIncrement2 < t()) {
                                            yeVar3.a();
                                        }
                                        exVar = exVar2;
                                    } else {
                                        if (objD2 == cb.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        yeVar3.a();
                                        if (exVar2 != null) {
                                            zaVarG = g();
                                        }
                                    }
                                }
                            } else {
                                yeVar.a();
                                if (exVar != null) {
                                    zaVarG = g();
                                }
                            }
                            pdVar.w(objD2, zaVarG);
                            break;
                        }
                        pdVar = pdVarO;
                        pdVar.a(yeVar, i3);
                        return pdVar.q();
                    } catch (Throwable th) {
                        th = th;
                        r15 = jrVar;
                        r15.A();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = pdVarO;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [pd] */
    @Override // defpackage.o21
    public Object f(hl hlVar, Object obj) throws Throwable {
        ye yeVar;
        Object objZ;
        ?? r2;
        pd pdVar;
        ye yeVar2;
        pd pdVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        ye yeVar3 = (ye) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i2 = cb.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = yeVar3.c;
            ie1 ie1Var = ie1.a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
            if (j5 != j4) {
                ye yeVarB = b(this, j4, yeVar3);
                if (yeVarB != null) {
                    yeVar = yeVarB;
                } else if (zV) {
                    objZ = z(hlVar, obj);
                    if (objZ == coroutineSingletons) {
                        break;
                    }
                    return ie1Var;
                }
            } else {
                yeVar = yeVar3;
            }
            ie1 ie1Var2 = ie1Var;
            int iE = e(this, yeVar, i3, obj, j2, null, zV);
            if (iE == 0) {
                yeVar.a();
                return ie1Var2;
            }
            if (iE != 1) {
                if (iE == 2) {
                    if (!zV) {
                        return ie1Var2;
                    }
                    yeVar.h();
                    objZ = z(hlVar, obj);
                    if (objZ == coroutineSingletons) {
                        break;
                    }
                    return ie1Var2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
                if (iE == 3) {
                    pd pdVarO = hm.O(f60.t(hlVar));
                    ye yeVar4 = yeVar;
                    try {
                        int iE2 = e(this, yeVar4, i3, obj, j2, pdVarO, false);
                        try {
                            if (iE2 != 0) {
                                if (iE2 == 1) {
                                    pdVar = pdVarO;
                                    ie1Var2 = ie1Var2;
                                    pdVar.o(ie1Var2);
                                } else if (iE2 == 2) {
                                    pdVar = pdVarO;
                                    ie1Var2 = ie1Var2;
                                    pdVar.a(yeVar, i3 + i2);
                                } else {
                                    if (iE2 != 4) {
                                        if (iE2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        yeVar.a();
                                        ye yeVar5 = (ye) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j6 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = v(andIncrement2, false);
                                            int i4 = cb.b;
                                            long j7 = i4;
                                            long j8 = j6 / j7;
                                            int i5 = (int) (j6 % j7);
                                            if (yeVar5.c != j8) {
                                                try {
                                                    ye yeVarB2 = b(this, j8, yeVar5);
                                                    if (yeVarB2 != null) {
                                                        yeVar2 = yeVarB2;
                                                    } else if (zV2) {
                                                        pdVar2 = pdVarO;
                                                        try {
                                                            c(this, obj, pdVar2);
                                                            pdVar = pdVar2;
                                                            ie1Var2 = ie1Var2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r2 = pdVar2;
                                                            r2.A();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    pdVar2 = pdVarO;
                                                }
                                            } else {
                                                yeVar2 = yeVar5;
                                            }
                                            pdVarO = pdVarO;
                                            ye yeVar6 = yeVar2;
                                            int iE3 = e(this, yeVar2, i5, obj, j6, pdVarO, zV2);
                                            if (iE3 == 0) {
                                                pdVar = pdVarO;
                                                yeVar6.a();
                                            } else if (iE3 != 1) {
                                                if (iE3 == 2) {
                                                    pdVar = pdVarO;
                                                    if (zV2) {
                                                        yeVar6.h();
                                                    } else {
                                                        pdVar.a(yeVar6, i5 + i4);
                                                    }
                                                    ie1Var2 = ie1Var2;
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            yeVar6.a();
                                                        }
                                                        yeVar5 = yeVar6;
                                                    } else {
                                                        if (j6 < atomicLongFieldUpdater2.get(this)) {
                                                            yeVar6.a();
                                                        }
                                                        pdVar = pdVarO;
                                                    }
                                                }
                                                c(this, obj, pdVar);
                                                ie1Var2 = ie1Var2;
                                            } else {
                                                pdVar = pdVarO;
                                                ie1Var2 = ie1Var2;
                                                pdVar.o(ie1Var2);
                                            }
                                        }
                                        r2.A();
                                        throw th;
                                    }
                                    pdVar = pdVarO;
                                    ie1Var2 = ie1Var2;
                                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        yeVar.a();
                                    }
                                    c(this, obj, pdVar);
                                }
                                objZ = pdVar.q();
                                if (objZ != coroutineSingletons) {
                                    objZ = ie1Var2;
                                }
                                if (objZ != coroutineSingletons) {
                                    break;
                                }
                                return ie1Var2;
                            }
                            pdVar = pdVarO;
                            yeVar.a();
                            pdVar.o(ie1Var2);
                            objZ = pdVar.q();
                            if (objZ != coroutineSingletons) {
                                objZ = ie1Var2;
                            }
                            if (objZ != coroutineSingletons) {
                                break;
                            }
                            return ie1Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            r2 = yeVar4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = pdVarO;
                    }
                } else if (iE != 4) {
                    if (iE == 5) {
                        yeVar.a();
                    }
                    yeVar3 = yeVar;
                } else {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        yeVar.a();
                    }
                    Object objZ2 = z(hlVar, obj);
                    if (objZ2 == coroutineSingletons) {
                        return objZ2;
                    }
                }
            }
            return ie1Var2;
        }
        return objZ;
    }

    public final za g() {
        return new za(3, 0, ab.class, this, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V");
    }

    public final boolean h(long j2) {
        return j2 < h.get(this) || j2 < g.get(this) + ((long) this.d);
    }

    public final boolean i(Throwable th, boolean z) {
        boolean z2;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if (z) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                ye yeVar = cb.a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 1) << 60) + (j6 & 1152921504606846975L)));
        }
        jr jrVar = cb.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, jrVar, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != jrVar) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        l();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = n;
                obj = atomicReferenceFieldUpdater2.get(this);
                jr jrVar2 = obj == null ? cb.q : cb.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, jrVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                od1.u(1, obj);
                ((ex) obj).g(q());
            }
        }
        return z2;
    }

    @Override // defpackage.gv0
    public final ya iterator() {
        return new ya(this);
    }

    @Override // defpackage.gv0
    public final Object j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (v(j3, true)) {
            return new we(q());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = vi1.a;
        if (j2 >= j4) {
            return obj;
        }
        Object obj2 = cb.k;
        ye yeVar = (ye) k.get(this);
        while (!v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = cb.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (yeVar.c != j6) {
                ye yeVarP = p(j6, yeVar);
                if (yeVarP == null) {
                    continue;
                } else {
                    yeVar = yeVarP;
                }
            }
            Object objD = D(yeVar, i2, andIncrement, obj2);
            if (objD == cb.m) {
                tg1 tg1Var = obj2 instanceof tg1 ? (tg1) obj2 : null;
                if (tg1Var != null) {
                    tg1Var.a(yeVar, i2);
                }
                F(andIncrement);
                yeVar.h();
            } else if (objD == cb.o) {
                if (andIncrement < t()) {
                    yeVar.a();
                }
            } else {
                if (objD == cb.n) {
                    throw new IllegalStateException("unexpected");
                }
                yeVar.a();
                obj = objD;
            }
            return obj;
        }
        return new we(q());
    }

    public final ye k(long j2) {
        Object objA;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = l.get(this);
        ye yeVar = (ye) j.get(this);
        if (yeVar.c > ((ye) obj).c) {
            obj = yeVar;
        }
        ye yeVar2 = (ye) k.get(this);
        if (yeVar2.c > ((ye) obj).c) {
            obj = yeVar2;
        }
        kk kkVar = (kk) obj;
        loop0: while (true) {
            kkVar.getClass();
            Object obj2 = kk.a.get(kkVar);
            jr jrVar = g60.b;
            objA = null;
            if (obj2 == jrVar) {
                break;
            }
            kk kkVar2 = (kk) obj2;
            if (kkVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = kk.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(kkVar, null, jrVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(kkVar) == null);
            } else {
                kkVar = kkVar2;
            }
        }
        ye yeVar3 = (ye) kkVar;
        if (w()) {
            ye yeVar4 = yeVar3;
            loop2: while (true) {
                int i2 = cb.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (yeVar4.c * ((long) cb.b)) + ((long) i2);
                        if (j3 >= g.get(this)) {
                            while (true) {
                                Object objK = yeVar4.k(i2);
                                if (objK != null && objK != cb.e) {
                                    if (objK != cb.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (yeVar4.j(i2, objK, cb.l)) {
                                    yeVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        yeVar4 = (ye) ((kk) kk.b.get(yeVar4));
                        if (yeVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                m(j3);
            }
        }
        loop5: for (ye yeVar5 = yeVar3; yeVar5 != null; yeVar5 = (ye) ((kk) kk.b.get(yeVar5))) {
            for (int i3 = cb.b - 1; -1 < i3; i3--) {
                if ((yeVar5.c * ((long) cb.b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = yeVar5.k(i3);
                    if (objK2 != null && objK2 != cb.e) {
                        if (!(objK2 instanceof ug1)) {
                            if (!(objK2 instanceof tg1)) {
                                break;
                            }
                            if (yeVar5.j(i3, objK2, cb.l)) {
                                objA = yi0.A(objA, objK2);
                                yeVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (yeVar5.j(i3, objK2, cb.l)) {
                                objA = yi0.A(objA, ((ug1) objK2).a);
                                yeVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (yeVar5.j(i3, objK2, cb.l)) {
                            yeVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (objA instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objA;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    A((tg1) arrayList.get(size), true);
                }
            } else {
                A((tg1) objA, true);
            }
        }
        return yeVar3;
    }

    public final void l() {
        v(f.get(this), false);
    }

    public final void m(long j2) {
        ei eiVarJ;
        ye yeVar = (ye) k.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = g;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.d) + j3, h.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = cb.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (yeVar.c != j5) {
                    ye yeVarP = p(j5, yeVar);
                    if (yeVarP == null) {
                        continue;
                    } else {
                        yeVar = yeVarP;
                    }
                }
                Object objD = D(yeVar, i2, j3, null);
                if (objD != cb.o) {
                    yeVar.a();
                    ex exVar = this.e;
                    if (exVar != null && (eiVarJ = k2.j(exVar, objD, null)) != null) {
                        throw eiVarJ;
                    }
                } else if (j3 < t()) {
                    yeVar.a();
                }
            }
        }
    }

    @Override // defpackage.o21
    public Object n(Object obj) {
        ye yeVar;
        ye yeVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z = v(j2, false) ? false : !h(j2 & 1152921504606846975L);
        xe xeVar = vi1.a;
        if (z) {
            return xeVar;
        }
        ir irVar = cb.j;
        ye yeVar3 = (ye) j.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i2 = cb.b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (yeVar3.c != j5) {
                ye yeVarB = b(this, j5, yeVar3);
                if (yeVarB != null) {
                    yeVar = yeVarB;
                } else if (zV) {
                    return new we(s());
                }
            } else {
                yeVar = yeVar3;
            }
            ye yeVar4 = yeVar;
            int iE = e(this, yeVar, i3, obj, j3, irVar, zV);
            ie1 ie1Var = ie1.a;
            if (iE == 0) {
                yeVar4.a();
            } else if (iE != 1) {
                if (iE == 2) {
                    if (zV) {
                        yeVar4.h();
                        return new we(s());
                    }
                    tg1 tg1Var = irVar instanceof tg1 ? (tg1) irVar : null;
                    if (tg1Var != null) {
                        yeVar2 = yeVar4;
                        tg1Var.a(yeVar2, i3 + i2);
                    } else {
                        yeVar2 = yeVar4;
                    }
                    yeVar2.h();
                    return xeVar;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iE == 4) {
                    if (j3 < g.get(this)) {
                        yeVar4.a();
                    }
                    return new we(s());
                }
                if (iE == 5) {
                    yeVar4.a();
                }
                yeVar3 = yeVar4;
            }
            return ie1Var;
        }
    }

    public final void o() {
        Object objG;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        ye yeVar = (ye) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = h.getAndIncrement(this);
            long j2 = andIncrement / ((long) cb.b);
            if (t() <= andIncrement) {
                if (yeVar.c < j2 && yeVar.b() != null) {
                    y(j2, yeVar);
                }
                u(this);
                return;
            }
            if (yeVar.c != j2) {
                bb bbVar = bb.l;
                while (true) {
                    objG = g60.G(yeVar, j2, bbVar);
                    if (!go0.h(objG)) {
                        s11 s11VarG = go0.g(objG);
                        while (true) {
                            s11 s11Var = (s11) atomicReferenceFieldUpdater.get(this);
                            if (s11Var.c >= s11VarG.c) {
                                break;
                            }
                            if (!s11VarG.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, s11Var, s11VarG)) {
                                    if (!s11Var.e()) {
                                        break;
                                    }
                                    s11Var.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == s11Var);
                            if (s11VarG.e()) {
                                s11VarG.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                ye yeVar2 = null;
                if (go0.h(objG)) {
                    l();
                    y(j2, yeVar);
                    u(this);
                } else {
                    ye yeVar3 = (ye) go0.g(objG);
                    long j3 = yeVar3.c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) cb.b);
                        if (h.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = i;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        yeVar2 = yeVar3;
                    }
                }
                if (yeVar2 == null) {
                    continue;
                } else {
                    yeVar = yeVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) cb.b));
            Object objK = yeVar.k(i2);
            boolean z = objK instanceof tg1;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !yeVar.j(i2, objK, cb.g)) {
                while (true) {
                    Object objK2 = yeVar.k(i2);
                    if (objK2 instanceof tg1) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (yeVar.j(i2, objK2, new ug1((tg1) objK2))) {
                                u(this);
                                return;
                            }
                        } else if (yeVar.j(i2, objK2, cb.g)) {
                            if (!C(objK2)) {
                                yeVar.n(i2, cb.j);
                                yeVar.h();
                                break;
                            } else {
                                yeVar.n(i2, cb.d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == cb.j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (yeVar.j(i2, objK2, cb.e)) {
                                u(this);
                                return;
                            }
                        } else if (objK2 == cb.d || objK2 == cb.h || objK2 == cb.i || objK2 == cb.k || objK2 == cb.l) {
                            u(this);
                            return;
                        } else if (objK2 != cb.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                u(this);
            } else if (C(objK)) {
                yeVar.n(i2, cb.d);
                u(this);
                return;
            } else {
                yeVar.n(i2, cb.j);
                yeVar.h();
                u(this);
            }
        }
    }

    public final ye p(long j2, ye yeVar) {
        Object objG;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        ye yeVar2 = cb.a;
        bb bbVar = bb.l;
        loop0: while (true) {
            objG = g60.G(yeVar, j2, bbVar);
            if (!go0.h(objG)) {
                s11 s11VarG = go0.g(objG);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
                    s11 s11Var = (s11) atomicReferenceFieldUpdater.get(this);
                    if (s11Var.c >= s11VarG.c) {
                        break loop0;
                    }
                    if (!s11VarG.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, s11Var, s11VarG)) {
                            if (!s11Var.e()) {
                                break loop0;
                            }
                            s11Var.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == s11Var);
                    if (s11VarG.e()) {
                        s11VarG.d();
                    }
                }
            } else {
                break;
            }
        }
        if (go0.h(objG)) {
            l();
            if (yeVar.c * ((long) cb.b) >= t()) {
                return null;
            }
            yeVar.a();
            return null;
        }
        ye yeVar3 = (ye) go0.g(objG);
        boolean zX = x();
        long j4 = yeVar3.c;
        if (!zX && j2 <= h.get(this) / ((long) cb.b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = l;
                s11 s11Var2 = (s11) atomicReferenceFieldUpdater2.get(this);
                if (s11Var2.c >= j4 || !yeVar3.i()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, s11Var2, yeVar3)) {
                        if (!s11Var2.e()) {
                            break loop3;
                        }
                        s11Var2.d();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == s11Var2);
                if (yeVar3.e()) {
                    yeVar3.d();
                }
            }
        }
        if (j4 <= j2) {
            return yeVar3;
        }
        long j5 = ((long) cb.b) * j4;
        do {
            atomicLongFieldUpdater = g;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * ((long) cb.b) >= t()) {
            return null;
        }
        yeVar3.a();
        return null;
    }

    public final Throwable q() {
        return (Throwable) m.get(this);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new ig("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new jg("Channel was closed") : thQ;
    }

    public final long t() {
        return f.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.d + ',');
        sb.append("data=[");
        int i3 = 0;
        List listA0 = mg.a0(k.get(this), j.get(this), l.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (((ye) obj) != cb.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ye) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((ye) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ye yeVar = (ye) next;
        long j4 = g.get(this);
        long jT = t();
        loop2: while (true) {
            int i4 = cb.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (yeVar.c * ((long) cb.b)) + ((long) i5);
                if (j5 >= jT && j5 >= j4) {
                    break loop2;
                }
                Object objK = yeVar.k(i5);
                Object obj2 = yeVar.f.get(i5 * 2);
                if (objK instanceof nd) {
                    string = (j5 >= j4 || j5 < jT) ? (j5 >= jT || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof ug1) {
                    string = "EB(" + objK + ')';
                } else if (g60.p(objK, cb.f) || g60.p(objK, cb.g)) {
                    string = "resuming_sender";
                } else {
                    if (objK != null && !objK.equals(cb.e) && !objK.equals(cb.i) && !objK.equals(cb.h) && !objK.equals(cb.k) && !objK.equals(cb.j) && !objK.equals(cb.l)) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            yeVar = (ye) yeVar.b();
            if (yeVar == null) {
                break;
            }
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(k81.q(sb)) == ',') {
            g60.u(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean v(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        if (i2 == 2) {
            k(j2 & 1152921504606846975L);
            if (z) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
                    ye yeVarP = (ye) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (t() <= j3) {
                        break;
                    }
                    long j4 = cb.b;
                    long j5 = j3 / j4;
                    if (yeVarP.c != j5 && (yeVarP = p(j5, yeVarP)) == null) {
                        if (((ye) atomicReferenceFieldUpdater.get(this)).c < j5) {
                            break;
                        }
                    } else {
                        yeVarP.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = yeVarP.k(i3);
                            if (objK != null && objK != cb.e) {
                                if (objK != cb.d) {
                                    if (objK != cb.j && objK != cb.l && objK != cb.i && objK != cb.h) {
                                        if (objK != cb.g) {
                                            if (objK == cb.f || j3 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (yeVarP.j(i3, objK, cb.h)) {
                                o();
                                break;
                            }
                        }
                        g.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(z1.l("unexpected close status: ", i2).toString());
            }
            ye yeVarK = k(j2 & 1152921504606846975L);
            ei eiVarJ = null;
            Object objA = null;
            loop0: do {
                for (int i4 = cb.b - 1; -1 < i4; i4--) {
                    long j6 = (yeVarK.c * ((long) cb.b)) + ((long) i4);
                    while (true) {
                        Object objK2 = yeVarK.k(i4);
                        if (objK2 == cb.i) {
                            break loop0;
                        }
                        jr jrVar = cb.d;
                        AtomicReferenceArray atomicReferenceArray = yeVarK.f;
                        ex exVar = this.e;
                        if (objK2 != jrVar) {
                            if (objK2 != cb.e && objK2 != null) {
                                if (!(objK2 instanceof tg1) && !(objK2 instanceof ug1)) {
                                    jr jrVar2 = cb.g;
                                    if (objK2 == jrVar2 || objK2 == cb.f) {
                                        break loop0;
                                    }
                                    if (objK2 != jrVar2) {
                                        break;
                                    }
                                } else {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    tg1 tg1Var = objK2 instanceof ug1 ? ((ug1) objK2).a : (tg1) objK2;
                                    if (yeVarK.j(i4, objK2, cb.l)) {
                                        if (exVar != null) {
                                            eiVarJ = k2.j(exVar, atomicReferenceArray.get(i4 * 2), eiVarJ);
                                        }
                                        objA = yi0.A(objA, tg1Var);
                                        yeVarK.m(i4, null);
                                        yeVarK.h();
                                        break;
                                    }
                                }
                            } else if (yeVarK.j(i4, objK2, cb.l)) {
                                yeVarK.h();
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (yeVarK.j(i4, objK2, cb.l)) {
                                if (exVar != null) {
                                    eiVarJ = k2.j(exVar, atomicReferenceArray.get(i4 * 2), eiVarJ);
                                }
                                yeVarK.m(i4, null);
                                yeVarK.h();
                                break;
                            }
                        }
                    }
                }
                yeVarK = (ye) ((kk) kk.b.get(yeVarK));
            } while (yeVarK != null);
            if (objA != null) {
                if (objA instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objA;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        A((tg1) arrayList.get(size), false);
                    }
                } else {
                    A((tg1) objA, false);
                }
            }
            if (eiVarJ != null) {
                throw eiVarJ;
            }
        }
        return true;
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j2 = h.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void y(long j2, ye yeVar) {
        ye yeVar2;
        ye yeVar3;
        while (yeVar.c < j2 && (yeVar3 = (ye) yeVar.b()) != null) {
            yeVar = yeVar3;
        }
        while (true) {
            if (!yeVar.c() || (yeVar2 = (ye) yeVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
                    s11 s11Var = (s11) atomicReferenceFieldUpdater.get(this);
                    if (s11Var.c >= yeVar.c) {
                        return;
                    }
                    if (!yeVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, s11Var, yeVar)) {
                            if (s11Var.e()) {
                                s11Var.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == s11Var);
                    if (yeVar.e()) {
                        yeVar.d();
                    }
                }
            } else {
                yeVar = yeVar2;
            }
        }
    }

    public final Object z(hl hlVar, Object obj) {
        ei eiVarJ;
        pd pdVar = new pd(1, f60.t(hlVar));
        pdVar.r();
        ex exVar = this.e;
        if (exVar == null || (eiVarJ = k2.j(exVar, obj, null)) == null) {
            pdVar.o(k2.m(s()));
        } else {
            hm.m(eiVarJ, s());
            pdVar.o(k2.m(eiVarJ));
        }
        Object objQ = pdVar.q();
        return objQ == CoroutineSingletons.d ? objQ : ie1.a;
    }
}
