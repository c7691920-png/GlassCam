package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nx0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public nx0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx0)) {
            return false;
        }
        nx0 nx0Var = (nx0) obj;
        return this.a == nx0Var.a && this.b == nx0Var.b && this.c == nx0Var.c && this.d == nx0Var.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "RippleAlpha(draggedAlpha=" + this.a + ", focusedAlpha=" + this.b + ", hoveredAlpha=" + this.c + ", pressedAlpha=" + this.d + ')';
    }
}
