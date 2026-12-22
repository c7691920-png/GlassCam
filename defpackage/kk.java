package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class kk {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(kk.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(kk.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public kk(s11 s11Var) {
        this._prev$volatile = s11Var;
    }

    public final void a() {
        b.set(this, null);
    }

    public final kk b() {
        Object obj = a.get(this);
        if (obj == g60.b) {
            return null;
        }
        return (kk) obj;
    }

    public abstract boolean c();

    public final void d() {
        kk kkVarB;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            kk kkVar = (kk) atomicReferenceFieldUpdater.get(this);
            while (kkVar != null && kkVar.c()) {
                kkVar = (kk) atomicReferenceFieldUpdater.get(kkVar);
            }
            kk kkVarB2 = b();
            g60.s(kkVarB2);
            while (kkVarB2.c() && (kkVarB = kkVarB2.b()) != null) {
                kkVarB2 = kkVarB;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(kkVarB2);
                kk kkVar2 = ((kk) obj) == null ? null : kkVar;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(kkVarB2, obj, kkVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(kkVarB2) != obj) {
                    }
                }
            }
            if (kkVar != null) {
                a.set(kkVar, kkVarB2);
            }
            if (!kkVarB2.c() || kkVarB2.b() == null) {
                if (kkVar == null || !kkVar.c()) {
                    return;
                }
            }
        }
    }
}
