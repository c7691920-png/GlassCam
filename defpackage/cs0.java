package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class cs0 extends bs0 {
    public final xr0 g;
    public Object h;
    public boolean i;
    public int j;

    public cs0(xr0 xr0Var, kd1[] kd1VarArr) {
        super(xr0Var.e, kd1VarArr);
        this.g = xr0Var;
        this.j = xr0Var.g;
    }

    public final void c(int i, jd1 jd1Var, Object obj, int i2) {
        int i3 = i2 * 5;
        kd1[] kd1VarArr = this.d;
        if (i3 <= 30) {
            int iB = 1 << wk0.B(i, i3);
            if (jd1Var.h(iB)) {
                kd1VarArr[i2].a(jd1Var.d, Integer.bitCount(jd1Var.a) * 2, jd1Var.f(iB));
                this.e = i2;
                return;
            } else {
                int iT = jd1Var.t(iB);
                jd1 jd1VarS = jd1Var.s(iT);
                kd1VarArr[i2].a(jd1Var.d, Integer.bitCount(jd1Var.a) * 2, iT);
                c(i, jd1VarS, obj, i2 + 1);
                return;
            }
        }
        kd1 kd1Var = kd1VarArr[i2];
        Object[] objArr = jd1Var.d;
        kd1Var.a(objArr, objArr.length, 0);
        while (true) {
            kd1 kd1Var2 = kd1VarArr[i2];
            if (g60.p(kd1Var2.d[kd1Var2.f], obj)) {
                this.e = i2;
                return;
            } else {
                kd1VarArr[i2].f += 2;
            }
        }
    }

    @Override // defpackage.bs0, java.util.Iterator
    public final Object next() {
        if (this.g.g != this.j) {
            throw new ConcurrentModificationException();
        }
        if (!this.f) {
            throw new NoSuchElementException();
        }
        kd1 kd1Var = this.d[this.e];
        this.h = kd1Var.d[kd1Var.f];
        this.i = true;
        return super.next();
    }

    @Override // defpackage.bs0, java.util.Iterator
    public final void remove() {
        if (!this.i) {
            throw new IllegalStateException();
        }
        boolean z = this.f;
        xr0 xr0Var = this.g;
        if (!z) {
            od1.t(xr0Var).remove(this.h);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            kd1 kd1Var = this.d[this.e];
            Object obj = kd1Var.d[kd1Var.f];
            od1.t(xr0Var).remove(this.h);
            c(obj != null ? obj.hashCode() : 0, xr0Var.e, obj, 0);
        }
        this.h = null;
        this.i = false;
        this.j = xr0Var.g;
    }
}
