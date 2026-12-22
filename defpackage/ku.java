package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ku {
    public final float a;
    public final float b;
    public final long c;

    public ku(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku)) {
            return false;
        }
        ku kuVar = (ku) obj;
        return Float.compare(this.a, kuVar.a) == 0 && Float.compare(this.b, kuVar.b) == 0 && this.c == kuVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + z1.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.b + ", duration=" + this.c + ')';
    }
}
