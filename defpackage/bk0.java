package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bk0 {
    public final int a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;

    public bk0(int i, int i2) {
        int iMax = Math.max(1, (i + 3) >> 2);
        this.a = iMax;
        int iMax2 = Math.max(1, (i2 + 3) >> 2) * iMax;
        this.b = new float[iMax2];
        this.c = new float[iMax2];
        this.d = new float[iMax2];
        this.e = new float[iMax2];
        this.f = new float[iMax2];
        this.g = new float[iMax2];
        this.h = new float[iMax2];
        this.i = new float[iMax2];
        this.j = new float[iMax2];
    }
}
