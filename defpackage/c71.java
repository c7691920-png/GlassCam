package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c71 implements gu {
    public final float a;
    public final float b;
    public final Object c;

    public c71(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // defpackage.b7
    public final ye1 a(q7 q7Var) {
        Object obj = this.c;
        return new d1(this.a, this.b, obj == null ? null : (h7) ((ex) q7Var.e).g(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c71)) {
            return false;
        }
        c71 c71Var = (c71) obj;
        return c71Var.a == this.a && c71Var.b == this.b && g60.p(c71Var.c, this.c);
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + z1.g(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
