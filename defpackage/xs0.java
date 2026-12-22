package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xs0 implements wq0 {
    public final dj0 d;
    public final he0 e;

    public xs0(dj0 dj0Var, he0 he0Var) {
        this.d = dj0Var;
        this.e = he0Var;
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return this.e.b0().j();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs0)) {
            return false;
        }
        xs0 xs0Var = (xs0) obj;
        return g60.p(this.d, xs0Var.d) && g60.p(this.e, xs0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.d + ", placeable=" + this.e + ')';
    }
}
