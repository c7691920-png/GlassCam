package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cc0 extends ec0 {
    public final String a;
    public final mb1 b;

    public cc0(String str, mb1 mb1Var) {
        this.a = str;
        this.b = mb1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc0)) {
            return false;
        }
        cc0 cc0Var = (cc0) obj;
        if (!g60.p(this.a, cc0Var.a)) {
            return false;
        }
        if (!g60.p(this.b, cc0Var.b)) {
            return false;
        }
        cc0Var.getClass();
        return g60.p(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mb1 mb1Var = this.b;
        return (iHashCode + (mb1Var != null ? mb1Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.a + ')';
    }
}
