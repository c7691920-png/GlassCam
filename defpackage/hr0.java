package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hr0 {
    public final c5 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public hr0(c5 c5Var, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = c5Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final int a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return vn0.n(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr0)) {
            return false;
        }
        hr0 hr0Var = (hr0) obj;
        return this.a.equals(hr0Var.a) && this.b == hr0Var.b && this.c == hr0Var.c && this.d == hr0Var.d && this.e == hr0Var.e && Float.compare(this.f, hr0Var.f) == 0 && Float.compare(this.g, hr0Var.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + z1.g(this.f, r71.a(this.e, r71.a(this.d, r71.a(this.c, r71.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ", startLineIndex=" + this.d + ", endLineIndex=" + this.e + ", top=" + this.f + ", bottom=" + this.g + ')';
    }
}
