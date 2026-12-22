package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class ae0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ae0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new ce0(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            ce0 ce0Var = (ce0) atomicReferenceFieldUpdater.get(this);
            int iA = ce0Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                ce0 ce0VarC = ce0Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, ce0Var, ce0VarC) && atomicReferenceFieldUpdater.get(this) == ce0Var) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            ce0 ce0Var = (ce0) atomicReferenceFieldUpdater.get(this);
            if (ce0Var.b()) {
                return;
            }
            ce0 ce0VarC = ce0Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ce0Var, ce0VarC) && atomicReferenceFieldUpdater.get(this) == ce0Var) {
            }
        }
    }

    public final int c() {
        ce0 ce0Var = (ce0) a.get(this);
        ce0Var.getClass();
        long j = ce0.f.get(ce0Var);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            ce0 ce0Var = (ce0) atomicReferenceFieldUpdater.get(this);
            Object objD = ce0Var.d();
            if (objD != ce0.g) {
                return objD;
            }
            ce0 ce0VarC = ce0Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ce0Var, ce0VarC) && atomicReferenceFieldUpdater.get(this) == ce0Var) {
            }
        }
    }
}
