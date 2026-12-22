package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r31 {
    public static final r31 d = new r31(wi0.e(4278190080L), 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public r31(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r31)) {
            return false;
        }
        r31 r31Var = (r31) obj;
        return sg.c(this.a, r31Var.a) && io0.b(this.b, r31Var.b) && this.c == r31Var.c;
    }

    public final int hashCode() {
        int i = sg.h;
        return Float.hashCode(this.c) + z1.h(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        z1.u(this.a, sb, ", offset=");
        sb.append((Object) io0.j(this.b));
        sb.append(", blurRadius=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }
}
