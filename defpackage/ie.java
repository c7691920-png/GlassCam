package defpackage;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ie implements Closeable {
    public final rl d;
    public final rl e;
    public final rl f;
    public final gl g;
    public final p71 h;

    public ie() {
        AtomicInteger atomicInteger = k51.a;
        fn fnVar = mo.a;
        zm zmVar = zm.f;
        fn fnVar2 = mo.a;
        ms msVar = k51.b;
        g60.v(zmVar, "ioDispatcher");
        g60.v(fnVar2, "computeDispatcher");
        g60.v(msVar, "mediaDispatcher");
        this.d = zmVar;
        this.e = fnVar2;
        this.f = msVar;
        this.g = wi0.g(g60.R(new u81(null), zmVar).u(new he(this)));
        this.h = od1.n(new be(0, 0, 0, -1, null));
    }

    public final void a(String str, Runnable runnable) {
        p71 p71Var;
        Object value;
        be beVar;
        do {
            p71Var = this.h;
            value = p71Var.getValue();
            beVar = (be) value;
        } while (!p71Var.i(value, be.a(beVar, beVar.a + 1, 0, 0, null, 30)));
        ee eeVar = new ee(runnable, this, str, null);
        yi0.y(this.g, this.d, null, eeVar, 2);
    }

    public final void b(String str, Runnable runnable) {
        p71 p71Var;
        Object value;
        be beVar;
        do {
            p71Var = this.h;
            value = p71Var.getValue();
            beVar = (be) value;
        } while (!p71Var.i(value, be.a(beVar, beVar.a + 1, 0, 0, null, 30)));
        fe feVar = new fe(runnable, this, str, null);
        yi0.y(this.g, this.f, null, feVar, 2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        wi0.s(this.g, null);
    }
}
