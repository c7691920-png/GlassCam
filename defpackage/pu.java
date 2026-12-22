package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class pu {
    public static final float[] a;

    static {
        long[] jArr = a01.a;
        int iF = a01.f(0);
        int iMax = iF > 0 ? Math.max(7, a01.e(iF)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            j8.d0(jArr);
        }
        int i = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i] = (jArr[i] & (~j)) | j;
        float[] fArr = new float[iMax];
        a = new float[0];
    }
}
