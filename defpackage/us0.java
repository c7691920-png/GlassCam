package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public abstract class us0 {
    public boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(us0 us0Var, vs0 vs0Var) {
        us0Var.getClass();
        if (vs0Var instanceof cl0) {
            ((cl0) vs0Var).r(us0Var.a);
        }
    }

    public static void d(us0 us0Var, vs0 vs0Var, int i, int i2) {
        us0Var.getClass();
        long jD = vi1.d(i, i2);
        a(us0Var, vs0Var);
        vs0Var.R(s50.c(jD, vs0Var.h), 0.0f, null);
    }

    public static void e(us0 us0Var, vs0 vs0Var, long j) {
        us0Var.getClass();
        a(us0Var, vs0Var);
        vs0Var.R(s50.c(j, vs0Var.h), 0.0f, null);
    }

    public static void f(us0 us0Var, vs0 vs0Var, int i, int i2) {
        long jD = vi1.d(i, i2);
        if (us0Var.b() == LayoutDirection.d || us0Var.c() == 0) {
            a(us0Var, vs0Var);
            vs0Var.R(s50.c(jD, vs0Var.h), 0.0f, null);
        } else {
            long jD2 = vi1.d((us0Var.c() - vs0Var.d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(us0Var, vs0Var);
            vs0Var.R(s50.c(jD2, vs0Var.h), 0.0f, null);
        }
    }

    public static void g(us0 us0Var, vs0 vs0Var, int i, int i2) {
        int i3 = ws0.b;
        ra0 ra0Var = ra0.t;
        long jD = vi1.d(i, i2);
        if (us0Var.b() == LayoutDirection.d || us0Var.c() == 0) {
            a(us0Var, vs0Var);
            vs0Var.R(s50.c(jD, vs0Var.h), 0.0f, ra0Var);
        } else {
            long jD2 = vi1.d((us0Var.c() - vs0Var.d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(us0Var, vs0Var);
            vs0Var.R(s50.c(jD2, vs0Var.h), 0.0f, ra0Var);
        }
    }

    public static void h(us0 us0Var, vs0 vs0Var, ex exVar) {
        us0Var.getClass();
        long jD = vi1.d(0, 0);
        a(us0Var, vs0Var);
        vs0Var.R(s50.c(jD, vs0Var.h), 0.0f, exVar);
    }

    public abstract LayoutDirection b();

    public abstract int c();
}
