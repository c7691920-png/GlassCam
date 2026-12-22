package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class qk implements q21 {
    public final AtomicReference a;

    public qk(v21 v21Var) {
        this.a = new AtomicReference(v21Var);
    }

    @Override // defpackage.q21
    public final Iterator iterator() {
        q21 q21Var = (q21) this.a.getAndSet(null);
        if (q21Var != null) {
            return q21Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
