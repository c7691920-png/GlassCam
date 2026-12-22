package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import com.ellioxf.smoothcam.NativeEngine;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class uf {
    public volatile sv0 d;
    public volatile wf n;
    public float[] o;
    public int[] p;
    public int q;
    public int r;
    public final ExecutorService a = Executors.newSingleThreadExecutor(new rf(0));
    public final Object b = new Object();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile float e = 0.5f;
    public volatile float f = 0.45f;
    public volatile float g = 0.5f;
    public volatile float h = 0.45f;
    public volatile float i = 0.0f;
    public volatile float j = 0.0f;
    public volatile long k = 0;
    public volatile boolean l = false;
    public volatile float m = 0.3f;
    public final int[][] s = new int[2][];
    public final byte[][] t = new byte[2][];
    public int u = 0;

    /* JADX WARN: Code duplicated, block: B:26:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Bitmap bitmap, final float f, final float f2, float f3, float f4, float f5, float f6, final Cif cif) {
        final int i;
        int i2;
        int i3;
        int i4;
        float[] fArr;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            boolean z = Runtime.getRuntime().maxMemory() <= 268435456;
            float fMin = Math.min(1.0f, (z ? 704.0f : 960.0f) / Math.max(width, height));
            float f7 = width;
            int iMax = Math.max(32, Math.round(f7 * fMin));
            float f8 = height;
            final int iMax2 = Math.max(32, Math.round(fMin * f8));
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
            int i5 = iMax * iMax2;
            final int[] iArr = new int[i5];
            bitmapCreateScaledBitmap.getPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            float fMin2 = Math.min(256.0f / Math.max(1, Math.min(width, height)), 384.0f / Math.max(1, Math.max(width, height)));
            int iMax3 = Math.max(32, Math.round(f7 * fMin2));
            final int iMax4 = Math.max(32, Math.round(f8 * fMin2));
            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, iMax3, iMax4, true);
            final int[] iArr2 = new int[iMax3 * iMax4];
            bitmapCreateScaledBitmap2.getPixels(iArr2, 0, iMax3, 0, 0, iMax3, iMax4);
            if (bitmapCreateScaledBitmap2 != bitmap) {
                bitmapCreateScaledBitmap2.recycle();
            }
            float[] fArr2 = null;
            if (cif != null) {
                Handler handler = cif.h;
                if (!cif.k || handler == null) {
                    i = iMax3;
                    i2 = iMax;
                    i3 = 0;
                } else {
                    final float[][] fArr3 = new float[1][];
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    i = iMax3;
                    i2 = iMax;
                    handler.post(new Runnable() { // from class: gf
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean zD;
                            Cif cif2 = cif;
                            int i6 = i;
                            int i7 = iMax4;
                            int[] iArr3 = iArr2;
                            float[][] fArr4 = fArr3;
                            float f9 = f;
                            float f10 = f2;
                            CountDownLatch countDownLatch2 = countDownLatch;
                            cif2.getClass();
                            try {
                                if (cif2.k) {
                                    float[] fArr5 = new float[2];
                                    synchronized (cif2.Q) {
                                        zD = cif2.d(fArr5);
                                    }
                                    int i8 = i6 * i7;
                                    if (iArr3.length >= i8) {
                                        float[] fArr6 = new float[i8];
                                        if (cif2.i(iArr3, i6, i7, false, cif2.l <= 0.0f || cif2.l < 180.0f, fArr6)) {
                                            fArr4[0] = cif2.b(fArr6, i6, i7, zD, qf.f(f9), qf.f(f10), false, new float[i8], iArr3);
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            countDownLatch2.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(4L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused) {
                    }
                    i3 = 0;
                    fArr2 = fArr3[0];
                }
            } else {
                i = iMax3;
                i2 = iMax;
                i3 = 0;
            }
            v1 v1VarB = xt0.b(fk0.l, iArr2, i, iMax4, f, f2, fArr2);
            if (v1VarB != null) {
                fArr = v1VarB.b;
                i4 = 1;
            } else if (fArr2 != null) {
                i4 = i3;
                fArr = fArr2;
            } else {
                i4 = i3;
                fArr = qf.a(iArr2, i, iMax4, f, f2, f3, f4, (f3 <= 0.03f || f4 <= 0.03f) ? 1 : i3, f6).a;
            }
            float[] fArrP = qf.p(fArr, i, iMax4, i2, iMax2, iArr, f6, i4);
            float fMax = (1.4f / Math.max(1.4f, f5)) * 0.045f * iMax2;
            final float[] fArr4 = new float[i5];
            for (int i6 = i3; i6 < i5; i6++) {
                float f9 = (fArrP[i6] - 0.06f) / 0.94f;
                if (f9 < 0.0f) {
                    f9 = 0.0f;
                } else if (f9 > 1.0f) {
                    f9 = 1.0f;
                }
                fArr4[i6] = f9 * fMax;
            }
            final int[] iArr3 = new int[i5];
            final int i7 = qf.b;
            final int i8 = i2;
            fk0.y(iMax2, new ck0() { // from class: kf
                /* JADX WARN: Code duplicated, block: B:100:0x01f6  */
                /* JADX WARN: Code duplicated, block: B:102:0x01f9  */
                /* JADX WARN: Code duplicated, block: B:103:0x01fc A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:104:0x01fe  */
                /* JADX WARN: Code duplicated, block: B:110:0x0214  */
                /* JADX WARN: Code duplicated, block: B:112:0x0229  */
                /* JADX WARN: Code duplicated, block: B:113:0x022c  */
                /* JADX WARN: Code duplicated, block: B:115:0x0232  */
                /* JADX WARN: Code duplicated, block: B:118:0x0250  */
                /* JADX WARN: Code duplicated, block: B:88:0x01db  */
                /* JADX WARN: Code duplicated, block: B:90:0x01df  */
                /* JADX WARN: Code duplicated, block: B:93:0x01e7  */
                /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
                /* JADX WARN: Code duplicated, block: B:98:0x01f1  */
                /* JADX WARN: Code duplicated, block: B:99:0x01f4 A[DONT_INVERT] */
                @Override // defpackage.ck0
                public final void c(int i9, int i10) {
                    float[] fArr5;
                    float[] fArr6;
                    float[] fArr7;
                    int i11;
                    int i12;
                    float[][] fArr8;
                    float f10;
                    float f11;
                    float fMin3;
                    float f12;
                    int i13;
                    int i14;
                    float[][] fArr9;
                    float fAbs;
                    float fA;
                    float f13;
                    float f14;
                    float f15;
                    float f16;
                    int i15;
                    float f17;
                    int i16;
                    int i17;
                    float f18;
                    float fN;
                    float f19;
                    int i18;
                    boolean z2 = NativeEngine.AVAILABLE;
                    float[] fArr10 = qf.g;
                    float[] fArr11 = qf.f;
                    float[] fArr12 = qf.j;
                    float[] fArr13 = qf.i;
                    float[] fArr14 = qf.m;
                    float[] fArr15 = qf.l;
                    float[][] fArr16 = qf.e;
                    float[][] fArr17 = qf.d;
                    int[] iArr4 = iArr;
                    float[] fArr18 = fArr4;
                    int[] iArr5 = iArr3;
                    int i19 = i8;
                    int i20 = iMax2;
                    int i21 = i7;
                    if (z2) {
                        if (i21 == 3) {
                            fArr15 = fArr17[0];
                        }
                        if (i21 == 3) {
                            fArr14 = fArr16[0];
                        }
                        float[] fArr19 = fArr14;
                        if (i21 == 3) {
                            fArr13 = fArr17[1];
                        }
                        float[] fArr20 = fArr13;
                        if (i21 == 3) {
                            fArr12 = fArr16[1];
                        }
                        float[] fArr21 = fArr12;
                        if (i21 == 3) {
                            fArr11 = fArr17[2];
                        }
                        float[] fArr22 = fArr11;
                        if (i21 == 3) {
                            fArr10 = fArr16[2];
                        }
                        NativeEngine.bokehGatherRows(iArr4, i19, i20, fArr18, iArr5, i9, i10, 4.0f, i21, fArr15, fArr19, qf.n, fArr20, fArr21, qf.k, fArr22, fArr10, qf.h, 96);
                        return;
                    }
                    int i22 = i21;
                    int i23 = i19 - 1;
                    int i24 = i20 - 1;
                    float f20 = i19 * 0.5f;
                    float f21 = i20 * 0.5f;
                    double d = i19;
                    double d2 = i20;
                    float fSqrt = ((float) Math.sqrt((d2 * d2) + (d * d))) * 0.5f;
                    for (int i25 = i9; i25 < i10; i25++) {
                        int i26 = i25 * i19;
                        int i27 = 0;
                        while (i27 < i19) {
                            int i28 = i26 + i27;
                            float f22 = fArr18[i28];
                            if (f22 < 0.5f) {
                                iArr5[i28] = iArr4[i28];
                                i13 = i24;
                                i14 = i22;
                                f20 = f20;
                                f21 = f21;
                                f12 = fSqrt;
                                i12 = i26;
                                fArr8 = fArr16;
                                fArr9 = fArr17;
                            } else {
                                if (f22 <= 4.0f) {
                                    fArr5 = i22 == 3 ? fArr17[0] : fArr15;
                                    fArr6 = i22 == 3 ? fArr16[0] : fArr14;
                                    fArr7 = qf.n;
                                    i11 = 32;
                                } else if (f22 <= 10.5f) {
                                    fArr5 = i22 == 3 ? fArr17[1] : fArr13;
                                    fArr6 = i22 == 3 ? fArr16[1] : fArr12;
                                    fArr7 = qf.k;
                                    i11 = 64;
                                } else {
                                    fArr5 = i22 == 3 ? fArr17[2] : fArr11;
                                    fArr6 = i22 == 3 ? fArr16[2] : fArr10;
                                    fArr7 = qf.h;
                                    i11 = 96;
                                }
                                i12 = i26;
                                int i29 = i11;
                                fArr8 = fArr16;
                                if (i22 == 1 || i22 == 4) {
                                    float f23 = i27 - f20;
                                    float f24 = i25 - f21;
                                    float fSqrt2 = (float) Math.sqrt((f24 * f24) + (f23 * f23));
                                    if (fSqrt2 > 0.001f) {
                                        f11 = f23 / fSqrt2;
                                        f10 = f24 / fSqrt2;
                                    } else {
                                        f10 = 0.0f;
                                        f11 = 1.0f;
                                    }
                                    fMin3 = Math.min(1.0f, fSqrt2 / fSqrt);
                                } else {
                                    fMin3 = 0.0f;
                                    f10 = 0.0f;
                                    f11 = 1.0f;
                                }
                                int i30 = 0;
                                float f25 = 0.0f;
                                float f26 = 0.0f;
                                float f27 = 0.0f;
                                float f28 = 0.0f;
                                while (true) {
                                    f12 = fSqrt;
                                    if (i30 >= i29) {
                                        break;
                                    }
                                    float f29 = fArr5[i30];
                                    float f30 = fArr6[i30];
                                    int i31 = i29;
                                    if (i22 == 2) {
                                        f29 *= 0.5f;
                                    } else {
                                        if (i22 == 1 || i22 == 4) {
                                            float f31 = (f30 * f10) + (f29 * f11);
                                            float f32 = (f30 * f11) + ((-f29) * f10);
                                            if (i22 == 1) {
                                                fAbs = z1.C(fMin3, 0.55f, 1.0f, f31);
                                                float fB = z1.b(fAbs, fAbs, 0.25f, 0.4f * fMin3, z1.x(fMin3, 0.2f, 1.0f, f32));
                                                float f33 = fArr7[i30];
                                                fA = z1.A(f33, 0.9f, f33, 0.55f);
                                                f32 = fB;
                                            } else {
                                                fAbs = f31 * (1.0f - (Math.abs(f32) * (0.45f * fMin3))) * (1.0f - (0.62f * fMin3));
                                                fA = 1.0f;
                                            }
                                            float f34 = (fAbs * f11) - (f32 * f10);
                                            f13 = (f32 * f11) + (fAbs * f10);
                                            f29 = f34;
                                        }
                                        f14 = f29 * f22;
                                        f15 = f13 * f22;
                                        if (f14 >= 0.0f) {
                                            f16 = f14 + 0.5f;
                                        } else {
                                            f16 = f14 - 0.5f;
                                        }
                                        i15 = ((int) f16) + i27;
                                        if (f15 >= 0.0f) {
                                            f17 = f15 + 0.5f;
                                        } else {
                                            f17 = f15 - 0.5f;
                                        }
                                        i16 = ((int) f17) + i25;
                                        if (i15 < 0) {
                                            i15 = 0;
                                        } else if (i15 > i23) {
                                            i15 = i23;
                                        }
                                        if (i16 < 0) {
                                            i16 = 0;
                                        } else if (i16 > i24) {
                                            i16 = i24;
                                        }
                                        i17 = (i16 * i19) + i15;
                                        f18 = fArr18[i17];
                                        int i32 = i24;
                                        if (f18 < 0.58f || f22 <= 1.05f) {
                                            fN = qf.n(0.32f, 1.05f, f18) * ((f18 - (fArr7[i30] * f22)) + 0.72f);
                                            if (fN > 0.0f) {
                                                if (fN > 1.0f) {
                                                    fN = 1.0f;
                                                }
                                                f19 = fN * fA;
                                                int i33 = iArr4[i17];
                                                int i34 = (i33 >> 16) & 255;
                                                int i35 = (i33 >> 8) & 255;
                                                int i36 = i33 & 255;
                                                i18 = ((i36 * 29) + ((i35 * 150) + (i34 * 77))) >> 8;
                                                if (i18 > 170) {
                                                    float f35 = (i18 - 170) * 0.011764706f;
                                                    f19 *= (4.0f * f35 * f35) + 1.0f;
                                                }
                                                f26 = (i34 * f19) + f26;
                                                f27 = (i35 * f19) + f27;
                                                f28 = (i36 * f19) + f28;
                                                f25 += f19;
                                            }
                                        }
                                        i30++;
                                        fArr17 = fArr17;
                                        fSqrt = f12;
                                        i22 = i22;
                                        i29 = i31;
                                        i24 = i32;
                                        fMin3 = fMin3;
                                    }
                                    f13 = f30;
                                    i22 = i22;
                                    fA = 1.0f;
                                    f14 = f29 * f22;
                                    f15 = f13 * f22;
                                    if (f14 >= 0.0f) {
                                        f16 = f14 + 0.5f;
                                    } else {
                                        f16 = f14 - 0.5f;
                                    }
                                    i15 = ((int) f16) + i27;
                                    if (f15 >= 0.0f) {
                                        f17 = f15 + 0.5f;
                                    } else {
                                        f17 = f15 - 0.5f;
                                    }
                                    i16 = ((int) f17) + i25;
                                    if (i15 < 0) {
                                        i15 = 0;
                                    } else if (i15 > i23) {
                                        i15 = i23;
                                    }
                                    if (i16 < 0) {
                                        i16 = 0;
                                    } else if (i16 > i24) {
                                        i16 = i24;
                                    }
                                    i17 = (i16 * i19) + i15;
                                    f18 = fArr18[i17];
                                    int i37 = i24;
                                    if (f18 < 0.58f) {
                                        fN = qf.n(0.32f, 1.05f, f18) * ((f18 - (fArr7[i30] * f22)) + 0.72f);
                                        if (fN > 0.0f) {
                                            if (fN > 1.0f) {
                                                fN = 1.0f;
                                            }
                                            f19 = fN * fA;
                                            int i38 = iArr4[i17];
                                            int i39 = (i38 >> 16) & 255;
                                            int i310 = (i38 >> 8) & 255;
                                            int i311 = i38 & 255;
                                            i18 = ((i311 * 29) + ((i310 * 150) + (i39 * 77))) >> 8;
                                            if (i18 > 170) {
                                                float f36 = (i18 - 170) * 0.011764706f;
                                                f19 *= (4.0f * f36 * f36) + 1.0f;
                                            }
                                            f26 = (i39 * f19) + f26;
                                            f27 = (i310 * f19) + f27;
                                            f28 = (i311 * f19) + f28;
                                            f25 += f19;
                                        }
                                    } else {
                                        fN = qf.n(0.32f, 1.05f, f18) * ((f18 - (fArr7[i30] * f22)) + 0.72f);
                                        if (fN > 0.0f) {
                                            if (fN > 1.0f) {
                                                fN = 1.0f;
                                            }
                                            f19 = fN * fA;
                                            int i312 = iArr4[i17];
                                            int i313 = (i312 >> 16) & 255;
                                            int i314 = (i312 >> 8) & 255;
                                            int i315 = i312 & 255;
                                            i18 = ((i315 * 29) + ((i314 * 150) + (i313 * 77))) >> 8;
                                            if (i18 > 170) {
                                                float f37 = (i18 - 170) * 0.011764706f;
                                                f19 *= (4.0f * f37 * f37) + 1.0f;
                                            }
                                            f26 = (i313 * f19) + f26;
                                            f27 = (i314 * f19) + f27;
                                            f28 = (i315 * f19) + f28;
                                            f25 += f19;
                                        }
                                    }
                                    i30++;
                                    fArr17 = fArr17;
                                    fSqrt = f12;
                                    i22 = i22;
                                    i29 = i31;
                                    i24 = i37;
                                    fMin3 = fMin3;
                                }
                                i13 = i24;
                                i14 = i22;
                                fArr9 = fArr17;
                                if (f25 < 1.0E-4f) {
                                    iArr5[i28] = iArr4[i28];
                                } else {
                                    float f38 = 1.0f / f25;
                                    iArr5[i28] = (Math.min(255, (int) ((f26 * f38) + 0.5f)) << 16) | (-16777216) | (Math.min(255, (int) ((f27 * f38) + 0.5f)) << 8) | Math.min(255, (int) ((f28 * f38) + 0.5f));
                                }
                            }
                            i27++;
                            i26 = i12;
                            fArr16 = fArr8;
                            fArr17 = fArr9;
                            f21 = f21;
                            f20 = f20;
                            fSqrt = f12;
                            i22 = i14;
                            i24 = i13;
                        }
                    }
                }
            });
            of ofVar = new of();
            ofVar.a = i2;
            ofVar.b = iMax2;
            ofVar.c = iArr3;
            ofVar.d = fArr4;
            int i9 = z ? 128 : 256;
            int[] iArr4 = new int[width * i9];
            int[] iArr5 = new int[width];
            int[] iArr6 = new int[width];
            float[] fArr5 = new float[width];
            int i10 = i3;
            while (i10 < height) {
                int iMin = Math.min(i9, height - i10);
                int i11 = height;
                int i12 = width;
                bitmap.getPixels(iArr4, 0, width, 0, i10, width, iMin);
                int i13 = i10;
                float[] fArr6 = fArr5;
                int[] iArr7 = iArr6;
                int[] iArr8 = iArr5;
                int[] iArr9 = iArr4;
                int i14 = i9;
                qf.g(ofVar, iArr4, i12, i11, i13, i10 + iMin, iArr8, iArr7, fArr6);
                bitmap.setPixels(iArr9, 0, i12, 0, i13, i12, iMin);
                i10 = i13 + i14;
                height = i11;
                width = i12;
                fArr5 = fArr6;
                iArr6 = iArr7;
                iArr5 = iArr8;
                iArr4 = iArr9;
                i9 = i14;
            }
        } catch (Throwable unused2) {
        }
    }

    public final void b() {
        sv0 sv0Var = this.d;
        this.d = null;
        if (sv0Var != null) {
            sv0Var.m2 = null;
            sv0Var.n2 = Math.max(40L, 120L);
        }
    }

    public final void c(float f, float f2, float f3, float f4) {
        synchronized (this.b) {
            try {
                float f5 = qf.f(f);
                this.e = f5;
                this.g = f5;
                float f6 = qf.f(f2);
                this.f = f6;
                this.h = f6;
                if (f3 > 0.03f && f4 > 0.03f) {
                    this.i = Math.min(0.65f, f3);
                    this.j = Math.min(0.65f, f4);
                    this.k = SystemClock.uptimeMillis() + 650;
                }
                this.l = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(float f, float f2) {
        synchronized (this.b) {
            float f3 = qf.f(f);
            this.e = f3;
            this.g = f3;
            float f4 = qf.f(f2);
            this.f = f4;
            this.h = f4;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0L;
            this.l = true;
        }
        this.o = null;
        this.p = null;
    }

    public final void e(wf wfVar) {
        this.n = wfVar;
    }
}
