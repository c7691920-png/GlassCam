package defpackage;

import com.ellioxf.smoothcam.NativeEngine;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class yt0 {
    public final q61 a;
    public final float b;
    public final float c;
    public final float d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float j;
    public final long k;

    public yt0(q61 q61Var, float f, float f2, float f3, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f4, long j) {
        this.a = q61Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = fArr;
        this.f = fArr2;
        this.g = fArr3;
        this.h = fArr4;
        this.i = fArr5;
        this.j = f4;
        this.k = j;
    }

    public static yt0 a(q61 q61Var, int i, int i2) {
        float f;
        int i3;
        float f2;
        long j;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float fMax = Math.max(0.1f, q61Var.k);
        float fMax2 = Math.max(0.1f, (Math.max(1, i) / Math.max(1, i2)) * fMax);
        int i4 = q61Var.l;
        float fMin = i4 == 2 ? Math.min(0.47f, ((float) (((double) Math.min(i, i2)) / Math.hypot(i, i2))) * 0.94f) : i4 == 1 ? Math.min(0.55f, r61.e(i, i2) * 0.95f) : 0.72f;
        float f3 = q61Var.o;
        float f4 = (f3 < 0.45f || f3 > 1.12f) ? 1.0f : f3;
        long jMax = Math.max(-24000000L, Math.min(24000000L, q61Var.n));
        int i5 = q61Var.d;
        if (i5 < 16) {
            f = fMax2;
            i3 = i4;
            f2 = f4;
            j = jMax;
            fArr = null;
            fArr2 = null;
        } else if (NativeEngine.AVAILABLE) {
            float[] fArr6 = new float[i5 * 4];
            float[] fArr7 = new float[i5];
            NativeEngine.postSmoothPath(q61Var.a, q61Var.b, q61Var.c, i5, fArr6, fArr7);
            fArr = fArr6;
            f = fMax2;
            i3 = i4;
            f2 = f4;
            j = jMax;
            fArr2 = fArr7;
        } else {
            long[] jArrB = b(q61Var.a, q61Var.b, i5, 920000000L, 220000000L);
            long[] jArrB2 = b(q61Var.a, q61Var.b, i5, 560000000L, 150000000L);
            long[] jArr = q61Var.a;
            float[] fArrH = h(jArr, h(jArr, q61Var.b, i5, jArrB), i5, jArrB2);
            float[] fArr8 = new float[4];
            float[] fArr9 = new float[4];
            float[] fArr10 = {fArrH[0], fArrH[1], fArrH[2], fArrH[3]};
            int i6 = 0;
            float f5 = 0.0f;
            while (i6 < i5) {
                long j2 = jArr[i6];
                float fMin2 = i6 > 0 ? Math.min(0.1f, Math.max(0.001f, (j2 - jArr[i6 - 1]) * 1.0E-9f)) : 0.005f;
                float[] fArr11 = q61Var.b;
                d(jArr, fArr11, i5, j2 - 550000000, fArr8);
                d(jArr, fArr11, i5, j2 + 550000000, fArr9);
                float[] fArr12 = fArr8;
                float fAbs = Math.abs((fArr8[3] * fArr9[3]) + (fArr8[2] * fArr9[2]) + (fArr8[1] * fArr9[1]) + (fArr8[0] * fArr9[0]));
                float[] fArr13 = fArr9;
                float f6 = f4;
                float fAcos = ((float) Math.acos(Math.min(1.0f, fAbs))) * 2.0f;
                int i7 = i6 * 4;
                int i8 = i7 + 1;
                int i9 = i7 + 2;
                int i10 = i7 + 3;
                long j3 = jMax;
                float fAcos2 = ((float) Math.acos(Math.min(1.0f, Math.abs((fArr11[i10] * fArr10[3]) + (fArr11[i9] * fArr10[2]) + (fArr11[i8] * fArr10[1]) + (fArr11[i7] * fArr10[0]))))) * 2.0f;
                float fMax3 = Math.max(0.0f, Math.min(1.0f, (0.045f - fAcos) / 0.03f));
                float fMax4 = fMax3 * 0.88f * fMax3 * Math.max(0.0f, Math.min(1.0f, (0.065f - fAcos2) / 0.035f));
                float f7 = -fMin2;
                float f8 = f5;
                float fA = z1.a(fMax4, f8, 1.0f - ((float) Math.exp(f7 / (fMax4 < f8 ? 0.09f : 0.2f))), f8);
                float fExp = 1.0f - ((float) Math.exp(f7 / (fMax4 > 0.35f ? 3.5f : 0.1f)));
                float f9 = fArr10[0];
                float f10 = fArrH[i7];
                float f11 = fArr10[1];
                float f12 = (fArrH[i8] * f11) + (f9 * f10);
                int i11 = i4;
                float f13 = fArr10[2];
                float f14 = (fArrH[i9] * f13) + f12;
                float f15 = fArr10[3];
                float f16 = (fArrH[i10] * f15) + f14 < 0.0f ? -1.0f : 1.0f;
                float fB = z1.b(f16, f10, f9, fExp, f9);
                fArr10[0] = fB;
                float fB2 = z1.b(f16, fArrH[i8], f11, fExp, f11);
                fArr10[1] = fB2;
                float fB3 = z1.b(f16, fArrH[i9], f13, fExp, f13);
                fArr10[2] = fB3;
                float fB4 = z1.b(f16, fArrH[i10], f15, fExp, f15);
                fArr10[3] = fB4;
                float fSqrt = (float) Math.sqrt((fB4 * fB4) + (fB3 * fB3) + (fB2 * fB2) + (fB * fB));
                if (fSqrt > 1.0E-6f) {
                    fArr10[0] = fArr10[0] / fSqrt;
                    fArr10[1] = fArr10[1] / fSqrt;
                    fArr10[2] = fArr10[2] / fSqrt;
                    fArr10[3] = fArr10[3] / fSqrt;
                }
                if (fA > 0.005f) {
                    float f17 = fArrH[i7];
                    float f18 = fArr10[0];
                    float f19 = (fArrH[i10] * fArr10[3]) + ((fArrH[i9] * fArr10[2]) + ((fArrH[i8] * fArr10[1]) + (f17 * f18))) < 0.0f ? -1.0f : 1.0f;
                    fArrH[i7] = z1.b(f19, f18, f17, fA, f17);
                    float f20 = fArrH[i8];
                    fArrH[i8] = z1.b(f19, fArr10[1], f20, fA, f20);
                    float f21 = fArrH[i9];
                    fArrH[i9] = z1.b(f19, fArr10[2], f21, fA, f21);
                    float f22 = fArrH[i10];
                    float fB5 = z1.b(f19, fArr10[3], f22, fA, f22);
                    fArrH[i10] = fB5;
                    float f23 = fArrH[i7];
                    float f24 = fArrH[i8];
                    float f25 = (f24 * f24) + (f23 * f23);
                    float f26 = fArrH[i9];
                    float fSqrt2 = (float) Math.sqrt((fB5 * fB5) + (f26 * f26) + f25);
                    if (fSqrt2 > 1.0E-6f) {
                        fArrH[i7] = fArrH[i7] / fSqrt2;
                        fArrH[i8] = fArrH[i8] / fSqrt2;
                        fArrH[i9] = fArrH[i9] / fSqrt2;
                        fArrH[i10] = fArrH[i10] / fSqrt2;
                    }
                }
                i6++;
                fArr9 = fArr13;
                fArr8 = fArr12;
                f4 = f6;
                i4 = i11;
                jMax = j3;
                f5 = fA;
                fMax2 = fMax2;
            }
            f = fMax2;
            i3 = i4;
            f2 = f4;
            j = jMax;
            float f27 = 0.0f;
            float[] fArr14 = new float[i5];
            int i12 = 0;
            while (i12 < i5) {
                long j4 = jArr[i12];
                int i13 = -28;
                float fSin = f27;
                float fCos = fSin;
                while (true) {
                    fArr5 = q61Var.c;
                    if (i13 > 28) {
                        break;
                    }
                    float fE = e(jArr, fArr5, i5, ((420000000 * ((long) i13)) / 28) + j4);
                    float f28 = zt0.b[i13 + 28];
                    long j5 = j4;
                    double d = fE;
                    fSin += ((float) Math.sin(d)) * f28;
                    fCos += ((float) Math.cos(d)) * f28;
                    i13++;
                    jArr = jArr;
                    j4 = j5;
                }
                long[] jArr2 = jArr;
                fArr14[i12] = (fCos * fCos) + (fSin * fSin) > 1.0E-6f ? (float) Math.atan2(fSin, fCos) : fArr5[i12];
                i12++;
                jArr = jArr2;
                f27 = 0.0f;
            }
            fArr2 = fArr14;
            fArr = fArrH;
        }
        int i14 = q61Var.i;
        float[] fArr15 = new float[i14];
        float[] fArr16 = new float[i14];
        float f29 = 1.0f - fMin;
        float f30 = f * 0.985f * f29;
        float f31 = 0.985f * fMax * f29;
        int i15 = q61Var.m;
        if (i14 >= 4 && (fArr3 = q61Var.g) != null && (fArr4 = q61Var.h) != null && fArr3.length >= i14 && fArr4.length >= i14) {
            float[] fArr17 = new float[i14];
            float[] fArr18 = new float[i14];
            for (int i16 = 1; i16 < i14; i16++) {
                int i17 = i16 - 1;
                fArr17[i16] = fArr17[i17] + fArr3[i16];
                fArr18[i16] = fArr18[i17] + fArr4[i16];
            }
            int i18 = i15 <= 2 ? 16 : 24;
            float[] fArrG = g(fArr17, i14, i18);
            float[] fArrG2 = g(fArr18, i14, i18);
            float f32 = i15 <= 2 ? 0.3f : 0.88f;
            int i19 = 0;
            while (i19 < i14) {
                fArr15[i19] = i(fArr17[i19] - fArrG[i19], f30 * f32);
                fArr16[i19] = i(fArr18[i19] - fArrG2[i19], f31 * f32);
                i19++;
                fArr17 = fArr17;
                fArrG = fArrG;
            }
        }
        float[] fArr19 = new float[i14];
        Arrays.fill(fArr19, 1.0f);
        if (i14 >= 4 && i3 == 0) {
            float[] fArr20 = new float[i14];
            float[] fArr21 = new float[4];
            float[] fArr22 = new float[4];
            float fMax5 = Math.max(1.0E-4f, f30);
            float fMax6 = Math.max(1.0E-4f, f31);
            int i20 = 0;
            while (i20 < i14) {
                float f33 = fArr15[i20];
                float f34 = fArr16[i20];
                if (i15 <= 2 && fArr != null && i5 >= 16) {
                    long j6 = q61Var.f[i20] + j;
                    d(q61Var.a, q61Var.b, i5, j6, fArr21);
                    d(q61Var.a, fArr, i5, j6, fArr22);
                    float[] fArrC = c(fArr21, fArr22, q61Var.j);
                    f33 = (fArrC[0] * f2) + f33;
                    f34 = (fArrC[1] * f2) + f34;
                }
                float fMax7 = Math.max(Math.abs(f33) / fMax5, Math.abs(f34) / fMax6);
                fArr20[i20] = fMax7 > 0.8f ? Math.max(0.925f, 1.0f - ((fMax7 - 0.8f) * 0.16f)) : 1.0f;
                i20++;
                i15 = i15;
            }
            float[] fArrG3 = g(fArr20, i14, 32);
            for (int i21 = 0; i21 < i14; i21++) {
                float f35 = fArrG3[i21];
                float fMin3 = Math.min(1.0f, Math.max(0.925f, Math.min(f35, (0.65f * f35) + (fArr20[i21] * 0.35f))));
                if (fMin3 > 0.998f) {
                    fMin3 = 1.0f;
                }
                fArr19[i21] = fMin3;
            }
        }
        return new yt0(q61Var, f, fMax, fMin, fArr, fArr2, fArr15, fArr16, fArr19, f2, j);
    }

    public static long[] b(long[] jArr, float[] fArr, int i, long j, long j2) {
        long[] jArr2 = new long[i];
        float[] fArr2 = new float[4];
        float[] fArr3 = new float[4];
        float[] fArr4 = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            long j3 = jArr[i2];
            d(jArr, fArr, i, j3 - 140000000, fArr2);
            d(jArr, fArr, i, j3 + 140000000, fArr3);
            fArr4[i2] = (((float) Math.acos(Math.min(1.0f, Math.abs((fArr2[3] * fArr3[3]) + ((fArr2[2] * fArr3[2]) + ((fArr2[1] * fArr3[1]) + (fArr2[0] * fArr3[0]))))))) * 2.0f) / 0.28f;
        }
        float[] fArrG = g(fArr4, i, Math.min(28, Math.max(4, i / 20)));
        for (int i3 = 0; i3 < i; i3++) {
            float f = fArrG[i3] / 0.72f;
            jArr2[i3] = j2 + ((long) Math.round((j - j2) * (1.0f / (((0.95f * f) * f) + 1.0f))));
        }
        return jArr2;
    }

    public static float[] c(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArr4;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr2[0];
        float f6 = fArr2[1];
        float f7 = fArr2[2];
        float f8 = fArr2[3];
        float f9 = (f4 * f8) + (f3 * f7) + (f2 * f6) + (f * f5);
        float f10 = (f4 * f7) + (((f * f6) - (f2 * f5)) - (f3 * f8));
        float f11 = (((f2 * f8) + (f * f7)) - (f3 * f5)) - (f4 * f6);
        float f12 = ((f3 * f6) + ((f * f8) - (f2 * f7))) - (f4 * f5);
        if (f9 < 0.0f) {
            f9 = -f9;
            f10 = -f10;
            f11 = -f11;
            f12 = -f12;
        }
        float[] fArr5 = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        float fSqrt = (float) Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10));
        if (fSqrt < 1.0E-7f) {
            fArr4 = fArr5;
        } else {
            double dAtan2 = ((float) Math.atan2(fSqrt, f9)) * 2.0f * 0.5f;
            fArr4 = fArr5;
            float fSin = ((float) Math.sin(dAtan2)) / fSqrt;
            float fCos = (float) Math.cos(dAtan2);
            float f13 = f10 * fSin;
            float f14 = f11 * fSin;
            float f15 = f12 * fSin;
            float f16 = f14 * f14;
            float f17 = f15 * f15;
            float fZ = z1.z(f16, f17, 2.0f, 1.0f);
            float f18 = f13 * f14;
            float f19 = f15 * fCos;
            float f20 = f13 * f15;
            float f21 = f14 * fCos;
            float f22 = f13 * f13;
            float fZ2 = z1.z(f22, f17, 2.0f, 1.0f);
            float f23 = f14 * f15;
            float f24 = f13 * fCos;
            float fZ3 = z1.z(f22, f16, 2.0f, 1.0f);
            float f25 = fArr3[0];
            float f26 = fArr3[4];
            float f27 = fArr3[8];
            fArr4[0] = f25 * f25 * fZ;
            float f28 = f25 * f26;
            fArr4[1] = (f18 - f19) * 2.0f * f28;
            float f29 = f25 * f27;
            fArr4[2] = (f20 + f21) * 2.0f * f29;
            fArr4[3] = f28 * (f18 + f19) * 2.0f;
            fArr4[4] = f26 * f26 * fZ2;
            float f30 = f26 * f27;
            fArr4[5] = (f23 - f24) * 2.0f * f30;
            fArr4[6] = f29 * (f20 - f21) * 2.0f;
            fArr4[7] = f30 * (f23 + f24) * 2.0f;
            fArr4[8] = f27 * f27 * fZ3;
        }
        double dMax = Math.max(0.35f, fArr4[8]);
        return new float[]{(float) Math.atan2(fArr4[2], dMax), (float) Math.atan2(fArr4[5], dMax)};
    }

    public static void d(long[] jArr, float[] fArr, int i, long j, float[] fArr2) {
        if (j <= jArr[0]) {
            fArr2[0] = fArr[0];
            fArr2[1] = fArr[1];
            fArr2[2] = fArr[2];
            fArr2[3] = fArr[3];
            return;
        }
        int i2 = i - 1;
        if (j >= jArr[i2]) {
            int i3 = i2 * 4;
            fArr2[0] = fArr[i3];
            fArr2[1] = fArr[i3 + 1];
            fArr2[2] = fArr[i3 + 2];
            fArr2[3] = fArr[i3 + 3];
            return;
        }
        int i4 = 0;
        while (i2 - i4 > 1) {
            int i5 = (i4 + i2) >>> 1;
            if (jArr[i5] <= j) {
                i4 = i5;
            } else {
                i2 = i5;
            }
        }
        long j2 = jArr[i2];
        long j3 = jArr[i4];
        long j4 = j2 - j3;
        float fMax = j4 > 0 ? Math.max(0.0f, Math.min(1.0f, (j - j3) / j4)) : 0.0f;
        int i6 = i4 * 4;
        int i7 = i2 * 4;
        float f = fArr[i6];
        float f2 = fArr[i7];
        float f3 = fArr[i6 + 1];
        float f4 = fArr[i7 + 1];
        float f5 = fArr[i6 + 2];
        float f6 = fArr[i7 + 2];
        float f7 = (f5 * f6) + (f3 * f4) + (f * f2);
        float f8 = fArr[i6 + 3];
        float f9 = fArr[i7 + 3];
        float f10 = (f8 * f9) + f7 < 0.0f ? -1.0f : 1.0f;
        float fB = z1.b(f10, f2, f, fMax, f);
        float fB2 = z1.b(f10, f4, f3, fMax, f3);
        float fB3 = z1.b(f10, f6, f5, fMax, f5);
        float fB4 = z1.b(f10, f9, f8, fMax, f8);
        float fSqrt = (float) Math.sqrt((fB4 * fB4) + (fB3 * fB3) + (fB2 * fB2) + (fB * fB));
        if (fSqrt > 1.0E-6f) {
            fArr2[0] = fB / fSqrt;
            fArr2[1] = fB2 / fSqrt;
            fArr2[2] = fB3 / fSqrt;
            fArr2[3] = fB4 / fSqrt;
            return;
        }
        fArr2[0] = 1.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 0.0f;
        fArr2[3] = 0.0f;
    }

    public static float e(long[] jArr, float[] fArr, int i, long j) {
        int i2 = 0;
        if (j <= jArr[0]) {
            return fArr[0];
        }
        int i3 = i - 1;
        if (j >= jArr[i3]) {
            return fArr[i3];
        }
        while (i3 - i2 > 1) {
            int i4 = (i2 + i3) >>> 1;
            if (jArr[i4] <= j) {
                i2 = i4;
            } else {
                i3 = i4;
            }
        }
        long j2 = jArr[i3];
        long j3 = jArr[i2];
        long j4 = j2 - j3;
        float fMax = j4 > 0 ? Math.max(0.0f, Math.min(1.0f, (j - j3) / j4)) : 0.0f;
        float f = fArr[i3] - fArr[i2];
        while (f > 3.141592653589793d) {
            f -= 6.2831855f;
        }
        while (f < -3.141592653589793d) {
            f += 6.2831855f;
        }
        return (f * fMax) + fArr[i2];
    }

    public static float[] g(float[] fArr, int i, int i2) {
        float[] fArr2 = new float[i];
        if (i <= 0) {
            return fArr2;
        }
        if (NativeEngine.AVAILABLE) {
            NativeEngine.smooth1DZeroPhase(fArr, fArr2, i, i2);
            return fArr2;
        }
        int i3 = i - 1;
        int iMax = Math.max(1, Math.min(i2, i3));
        float fMax = Math.max(1.0f, iMax * 0.45f);
        float f = 0.5f / (fMax * fMax);
        float[] fArr3 = new float[(iMax * 2) + 1];
        for (int i4 = -iMax; i4 <= iMax; i4++) {
            fArr3[i4 + iMax] = (float) Math.exp((-(i4 * i4)) * f);
        }
        for (int i5 = 0; i5 < i; i5++) {
            int iMin = Math.min(i3, i5 + iMax);
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int iMax2 = Math.max(0, i5 - iMax); iMax2 <= iMin; iMax2++) {
                float f4 = fArr3[(iMax2 - i5) + iMax];
                f3 += fArr[iMax2] * f4;
                f2 += f4;
            }
            fArr2[i5] = f2 > 1.0E-6f ? f3 / f2 : fArr[i5];
        }
        return fArr2;
    }

    public static float[] h(long[] jArr, float[] fArr, int i, long[] jArr2) {
        int i2 = i;
        float[] fArr2 = new float[i2 * 4];
        float[] fArr3 = new float[4];
        int i3 = 0;
        while (i3 < i2) {
            long j = jArr[i3];
            long j2 = jArr2[i3];
            int i4 = i3 * 4;
            float f = fArr[i4];
            int i5 = i4 + 1;
            float f2 = fArr[i5];
            int i6 = i4 + 2;
            float f3 = fArr[i6];
            int i7 = i4 + 3;
            float f4 = fArr[i7];
            int i8 = -28;
            float f5 = 0.0f;
            float fA = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 <= 28) {
                int i9 = i3;
                long j3 = ((((long) i8) * j2) / 28) + j;
                float f8 = f5;
                long j4 = j;
                float f9 = fA;
                float f10 = f6;
                long j5 = j2;
                float f11 = f7;
                int i10 = i8;
                d(jArr, fArr, i, j3, fArr3);
                float f12 = fArr3[0];
                float f13 = fArr3[1];
                float f14 = fArr3[2];
                float f15 = (f14 * f3) + (f13 * f2) + (f12 * f);
                float f16 = fArr3[3];
                float f17 = (f16 * f4) + f15 < 0.0f ? -1.0f : 1.0f;
                float f18 = zt0.b[i10 + 28];
                float fA2 = z1.A(f17, f12, f18, f10);
                float fA3 = z1.A(f17, f13, f18, f11);
                fA = z1.A(f17, f14, f18, f9);
                float fA4 = z1.A(f17, f16, f18, f8);
                i8 = i10 + 1;
                i3 = i9;
                j = j4;
                j2 = j5;
                f6 = fA2;
                f5 = fA4;
                f7 = fA3;
            }
            float f19 = f5;
            float f20 = fA;
            float f21 = f6;
            float f22 = f7;
            int i11 = i3;
            float fSqrt = (float) Math.sqrt((f19 * f19) + (f20 * f20) + (f22 * f22) + (f21 * f21));
            if (fSqrt > 1.0E-6f) {
                fArr2[i4] = f21 / fSqrt;
                fArr2[i5] = f22 / fSqrt;
                fArr2[i6] = f20 / fSqrt;
                fArr2[i7] = f19 / fSqrt;
            } else {
                fArr2[i4] = f;
                fArr2[i5] = f2;
                fArr2[i6] = f3;
                fArr2[i7] = f4;
            }
            i3 = i11 + 1;
            i2 = i;
        }
        return fArr2;
    }

    public static float i(float f, float f2) {
        if (f2 <= 1.0E-6f) {
            return 0.0f;
        }
        float fAbs = Math.abs(f);
        float f3 = 0.78f * f2;
        if (fAbs <= f3) {
            return f;
        }
        float f4 = f2 - f3;
        float fTanh = (f4 * ((float) Math.tanh((fAbs - f3) / Math.max(1.0E-6f, f4)))) + f3;
        return f >= 0.0f ? Math.min(f2, fTanh) : Math.max(-f2, -fTanh);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:62:0x016e A[PHI: r1 r7
  0x016e: PHI (r1v15 float) = (r1v14 float), (r1v14 float), (r1v14 float), (r1v23 float) binds: [B:24:0x00a3, B:26:0x00a7, B:28:0x00ab, B:61:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x016e: PHI (r7v8 float) = (r7v7 float), (r7v7 float), (r7v7 float), (r7v10 float) binds: [B:24:0x00a3, B:26:0x00a7, B:28:0x00ab, B:61:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f(long j, float[] fArr) {
        char c;
        char c2;
        float f;
        float fCos;
        float fSin;
        float f2;
        float f3;
        float f4;
        float[] fArr2;
        long jRound;
        long j2;
        float[] fArr3;
        float[] fArr4;
        float fE;
        int i;
        q61 q61Var = this.a;
        int i2 = q61Var.i;
        float[] fArr5 = {0.0f, 0.0f, 1.0f};
        long[] jArr = q61Var.e;
        if (i2 <= 0) {
            c2 = 2;
            c = 1;
        } else {
            long j3 = jArr[0];
            float[] fArr6 = this.i;
            float[] fArr7 = this.h;
            float[] fArr8 = this.g;
            if (j <= j3) {
                fArr5[0] = fArr8[0];
                fArr5[1] = fArr7[0];
                fArr5[2] = fArr6[0];
            } else {
                int i3 = i2 - 1;
                if (j >= jArr[i3]) {
                    fArr5[0] = fArr8[i3];
                    fArr5[1] = fArr7[i3];
                    fArr5[2] = fArr6[i3];
                } else {
                    int i4 = 0;
                    while (i3 - i4 > 1) {
                        int i5 = (i4 + i3) >>> 1;
                        if (jArr[i5] <= j) {
                            i4 = i5;
                        } else {
                            i3 = i5;
                        }
                    }
                    long j4 = jArr[i3];
                    long j5 = jArr[i4];
                    long j6 = j4 - j5;
                    float fMax = j6 > 0 ? Math.max(0.0f, Math.min(1.0f, (j - j5) / j6)) : 0.0f;
                    float f5 = fArr8[i4];
                    fArr5[0] = z1.a(fArr8[i3], f5, fMax, f5);
                    float f6 = fArr7[i4];
                    c = 1;
                    fArr5[1] = z1.a(fArr7[i3], f6, fMax, f6);
                    float f7 = fArr6[i4];
                    float fA = z1.a(fArr6[i3], f7, fMax, f7);
                    c2 = 2;
                    fArr5[2] = fA;
                }
            }
            c2 = 2;
            c = 1;
        }
        float f8 = fArr5[0];
        float f9 = fArr5[c];
        float f10 = fArr5[c2];
        int i6 = q61Var.d;
        int i7 = q61Var.l;
        if (i6 < 16 || this.e == null || (fArr2 = this.f) == null) {
            f = 0.0f;
        } else {
            long[] jArr2 = q61Var.a;
            int i8 = q61Var.i;
            if (i8 <= 0) {
                j2 = jArr2[0];
            } else {
                long j7 = jArr[0];
                long[] jArr3 = q61Var.f;
                if (j <= j7) {
                    j2 = jArr3[0];
                } else {
                    int i9 = i8 - 1;
                    if (j >= jArr[i9]) {
                        jRound = jArr3[i9];
                    } else {
                        int i10 = 0;
                        for (int i11 = 1; i9 - i10 > i11; i11 = 1) {
                            int i12 = (i10 + i9) >>> i11;
                            if (jArr[i12] <= j) {
                                i10 = i12;
                            } else {
                                i9 = i12;
                            }
                        }
                        long j8 = jArr[i9];
                        long j9 = jArr[i10];
                        long j10 = j8 - j9;
                        if (j10 <= 0) {
                            j2 = jArr3[i10];
                        } else {
                            double d = (j - j9) / j10;
                            long j11 = jArr3[i10];
                            jRound = j11 + Math.round((jArr3[i9] - j11) * d);
                        }
                    }
                    long j12 = jRound + this.k;
                    fArr3 = new float[4];
                    fArr4 = new float[4];
                    d(q61Var.a, q61Var.b, q61Var.d, j12, fArr3);
                    d(q61Var.a, this.e, q61Var.d, j12, fArr4);
                    fE = e(jArr2, fArr2, i6, j12);
                    if (i7 == 1) {
                        fE = Math.max(-0.7853982f, Math.min(0.7853982f, fE));
                        i = 2;
                    } else {
                        i = 2;
                        if (i7 != 2) {
                            fE = 0.0f;
                        }
                    }
                    f = -fE;
                    if (q61Var.m <= i) {
                        float[] fArrC = c(fArr3, fArr4, q61Var.j);
                        float f11 = fArrC[0];
                        float f12 = this.j;
                        f8 += f11 * f12;
                        f9 += fArrC[1] * f12;
                        if (i7 == 0) {
                            f = 0.0f;
                        }
                    }
                }
            }
            jRound = j2;
            long j13 = jRound + this.k;
            fArr3 = new float[4];
            fArr4 = new float[4];
            d(q61Var.a, q61Var.b, q61Var.d, j13, fArr3);
            d(q61Var.a, this.e, q61Var.d, j13, fArr4);
            fE = e(jArr2, fArr2, i6, j13);
            if (i7 == 1) {
                fE = Math.max(-0.7853982f, Math.min(0.7853982f, fE));
                i = 2;
            } else {
                i = 2;
                if (i7 != 2) {
                    fE = 0.0f;
                }
            }
            f = -fE;
            if (q61Var.m <= i) {
                float[] fArrC2 = c(fArr3, fArr4, q61Var.j);
                float f13 = fArrC2[0];
                float f14 = this.j;
                f8 += f13 * f14;
                f9 += fArrC2[1] * f14;
                if (i7 == 0) {
                    f = 0.0f;
                }
            }
        }
        float f15 = this.b;
        float f16 = f15 * 0.985f;
        float f17 = this.c;
        float f18 = 0.985f * f17;
        float f19 = this.d * f10;
        if (i7 == 0) {
            f3 = f15 * f19;
            f2 = f17 * f19;
            f4 = f19;
            fCos = 1.0f;
            fSin = 0.0f;
        } else {
            double d2 = f;
            fCos = (float) Math.cos(d2);
            fSin = (float) Math.sin(d2);
            float fAbs = Math.abs(fCos);
            float fAbs2 = Math.abs(fSin);
            float f20 = f15 * f19;
            float f21 = f17 * f19;
            float f22 = (f20 * fAbs) + (f21 * fAbs2);
            f2 = (f21 * fAbs) + (f20 * fAbs2);
            if (f22 > f16 || f2 > f18) {
                float fMin = Math.min(f16 / Math.max(1.0E-5f, f22), f18 / Math.max(1.0E-5f, f2));
                f19 *= fMin;
                f2 *= fMin;
                f3 = f22 * fMin;
                f4 = f19;
            } else {
                f4 = f19;
                f3 = f22;
            }
        }
        float fMax2 = Math.max(0.0f, f16 - f3);
        float fMax3 = Math.max(0.0f, f18 - f2);
        float fI = i(f8, fMax2);
        float fI2 = i(f9, fMax3);
        fArr[0] = fI;
        fArr[1] = fI2;
        fArr[2] = fCos;
        fArr[3] = fSin;
        fArr[4] = f19;
        fArr[5] = f4;
    }
}
