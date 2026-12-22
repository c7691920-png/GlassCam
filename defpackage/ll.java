package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ll {
    public static final long a = f60.c(0.0f, 0.0f);
    public static final /* synthetic */ int b = 0;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        if (b(j) == c(j)) {
            return "CornerRadius.circular(" + g60.c0(b(j)) + ')';
        }
        return "CornerRadius.elliptical(" + g60.c0(b(j)) + ", " + g60.c0(c(j)) + ')';
    }
}
