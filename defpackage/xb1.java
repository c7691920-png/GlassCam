package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xb1 {
    public static final yb1[] b = {new yb1(0), new yb1(4294967296L), new yb1(8589934592L)};
    public static final long c = en0.v(Float.NaN, 0);
    public final long a;

    public /* synthetic */ xb1(long j) {
        this.a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long jB = b(j);
        if (yb1.a(jB, 0L)) {
            return "Unspecified";
        }
        if (yb1.a(jB, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!yb1.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xb1) {
            return this.a == ((xb1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
