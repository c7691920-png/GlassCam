package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class um0 extends l21 implements sm0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(um0.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public um0(boolean z) {
        super(z ? 1 : 0);
        this.owner$volatile = z ? null : vi1.d;
    }

    public final Object c(Object obj, il ilVar) {
        int i;
        char c;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l21.f;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                c = 0;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                if (i2 <= 0) {
                    if (obj != null) {
                        while (Math.max(atomicIntegerFieldUpdater.get(this), 0) == 0) {
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != vi1.d) {
                                if (obj2 != obj) {
                                    c = 2;
                                    break;
                                }
                                c = 1;
                                break;
                            }
                        }
                        if (c == 1) {
                            c = 2;
                            break;
                        }
                        if (c != 2) {
                        }
                    }
                    c = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    break;
                }
            }
        }
        ie1 ie1Var = ie1.a;
        if (c == 0) {
            return ie1Var;
        }
        if (c != 1) {
            if (c != 2) {
                throw new IllegalStateException("unexpected");
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        pd pdVarO = hm.O(f60.t(ilVar));
        try {
            a(new tm0(this, pdVarO, obj));
            Object objQ = pdVarO.q();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
            if (objQ != coroutineSingletons) {
                objQ = ie1Var;
            }
            return objQ == coroutineSingletons ? objQ : ie1Var;
        } catch (Throwable th) {
            pdVarO.A();
            throw th;
        }
    }

    public final void d(Object obj) {
        while (Math.max(l21.f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            jr jrVar = vi1.d;
            if (obj2 != jrVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, jrVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(hm.M(this));
        sb.append("[isLocked=");
        sb.append(Math.max(l21.f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
