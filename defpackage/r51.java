package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class r51 {
    public v51 a;
    public int b;
    public boolean c;
    public int d;

    public r51(int i, v51 v51Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = v51Var;
        this.b = i;
        if (i != 0) {
            v51 v51VarE = e();
            p7 p7Var = x51.a;
            int[] iArr = v51VarE.g;
            if (iArr != null) {
                i = iArr[0];
            } else {
                long j = v51VarE.e;
                int i2 = v51VarE.f;
                if (j != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
                } else {
                    long j2 = v51VarE.d;
                    if (j2 != 0) {
                        i2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                    }
                }
                i = iNumberOfTrailingZeros + i2;
            }
            synchronized (x51.b) {
                iA = x51.e.a(i);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void p(r51 r51Var) {
        x51.a.s(r51Var);
    }

    public final void a() {
        synchronized (x51.b) {
            b();
            o();
        }
    }

    public void b() {
        x51.c = x51.c.b(d());
    }

    public abstract void c();

    public int d() {
        return this.b;
    }

    public v51 e() {
        return this.a;
    }

    public abstract ex f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract ex i();

    public final r51 j() {
        p7 p7Var = x51.a;
        r51 r51Var = (r51) p7Var.g();
        p7Var.s(this);
        return r51Var;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(u71 u71Var);

    public void o() {
        int i = this.d;
        if (i >= 0) {
            x51.u(i);
            this.d = -1;
        }
    }

    public void q(int i) {
        this.b = i;
    }

    public void r(v51 v51Var) {
        this.a = v51Var;
    }

    public void s(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract r51 t(ex exVar);
}
