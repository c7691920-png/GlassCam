package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public class fa {
    public final lm0 a;

    public fa(int i) {
        switch (i) {
            case 1:
                this.a = new lm0(new g90[16]);
                break;
            case 2:
                this.a = new lm0(new on0[16]);
                break;
            default:
                this.a = new lm0(new al[16]);
                break;
        }
    }

    public boolean a(ee0 ee0Var, a80 a80Var, uv uvVar, boolean z) {
        lm0 lm0Var = this.a;
        int i = lm0Var.f;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = lm0Var.d;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((on0) objArr[i2]).a(ee0Var, a80Var, uvVar, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public void b(CancellationException cancellationException) {
        lm0 lm0Var = this.a;
        int i = lm0Var.f;
        nd[] ndVarArr = new nd[i];
        for (int i2 = 0; i2 < i; i2++) {
            ndVarArr[i2] = ((al) lm0Var.d[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            ndVarArr[i3].G(cancellationException);
        }
        if (!lm0Var.k()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public void c(uv uvVar) {
        lm0 lm0Var = this.a;
        int i = lm0Var.f;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((on0) lm0Var.d[i]).c.a == 0) {
                lm0Var.n(i);
            }
        }
    }

    public void d() {
        int i = 0;
        while (true) {
            lm0 lm0Var = this.a;
            if (i >= lm0Var.f) {
                return;
            }
            on0 on0Var = (on0) lm0Var.d[i];
            if (on0Var.b.p) {
                i++;
                on0Var.d();
            } else {
                on0Var.f();
                lm0Var.n(i);
            }
        }
    }

    public void e() {
        lm0 lm0Var = this.a;
        int i = 0;
        int i2 = new v50(0, lm0Var.f - 1, 1).e;
        if (i2 >= 0) {
            while (true) {
                ((al) lm0Var.d[i]).b.o(ie1.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        lm0Var.g();
    }
}
