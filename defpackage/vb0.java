package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class vb0 extends rl implements ln {
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(vb0.class, "runningWorkers$volatile");
    public final /* synthetic */ ln f;
    public final rl g;
    public final int h;
    public final String i;
    public final ae0 j;
    public final Object k;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public vb0(rl rlVar, int i, String str) {
        ln lnVar = rlVar instanceof ln ? (ln) rlVar : null;
        this.f = lnVar == null ? sm.a : lnVar;
        this.g = rlVar;
        this.h = i;
        this.i = str;
        this.j = new ae0();
        this.k = new Object();
    }

    @Override // defpackage.ln
    public final void d(long j, pd pdVar) {
        this.f.d(j, pdVar);
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        boolean z;
        Runnable runnableM;
        this.j.a(runnable);
        if (l.get(this) < this.h) {
            synchronized (this.k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
                if (atomicIntegerFieldUpdater.get(this) >= this.h) {
                    z = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z = true;
                }
            }
            if (!z || (runnableM = m()) == null) {
                return;
            }
            this.g.f(this, new q30(this, runnableM, 1));
        }
    }

    public final Runnable m() {
        while (true) {
            Runnable runnable = (Runnable) this.j.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.j.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.rl
    public final String toString() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        return this.g + ".limitedParallelism(" + this.h + ')';
    }
}
