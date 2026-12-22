package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ag1 {
    float a();

    default float b() {
        return Float.MAX_VALUE;
    }

    long c();

    long d();

    default long e() {
        float f = 48;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }
}
