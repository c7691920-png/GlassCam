package defpackage;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class w70 {
    public final s70 a;
    public Matrix b;
    public Matrix c;
    public float[] d;
    public float[] e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public w70(gx gxVar) {
        this.a = (s70) gxVar;
    }

    public final float[] a(Object obj) {
        float[] fArrN = this.e;
        if (fArrN == null) {
            fArrN = f60.n();
            this.e = fArrN;
        }
        if (this.g) {
            this.h = g60.M(b(obj), fArrN);
            this.g = false;
        }
        if (this.h) {
            return fArrN;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gx, s70] */
    public final float[] b(Object obj) {
        float[] fArrN = this.d;
        if (fArrN == null) {
            fArrN = f60.n();
            this.d = fArrN;
        }
        if (!this.f) {
            return fArrN;
        }
        Matrix matrix = this.b;
        if (matrix == null) {
            matrix = new Matrix();
            this.b = matrix;
        }
        this.a.f(obj, matrix);
        Matrix matrix2 = this.c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            hm.d0(fArrN, matrix);
            this.b = matrix2;
            this.c = matrix;
        }
        this.f = false;
        return fArrN;
    }

    public final void c() {
        this.f = true;
        this.g = true;
    }
}
