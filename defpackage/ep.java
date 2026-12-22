package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ep {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof ep) {
            return this.a == ((ep) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) cp.b(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) cp.b(Float.intBitsToFloat((int) (j & 4294967295L)))) + ')';
    }
}
