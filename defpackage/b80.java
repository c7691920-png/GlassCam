package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b80 {
    public final int a;
    public final int b;
    public final boolean c;

    public b80(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b80)) {
            return false;
        }
        b80 b80Var = (b80) obj;
        return this.a == b80Var.a && this.b == b80Var.b && this.c == b80Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + r71.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.a + ", end=" + this.b + ", isRtl=" + this.c + ')';
    }
}
