package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dp implements ml {
    public final float a;

    public dp(float f) {
        this.a = f;
    }

    @Override // defpackage.ml
    public final float a(long j, rn rnVar) {
        return rnVar.J(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dp) && cp.a(this.a, ((dp) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
