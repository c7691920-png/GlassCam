package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j7 {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public j7(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i > i2) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        return g60.p(this.a, j7Var.a) && this.b == j7Var.b && this.c == j7Var.c && g60.p(this.d, j7Var.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + r71.a(this.c, r71.a(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
    }

    public j7(int i, int i2, Object obj) {
        this(obj, i, i2, "");
    }
}
