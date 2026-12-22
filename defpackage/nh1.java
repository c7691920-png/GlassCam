package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class nh1 {
    public final wh1 a;
    public k50[] b;

    public nh1() {
        this(new wh1());
    }

    public final void a() {
        k50[] k50VarArr = this.b;
        if (k50VarArr != null) {
            k50 k50VarF = k50VarArr[0];
            k50 k50VarF2 = k50VarArr[1];
            wh1 wh1Var = this.a;
            if (k50VarF2 == null) {
                k50VarF2 = wh1Var.a.f(2);
            }
            if (k50VarF == null) {
                k50VarF = wh1Var.a.f(1);
            }
            g(k50.a(k50VarF, k50VarF2));
            k50 k50Var = this.b[wk0.A(16)];
            if (k50Var != null) {
                f(k50Var);
            }
            k50 k50Var2 = this.b[wk0.A(32)];
            if (k50Var2 != null) {
                d(k50Var2);
            }
            k50 k50Var3 = this.b[wk0.A(64)];
            if (k50Var3 != null) {
                h(k50Var3);
            }
        }
    }

    public abstract wh1 b();

    public void c(int i, k50 k50Var) {
        if (this.b == null) {
            this.b = new k50[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[wk0.A(i2)] = k50Var;
            }
        }
    }

    public void d(k50 k50Var) {
    }

    public abstract void e(k50 k50Var);

    public void f(k50 k50Var) {
    }

    public abstract void g(k50 k50Var);

    public void h(k50 k50Var) {
    }

    public nh1(wh1 wh1Var) {
        this.a = wh1Var;
    }
}
