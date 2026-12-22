package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mu0 {
    public static final double[] s = {85.0d, 130.0d, 200.0d, 315.0d, 500.0d, 800.0d, 1250.0d, 2000.0d, 3150.0d, 5000.0d, 7000.0d, 9500.0d, 12500.0d, 16000.0d};
    public final if0 i;
    public Thread o;
    public final float[] a = new float[14];
    public final float[] b = new float[48];
    public int c = 0;
    public volatile float d = 0.0f;
    public volatile float e = 0.0f;
    public volatile float f = 0.0f;
    public volatile float g = 0.0f;
    public volatile float h = -54.0f;
    public final Object j = new Object();
    public final float[] k = new float[256];
    public final double[] l = new double[14];
    public int m = 0;
    public volatile boolean n = false;
    public int p = 0;
    public int q = 0;
    public int r = 0;

    public mu0(if0 if0Var) {
        this.i = if0Var;
    }

    public static float a(float f) {
        if (f <= 5.0E-4f) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, ((((float) Math.log10(f)) * 20.0f) - (-54.0f)) / 54.0f));
    }

    public static float e(float f, float f2) {
        float f3;
        float f4;
        if (f2 >= f) {
            f3 = f * 0.3f;
            f4 = 0.7f;
        } else {
            f3 = f * 0.78f;
            f4 = 0.22f;
        }
        return (f2 * f4) + f3;
    }

    public final void b(short[] sArr, int i, int i2) {
        float f;
        float fSqrt;
        float[] fArr = this.k;
        int i3 = 1;
        double d = 0.0d;
        int i4 = 0;
        if (i2 != 2) {
            int iMax = Math.max(1, i / fArr.length);
            float f2 = 0.0f;
            int i5 = 0;
            while (i4 < i) {
                float f3 = sArr[i4];
                d += (double) (f3 * f3);
                float f4 = f3 / 32768.0f;
                float f5 = f4 < 0.0f ? -f4 : f4;
                if (f5 > f2) {
                    f2 = f5;
                }
                if (i4 % iMax == 0 && i5 < fArr.length) {
                    fArr[i5] = f4;
                    i5++;
                }
                i4++;
            }
            float fSqrt2 = i > 0 ? ((float) Math.sqrt(d / ((double) i))) / 32768.0f : 0.0f;
            d(i5, fSqrt2, fSqrt2, f2);
            return;
        }
        int i6 = i / 2;
        int iMax2 = Math.max(1, i6 / fArr.length);
        double d2 = 0.0d;
        float f6 = 0.0f;
        int i7 = 0;
        while (i4 < i6) {
            int i8 = i4 * 2;
            float f7 = sArr[i8];
            float f8 = sArr[i8 + i3];
            d += (double) (f7 * f7);
            d2 += (double) (f8 * f8);
            float f9 = (f7 + f8) * 1.5258789E-5f;
            float f10 = f9 < 0.0f ? -f9 : f9;
            if (f10 > f6) {
                f6 = f10;
            }
            if (i4 % iMax2 == 0 && i7 < fArr.length) {
                fArr[i7] = f9;
                i7++;
            }
            i4++;
            i3 = 1;
        }
        if (i6 > 0) {
            f = 32768.0f;
            fSqrt = ((float) Math.sqrt(d / ((double) i6))) / 32768.0f;
        } else {
            f = 32768.0f;
            fSqrt = 0.0f;
        }
        d(i7, fSqrt, i6 > 0 ? ((float) Math.sqrt(d2 / ((double) i6))) / f : 0.0f, f6);
    }

    public final void c(int i) {
        float fA = a(Math.max(0.0f, Math.min(1.0f, i / 32767.0f)));
        synchronized (this.j) {
            try {
                this.d = e(this.d, fA);
                this.e = e(this.e, fA);
                g(fA, fA);
                this.r++;
                for (int i2 = 0; i2 < 14; i2++) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, (1.0f - ((i2 / 13.0f) * 0.58f)) * fA * ((((float) Math.sin((((double) i2) * 0.65d) + (((double) this.r) * 0.45d))) * 0.22f) + 0.78f)));
                    float[] fArr = this.a;
                    fArr[i2] = (fMax * 0.58f) + (fArr[i2] * 0.42f);
                }
                this.b[this.c] = Math.max(0.03f, fA);
                this.c = (this.c + 1) % 48;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i.c();
    }

    public final void d(int i, float f, float f2, float f3) {
        float fA = a(f);
        float fA2 = a(f2);
        float fMax = Math.max(0.03f, a(f3));
        float f4 = i > 0 ? 1.0f / i : 0.0f;
        synchronized (this.j) {
            try {
                this.d = e(this.d, fA);
                this.e = e(this.e, fA2);
                g(fA, fA2);
                for (int i2 = 0; i2 < 14; i2++) {
                    double d = this.l[i2];
                    int i3 = 0;
                    double d2 = 0.0d;
                    double d3 = 0.0d;
                    while (i3 < i) {
                        double d4 = ((d * d2) + ((double) this.k[i3])) - d3;
                        i3++;
                        d3 = d2;
                        d2 = d4;
                    }
                    float fA3 = a(10.5f * f4 * ((float) Math.sqrt(Math.max(0.0d, ((d3 * d3) + (d2 * d2)) - ((d * d2) * d3)))));
                    float[] fArr = this.a;
                    fArr[i2] = (fA3 * 0.55f) + (fArr[i2] * 0.45f);
                }
                float[] fArr2 = this.b;
                int i4 = this.c;
                fArr2[i4] = fMax;
                this.c = (i4 + 1) % 48;
            } catch (Throwable th) {
                throw th;
            }
        }
        if0 if0Var = this.i;
        if (if0Var != null) {
            if0Var.c();
        }
    }

    public final void f() {
        Thread thread;
        synchronized (this) {
            this.n = false;
            thread = this.o;
            this.o = null;
        }
        if (thread == null || thread == Thread.currentThread()) {
            return;
        }
        try {
            thread.join(220L);
        } catch (InterruptedException unused) {
        }
    }

    public final void g(float f, float f2) {
        if (f >= this.f) {
            this.f = f;
            this.p = 18;
        } else {
            int i = this.p;
            if (i > 0) {
                this.p = i - 1;
            } else {
                this.f = Math.max(f, this.f - 0.03f);
            }
        }
        if (f2 >= this.g) {
            this.g = f2;
            this.q = 18;
        } else {
            int i2 = this.q;
            if (i2 > 0) {
                this.q = i2 - 1;
            } else {
                this.g = Math.max(f2, this.g - 0.03f);
            }
        }
        this.h = (Math.max(this.f, this.g) * 54.0f) - 54.0f;
    }
}
