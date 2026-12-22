package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class zd0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(zd0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(zd0.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(zd0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean e(zd0 zd0Var, int i) {
        while (true) {
            zd0 zd0VarF = f();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            if (zd0VarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    zd0VarF = (zd0) obj;
                    if (!zd0VarF.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(zd0VarF);
                }
            }
            if (zd0VarF instanceof qd0) {
                return (((qd0) zd0VarF).g & i) == 0 && zd0VarF.e(zd0Var, i);
            }
            atomicReferenceFieldUpdater.set(zd0Var, zd0VarF);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d;
            atomicReferenceFieldUpdater2.set(zd0Var, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(zd0VarF, this, zd0Var)) {
                    zd0Var.g(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(zd0VarF) == this);
        }
    }

    public final zd0 f() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = e;
            zd0 zd0Var = (zd0) atomicReferenceFieldUpdater2.get(this);
            zd0 zd0Var2 = zd0Var;
            while (true) {
                zd0 zd0Var3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = d;
                    obj = atomicReferenceFieldUpdater.get(zd0Var2);
                    if (obj == this) {
                        if (zd0Var == zd0Var2) {
                            return zd0Var2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, zd0Var, zd0Var2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != zd0Var) {
                                break;
                            }
                        }
                        return zd0Var2;
                    }
                    if (i()) {
                        return null;
                    }
                    if (!(obj instanceof iw0)) {
                        g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        zd0Var3 = zd0Var2;
                        zd0Var2 = (zd0) obj;
                    } else {
                        if (zd0Var3 != null) {
                            break;
                        }
                        zd0Var2 = (zd0) atomicReferenceFieldUpdater2.get(zd0Var2);
                    }
                }
                zd0 zd0Var4 = ((iw0) obj).a;
                while (!atomicReferenceFieldUpdater.compareAndSet(zd0Var3, zd0Var2, zd0Var4)) {
                    if (atomicReferenceFieldUpdater.get(zd0Var3) != zd0Var2) {
                        break;
                    }
                }
                zd0Var2 = zd0Var3;
            }
        }
    }

    public final void g(zd0 zd0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            zd0 zd0Var2 = (zd0) atomicReferenceFieldUpdater.get(zd0Var);
            if (d.get(this) != zd0Var) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(zd0Var, zd0Var2, this)) {
                    if (i()) {
                        zd0Var.f();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(zd0Var) == zd0Var2);
        }
    }

    public final zd0 h() {
        zd0 zd0Var;
        Object obj = d.get(this);
        iw0 iw0Var = obj instanceof iw0 ? (iw0) obj : null;
        if (iw0Var != null && (zd0Var = iw0Var.a) != null) {
            return zd0Var;
        }
        g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (zd0) obj;
    }

    public boolean i() {
        return d.get(this) instanceof iw0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        sb.append(new na0(1, i, hm.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        sb.append('@');
        sb.append(hm.M(this));
        return sb.toString();
    }
}
