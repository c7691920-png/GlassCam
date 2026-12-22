package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class k51 {
    public static final AtomicInteger a = new AtomicInteger(1);
    public static final ms b;

    static {
        vi1.H(new lb(2));
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new rf(6));
        g60.u(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        g60.u(Executors.newFixedThreadPool(2, new rf(7)), "newFixedThreadPool(...)");
        b = new ms(executorServiceNewSingleThreadExecutor);
        kw kwVar = new kw(d2.t, 1);
        u81 u81Var = new u81(null);
        fn fnVar = mo.a;
        wi0.g(g60.R(u81Var, zm.f).u(kwVar));
    }
}
