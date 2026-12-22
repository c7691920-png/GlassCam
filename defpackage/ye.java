package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class ye extends s11 {
    public final ab e;
    public final /* synthetic */ AtomicReferenceArray f;

    public ye(long j, ye yeVar, ab abVar, int i) {
        super(j, yeVar, i);
        this.e = abVar;
        this.f = new AtomicReferenceArray(cb.b * 2);
    }

    @Override // defpackage.s11
    public final int f() {
        return cb.b;
    }

    @Override // defpackage.s11
    public final void g(int i, pl plVar) {
        ab abVar;
        int i2 = cb.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.f.get(i * 2);
        while (true) {
            Object objK = k(i);
            boolean z2 = objK instanceof tg1;
            abVar = this.e;
            if (z2 || (objK instanceof ug1)) {
                if (j(i, objK, z ? cb.j : cb.k)) {
                    m(i, null);
                    l(i, !z);
                    if (z) {
                        g60.s(abVar);
                        ex exVar = abVar.e;
                        if (exVar != null) {
                            k2.i(exVar, obj, plVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objK == cb.j || objK == cb.k) {
                    break;
                }
                if (objK != cb.g && objK != cb.f) {
                    if (objK == cb.i || objK == cb.d || objK == cb.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i, null);
        if (z) {
            g60.s(abVar);
            ex exVar2 = abVar.e;
            if (exVar2 != null) {
                k2.i(exVar2, obj, plVar);
            }
        }
    }

    public final boolean j(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f;
        int i2 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i) {
        return this.f.get((i * 2) + 1);
    }

    public final void l(int i, boolean z) {
        if (z) {
            ab abVar = this.e;
            g60.s(abVar);
            abVar.F((this.c * ((long) cb.b)) + ((long) i));
        }
        h();
    }

    public final void m(int i, Object obj) {
        this.f.set(i * 2, obj);
    }

    public final void n(int i, jr jrVar) {
        this.f.set((i * 2) + 1, jrVar);
    }
}
