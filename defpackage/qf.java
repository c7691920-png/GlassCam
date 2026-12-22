package defpackage;

import com.ellioxf.smoothcam.NativeEngine;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class qf {
    public static final ThreadLocal a = ThreadLocal.withInitial(new jf());
    public static volatile int b = 0;
    public static final String[] c = {"Normal", "Swirly", "Anamorphic", "Polygon", "Cat's Eye"};
    public static final float[][] d = new float[3][];
    public static final float[][] e = new float[3][];
    public static final float[] f = new float[96];
    public static final float[] g = new float[96];
    public static final float[] h = new float[96];
    public static final float[] i = new float[64];
    public static final float[] j = new float[64];
    public static final float[] k = new float[64];
    public static final float[] l = new float[32];
    public static final float[] m = new float[32];
    public static final float[] n = new float[32];

    static {
        for (int i2 = 0; i2 < 96; i2++) {
            double d2 = i2;
            double dSqrt = Math.sqrt((0.5d + d2) / 96.0d);
            double d3 = d2 * 2.399963229728653d;
            f[i2] = (float) (Math.cos(d3) * dSqrt);
            g[i2] = (float) (Math.sin(d3) * dSqrt);
            h[i2] = (float) dSqrt;
        }
        for (int i3 = 0; i3 < 64; i3++) {
            double d4 = i3;
            double dSqrt2 = Math.sqrt((d4 + 0.5d) / 64.0d);
            double d5 = d4 * 2.399963229728653d;
            i[i3] = (float) (Math.cos(d5) * dSqrt2);
            j[i3] = (float) (Math.sin(d5) * dSqrt2);
            k[i3] = (float) dSqrt2;
        }
        for (int i4 = 0; i4 < 32; i4++) {
            double d6 = i4;
            double dSqrt3 = Math.sqrt((d6 + 0.5d) / 32.0d);
            double d7 = d6 * 2.399963229728653d;
            l[i4] = (float) (Math.cos(d7) * dSqrt3);
            m[i4] = (float) (Math.sin(d7) * dSqrt3);
            n[i4] = (float) dSqrt3;
        }
        float[][] fArr = {l, i, f};
        float[][] fArr2 = {m, j, g};
        for (int i5 = 0; i5 < 3; i5++) {
            int length = fArr[i5].length;
            d[i5] = new float[length];
            e[i5] = new float[length];
            for (int i6 = 0; i6 < length; i6++) {
                double dCos = Math.cos(0.4487989505128276d) / Math.cos((((Math.atan2(fArr2[i5][i6], fArr[i5][i6]) % 0.8975979010256552d) + 0.8975979010256552d) % 0.8975979010256552d) - 0.4487989505128276d);
                d[i5][i6] = (float) (((double) fArr[i5][i6]) * dCos);
                e[i5][i6] = (float) (((double) fArr2[i5][i6]) * dCos);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x053b  */
    /* JADX WARN: Code duplicated, block: B:229:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:351:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:356:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:492:0x0a31 A[SYNTHETIC] */
    public static nf a(int[] iArr, int i2, int i3, float f2, float f3, float f4, float f5, boolean z, float f6) {
        int iE;
        int iE2;
        float f7;
        float f8;
        boolean z2;
        int i4;
        int i5;
        float[] fArr;
        float[] fArr2;
        pf pfVar;
        float[] fArr3;
        float[] fArr4;
        int i6;
        boolean z3;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i7;
        int i8;
        boolean[] zArr;
        float f18;
        float f19;
        int i9;
        float f20;
        float[] fArr5;
        int i10;
        int i11;
        nf nfVar;
        int i12;
        int i13;
        int i14;
        boolean[] zArr2;
        int i15;
        float[] fArr6;
        boolean z4;
        boolean z5;
        float fMin;
        int i16;
        boolean z6;
        float f21;
        boolean z7;
        int i17 = i2;
        int i18 = i3;
        int i19 = i17 * i18;
        float f22 = f(f6);
        float f23 = f(f2);
        float f24 = f(f3);
        pf pfVar2 = (pf) a.get();
        pfVar2.a(i19, i17, i18);
        int iMin = Math.min(i2, i3);
        boolean z8 = iMin >= 116;
        if (z8) {
            float f25 = 96.0f / iMin;
            iE = z1.e(i17, f25, 48);
            iE2 = z1.e(i18, f25, 48);
        } else {
            iE = i17;
            iE2 = i18;
        }
        int i20 = iE * iE2;
        int iMin2 = Math.min(iE, iE2);
        if (i20 > pfVar2.a) {
            pfVar2.a = i20;
            pfVar2.f = new float[i20];
            pfVar2.g = new float[i20];
            pfVar2.h = new float[i20];
            pfVar2.i = new float[i20];
            pfVar2.j = new float[i20];
            pfVar2.k = new float[i20];
            pfVar2.l = new float[i20];
            pfVar2.m = new float[i20];
            pfVar2.n = new float[i20];
            pfVar2.o = new float[i20];
            pfVar2.p = new float[i20];
            pfVar2.q = new float[i20];
            pfVar2.r = new float[i20];
            float[] fArr7 = new float[i20];
            pfVar2.t = new float[i20];
            pfVar2.E = new float[i20];
            pfVar2.f0 = new boolean[i20];
            pfVar2.g0 = new boolean[i20];
            pfVar2.h0 = new boolean[i20];
            pfVar2.i0 = new boolean[i20];
            pfVar2.j0 = new boolean[i20];
            pfVar2.k0 = new boolean[i20];
            pfVar2.l0 = new int[i20];
        }
        pfVar2.a(Math.max(i20, pfVar2.b), iE, iE2);
        float[] fArr8 = pfVar2.e;
        float[] fArr9 = pfVar2.f;
        float[] fArr10 = pfVar2.g;
        float[] fArr11 = pfVar2.h;
        if (z8) {
            f7 = f23;
            f8 = f24;
            z2 = z8;
            int i21 = 0;
            while (i21 < i19) {
                int i22 = iArr[i21];
                fArr8[i21] = z1.x(i22 & 255, 0.114f, (((i22 >> 8) & 255) * 0.587f) + (((i22 >> 16) & 255) * 0.299f), 0.003921569f);
                i21++;
                i19 = i19;
            }
            i4 = i19;
            int i23 = 0;
            while (i23 < iE2) {
                int i24 = (i23 * i18) / iE2;
                int i25 = i23 + 1;
                int iMin3 = Math.min(i18 - 1, Math.max(i24, ((i25 * i18) / iE2) - 1));
                int i26 = i23 * iE;
                int i27 = 0;
                while (i27 < iE) {
                    int i28 = (i27 * i17) / iE;
                    int i29 = i24;
                    int i30 = i27 + 1;
                    int i31 = i25;
                    int iMin4 = Math.min(i17 - 1, Math.max(i28, ((i30 * i17) / iE) - 1));
                    int i32 = i29;
                    int i33 = 0;
                    float f26 = 0.0f;
                    float f27 = 0.0f;
                    float f28 = 0.0f;
                    while (i32 <= iMin3) {
                        int i34 = i32 * i17;
                        int i35 = iMin3;
                        int i36 = i28;
                        while (i36 <= iMin4) {
                            int i37 = iMin4;
                            int i38 = iArr[i34 + i36];
                            f26 += (i38 >> 16) & 255;
                            f27 += (i38 >> 8) & 255;
                            f28 += i38 & 255;
                            i33++;
                            i36++;
                            iMin4 = i37;
                        }
                        i32++;
                        i17 = i2;
                        iMin3 = i35;
                    }
                    int i39 = iMin3;
                    float f29 = 1.0f / (i33 * 255.0f);
                    float f30 = f26 * f29;
                    float f31 = f28 * f29;
                    float f32 = (f31 * 0.114f) + (f27 * f29 * 0.587f) + (f30 * 0.299f);
                    int i40 = i27 + i26;
                    fArr9[i40] = f32;
                    fArr10[i40] = (f31 - f32) * 0.564f;
                    fArr11[i40] = (f30 - f32) * 0.713f;
                    i17 = i2;
                    i24 = i29;
                    i27 = i30;
                    i25 = i31;
                    iMin3 = i39;
                }
                i17 = i2;
                i18 = i3;
                i23 = i25;
            }
        } else {
            int i41 = 0;
            while (i41 < i20) {
                boolean z9 = z8;
                int i42 = iArr[i41];
                float f33 = f24;
                float f34 = ((i42 >> 16) & 255) * 0.003921569f;
                float f35 = f23;
                float f36 = ((i42 >> 8) & 255) * 0.003921569f;
                float f37 = (i42 & 255) * 0.003921569f;
                float f38 = (f37 * 0.114f) + (f36 * 0.587f) + (f34 * 0.299f);
                fArr9[i41] = f38;
                fArr8[i41] = f38;
                fArr10[i41] = (f37 - f38) * 0.564f;
                fArr11[i41] = (f34 - f38) * 0.713f;
                i41++;
                z8 = z9;
                f24 = f33;
                f23 = f35;
            }
            f7 = f23;
            f8 = f24;
            z2 = z8;
            i4 = i19;
        }
        float[] fArr12 = pfVar2.i;
        float[] fArr13 = pfVar2.j;
        float[] fArr14 = pfVar2.k;
        int i43 = iE;
        int i44 = iE2;
        d(fArr9, fArr12, pfVar2.F, pfVar2.e0, i43, i44, 1);
        d(fArr10, fArr13, pfVar2.F, pfVar2.e0, i43, i44, 1);
        d(fArr11, fArr14, pfVar2.F, pfVar2.e0, i43, i44, 1);
        float[] fArr15 = pfVar2.l;
        Arrays.fill(fArr15, 0, i20, 0.0f);
        int i45 = 1;
        while (true) {
            i5 = iE2 - 1;
            if (i45 >= i5) {
                break;
            }
            int i46 = i45 * iE;
            for (int i47 = 1; i47 < iE - 1; i47++) {
                int i48 = i46 + i47;
                int i49 = i48 + 1;
                int i50 = i48 - 1;
                float f39 = fArr9[i49] - fArr9[i50];
                int i51 = i48 + iE;
                int i52 = i48 - iE;
                float f40 = fArr9[i51] - fArr9[i52];
                float f41 = fArr10[i49] - fArr10[i50];
                fArr15[i48] = ((Math.abs(fArr11[i51] - fArr11[i52]) + Math.abs(fArr11[i49] - fArr11[i50]) + Math.abs(fArr10[i51] - fArr10[i52]) + Math.abs(f41)) * 1.65f) + Math.abs(f40) + Math.abs(f39);
            }
            i45++;
        }
        float[] fArr16 = pfVar2.o;
        float[] fArr17 = pfVar2.n;
        float f42 = iMin2;
        int iE3 = z1.e(f42, 0.07f, 2);
        boolean z10 = f4 > 0.03f && f5 > 0.03f;
        float f43 = iE;
        float fMax = 0.25f * f43;
        float f44 = iE2;
        float fMax2 = f44 * 0.32f;
        int i53 = i20;
        if (z10) {
            fArr = fArr13;
            fArr2 = fArr14;
            pfVar = pfVar2;
            fArr3 = fArr15;
            fArr4 = fArr16;
            i6 = i5;
            z3 = z10;
            f9 = f44;
            f10 = f42;
            f11 = f8;
            f12 = f7;
            f13 = 0.0f;
        } else {
            float[] fArr18 = pfVar2.m;
            f10 = f42;
            i6 = i5;
            d(fArr15, fArr18, pfVar2.F, pfVar2.e0, iE, iE2, 2);
            pfVar = pfVar2;
            fArr3 = fArr15;
            int i54 = 0;
            int i55 = 0;
            float f45 = 0.0f;
            float f46 = 0.0f;
            float f47 = 0.0f;
            while (i55 < iE2) {
                boolean z11 = i55 < iE3;
                int i56 = i55 * iE;
                float[] fArr19 = fArr16;
                int i57 = 0;
                while (i57 < iE) {
                    if (z11 || i57 < iE3) {
                        z7 = z10;
                    } else {
                        z7 = z10;
                        if (i57 >= iE - iE3) {
                        }
                        i57++;
                        z10 = z7;
                    }
                    int i58 = i56 + i57;
                    f45 += fArr12[i58];
                    f46 += fArr13[i58];
                    f47 += fArr14[i58];
                    i54++;
                    i57++;
                    z10 = z7;
                }
                i55++;
                fArr16 = fArr19;
            }
            fArr4 = fArr16;
            z3 = z10;
            if (i54 > 0) {
                float f48 = 1.0f / i54;
                f45 *= f48;
                f46 *= f48;
                f47 *= f48;
            }
            float f49 = f7 * f43;
            float f50 = f8 * f44;
            float f51 = 1.0f / ((z ? 0.19f : 0.35f) * f43);
            float f52 = 1.0f / ((z ? 0.19f : 0.37f) * f44);
            int i59 = 0;
            f13 = 0.0f;
            while (i59 < iE2) {
                float f53 = f44;
                float f54 = (i59 - f50) * f52;
                float f55 = f54 * f54;
                float f56 = f50;
                boolean z12 = i59 >= iE3 && i59 < iE2 - iE3;
                int i60 = i59 * iE;
                float f57 = f52;
                int i61 = 0;
                while (i61 < iE) {
                    int i62 = i60 + i61;
                    if (!z12 || i61 < iE3) {
                        z6 = z12;
                        f21 = 0.0f;
                    } else {
                        z6 = z12;
                        if (i61 >= iE - iE3) {
                            f21 = 0.0f;
                        } else {
                            float f58 = (i61 - f49) * f51;
                            float f59 = ((f58 * f58) + f55) * 0.5f;
                            float f60 = f(fArr18[i62] * 2.4f);
                            float f61 = fArr12[i62] - f45;
                            float f62 = fArr13[i62] - f46;
                            float f63 = fArr14[i62] - f47;
                            float f64 = ((f63 * f63) + (f62 * f62)) * 2.0f;
                            f49 = f49;
                            float f65 = f64 + (f61 * f61);
                            f55 = f55;
                            fArr18 = fArr18;
                            float fX = z1.x(f(((float) Math.sqrt(f65)) * 1.85f), 0.44f, 0.56f * f60, 1.0f / (((f59 * 0.48f) * f59) + (f59 + 1.0f)));
                            fArr17[i62] = fX;
                            if (fX > f13) {
                                f13 = fX;
                            }
                        }
                        i61++;
                        z12 = z6;
                        fArr18 = fArr18;
                        f49 = f49;
                        f55 = f55;
                    }
                    fArr17[i62] = f21;
                    i61++;
                    z12 = z6;
                    fArr18 = fArr18;
                    f49 = f49;
                    f55 = f55;
                }
                i59++;
                f44 = f53;
                f50 = f56;
                f52 = f57;
                fArr18 = fArr18;
            }
            f9 = f44;
            if (f13 > 0.22f) {
                float f66 = 0.54f * f13;
                int i63 = iE3;
                float f67 = 0.0f;
                float f68 = 0.0f;
                float f69 = 0.0f;
                while (true) {
                    i16 = iE2 - iE3;
                    if (i63 >= i16) {
                        break;
                    }
                    int i64 = i63 * iE;
                    for (int i65 = iE3; i65 < iE - iE3; i65++) {
                        float f70 = fArr17[i64 + i65];
                        if (f70 >= f66) {
                            float f71 = f70 - (f66 * 0.4f);
                            f68 += i65 * f71;
                            f69 += i63 * f71;
                            f67 += f71;
                        }
                    }
                    i63++;
                }
                if (f67 > 0.001f) {
                    float f72 = f68 / f67;
                    float f73 = f69 / f67;
                    int i66 = iE3;
                    float f74 = 0.0f;
                    float fA = 0.0f;
                    while (i66 < i16) {
                        int i67 = i16;
                        float f75 = i66 - f73;
                        int i68 = i66 * iE;
                        float[] fArr20 = fArr13;
                        float[] fArr21 = fArr14;
                        int i69 = iE3;
                        while (i69 < iE - iE3) {
                            float f76 = fArr17[i68 + i69];
                            if (f76 >= f66) {
                                float f77 = f76 - (f66 * 0.4f);
                                float f78 = i69 - f72;
                                f74 += f78 * f78 * f77;
                                fA = z1.A(f75, f75, f77, fA);
                            }
                            i69++;
                            f66 = f66;
                        }
                        i66++;
                        i16 = i67;
                        fArr14 = fArr21;
                        fArr13 = fArr20;
                    }
                    fArr = fArr13;
                    fArr2 = fArr14;
                    float fSqrt = (float) Math.sqrt(f74 / f67);
                    float fSqrt2 = (float) Math.sqrt(fA / f67);
                    float f79 = f72 / f43;
                    float f80 = f73 / f9;
                    float f81 = z ? 0.08f : 0.28f;
                    f12 = f(Math.max(f7 - f81, Math.min(f7 + f81, (f79 * 0.65f) + (f7 * 0.35f))));
                    f11 = f(Math.max(f8 - f81, Math.min(f8 + f81, (f80 * 0.65f) + (f8 * 0.35f))));
                    fMax = (Math.max(f43 * 0.14f, Math.min(f43 * 0.37f, fSqrt * 1.48f)) * 0.72f) + (fMax * 0.28f);
                    fMax2 = (Math.max(f9 * 0.14f, Math.min(0.41f * f9, fSqrt2 * 1.48f)) * 0.72f) + (fMax2 * 0.28f);
                } else {
                    fArr = fArr13;
                    fArr2 = fArr14;
                    f11 = f8;
                    f12 = f7;
                }
            } else {
                fArr = fArr13;
                fArr2 = fArr14;
                f11 = f8;
                f12 = f7;
            }
        }
        float f82 = f12 * f43;
        float f83 = f11 * f9;
        float fMax3 = z3 ? Math.max(f43 * 0.08f, 0.78f * f4 * f43) : fMax;
        float fMax4 = z3 ? Math.max(f9 * 0.08f, f5 * 0.88f * f9) : fMax2;
        float f84 = (z3 ? 1.42f * f5 * f9 : 0.0f) + f83;
        float f85 = 1.0f / fMax3;
        float f86 = 1.0f / fMax4;
        float fMax5 = 1.0f / Math.max(f43 * 0.16f, (f4 * 1.85f) * f43);
        float fMax6 = 1.0f / Math.max(f9 * 0.2f, (2.15f * f5) * f9);
        int i70 = 0;
        while (i70 < iE2) {
            float[] fArr22 = fArr12;
            float f87 = i70;
            float f88 = (f87 - f83) * f86;
            float f89 = f88 * f88;
            float f90 = (f87 - f84) * fMax6;
            float f91 = f90 * f90;
            int i71 = i70 * iE;
            float f92 = fMax6;
            int i72 = 0;
            while (i72 < iE) {
                float f93 = f86;
                float f94 = i72 - f82;
                float f95 = f94 * f85;
                float f96 = ((f95 * f95) + f89) * 0.5f;
                float f97 = 1.0f / (((f96 * 0.48f) * f96) + (f96 + 1.0f));
                if (z3) {
                    float f98 = f94 * fMax5;
                    float f99 = ((f98 * f98) + f91) * 0.5f;
                    float f100 = 0.9f / (((f99 * 0.48f) * f99) + (f99 + 1.0f));
                    int i73 = i71 + i72;
                    if (f97 <= f100) {
                        f97 = f100;
                    }
                    fArr4[i73] = f97;
                    f91 = f91;
                } else {
                    fArr4[i71 + i72] = f(((f13 > 0.22f ? Math.min(0.2f, (fArr17[i71 + i72] / f13) * 0.2f) : 0.0f) * f97) + f97);
                }
                i72++;
                f86 = f93;
                f91 = f91;
            }
            i70++;
            fMax6 = f92;
            fArr12 = fArr22;
        }
        float[] fArr23 = fArr12;
        pf pfVar3 = pfVar;
        boolean[] zArr3 = pfVar3.f0;
        boolean[] zArr4 = pfVar3.g0;
        if (z3) {
            f14 = f43 * 0.06f;
            f15 = f4 * 0.55f * f43;
        } else {
            f14 = f43 * 0.08f;
            f15 = fMax * 0.48f;
        }
        float fMax7 = Math.max(f14, f15);
        if (z3) {
            f16 = f9 * 0.06f;
            f17 = 0.62f * f5 * f9;
        } else {
            f16 = f9 * 0.08f;
            f17 = fMax2 * 0.48f;
        }
        float f101 = 1.0f / fMax7;
        float fMax8 = 1.0f / Math.max(f16, f17);
        float f102 = f11 * f9;
        int i74 = 0;
        while (i74 < iE2) {
            float f103 = i74;
            float f104 = (f103 - f102) * fMax8;
            float f105 = f104 * f104;
            boolean z13 = i74 < iE3;
            int i75 = i74 * iE;
            float f106 = fMax8;
            int i76 = 0;
            while (i76 < iE) {
                int i77 = i75 + i76;
                float f107 = f43;
                float f108 = (i76 - f82) * f101;
                zArr3[i77] = ((((f108 * f108) + f105) > 1.0f ? 1 : (((f108 * f108) + f105) == 1.0f ? 0 : -1)) < 0) || (z3 && (fArr4[i77] > 0.72f ? 1 : (fArr4[i77] == 0.72f ? 0 : -1)) > 0 && (f103 > f102 ? 1 : (f103 == f102 ? 0 : -1)) > 0) || (!z3 && (f13 > 0.22f ? 1 : (f13 == 0.22f ? 0 : -1)) > 0 && (fArr17[i77] > (0.66f * f13) ? 1 : (fArr17[i77] == (0.66f * f13) ? 0 : -1)) >= 0 && (fArr4[i77] > 0.48f ? 1 : (fArr4[i77] == 0.48f ? 0 : -1)) > 0);
                zArr4[i77] = ((z13 || i76 < iE3 || i76 >= iE - iE3) && fArr4[i77] < 0.32f) || (z3 && fArr4[i77] < 0.14f);
                i76++;
                f43 = f107;
            }
            i74++;
            fMax8 = f106;
        }
        float f109 = f43;
        float[] fArr24 = pfVar3.p;
        float[] fArr25 = pfVar3.q;
        boolean[] zArr5 = pfVar3.h0;
        boolean[] zArr6 = pfVar3.j0;
        int i78 = iE - 1;
        int iRound = Math.round(f12 * i78);
        int i79 = i6;
        int iRound2 = Math.round(f11 * i79);
        int iRound3 = Math.round(0.12f * f10);
        int i80 = iE2;
        int i81 = 2;
        int i82 = 0;
        while (true) {
            if (i82 >= i81) {
                i7 = i80;
                i8 = i78;
                zArr = zArr6;
                f18 = f9;
                f19 = f109;
                i9 = i53;
                f20 = f10;
                break;
            }
            int i83 = i82;
            float[] fArr26 = pfVar3.m0;
            int i84 = i81;
            int i85 = iRound3;
            f19 = f109;
            float[] fArr27 = fArr;
            int i86 = iE3;
            float[] fArr28 = fArr2;
            int i87 = i79;
            f18 = f9;
            boolean[] zArr7 = zArr3;
            boolean[] zArr8 = zArr3;
            i8 = i78;
            int i88 = i53;
            int i89 = i80;
            boolean[] zArr9 = zArr6;
            f20 = f10;
            int iE4 = e(fArr23, fArr27, fArr28, zArr7, i88, 4, fArr26, pfVar3);
            int iE5 = e(fArr23, fArr27, fArr28, zArr4, i88, 5, pfVar3.n0, pfVar3);
            int i90 = i88;
            int i91 = 0;
            while (i91 < i90) {
                float f110 = fArr23[i91];
                float f111 = fArr[i91];
                float f112 = fArr2[i91];
                int i92 = i90;
                int i93 = iE4;
                float fL = l(f110, f111, f112, fArr26, i93);
                float fL2 = l(f110, f111, f112, pfVar3.n0, iE5);
                float f113 = (fL2 - fL) / ((fL2 + fL) + 0.007f);
                if (fArr4[i91] < 0.44f) {
                    float f114 = fArr3[i91];
                    if (f114 > 0.16f) {
                        fMin = Math.min(1.2f, f114 * 2.2f);
                    } else {
                        fMin = 0.0f;
                    }
                } else {
                    fMin = 0.0f;
                }
                float f115 = (((fArr4[i91] - 0.36f) * 4.8f) + (f113 * 2.75f)) - fMin;
                fArr25[i91] = ((f115 / (Math.abs(f115) + 1.0f)) * 0.5f) + 0.5f;
                i91++;
                iE4 = i93;
                i90 = i92;
            }
            float[] fArr29 = fArr25;
            float[] fArr30 = fArr25;
            i9 = i90;
            j(fArr23, fArr29, pfVar3.E, pfVar3, iE, i89, 0.008f);
            float[] fArr31 = pfVar3.E;
            for (int i94 = 0; i94 < i9; i94++) {
                boolean z14 = fArr31[i94] > 0.5f;
                if (z14 && fArr4[i94] < 0.4f && fArr3[i94] > 0.28f) {
                    z14 = false;
                }
                zArr5[i94] = z14;
            }
            boolean[] zArr10 = pfVar3.i0;
            i7 = i89;
            int i95 = 0;
            while (i95 < i7) {
                int iMax = Math.max(0, i95 - 1);
                int i96 = i95 + 1;
                int i97 = i87;
                int iMin5 = Math.min(i97, i96);
                int i98 = i95 * iE;
                int i99 = 0;
                while (i99 < iE) {
                    int i100 = i96;
                    boolean[] zArr11 = zArr4;
                    int iMax2 = Math.max(0, i99 - 1);
                    int i101 = i99 + 1;
                    int iMin6 = Math.min(i8, i101);
                    boolean z15 = false;
                    int i102 = iMax;
                    while (i102 <= iMin5 && !z15) {
                        int i103 = i102 * iE;
                        int i104 = iMin5;
                        for (int i105 = iMax2; i105 <= iMin6; i105++) {
                            if (zArr5[i103 + i105]) {
                                z15 = true;
                                break;
                            }
                        }
                        i102++;
                        iMin5 = i104;
                    }
                    zArr10[i99 + i98] = z15;
                    i96 = i100;
                    i99 = i101;
                    iMin5 = iMin5;
                    zArr4 = zArr11;
                }
                i95 = i96;
                i87 = i97;
            }
            boolean[] zArr12 = zArr4;
            i79 = i87;
            int i106 = 0;
            while (i106 < i7) {
                int i107 = 0;
                int iMax3 = Math.max(0, i106 - 1);
                int i108 = i106 + 1;
                int iMin7 = Math.min(i79, i108);
                int i109 = i106 * iE;
                while (i107 < iE) {
                    int i110 = iMax3;
                    int i111 = i108;
                    int iMax4 = Math.max(0, i107 - 1);
                    int i112 = i107 + 1;
                    int iMin8 = Math.min(i8, i112);
                    boolean z16 = true;
                    int i113 = i110;
                    while (i113 <= iMin7 && z16) {
                        int i114 = i113 * iE;
                        int i115 = iMin7;
                        for (int i116 = iMax4; i116 <= iMin8; i116++) {
                            if (!zArr10[i114 + i116]) {
                                z16 = false;
                                break;
                            }
                        }
                        i113++;
                        iMin7 = i115;
                    }
                    zArr5[i107 + i109] = z16;
                    iMax3 = i110;
                    i108 = i111;
                    i107 = i112;
                    iMin7 = iMin7;
                }
                i106 = i108;
            }
            int iMax5 = Math.max(0, Math.min(i8, iRound));
            int iMax6 = Math.max(0, Math.min(i79, iRound2));
            int i117 = (iMax6 * iE) + iMax5;
            if (!zArr5[i117]) {
                int i118 = 1;
                int i119 = i85;
                while (true) {
                    if (i118 > i119) {
                        i13 = iRound2;
                        i14 = iRound;
                        i85 = i119;
                        i117 = -1;
                        break;
                    }
                    int i120 = -i118;
                    int i121 = i120;
                    while (i121 <= i118) {
                        i13 = iRound2;
                        int i122 = i120;
                        while (i122 <= i118) {
                            i14 = iRound;
                            i85 = i119;
                            if (Math.max(Math.abs(i122), Math.abs(i121)) == i118) {
                                int i123 = iMax5 + i122;
                                int i124 = iMax6 + i121;
                                if (i123 >= 0 && i123 < iE && i124 >= 0 && i124 < i7) {
                                    i117 = (i124 * iE) + i123;
                                    if (zArr5[i117]) {
                                        break;
                                    }
                                }
                            }
                            i122++;
                            iRound = i14;
                            i119 = i85;
                        }
                        i121++;
                        iRound2 = i13;
                    }
                    i118++;
                }
            } else {
                i13 = iRound2;
                i14 = iRound;
            }
            zArr = zArr9;
            int i125 = 0;
            Arrays.fill(zArr, false);
            if (i117 >= 0) {
                int[] iArr2 = pfVar3.l0;
                iArr2[0] = i117;
                zArr[i117] = true;
                int i126 = 1;
                while (i126 > 0) {
                    i126--;
                    int i127 = iArr2[i126];
                    int i128 = i127 % iE;
                    int i129 = i127 / iE;
                    int iMax7 = Math.max(i125, i129 - 1);
                    int iMin9 = Math.min(i79, i129 + 1);
                    int iMax8 = Math.max(i125, i128 - 1);
                    int iMin10 = Math.min(i8, i128 + 1);
                    while (iMax7 <= iMin9) {
                        int i130 = iMax7 * iE;
                        for (int i131 = iMax8; i131 <= iMin10; i131++) {
                            int i132 = i130 + i131;
                            if (zArr5[i132] && !zArr[i132]) {
                                zArr[i132] = true;
                                iArr2[i126] = i132;
                                i126++;
                            }
                        }
                        iMax7++;
                        i125 = 0;
                    }
                }
            }
            i(zArr, pfVar3.k0, pfVar3.l0, iE, i7);
            for (int i133 = 0; i133 < i9; i133++) {
                fArr24[i133] = zArr[i133] ? 1.0f : 0.0f;
            }
            if (i83 == 0) {
                d(fArr24, pfVar3.v, pfVar3.F, pfVar3.e0, iE, i7, 1);
                float[] fArr32 = pfVar3.v;
                int i134 = 0;
                int i135 = 0;
                int i136 = 0;
                while (i136 < i7) {
                    int i137 = i86;
                    boolean z17 = i136 < i137;
                    int i138 = i136 * iE;
                    boolean[] zArr13 = zArr5;
                    int i139 = 0;
                    while (i139 < iE) {
                        int i140 = i138 + i139;
                        float f116 = fArr32[i140];
                        zArr8[i140] = f116 > 0.9f;
                        if (z17 || i139 < i137) {
                            fArr6 = fArr32;
                        } else {
                            fArr6 = fArr32;
                            if (i139 < iE - i137) {
                                z4 = false;
                            }
                            if (f116 < 0.1f || (!z4 && fArr4[i140] >= 0.5f)) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            zArr12[i140] = z5;
                            if (zArr8[i140]) {
                                i134++;
                            }
                            if (z5) {
                                i135++;
                            }
                            i139++;
                            fArr32 = fArr6;
                        }
                        z4 = true;
                        if (f116 < 0.1f) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        zArr12[i140] = z5;
                        if (zArr8[i140]) {
                            i134++;
                        }
                        if (z5) {
                            i135++;
                        }
                        i139++;
                        fArr32 = fArr6;
                    }
                    i136++;
                    i86 = i137;
                    zArr5 = zArr13;
                }
                zArr2 = zArr5;
                i15 = i86;
                if (i134 < 12 || i135 < 12) {
                    break;
                }
            } else {
                zArr2 = zArr5;
                i15 = i86;
            }
            iRound = i14;
            i78 = i8;
            zArr6 = zArr;
            i53 = i9;
            iE3 = i15;
            i80 = i7;
            fArr25 = fArr30;
            zArr5 = zArr2;
            i81 = i84;
            f9 = f18;
            zArr3 = zArr8;
            f10 = f20;
            iRound3 = i85;
            iRound2 = i13;
            i82 = i83 + 1;
            f109 = f19;
            zArr4 = zArr12;
        }
        nf nfVar2 = new nf();
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i141 = 0;
        for (int i142 = 0; i142 < i9; i142++) {
            if (zArr[i142]) {
                i141++;
                d2 += (double) (i142 % iE);
                d3 += (double) (i142 / iE);
            }
        }
        float f117 = i141 / i9;
        nfVar2.d = f117;
        boolean z18 = f117 < 0.006f || f117 > 0.88f;
        nfVar2.e = z18;
        float[] fArr33 = pfVar3.E;
        float[] fArr34 = pfVar3.t;
        if (z18) {
            for (int i143 = 0; i143 < i7; i143++) {
                float f118 = 0.3f;
                float f119 = (i143 - (f8 * f18)) / (f18 * 0.3f);
                int i144 = i143 * iE;
                int i145 = 0;
                while (i145 < iE) {
                    float f120 = (i145 - (f7 * f19)) / (f19 * f118);
                    float fSqrt3 = (float) Math.sqrt((f119 * f119) + (f120 * f120));
                    int i146 = i144 + i145;
                    fArr33[i146] = 1.0f - n(0.55f, 1.25f, fSqrt3);
                    fArr34[i146] = Math.max(0.0f, fSqrt3 - 0.8f) * 0.3f * f20;
                    i145++;
                    f118 = 0.3f;
                }
            }
            nfVar2.b = f7;
            nfVar2.c = f8;
            fArr5 = fArr34;
            i11 = i7;
            i10 = 0;
        } else {
            int i147 = i141;
            fArr5 = fArr34;
            i10 = 0;
            int i148 = i7;
            j(fArr23, fArr24, fArr33, pfVar3, iE, i7, 0.001f);
            for (int i149 = 0; i149 < i9; i149++) {
                fArr33[i149] = f(fArr33[i149]);
            }
            i11 = i148;
            h(zArr, fArr5, iE, i11);
            double d4 = i147;
            nfVar2.b = ((float) (d2 / d4)) / f19;
            nfVar2.c = ((float) (d3 / d4)) / f18;
        }
        float fMax9 = Math.max(1.5f, ((0.044f * f22) + 0.008f) * f20);
        float[] fArr35 = pfVar3.r;
        int i150 = i10;
        while (i150 < i11) {
            float f121 = 1.0f;
            float f122 = ((1.0f - (i150 / f18)) * 0.28f) + 0.72f;
            int i151 = i150 * iE;
            int i152 = i10;
            while (i152 < iE) {
                int i153 = i151 + i152;
                fArr35[i153] = (f121 - fArr33[i153]) * ((n(0.0f, f121, fArr5[i153] / fMax9) * 0.45f) + 0.55f) * f122;
                i152++;
                fMax9 = fMax9;
                f121 = 1.0f;
            }
            i150++;
            fMax9 = fMax9;
        }
        float f123 = (0.0018f * f22) + 3.0E-4f;
        int i154 = i4;
        float[] fArr36 = new float[i154];
        if (z2) {
            float[] fArr37 = pfVar3.s;
            int i155 = i2;
            float f124 = f19 / i155;
            int i156 = i3;
            float f125 = f18 / i156;
            int i157 = i10;
            while (i157 < i156) {
                float f126 = ((i157 + 0.5f) * f125) - 0.5f;
                int iFloor = (int) Math.floor(f126);
                float f127 = f126 - iFloor;
                int iMin11 = Math.min(i79, iFloor + 1);
                if (iFloor < 0) {
                    iFloor = i10;
                }
                int i158 = i157 * i155;
                int i159 = iFloor * iE;
                int i160 = iMin11 * iE;
                int i161 = i79;
                int i162 = i10;
                while (i162 < i155) {
                    float f128 = ((i162 + 0.5f) * f124) - 0.5f;
                    nf nfVar3 = nfVar2;
                    int i163 = i154;
                    int iFloor2 = (int) Math.floor(f128);
                    float f129 = f128 - iFloor2;
                    float f130 = f124;
                    int i164 = i8;
                    int iMin12 = Math.min(i164, iFloor2 + 1);
                    if (iFloor2 < 0) {
                        iFloor2 = i10;
                    }
                    float f131 = 1.0f - f129;
                    fArr37[i158 + i162] = (((fArr35[iMin12 + i160] * f129) + (fArr35[iFloor2 + i160] * f131)) * f127) + ((1.0f - f127) * ((fArr35[i159 + iMin12] * f129) + (fArr35[i159 + iFloor2] * f131)));
                    i162++;
                    i155 = i2;
                    nfVar2 = nfVar3;
                    i8 = i164;
                    i154 = i163;
                    f124 = f130;
                }
                i157++;
                i155 = i2;
                i156 = i3;
                i79 = i161;
                f124 = f124;
            }
            nfVar = nfVar2;
            i12 = i154;
            k(iArr, fArr37, fArr36, pfVar3, i2, i3, 2, f123);
        } else {
            k(iArr, fArr35, fArr36, pfVar3, i2, i3, 2, f123);
            nfVar = nfVar2;
            i12 = i154;
        }
        int i165 = i12;
        for (int i166 = i10; i166 < i165; i166++) {
            float f132 = f(fArr36[i166]);
            if (f132 < 0.055f) {
                f132 = 0.0f;
            }
            fArr36[i166] = f132;
        }
        nf nfVar4 = nfVar;
        nfVar4.a = fArr36;
        return nfVar4;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087  */
    public static float[] b(float[] fArr, float[] fArr2, int[] iArr, int[] iArr2, float f2) {
        float fMin;
        if (fArr == null || fArr.length != fArr2.length) {
            return (float[]) fArr2.clone();
        }
        int i2 = 0;
        if (iArr == null || iArr.length != fArr.length || iArr2.length != fArr.length) {
            if (fArr.length != fArr2.length) {
                return (float[]) fArr2.clone();
            }
            while (i2 < fArr.length) {
                float f3 = fArr2[i2] - fArr[i2];
                float fAbs = Math.abs(f3);
                if (fAbs < 0.028f) {
                    fMin = 0.16f * f2;
                } else if (fAbs < 0.1f) {
                    fMin = f2 * 0.42f;
                } else {
                    fMin = fAbs > 0.3f ? Math.min(0.82f, 1.3f * f2) : f2;
                }
                fArr[i2] = (f3 * fMin) + fArr[i2];
                i2++;
            }
            return fArr;
        }
        float fMin2 = Math.min(0.14f, 0.42f * f2);
        float fMin3 = Math.min(0.45f, 0.9f * f2);
        float fMin4 = Math.min(0.84f, Math.max(0.55f, f2 * 1.45f));
        while (i2 < fArr.length) {
            int i3 = iArr[i2];
            int i4 = iArr2[i2];
            int iAbs = Math.abs((i4 & 255) - (i3 & 255)) + Math.abs(((i4 >> 8) & 255) - ((i3 >> 8) & 255)) + Math.abs(((i4 >> 16) & 255) - ((i3 >> 16) & 255));
            float f4 = fArr2[i2] - fArr[i2];
            float fAbs2 = Math.abs(f4);
            float f5 = 0.04f;
            if (iAbs < 18) {
                if (fAbs2 >= 0.032f) {
                    if (fAbs2 < 0.14f) {
                        f5 = fMin2;
                    } else {
                        f5 = fMin3;
                    }
                }
            } else if (iAbs >= 48) {
                f5 = fMin4;
            } else if (fAbs2 < 0.04f) {
                f5 = fMin2;
            } else {
                f5 = fMin3;
            }
            fArr[i2] = (f4 * f5) + fArr[i2];
            i2++;
        }
        return fArr;
    }

    public static float[] c(float[] fArr, int i2, int i3) {
        double d2;
        float[] fArr2 = new float[fArr.length];
        float[] fArr3 = new float[fArr.length];
        double[] dArr = new double[Math.max(i2, i3) + 1];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            d2 = 0.0d;
            if (i5 >= i3) {
                break;
            }
            int i6 = i5 * i2;
            dArr[i4] = 0.0d;
            int i7 = i4;
            while (i7 < i2) {
                int i8 = i7 + 1;
                dArr[i8] = dArr[i7] + ((double) fArr[i7 + i6]);
                i7 = i8;
            }
            int i9 = i4;
            while (i9 < i2) {
                int iMax = Math.max(i4, i9 - 2);
                int iMin = Math.min(i2 - 1, i9 + 2);
                fArr2[i6 + i9] = (float) ((dArr[iMin + 1] - dArr[iMax]) / ((double) ((iMin - iMax) + 1)));
                i9++;
                i5 = i5;
                i4 = 0;
            }
            i5++;
            i4 = 0;
        }
        int i10 = 0;
        while (i10 < i2) {
            dArr[0] = d2;
            int i11 = 0;
            while (i11 < i3) {
                int i12 = i11 + 1;
                dArr[i12] = dArr[i11] + ((double) fArr2[(i11 * i2) + i10]);
                i11 = i12;
            }
            for (int i13 = 0; i13 < i3; i13++) {
                int iMax2 = Math.max(0, i13 - 2);
                int iMin2 = Math.min(i3 - 1, i13 + 2);
                fArr3[(i13 * i2) + i10] = (float) ((dArr[iMin2 + 1] - dArr[iMax2]) / ((double) ((iMin2 - iMax2) + 1)));
            }
            i10++;
            d2 = 0.0d;
        }
        return fArr3;
    }

    public static void d(float[] fArr, float[] fArr2, float[] fArr3, double[] dArr, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i5 * i2;
            dArr[0] = 0.0d;
            int i7 = 0;
            while (i7 < i2) {
                int i8 = i7 + 1;
                dArr[i8] = dArr[i7] + ((double) fArr[i7 + i6]);
                i7 = i8;
            }
            for (int i9 = 0; i9 < i2; i9++) {
                int iMax = Math.max(0, i9 - i4);
                int iMin = Math.min(i2 - 1, i9 + i4);
                fArr3[i6 + i9] = (float) ((dArr[iMin + 1] - dArr[iMax]) / ((double) ((iMin - iMax) + 1)));
            }
        }
        for (int i10 = 0; i10 < i2; i10++) {
            dArr[0] = 0.0d;
            int i11 = 0;
            while (i11 < i3) {
                int i12 = i11 + 1;
                dArr[i12] = dArr[i11] + ((double) fArr3[(i11 * i2) + i10]);
                i11 = i12;
            }
            for (int i13 = 0; i13 < i3; i13++) {
                int iMax2 = Math.max(0, i13 - i4);
                int iMin2 = Math.min(i3 - 1, i13 + i4);
                fArr2[(i13 * i2) + i10] = (float) ((dArr[iMin2 + 1] - dArr[iMax2]) / ((double) ((iMin2 - iMax2) + 1)));
            }
        }
    }

    public static int e(float[] fArr, float[] fArr2, float[] fArr3, boolean[] zArr, int i2, int i3, float[] fArr4, pf pfVar) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            if (zArr[i6]) {
                i5++;
            }
        }
        if (i5 == 0) {
            fArr4[0] = 0.5f;
            fArr4[1] = 0.0f;
            fArr4[2] = 0.0f;
            return 1;
        }
        int iMax = Math.max(1, i5 / 256);
        float[] fArr5 = pfVar.o0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i2; i9++) {
            if (zArr[i9]) {
                int i10 = i8 + 1;
                if (i8 % iMax == 0 && i7 < 256) {
                    int i11 = i7 * 3;
                    fArr5[i11] = fArr[i9];
                    fArr5[i11 + 1] = fArr2[i9];
                    fArr5[i11 + 2] = fArr3[i9];
                    i7++;
                }
                i8 = i10;
            }
        }
        int iMin = Math.min(i3, i7);
        int i12 = 0;
        while (true) {
            float f2 = Float.MAX_VALUE;
            if (i12 >= iMin) {
                break;
            }
            float f3 = (i12 + 0.5f) / iMin;
            int i13 = 0;
            for (int i14 = 0; i14 < i7; i14++) {
                float fAbs = Math.abs(fArr5[i14 * 3] - f3);
                if (fAbs < f2) {
                    i13 = i14;
                    f2 = fAbs;
                }
            }
            int i15 = i12 * 3;
            int i16 = i13 * 3;
            fArr4[i15] = fArr5[i16];
            fArr4[i15 + 1] = fArr5[i16 + 1];
            fArr4[i15 + 2] = fArr5[i16 + 2];
            i12++;
        }
        int i17 = 0;
        while (i17 < 3) {
            float[] fArr6 = pfVar.p0;
            Arrays.fill(fArr6, 0.0f);
            int i18 = i4;
            while (i18 < i7) {
                int i19 = i18 * 3;
                float f4 = fArr5[i19];
                float f5 = fArr5[i19 + 1];
                float f6 = fArr5[i19 + 2];
                int i20 = i4;
                float f7 = Float.MAX_VALUE;
                while (i4 < iMin) {
                    int i21 = i4 * 3;
                    float f8 = (f4 - fArr4[i21]) * 1.0f;
                    float f9 = (f5 - fArr4[i21 + 1]) * 1.9f;
                    float f10 = (f6 - fArr4[i21 + 2]) * 1.9f;
                    float f11 = (f10 * f10) + (f9 * f9) + (f8 * f8);
                    if (f11 < f7) {
                        i20 = i4;
                        f7 = f11;
                    }
                    i4++;
                }
                int i22 = i20 * 4;
                fArr6[i22] = fArr6[i22] + f4;
                int i23 = i22 + 1;
                fArr6[i23] = fArr6[i23] + f5;
                int i24 = i22 + 2;
                fArr6[i24] = fArr6[i24] + f6;
                int i25 = i22 + 3;
                fArr6[i25] = fArr6[i25] + 1.0f;
                i18++;
                i4 = 0;
            }
            for (int i26 = 0; i26 < iMin; i26++) {
                int i27 = i26 * 4;
                int i28 = i26 * 3;
                float f12 = fArr6[i27 + 3];
                if (f12 > 0.0f) {
                    float f13 = 1.0f / f12;
                    fArr4[i28] = fArr6[i27] * f13;
                    fArr4[i28 + 1] = fArr6[i27 + 1] * f13;
                    fArr4[i28 + 2] = fArr6[i27 + 2] * f13;
                }
            }
            i17++;
            i4 = 0;
        }
        return iMin;
    }

    public static float f(float f2) {
        float f3 = 0.0f;
        if (f2 >= 0.0f) {
            f3 = 1.0f;
            if (f2 <= 1.0f) {
                return f2;
            }
        }
        return f3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:22:0x003e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[LOOP:0: B:24:0x0041->B:25:0x0043, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    public static void g(final of ofVar, final int[] iArr, final int i2, final int i3, final int i4, int i5, int[] iArr2, int[] iArr3, float[] fArr) {
        int[] iArr4;
        final float[] fArr2;
        boolean z;
        final int[] iArr5;
        int[] iArr6;
        int i6;
        int i7;
        final int i8 = ofVar.a;
        final int i9 = ofVar.b;
        float f2 = i8 / i2;
        final float f3 = i9 / i3;
        int[] iArr7 = iArr2;
        if (iArr7.length >= i2) {
            iArr4 = iArr3;
            if (iArr4.length >= i2) {
                fArr2 = fArr;
                if (fArr2.length >= i2) {
                    z = false;
                }
                if (z) {
                    iArr7 = new int[i2];
                }
                iArr5 = iArr7;
                if (z) {
                    iArr6 = new int[i2];
                } else {
                    iArr6 = iArr4;
                }
                if (z) {
                    fArr2 = new float[i2];
                }
                if (z || i4 == 0) {
                    for (i6 = 0; i6 < i2; i6++) {
                        float f4 = ((i6 + 0.5f) * f2) - 0.5f;
                        int iFloor = (int) Math.floor(f4);
                        fArr2[i6] = f4 - iFloor;
                        iArr6[i6] = Math.min(i8 - 1, iFloor + 1);
                        iArr5[i6] = Math.max(0, iFloor);
                    }
                }
                i7 = i5 - i4;
                if (NativeEngine.AVAILABLE) {
                    final int[] iArr8 = iArr6;
                    fk0.y(i7, new ck0() { // from class: lf
                        @Override // defpackage.ck0
                        public final void c(int i10, int i11) {
                            of ofVar2 = ofVar;
                            NativeEngine.bokehCompositeRows((int[]) ofVar2.c, (float[]) ofVar2.d, i8, i9, iArr, i2, i3, i4, i10, i11, iArr5, iArr8, fArr2);
                        }
                    });
                } else {
                    final int[] iArr9 = iArr6;
                    final float[] fArr3 = fArr2;
                    fk0.y(i7, new ck0() { // from class: mf
                        @Override // defpackage.ck0
                        public final void c(int i10, int i11) {
                            for (int i12 = i10; i12 < i11; i12++) {
                                float f5 = (((i4 + i12) + 0.5f) * f3) - 0.5f;
                                int iFloor2 = (int) Math.floor(f5);
                                float f6 = f5 - iFloor2;
                                int iMin = Math.min(i9 - 1, iFloor2 + 1);
                                int i13 = 0;
                                int iMax = Math.max(0, iFloor2);
                                int i14 = i8;
                                int i15 = iMax * i14;
                                int i16 = iMin * i14;
                                int i17 = i2;
                                int i18 = i12 * i17;
                                float f7 = 1.0f;
                                float f8 = 1.0f - f6;
                                while (i13 < i17) {
                                    int i19 = iArr5[i13];
                                    int i20 = iArr9[i13];
                                    float f9 = fArr3[i13];
                                    float f10 = f7 - f9;
                                    int i21 = i15 + i19;
                                    int i22 = i15 + i20;
                                    int i23 = i19 + i16;
                                    int i24 = i20 + i16;
                                    float f11 = f10 * f8;
                                    float f12 = f9 * f8;
                                    float f13 = f10 * f6;
                                    float f14 = f9 * f6;
                                    of ofVar2 = ofVar;
                                    float[] fArr4 = (float[]) ofVar2.d;
                                    float f15 = f6;
                                    int i25 = i15;
                                    float fN = qf.n(0.35f, 1.95f, (fArr4[i24] * f14) + (fArr4[i23] * f13) + (fArr4[i22] * f12) + (fArr4[i21] * f11));
                                    if (fN > 0.0f) {
                                        int i26 = i18 + i13;
                                        int[] iArr10 = (int[]) ofVar2.c;
                                        int i27 = iArr10[i21];
                                        int i28 = iArr10[i22];
                                        int i29 = iArr10[i23];
                                        int i30 = iArr10[i24];
                                        float f16 = (((i30 >> 16) & 255) * f14) + (((i29 >> 16) & 255) * f13) + (((i28 >> 16) & 255) * f12) + (((i27 >> 16) & 255) * f11);
                                        float f17 = (((i30 >> 8) & 255) * f14) + (((i29 >> 8) & 255) * f13) + (((i28 >> 8) & 255) * f12) + (((i27 >> 8) & 255) * f11);
                                        float f18 = ((i30 & 255) * f14) + ((i29 & 255) * f13) + ((i28 & 255) * f12) + ((i27 & 255) * f11);
                                        int[] iArr11 = iArr;
                                        int i31 = iArr11[i26];
                                        float f19 = (i31 >> 16) & 255;
                                        float f20 = (i31 >> 8) & 255;
                                        float f21 = i31 & 255;
                                        iArr11[i26] = fk0.i(((f18 - f21) * fN) + f21) | (-16777216) | (fk0.i(((f16 - f19) * fN) + f19) << 16) | (fk0.i(((f17 - f20) * fN) + f20) << 8);
                                    }
                                    i13++;
                                    i16 = i16;
                                    f6 = f15;
                                    i15 = i25;
                                    i17 = i17;
                                    f7 = 1.0f;
                                }
                            }
                        }
                    });
                }
            }
            z = true;
            if (z) {
                iArr7 = new int[i2];
            }
            iArr5 = iArr7;
            if (z) {
                iArr6 = new int[i2];
            } else {
                iArr6 = iArr4;
            }
            if (z) {
                fArr2 = new float[i2];
            }
            if (z) {
                while (i6 < i2) {
                    float f5 = ((i6 + 0.5f) * f2) - 0.5f;
                    int iFloor2 = (int) Math.floor(f5);
                    fArr2[i6] = f5 - iFloor2;
                    iArr6[i6] = Math.min(i8 - 1, iFloor2 + 1);
                    iArr5[i6] = Math.max(0, iFloor2);
                }
            } else {
                while (i6 < i2) {
                    float f6 = ((i6 + 0.5f) * f2) - 0.5f;
                    int iFloor3 = (int) Math.floor(f6);
                    fArr2[i6] = f6 - iFloor3;
                    iArr6[i6] = Math.min(i8 - 1, iFloor3 + 1);
                    iArr5[i6] = Math.max(0, iFloor3);
                }
            }
            i7 = i5 - i4;
            if (NativeEngine.AVAILABLE) {
                final int[] iArr10 = iArr6;
                fk0.y(i7, new ck0() { // from class: lf
                    @Override // defpackage.ck0
                    public final void c(int i10, int i11) {
                        of ofVar2 = ofVar;
                        NativeEngine.bokehCompositeRows((int[]) ofVar2.c, (float[]) ofVar2.d, i8, i9, iArr, i2, i3, i4, i10, i11, iArr5, iArr10, fArr2);
                    }
                });
            } else {
                final int[] iArr11 = iArr6;
                final float[] fArr4 = fArr2;
                fk0.y(i7, new ck0() { // from class: mf
                    @Override // defpackage.ck0
                    public final void c(int i10, int i11) {
                        for (int i12 = i10; i12 < i11; i12++) {
                            float f7 = (((i4 + i12) + 0.5f) * f3) - 0.5f;
                            int iFloor4 = (int) Math.floor(f7);
                            float f8 = f7 - iFloor4;
                            int iMin = Math.min(i9 - 1, iFloor4 + 1);
                            int i13 = 0;
                            int iMax = Math.max(0, iFloor4);
                            int i14 = i8;
                            int i15 = iMax * i14;
                            int i16 = iMin * i14;
                            int i17 = i2;
                            int i18 = i12 * i17;
                            float f9 = 1.0f;
                            float f10 = 1.0f - f8;
                            while (i13 < i17) {
                                int i19 = iArr5[i13];
                                int i20 = iArr11[i13];
                                float f11 = fArr4[i13];
                                float f12 = f9 - f11;
                                int i21 = i15 + i19;
                                int i22 = i15 + i20;
                                int i23 = i19 + i16;
                                int i24 = i20 + i16;
                                float f13 = f12 * f10;
                                float f14 = f11 * f10;
                                float f15 = f12 * f8;
                                float f16 = f11 * f8;
                                of ofVar2 = ofVar;
                                float[] fArr5 = (float[]) ofVar2.d;
                                float f17 = f8;
                                int i25 = i15;
                                float fN = qf.n(0.35f, 1.95f, (fArr5[i24] * f16) + (fArr5[i23] * f15) + (fArr5[i22] * f14) + (fArr5[i21] * f13));
                                if (fN > 0.0f) {
                                    int i26 = i18 + i13;
                                    int[] iArr12 = (int[]) ofVar2.c;
                                    int i27 = iArr12[i21];
                                    int i28 = iArr12[i22];
                                    int i29 = iArr12[i23];
                                    int i30 = iArr12[i24];
                                    float f18 = (((i30 >> 16) & 255) * f16) + (((i29 >> 16) & 255) * f15) + (((i28 >> 16) & 255) * f14) + (((i27 >> 16) & 255) * f13);
                                    float f19 = (((i30 >> 8) & 255) * f16) + (((i29 >> 8) & 255) * f15) + (((i28 >> 8) & 255) * f14) + (((i27 >> 8) & 255) * f13);
                                    float f110 = ((i30 & 255) * f16) + ((i29 & 255) * f15) + ((i28 & 255) * f14) + ((i27 & 255) * f13);
                                    int[] iArr13 = iArr;
                                    int i31 = iArr13[i26];
                                    float f111 = (i31 >> 16) & 255;
                                    float f20 = (i31 >> 8) & 255;
                                    float f21 = i31 & 255;
                                    iArr13[i26] = fk0.i(((f110 - f21) * fN) + f21) | (-16777216) | (fk0.i(((f18 - f111) * fN) + f111) << 16) | (fk0.i(((f19 - f20) * fN) + f20) << 8);
                                }
                                i13++;
                                i16 = i16;
                                f8 = f17;
                                i15 = i25;
                                i17 = i17;
                                f9 = 1.0f;
                            }
                        }
                    }
                });
            }
        }
        iArr4 = iArr3;
        fArr2 = fArr;
        z = true;
        if (z) {
            iArr7 = new int[i2];
        }
        iArr5 = iArr7;
        if (z) {
            iArr6 = new int[i2];
        } else {
            iArr6 = iArr4;
        }
        if (z) {
            fArr2 = new float[i2];
        }
        if (z) {
            while (i6 < i2) {
                float f7 = ((i6 + 0.5f) * f2) - 0.5f;
                int iFloor4 = (int) Math.floor(f7);
                fArr2[i6] = f7 - iFloor4;
                iArr6[i6] = Math.min(i8 - 1, iFloor4 + 1);
                iArr5[i6] = Math.max(0, iFloor4);
            }
        } else {
            while (i6 < i2) {
                float f8 = ((i6 + 0.5f) * f2) - 0.5f;
                int iFloor5 = (int) Math.floor(f8);
                fArr2[i6] = f8 - iFloor5;
                iArr6[i6] = Math.min(i8 - 1, iFloor5 + 1);
                iArr5[i6] = Math.max(0, iFloor5);
            }
        }
        i7 = i5 - i4;
        if (NativeEngine.AVAILABLE) {
            final int[] iArr12 = iArr6;
            fk0.y(i7, new ck0() { // from class: lf
                @Override // defpackage.ck0
                public final void c(int i10, int i11) {
                    of ofVar2 = ofVar;
                    NativeEngine.bokehCompositeRows((int[]) ofVar2.c, (float[]) ofVar2.d, i8, i9, iArr, i2, i3, i4, i10, i11, iArr5, iArr12, fArr2);
                }
            });
        } else {
            final int[] iArr13 = iArr6;
            final float[] fArr5 = fArr2;
            fk0.y(i7, new ck0() { // from class: mf
                @Override // defpackage.ck0
                public final void c(int i10, int i11) {
                    for (int i12 = i10; i12 < i11; i12++) {
                        float f9 = (((i4 + i12) + 0.5f) * f3) - 0.5f;
                        int iFloor6 = (int) Math.floor(f9);
                        float f10 = f9 - iFloor6;
                        int iMin = Math.min(i9 - 1, iFloor6 + 1);
                        int i13 = 0;
                        int iMax = Math.max(0, iFloor6);
                        int i14 = i8;
                        int i15 = iMax * i14;
                        int i16 = iMin * i14;
                        int i17 = i2;
                        int i18 = i12 * i17;
                        float f11 = 1.0f;
                        float f12 = 1.0f - f10;
                        while (i13 < i17) {
                            int i19 = iArr5[i13];
                            int i20 = iArr13[i13];
                            float f13 = fArr5[i13];
                            float f14 = f11 - f13;
                            int i21 = i15 + i19;
                            int i22 = i15 + i20;
                            int i23 = i19 + i16;
                            int i24 = i20 + i16;
                            float f15 = f14 * f12;
                            float f16 = f13 * f12;
                            float f17 = f14 * f10;
                            float f18 = f13 * f10;
                            of ofVar2 = ofVar;
                            float[] fArr6 = (float[]) ofVar2.d;
                            float f19 = f10;
                            int i25 = i15;
                            float fN = qf.n(0.35f, 1.95f, (fArr6[i24] * f18) + (fArr6[i23] * f17) + (fArr6[i22] * f16) + (fArr6[i21] * f15));
                            if (fN > 0.0f) {
                                int i26 = i18 + i13;
                                int[] iArr14 = (int[]) ofVar2.c;
                                int i27 = iArr14[i21];
                                int i28 = iArr14[i22];
                                int i29 = iArr14[i23];
                                int i30 = iArr14[i24];
                                float f110 = (((i30 >> 16) & 255) * f18) + (((i29 >> 16) & 255) * f17) + (((i28 >> 16) & 255) * f16) + (((i27 >> 16) & 255) * f15);
                                float f111 = (((i30 >> 8) & 255) * f18) + (((i29 >> 8) & 255) * f17) + (((i28 >> 8) & 255) * f16) + (((i27 >> 8) & 255) * f15);
                                float f112 = ((i30 & 255) * f18) + ((i29 & 255) * f17) + ((i28 & 255) * f16) + ((i27 & 255) * f15);
                                int[] iArr15 = iArr;
                                int i31 = iArr15[i26];
                                float f113 = (i31 >> 16) & 255;
                                float f20 = (i31 >> 8) & 255;
                                float f21 = i31 & 255;
                                iArr15[i26] = fk0.i(((f112 - f21) * fN) + f21) | (-16777216) | (fk0.i(((f110 - f113) * fN) + f113) << 16) | (fk0.i(((f111 - f20) * fN) + f20) << 8);
                            }
                            i13++;
                            i16 = i16;
                            f10 = f19;
                            i15 = i25;
                            i17 = i17;
                            f11 = 1.0f;
                        }
                    }
                }
            });
        }
    }

    public static void h(boolean[] zArr, float[] fArr, int i2, int i3) {
        int i4 = i2 * i3;
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = zArr[i5] ? 0.0f : 1.0E9f;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = i6 * i2;
            for (int i8 = 0; i8 < i2; i8++) {
                int i9 = i7 + i8;
                float fMin = fArr[i9];
                if (i8 > 0) {
                    fMin = Math.min(fMin, fArr[i9 - 1] + 1.0f);
                }
                if (i6 > 0) {
                    int i10 = i9 - i2;
                    fMin = Math.min(fMin, fArr[i10] + 1.0f);
                    if (i8 > 0) {
                        fMin = Math.min(fMin, fArr[i10 - 1] + 1.4142f);
                    }
                    if (i8 < i2 - 1) {
                        fMin = Math.min(fMin, fArr[i10 + 1] + 1.4142f);
                    }
                }
                fArr[i9] = fMin;
            }
        }
        int i11 = i3 - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            int i13 = i12 * i2;
            int i14 = i2 - 1;
            for (int i15 = i14; i15 >= 0; i15--) {
                int i16 = i13 + i15;
                float fMin2 = fArr[i16];
                if (i15 < i14) {
                    fMin2 = Math.min(fMin2, fArr[i16 + 1] + 1.0f);
                }
                if (i12 < i11) {
                    int i17 = i16 + i2;
                    fMin2 = Math.min(fMin2, fArr[i17] + 1.0f);
                    if (i15 < i14) {
                        fMin2 = Math.min(fMin2, fArr[i17 + 1] + 1.4142f);
                    }
                    if (i15 > 0) {
                        fMin2 = Math.min(fMin2, fArr[i17 - 1] + 1.4142f);
                    }
                }
                fArr[i16] = fMin2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    public static void i(boolean[] zArr, boolean[] zArr2, int[] iArr, int i2, int i3) {
        int i4 = i2 * i3;
        Arrays.fill(zArr2, 0, i4, false);
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            if (!zArr[i6] && !zArr2[i6]) {
                zArr2[i6] = true;
                iArr[i5] = i6;
                i5++;
            }
            int i7 = ((i3 - 1) * i2) + i6;
            if (!zArr[i7] && !zArr2[i7]) {
                zArr2[i7] = true;
                iArr[i5] = i7;
                i5++;
            }
        }
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = i8 * i2;
            if (!zArr[i9] && !zArr2[i9]) {
                zArr2[i9] = true;
                iArr[i5] = i9;
                i5++;
            }
            int i10 = (i9 + i2) - 1;
            if (!zArr[i10] && !zArr2[i10]) {
                zArr2[i10] = true;
                iArr[i5] = i10;
                i5++;
            }
        }
        while (i5 > 0) {
            int i11 = i5 - 1;
            int i12 = iArr[i11];
            int i13 = i12 % i2;
            int i14 = i12 / i2;
            if (i13 > 0) {
                int i15 = i12 - 1;
                if (zArr[i15] || zArr2[i15]) {
                    i5 = i11;
                } else {
                    zArr2[i15] = true;
                    iArr[i11] = i15;
                }
            } else {
                i5 = i11;
            }
            if (i13 < i2 - 1) {
                int i16 = i12 + 1;
                if (!zArr[i16] && !zArr2[i16]) {
                    zArr2[i16] = true;
                    iArr[i5] = i16;
                    i5++;
                }
            }
            if (i14 > 0) {
                int i17 = i12 - i2;
                if (!zArr[i17] && !zArr2[i17]) {
                    zArr2[i17] = true;
                    iArr[i5] = i17;
                    i5++;
                }
            }
            if (i14 < i3 - 1) {
                int i18 = i12 + i2;
                if (!zArr[i18] && !zArr2[i18]) {
                    zArr2[i18] = true;
                    iArr[i5] = i18;
                    i5++;
                }
            }
        }
        for (int i19 = 0; i19 < i4; i19++) {
            if (!zArr2[i19]) {
                zArr[i19] = true;
            }
        }
    }

    public static void j(float[] fArr, float[] fArr2, float[] fArr3, pf pfVar, int i2, int i3, float f2) {
        int i4 = i2 * i3;
        d(fArr, pfVar.u, pfVar.F, pfVar.e0, i2, i3, 2);
        d(fArr2, pfVar.v, pfVar.F, pfVar.e0, i2, i3, 2);
        for (int i5 = 0; i5 < i4; i5++) {
            float[] fArr4 = pfVar.w;
            float f3 = fArr[i5];
            fArr4[i5] = f3 * f3;
            pfVar.x[i5] = fArr[i5] * fArr2[i5];
        }
        d(pfVar.w, pfVar.y, pfVar.F, pfVar.e0, i2, i3, 2);
        d(pfVar.x, pfVar.z, pfVar.F, pfVar.e0, i2, i3, 2);
        for (int i6 = 0; i6 < i4; i6++) {
            float f4 = pfVar.y[i6];
            float[] fArr5 = pfVar.u;
            float f5 = fArr5[i6];
            float f6 = pfVar.z[i6];
            float[] fArr6 = pfVar.v;
            float f7 = (f6 - (f5 * fArr6[i6])) / ((f4 - (f5 * f5)) + f2);
            pfVar.A[i6] = f7;
            pfVar.B[i6] = fArr6[i6] - (f7 * fArr5[i6]);
        }
        d(pfVar.A, pfVar.C, pfVar.F, pfVar.e0, i2, i3, 2);
        d(pfVar.B, pfVar.D, pfVar.F, pfVar.e0, i2, i3, 2);
        for (int i7 = 0; i7 < i4; i7++) {
            fArr3[i7] = (pfVar.C[i7] * fArr[i7]) + pfVar.D[i7];
        }
    }

    public static void k(int[] iArr, float[] fArr, float[] fArr2, pf pfVar, int i2, int i3, int i4, float f2) {
        pf pfVar2 = pfVar;
        if (NativeEngine.AVAILABLE) {
            NativeEngine.guidedRgbFilter(iArr, fArr, fArr2, i2, i3, i4, f2);
            return;
        }
        int i5 = i2 * i3;
        pfVar2.a(i5, i2, i3);
        if (i5 > pfVar2.d) {
            pfVar2.d = i5;
            pfVar2.G = new float[i5];
            pfVar2.H = new float[i5];
            pfVar2.I = new float[i5];
            pfVar2.J = new float[i5];
            pfVar2.K = new float[i5];
            pfVar2.L = new float[i5];
            pfVar2.M = new float[i5];
            pfVar2.N = new float[i5];
            pfVar2.O = new float[i5];
            pfVar2.P = new float[i5];
            pfVar2.Q = new float[i5];
            pfVar2.R = new float[i5];
            pfVar2.S = new float[i5];
            pfVar2.T = new float[i5];
            pfVar2.U = new float[i5];
            pfVar2.V = new float[i5];
            pfVar2.W = new float[i5];
            pfVar2.X = new float[i5];
            pfVar2.Y = new float[i5];
            pfVar2.Z = new float[i5];
            pfVar2.a0 = new float[i5];
            pfVar2.b0 = new float[i5];
            pfVar2.c0 = new float[i5];
            pfVar2.d0 = new float[i5];
        }
        float[] fArr3 = pfVar2.G;
        float[] fArr4 = pfVar2.H;
        float[] fArr5 = pfVar2.I;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = iArr[i6];
            fArr3[i6] = ((i7 >> 16) & 255) * 0.003921569f;
            fArr4[i6] = ((i7 >> 8) & 255) * 0.003921569f;
            fArr5[i6] = (i7 & 255) * 0.003921569f;
        }
        float[] fArr6 = pfVar2.J;
        float[] fArr7 = pfVar2.K;
        float[] fArr8 = pfVar2.L;
        float[] fArr9 = pfVar2.v;
        float[] fArr10 = pfVar2.F;
        double[] dArr = pfVar2.e0;
        d(fArr3, fArr6, fArr10, dArr, i2, i3, i4);
        d(fArr4, fArr7, fArr10, dArr, i2, i3, i4);
        d(fArr5, fArr8, fArr10, dArr, i2, i3, i4);
        d(fArr, fArr9, fArr10, dArr, i2, i3, i4);
        float[] fArr11 = pfVar2.M;
        for (int i8 = 0; i8 < i5; i8++) {
            float f3 = fArr3[i8];
            fArr11[i8] = f3 * f3;
        }
        d(fArr11, pfVar2.N, fArr10, dArr, i2, i3, i4);
        for (int i9 = 0; i9 < i5; i9++) {
            fArr11[i9] = fArr3[i9] * fArr4[i9];
        }
        d(fArr11, pfVar2.O, fArr10, dArr, i2, i3, i4);
        for (int i10 = 0; i10 < i5; i10++) {
            fArr11[i10] = fArr3[i10] * fArr5[i10];
        }
        d(fArr11, pfVar2.P, fArr10, dArr, i2, i3, i4);
        for (int i11 = 0; i11 < i5; i11++) {
            float f4 = fArr4[i11];
            fArr11[i11] = f4 * f4;
        }
        d(fArr11, pfVar2.Q, fArr10, dArr, i2, i3, i4);
        for (int i12 = 0; i12 < i5; i12++) {
            fArr11[i12] = fArr4[i12] * fArr5[i12];
        }
        d(fArr11, pfVar2.R, fArr10, dArr, i2, i3, i4);
        for (int i13 = 0; i13 < i5; i13++) {
            float f5 = fArr5[i13];
            fArr11[i13] = f5 * f5;
        }
        d(fArr11, pfVar2.S, fArr10, dArr, i2, i3, i4);
        for (int i14 = 0; i14 < i5; i14++) {
            fArr11[i14] = fArr3[i14] * fArr[i14];
        }
        d(fArr11, pfVar2.T, fArr10, dArr, i2, i3, i4);
        for (int i15 = 0; i15 < i5; i15++) {
            fArr11[i15] = fArr4[i15] * fArr[i15];
        }
        d(fArr11, pfVar2.U, fArr10, dArr, i2, i3, i4);
        for (int i16 = 0; i16 < i5; i16++) {
            fArr11[i16] = fArr5[i16] * fArr[i16];
        }
        d(fArr11, pfVar2.V, fArr10, dArr, i2, i3, i4);
        float[] fArr12 = pfVar2.W;
        float[] fArr13 = pfVar2.X;
        float[] fArr14 = pfVar2.Y;
        float[] fArr15 = pfVar2.Z;
        int i17 = 0;
        while (i17 < i5) {
            float f6 = fArr6[i17];
            float f7 = fArr7[i17];
            float f8 = fArr8[i17];
            float f9 = fArr9[i17];
            float f10 = (pfVar2.N[i17] - (f6 * f6)) + f2;
            float f11 = pfVar2.O[i17] - (f6 * f7);
            float f12 = pfVar2.P[i17] - (f6 * f8);
            float[] fArr16 = fArr6;
            float f13 = (pfVar2.Q[i17] - (f7 * f7)) + f2;
            float[] fArr17 = fArr5;
            float f14 = pfVar2.R[i17] - (f7 * f8);
            float[] fArr18 = fArr4;
            float f15 = (pfVar2.S[i17] - (f8 * f8)) + f2;
            float[] fArr19 = fArr3;
            float f16 = pfVar2.T[i17] - (f6 * f9);
            int i18 = i5;
            float f17 = pfVar2.U[i17] - (f7 * f9);
            float[] fArr20 = fArr15;
            float f18 = pfVar2.V[i17] - (f8 * f9);
            float f19 = (f13 * f15) - (f14 * f14);
            float f20 = (f12 * f14) - (f11 * f15);
            float f21 = (f11 * f14) - (f12 * f13);
            float f22 = (f15 * f10) - (f12 * f12);
            float f23 = (f12 * f11) - (f14 * f10);
            float f24 = (f13 * f10) - (f11 * f11);
            float f25 = (f12 * f21) + (f11 * f20) + (f10 * f19);
            if (f25 > 1.0E-12f) {
                float f26 = 1.0f / f25;
                float fX = z1.x(f21, f18, (f20 * f17) + (f19 * f16), f26);
                float fX2 = z1.x(f23, f18, (f22 * f17) + (f20 * f16), f26);
                float fX3 = z1.x(f24, f18, (f23 * f17) + (f21 * f16), f26);
                fArr12[i17] = fX;
                fArr13[i17] = fX2;
                fArr14[i17] = fX3;
                fArr20[i17] = ((f9 - (fX * f6)) - (fX2 * f7)) - (fX3 * f8);
            } else {
                fArr14[i17] = 0.0f;
                fArr13[i17] = 0.0f;
                fArr12[i17] = 0.0f;
                fArr20[i17] = f9;
            }
            i17++;
            pfVar2 = pfVar;
            fArr6 = fArr16;
            fArr5 = fArr17;
            fArr4 = fArr18;
            fArr3 = fArr19;
            i5 = i18;
            fArr15 = fArr20;
        }
        int i19 = i5;
        float[] fArr21 = fArr3;
        float[] fArr22 = fArr4;
        float[] fArr23 = fArr5;
        d(fArr12, pfVar2.a0, fArr10, dArr, i2, i3, i4);
        d(fArr13, pfVar2.b0, fArr10, dArr, i2, i3, i4);
        d(fArr14, pfVar2.c0, fArr10, dArr, i2, i3, i4);
        d(fArr15, pfVar2.d0, fArr10, dArr, i2, i3, i4);
        for (int i20 = 0; i20 < i19; i20++) {
            fArr2[i20] = (pfVar2.c0[i20] * fArr23[i20]) + (pfVar2.b0[i20] * fArr22[i20]) + (pfVar2.a0[i20] * fArr21[i20]) + pfVar2.d0[i20];
        }
    }

    public static float l(float f2, float f3, float f4, float[] fArr, int i2) {
        float f5 = Float.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            float f6 = (f2 - fArr[i4]) * 1.0f;
            float f7 = (f3 - fArr[i4 + 1]) * 1.9f;
            float f8 = (f4 - fArr[i4 + 2]) * 1.9f;
            float f9 = (f8 * f8) + (f7 * f7) + (f6 * f6);
            if (f9 < f5) {
                f5 = f9;
            }
            i3++;
            i4 += 3;
        }
        return f5;
    }

    public static int m(float f2) {
        return (int) Math.round((Math.log(Math.max(1.4f, Math.min(16.0f, f2)) / 1.4f) / Math.log(11.428571701049805d)) * 100.0d);
    }

    public static float n(float f2, float f3, float f4) {
        float f5 = f((f4 - f2) / (f3 - f2));
        return z1.C(f5, 2.0f, 3.0f, f5 * f5);
    }

    public static byte[] o(float[] fArr, byte[] bArr) {
        if (bArr == null || bArr.length != fArr.length) {
            bArr = new byte[fArr.length];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((f(fArr[i2]) * 255.0f) + 0.5f);
        }
        return bArr;
    }

    public static float[] p(float[] fArr, int i2, int i3, int i4, int i5, int[] iArr, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = f(f2);
        int i6 = i4 * i5;
        pf pfVar = (pf) a.get();
        pfVar.a(i6, i4, i5);
        float[] fArr2 = pfVar.s;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            float f8 = 0.5f;
            if (i8 >= i5) {
                break;
            }
            float f9 = (((i8 + 0.5f) * i3) / i5) - 0.5f;
            int iFloor = (int) Math.floor(f9);
            float f10 = f9 - iFloor;
            int iMin = Math.min(i3 - 1, iFloor + 1);
            int iMax = Math.max(i7, iFloor) * i2;
            int i9 = iMin * i2;
            int i10 = i8 * i4;
            int i11 = i7;
            while (i11 < i4) {
                float f11 = (((i11 + f8) * i2) / i4) - 0.5f;
                int i12 = i6;
                int iFloor2 = (int) Math.floor(f11);
                float f12 = f11 - iFloor2;
                int iMin2 = Math.min(i2 - 1, iFloor2 + 1);
                int iMax2 = Math.max(0, iFloor2);
                float f13 = 1.0f - f12;
                fArr2[i10 + i11] = (((fArr[iMin2 + i9] * f12) + (fArr[iMax2 + i9] * f13)) * f10) + ((1.0f - f10) * ((fArr[iMax + iMin2] * f12) + (fArr[iMax + iMax2] * f13)));
                i11++;
                i7 = 0;
                i6 = i12;
                pfVar = pfVar;
                f8 = 0.5f;
            }
            i8++;
            pfVar = pfVar;
        }
        int i13 = i6;
        pf pfVar2 = pfVar;
        int i14 = i7;
        int iF = z1.f(Math.max(1.0f, i4 / Math.max(1, i2)), z ? (0.35f * f7) + 0.5f : (f7 * 0.45f) + 0.45f, 14, 4);
        if (z) {
            f3 = 0.001f * f7;
            f4 = 2.2E-4f;
        } else {
            f3 = 0.0015f * f7;
            f4 = 3.2E-4f;
        }
        float[] fArr3 = new float[i13];
        k(iArr, fArr2, fArr3, pfVar2, i4, i5, iF, f3 + f4);
        int iMax3 = Math.max(2, Math.min(4, iF / 3));
        if (z) {
            f5 = f7 * 4.5E-4f;
            f6 = 1.2E-4f;
        } else {
            f5 = f7 * 8.0E-4f;
            f6 = 2.0E-4f;
        }
        float f14 = f5 + f6;
        float[] fArr4 = pfVar2.E;
        if (fArr4 == null || fArr4.length < i13) {
            fArr4 = new float[i13];
        }
        float[] fArr5 = fArr4;
        k(iArr, fArr3, fArr5, pfVar2, i4, i5, iMax3, f14);
        float f15 = z ? 0.045f : 0.055f;
        for (int i15 = i14; i15 < i13; i15++) {
            float f16 = f(fArr5[i15]);
            if (f16 < f15) {
                fArr3[i15] = 0.0f;
            } else if (!z || f16 <= 0.88f) {
                fArr3[i15] = f16;
            } else {
                fArr3[i15] = Math.min(1.0f, ((f16 - 0.88f) * 0.45f) + f16);
            }
        }
        return fArr3;
    }
}
