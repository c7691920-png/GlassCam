package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w50 {
    public static final w50 e = new w50(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public w50(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w50)) {
            return false;
        }
        w50 w50Var = (w50) obj;
        return this.a == w50Var.a && this.b == w50Var.b && this.c == w50Var.c && this.d == w50Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + r71.a(this.c, r71.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "IntRect.fromLTRB(" + this.a + ", " + this.b + ", " + this.c + ", " + this.d + ')';
    }
}
