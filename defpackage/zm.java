package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zm extends ls implements Executor {
    public static final zm f = new zm();
    public static final rl g;

    static {
        je1 je1Var = je1.f;
        int i = m91.a;
        if (64 >= i) {
            i = 64;
        }
        g = je1Var.j(null, en0.D(i, 0, 0, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(or.d, runnable);
    }

    @Override // defpackage.rl
    public final void f(pl plVar, Runnable runnable) {
        g.f(plVar, runnable);
    }

    @Override // defpackage.rl
    public final String toString() {
        return "Dispatchers.IO";
    }
}
