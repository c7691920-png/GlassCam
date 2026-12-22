package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends od1 {
    public final AtomicReferenceFieldUpdater l;
    public final AtomicReferenceFieldUpdater m;
    public final AtomicReferenceFieldUpdater n;
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;

    public d0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.l = atomicReferenceFieldUpdater;
        this.m = atomicReferenceFieldUpdater2;
        this.n = atomicReferenceFieldUpdater3;
        this.o = atomicReferenceFieldUpdater4;
        this.p = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.od1
    public final void O(f0 f0Var, f0 f0Var2) {
        this.m.lazySet(f0Var, f0Var2);
    }

    @Override // defpackage.od1
    public final void P(f0 f0Var, Thread thread) {
        this.l.lazySet(f0Var, thread);
    }

    @Override // defpackage.od1
    public final boolean x(g0 g0Var, c0 c0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c0 c0Var2 = c0.b;
        do {
            atomicReferenceFieldUpdater = this.o;
            if (atomicReferenceFieldUpdater.compareAndSet(g0Var, c0Var, c0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g0Var) == c0Var);
        return false;
    }

    @Override // defpackage.od1
    public final boolean y(g0 g0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.p;
            if (atomicReferenceFieldUpdater.compareAndSet(g0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g0Var) == obj);
        return false;
    }

    @Override // defpackage.od1
    public final boolean z(g0 g0Var, f0 f0Var, f0 f0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.n;
            if (atomicReferenceFieldUpdater.compareAndSet(g0Var, f0Var, f0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g0Var) == f0Var);
        return false;
    }
}
