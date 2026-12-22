package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface nq extends rn {
    static long i0(long j, long j2) {
        return go0.a(g41.d(j) - io0.d(j2), g41.b(j) - io0.e(j2));
    }

    static /* synthetic */ void j0(nq nqVar, h5 h5Var, long j, l81 l81Var, int i) {
        g60 g60Var = l81Var;
        if ((i & 8) != 0) {
            g60Var = bu.q;
        }
        nqVar.Q(h5Var, j, 1.0f, g60Var, null, 3);
    }

    static /* synthetic */ void l(nq nqVar, tr0 tr0Var, ta taVar, l81 l81Var, int i) {
        g60 g60Var = l81Var;
        if ((i & 8) != 0) {
            g60Var = bu.q;
        }
        nqVar.c0(tr0Var, taVar, 1.0f, g60Var, null, (i & 32) != 0 ? 3 : 0);
    }

    static /* synthetic */ void u(nq nqVar, long j, long j2, long j3, l81 l81Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        nqVar.l0(j, j4, (i & 4) != 0 ? i0(nqVar.f(), j4) : j3, 1.0f, (i & 16) != 0 ? bu.q : l81Var, null, (i & 64) != 0 ? 3 : 0);
    }

    static void v(n80 n80Var, ta taVar, long j, long j2, long j3, g60 g60Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j;
        n80Var.d(taVar, j4, (i & 4) != 0 ? i0(n80Var.d.f(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? bu.q : g60Var, null, 3);
    }

    static void x(n80 n80Var, ta taVar, long j, long j2, float f, g60 g60Var, int i) {
        long j3 = (i & 2) != 0 ? 0L : j;
        n80Var.c(taVar, j3, (i & 4) != 0 ? i0(n80Var.d.f(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? bu.q : g60Var, null, 3);
    }

    void Q(h5 h5Var, long j, float f, g60 g60Var, k9 k9Var, int i);

    p7 V();

    void Y(long j, float f, long j2, float f2, g60 g60Var, k9 k9Var, int i);

    void c0(tr0 tr0Var, ta taVar, float f, g60 g60Var, k9 k9Var, int i);

    default long f() {
        return V().n();
    }

    void k(long j, long j2, long j3, float f, int i, float f2, k9 k9Var, int i2);

    void l0(long j, long j2, long j3, float f, g60 g60Var, k9 k9Var, int i);

    default long t() {
        return go0.f(V().n());
    }
}
