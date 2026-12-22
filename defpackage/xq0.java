package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xq0 {
    public final p61 a;
    public final ra0 b = ra0.q;
    public final ra0 c = ra0.r;
    public final ra0 d = ra0.s;
    public final ra0 e = ra0.m;
    public final ra0 f = ra0.n;
    public final ra0 g = ra0.o;
    public final ra0 h = ra0.p;

    public xq0(e3 e3Var) {
        this.a = new p61(e3Var);
    }

    public final void a(wq0 wq0Var, ex exVar, cx cxVar) {
        Object obj;
        o61 o61Var;
        p61 p61Var = this.a;
        synchronized (p61Var.f) {
            lm0 lm0Var = p61Var.f;
            int i = lm0Var.f;
            if (i <= 0) {
                obj = null;
                break;
            }
            Object[] objArr = lm0Var.d;
            int i2 = 0;
            while (true) {
                obj = objArr[i2];
                if (((o61) obj).a == exVar) {
                    break;
                }
                i2++;
                if (i2 >= i) {
                    obj = null;
                    break;
                }
            }
            o61Var = (o61) obj;
            if (o61Var == null) {
                g60.t(exVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                od1.u(1, exVar);
                o61Var = new o61(exVar);
                lm0Var.b(o61Var);
            }
        }
        o61 o61Var2 = p61Var.h;
        long j = p61Var.i;
        if (j == -1 || j == wi0.y()) {
            try {
                p61Var.h = o61Var;
                p61Var.i = wi0.y();
                o61Var.a(wq0Var, p61Var.e, cxVar);
                return;
            } finally {
                p61Var.h = o61Var2;
                p61Var.i = j;
            }
        }
        k2.z("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + wi0.y() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }
}
