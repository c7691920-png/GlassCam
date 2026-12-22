package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class gs implements Runnable, Comparable, to {
    private volatile Object _heap;
    public long d;
    public int e;

    @Override // defpackage.to
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                jr jrVar = od1.e;
                if (obj == jrVar) {
                    return;
                }
                hs hsVar = obj instanceof hs ? (hs) obj : null;
                if (hsVar != null) {
                    synchronized (hsVar) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof cc1 ? (cc1) obj2 : null) != null) {
                            hsVar.b(this.e);
                        }
                    }
                }
                this._heap = jrVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, hs hsVar, is isVar) {
        synchronized (this) {
            if (this._heap == od1.e) {
                return 2;
            }
            synchronized (hsVar) {
                try {
                    gs[] gsVarArr = hsVar.a;
                    gs gsVar = gsVarArr != null ? gsVarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = is.j;
                    isVar.getClass();
                    if (is.l.get(isVar) != 0) {
                        return 1;
                    }
                    if (gsVar == null) {
                        hsVar.c = j;
                    } else {
                        long j2 = gsVar.d;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - hsVar.c > 0) {
                            hsVar.c = j;
                        }
                    }
                    long j3 = this.d;
                    long j4 = hsVar.c;
                    if (j3 - j4 < 0) {
                        this.d = j4;
                    }
                    hsVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.d - ((gs) obj).d;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(hs hsVar) {
        if (this._heap == od1.e) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = hsVar;
    }

    public String toString() {
        return "Delayed[nanos=" + this.d + ']';
    }
}
