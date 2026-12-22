package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class o60 extends w60 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(o60.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final a3 h;

    public o60(a3 a3Var) {
        this.h = a3Var;
    }

    @Override // defpackage.w60
    public final boolean k() {
        return true;
    }

    @Override // defpackage.w60
    public final void l(Throwable th) {
        if (i.compareAndSet(this, 0, 1)) {
            this.h.g(th);
        }
    }
}
