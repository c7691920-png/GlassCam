package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q71 extends j0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.j0
    public final boolean a(i0 i0Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(od1.j);
        return true;
    }

    @Override // defpackage.j0
    public final hl[] b(i0 i0Var) {
        this.a.set(null);
        return wi0.a;
    }
}
