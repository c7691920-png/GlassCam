package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vv0 {
    public static final vv0 e = new vv0(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public vv0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final long a() {
        return wk0.a((c() / 2.0f) + this.a, (b() / 2.0f) + this.b);
    }

    public final float b() {
        return this.d - this.b;
    }

    public final float c() {
        return this.c - this.a;
    }

    public final vv0 d(float f, float f2) {
        return new vv0(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final vv0 e(long j) {
        return new vv0(io0.d(j) + this.a, io0.e(j) + this.b, io0.d(j) + this.c, io0.e(j) + this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv0)) {
            return false;
        }
        vv0 vv0Var = (vv0) obj;
        return Float.compare(this.a, vv0Var.a) == 0 && Float.compare(this.b, vv0Var.b) == 0 && Float.compare(this.c, vv0Var.c) == 0 && Float.compare(this.d, vv0Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + g60.c0(this.a) + ", " + g60.c0(this.b) + ", " + g60.c0(this.c) + ", " + g60.c0(this.d) + ')';
    }
}
