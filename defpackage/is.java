package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class is extends js implements ln {
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(is.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(is.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(is.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // defpackage.js
    public void B() {
        gs gsVarB;
        ac1.a.set(null);
        l.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            jr jrVar = od1.f;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, jrVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof ce0) {
                ((ce0) obj).b();
                break;
            } else {
                if (obj == jrVar) {
                    break;
                }
                ce0 ce0Var = new ce0(8, true);
                ce0Var.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, ce0Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (y() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            hs hsVar = (hs) k.get(this);
            if (hsVar == null) {
                return;
            }
            synchronized (hsVar) {
                gsVarB = cc1.b.get(hsVar) > 0 ? hsVar.b(0) : null;
            }
            if (gsVarB == null) {
                return;
            } else {
                A(jNanoTime, gsVarB);
            }
        }
    }

    public void C(Runnable runnable) {
        D();
        if (!E(runnable)) {
            rm.m.C(runnable);
            return;
        }
        Thread threadO = o();
        if (Thread.currentThread() != threadO) {
            LockSupport.unpark(threadO);
        }
    }

    public final void D() {
        gs gsVarB;
        hs hsVar = (hs) k.get(this);
        if (hsVar == null || cc1.b.get(hsVar) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (hsVar) {
                try {
                    gs[] gsVarArr = hsVar.a;
                    gsVarB = null;
                    gs gsVar = gsVarArr != null ? gsVarArr[0] : null;
                    if (gsVar != null) {
                        gsVarB = ((jNanoTime - gsVar.d) > 0L ? 1 : ((jNanoTime - gsVar.d) == 0L ? 0 : -1)) >= 0 ? E(gsVar) : false ? hsVar.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (gsVarB != null);
    }

    public final boolean E(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (l.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof ce0)) {
                if (obj == od1.f) {
                    return false;
                }
                ce0 ce0Var = new ce0(8, true);
                ce0Var.a((Runnable) obj);
                ce0Var.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ce0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            ce0 ce0Var2 = (ce0) obj;
            int iA = ce0Var2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                ce0 ce0VarC = ce0Var2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ce0VarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean F() {
        b8 b8Var = this.h;
        if (!(b8Var != null ? b8Var.isEmpty() : true)) {
            return false;
        }
        hs hsVar = (hs) k.get(this);
        if (hsVar != null && cc1.b.get(hsVar) != 0) {
            return false;
        }
        Object obj = j.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof ce0) {
            long j2 = ce0.f.get((ce0) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == od1.f) {
            return true;
        }
        return false;
    }

    public final void G(long j2, gs gsVar) {
        int iB;
        Thread threadO;
        boolean z = l.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        gs gsVar2 = null;
        if (z) {
            iB = 1;
        } else {
            hs hsVar = (hs) atomicReferenceFieldUpdater.get(this);
            if (hsVar == null) {
                hs hsVar2 = new hs();
                hsVar2.c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, hsVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                g60.s(obj);
                hsVar = (hs) obj;
            }
            iB = gsVar.b(j2, hsVar, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                A(j2, gsVar);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        hs hsVar3 = (hs) atomicReferenceFieldUpdater.get(this);
        if (hsVar3 != null) {
            synchronized (hsVar3) {
                gs[] gsVarArr = hsVar3.a;
                gsVar2 = gsVarArr != null ? gsVarArr[0] : null;
            }
        }
        if (gsVar2 != gsVar || Thread.currentThread() == (threadO = o())) {
            return;
        }
        LockSupport.unpark(threadO);
    }

    @Override // defpackage.ln
    public final void d(long j2, pd pdVar) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2;
        }
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            fs fsVar = new fs(this, j3 + jNanoTime, pdVar);
            G(jNanoTime, fsVar);
            pdVar.u(new ld(2, fsVar));
        }
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        C(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #0 {, blocks: (B:51:0x009a, B:53:0x009e), top: B:68:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.js
    public final long y() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        jr jrVar;
        Runnable runnable;
        hs hsVar;
        gs gsVar;
        long jNanoTime;
        if (z()) {
            return 0L;
        }
        D();
        loop0: while (true) {
            atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            jrVar = od1.f;
            if (obj != null) {
                if (obj instanceof ce0) {
                    ce0 ce0Var = (ce0) obj;
                    Object objD = ce0Var.d();
                    if (objD != ce0.g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    ce0 ce0VarC = ce0Var.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ce0VarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != jrVar) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        b8 b8Var = this.h;
        if (((b8Var == null || b8Var.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        if (obj2 == null) {
            hsVar = (hs) k.get(this);
            if (hsVar != null) {
                synchronized (hsVar) {
                    gs[] gsVarArr = hsVar.a;
                    gsVar = gsVarArr != null ? gsVarArr[0] : null;
                }
                if (gsVar != null) {
                    jNanoTime = gsVar.d - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof ce0) {
            long j2 = ce0.f.get((ce0) obj2);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            hsVar = (hs) k.get(this);
            if (hsVar != null) {
                synchronized (hsVar) {
                    gs[] gsVarArr2 = hsVar.a;
                    if (gsVarArr2 != null) {
                    }
                    if (gsVar != null) {
                        jNanoTime = gsVar.d - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != jrVar) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }
}
