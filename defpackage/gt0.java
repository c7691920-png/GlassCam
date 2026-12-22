package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gt0 {
    public final bt0 a;

    public gt0(bt0 bt0Var) {
        this.a = bt0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt0)) {
            return false;
        }
        gt0 gt0Var = (gt0) obj;
        if (!g60.p(this.a, gt0Var.a)) {
            return false;
        }
        gt0Var.getClass();
        return g60.p(null, null);
    }

    public final int hashCode() {
        bt0 bt0Var = this.a;
        if (bt0Var != null) {
            return bt0Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.a + ')';
    }
}
