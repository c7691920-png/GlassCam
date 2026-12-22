package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wr0 implements ml {
    public final float a;

    public wr0(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.ml
    public final float a(long j, rn rnVar) {
        return (this.a / 100.0f) * g41.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wr0) && Float.compare(this.a, ((wr0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
