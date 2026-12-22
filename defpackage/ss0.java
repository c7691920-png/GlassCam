package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ss0 {
    public static final float[][] a = {new float[]{1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f}, new float[]{1.38f, 1.1f, 0.005f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f}, new float[]{1.3f, 1.11f, 0.005f, 1.0f, 0.0f, 0.93f, 0.99f, 1.08f, 0.0f, 0.0f, 0.0f}, new float[]{1.28f, 1.09f, 0.005f, 1.0f, 0.0f, 1.05f, 1.0f, 0.92f, 0.0f, 0.0f, 0.0f}, new float[]{0.82f, 1.32f, -0.015f, 1.14f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f}, new float[]{0.78f, 1.32f, -0.015f, 1.12f, 0.0f, 0.93f, 0.99f, 1.08f, 0.0f, 0.0f, 0.0f}, new float[]{0.84f, 1.3f, -0.015f, 1.12f, 0.0f, 1.06f, 1.0f, 0.9f, 0.0f, 0.0f, 0.0f}, new float[]{1.0f, 1.48f, -0.03f, 1.16f, 0.0f, 1.0f, 1.0f, 1.0f, 0.3f, 0.59f, 0.11f}, new float[]{1.0f, 1.12f, 0.035f, 0.98f, 0.045f, 0.98f, 1.0f, 1.03f, 0.3f, 0.59f, 0.11f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f, 0.03f, 1.0f, 1.0f, 1.0f, 0.3f, 0.59f, 0.11f}};
    public static final int[] b = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2};
    public static final String[] c = {"Standard", "Cool Rose", "Neutral", "Amber", "Rose Gold", "Gold", "Vibrant", "Natural", "Luminous", "Dramatic", "Quiet", "Cozy", "Ethereal", "Muted B&W", "Stark B&W"};
    public static final int[] d = {-2567992, -553037, -3616036, -24765, -809341, -11930, -38015, -7690087, -464479, -8942429, -6969946, -1733082, -6042629, -5062973, -10260878};
    public static final float[][] e = {new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.55f, 0.06f, 0.05f, 0.0f, 0.1f, 0.0f, 0.1f, -0.07f, 0.13f, -0.04f, 0.0f, 0.07f, -0.75f}, new float[]{0.0f, -0.1f, 0.55f, 0.04f, 0.04f, 0.0f, -0.1f, 0.0f, -0.05f, 0.02f, 0.05f, 0.0f, 0.01f, 0.02f, -0.45f}, new float[]{0.0f, 0.15f, 0.6f, 0.08f, -0.04f, 0.0f, 0.16f, 0.0f, 0.18f, 0.04f, -0.18f, 0.05f, 0.0f, -0.06f, 0.9f}, new float[]{0.05f, 0.1f, 0.6f, 0.04f, 0.07f, 0.012f, 0.14f, 0.0f, 0.16f, -0.02f, 0.04f, 0.04f, -0.02f, 0.02f, 0.6f}, new float[]{0.1f, 0.15f, 0.6f, 0.07f, 0.06f, 0.0f, 0.18f, 0.0f, 0.17f, 0.09f, -0.2f, 0.04f, 0.02f, -0.07f, 0.85f}, new float[]{0.05f, 0.45f, 0.7f, 0.15f, 0.05f, 0.0f, 0.44f, 0.0f, 0.05f, 0.03f, 0.06f, -0.02f, 0.0f, 0.03f, 0.15f}, new float[]{-0.08f, -0.12f, 0.7f, 0.26f, -0.1f, 0.0f, -0.08f, 0.0f, 0.03f, 0.02f, -0.04f, -0.04f, -0.02f, 0.02f, 0.1f}, new float[]{0.38f, 0.05f, 0.7f, -0.14f, 0.26f, 0.024f, 0.12f, 0.0f, 0.08f, 0.06f, 0.04f, 0.02f, 0.03f, 0.05f, 0.25f}, new float[]{-0.48f, -0.1f, 0.75f, 0.38f, -0.22f, 0.0f, -0.1f, 0.0f, 0.02f, 0.0f, -0.05f, -0.06f, -0.02f, 0.05f, 0.0f}, new float[]{-0.22f, -0.38f, 0.75f, 0.08f, -0.04f, 0.052f, -0.28f, 0.0f, -0.05f, 0.03f, 0.07f, 0.03f, 0.04f, 0.08f, -0.25f}, new float[]{-0.16f, -0.05f, 0.75f, 0.14f, -0.07f, 0.028f, 0.06f, 0.0f, 0.18f, 0.07f, -0.16f, 0.07f, 0.03f, -0.07f, 0.7f}, new float[]{0.42f, -0.22f, 0.75f, -0.2f, 0.28f, 0.045f, -0.14f, 0.0f, 0.05f, 0.06f, 0.12f, 0.03f, 0.04f, 0.1f, -0.2f}, new float[]{-0.1f, -1.0f, 0.85f, 0.1f, 0.05f, 0.056f, 0.0f, 1.0f, 0.01f, 0.0f, -0.01f, 0.01f, 0.01f, 0.02f, 0.0f}, new float[]{-0.58f, -1.0f, 0.9f, 0.46f, -0.25f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}};
    public static volatile int f = 0;
    public static volatile float g = 0.0f;
    public static volatile float h = 0.0f;
    public static volatile float i = 1.0f;
    public static volatile float j = 0.0f;
    public static volatile float k = 0.0f;
    public static volatile float l = 0.0f;
    public static volatile float m = 0.0f;
    public static volatile float n = 0.0f;
    public static volatile float o = 0.0f;
    public static volatile float p = 0.0f;
    public static volatile float q = 0.0f;
    public static volatile float r = 0.0f;
    public static final float[] s = new float[256];
    public static final float[] t = new float[256];
    public static final int[] u = new int[1025];

    static {
        for (int i2 = 0; i2 < 256; i2++) {
            double d2 = ((double) i2) / 255.0d;
            s[i2] = (float) (d2 <= 0.04045d ? d2 / 12.92d : Math.pow((0.055d + d2) / 1.055d, 2.4d));
            t[i2] = (float) Math.pow(Math.max(1.0E-4d, d2), 2.2d);
        }
        for (int i3 = 0; i3 <= 1024; i3++) {
            u[i3] = f((float) (Math.pow(((double) i3) / 1024.0d, 0.45454545454545453d) * 255.0d));
        }
    }

    public static float a(float f2) {
        if (f2 <= 0.0f) {
            return 0.15049f;
        }
        if (f2 >= 0.01f) {
            float fLog = (float) ((Math.log(((double) f2) + 0.00964052d) * 1.4426950408889634d * 0.08550479d) + 0.69336945d);
            if (fLog < 0.0f) {
                return 0.0f;
            }
            if (fLog > 1.0f) {
                return 1.0f;
            }
            return fLog;
        }
        float f3 = f2 + 0.05641088f;
        float f4 = 47.287113f * f3 * f3;
        if (f4 < 0.0f) {
            return 0.0f;
        }
        if (f4 > 1.0f) {
            return 1.0f;
        }
        return f4;
    }

    public static void b(Bitmap bitmap, te0 te0Var, float f2, int i2, rs0 rs0Var) {
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        boolean z2;
        float f13;
        boolean z3;
        boolean z4;
        int[] iArr;
        int i12;
        int i13;
        float[] fArr;
        if (bitmap == null || !yh.isSealIntact()) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fMax = te0Var != null ? Math.max(0.0f, Math.min(1.0f, f2)) : 0.0f;
        boolean z5 = te0Var != null && fMax > 0.001f && te0Var.a >= 2;
        boolean z6 = z5 && te0Var.c;
        int iE = e(i2);
        boolean z7 = iE != 0;
        boolean z8 = rs0Var.a;
        boolean z9 = rs0Var.b;
        boolean z10 = rs0Var.c;
        if (z5 || z7 || z8 || z9 || z10) {
            float f14 = z10 ? rs0Var.l : 0.0f;
            float fMax2 = z10 ? Math.max(0.15f, rs0Var.m + 1.0f) : 1.0f;
            double radians = z10 ? Math.toRadians(rs0Var.n) : 0.0d;
            float fCos = z10 ? (float) Math.cos(radians) : 1.0f;
            float fSin = z10 ? (float) Math.sin(radians) : 0.0f;
            int i14 = z5 ? te0Var.a : 0;
            float[] fArr2 = z5 ? te0Var.b : null;
            float f15 = 255.0f;
            float f16 = z5 ? (i14 - 1) / 255.0f : 0.0f;
            float f17 = z5 ? i14 - 1.0f : 0.0f;
            final int i15 = i14 * 3;
            final int i16 = i15 * i14;
            int i17 = 256;
            int[] iArr2 = z7 ? new int[256] : null;
            float f18 = 1.0E-4f;
            if (z7) {
                float[] fArr3 = a[iE];
                float f19 = fArr3[0];
                float f20 = fArr3[1];
                float f21 = fArr3[2];
                float f22 = fArr3[3];
                float f23 = fArr3[4];
                int iRound = Math.round(fArr3[5] * 256.0f);
                int iRound2 = Math.round(fArr3[6] * 256.0f);
                int iRound3 = Math.round(fArr3[7] * 256.0f);
                int iRound4 = Math.round(fArr3[8] * 256.0f);
                int iRound5 = Math.round(fArr3[9] * 256.0f);
                int iRound6 = Math.round(fArr3[10] * 256.0f);
                boolean z11 = (fArr3[8] + fArr3[9]) + fArr3[10] > 0.01f;
                int iRound7 = Math.round(f19 * 256.0f);
                int i18 = 256 - iRound7;
                int i19 = 0;
                while (i19 < i17) {
                    iArr2[i19] = f((((1.0f - f23) * (((((float) Math.pow(Math.max(f18, i19 / f15), f22)) - 0.5f) * f20) + 0.5f + f21)) + f23) * 255.0f);
                    i19++;
                    i14 = i14;
                    f15 = 255.0f;
                    i17 = 256;
                    f18 = 1.0E-4f;
                }
                i3 = i14;
                i11 = i18;
                i10 = iRound7;
                z = z11;
                i7 = iRound;
                i8 = iRound2;
                i9 = iRound3;
                i4 = iRound4;
                i5 = iRound5;
                i6 = iRound6;
            } else {
                i3 = i14;
                z = false;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                i11 = 0;
            }
            int[] iArr3 = z8 ? new int[256] : null;
            if (z8) {
                float[] fArr4 = e[g(rs0Var.d)];
                float fMax3 = Math.max(0.0f, Math.min(1.0f, rs0Var.g));
                float f24 = rs0Var.e * fMax3;
                float f25 = rs0Var.f * fMax3;
                float f26 = fArr4[6] * fMax3;
                float f27 = fArr4[7] * fMax3;
                float f28 = fArr4[8] * fMax3;
                float f29 = fArr4[9] * fMax3;
                float f30 = fArr4[10] * fMax3;
                float f31 = fArr4[11] * fMax3;
                float f32 = fArr4[12] * fMax3;
                float f33 = fArr4[13] * fMax3;
                float f34 = fArr4[14] * fMax3;
                float f35 = fArr4[3] * fMax3;
                float f36 = fArr4[4] * fMax3;
                float f37 = fArr4[5] * fMax3;
                float fMax4 = Math.max(0.4f, Math.min(2.15f, (1.0f - (0.42f * f24)) - (f36 * 0.24f)));
                float fMax5 = Math.max(0.65f, Math.min(1.85f, (f35 + 1.0f) - (f24 * 0.34f)));
                float fMax6 = Math.max(-0.35f, Math.min(0.85f, 0.65f * (fMax5 - 1.0f)));
                float fA = z1.a(1.0f, fMax5, 0.45f, fMax5);
                int i20 = 0;
                for (int i21 = 256; i20 < i21; i21 = 256) {
                    int i22 = i20;
                    float fPow = (float) Math.pow(Math.max(1.0E-4f, i20 / 255.0f), fMax4);
                    iArr3[i22] = f((((1.0f - f37) * ((((((((3.0f - (fPow * 2.0f)) * (fPow * fPow)) - fPow) * fMax6) + fPow) - 0.5f) * fA) + 0.5f)) + f37) * 255.0f);
                    i20 = i22 + 1;
                }
                f3 = f25;
                f5 = f27;
                f4 = f26;
                f9 = f30;
                f8 = f29;
                f7 = f28;
                f10 = f31;
                f11 = f32;
                f12 = f33;
                f6 = f34;
            } else {
                f3 = 0.0f;
                f4 = 0.0f;
                f5 = 0.0f;
                f6 = 0.0f;
                f7 = 0.0f;
                f8 = 0.0f;
                f9 = 0.0f;
                f10 = 0.0f;
                f11 = 0.0f;
                f12 = 0.0f;
            }
            float f38 = z9 ? rs0Var.h : 0.0f;
            float f39 = z9 ? rs0Var.k : 0.0f;
            float f40 = z9 ? rs0Var.j : 0.0f;
            float f41 = z9 ? rs0Var.i : 0.0f;
            if (!z9 || f41 <= 0.001f || width <= 4 || height <= 4) {
                z2 = z;
                f13 = f39;
                z3 = z10;
                z4 = z8;
                iArr = null;
                i12 = 0;
                i13 = 0;
            } else {
                int iMax = Math.max(24, width / 16);
                int iMax2 = Math.max(24, height / 16);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
                int i23 = iMax * iMax2;
                int[] iArr4 = new int[i23];
                bitmapCreateScaledBitmap.getPixels(iArr4, 0, iMax, 0, 0, iMax, iMax2);
                if (bitmapCreateScaledBitmap != bitmap) {
                    bitmapCreateScaledBitmap.recycle();
                }
                int[] iArr5 = new int[i23];
                int i24 = 0;
                while (i24 < i23) {
                    int i25 = iArr4[i24];
                    int[] iArr6 = iArr4;
                    int i26 = (i25 >> 16) & 255;
                    int i27 = (i25 >> 8) & 255;
                    int i28 = i25 & 255;
                    boolean z12 = z10;
                    boolean z13 = z8;
                    int i29 = ((i28 * 29) + ((i27 * 150) + (i26 * 77))) >> 8;
                    if (i29 > 180) {
                        float f42 = (i29 - 180) / 75.0f;
                        iArr5[i24] = (f(i26 * f42) << 16) | (f((i27 * f42) * 0.88f) << 8) | f(i28 * f42 * 0.76f);
                    }
                    i24++;
                    iArr4 = iArr6;
                    z10 = z12;
                    z8 = z13;
                }
                z3 = z10;
                z4 = z8;
                int[] iArr7 = new int[i23];
                int iMax3 = Math.max(2, Math.min(8, Math.min(iMax, iMax2) / 14));
                int i30 = 0;
                for (int i31 = 2; i30 < i31; i31 = 2) {
                    for (int i32 = 0; i32 < iMax2; i32++) {
                        int i33 = i32 * iMax;
                        int i34 = 0;
                        while (i34 < iMax) {
                            boolean z14 = z;
                            int iMax4 = Math.max(0, i34 - iMax3);
                            int iMin = Math.min(iMax - 1, i34 + iMax3);
                            int i35 = iMax4;
                            int i36 = 0;
                            int i37 = 0;
                            int i38 = 0;
                            int i39 = 0;
                            while (i35 <= iMin) {
                                int i40 = iMin;
                                int i41 = iArr5[i33 + i35];
                                i36 += (i41 >> 16) & 255;
                                i38 += (i41 >> 8) & 255;
                                i39 += i41 & 255;
                                i37++;
                                i35++;
                                f39 = f39;
                                iMin = i40;
                            }
                            iArr7[i33 + i34] = ((i36 / i37) << 16) | ((i38 / i37) << 8) | (i39 / i37);
                            i34++;
                            f39 = f39;
                            z = z14;
                        }
                    }
                    boolean z15 = z;
                    float f43 = f39;
                    for (int i42 = 0; i42 < iMax2; i42++) {
                        int i43 = 0;
                        while (i43 < iMax) {
                            int iMax5 = Math.max(0, i42 - iMax3);
                            int iMin2 = Math.min(iMax2 - 1, i42 + iMax3);
                            int i44 = 0;
                            int i45 = 0;
                            int i46 = 0;
                            int i47 = 0;
                            while (iMax5 <= iMin2) {
                                int i48 = iArr7[(iMax5 * iMax) + i43];
                                i45 += (i48 >> 16) & 255;
                                i46 += (i48 >> 8) & 255;
                                i47 += i48 & 255;
                                i44++;
                                iMax5++;
                                iArr7 = iArr7;
                            }
                            iArr5[(i42 * iMax) + i43] = ((i45 / i44) << 16) | ((i46 / i44) << 8) | (i47 / i44);
                            i43++;
                            iArr7 = iArr7;
                        }
                    }
                    i30++;
                    f39 = f43;
                    z = z15;
                }
                z2 = z;
                f13 = f39;
                i12 = iMax;
                i13 = iMax2;
                iArr = iArr5;
            }
            final float f44 = f41 * 0.75f;
            final float f45 = 0.13f * f40 * 255.0f;
            final float f46 = 1.0f / width;
            final float f47 = 1.0f / height;
            if (!z9 || f13 <= 0.001f) {
                fArr = null;
            } else {
                float[] fArr5 = new float[512];
                float f48 = f13 * 0.62f;
                for (int i49 = 0; i49 < 512; i49++) {
                    float fMax7 = Math.max(0.0f, Math.min(1.0f, (((float) Math.sqrt(i49 * 0.0025f)) - 0.32f) / 0.76f));
                    fArr5[i49] = 1.0f - (((3.0f - (fMax7 * 2.0f)) * (fMax7 * fMax7)) * f48);
                }
                fArr = fArr5;
            }
            int i50 = 128;
            int[] iArr8 = new int[Math.min(height, 128) * width];
            final int i51 = 0;
            while (i51 < height) {
                int iMin3 = Math.min(i50, height - i51);
                final int i52 = i3;
                bitmap.getPixels(iArr8, 0, width, 0, i51, width, iMin3);
                int i53 = i51;
                final int[] iArr9 = iArr8;
                final boolean z16 = z3;
                final int i54 = width;
                final boolean z17 = z9;
                final float[] fArr6 = fArr;
                final boolean z18 = z4;
                int i55 = height;
                final int[] iArr10 = iArr;
                int i56 = width;
                final int i57 = i13;
                final boolean z19 = z5;
                final boolean z20 = z6;
                final float f49 = f17;
                final float f50 = f16;
                final float[] fArr7 = fArr2;
                final float f51 = fMax;
                final boolean z21 = z7;
                final boolean z22 = z2;
                final int i58 = i4;
                final int i59 = i5;
                final int i60 = i6;
                final int i61 = i7;
                final int i62 = i8;
                final int i63 = i9;
                final int i64 = i11;
                final int i65 = i10;
                final int[] iArr11 = iArr2;
                final float f52 = f7;
                final float f53 = f10;
                final float f54 = f6;
                final float f55 = f8;
                final float f56 = f11;
                final float f57 = f9;
                final float f58 = f12;
                final float f59 = f3;
                final float f60 = f4;
                final float f61 = f5;
                final int[] iArr12 = iArr3;
                final float f62 = f14;
                final float f63 = fMax2;
                final float f64 = fCos;
                final float f65 = fSin;
                final int i66 = i12;
                final float f66 = f38;
                final float f67 = f40;
                fk0.y(iMin3, new ck0() { // from class: qs0
                    /* JADX WARN: Code duplicated, block: B:126:0x0508  */
                    /* JADX WARN: Code duplicated, block: B:127:0x050a  */
                    /* JADX WARN: Code duplicated, block: B:129:0x050e  */
                    /* JADX WARN: Code duplicated, block: B:130:0x0510  */
                    /* JADX WARN: Code duplicated, block: B:133:0x051a  */
                    /* JADX WARN: Code duplicated, block: B:134:0x051c  */
                    /* JADX WARN: Code duplicated, block: B:137:0x0521  */
                    @Override // defpackage.ck0
                    public final void c(int i67, int i68) {
                        float fMin;
                        float[] fArr8;
                        qs0 qs0Var;
                        int i69;
                        char c2;
                        char c3;
                        int i70;
                        int i71;
                        float f68;
                        float f69;
                        int i72;
                        int i73;
                        float f70;
                        int i74;
                        int i75;
                        int i76;
                        int i77;
                        int i78;
                        float f71;
                        float f72;
                        float fA2;
                        float fA3;
                        qs0 qs0Var2 = this;
                        int i79 = i67;
                        while (i79 < i68) {
                            int i80 = i51 + i79;
                            int i81 = i54;
                            int i82 = i79 * i81;
                            float[] fArr9 = fArr6;
                            float f73 = f47;
                            float f74 = fArr9 != null ? ((i80 * f73) - 0.5f) * 1.414f : 0.0f;
                            float f75 = f74 * f74;
                            int[] iArr13 = iArr10;
                            if (iArr13 != null) {
                                float f76 = i57;
                                fMin = Math.min(f76 - 1.001f, (f76 - 1.0f) * i80 * f73);
                            } else {
                                fMin = 0.0f;
                            }
                            int i83 = (int) fMin;
                            float f77 = fMin - i83;
                            int i84 = 0;
                            while (i84 < i81) {
                                int i85 = i82 + i84;
                                int[] iArr14 = iArr9;
                                int i86 = iArr14[i85];
                                int iF = (i86 >> 16) & 255;
                                int iF2 = (i86 >> 8) & 255;
                                int iF3 = i86 & 255;
                                int i87 = i81;
                                int i88 = i82;
                                if (z19) {
                                    if (z20) {
                                        float[] fArr10 = ss0.s;
                                        float f78 = fArr10[iF];
                                        float f79 = fArr10[iF2];
                                        float f80 = fArr10[iF3];
                                        float f81 = (0.043313f * f80) + (0.329283f * f79) + (0.627404f * f78);
                                        float f82 = (0.011362f * f80) + (0.91954f * f79) + (0.069097f * f78);
                                        float f83 = (f80 * 0.895595f) + (f79 * 0.088013f) + (f78 * 0.016391f);
                                        float fA4 = ss0.a(f81);
                                        f71 = f49;
                                        f72 = fA4 * f71;
                                        fA2 = ss0.a(f82) * f71;
                                        fA3 = ss0.a(f83);
                                    } else {
                                        f71 = f50;
                                        f72 = iF * f71;
                                        fA2 = iF2 * f71;
                                        fA3 = iF3;
                                    }
                                    float f84 = fA3 * f71;
                                    float f85 = f72;
                                    float f86 = fA2;
                                    int i89 = (int) f85;
                                    int i90 = (int) f86;
                                    int i91 = (int) f84;
                                    int i92 = i52;
                                    if (i89 < 0) {
                                        fArr8 = fArr9;
                                        i89 = 0;
                                    } else {
                                        fArr8 = fArr9;
                                        int i93 = i92 - 2;
                                        if (i89 > i93) {
                                            i89 = i93;
                                        }
                                    }
                                    if (i90 < 0) {
                                        i90 = 0;
                                    } else {
                                        int i94 = i92 - 2;
                                        if (i90 > i94) {
                                            i90 = i94;
                                        }
                                    }
                                    if (i91 < 0) {
                                        i91 = 0;
                                    } else {
                                        int i95 = i92 - 2;
                                        if (i91 > i95) {
                                            i91 = i95;
                                        }
                                    }
                                    float f87 = f85 - i89;
                                    float f88 = f86 - i90;
                                    float f89 = f84 - i91;
                                    int i96 = i15;
                                    int i97 = i16;
                                    int i98 = (i91 * i97) + (i90 * i96) + (i89 * 3);
                                    float[] fArr11 = fArr7;
                                    float f90 = fArr11[i98];
                                    float f91 = fArr11[i98 + 3];
                                    int i99 = i98 + i96;
                                    float f92 = fArr11[i99];
                                    float f93 = fArr11[i99 + 3];
                                    int i100 = i98 + i97;
                                    float f94 = fArr11[i100];
                                    float f95 = fArr11[i100 + 3];
                                    int i101 = i100 + i96;
                                    float f96 = fArr11[i101];
                                    float f97 = fArr11[i101 + 3];
                                    float fA5 = z1.a(f91, f90, f87, f90);
                                    float fA6 = z1.a(f93, f92, f87, f92);
                                    float fA7 = z1.a(f95, f94, f87, f94);
                                    float fA8 = z1.a(f97, f96, f87, f96);
                                    float fA9 = z1.a(fA6, fA5, f88, fA5);
                                    float f98 = (((((fA8 - fA7) * f88) + fA7) - fA9) * f89) + fA9;
                                    int i102 = i98 + 1;
                                    float f99 = fArr11[i102];
                                    float f100 = fArr11[i98 + 4];
                                    int i103 = i102 + i96;
                                    float f101 = fArr11[i103];
                                    float f102 = fArr11[i103 + 3];
                                    int i104 = i102 + i97;
                                    float f103 = fArr11[i104];
                                    float f104 = fArr11[i104 + 3];
                                    int i105 = i104 + i96;
                                    float f105 = fArr11[i105];
                                    float f106 = fArr11[i105 + 3];
                                    float fA10 = z1.a(f100, f99, f87, f99);
                                    float fA11 = z1.a(f102, f101, f87, f101);
                                    float fA12 = z1.a(f104, f103, f87, f103);
                                    float fA13 = z1.a(f106, f105, f87, f105);
                                    float fA14 = z1.a(fA11, fA10, f88, fA10);
                                    float f107 = (((((fA13 - fA12) * f88) + fA12) - fA14) * f89) + fA14;
                                    int i106 = i98 + 2;
                                    float f108 = fArr11[i106];
                                    float f109 = fArr11[i98 + 5];
                                    int i107 = i106 + i96;
                                    float f110 = fArr11[i107];
                                    float f111 = fArr11[i107 + 3];
                                    int i108 = i106 + i97;
                                    float f112 = fArr11[i108];
                                    float f113 = fArr11[i108 + 3];
                                    int i109 = i108 + i96;
                                    float f114 = fArr11[i109];
                                    float f115 = fArr11[i109 + 3];
                                    float fA15 = z1.a(f109, f108, f87, f108);
                                    float fA16 = z1.a(f111, f110, f87, f110);
                                    float fA17 = z1.a(f113, f112, f87, f112);
                                    float fA18 = z1.a(f115, f114, f87, f114);
                                    float fA19 = z1.a(fA16, fA15, f88, fA15);
                                    float f116 = (((((fA18 - fA17) * f88) + fA17) - fA19) * f89) + fA19;
                                    float f117 = iF * 0.003921569f;
                                    float f118 = iF2 * 0.003921569f;
                                    float f119 = iF3 * 0.003921569f;
                                    qs0Var = this;
                                    float f120 = f51;
                                    iF = ss0.f((((f98 - f117) * f120) + f117) * 255.0f);
                                    int iF4 = ss0.f((((f107 - f118) * f120) + f118) * 255.0f);
                                    iF3 = ss0.f((((f116 - f119) * f120) + f119) * 255.0f);
                                    iF2 = iF4;
                                } else {
                                    fArr8 = fArr9;
                                    qs0Var = qs0Var2;
                                }
                                if (z21) {
                                    boolean z23 = z22;
                                    int i110 = i61;
                                    int i111 = i62;
                                    int i112 = i63;
                                    if (z23) {
                                        i74 = (((iF3 * i60) + ((iF2 * i59) + (iF * i58))) + 128) >> 8;
                                        i75 = ((i110 * i74) + 128) >> 8;
                                        i76 = ((i111 * i74) + 128) >> 8;
                                    } else {
                                        int i113 = ((((iF3 * 29) + ((iF2 * 150) + (iF * 77))) + 128) >> 8) * i64;
                                        int i114 = i65;
                                        int i115 = (((iF * i114) + i113) + 128) >> 8;
                                        int i116 = (((iF2 * i114) + i113) + 128) >> 8;
                                        i74 = (((iF3 * i114) + i113) + 128) >> 8;
                                        i75 = ((i115 * i110) + 128) >> 8;
                                        i76 = ((i116 * i111) + 128) >> 8;
                                    }
                                    int i117 = ((i74 * i112) + 128) >> 8;
                                    if (i75 < 0) {
                                        i77 = 0;
                                    } else {
                                        i77 = i75 > 255 ? 255 : i75;
                                    }
                                    int[] iArr15 = iArr11;
                                    iF = iArr15[i77];
                                    if (i76 < 0) {
                                        i78 = 0;
                                    } else {
                                        i78 = i76 > 255 ? 255 : i76;
                                    }
                                    iF2 = iArr15[i78];
                                    if (i117 < 0) {
                                        i117 = 0;
                                    } else if (i117 > 255) {
                                        i117 = 255;
                                    }
                                    iF3 = iArr15[i117];
                                }
                                if (z18) {
                                    float f121 = iF * 0.003921569f;
                                    float f122 = iF2 * 0.003921569f;
                                    float f123 = iF3 * 0.003921569f;
                                    float f124 = (f123 * 0.114f) + (f122 * 0.587f) + (f121 * 0.299f);
                                    float fO = ss0.o(-0.08f, 0.1f, (f122 - f123) + 0.06f) * ss0.o(0.02f, 0.22f, f121 - f123) * ss0.o(0.02f, 0.18f, f121 - f122);
                                    float fMax8 = Math.max(f121, Math.max(f122, f123)) - Math.min(f121, Math.min(f122, f123));
                                    float fO2 = ss0.o(0.08f, 0.85f, f124);
                                    float f125 = 1.0f - f124;
                                    float f126 = f125 * f125;
                                    float fX = z1.x(f53, f126, 1.0f, z1.x(f52, fO2, 1.0f, f121));
                                    float f127 = f54;
                                    float f128 = (0.045f * fO * f127) + fX;
                                    float fX2 = z1.x(f56, f126, 1.0f, z1.x(f55, fO2, 1.0f, f122));
                                    float fX3 = z1.x(f58, f126, 1.0f, z1.x(f57, fO2, 1.0f, f123)) - ((0.032f * fO) * f127);
                                    if (f128 < 1.0E-4f) {
                                        f70 = 1.0E-4f;
                                    } else {
                                        f70 = f128 > 1.0f ? 1.0f : f128;
                                    }
                                    if (fX2 < 1.0E-4f) {
                                        fX2 = 1.0E-4f;
                                    } else if (fX2 > 1.0f) {
                                        fX2 = 1.0f;
                                    }
                                    if (fX3 < 1.0E-4f) {
                                        fX3 = 1.0E-4f;
                                    } else if (fX3 > 1.0f) {
                                        fX3 = 1.0f;
                                    }
                                    float fC = z1.C(fO, 0.45f, 1.0f, (1.0f - (fMax8 * 0.55f)) * f60);
                                    float f129 = f59;
                                    float f130 = fC + f129;
                                    float fMax9 = f130 >= 0.0f ? ((1.0f - (fO * 0.4f)) * f130) + 1.0f : Math.max(0.0f, f129 + 1.0f);
                                    float f131 = (fX3 * 0.114f) + (fX2 * 0.587f) + (f70 * 0.299f);
                                    float fA20 = z1.a(f70, f131, fMax9, f131);
                                    float fA21 = z1.a(fX2, f131, fMax9, f131);
                                    float fA22 = z1.a(fX3, f131, fMax9, f131);
                                    float f132 = f61;
                                    if (f132 > 0.001f) {
                                        float f133 = (0.11f * fA22) + (0.57f * fA21) + (0.32f * fA20);
                                        if (f132 > 1.0f) {
                                            f132 = 1.0f;
                                        }
                                        fA20 = z1.a(f133, fA20, f132, fA20);
                                        fA21 = z1.a(f133, fA21, f132, fA21);
                                        fA22 = z1.a(f133, fA22, f132, fA22);
                                    }
                                    int iF5 = ss0.f(fA20 * 255.0f);
                                    int[] iArr16 = iArr12;
                                    int i118 = iArr16[iF5];
                                    int i119 = iArr16[ss0.f(fA21 * 255.0f)];
                                    iF3 = iArr16[ss0.f(fA22 * 255.0f)];
                                    iF2 = i119;
                                    iF = i118;
                                }
                                if (z16) {
                                    int i120 = (iF << 16) | (iF2 << 8) | iF3;
                                    float[] fArr12 = ss0.t;
                                    float f134 = fArr12[(i120 >> 16) & 255];
                                    float f135 = fArr12[(i120 >> 8) & 255];
                                    float f136 = fArr12[i120 & 255];
                                    float f137 = (0.051445995f * f136) + (0.53633255f * f135) + (0.41222146f * f134);
                                    float f138 = (0.10739696f * f136) + (0.6806995f * f135) + (0.2119035f * f134);
                                    float f139 = (f136 * 0.6299787f) + (f135 * 0.28171885f) + (f134 * 0.08830246f);
                                    float fCbrt = (float) Math.cbrt(f137 > 1.0E-6f ? f137 : 9.999999974752427E-7d);
                                    float fCbrt2 = (float) Math.cbrt(f138 > 1.0E-6f ? f138 : 9.999999974752427E-7d);
                                    float fCbrt3 = (float) Math.cbrt(f139 > 1.0E-6f ? f139 : 9.999999974752427E-7d);
                                    float f140 = ((0.7936178f * fCbrt2) + (0.21045426f * fCbrt)) - (0.004072047f * fCbrt3);
                                    float f141 = (0.4505937f * fCbrt3) + ((1.9779985f * fCbrt) - (2.4285922f * fCbrt2));
                                    float f142 = ((fCbrt2 * 0.78277177f) + (fCbrt * 0.025904037f)) - (fCbrt3 * 0.80867577f);
                                    float fAbs = ((1.0f - (Math.abs(f140 - 0.5f) * 0.35f)) * f62 * 0.24f) + f140;
                                    if (fAbs < 0.0f) {
                                        fAbs = 0.0f;
                                    } else if (fAbs > 1.0f) {
                                        fAbs = 1.0f;
                                    }
                                    float f143 = f64;
                                    float f144 = f65;
                                    float f145 = f63;
                                    float f146 = ((f141 * f143) - (f142 * f144)) * f145;
                                    float fX4 = z1.x(f142, f143, f141 * f144, f145);
                                    float f147 = (0.21580376f * fX4) + (0.39633778f * f146) + fAbs;
                                    float f148 = (fAbs - (0.105561346f * f146)) - (0.06385417f * fX4);
                                    float f149 = (fAbs - (f146 * 0.08948418f)) - (fX4 * 1.2914855f);
                                    float f150 = f147 * f147 * f147;
                                    float f151 = f148 * f148 * f148;
                                    float f152 = f149 * f149 * f149;
                                    float f153 = (0.23096994f * f152) + ((4.0767417f * f150) - (3.3077116f * f151));
                                    float f154 = ((2.6097574f * f151) + ((-1.268438f) * f150)) - (0.34131938f * f152);
                                    float f155 = (f152 * 1.7076147f) + ((f150 * (-0.0041960864f)) - (f151 * 0.7034186f));
                                    int[] iArr17 = ss0.u;
                                    int i121 = 1024;
                                    if (f153 <= 0.0f) {
                                        f68 = 1.0f;
                                        i72 = 0;
                                    } else {
                                        f68 = 1.0f;
                                        if (f153 >= 1.0f) {
                                            i72 = 1024;
                                        } else {
                                            f69 = 0.5f;
                                            i72 = (int) ((f153 * 1024.0f) + 0.5f);
                                        }
                                        int i122 = iArr17[i72];
                                        if (f154 <= 0.0f) {
                                            i73 = 0;
                                        } else if (f154 >= f68) {
                                            i73 = 1024;
                                        } else {
                                            i73 = (int) ((f154 * 1024.0f) + f69);
                                        }
                                        int i123 = iArr17[i73];
                                        if (f155 <= 0.0f) {
                                            i121 = 0;
                                        } else if (f155 < f68) {
                                            i121 = (int) ((f155 * 1024.0f) + f69);
                                        }
                                        int i124 = (i120 & (-16777216)) | (i122 << 16) | (i123 << 8) | iArr17[i121];
                                        iF3 = i124 & 255;
                                        iF = (i124 >> 16) & 255;
                                        iF2 = (i124 >> 8) & 255;
                                    }
                                    f69 = 0.5f;
                                    int i125 = iArr17[i72];
                                    if (f154 <= 0.0f) {
                                        i73 = 0;
                                    } else if (f154 >= f68) {
                                        i73 = 1024;
                                    } else {
                                        i73 = (int) ((f154 * 1024.0f) + f69);
                                    }
                                    int i126 = iArr17[i73];
                                    if (f155 <= 0.0f) {
                                        i121 = 0;
                                    } else if (f155 < f68) {
                                        i121 = (int) ((f155 * 1024.0f) + f69);
                                    }
                                    int i127 = (i120 & (-16777216)) | (i125 << 16) | (i126 << 8) | iArr17[i121];
                                    iF3 = i127 & 255;
                                    iF = (i127 >> 16) & 255;
                                    iF2 = (i127 >> 8) & 255;
                                }
                                if (z17) {
                                    float fMax10 = iF;
                                    float fMax11 = iF2;
                                    float fMax12 = iF3;
                                    float f156 = f46;
                                    if (iArr13 != 0) {
                                        int i128 = i66;
                                        float f157 = i128;
                                        int i129 = i84;
                                        float fMin2 = Math.min(f157 - 1.001f, (f157 - 1.0f) * i129 * f156);
                                        int i130 = (int) fMin2;
                                        float f158 = fMin2 - i130;
                                        int i131 = (i83 * i128) + i130;
                                        int i132 = iArr13[i131];
                                        int i133 = iArr13[i131 + 1];
                                        int i134 = ((i83 + 1) * i128) + i130;
                                        int i135 = iArr13[i134];
                                        int i136 = iArr13[i134 + 1];
                                        float f159 = f77;
                                        float fK = ss0.k((i132 >> 16) & 255, (i133 >> 16) & 255, (i135 >> 16) & 255, (i136 >> 16) & 255, f158, f159);
                                        float f160 = f44;
                                        float fMin3 = Math.min(217.0f, fK * f160);
                                        i71 = i129;
                                        fMax10 = 255.0f - ((1.0f - (fMin3 * 0.003921569f)) * (255.0f - fMax10));
                                        fMax11 = 255.0f - ((1.0f - (Math.min(217.0f, ss0.k((i132 >> 8) & 255, (i133 >> 8) & 255, (i135 >> 8) & 255, (i136 >> 8) & 255, f158, f159) * f160) * 0.003921569f)) * (255.0f - fMax11));
                                        fMax12 = 255.0f - ((1.0f - (Math.min(217.0f, ss0.k(i132 & 255, i133 & 255, i135 & 255, 255 & i136, f158, f159) * f160) * 0.003921569f)) * (255.0f - fMax12));
                                    } else {
                                        i71 = i84;
                                    }
                                    float f161 = f66;
                                    if (f161 > 0.001f) {
                                        float fX5 = z1.x(fMax12, 0.114f, (fMax11 * 0.587f) + (fMax10 * 0.299f), 0.003921569f);
                                        float fC2 = z1.C(fX5, 2.0f, 3.0f, fX5 * fX5);
                                        float f162 = (0.9f * fC2) + 0.55f;
                                        float f163 = fC2 * 255.0f;
                                        float fB = z1.b(fMax10, f162, f163, 0.38f, f163);
                                        float fB2 = z1.b(fMax11, f162, f163, 0.38f, f163);
                                        float fB3 = z1.b(fMax12, f162, f163, 0.38f, f163);
                                        fMax10 += (Math.max(0.0f, Math.min(255.0f, fB)) - fMax10) * f161;
                                        fMax11 += (Math.max(0.0f, Math.min(255.0f, fB2)) - fMax11) * f161;
                                        fMax12 += (Math.max(0.0f, Math.min(255.0f, fB3)) - fMax12) * f161;
                                    }
                                    i69 = i71;
                                    if (fArr8 != null) {
                                        float f164 = ((i69 * f156) - 0.5f) * 1.414f;
                                        int i137 = (int) (((f164 * f164) + f75) * 400.0f);
                                        if (i137 < 0) {
                                            i137 = 0;
                                        } else if (i137 > 511) {
                                            i137 = 511;
                                        }
                                        float f165 = fArr8[i137];
                                        fMax10 *= f165;
                                        fMax11 *= f165;
                                        fMax12 *= f165;
                                    }
                                    if (f67 > 0.001f) {
                                        int i138 = ((73856093 * i80) ^ (i69 * 19349663)) ^ 1367130551;
                                        int i139 = (i138 ^ (i138 >>> 13)) * 1540483477;
                                        c2 = 0;
                                        float fX6 = z1.x(fMax12, 0.114f, (0.587f * fMax11) + (0.299f * fMax10), 0.003921569f);
                                        c3 = 0;
                                        float f166 = (((1.0f - fX6) * 2.6f * fX6) + 0.35f) * ((((i139 ^ (i139 >>> 15)) & 65535) * 1.5259022E-5f) - 0.5f) * f45;
                                        fMax10 += f166;
                                        fMax11 += f166;
                                        fMax12 += f166;
                                    } else {
                                        c2 = 0;
                                        c3 = 0;
                                    }
                                    int iF6 = ss0.f(fMax10);
                                    iF2 = ss0.f(fMax11);
                                    iF3 = ss0.f(fMax12);
                                    iF = iF6;
                                    i70 = -16777216;
                                } else {
                                    i69 = i84;
                                    c2 = 0;
                                    c3 = 0;
                                    i70 = -16777216;
                                }
                                iArr14[i85] = (i86 & i70) | (iF << 16) | (iF2 << 8) | iF3;
                                i84 = i69 + 1;
                                qs0Var2 = qs0Var;
                                i82 = i88;
                                i79 = i79;
                                i80 = i80;
                                f75 = f75;
                                fArr9 = fArr8;
                                f77 = f77;
                                i83 = i83;
                                iArr13 = iArr13;
                                i81 = i87;
                            }
                            i79++;
                        }
                    }
                });
                bitmap.setPixels(iArr9, 0, i56, 0, i53, i56, iMin3);
                i51 = i53 + 128;
                i3 = i52;
                z3 = z16;
                iArr8 = iArr9;
                z9 = z17;
                z4 = z18;
                i50 = i50;
                height = i55;
                width = i56;
            }
        }
    }

    public static synchronized rs0 c(boolean z) {
        return d(z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0011  */
    public static synchronized rs0 d(boolean z) {
        boolean z2;
        if (z) {
            try {
                if (l()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z2 = false;
        }
        return new rs0(z2, f, g, h, i, z && h(), l, m, n, o, j(), p, q, r);
    }

    public static int e(int i2) {
        if (i2 < 0 || i2 >= 10) {
            return 0;
        }
        return i2;
    }

    public static int f(float f2) {
        int iRound = Math.round(f2);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static int g(int i2) {
        if (i2 < 0 || i2 >= 15) {
            return 0;
        }
        return i2;
    }

    public static boolean h() {
        return l > 0.001f || m > 0.001f || n > 0.001f || o > 0.001f;
    }

    public static boolean i() {
        float[] fArr = e[g(f)];
        return Math.abs(g - fArr[0]) < 0.015f && Math.abs(h - fArr[1]) < 0.015f && Math.abs(i - fArr[2]) < 0.015f;
    }

    public static boolean j() {
        return Math.abs(p) > 0.002f || Math.abs(q) > 0.002f || Math.abs(r) > 0.25f;
    }

    public static float k(float f2, float f3, float f4, float f5, float f6, float f7) {
        return ((((f5 - f4) * f6) + f4) * f7) + ((1.0f - f7) * z1.a(f3, f2, f6, f2));
    }

    public static boolean l() {
        return i > 0.001f && (f != 0 || Math.abs(g) > 0.001f || Math.abs(h) > 0.001f);
    }

    public static synchronized void m() {
        f = 0;
        g = 0.0f;
        h = 0.0f;
        i = 1.0f;
        j = 0.0f;
        k = 0.0f;
    }

    public static synchronized void n(int i2) {
        int iG = g(i2);
        float[] fArr = e[iG];
        f = iG;
        g = fArr[0];
        h = fArr[1];
        i = fArr[2];
        j = h * 0.65f;
        k = g * 0.45f;
    }

    public static float o(float f2, float f3, float f4) {
        float fMax = Math.max(0.0f, Math.min(1.0f, (f4 - f2) / (f3 - f2)));
        return z1.C(fMax, 2.0f, 3.0f, fMax * fMax);
    }
}
