package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ma0 {
    public final za0 a;
    public final ka0 b;
    public final f90 c;
    public final pl0 d;

    public ma0(za0 za0Var, ka0 ka0Var, f90 f90Var, pl0 pl0Var) {
        this.a = za0Var;
        this.b = ka0Var;
        this.c = f90Var;
        this.d = pl0Var;
    }

    public final void a(int i, Object obj, sj sjVar, int i2) {
        int i3;
        sjVar.V(-462424778);
        if ((i2 & 6) == 0) {
            i3 = (sjVar.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= sjVar.h(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= sjVar.f(this) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && sjVar.B()) {
            sjVar.P();
        } else {
            vi1.e(obj, i, this.a.q, wi0.W(-824725566, new y9(i, 2, this), sjVar), sjVar, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        }
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new la0(this, i, obj, i2);
        }
    }

    public final Object b(int i) {
        return this.b.a(i);
    }

    public final int c(Object obj) {
        return this.d.j(obj);
    }

    public final int d() {
        return this.b.b().d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(int i) {
        Object obj;
        Object objG;
        pl0 pl0Var = this.d;
        int i2 = i - pl0Var.d;
        if (i2 >= 0) {
            Object[] objArr = (Object[]) pl0Var.f;
            g60.v(objArr, "<this>");
            if (i2 <= objArr.length - 1) {
                obj = objArr[i2];
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        d60 d60VarB = this.b.b().b(i);
        int i3 = i - d60VarB.a;
        ex exVarA = d60VarB.c.a();
        return (exVarA == null || (objG = exVarA.g(Integer.valueOf(i3))) == null) ? new an(i) : objG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma0)) {
            return false;
        }
        return g60.p(this.b, ((ma0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
