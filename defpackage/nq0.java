package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nq0 extends oq0 {
    public final my0 a;
    public final h5 b;

    public nq0(my0 my0Var) {
        h5 h5VarC;
        this.a = my0Var;
        if (vn0.r(my0Var)) {
            h5VarC = null;
        } else {
            h5VarC = yi0.c();
            tr0.a(h5VarC, my0Var);
        }
        this.b = h5VarC;
    }

    @Override // defpackage.oq0
    public final vv0 a() {
        my0 my0Var = this.a;
        return new vv0(my0Var.a, my0Var.b, my0Var.c, my0Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nq0) {
            return g60.p(this.a, ((nq0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
