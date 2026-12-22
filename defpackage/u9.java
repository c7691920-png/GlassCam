package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u9 {
    public final float a;
    public final v61 b;

    public u9(float f, v61 v61Var) {
        this.a = f;
        this.b = v61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) obj;
        return cp.a(this.a, u9Var.a) && this.b.equals(u9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) cp.b(this.a)) + ", brush=" + this.b + ')';
    }
}
