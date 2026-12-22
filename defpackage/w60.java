package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class w60 extends zd0 implements to, s40 {
    public a70 g;

    @Override // defpackage.to
    public final void a() {
        a70 a70VarJ = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a70.d;
            Object obj = atomicReferenceFieldUpdater.get(a70VarJ);
            if (obj instanceof w60) {
                if (obj != this) {
                    return;
                }
                lr lrVar = f60.q;
                while (!atomicReferenceFieldUpdater.compareAndSet(a70VarJ, obj, lrVar)) {
                    if (atomicReferenceFieldUpdater.get(a70VarJ) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof s40) || ((s40) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = zd0.d;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof iw0) {
                    zd0 zd0Var = ((iw0) obj2).a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                g60.t(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                zd0 zd0Var2 = (zd0) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = zd0.f;
                iw0 iw0Var = (iw0) atomicReferenceFieldUpdater3.get(zd0Var2);
                if (iw0Var == null) {
                    iw0Var = new iw0(zd0Var2);
                    atomicReferenceFieldUpdater3.set(zd0Var2, iw0Var);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, iw0Var)) {
                        zd0Var2.f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @Override // defpackage.s40
    public final boolean b() {
        return true;
    }

    @Override // defpackage.s40
    public final xn0 d() {
        return null;
    }

    public r60 getParent() {
        return j();
    }

    public final a70 j() {
        a70 a70Var = this.g;
        if (a70Var != null) {
            return a70Var;
        }
        g60.b0("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // defpackage.zd0
    public final String toString() {
        return getClass().getSimpleName() + '@' + hm.M(this) + "[job@" + hm.M(j()) + ']';
    }
}
