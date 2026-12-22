package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dc0 extends ec0 {
    public final String a;
    public final mb1 b;

    public dc0(String str, mb1 mb1Var) {
        this.a = str;
        this.b = mb1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc0)) {
            return false;
        }
        dc0 dc0Var = (dc0) obj;
        if (!g60.p(this.a, dc0Var.a)) {
            return false;
        }
        if (!g60.p(this.b, dc0Var.b)) {
            return false;
        }
        dc0Var.getClass();
        return g60.p(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mb1 mb1Var = this.b;
        return (iHashCode + (mb1Var != null ? mb1Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.a + ')';
    }
}
