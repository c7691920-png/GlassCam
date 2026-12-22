package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class l21 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l21.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(l21.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(l21.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(l21.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(l21.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final od a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public l21(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        n21 n21Var = new n21(0L, null, 2);
        this.head$volatile = n21Var;
        this.tail$volatile = n21Var;
        this._availablePermits$volatile = 1 - i;
        this.a = new od(1, this);
    }

    public final void a(tm0 tm0Var) {
        Object objG;
        j21 j21Var;
        long j;
        while (true) {
            int andDecrement = f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = ie1.a;
                hx hxVar = this.a;
                if (andDecrement > 0) {
                    tm0Var.w(obj, hxVar);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                n21 n21Var = (n21) atomicReferenceFieldUpdater.get(this);
                long andIncrement = e.getAndIncrement(this);
                j21 j21Var2 = j21.l;
                long j2 = andIncrement / ((long) m21.f);
                while (true) {
                    objG = g60.G(n21Var, j2, j21Var2);
                    if (go0.h(objG)) {
                        break;
                    }
                    s11 s11VarG = go0.g(objG);
                    while (true) {
                        s11 s11Var = (s11) atomicReferenceFieldUpdater.get(this);
                        j21Var = j21Var2;
                        j = j2;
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
                        j21Var2 = j21Var;
                        j2 = j;
                    }
                    j21Var2 = j21Var;
                    j2 = j;
                }
                n21 n21Var2 = (n21) go0.g(objG);
                int i = (int) (andIncrement % ((long) m21.f));
                AtomicReferenceArray atomicReferenceArray = n21Var2.e;
                do {
                    if (atomicReferenceArray.compareAndSet(i, null, tm0Var)) {
                        tm0Var.a(n21Var2, i);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == null);
                jr jrVar = m21.b;
                jr jrVar2 = m21.c;
                do {
                    if (atomicReferenceArray.compareAndSet(i, jrVar, jrVar2)) {
                        tm0Var.w(obj, hxVar);
                        return;
                    }
                } while (atomicReferenceArray.get(i) == jrVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    public final void b() {
        boolean z;
        int i;
        Object objG;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z = true;
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            n21 n21Var = (n21) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = c.getAndIncrement(this);
            long j = andIncrement2 / ((long) m21.f);
            k21 k21Var = k21.l;
            while (true) {
                objG = g60.G(n21Var, j, k21Var);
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
            n21 n21Var2 = (n21) go0.g(objG);
            n21Var2.a();
            boolean z2 = false;
            if (n21Var2.c > j) {
                z = false;
            } else {
                int i2 = (int) (andIncrement2 % ((long) m21.f));
                jr jrVar = m21.b;
                AtomicReferenceArray atomicReferenceArray = n21Var2.e;
                Object andSet = atomicReferenceArray.getAndSet(i2, jrVar);
                if (andSet == null) {
                    int i3 = m21.a;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            jr jrVar2 = m21.b;
                            jr jrVar3 = m21.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i2, jrVar2, jrVar3)) {
                                    z2 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i2) == jrVar2);
                            z = true ^ z2;
                            break;
                        }
                        if (atomicReferenceArray.get(i2) == m21.c) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (andSet == m21.e) {
                    z = false;
                } else {
                    if (!(andSet instanceof nd)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    nd ndVar = (nd) andSet;
                    jr jrVarY = ndVar.y(ie1.a, this.a);
                    if (jrVarY != null) {
                        ndVar.B(jrVarY);
                    } else {
                        z = false;
                    }
                }
            }
        } while (!z);
    }
}
