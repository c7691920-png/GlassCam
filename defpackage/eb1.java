package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eb1 {
    public static final eb1 c = new eb1(en0.o(0), en0.o(0));
    public final long a;
    public final long b;

    public eb1(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb1)) {
            return false;
        }
        eb1 eb1Var = (eb1) obj;
        return xb1.a(this.a, eb1Var.a) && xb1.a(this.b, eb1Var.b);
    }

    public final int hashCode() {
        yb1[] yb1VarArr = xb1.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) xb1.d(this.a)) + ", restLine=" + ((Object) xb1.d(this.b)) + ')';
    }
}
