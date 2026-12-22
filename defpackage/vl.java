package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: loaded from: classes.dex */
public final class vl implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater k = AtomicLongFieldUpdater.newUpdater(vl.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(vl.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater m = AtomicIntegerFieldUpdater.newUpdater(vl.class, "_isTerminated$volatile");
    public static final jr n = new jr("NOT_IN_STACK", 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public final u20 h;
    public final u20 i;
    public final zw0 j;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public vl(int i, int i2, long j, String str) {
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = str;
        if (i < 1) {
            throw new IllegalArgumentException(z1.m("Core pool size ", i, " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(z1.n("Max pool size ", i2, " should be greater than or equals to core pool size ", i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(z1.m("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.h = new u20();
        this.i = new u20();
        this.j = new zw0((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void c(vl vlVar, Runnable runnable, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        vlVar.b(runnable, false, z);
    }

    public final int a() {
        synchronized (this.j) {
            try {
                if (m.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = l;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.d) {
                    return 0;
                }
                if (i >= this.e) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.j.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ul ulVar = new ul(this, i3);
                this.j.c(i3, ulVar);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                ulVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z, boolean z2) {
        pa1 qa1Var;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        ra1.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof pa1) {
            qa1Var = (pa1) runnable;
            qa1Var.d = jNanoTime;
            qa1Var.e = z;
        } else {
            qa1Var = new qa1(runnable, jNanoTime, z);
        }
        boolean z3 = qa1Var.e;
        AtomicLongFieldUpdater atomicLongFieldUpdater = l;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        ul ulVar = threadCurrentThread instanceof ul ? (ul) threadCurrentThread : null;
        if (ulVar == null || !g60.p(ulVar.k, this)) {
            ulVar = null;
        }
        if (ulVar != null && (coroutineScheduler$WorkerState = ulVar.f) != CoroutineScheduler$WorkerState.h && (qa1Var.e || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.e)) {
            ulVar.j = true;
            ki1 ki1Var = ulVar.d;
            if (z2) {
                qa1Var = ki1Var.a(qa1Var);
            } else {
                ki1Var.getClass();
                pa1 pa1Var = (pa1) ki1.b.getAndSet(ki1Var, qa1Var);
                qa1Var = pa1Var == null ? null : ki1Var.a(pa1Var);
            }
        }
        if (qa1Var != null) {
            if (!(qa1Var.e ? this.i.a(qa1Var) : this.h.a(qa1Var))) {
                throw new RejectedExecutionException(z1.p(new StringBuilder(), this.g, " was terminated"));
            }
        }
        boolean z4 = z2 && ulVar != null;
        if (z3) {
            if (z4 || f() || e(jAddAndGet)) {
                return;
            }
            f();
            return;
        }
        if (z4 || f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        pa1 pa1VarA;
        if (m.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            ul ulVar = threadCurrentThread instanceof ul ? (ul) threadCurrentThread : null;
            if (ulVar == null || !g60.p(ulVar.k, this)) {
                ulVar = null;
            }
            synchronized (this.j) {
                i = (int) (l.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.j.b(i2);
                    g60.s(objB);
                    ul ulVar2 = (ul) objB;
                    if (ulVar2 != ulVar) {
                        while (ulVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(ulVar2);
                            ulVar2.join(10000L);
                        }
                        ki1 ki1Var = ulVar2.d;
                        u20 u20Var = this.i;
                        ki1Var.getClass();
                        pa1 pa1Var = (pa1) ki1.b.getAndSet(ki1Var, null);
                        if (pa1Var != null) {
                            u20Var.a(pa1Var);
                        }
                        while (true) {
                            pa1 pa1VarB = ki1Var.b();
                            if (pa1VarB == null) {
                                break;
                            } else {
                                u20Var.a(pa1VarB);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.i.b();
            this.h.b();
            while (true) {
                if (ulVar != null) {
                    pa1VarA = ulVar.a(true);
                    if (pa1VarA == null) {
                        pa1VarA = (pa1) this.h.d();
                        if (pa1VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    pa1VarA = (pa1) this.h.d();
                    if (pa1VarA == null && (pa1VarA = (pa1) this.i.d()) == null) {
                        break;
                    }
                }
                try {
                    pa1VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (ulVar != null) {
                ulVar.h(CoroutineScheduler$WorkerState.h);
            }
            k.set(this, 0L);
            l.set(this, 0L);
        }
    }

    public final void d(ul ulVar, int i, int i2) {
        while (true) {
            long j = k.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = ulVar.c();
                    while (true) {
                        if (objC == n) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        ul ulVar2 = (ul) objC;
                        int iB = ulVar2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = ulVar2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (k.compareAndSet(this, j, ((long) i3) | j2)) {
                    return;
                }
            }
        }
    }

    public final boolean e(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.d;
        if (i < i2) {
            int iA = a();
            if (iA == 1 && i2 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, false, 6);
    }

    public final boolean f() {
        jr jrVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k;
            long j = atomicLongFieldUpdater.get(this);
            ul ulVar = (ul) this.j.b((int) (2097151 & j));
            if (ulVar == null) {
                ulVar = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = ulVar.c();
                while (true) {
                    jrVar = n;
                    if (objC == jrVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    ul ulVar2 = (ul) objC;
                    iB = ulVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = ulVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j2 | ((long) iB))) {
                    ulVar.g(jrVar);
                }
            }
            if (ulVar == null) {
                return false;
            }
            if (ul.l.compareAndSet(ulVar, -1, 0)) {
                LockSupport.unpark(ulVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        zw0 zw0Var = this.j;
        int iA = zw0Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            ul ulVar = (ul) zw0Var.b(i6);
            if (ulVar != null) {
                ki1 ki1Var = ulVar.d;
                ki1Var.getClass();
                int i7 = ki1.b.get(ki1Var) != null ? (ki1.c.get(ki1Var) - ki1.d.get(ki1Var)) + 1 : ki1.c.get(ki1Var) - ki1.d.get(ki1Var);
                int iOrdinal = ulVar.f.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new ei();
                    }
                    i5++;
                }
            }
        }
        long j = l.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.g);
        sb4.append('@');
        sb4.append(hm.M(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.d;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.e);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.h.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.i.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
