package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ir0 {
    public final g5 a;
    public final int b;
    public final int c;

    public ir0(g5 g5Var, int i, int i2) {
        this.a = g5Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir0)) {
            return false;
        }
        ir0 ir0Var = (ir0) obj;
        return this.a.equals(ir0Var.a) && this.b == ir0Var.b && this.c == ir0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + r71.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ')';
    }
}
