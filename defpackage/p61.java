package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p61 {
    public final s70 a;
    public boolean c;
    public w00 g;
    public o61 h;
    public final AtomicReference b = new AtomicReference(null);
    public final n d = new n(7, this);
    public final k61 e = new k61(1, this);
    public final lm0 f = new lm0(new o61[16]);
    public long i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public p61(ex exVar) {
        this.a = (s70) exVar;
    }

    public static final boolean a(p61 p61Var) {
        boolean z;
        Set set;
        synchronized (p61Var.f) {
            z = p61Var.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = p61Var.b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        hm.w("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z2;
            }
            synchronized (p61Var.f) {
                lm0 lm0Var = p61Var.f;
                int i = lm0Var.f;
                if (i > 0) {
                    Object[] objArr = lm0Var.d;
                    int i2 = 0;
                    do {
                        z2 = ((o61) objArr[i2]).b(set2) || z2;
                        i2++;
                    } while (i2 < i);
                }
            }
        }
    }

    public final void b() {
        n nVar = this.d;
        p7 p7Var = x51.a;
        x51.f(yz0.u);
        synchronized (x51.b) {
            x51.g = lg.o0((List) x51.g, nVar);
        }
        this.g = new w00((gx) nVar);
    }
}
