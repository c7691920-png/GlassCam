package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: loaded from: classes.dex */
public final class ul extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(ul.class, "workerCtl$volatile");
    public final ki1 d;
    public final aw0 e;
    public CoroutineScheduler$WorkerState f;
    public long g;
    public long h;
    public int i;
    private volatile int indexInArray;
    public boolean j;
    public final /* synthetic */ vl k;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public ul(vl vlVar, int i) {
        this.k = vlVar;
        setDaemon(true);
        setContextClassLoader(vlVar.getClass().getClassLoader());
        this.d = new ki1();
        this.e = new aw0();
        this.f = CoroutineScheduler$WorkerState.g;
        this.nextParkedWorker = vl.n;
        int iNanoTime = (int) System.nanoTime();
        this.i = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final pa1 a(boolean z) {
        pa1 pa1VarE;
        pa1 pa1VarE2;
        vl vlVar;
        long j;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.f;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.d;
        pa1 pa1Var = null;
        ki1 ki1Var = this.d;
        vl vlVar2 = this.k;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = vl.l;
            do {
                vlVar = this.k;
                j = atomicLongFieldUpdater.get(vlVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    ki1Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ki1.b;
                        pa1 pa1Var2 = (pa1) atomicReferenceFieldUpdater.get(ki1Var);
                        if (pa1Var2 == null || !pa1Var2.e) {
                            int i = ki1.d.get(ki1Var);
                            int i2 = ki1.c.get(ki1Var);
                            while (i != i2 && ki1.e.get(ki1Var) != 0) {
                                i2--;
                                pa1 pa1VarC = ki1Var.c(i2, true);
                                if (pa1VarC != null) {
                                    pa1Var = pa1VarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(ki1Var, pa1Var2, null)) {
                                pa1Var = pa1Var2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(ki1Var) == pa1Var2);
                    }
                    if (pa1Var != null) {
                        return pa1Var;
                    }
                    pa1 pa1Var3 = (pa1) vlVar2.i.d();
                    return pa1Var3 == null ? i(1) : pa1Var3;
                }
            } while (!vl.l.compareAndSet(vlVar, j, j - 4398046511104L));
            this.f = coroutineScheduler$WorkerState2;
        }
        if (z) {
            boolean z2 = d(vlVar2.d * 2) == 0;
            if (z2 && (pa1VarE2 = e()) != null) {
                return pa1VarE2;
            }
            ki1Var.getClass();
            pa1 pa1VarB = (pa1) ki1.b.getAndSet(ki1Var, null);
            if (pa1VarB == null) {
                pa1VarB = ki1Var.b();
            }
            if (pa1VarB != null) {
                return pa1VarB;
            }
            if (!z2 && (pa1VarE = e()) != null) {
                return pa1VarE;
            }
        } else {
            pa1 pa1VarE3 = e();
            if (pa1VarE3 != null) {
                return pa1VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.i;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.i = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final pa1 e() {
        int iD = d(2);
        vl vlVar = this.k;
        if (iD == 0) {
            pa1 pa1Var = (pa1) vlVar.h.d();
            return pa1Var != null ? pa1Var : (pa1) vlVar.i.d();
        }
        pa1 pa1Var2 = (pa1) vlVar.i.d();
        return pa1Var2 != null ? pa1Var2 : (pa1) vlVar.h.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.k.g);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.f;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.d;
        if (z) {
            vl.l.addAndGet(this.k, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.f = coroutineScheduler$WorkerState;
        }
        return z;
    }

    public final pa1 i(int i) {
        pa1 pa1VarC;
        long j;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = vl.l;
        vl vlVar = this.k;
        int i2 = (int) (atomicLongFieldUpdater.get(vlVar) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int iD = d(i2);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            iD++;
            if (iD > i2) {
                iD = 1;
            }
            ul ulVar = (ul) vlVar.j.b(iD);
            if (ulVar != null && ulVar != this) {
                ki1 ki1Var = ulVar.d;
                if (i != 3) {
                    ki1Var.getClass();
                    int i4 = ki1.d.get(ki1Var);
                    int i5 = ki1.c.get(ki1Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 == i5 || (z && ki1.e.get(ki1Var) == 0)) {
                            pa1VarC = null;
                            break;
                        }
                        int i6 = i4 + 1;
                        pa1VarC = ki1Var.c(i4, z);
                        if (pa1VarC != null) {
                            break;
                        }
                        i4 = i6;
                    }
                } else {
                    pa1VarC = ki1Var.b();
                }
                aw0 aw0Var = this.e;
                if (pa1VarC != null) {
                    aw0Var.d = pa1VarC;
                    j2 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ki1.b;
                        pa1 pa1Var = (pa1) atomicReferenceFieldUpdater.get(ki1Var);
                        j = -2;
                        if (pa1Var == null) {
                            break;
                        }
                        if (((pa1Var.e ? 1 : 2) & i) == 0) {
                            break;
                        }
                        ra1.f.getClass();
                        long jNanoTime = System.nanoTime() - pa1Var.d;
                        long j3 = ra1.b;
                        if (jNanoTime < j3) {
                            j = j3 - jNanoTime;
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(ki1Var, pa1Var, null)) {
                                aw0Var.d = pa1Var;
                                j = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(ki1Var) == pa1Var);
                    }
                    j2 = j;
                }
                if (j2 == -1) {
                    pa1 pa1Var2 = (pa1) aw0Var.d;
                    aw0Var.d = null;
                    return pa1Var2;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.h = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        loop0: while (true) {
            boolean z3 = z2;
            while (true) {
                vl vlVar = this.k;
                vlVar.getClass();
                if (vl.m.get(vlVar) == 0) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.f;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.h;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    pa1 pa1VarA = a(this.j);
                    long j = -2097152;
                    if (pa1VarA != null) {
                        this.h = 0L;
                        this.g = 0L;
                        if (this.f == CoroutineScheduler$WorkerState.f) {
                            this.f = CoroutineScheduler$WorkerState.e;
                        }
                        boolean z4 = pa1VarA.e;
                        vl vlVar2 = this.k;
                        if (!z4) {
                            vlVar2.getClass();
                            try {
                                pa1VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(CoroutineScheduler$WorkerState.e) && !vlVar2.f() && !vlVar2.e(vl.l.get(vlVar2))) {
                            vlVar2.f();
                        }
                        vlVar2.getClass();
                        try {
                            pa1VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        vl.l.addAndGet(vlVar2, -2097152L);
                        if (this.f == coroutineScheduler$WorkerState2) {
                            break;
                        }
                        this.f = CoroutineScheduler$WorkerState.g;
                        break;
                    }
                    this.j = z2;
                    if (this.h == 0) {
                        Object obj = this.nextParkedWorker;
                        jr jrVar = vl.n;
                        if (obj != jrVar ? true : z2) {
                            l.set(this, -1);
                            while (this.nextParkedWorker != vl.n) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                vl vlVar3 = this.k;
                                vlVar3.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = vl.m;
                                if (atomicIntegerFieldUpdater2.get(vlVar3) != 0) {
                                    break;
                                }
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.f;
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.h;
                                if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                    break;
                                }
                                h(CoroutineScheduler$WorkerState.f);
                                Thread.interrupted();
                                if (this.g == 0) {
                                    this.g = System.nanoTime() + this.k.f;
                                }
                                LockSupport.parkNanos(this.k.f);
                                if (System.nanoTime() - this.g >= 0) {
                                    this.g = 0L;
                                    vl vlVar4 = this.k;
                                    synchronized (vlVar4.j) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(vlVar4) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = vl.l;
                                                if (((int) (atomicLongFieldUpdater.get(vlVar4) & 2097151)) > vlVar4.d && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i = this.indexInArray;
                                                    z = false;
                                                    f(0);
                                                    vlVar4.d(this, i, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(vlVar4) & 2097151);
                                                    if (andDecrement != i) {
                                                        Object objB = vlVar4.j.b(andDecrement);
                                                        g60.s(objB);
                                                        ul ulVar = (ul) objB;
                                                        vlVar4.j.c(i, ulVar);
                                                        ulVar.f(i);
                                                        vlVar4.d(ulVar, andDecrement, i);
                                                    }
                                                    vlVar4.j.c(andDecrement, null);
                                                    this.f = coroutineScheduler$WorkerState4;
                                                }
                                            }
                                            z = false;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                z2 = z;
                            }
                        } else {
                            vl vlVar5 = this.k;
                            vlVar5.getClass();
                            if (this.nextParkedWorker == jrVar) {
                                while (true) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = vl.k;
                                    long j2 = atomicLongFieldUpdater2.get(vlVar5);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = vlVar5.j.b((int) (j2 & 2097151));
                                    if (atomicLongFieldUpdater2.compareAndSet(vlVar5, j2, ((2097152 + j2) & j) | ((long) i2))) {
                                        break;
                                    } else {
                                        j = -2097152;
                                    }
                                }
                            }
                        }
                        z2 = z2;
                    } else {
                        if (z3) {
                            h(CoroutineScheduler$WorkerState.f);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.h);
                            this.h = 0L;
                            break;
                        }
                        z3 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(CoroutineScheduler$WorkerState.h);
    }
}
