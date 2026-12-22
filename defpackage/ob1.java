package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ob1 {
    public static final long b = hl0.a(0, 0);
    public static final /* synthetic */ int c = 0;
    public final long a;

    public /* synthetic */ ob1(long j) {
        this.a = j;
    }

    public static String a(long j) {
        return "TextRange(" + ((int) (j >> 32)) + ", " + ((int) (j & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ob1) {
            return this.a == ((ob1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
