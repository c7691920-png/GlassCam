package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i9 {
    public final float a;

    public i9(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i9) && Float.compare(this.a, ((i9) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Vertical(bias=" + this.a + ')';
    }
}
