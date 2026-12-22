package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.NativeEngine;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class fk0 {
    public static volatile boolean a = false;
    public static final int b;
    public static final ExecutorService c;
    public static final float[] d;
    public static final int[] e;
    public static final float[] f;
    public static volatile boolean g;
    public static volatile boolean h;
    public static volatile boolean i;
    public static volatile boolean j;
    public static final AtomicInteger k;
    public static volatile Context l;
    public static final AtomicInteger m;
    public static final AtomicInteger n;
    public static final AtomicReference o;

    static {
        int iMax = Runtime.getRuntime().maxMemory() > 268435456 ? Math.max(2, Math.min(4, Runtime.getRuntime().availableProcessors() - 2)) : 2;
        b = iMax;
        c = Executors.newFixedThreadPool(iMax, new rf(5));
        d = new float[256];
        e = new int[4096];
        f = new float[512];
        for (int i2 = 0; i2 < 256; i2++) {
            d[i2] = (float) Math.pow(((double) i2) / 255.0d, 2.2d);
        }
        int i3 = 0;
        while (true) {
            int[] iArr = e;
            if (i3 >= iArr.length) {
                break;
            }
            double d2 = ((double) i3) / 4095.0d;
            iArr[i3] = Math.min(255, Math.max(0, (int) Math.round((d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d)));
            i3++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr = f;
            if (i4 >= fArr.length) {
                g = false;
                h = false;
                i = false;
                j = true;
                k = new AtomicInteger(0);
                l = null;
                m = new AtomicInteger(0);
                n = new AtomicInteger(0);
                o = new AtomicReference(null);
                return;
            }
            fArr[i4] = z1.a(1.0f, (float) Math.exp((-(i4 * 0.25f)) / 30.0f), 30.0f, 225.0f);
            i4++;
        }
    }

    public static float A(float f2, float f3, float f4) {
        float fMax = Math.max(0.0f, Math.min(1.0f, (f2 - f3) / (f4 - f3)));
        return z1.C(fMax, 2.0f, 3.0f, fMax * fMax);
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0424  */
    /* JADX WARN: Code duplicated, block: B:186:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x040b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x042b A[SYNTHETIC] */
    public static Bitmap B(ArrayList arrayList, int i2, ng0 ng0Var) {
        Bitmap bitmapCreateBitmap;
        int i3;
        Bitmap bitmap;
        int iMax;
        int i4;
        int iMin;
        int iMax2;
        int i5;
        int iMin2;
        int i6;
        BitmapRegionDecoder bitmapRegionDecoder;
        int i7 = i2;
        int size = arrayList.size();
        if (size < 2) {
            return null;
        }
        BitmapRegionDecoder[] bitmapRegionDecoderArr = new BitmapRegionDecoder[size];
        if (ng0Var != null) {
            try {
                ng0Var.b(0.3f);
            } catch (Throwable unused) {
                i3 = 0;
                bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                size = size;
                bitmapCreateBitmap = null;
            }
        }
        if (i7 < 0 || i7 >= size) {
            i7 = size / 2;
        }
        int i8 = i7;
        for (int i9 = 0; i9 < size; i9++) {
            bitmapRegionDecoderArr[i9] = BitmapRegionDecoder.newInstance((byte[]) arrayList.get(i9), 0, ((byte[]) arrayList.get(i9)).length, false);
        }
        int width = bitmapRegionDecoderArr[0].getWidth();
        int height = bitmapRegionDecoderArr[0].getHeight();
        boolean z = Runtime.getRuntime().maxMemory() <= 268435456;
        int i10 = 1;
        while (true) {
            long j2 = i10;
            if ((((long) width) * ((long) height)) / (j2 * j2) <= (z ? 8500000L : 13000000L)) {
                break;
            }
            i10 *= 2;
        }
        int i11 = i10;
        ek0 ek0VarK = k(arrayList, i8, i10, width, height, false, true, null, 0, 0);
        if (ek0VarK == null) {
            for (int i12 = 0; i12 < size; i12++) {
                BitmapRegionDecoder bitmapRegionDecoder2 = bitmapRegionDecoderArr[i12];
                if (bitmapRegionDecoder2 != null) {
                    try {
                        bitmapRegionDecoder2.recycle();
                    } catch (Exception unused2) {
                    }
                }
            }
            return null;
        }
        float f2 = ek0VarK.n;
        int i13 = ek0VarK.d;
        int i14 = ek0VarK.c;
        int i15 = ek0VarK.a;
        int i16 = ek0VarK.b;
        float fMax = Math.max(0.64f, Math.min(1.0f, f2 >= 84.0f ? 1.0f : (float) (Math.log(0.3294117748737335d) / Math.log(f2 / 255.0f))));
        bitmapCreateBitmap = Bitmap.createBitmap(i15, i16, Bitmap.Config.ARGB_8888);
        int i17 = z ? 256 : 512;
        try {
            int[][] iArr = new int[size][];
            int[] iArr2 = new int[size];
            int[] iArr3 = new int[size];
            int i18 = (i17 + 2) * i15;
            int[] iArr4 = new int[size];
            int[] iArr5 = new int[i18];
            int[] iArr6 = new int[i18];
            int[] iArr7 = new int[i18];
            int[] iArr8 = new int[i15 * i17];
            int[] iArr9 = new int[256];
            int[] iArr10 = new int[size];
            float fMax2 = Math.max(0.0f, Math.min(1.0f, (1.0f - fMax) / 0.36f));
            int[] iArr11 = iArr2;
            int i19 = 0;
            while (i19 < 256) {
                float f3 = i19 / 255.0f;
                int[][] iArr12 = iArr;
                bitmap = bitmapCreateBitmap;
                try {
                    int i20 = i19;
                    int i21 = i13;
                    int i22 = i14;
                    float fPow = (((0.35f * fMax2) + 0.65f) * (((float) Math.pow(f3, fMax)) - f3) * Math.min(1.0f, f3 * 5.5f)) + f3;
                    if (fPow > 0.72f) {
                        float f4 = fPow - 0.72f;
                        fPow = ((0.28f * f4) / (f4 + 0.2464f)) + 0.72f;
                    }
                    try {
                        iArr9[i20] = Math.min(255, Math.max(0, Math.round(fPow * 255.0f)));
                        i19 = i20 + 1;
                        iArr = iArr12;
                        bitmapCreateBitmap = bitmap;
                        i13 = i21;
                        i14 = i22;
                    } catch (Throwable unused3) {
                        i3 = 0;
                        bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                        size = size;
                        bitmapCreateBitmap = bitmap;
                        if (bitmapCreateBitmap != null) {
                            try {
                                bitmapCreateBitmap.recycle();
                            } catch (Exception unused4) {
                            } catch (Throwable th) {
                                for (int i23 = i3; i23 < size; i23++) {
                                    BitmapRegionDecoder bitmapRegionDecoder3 = bitmapRegionDecoderArr[i23];
                                    if (bitmapRegionDecoder3 != null) {
                                        try {
                                            bitmapRegionDecoder3.recycle();
                                        } catch (Exception unused5) {
                                        }
                                    }
                                }
                                throw th;
                            }
                        }
                        for (i6 = i3; i6 < size; i6++) {
                            bitmapRegionDecoder = bitmapRegionDecoderArr[i6];
                            if (bitmapRegionDecoder != null) {
                                try {
                                    bitmapRegionDecoder.recycle();
                                } catch (Exception unused6) {
                                }
                            }
                        }
                        return null;
                    }
                } catch (Throwable unused7) {
                    bitmapCreateBitmap = bitmap;
                    i3 = 0;
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    while (i6 < size) {
                        bitmapRegionDecoder = bitmapRegionDecoderArr[i6];
                        if (bitmapRegionDecoder != null) {
                            bitmapRegionDecoder.recycle();
                        }
                    }
                    return null;
                }
            }
            int i24 = i13;
            int i25 = i14;
            bitmap = bitmapCreateBitmap;
            int[][] iArr13 = iArr;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = i11;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                int i26 = 0;
                while (i26 < i16) {
                    int iMin3 = Math.min(i17, i16 - i26);
                    int iMin4 = Math.min(1, i26);
                    int i27 = i26 - iMin4;
                    int iMin5 = iMin3 + iMin4 + Math.min(1, i16 - (i26 + iMin3));
                    int iMin6 = iMin5;
                    int i28 = 0;
                    while (i28 < size) {
                        int i29 = i8;
                        if (i28 == i29) {
                            iMax = 0;
                        } else {
                            try {
                                iMax = Math.max(0, Math.min(i25 - 1, ek0VarK.g[i28]));
                            } catch (Throwable unused8) {
                                i3 = 0;
                                bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                                size = size;
                                bitmapCreateBitmap = bitmap;
                                if (bitmapCreateBitmap != null) {
                                    bitmapCreateBitmap.recycle();
                                }
                                while (i6 < size) {
                                    bitmapRegionDecoder = bitmapRegionDecoderArr[i6];
                                    if (bitmapRegionDecoder != null) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                }
                                return null;
                            }
                        }
                        if (i28 == i29) {
                            i4 = i25;
                            iMin = Math.min(i4, i15);
                        } else {
                            i4 = i25;
                            iMin = Math.min(i4, Math.max(iMax + 1, ek0VarK.h[i28] + i15));
                        }
                        if (i28 == i29) {
                            iMax2 = i27;
                        } else {
                            try {
                                iMax2 = Math.max(0, Math.min(i24 - 1, ek0VarK.i[i28] + i27));
                            } catch (Throwable unused9) {
                                i3 = 0;
                                bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                                size = size;
                                bitmapCreateBitmap = bitmap;
                                if (bitmapCreateBitmap != null) {
                                    bitmapCreateBitmap.recycle();
                                }
                                while (i6 < size) {
                                    bitmapRegionDecoder = bitmapRegionDecoderArr[i6];
                                    if (bitmapRegionDecoder != null) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                }
                                return null;
                            }
                        }
                        if (i28 == i29) {
                            i5 = i24;
                            iMin2 = Math.min(i5, i27 + iMin5);
                        } else {
                            i5 = i24;
                            iMin2 = Math.min(i5, Math.max(iMax2 + 1, i27 + iMin5 + ek0VarK.j[i28]));
                        }
                        i24 = i5;
                        ek0 ek0Var = ek0VarK;
                        int i30 = i15;
                        int i31 = i27;
                        Bitmap bitmapDecodeRegion = bitmapRegionDecoderArr[i28].decodeRegion(new Rect(iMax * i11, iMax2 * i11, iMin * i11, iMin2 * i11), options);
                        if (bitmapDecodeRegion == null) {
                            bitmap.recycle();
                            for (int i32 = 0; i32 < size; i32++) {
                                BitmapRegionDecoder bitmapRegionDecoder4 = bitmapRegionDecoderArr[i32];
                                if (bitmapRegionDecoder4 != null) {
                                    try {
                                        bitmapRegionDecoder4.recycle();
                                    } catch (Exception unused10) {
                                    }
                                }
                            }
                            return null;
                        }
                        int width2 = bitmapDecodeRegion.getWidth();
                        int height2 = bitmapDecodeRegion.getHeight();
                        if (width2 > 0 && height2 > 0) {
                            int i33 = width2 * height2;
                            int[] iArr14 = iArr13[i28];
                            if (iArr14 == null || iArr14.length < i33) {
                                iArr13[i28] = new int[i33];
                            }
                            bitmapDecodeRegion.getPixels(iArr13[i28], 0, width2, 0, 0, width2, height2);
                            bitmapDecodeRegion.recycle();
                            iArr11[i28] = width2;
                            iArr10[i28] = height2;
                            iArr3[i28] = iMax;
                            iArr4[i28] = iMax2;
                            if (i28 == i29) {
                                iMin6 = Math.min(iMin6, height2);
                            }
                            i28++;
                            iArr9 = iArr9;
                            i8 = i29;
                            i27 = i31;
                            iMin5 = iMin5;
                            i26 = i26;
                            i17 = i17;
                            i16 = i16;
                            i25 = i4;
                            ek0VarK = ek0Var;
                            i15 = i30;
                        }
                        bitmapDecodeRegion.recycle();
                        bitmap.recycle();
                        for (int i34 = 0; i34 < size; i34++) {
                            BitmapRegionDecoder bitmapRegionDecoder5 = bitmapRegionDecoderArr[i34];
                            if (bitmapRegionDecoder5 != null) {
                                try {
                                    bitmapRegionDecoder5.recycle();
                                } catch (Exception unused11) {
                                }
                            }
                        }
                        return null;
                    }
                    final int i35 = i8;
                    final ek0 ek0Var2 = ek0VarK;
                    int[] iArr15 = iArr9;
                    int i36 = i17;
                    final int i37 = i16;
                    final int i38 = i15;
                    final int i39 = i27;
                    int i40 = i25;
                    int i41 = i26;
                    int iMin7 = Math.min(iMin3, iMin6 - iMin4);
                    if (iMin7 <= 0) {
                        break;
                    }
                    final int i42 = iArr11[i35];
                    int[] iArr16 = iArr6;
                    int[] iArr17 = iArr8;
                    final int[][] iArr18 = iArr13;
                    i3 = 0;
                    bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                    final int i43 = size;
                    final int[] iArr19 = iArr3;
                    final int[] iArr20 = iArr4;
                    final int[] iArr21 = iArr11;
                    final int[] iArr22 = iArr10;
                    final int[] iArr23 = iArr5;
                    final int[] iArr24 = iArr7;
                    try {
                        y(iMin6, new ck0() { // from class: pj0
                            /* JADX WARN: Code duplicated, block: B:54:0x0259  */
                            @Override // defpackage.ck0
                            public final void c(int i44, int i45) {
                                char c2;
                                int i46;
                                float f5;
                                float f6;
                                float f7;
                                float f8;
                                float f9;
                                float f10;
                                int i47;
                                int i48;
                                int[][] iArr25;
                                int i49;
                                float f11;
                                float f12;
                                pj0 pj0Var = this;
                                int i50 = i44;
                                while (i50 < i45) {
                                    float f13 = i39 + i50;
                                    float fMax3 = Math.max(0.0f, Math.min(2.0f, (((f13 + 0.5f) * 3.0f) / i37) - 0.5f));
                                    int iMin8 = Math.min(1, (int) fMax3);
                                    float f14 = fMax3 - iMin8;
                                    float f15 = 1.0f - f14;
                                    int i51 = iMin8 * 3;
                                    int i52 = i51 + 3;
                                    int i53 = i42;
                                    int i54 = i50 * i53;
                                    int i55 = i38;
                                    int i56 = i50 * i55;
                                    int i57 = 0;
                                    while (i57 < i55) {
                                        int[][] iArr26 = iArr18;
                                        int i58 = i35;
                                        int i59 = iArr26[i58][Math.min(i57, i53 - 1) + i54];
                                        int i60 = (i59 >> 16) & 255;
                                        int i61 = (i59 >> 8) & 255;
                                        int i62 = i59 & 255;
                                        int i63 = i53;
                                        int i64 = (((i62 * 29) + ((i61 * 150) + (i60 * 77))) >> 12) + 30;
                                        int i65 = i54;
                                        boolean z2 = i60 > 224 || i61 > 224 || i62 > 224;
                                        float f16 = i60;
                                        int i66 = i50;
                                        float f17 = i61;
                                        float f18 = i62;
                                        ek0 ek0Var3 = ek0Var2;
                                        int i67 = ek0Var3.k[i57];
                                        int i68 = i64;
                                        float f19 = ek0Var3.l[i57];
                                        float f20 = 1.0f - f19;
                                        float f21 = f20 * f15;
                                        float f22 = f19 * f15;
                                        float f23 = f20 * f14;
                                        float f24 = f19 * f14;
                                        int i69 = i51 + i67;
                                        int i70 = i69 + 1;
                                        int i71 = i67 + i52;
                                        int i72 = i71 + 1;
                                        float f25 = f17;
                                        float f26 = f14;
                                        int i73 = i51;
                                        float f27 = f18;
                                        float f28 = f15;
                                        int i74 = i52;
                                        float f29 = f16;
                                        int i75 = 0;
                                        float f30 = 0.0f;
                                        float f31 = 0.0f;
                                        float f32 = 0.0f;
                                        float f33 = 1.0f;
                                        float f34 = 0.0f;
                                        while (i75 < i43) {
                                            if (i75 == i58) {
                                                f5 = f17;
                                                f10 = f13;
                                                iArr25 = iArr26;
                                                i46 = i58;
                                                i48 = i57;
                                                f8 = f30;
                                                i47 = i71;
                                                f9 = f24;
                                                f6 = f16;
                                                i49 = i68;
                                                f7 = f32;
                                            } else {
                                                int[] iArr27 = ek0Var3.e[i75];
                                                i46 = i58;
                                                f5 = f17;
                                                float f35 = (iArr27[i72] * f24) + (iArr27[i71] * f23) + (iArr27[i70] * f22) + (iArr27[i69] * f21);
                                                int[] iArr28 = ek0Var3.f[i75];
                                                f6 = f16;
                                                float f36 = (iArr28[i72] * f24) + (iArr28[i71] * f23) + (iArr28[i70] * f22) + (iArr28[i69] * f21);
                                                float f37 = (i57 + f35) - iArr19[i75];
                                                float f38 = (f36 + f13) - iArr20[i75];
                                                f7 = f32;
                                                float f39 = f24;
                                                int iFloor = (int) Math.floor(f37);
                                                int i76 = i57;
                                                f8 = f30;
                                                int iFloor2 = (int) Math.floor(f38);
                                                float f40 = f37 - iFloor;
                                                float f41 = f38 - iFloor2;
                                                int i77 = iFloor + 1;
                                                f9 = f39;
                                                int i78 = iFloor2 + 1;
                                                f10 = f13;
                                                int i79 = iArr21[i75];
                                                i47 = i71;
                                                int i80 = i79 - 1;
                                                i48 = i76;
                                                int i81 = iArr22[i75] - 1;
                                                if (iFloor < 0) {
                                                    iFloor = 0;
                                                } else if (iFloor > i80) {
                                                    iFloor = i80;
                                                }
                                                if (i77 < 0) {
                                                    i77 = 0;
                                                } else if (i77 > i80) {
                                                    i77 = i80;
                                                }
                                                if (iFloor2 < 0) {
                                                    iFloor2 = 0;
                                                } else if (iFloor2 > i81) {
                                                    iFloor2 = i81;
                                                }
                                                if (i78 < 0) {
                                                    i78 = 0;
                                                } else if (i78 > i81) {
                                                    i78 = i81;
                                                }
                                                int i82 = iFloor2 * i79;
                                                int i83 = i78 * i79;
                                                int[] iArr29 = iArr26[i75];
                                                int i84 = iArr29[i82 + iFloor];
                                                int i85 = iArr29[i82 + i77];
                                                int i86 = iArr29[iFloor + i83];
                                                int i87 = iArr29[i83 + i77];
                                                float f42 = 1.0f - f40;
                                                float f43 = 1.0f - f41;
                                                float f44 = f42 * f43;
                                                float f45 = f43 * f40;
                                                float f46 = f42 * f41;
                                                float f47 = f40 * f41;
                                                iArr25 = iArr26;
                                                float f48 = (((i87 >> 16) & 255) * f47) + (((i86 >> 16) & 255) * f46) + (((i85 >> 16) & 255) * f45) + (((i84 >> 16) & 255) * f44);
                                                float f49 = (((i87 >> 8) & 255) * f47) + (((i86 >> 8) & 255) * f46) + (((i85 >> 8) & 255) * f45) + (((i84 >> 8) & 255) * f44);
                                                float f50 = ((i87 & 255) * f47) + ((i86 & 255) * f46) + ((i85 & 255) * f45) + ((i84 & 255) * f44);
                                                float[] fArr = ek0Var3.m;
                                                float f51 = fArr != null ? fArr[i75] : 1.0f;
                                                if (!z2 || f51 <= 1.25f) {
                                                    float fMin = Math.min(255.0f, f48 * f51);
                                                    float fMin2 = Math.min(255.0f, f49 * f51);
                                                    float fMin3 = Math.min(255.0f, f50 * f51);
                                                    float fAbs = Math.abs(fMin3 - f27) + Math.abs(fMin2 - f5) + Math.abs(fMin - f6);
                                                    i49 = i68;
                                                    float f52 = i49;
                                                    if (fAbs <= f52) {
                                                        f11 = 1.0f;
                                                        f12 = 0.0f;
                                                    } else {
                                                        if (fAbs >= f52 * 3.0f) {
                                                            f11 = 0.0f;
                                                            f12 = 0.0f;
                                                        } else {
                                                            f11 = 1.0f - ((fAbs - f52) / (f52 * 2.0f));
                                                            f12 = 0.0f;
                                                        }
                                                        if (f11 > f12) {
                                                            f29 = (fMin * f11) + f29;
                                                            f25 = (fMin2 * f11) + f25;
                                                            f27 = (fMin3 * f11) + f27;
                                                            f33 += f11;
                                                        }
                                                    }
                                                    if (f11 > f12) {
                                                        f29 = (fMin * f11) + f29;
                                                        f25 = (fMin2 * f11) + f25;
                                                        f27 = (fMin3 * f11) + f27;
                                                        f33 += f11;
                                                    }
                                                } else {
                                                    float fMin4 = Math.min(2.2f, f51);
                                                    f31 += f49 * fMin4;
                                                    f32 = (f50 * fMin4) + f7;
                                                    f34 += fMin4;
                                                    f8 = (f48 * fMin4) + f8;
                                                    i49 = i68;
                                                }
                                                i75++;
                                                pj0Var = this;
                                                i68 = i49;
                                                i58 = i46;
                                                f17 = f5;
                                                f16 = f6;
                                                f30 = f8;
                                                f24 = f9;
                                                f13 = f10;
                                                i71 = i47;
                                                i57 = i48;
                                                iArr26 = iArr25;
                                            }
                                            f32 = f7;
                                            i75++;
                                            pj0Var = this;
                                            i68 = i49;
                                            i58 = i46;
                                            f17 = f5;
                                            f16 = f6;
                                            f30 = f8;
                                            f24 = f9;
                                            f13 = f10;
                                            i71 = i47;
                                            i57 = i48;
                                            iArr26 = iArr25;
                                        }
                                        float f53 = f13;
                                        int i88 = i57;
                                        float f54 = f30;
                                        float f55 = f32;
                                        float f56 = 1.0f / f33;
                                        float fA = f29 * f56;
                                        float fA2 = f25 * f56;
                                        float fA3 = f27 * f56;
                                        if (f34 > 0.0f) {
                                            float fMin5 = Math.min(0.75f, (Math.max(i60, Math.max(i61, i62)) - 220.0f) / 35.0f);
                                            c2 = 0;
                                            float f57 = 1.0f / f34;
                                            float f58 = 1.0f - fMin5;
                                            fA = z1.A(f54, f57, fMin5, fA * f58);
                                            fA2 = z1.A(f31, f57, fMin5, fA2 * f58);
                                            fA3 = z1.A(f55, f57, fMin5, f58 * fA3);
                                        } else {
                                            c2 = 0;
                                        }
                                        int i89 = fk0.i(fA);
                                        int i90 = fk0.i(fA2);
                                        int i91 = fk0.i(fA3);
                                        int i92 = i56 + i88;
                                        iArr23[i92] = (-16777216) | (i89 << 16) | (i90 << 8) | i91;
                                        iArr24[i92] = ((i91 * 29) + ((i90 * 150) + (i89 * 77))) >> 8;
                                        pj0Var = this;
                                        i54 = i65;
                                        i53 = i63;
                                        i55 = i55;
                                        f14 = f26;
                                        i51 = i73;
                                        f15 = f28;
                                        i52 = i74;
                                        f13 = f53;
                                        i57 = i88 + 1;
                                        i50 = i66;
                                    }
                                    i50++;
                                }
                            }
                        });
                        if (i38 >= 3 && iMin6 >= 3) {
                            y(iMin6 - 2, new gj0(i38, 39, 26, 2, iArr7, iArr5));
                        }
                        int[] iArr25 = iArr3;
                        int[] iArr26 = iArr4;
                        int[] iArr27 = iArr5;
                        int[] iArr28 = iArr7;
                        int[] iArr29 = iArr11;
                        int[] iArr30 = iArr10;
                        int i44 = i24;
                        int i45 = i11;
                        BitmapFactory.Options options2 = options;
                        size = i43;
                        try {
                            h(iArr27, iArr28, iArr16, i38, iMin6, 155);
                            y(iMin7, new oj0(i38, iMin4 * i38, iArr27, iArr15, iArr17));
                            bitmap.setPixels(iArr17, 0, i38, 0, i41, i38, iMin7);
                            i26 = i41 + iMin7;
                            if (ng0Var != null) {
                                ng0Var.b(z1.B(i26, i37, 0.55f, 0.35f));
                            }
                            i16 = i37;
                            i15 = i38;
                            iArr9 = iArr15;
                            iArr11 = iArr29;
                            i24 = i44;
                            i25 = i40;
                            i17 = i36;
                            i11 = i45;
                            ek0VarK = ek0Var2;
                            i8 = i35;
                            iArr6 = iArr16;
                            iArr8 = iArr17;
                            iArr13 = iArr18;
                            iArr4 = iArr26;
                            iArr5 = iArr27;
                            iArr7 = iArr28;
                            iArr10 = iArr30;
                            bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                            options = options2;
                            size = size;
                            iArr3 = iArr25;
                        } catch (Throwable unused12) {
                        }
                    } catch (Throwable unused13) {
                        size = i43;
                    }
                    bitmapCreateBitmap = bitmap;
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    while (i6 < size) {
                        bitmapRegionDecoder = bitmapRegionDecoderArr[i6];
                        if (bitmapRegionDecoder != null) {
                            bitmapRegionDecoder.recycle();
                        }
                    }
                    return null;
                }
                BitmapRegionDecoder[] bitmapRegionDecoderArr2 = bitmapRegionDecoderArr;
                int i46 = size;
                for (int i47 = 0; i47 < i46; i47++) {
                    BitmapRegionDecoder bitmapRegionDecoder6 = bitmapRegionDecoderArr2[i47];
                    if (bitmapRegionDecoder6 != null) {
                        try {
                            bitmapRegionDecoder6.recycle();
                        } catch (Exception unused14) {
                        }
                    }
                }
                return bitmap;
            } catch (Throwable unused15) {
                bitmapRegionDecoderArr = bitmapRegionDecoderArr;
                size = size;
                i3 = 0;
            }
        } catch (Throwable unused16) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0327 A[PHI: r0 r8 r10
  0x0327: PHI (r0v10 float) = (r0v9 float), (r0v16 float), (r0v16 float), (r0v16 float) binds: [B:91:0x02bb, B:98:0x02ed, B:99:0x02ef, B:101:0x02f3] A[DONT_GENERATE, DONT_INLINE]
  0x0327: PHI (r8v10 float) = (r8v9 float), (r8v14 float), (r8v14 float), (r8v14 float) binds: [B:91:0x02bb, B:98:0x02ed, B:99:0x02ef, B:101:0x02f3] A[DONT_GENERATE, DONT_INLINE]
  0x0327: PHI (r10v10 float) = (r10v9 float), (r10v14 float), (r10v14 float), (r10v14 float) binds: [B:91:0x02bb, B:98:0x02ed, B:99:0x02ef, B:101:0x02f3] A[DONT_GENERATE, DONT_INLINE]] */
    public static int C(int i2, int i3, int i4, int i5, float f2, float f3, ak0 ak0Var, float f4, o20 o20Var, boolean z, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        float f5;
        int iMin = (i2 >> 16) & 255;
        int iMin2 = (i2 >> 8) & 255;
        int iMin3 = i2 & 255;
        int iMax = Math.max(iMin, Math.max(iMin2, iMin3));
        int iMin4 = Math.min(iMin, Math.min(iMin2, iMin3));
        if (iMax >= 242 && iMin4 < 236) {
            float f6 = iMax;
            float fA = A(f6, 242.0f, 255.0f) * 0.48f;
            float f7 = iMin;
            float f8 = iMin2;
            float f9 = iMin3;
            float f10 = 0.32f * fA;
            float f11 = (f6 * f10) + ((1.0f - f10) * ((0.114f * f9) + (0.587f * f8) + (0.299f * f7)));
            iMin = Math.min(255, Math.round(((f11 - f7) * fA) + f7));
            iMin2 = Math.min(255, Math.round(((f11 - f8) * fA) + f8));
            iMin3 = Math.min(255, Math.round(((f11 - f9) * fA) + f9));
        }
        float f12 = i3;
        float f13 = f12 * 0.003921569f;
        float f14 = (f2 * f13) + f3;
        if (f14 < 0.0f) {
            f14 = 0.0f;
        } else if (f14 > 1.0f) {
            f14 = 1.0f;
        }
        float fMin = (((ak0Var.d * ak0Var.c[i3]) + 1.0f) * (f13 - f14)) + ak0Var.a[Math.min(255, Math.max(0, (int) ((f14 * 255.0f) + 0.5f)))];
        float f15 = i4 - i5;
        float fAbs = Math.abs(f15);
        if (fAbs > 1.5f) {
            fMin += o20Var.j * 0.07f * (z ? 0.78f : 1.0f) * Math.max(-14.0f, Math.min(14.0f, f15)) * (1.0f - A(f12, 224.0f, 252.0f)) * A(f12, 14.0f, 44.0f) * A(fAbs, 1.5f, 6.0f) * 0.003921569f;
        }
        float f16 = i3 - i4;
        float fAbs2 = Math.abs(f16);
        float fA2 = A(fAbs2, 2.0f, 5.5f);
        if (f4 > 0.01f && fAbs2 > 2.0f) {
            float fA3 = (1.0f - A(f12, 220.0f, 252.0f)) * A(f12, 14.0f, 48.0f);
            float fA4 = fAbs2 - 2.0f;
            if (fAbs2 > 16.0f) {
                fA4 = z1.a(fAbs2, 16.0f, 0.35f, 14.0f);
            }
            fMin += Math.copySign(Math.min(11.5f, fA4 * f4), f16) * fA3 * 0.003921569f;
        }
        if (i3 < 72 && fA2 < 0.8f) {
            fMin = (Math.min(0.45f, o20Var.m * 0.14f) * (i4 - i3) * (1.0f - fA2) * (1.0f - A(f12, 18.0f, 72.0f)) * 0.003921569f) + fMin;
        }
        if (fMin < 0.0f) {
            fMin = 0.0f;
        } else if (fMin > 1.0f) {
            fMin = 1.0f;
        }
        float f17 = z ? 0.0f : o20Var.h;
        float f18 = z ? 1.0f : o20Var.g;
        float fMax = Math.max(0.0f, Math.min(1.0f, f17));
        float f19 = f13 > 0.004f ? fMin / f13 : 1.0f;
        if (f19 < 0.7f) {
            f19 = 0.7f;
        } else if (f19 > 1.85f) {
            f19 = 1.85f;
        }
        float fX = iMin * f19;
        float fX2 = iMin2 * f19;
        float fC = iMin3 * f19;
        float f20 = fMin * 255.0f;
        if (f19 > 1.0f) {
            float fMin2 = Math.min(0.28f, (f19 - 1.0f) * 0.35f);
            fX = z1.a(f20, fX, fMin2, fX);
            fX2 = z1.a(f20, fX2, fMin2, fX2);
            fC = z1.a(f20, fC, fMin2, fC);
        }
        float fMax2 = Math.max(fX, Math.max(fX2, fC));
        if (fMax2 > 255.0f && fMax2 > f20 + 0.5f) {
            float fMin3 = Math.min(1.0f, (fMax2 - 255.0f) / (fMax2 - f20));
            fX = z1.a(f20, fX, fMin3, fX);
            fX2 = z1.a(f20, fX2, fMin3, fX2);
            fC = z1.a(f20, fC, fMin3, fC);
        }
        if (fMin > 0.86f) {
            float fMin4 = Math.min(0.45f, (fMin - 0.86f) * 3.2f);
            fX = z1.a(f20, fX, fMin4, fX);
            fX2 = z1.a(f20, fX2, fMin4, fX2);
            fC = z1.a(f20, fC, fMin4, fC);
        }
        float fMax3 = Math.max(fX, Math.max(fX2, fC));
        float fMin5 = (((1.0f - (fMax3 > 1.0f ? (fMax3 - Math.min(fX, Math.min(fX2, fC))) / fMax3 : 0.0f)) * ((((fX > fX2 ? 1 : (fX == fX2 ? 0 : -1)) <= 0 || (fX2 > (0.9f * fC) ? 1 : (fX2 == (0.9f * fC) ? 0 : -1)) < 0) ? 0.0f : 1.0f) > 0.0f ? 0.03f : 0.06f) * f17) + 1.0f) * f18;
        if (Math.abs(fMin5 - 1.0f) > 0.002f) {
            fX = z1.a(fX, f20, fMin5, f20);
            fX2 = z1.a(fX2, f20, fMin5, f20);
            fC = z1.a(fC, f20, fMin5, f20);
        }
        if (fMax > 0.01f) {
            float f21 = (1.0f - fMin) * 4.0f * fMin * fMax;
            fX += 1.4f * f21;
            fX2 += f21 * 0.5f;
            fC -= f21 * 1.0f;
        }
        if (o20Var.b()) {
            if (Math.abs(o20Var.n) > 0.002f || Math.abs(o20Var.o) > 0.002f) {
                float f22 = o20Var.n;
                fX = z1.x(f22, 0.65f, 1.0f, fX);
                fX2 = z1.x(o20Var.o, 0.45f, 1.0f, fX2);
                fC = z1.C(f22, 0.7f, 1.0f, fC);
            }
            float f23 = o20Var.p;
            if (f23 <= 0.005f || i8 <= 1 || i9 <= 1) {
                i10 = i6;
                i11 = i7;
            } else {
                i10 = i6;
                float f24 = ((i10 / (i8 - 1)) - 0.5f) * 1.42f;
                i11 = i7;
                float f25 = ((i11 / (i9 - 1)) - 0.5f) * 1.42f;
                float fMin6 = 1.0f - Math.min(0.55f, Math.max(0.0f, ((((f25 * f25) + (f24 * f24)) - 0.14f) * f23) * 1.35f));
                fX *= fMin6;
                fX2 *= fMin6;
                fC *= fMin6;
            }
        } else {
            i10 = i6;
            i11 = i7;
        }
        int i12 = (i10 & 1) | ((i11 & 1) << 1);
        if (i12 == 0) {
            f5 = -0.375f;
        } else if (i12 == 1) {
            f5 = 0.125f;
        } else {
            f5 = i12 == 2 ? 0.375f : -0.125f;
        }
        return i(fC + f5) | (-16777216) | (i(fX + f5) << 16) | (i(fX2 + f5) << 8);
    }

    public static void a(Bitmap bitmap, int i2) {
        if (bitmap != null) {
            if (i2 == 1 || i2 == 2) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width <= 0 || height <= 0) {
                    return;
                }
                float f2 = i2 == 2 ? 1.095f : 0.965f;
                float f3 = i2 == 2 ? 1.015f : 1.005f;
                float f4 = i2 == 2 ? 0.855f : 1.055f;
                int[] iArr = new int[256];
                int[] iArr2 = new int[256];
                int[] iArr3 = new int[256];
                for (int i3 = 0; i3 < 256; i3++) {
                    float f5 = i3 / 255.0f;
                    float f6 = 1.0f - ((0.35f * f5) * f5);
                    iArr[i3] = i((((f2 - 1.0f) * f6) + 1.0f) * f5 * 255.0f);
                    iArr2[i3] = i((((f3 - 1.0f) * f6) + 1.0f) * f5 * 255.0f);
                    iArr3[i3] = i((((f4 - 1.0f) * f6) + 1.0f) * f5 * 255.0f);
                }
                int iMin = Math.min(height, 128);
                int[] iArr4 = new int[width * iMin];
                int i4 = 0;
                while (i4 < height) {
                    int iMin2 = Math.min(iMin, height - i4);
                    bitmap.getPixels(iArr4, 0, width, 0, i4, width, iMin2);
                    int i5 = i4;
                    int[] iArr5 = iArr4;
                    y(iMin2, new mj0(width, iArr4, iArr, iArr2, iArr3, 0));
                    bitmap.setPixels(iArr5, 0, width, 0, i5, width, iMin2);
                    i4 = i5 + iMin;
                    iArr4 = iArr5;
                }
            }
        }
    }

    public static void b(Bitmap bitmap, final boolean z) {
        final bk0 bk0Var;
        final int[] iArr;
        final ak0 ak0Var;
        final int[] iArr2;
        final int i2;
        final int i3;
        int i4;
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 4 || height <= 4) {
            return;
        }
        final o20 o20VarI = rs.i(p20.a);
        int i5 = 0;
        boolean z2 = a || Runtime.getRuntime().maxMemory() <= 268435456;
        int iMax = Math.max(112, Math.min(z2 ? 320 : 896, (z2 ? 680000 : 2300000) / Math.max(1, width)));
        int iMax2 = Math.max(4, Math.min(z2 ? 7 : 10, Math.min(width, height) / 200));
        int i6 = iMax2 * 4;
        int iMin = Math.min(height, (iMax2 * 8) + iMax);
        ak0 ak0Var2 = new ak0(false, z ? 0.78f : 1.0f, o20VarI);
        final float f2 = (z ? 0.24f : 0.34f) * o20VarI.f;
        int i7 = width * iMin;
        int[] iArr3 = new int[i7];
        int[] iArr4 = new int[i7];
        int[] iArr5 = new int[i7];
        int[] iArr6 = new int[i7];
        int[] iArr7 = new int[i7];
        int i8 = ((width + 1) >> 1) * ((iMin + 1) >> 1);
        int[] iArr8 = new int[i8];
        int[] iArr9 = iArr6;
        int[] iArr10 = new int[i8];
        int[] iArr11 = new int[i8];
        int[] iArr12 = iArr10;
        bk0 bk0Var2 = new bk0(width, iMin);
        int[] iArr13 = new int[width * iMax];
        while (i5 < height) {
            final int[] iArr14 = iArr13;
            int iMin2 = Math.min(iMax, height - i5);
            final int iMin3 = Math.min(i6, i5);
            int[] iArr15 = iArr11;
            int iMin4 = iMin2 + iMin3 + Math.min(i6, height - (i5 + iMin2));
            final int i9 = i5;
            final int[] iArr16 = iArr7;
            final bk0 bk0Var3 = bk0Var2;
            final int[] iArr17 = iArr9;
            int[] iArr18 = iArr12;
            int[] iArr19 = iArr5;
            final int[] iArr20 = iArr4;
            int i10 = iMax;
            final int[] iArr21 = iArr3;
            bitmap.getPixels(iArr3, 0, width, 0, i5 - iMin3, width, iMin4);
            y(iMin4, new xj0(width, 0, iArr21, iArr20));
            if (width >= 3 && iMin4 >= 3) {
                y(iMin4 - 2, new gj0(width, 45, 30, 2, iArr20, iArr21));
            }
            if (!z2 || o20VarI.m > 1.05f) {
                h(iArr21, iArr20, iArr19, width, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0151: INVOKE 
                      (r11v2 'iArr21' int[])
                      (r35v0 'iArr20' int[])
                      (r28v1 'iArr19' int[])
                      (r15v1 'width' int)
                      (r6v3 ?? I:int)
                      (wrap int:0x0146: INVOKE (wrap float:0x0140: IGET (r13v1 'o20VarI' o20) A[WRAPPED] o20.m float), (66.0f float), (135 int), (24 int) STATIC call: z1.f(float, float, int, int):int A[MD:(float, float, int, int):int (m), WRAPPED])
                     STATIC call: fk0.h(int[], int[], int[], int, int, int):void A[MD:(int[], int[], int[], int, int, int):void (m)] in method: fk0.b(android.graphics.Bitmap, boolean):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v3 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 635
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fk0.b(android.graphics.Bitmap, boolean):void");
            }

            public static Bitmap c(Bitmap bitmap, int i2) {
                if (bitmap == null || i2 <= 0) {
                    return bitmap;
                }
                final int width = bitmap.getWidth();
                final int height = bitmap.getHeight();
                if (width < 64 || height < 64) {
                    return bitmap;
                }
                final float fMax = Math.max(0.02f, Math.min(0.22f, i2 * 0.0085f));
                int i3 = width * height;
                final int[] iArr = new int[i3];
                final int[] iArr2 = new int[i3];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                final float f2 = (width - 1) * 0.5f;
                final float f3 = (height - 1) * 0.5f;
                final float fHypot = 1.0f / ((float) Math.hypot(f2, f3));
                final float f4 = 1.0f / ((0.98f * fMax) + 1.0f);
                if (NativeEngine.AVAILABLE) {
                    y(height, new qj0(iArr, iArr2, width, height, fMax));
                } else {
                    y(height, new ck0() { // from class: wj0
                        @Override // defpackage.ck0
                        public final void c(int i4, int i5) {
                            float f5;
                            for (int i6 = i4; i6 < i5; i6++) {
                                float f6 = f3;
                                float f7 = i6 - f6;
                                float f8 = fHypot;
                                float f9 = f7 * f8;
                                float f10 = f9 * f9;
                                int i7 = width;
                                int i8 = i6 * i7;
                                int i9 = 0;
                                while (i9 < i7) {
                                    float f11 = f2;
                                    float f12 = i9 - f11;
                                    float f13 = f12 * f8;
                                    float f14 = ((((f13 * f13) + f10) * fMax) + 1.0f) * f4;
                                    float f15 = (f12 * f14) + f11;
                                    float f16 = (f14 * f7) + f6;
                                    int i10 = (int) f15;
                                    int i11 = (int) f16;
                                    if (i10 < 0) {
                                        i10 = 0;
                                    } else if (i10 >= i7 - 1) {
                                        i10 = i7 - 2;
                                    }
                                    if (i11 < 0) {
                                        i11 = 0;
                                    } else {
                                        int i12 = height;
                                        if (i11 >= i12 - 1) {
                                            i11 = i12 - 2;
                                        }
                                    }
                                    float f17 = f15 - i10;
                                    float f18 = 0.0f;
                                    if (f17 < 0.0f) {
                                        f17 = 0.0f;
                                        f5 = 1.0f;
                                    } else {
                                        f5 = 1.0f;
                                        if (f17 > 1.0f) {
                                            f17 = 1.0f;
                                        }
                                    }
                                    float f19 = f16 - i11;
                                    if (f19 >= 0.0f) {
                                        f18 = f19 > f5 ? 1.0f : f19;
                                    }
                                    int i13 = (i11 * i7) + i10;
                                    int[] iArr3 = iArr;
                                    int i14 = iArr3[i13];
                                    int i15 = iArr3[i13 + 1];
                                    int i16 = i13 + i7;
                                    int i17 = iArr3[i16];
                                    int i18 = iArr3[i16 + 1];
                                    float f20 = 1.0f - f17;
                                    float f21 = 1.0f - f18;
                                    float f22 = f20 * f21;
                                    float f23 = f21 * f17;
                                    float f24 = f20 * f18;
                                    float f25 = f17 * f18;
                                    float f26 = f7;
                                    float f27 = f6;
                                    iArr2[i8 + i9] = ((int) (((i18 & 255) * f25) + ((i17 & 255) * f24) + ((i15 & 255) * f23) + ((i14 & 255) * f22) + 0.5f)) | (((int) (((((i18 >> 16) & 255) * f25) + ((((i17 >> 16) & 255) * f24) + ((((i15 >> 16) & 255) * f23) + (((i14 >> 16) & 255) * f22)))) + 0.5f)) << 16) | (-16777216) | (((int) (((((i18 >> 8) & 255) * f25) + ((((i17 >> 8) & 255) * f24) + ((((i15 >> 8) & 255) * f23) + (((i14 >> 8) & 255) * f22)))) + 0.5f)) << 8);
                                    i9++;
                                    f7 = f26;
                                    f6 = f27;
                                }
                            }
                        }
                    });
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
                return bitmapCreateBitmap;
            }

            public static void d(Bitmap bitmap, float f2) {
                float fC;
                if (bitmap == null || bitmap.isRecycled() || !yh.u()) {
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width < 64 || height < 64) {
                    return;
                }
                int iMax = Math.max(16, (width + 3) >> 2);
                int iMax2 = Math.max(16, (height + 3) >> 2);
                int i2 = iMax * iMax2;
                float[] fArr = new float[i2];
                int[] iArr = new int[width];
                int i3 = 0;
                int i4 = 0;
                float f3 = 0.0f;
                while (i4 < iMax2) {
                    int i5 = i4;
                    int i6 = height;
                    bitmap.getPixels(iArr, 0, width, 0, Math.min(height - 1, i4 << 2), width, 1);
                    int i7 = i5 * iMax;
                    for (int i8 = i3; i8 < iMax; i8++) {
                        int i9 = iArr[Math.min(width - 1, i8 << 2)];
                        int i10 = (i9 >> 16) & 255;
                        int i11 = (i9 >> 8) & 255;
                        int i12 = i9 & 255;
                        float fMax = (Math.max(i10, Math.max(i11, i12)) * 0.003921569f * 0.35f) + (z1.x(i12, 0.0722f, (i11 * 0.7152f) + (i10 * 0.2126f), 0.003921569f) * 0.65f);
                        if (fMax > 0.66f) {
                            float fMin = Math.min(1.0f, (fMax - 0.66f) / 0.34f);
                            fC = z1.C(fMin, 2.0f, 3.0f, fMin * fMin);
                        } else {
                            fC = 0.0f;
                        }
                        fArr[i7 + i8] = fC;
                        if (fC > f3) {
                            f3 = fC;
                        }
                    }
                    i4 = i5 + 1;
                    height = i6;
                    i3 = 0;
                }
                if (f3 < 0.12f) {
                    return;
                }
                float[] fArrC = qf.c(qf.c(fArr, iMax, iMax2), iMax, iMax2);
                byte[] bArr = new byte[i2];
                for (int i13 = 0; i13 < i2; i13++) {
                    bArr[i13] = (byte) z1.f(fArrC[i13], 255.0f, 255, 0);
                }
                yh.b(bitmap, bArr, iMax, iMax2, f2);
            }

            public static void e(float[] fArr, final float[] fArr2, final float[] fArr3, final int i2, final int i3, int i4) {
                if (i4 <= 0 || i2 <= 2 || i3 <= 2) {
                    System.arraycopy(fArr, 0, fArr3, 0, i2 * i3);
                    return;
                }
                int iMin = Math.min(i4, i2 - 1);
                final int iMin2 = Math.min(i4, i3 - 1);
                final float f2 = 1.0f / ((iMin2 * 2) + 1);
                y(i3, new qj0(i2, fArr, iMin, fArr2, 1.0f / ((iMin * 2) + 1)));
                y(i2, new ck0() { // from class: rj0
                    @Override // defpackage.ck0
                    public final void c(int i5, int i6) {
                        int i7;
                        while (i5 < i6) {
                            float[] fArr4 = fArr2;
                            float f3 = fArr4[i5];
                            int i8 = iMin2;
                            float f4 = f3 * (i8 + 1);
                            int i9 = 1;
                            while (true) {
                                i7 = i2;
                                if (i9 > i8) {
                                    break;
                                }
                                f4 += fArr4[(i7 * i9) + i5];
                                i9++;
                            }
                            int i10 = 0;
                            while (true) {
                                int i11 = i3;
                                if (i10 < i11) {
                                    fArr3[(i10 * i7) + i5] = f2 * f4;
                                    f4 += fArr4[(Math.min(i11 - 1, (i10 + i8) + 1) * i7) + i5] - fArr4[(Math.max(0, i10 - i8) * i7) + i5];
                                    i10++;
                                }
                            }
                            i5++;
                        }
                    }
                });
            }

            public static void f(int[] iArr, final int[] iArr2, final int[] iArr3, final int i2, final int i3, int i4) {
                if (i4 <= 0 || i2 <= 2 || i3 <= 2) {
                    System.arraycopy(iArr, 0, iArr3, 0, i2 * i3);
                    return;
                }
                if (NativeEngine.AVAILABLE) {
                    NativeEngine.boxBlurLuma(iArr, iArr2, iArr3, i2, i3, i4);
                    return;
                }
                int iMin = Math.min(i4, i2 - 1);
                final int iMin2 = Math.min(i4, i3 - 1);
                final int i5 = (iMin2 * 2) + 1;
                y(i3, new gj0(i2, iMin, (iMin * 2) + 1, 0, iArr, iArr2));
                y(i2, new ck0() { // from class: hj0
                    @Override // defpackage.ck0
                    public final void c(int i6, int i7) {
                        int i8;
                        while (i6 < i7) {
                            int[] iArr4 = iArr2;
                            int i9 = iArr4[i6];
                            int i10 = iMin2;
                            int i11 = (i10 + 1) * i9;
                            int i12 = 1;
                            while (true) {
                                i8 = i2;
                                if (i12 > i10) {
                                    break;
                                }
                                i11 += iArr4[(i8 * i12) + i6];
                                i12++;
                            }
                            int i13 = 0;
                            while (true) {
                                int i14 = i3;
                                if (i13 < i14) {
                                    iArr3[(i13 * i8) + i6] = i11 / i5;
                                    i11 += iArr4[(Math.min(i14 - 1, (i13 + i10) + 1) * i8) + i6] - iArr4[(Math.max(0, i13 - i10) * i8) + i6];
                                    i13++;
                                }
                            }
                            i6++;
                        }
                    }
                });
            }

            public static void g(int[] iArr, int[] iArr2, int[] iArr3, final int[] iArr4, final int[] iArr5, final int i2, int i3) {
                if (NativeEngine.AVAILABLE && i2 >= 16 && i3 >= 16) {
                    NativeEngine.boxBlurLumaHalfRes(iArr, iArr2, iArr3, iArr4, iArr5, i2, i3, 4);
                    return;
                }
                if (i2 < 16 || i3 < 16) {
                    int i4 = i2 * i3;
                    if (iArr3.length < i4) {
                        iArr3 = new int[i4];
                    }
                    f(iArr, iArr3, iArr5, i2, i3, 4);
                    return;
                }
                final int i5 = (i2 + 1) >> 1;
                int i6 = (i3 + 1) >> 1;
                y(i6, new gj0(i3, i2, i5, iArr2, iArr, 1));
                f(iArr2, iArr3, iArr4, i5, i6, Math.max(1, 2));
                y(i3, new ck0() { // from class: ij0
                    @Override // defpackage.ck0
                    public final void c(int i7, int i8) {
                        while (i7 < i8) {
                            int i9 = (i7 >> 1) * i5;
                            int i10 = i2;
                            int i11 = i7 * i10;
                            for (int i12 = 0; i12 < i10; i12++) {
                                int i13 = iArr4[(i12 >> 1) + i9];
                                iArr5[i11 + i12] = i13;
                            }
                            i7++;
                        }
                    }
                });
            }

            public static void h(int[] iArr, int[] iArr2, int[] iArr3, int i2, int i3, int i4) {
                if (i3 < 3 || i2 < 3) {
                    return;
                }
                if (NativeEngine.AVAILABLE) {
                    NativeEngine.chromaDenoiseStrip(iArr, iArr2, iArr3, i2, i3, i4);
                    return;
                }
                int i5 = i2 * i3;
                int i6 = 0;
                for (int i7 = 0; i7 < i5 && (iArr2[i7] >= i4 || (i6 = i6 + 1) < 24); i7 += 13) {
                }
                if (i6 < 24) {
                    return;
                }
                System.arraycopy(iArr, 0, iArr3, 0, i5);
                y(i3 - 2, new oj0(i2, iArr2, i4, iArr3, iArr));
            }

            public static int i(float f2) {
                if (f2 <= 0.0f) {
                    return 0;
                }
                if (f2 >= 254.5f) {
                    return 255;
                }
                return (int) (f2 + 0.5f);
            }

            public static void j(int[] iArr, bk0 bk0Var, int i2, int i3, int i4) {
                if (NativeEngine.AVAILABLE) {
                    NativeEngine.computeGuidedFilterAB(iArr, i2, i3, i4, 1.21E-4f, bk0Var.b, bk0Var.c, bk0Var.f, bk0Var.d, bk0Var.e, bk0Var.g, bk0Var.h, bk0Var.i, bk0Var.j);
                    return;
                }
                int iMax = Math.max(1, (i2 + 3) >> 2);
                int iMax2 = Math.max(1, (i3 + 3) >> 2);
                int iMin = Math.min(i4, Math.min(iMax - 1, iMax2 - 1));
                y(iMax2, new gj0(i3, i2, iMax, iArr, bk0Var, 3));
                e(bk0Var.b, bk0Var.f, bk0Var.d, iMax, iMax2, iMin);
                e(bk0Var.c, bk0Var.f, bk0Var.e, iMax, iMax2, iMin);
                y(iMax * iMax2, new w00(bk0Var));
                e(bk0Var.g, bk0Var.f, bk0Var.i, iMax, iMax2, iMin);
                e(bk0Var.h, bk0Var.f, bk0Var.j, iMax, iMax2, iMin);
            }

            public static ek0 k(final ArrayList arrayList, final int i2, final int i3, int i4, int i5, final boolean z, boolean z2, final int[][] iArr, final int i6, final int i7) {
                int i8;
                final boolean[] zArr;
                final int[] iArr2;
                final int[] iArr3;
                final float[] fArr;
                final int[][] iArr4;
                final int i9;
                final int i10;
                int i11;
                float fMax;
                int size = arrayList.size();
                int i12 = i4 / i3;
                int iMax = Math.max(1, i12);
                int i13 = i5 / i3;
                int iMax2 = Math.max(1, i13);
                boolean z3 = iArr != null && i6 > 0 && i7 > 0;
                final int iMax3 = z3 ? Math.max(1, i6 / 384) : 1;
                if (z3) {
                    i8 = iMax3 * i3;
                } else {
                    i8 = 1;
                    while (i4 / i8 > 384) {
                        i8 *= 2;
                    }
                }
                final int i14 = i8;
                final int[][] iArr5 = new int[size][];
                final float[] fArr2 = new float[size];
                int[] iArr6 = new int[1];
                int[] iArr7 = new int[1];
                final boolean[] zArr2 = new boolean[1];
                if (z3) {
                    final int i15 = ((i6 + iMax3) - 1) / iMax3;
                    final int i16 = ((i7 + iMax3) - 1) / iMax3;
                    iArr6[0] = i15;
                    iArr7[0] = i16;
                    zArr = zArr2;
                    iArr2 = iArr7;
                    iArr3 = iArr6;
                    fArr = fArr2;
                    iArr4 = iArr5;
                    y(size, new ck0() { // from class: sj0
                        @Override // defpackage.ck0
                        public final void c(int i17, int i18) {
                            for (int i19 = i17; i19 < i18; i19++) {
                                int[] iArr8 = iArr[i19];
                                if (iArr8 != null) {
                                    int length = iArr8.length;
                                    int i20 = i6;
                                    int i21 = i7;
                                    if (length >= i20 * i21) {
                                        int i22 = i15;
                                        int i23 = i16;
                                        int[] iArr9 = new int[i22 * i23];
                                        long j2 = 0;
                                        int i24 = 0;
                                        for (int i25 = 0; i25 < i23; i25++) {
                                            int i26 = iMax3;
                                            int iMin = Math.min(i21 - 1, i25 * i26) * i20;
                                            int i27 = i25 * i22;
                                            int i28 = 0;
                                            while (i28 < i22) {
                                                int i29 = i22;
                                                int i30 = i20;
                                                int i31 = iArr8[Math.min(i20 - 1, i28 * i26) + iMin];
                                                int[] iArr10 = iArr8;
                                                int i32 = (((i31 & 255) * 29) + ((((i31 >> 8) & 255) * 150) + (((i31 >> 16) & 255) * 77))) >> 8;
                                                iArr9[i27 + i28] = i32;
                                                if (i32 >= 8 && i32 <= 242) {
                                                    j2 += (long) i32;
                                                    i24++;
                                                }
                                                i28++;
                                                i22 = i29;
                                                i20 = i30;
                                                iArr8 = iArr10;
                                            }
                                        }
                                        iArr5[i19] = iArr9;
                                        fArr[i19] = i24 > 32 ? Math.max(8.0f, j2 / i24) : 64.0f;
                                    }
                                }
                                zArr2[0] = true;
                                return;
                            }
                        }
                    });
                } else {
                    zArr = zArr2;
                    iArr2 = iArr7;
                    iArr3 = iArr6;
                    fArr = fArr2;
                    iArr4 = iArr5;
                    y(size, new ck0() { // from class: tj0
                        @Override // defpackage.ck0
                        public final void c(int i17, int i18) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = i14;
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            while (i17 < i18) {
                                boolean[] zArr3 = zArr;
                                if (zArr3[0]) {
                                    return;
                                }
                                byte[] bArr = (byte[]) arrayList.get(i17);
                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                                if (bitmapDecodeByteArray == null) {
                                    zArr3[0] = true;
                                    return;
                                }
                                int width = bitmapDecodeByteArray.getWidth();
                                int height = bitmapDecodeByteArray.getHeight();
                                if (i17 == i2) {
                                    iArr3[0] = width;
                                    iArr2[0] = height;
                                }
                                int i19 = width * height;
                                int[] iArr8 = new int[i19];
                                bitmapDecodeByteArray.getPixels(iArr8, 0, width, 0, 0, width, height);
                                bitmapDecodeByteArray.recycle();
                                int[] iArr9 = new int[i19];
                                long j2 = 0;
                                int i20 = 0;
                                for (int i21 = 0; i21 < i19; i21++) {
                                    int i22 = iArr8[i21];
                                    int i23 = (((i22 & 255) * 29) + ((((i22 >> 8) & 255) * 150) + (((i22 >> 16) & 255) * 77))) >> 8;
                                    iArr9[i21] = i23;
                                    if (i23 >= 8 && i23 <= 242) {
                                        j2 += (long) i23;
                                        i20++;
                                    }
                                }
                                iArr4[i17] = iArr9;
                                fArr2[i17] = i20 > 32 ? Math.max(8.0f, j2 / i20) : 64.0f;
                                i17++;
                            }
                        }
                    });
                }
                if (zArr[0] || (i9 = iArr3[0]) <= 0 || (i10 = iArr2[0]) <= 0) {
                    return null;
                }
                for (int i17 = 0; i17 < size; i17++) {
                    int[] iArr8 = iArr4[i17];
                    if (iArr8 == null || iArr8.length != i9 * i10) {
                        return null;
                    }
                }
                float[] fArr3 = new float[size];
                final float[] fArr4 = new float[size];
                float f2 = 8.0f;
                float fMax2 = Math.max(8.0f, fArr[i2]);
                int i18 = 0;
                while (i18 < size) {
                    float fMax3 = z ? Math.max(0.35f, Math.min(3.5f, fMax2 / Math.max(f2, fArr[i18]))) : 1.0f;
                    fArr3[i18] = fMax3;
                    fArr4[i18] = z ? (float) Math.pow(fMax3, 2.2d) : 1.0f;
                    if (z && Math.abs(fMax3 - 1.0f) > 0.04f) {
                        int[] iArr9 = iArr4[i18];
                        for (int i19 = 0; i19 < iArr9.length; i19++) {
                            iArr9[i19] = Math.min(255, (int) ((iArr9[i19] * fMax3) + 0.5f));
                        }
                    }
                    i18++;
                    i13 = i13;
                    fArr3 = fArr3;
                    f2 = 8.0f;
                }
                final float[] fArr5 = fArr3;
                int i20 = i13;
                final int i21 = i9 > 320 ? 6 : 5;
                Class cls = Integer.TYPE;
                final int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) cls, size, 9);
                final int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) cls, size, 9);
                final int[] iArr12 = iArr4[i2];
                final int[][] iArr13 = iArr4;
                y(size, new ck0() { // from class: uj0
                    @Override // defpackage.ck0
                    public final void c(int i22, int i23) {
                        int i24;
                        int i25;
                        int[] iArr14;
                        int[] iArr15;
                        int[] iArr16;
                        int i26;
                        int i27;
                        int i28;
                        int i29;
                        int i30;
                        int i31;
                        int i32;
                        int i33;
                        int i34;
                        int i35;
                        int[] iArr17;
                        int[] iArr18;
                        int i36;
                        int i37;
                        for (int i38 = i22; i38 < i23; i38++) {
                            if (i38 != i2) {
                                int[] iArr19 = iArr13[i38];
                                int i39 = i21;
                                int i40 = -i39;
                                int i41 = i40;
                                int i42 = 0;
                                int i43 = 0;
                                long j2 = Long.MAX_VALUE;
                                while (true) {
                                    i24 = i10;
                                    i25 = i9;
                                    iArr14 = iArr12;
                                    if (i41 > i39) {
                                        break;
                                    }
                                    int i44 = i40;
                                    while (i44 <= i39) {
                                        int i45 = i39 + 1;
                                        long jAbs = 0;
                                        int i46 = i45;
                                        while (i46 < (i24 - i39) - 1) {
                                            int i47 = i46 * i25;
                                            int i48 = ((i46 + i41) * i25) + i44;
                                            int i49 = i40;
                                            int i50 = i45;
                                            while (true) {
                                                i37 = i42;
                                                if (i50 < (i25 - i39) - 1) {
                                                    jAbs += (long) Math.abs(iArr14[i47 + i50] - iArr19[i48 + i50]);
                                                    i50 += 2;
                                                    i43 = i43;
                                                    i42 = i37;
                                                }
                                            }
                                            i46 += 2;
                                            i40 = i49;
                                            i42 = i37;
                                        }
                                        int i51 = i40;
                                        int i52 = i42;
                                        int i53 = i43;
                                        if (jAbs < j2) {
                                            i42 = i44;
                                            i43 = i41;
                                            j2 = jAbs;
                                        } else {
                                            i43 = i53;
                                            i42 = i52;
                                        }
                                        i44 += 2;
                                        i40 = i51;
                                    }
                                    i41 += 2;
                                }
                                int i54 = i42;
                                int i55 = i43;
                                long j3 = Long.MAX_VALUE;
                                for (int i56 = i43 - 1; i56 <= i43 + 1; i56++) {
                                    int i57 = i42 - 1;
                                    while (i57 <= i42 + 1) {
                                        int i58 = i39 + 1;
                                        int i59 = i58;
                                        long jAbs2 = 0;
                                        while (i59 < (i24 - i39) - 1) {
                                            int i60 = i59 * i25;
                                            int i61 = ((i59 + i56) * i25) + i57;
                                            int i62 = i54;
                                            int i63 = i58;
                                            while (true) {
                                                i36 = i55;
                                                if (i63 < (i25 - i39) - 1) {
                                                    jAbs2 += (long) Math.abs(iArr14[i60 + i63] - iArr19[i61 + i63]);
                                                    i63 += 2;
                                                    i42 = i42;
                                                    i55 = i36;
                                                    i58 = i58;
                                                }
                                            }
                                            i59 += 2;
                                            i54 = i62;
                                            i55 = i36;
                                        }
                                        int i64 = i54;
                                        int i65 = i55;
                                        int i66 = i42;
                                        if (jAbs2 < j3) {
                                            i55 = i56;
                                            i54 = i57;
                                            j3 = jAbs2;
                                        } else {
                                            i54 = i64;
                                            i55 = i65;
                                        }
                                        i57++;
                                        i42 = i66;
                                    }
                                }
                                if (z) {
                                    float fMax4 = 1.0f / Math.max(0.25f, fArr5[i38]);
                                    double d2 = 0.0d;
                                    int i67 = i39 + 2;
                                    double d3 = 0.0d;
                                    int i68 = 0;
                                    while (true) {
                                        i27 = i24;
                                        if (i67 >= (i24 - i39) - 2) {
                                            break;
                                        }
                                        int i69 = i67 * i25;
                                        int i70 = ((i67 + i55) * i25) + i54;
                                        int i71 = i55;
                                        int i72 = i67;
                                        while (true) {
                                            i35 = i25;
                                            if (i72 < (i25 - i39) - 2) {
                                                int i73 = iArr14[i69 + i72];
                                                int i74 = i69;
                                                if (i73 < 16 || i73 > 224) {
                                                    iArr17 = iArr19;
                                                    iArr18 = iArr14;
                                                } else {
                                                    iArr17 = iArr19;
                                                    iArr18 = iArr14;
                                                    int iF = z1.f(iArr19[i70 + i72], fMax4, 255, 0);
                                                    if (iF >= 16 && iF <= 224) {
                                                        float[] fArr6 = fk0.d;
                                                        d3 += (double) fArr6[i73];
                                                        d2 += (double) fArr6[iF];
                                                        i68++;
                                                    }
                                                    i72 += 3;
                                                    i69 = i74;
                                                    i25 = i35;
                                                    iArr19 = iArr17;
                                                    iArr14 = iArr18;
                                                }
                                                i72 += 3;
                                                i69 = i74;
                                                i25 = i35;
                                                iArr19 = iArr17;
                                                iArr14 = iArr18;
                                            }
                                        }
                                        i67 += 3;
                                        i24 = i27;
                                        i55 = i71;
                                        i25 = i35;
                                    }
                                    iArr15 = iArr19;
                                    iArr16 = iArr14;
                                    i26 = i55;
                                    i28 = i25;
                                    if (i68 >= 96 && d2 > 0.001d) {
                                        fArr4[i38] = Math.max(0.35f, Math.min(5.5f, (float) (d3 / d2)));
                                    }
                                } else {
                                    iArr15 = iArr19;
                                    iArr16 = iArr14;
                                    i26 = i55;
                                    i27 = i24;
                                    i28 = i25;
                                }
                                float f3 = i14;
                                float f4 = i3;
                                int iRound = Math.round((i54 * f3) / f4);
                                int i75 = i26;
                                int iRound2 = Math.round((i75 * f3) / f4);
                                int i76 = i39 + 4;
                                int i77 = 0;
                                while (true) {
                                    int i78 = 3;
                                    if (i77 < 3) {
                                        int iMax4 = Math.max(i76, (i77 * i27) / 3);
                                        int i79 = i77 + 1;
                                        int iMin = Math.min(i27 - i76, (i79 * i27) / 3);
                                        int i80 = 0;
                                        while (i80 < i78) {
                                            int i81 = (i77 * 3) + i80;
                                            int i82 = i77;
                                            int iMax5 = Math.max(i76, (i80 * i28) / 3);
                                            int i83 = i80 + 1;
                                            int i84 = i76;
                                            int iMin2 = Math.min(i28 - i76, (i83 * i28) / 3);
                                            int[][] iArr20 = iArr10;
                                            int i85 = i79;
                                            int[][] iArr21 = iArr11;
                                            if (iMin2 <= iMax5 || iMin <= iMax4) {
                                                i29 = i54;
                                                i30 = iRound2;
                                                i31 = iMax4;
                                                i32 = i75;
                                                i33 = i83;
                                                iArr20[i38][i81] = iRound;
                                                iArr21[i38][i81] = i30;
                                            } else {
                                                int i86 = iMax4;
                                                long jAbs3 = 0;
                                                while (i86 < iMin) {
                                                    int i87 = i86 * i28;
                                                    int i88 = ((i86 + i75) * i28) + i54;
                                                    int i89 = iMax5;
                                                    while (iMax5 < iMin2) {
                                                        jAbs3 += (long) Math.abs(iArr16[i87 + iMax5] - iArr15[i88 + iMax5]);
                                                        iMax5 += 2;
                                                        i81 = i81;
                                                        iMax4 = iMax4;
                                                        i83 = i83;
                                                    }
                                                    i86 += 2;
                                                    iMax5 = i89;
                                                }
                                                int i90 = iMax5;
                                                i31 = iMax4;
                                                i33 = i83;
                                                int i91 = i81;
                                                int i92 = i75 - 2;
                                                int i93 = i54;
                                                int i94 = i75;
                                                long j4 = jAbs3;
                                                while (true) {
                                                    i30 = iRound2;
                                                    if (i92 > i75 + 2) {
                                                        break;
                                                    }
                                                    int i95 = i54 - 2;
                                                    while (true) {
                                                        i34 = i93;
                                                        if (i95 <= i54 + 2) {
                                                            long jAbs4 = 0;
                                                            int i96 = i31;
                                                            while (i96 < iMin) {
                                                                int i97 = i96 * i28;
                                                                int i98 = ((i96 + i92) * i28) + i95;
                                                                int i99 = i54;
                                                                int i100 = i90;
                                                                while (i100 < iMin2) {
                                                                    jAbs4 += (long) Math.abs(iArr16[i97 + i100] - iArr15[i98 + i100]);
                                                                    i100 += 2;
                                                                    i75 = i75;
                                                                    iMin2 = iMin2;
                                                                    i94 = i94;
                                                                }
                                                                i96 += 2;
                                                                i54 = i99;
                                                            }
                                                            int i101 = iMin2;
                                                            int i102 = i54;
                                                            int i103 = i94;
                                                            int i104 = i75;
                                                            if (jAbs4 < j4) {
                                                                i94 = i92;
                                                                i93 = i95;
                                                                j4 = jAbs4;
                                                            } else {
                                                                i93 = i34;
                                                                i94 = i103;
                                                            }
                                                            i95++;
                                                            i54 = i102;
                                                            i75 = i104;
                                                            iMin2 = i101;
                                                        }
                                                    }
                                                    i92++;
                                                    iRound2 = i30;
                                                    i93 = i34;
                                                }
                                                i29 = i54;
                                                i32 = i75;
                                                if (j4 < (jAbs3 * 96) / 100) {
                                                    int iRound3 = Math.round((i93 * f3) / f4);
                                                    int iRound4 = Math.round((i94 * f3) / f4);
                                                    iArr20[i38][i91] = Math.max(iRound - 8, Math.min(iRound + 8, iRound3));
                                                    iArr21[i38][i91] = Math.max(i30 - 8, Math.min(i30 + 8, iRound4));
                                                } else {
                                                    iArr20[i38][i91] = iRound;
                                                    iArr21[i38][i91] = i30;
                                                }
                                            }
                                            this = this;
                                            i78 = 3;
                                            i77 = i82;
                                            i79 = i85;
                                            i76 = i84;
                                            iRound2 = i30;
                                            iMax4 = i31;
                                            i80 = i33;
                                            i54 = i29;
                                            i75 = i32;
                                        }
                                        this = this;
                                        i77 = i79;
                                    }
                                }
                            }
                        }
                    }
                });
                if (z2) {
                    int[] iArr14 = new int[256];
                    i11 = i2;
                    int[] iArr15 = iArr4[i11];
                    for (int i22 : iArr15) {
                        int iMin = Math.min(255, i22);
                        iArr14[iMin] = iArr14[iMin] + 1;
                    }
                    long length = (long) (((double) iArr15.length) * 0.97d);
                    int i23 = 0;
                    long j2 = 0;
                    long j3 = 0;
                    long j4 = 0;
                    for (int i24 = 256; i23 < i24 && j3 < length; i24 = 256) {
                        long j5 = iArr14[i23];
                        j4 += ((long) i23) * j5;
                        j2 += j5;
                        i23++;
                        j3 += j5;
                    }
                    fMax = j2 > 0 ? Math.max(8.0f, j4 / j2) : 60.0f;
                } else {
                    i11 = i2;
                    fMax = 60.0f;
                }
                int[] iArr16 = new int[
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01f1: NEW_ARRAY (r11v2 'iArr16' int[]) = (r25v0 int) A[DECLARE_VAR] type: int[] in method: fk0.k(java.util.ArrayList, int, int, int, int, boolean, boolean, int[][], int, int):ek0, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 631
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fk0.k(java.util.ArrayList, int, int, int, int, boolean, boolean, int[][], int, int):ek0");
            }

            public static dk0 l(boolean z) {
                return new dk0(m.getAndSet(0), z ? 0 : n.getAndSet(0), (RectF) o.getAndSet(null), k.getAndSet(0));
            }

            public static Bitmap m(Bitmap bitmap, boolean z, String str, float f2, int i2, boolean z2, boolean z3) {
                int i3;
                int i4;
                int iMax;
                int i5;
                int i6;
                int i7;
                int i8;
                char c2;
                float fMax;
                int iE;
                int iMax2;
                int iMax3;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (z) {
                    if ("65:24".equals(str)) {
                        int i9 = ((i2 % 360) + 360) % 360;
                        if (i9 == 90 || i9 == 270) {
                            float f3 = width;
                            float f4 = height;
                            if (f3 / f4 > 0.36923078f) {
                                iE = z1.e(f4, 0.36923078f, 16);
                                iMax2 = height;
                            } else {
                                iMax3 = Math.max(16, Math.round(f3 / 0.36923078f));
                                iMax2 = iMax3;
                                iE = width;
                            }
                        } else {
                            float f5 = width;
                            float f6 = height;
                            if (f5 / f6 > 2.7083333f) {
                                iE = z1.e(f6, 2.7083333f, 16);
                                iMax2 = height;
                            } else {
                                iMax3 = Math.max(16, Math.round(f5 / 2.7083333f));
                                iMax2 = iMax3;
                                iE = width;
                            }
                        }
                    } else {
                        if ("1:1".equals(str)) {
                            fMax = 1.0f;
                        } else if ("Full".equals(str)) {
                            fMax = Math.max(1.0f, f2);
                        } else {
                            fMax = "16:9".equals(str) ? 1.7777778f : 1.3333334f;
                        }
                        if (Math.abs((Math.max(width, height) / Math.max(1, Math.min(width, height))) - fMax) > 0.025f) {
                            if (width < height) {
                                fMax = 1.0f / fMax;
                            }
                            float f7 = width;
                            float f8 = height;
                            if (f7 / f8 > fMax) {
                                iE = z1.e(f8, fMax, 16);
                            } else {
                                iMax2 = Math.max(16, Math.round(f7 / fMax));
                                iE = width;
                            }
                        } else {
                            iE = width;
                        }
                        iMax2 = height;
                    }
                    int iMax4 = Math.max(0, (width - iE) / 2);
                    iMax = Math.max(0, (height - iMax2) / 2);
                    i3 = iE;
                    i4 = iMax2;
                    i5 = iMax4;
                } else {
                    i3 = width;
                    i4 = height;
                    iMax = 0;
                    i5 = 0;
                }
                boolean z4 = (i3 == width && i4 == height) ? false : true;
                boolean z5 = i2 != 0;
                if (!z4 && !z5 && !z3) {
                    return bitmap;
                }
                int i10 = ((i2 % 360) + 360) % 360;
                if (!z5 || i10 % 90 != 0 || ((long) width) * ((long) height) < 262144) {
                    int i11 = iMax;
                    int i12 = i5;
                    int i13 = i4;
                    int i14 = i3;
                    Matrix matrix = new Matrix();
                    matrix.setTranslate(-i12, -i11);
                    if (z5) {
                        matrix.postRotate(i2);
                    }
                    if (z3) {
                        matrix.postScale(-1.0f, 1.0f);
                    }
                    RectF rectF = new RectF(i12, i11, i12 + i14, i11 + i13);
                    matrix.mapRect(rectF);
                    int iMax5 = Math.max(1, Math.round(rectF.width()));
                    int iMax6 = Math.max(1, Math.round(rectF.height()));
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax5, iMax6, Bitmap.Config.ARGB_8888);
                    new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, null);
                    if (Build.VERSION.SDK_INT >= 34 && bitmapCreateBitmap != null && bitmap != bitmapCreateBitmap) {
                        try {
                            od1.W(bitmap, bitmapCreateBitmap, i14, i13, i12, i11, i2, z2, z3);
                        } catch (Throwable unused) {
                        }
                    }
                    bitmap.recycle();
                    return bitmapCreateBitmap;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((!z5 || i10 % 180 == 0) ? i3 : i4, (!z5 || i10 % 180 == 0) ? i4 : i3, Bitmap.Config.ARGB_8888);
                int i15 = 64;
                int[] iArr = new int[Math.min(i4, 64) * i3];
                int[] iArr2 = new int[Math.min(i4, 64) * i3];
                int i16 = 0;
                while (i16 < i4) {
                    int i17 = i4 - i16;
                    int iMin = Math.min(i15, i17);
                    int i18 = i16;
                    int[] iArr3 = iArr2;
                    int[] iArr4 = iArr;
                    int i19 = i15;
                    Bitmap bitmap2 = bitmapCreateBitmap2;
                    int i20 = i10;
                    int i21 = iMax;
                    bitmap.getPixels(iArr, 0, i3, i5, iMax + i16, i3, iMin);
                    if (i20 == 90) {
                        int i22 = z3 ? i18 : i17 - iMin;
                        for (int i23 = 0; i23 < iMin; i23++) {
                            int i24 = i23 * i3;
                            int i25 = z3 ? i23 : (iMin - 1) - i23;
                            for (int i26 = 0; i26 < i3; i26++) {
                                iArr3[(i26 * iMin) + i25] = iArr4[i24 + i26];
                            }
                        }
                        i6 = i5;
                        i7 = i4;
                        i8 = i3;
                        bitmap2.setPixels(iArr3, 0, iMin, i22, 0, iMin, i8);
                        c2 = 270;
                    } else {
                        i6 = i5;
                        i7 = i4;
                        i8 = i3;
                        c2 = 270;
                        if (i20 == 270) {
                            int i27 = z3 ? i17 - iMin : i18;
                            for (int i28 = 0; i28 < iMin; i28++) {
                                int i29 = i28 * i8;
                                int i30 = z3 ? (iMin - 1) - i28 : i28;
                                for (int i31 = 0; i31 < i8; i31++) {
                                    iArr3[(((i8 - 1) - i31) * iMin) + i30] = iArr4[i29 + i31];
                                }
                            }
                            bitmap2.setPixels(iArr3, 0, iMin, i27, 0, iMin, i8);
                        } else if (i20 == 180) {
                            for (int i32 = 0; i32 < iMin; i32++) {
                                int i33 = i32 * i8;
                                int i34 = ((iMin - 1) - i32) * i8;
                                for (int i35 = 0; i35 < i8; i35++) {
                                    iArr3[(z3 ? i35 : (i8 - 1) - i35) + i34] = iArr4[i33 + i35];
                                }
                            }
                            bitmap2.setPixels(iArr3, 0, i8, 0, i17 - iMin, i8, iMin);
                        } else if (z3) {
                            for (int i36 = 0; i36 < iMin; i36++) {
                                int i37 = i36 * i8;
                                for (int i38 = 0; i38 < i8; i38++) {
                                    iArr3[((i8 - 1) - i38) + i37] = iArr4[i37 + i38];
                                }
                            }
                            bitmap2.setPixels(iArr3, 0, i8, 0, i18, i8, iMin);
                        } else {
                            bitmap2.setPixels(iArr4, 0, i8, 0, i18, i8, iMin);
                        }
                    }
                    i16 = i18 + 64;
                    bitmapCreateBitmap2 = bitmap2;
                    iMax = i21;
                    i3 = i8;
                    i4 = i7;
                    i5 = i6;
                    i10 = i20;
                    iArr2 = iArr3;
                    iArr = iArr4;
                    i15 = i19;
                }
                Bitmap bitmap3 = bitmapCreateBitmap2;
                int i39 = iMax;
                int i40 = i5;
                int i41 = i4;
                int i42 = i3;
                if (Build.VERSION.SDK_INT >= 34 && bitmap3 != null && bitmap != bitmap3) {
                    try {
                        od1.W(bitmap, bitmap3, i42, i41, i40, i39, i2, z2, z3);
                    } catch (Throwable unused2) {
                    }
                }
                bitmap.recycle();
                return bitmap3;
            }

            public static int n(float f2) {
                if (f2 <= 0.0f) {
                    return 0;
                }
                if (f2 >= 1.0f) {
                    return 255;
                }
                return e[(int) ((f2 * 4095.0f) + 0.5f)];
            }

            public static void o(Bitmap bitmap, int i2, boolean z) {
                float f2;
                float f3;
                float f4;
                if (bitmap == null || i2 <= 0) {
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width <= 32 || height <= 32) {
                    return;
                }
                boolean z2 = i2 >= 2;
                o20 o20VarI = rs.i(p20.a);
                boolean zB = o20VarI.b();
                final float f5 = z2 ? 15.0f : 9.0f;
                final float fMin = Math.min(0.65f, (z2 ? 0.24f : 0.08f) * o20VarI.m);
                final float f6 = z2 ? 3.2f : 2.0f;
                final float f7 = (z2 ? 0.24f : 0.34f) * o20VarI.f;
                final float f8 = z2 ? 9.5f : 11.5f;
                final float f9 = (z2 ? 0.09f : 0.14f) * o20VarI.j * (z ? 0.8f : 1.0f);
                final float f10 = (z2 ? 0.14f : 0.085f) * o20VarI.k;
                final float f11 = z2 ? 1.42f : 1.28f;
                if (z) {
                    f2 = 0.035f;
                } else {
                    f2 = z2 ? 0.045f : 0.06f;
                }
                final float f12 = f2 * o20VarI.i;
                if (z) {
                    f3 = 0.0f;
                } else {
                    f3 = (z2 ? 0.045f : 0.075f) * o20VarI.h;
                }
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = z2 ? 0.005f : 0.008f;
                }
                float f13 = z ? 1.0f : o20VarI.g;
                boolean z3 = zB && (Math.abs(o20VarI.n) > 0.002f || Math.abs(o20VarI.o) > 0.002f);
                boolean z4 = zB && o20VarI.p > 0.005f && width > 1 && height > 1;
                float f14 = o20VarI.n;
                final float f15 = (0.65f * f14) + 1.0f;
                final float f16 = (o20VarI.o * 0.45f) + 1.0f;
                final float f17 = 1.0f - (f14 * 0.7f);
                float f18 = o20VarI.p;
                float f19 = width > 1 ? 1.0f / (width - 1) : 0.0f;
                final float f20 = height > 1 ? 1.0f / (height - 1) : 0.0f;
                int iMax = Math.max(12, Math.min(36, Math.min(width, height) / 72));
                boolean z5 = Runtime.getRuntime().maxMemory() <= 268435456;
                int iMax2 = Math.max(64, Math.min(z5 ? 256 : 512, (z5 ? 750000 : 1600000) / Math.max(1, width)));
                int iMin = Math.min(height, (iMax * 2) + iMax2) * width;
                int[] iArr = new int[iMin];
                int[] iArr2 = new int[iMin];
                int[] iArr3 = new int[iMin];
                int[] iArr4 = new int[iMin];
                int[] iArr5 = new int[width * iMax2];
                int i3 = 0;
                while (i3 < height) {
                    int iMin2 = Math.min(iMax2, height - i3);
                    final int iMin3 = Math.min(iMax, i3);
                    final int iMin4 = iMin2 + iMin3 + Math.min(iMax, height - (i3 + iMin2));
                    int i4 = width;
                    final int i5 = i3;
                    final int[] iArr6 = iArr5;
                    final int[] iArr7 = iArr4;
                    bitmap.getPixels(iArr, 0, i4, 0, i3 - iMin3, width, iMin4);
                    y(iMin4, new xj0(width, 1, iArr, iArr2));
                    f(iArr2, iArr3, iArr7, i4, iMin4, iMax);
                    final float f21 = z2 ? 110.0f : 72.0f;
                    final int i6 = width;
                    final int[] iArr8 = iArr;
                    final int[] iArr9 = iArr2;
                    int i7 = iMax2;
                    final float f22 = f18;
                    int i8 = width;
                    final float f23 = f3;
                    final float f24 = f13;
                    final float f25 = f4;
                    final boolean z6 = z3;
                    final boolean z7 = z4;
                    final float f26 = f19;
                    y(iMin2, new ck0() { // from class: fj0
                        /* JADX WARN: Code duplicated, block: B:46:0x0180  */
                        /* JADX WARN: Code duplicated, block: B:55:0x01c2  */
                        @Override // defpackage.ck0
                        public final void c(int i9, int i10) {
                            float fA;
                            float fCopySign;
                            float f27;
                            int i11;
                            char c2;
                            char c3;
                            float f28;
                            float f29;
                            int i12 = i9;
                            while (i12 < i10) {
                                int i13 = iMin3 + i12;
                                int i14 = 0;
                                int iMax3 = Math.max(0, i13 - 1);
                                int iMin5 = Math.min(iMin4 - 1, i13 + 1);
                                int i15 = i6;
                                int i16 = i13 * i15;
                                int i17 = iMax3 * i15;
                                int i18 = iMin5 * i15;
                                int i19 = i12 * i15;
                                float f30 = (((i5 + i12) * f20) - 0.5f) * 1.42f;
                                float f31 = f30 * f30;
                                int i20 = 0;
                                while (i20 < i15) {
                                    int i21 = i16 + i20;
                                    int i22 = i20 > 0 ? i20 - 1 : i14;
                                    int i23 = i20 + 1;
                                    int i24 = i23 < i15 ? i23 : i15 - 1;
                                    int i25 = iArr8[i21];
                                    float f32 = (i25 >> 16) & 255;
                                    float f33 = (i25 >> 8) & 255;
                                    float f34 = i25 & 255;
                                    int[] iArr10 = iArr9;
                                    int i26 = i15;
                                    float f35 = iArr10[i21];
                                    float f36 = iArr7[i21];
                                    float f37 = iArr10[i17 + i22];
                                    int i27 = i12;
                                    float f38 = iArr10[i17 + i20];
                                    int i28 = i17;
                                    float f39 = iArr10[i17 + i24];
                                    int i29 = i19;
                                    float f40 = iArr10[i16 + i22];
                                    int i30 = i16;
                                    float f41 = iArr10[i16 + i24];
                                    float f42 = iArr10[i22 + i18];
                                    float f43 = f31;
                                    float f44 = iArr10[i18 + i20];
                                    float f45 = iArr10[i18 + i24];
                                    int i31 = i18;
                                    float f46 = f21;
                                    int i32 = i20;
                                    if (f35 < f46) {
                                        float f47 = fMin;
                                        if (f47 > 0.001f) {
                                            float f48 = f35 * 4.0f;
                                            float fAbs = Math.abs(f38 - f35);
                                            float f49 = f5;
                                            if (fAbs < f49) {
                                                float f50 = (1.0f - (fAbs / f49)) * 2.0f;
                                                f48 = (f38 * f50) + f48;
                                                f28 = f50 + 4.0f;
                                            } else {
                                                f28 = 4.0f;
                                            }
                                            float fAbs2 = Math.abs(f44 - f35);
                                            if (fAbs2 < f49) {
                                                float f51 = (1.0f - (fAbs2 / f49)) * 2.0f;
                                                f48 = (f44 * f51) + f48;
                                                f28 += f51;
                                            }
                                            float fAbs3 = Math.abs(f40 - f35);
                                            if (fAbs3 < f49) {
                                                float f52 = (1.0f - (fAbs3 / f49)) * 2.0f;
                                                f48 = (f40 * f52) + f48;
                                                f28 += f52;
                                            }
                                            float fAbs4 = Math.abs(f41 - f35);
                                            if (fAbs4 < f49) {
                                                float f53 = (1.0f - (fAbs4 / f49)) * 2.0f;
                                                f48 = (f41 * f53) + f48;
                                                f28 += f53;
                                            }
                                            float fAbs5 = Math.abs(f37 - f35);
                                            if (fAbs5 < f49) {
                                                f29 = 1.0f;
                                                float f54 = 1.0f - (fAbs5 / f49);
                                                f48 = (f37 * f54) + f48;
                                                f28 += f54;
                                            } else {
                                                f29 = 1.0f;
                                            }
                                            float fAbs6 = Math.abs(f39 - f35);
                                            if (fAbs6 < f49) {
                                                float f55 = f29 - (fAbs6 / f49);
                                                f48 = (f39 * f55) + f48;
                                                f28 += f55;
                                            }
                                            float fAbs7 = Math.abs(f42 - f35);
                                            if (fAbs7 < f49) {
                                                float f56 = f29 - (fAbs7 / f49);
                                                f48 = (f42 * f56) + f48;
                                                f28 += f56;
                                            }
                                            float fAbs8 = Math.abs(f45 - f35);
                                            if (fAbs8 < f49) {
                                                float f57 = f29 - (fAbs8 / f49);
                                                f48 = (f45 * f57) + f48;
                                                f28 += f57;
                                            }
                                            fA = (((f48 / f28) - f35) * f47 * (f29 - fk0.A(f35, 18.0f, f46))) + f35;
                                        } else {
                                            fA = f35;
                                        }
                                    } else {
                                        fA = f35;
                                    }
                                    float f58 = fA - (((((f37 + f39) + f42) + f45) + (((((f38 + f44) + f40) + f41) * 2.0f) + (f35 * 4.0f))) * 0.0625f);
                                    float fAbs9 = Math.abs(f58);
                                    float f59 = f6;
                                    if (fAbs9 > f59) {
                                        float f60 = f7;
                                        if (f60 > 0.001f) {
                                            float fA2 = fAbs9 - f59;
                                            if (fAbs9 > 16.0f) {
                                                fA2 = z1.a(fAbs9, 16.0f, 0.35f, 16.0f - f59);
                                            }
                                            fCopySign = Math.copySign(Math.min(f8, fA2 * f60), f58);
                                        } else {
                                            fCopySign = 0.0f;
                                        }
                                    } else {
                                        fCopySign = 0.0f;
                                    }
                                    float f61 = 1.0f - (f36 / 255.0f);
                                    float fMin2 = Math.min(f11, z1.A(f10, f61, f61, 1.0f)) * fA;
                                    float fA3 = (1.0f - fk0.A(fA, 220.0f, 252.0f)) * fk0.A(fA, 14.0f, 48.0f);
                                    float fMax = Math.max(0.0f, Math.min(255.0f, (fCopySign * fA3) + z1.A(fA - f36, f9, fA3, fMin2)));
                                    float f62 = (fMax - 128.0f) / 128.0f;
                                    float f63 = ((1.0f - (f62 * f62)) * f12 * 128.0f * f62) + fMax;
                                    if (f63 > 226.0f) {
                                        float fMin3 = Math.min(1.0f, (f63 - 226.0f) / 29.0f);
                                        f63 = ((1.2f - (0.2f * fMin3)) * fMin3 * 29.0f) + 226.0f;
                                    }
                                    float fMax2 = Math.max(0.0f, Math.min(255.0f, f63));
                                    float fMax3 = f35 > 1.5f ? Math.max(0.65f, Math.min(1.65f, fMax2 / f35)) : 1.0f;
                                    float fA4 = f32 * fMax3;
                                    float fX = f33 * fMax3;
                                    float fC = f34 * fMax3;
                                    float fMin4 = fAbs9 > 18.0f ? Math.min(0.14f, (fAbs9 - 18.0f) * 0.005f) : 0.0f;
                                    if (fMax3 > 1.02f) {
                                        fMin4 = Math.max(fMin4, Math.min(0.22f, (fMax3 - 1.0f) * 0.28f));
                                    }
                                    if (fMin4 > 0.001f) {
                                        fA4 = z1.a(fMax2, fA4, fMin4, fA4);
                                        fX = z1.a(fMax2, fX, fMin4, fX);
                                        fC = z1.a(fMax2, fC, fMin4, fC);
                                    }
                                    float fMax4 = Math.max(fA4, Math.max(fX, fC));
                                    if (fMax4 <= 255.0f || fMax4 <= fMax2 + 0.5f) {
                                        f27 = 1.0f;
                                    } else {
                                        f27 = 1.0f;
                                        float fMin5 = Math.min(1.0f, (fMax4 - 255.0f) / (fMax4 - fMax2));
                                        fA4 = z1.a(fMax2, fA4, fMin5, fA4);
                                        fX = z1.a(fMax2, fX, fMin5, fX);
                                        fC = z1.a(fMax2, fC, fMin5, fC);
                                        fMax4 = 255.0f;
                                    }
                                    float fA5 = z1.a(1.0f, fMax4 > f27 ? (fMax4 - Math.min(fA4, Math.min(fX, fC))) / fMax4 : 0.0f, f23 * ((fA4 <= fX || fX < 0.88f * fC) ? 1.0f : 0.45f), 1.0f) * f24;
                                    if (Math.abs(fA5 - 1.0f) > 0.001f) {
                                        float f64 = (0.0722f * fC) + (0.7152f * fX) + (0.2126f * fA4);
                                        fA4 = z1.a(fA4, f64, fA5, f64);
                                        fX = z1.a(fX, f64, fA5, f64);
                                        fC = z1.a(fC, f64, fA5, f64);
                                    }
                                    float f65 = f25;
                                    if (f65 > 1.0E-4f) {
                                        float f66 = fMax2 / 255.0f;
                                        float f67 = (1.0f - f66) * f65 * 4.0f * f66;
                                        fA4 *= f67 + 1.0f;
                                        fC = z1.C(f67, 1.08f, 1.0f, fC);
                                        fX = z1.x(f67, 0.1f, 1.0f, fX);
                                    }
                                    if (z6) {
                                        fA4 *= f15;
                                        fX *= f16;
                                        fC *= f17;
                                    }
                                    if (z7) {
                                        i11 = i32;
                                        c2 = 0;
                                        c3 = 49807;
                                        float f68 = ((i11 * f26) - 0.5f) * 1.42f;
                                        float fMin6 = 1.0f - Math.min(0.55f, Math.max(0.0f, ((((f68 * f68) + f43) - 0.14f) * f22) * 1.35f));
                                        fA4 *= fMin6;
                                        fX *= fMin6;
                                        fC *= fMin6;
                                    } else {
                                        i11 = i32;
                                        c2 = 0;
                                        c3 = 49807;
                                    }
                                    iArr6[i29 + i11] = (-16777216) | (fk0.i(fA4) << 16) | (fk0.i(fX) << 8) | fk0.i(fC);
                                    i18 = i31;
                                    i15 = i26;
                                    i20 = i23;
                                    i12 = i27;
                                    i17 = i28;
                                    i19 = i29;
                                    i16 = i30;
                                    f31 = f43;
                                    i14 = 0;
                                }
                                i12++;
                            }
                        }
                    });
                    bitmap.setPixels(iArr6, 0, i8, 0, i5, i8, iMin2);
                    i3 = i5 + i7;
                    iArr5 = iArr6;
                    iArr4 = iArr7;
                    iArr3 = iArr3;
                    iArr2 = iArr2;
                    iArr = iArr;
                    iMax2 = i7;
                    iMax = iMax;
                    f18 = f22;
                    height = height;
                    width = i8;
                }
            }

            /* JADX WARN: Failed to calculate best type for var: r0v15 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v15 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v16 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v16 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v19 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v19 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v21 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v21 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v23 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v23 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v24 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v24 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v36 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v36 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v37 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v37 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v38 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v38 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v39 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v39 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v40 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v40 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v41 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v41 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v43 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v43 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v46 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v46 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v50 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v50 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v51 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v51 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v52 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v52 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v53 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v53 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v54 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v54 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v57 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v57 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v58 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v58 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r0v66 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v66 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r10v14 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v14 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r10v17 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v17 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r10v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r10v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r13v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v10 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v11 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v14 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v14 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v15 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v15 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v16 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v16 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v17 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v17 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v18 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v18 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r14v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r15v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r15v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r15v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v10 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v10 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v27 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v27 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v5 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v6 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v7 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r16v9 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v9 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r17v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r17v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r17v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v5 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r17v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v6 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r19v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v40 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v40 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v44 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v44 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v45 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v45 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v47 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v47 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v48 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v48 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r1v49 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v49 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r21v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r21v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r22v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r22v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r24v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v7 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r33v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r34v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r34v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v1 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v10 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v17 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v17 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v18 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v18 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v19 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v19 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v21 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v21 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v25 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v25 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v26 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v26 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v27 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v27 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r3v28 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v28 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v11 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v11 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v12 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v13 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v16 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v17 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v17 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v18 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v18 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r4v19 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v19 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r5v13 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r5v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v3 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r5v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r65v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r65v0 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r65v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r65v4 ??, new type: android.graphics.Bitmap
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r68v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r68v1 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r68v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r68v2 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r68v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r68v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r68v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r68v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r6v31 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v31 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r6v32 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v32 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r6v33 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v33 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r6v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r6v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r74v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r74v0 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v11 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v11 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v12 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v12 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v3 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v7 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v7 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r7v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r81v0 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r81v0 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r8v22 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v22 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r8v23 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v23 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r8v26 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v26 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r8v27 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v27 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r8v36 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v36 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r9v15 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v15 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r9v19 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v19 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r9v48 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v48 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to calculate best type for var: r9v49 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v49 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 7 more
             */
            /* JADX WARN: Failed to set immutable type for var: r13v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to set immutable type for var: r3v10 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to set immutable type for var: r4v16 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to set immutable type for var: r6v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v5 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to set immutable type for var: r6v8 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /* JADX WARN: Failed to set immutable type for var: r8v36 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v36 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 6 more
             */
            /*  JADX ERROR: Types fix failed
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: int
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 5 more
                */
            public static android.graphics.Bitmap p(java.util.ArrayList r86, int r87, boolean r88, defpackage.ng0 r89) {
                /*
                    Method dump skipped, instruction units count: 1772
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fk0.p(java.util.ArrayList, int, boolean, ng0):android.graphics.Bitmap");
            }

            public static byte[] q(byte[] bArr, byte[] bArr2, long j2) {
                if (bArr2 != null && bArr2.length != 0) {
                    long jMax = Math.max(0L, j2);
                    if (bArr.length >= 4 && (bArr[0] & 255) == 255 && (bArr[1] & 255) == 216) {
                        int length = bArr2.length;
                        StringBuilder sb = new StringBuilder("<?xpacket begin=\"\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MicroVideo=\"1\" GCamera:MicroVideoVersion=\"1\" GCamera:MicroVideoOffset=\"");
                        sb.append(length);
                        sb.append("\" GCamera:MicroVideoPresentationTimestampUs=\"");
                        sb.append(jMax);
                        sb.append("\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"");
                        sb.append(jMax);
                        sb.append("\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Semantic=\"Primary\" Item:Mime=\"image/jpeg\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Semantic=\"MotionPhoto\" Item:Mime=\"video/mp4\" Item:Length=\"");
                        String strO = z1.o(sb, length, "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
                        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(StandardCharsets.US_ASCII);
                        byte[] bytes2 = strO.getBytes(StandardCharsets.UTF_8);
                        int length2 = bytes.length + 2 + bytes2.length;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + length2 + 2 + length);
                            try {
                                byteArrayOutputStream.write(bArr, 0, 2);
                                byteArrayOutputStream.write(255);
                                byteArrayOutputStream.write(225);
                                byteArrayOutputStream.write((length2 >> 8) & 255);
                                byteArrayOutputStream.write(length2 & 255);
                                byteArrayOutputStream.write(bytes);
                                byteArrayOutputStream.write(bytes2);
                                byteArrayOutputStream.write(bArr, 2, bArr.length - 2);
                                byteArrayOutputStream.write(bArr2);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                return byteArray;
                            } catch (Throwable th) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return bArr;
            }

            public static byte[] r(byte[] bArr) {
                int iV;
                int iV2;
                try {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    if (bArrCopyOf.length < 18) {
                        return bArr;
                    }
                    boolean z = bArrCopyOf[10] == 73;
                    if (z) {
                        iV = v(bArrCopyOf, 14, true);
                        iV2 = v(bArrCopyOf, 16, true) << 16;
                    } else {
                        iV = v(bArrCopyOf, 14, false) << 16;
                        iV2 = v(bArrCopyOf, 16, false);
                    }
                    int i2 = iV2 | iV;
                    int iV3 = v(bArrCopyOf, i2 + 10, z);
                    for (int i3 = 0; i3 < iV3; i3++) {
                        int i4 = (i3 * 12) + i2 + 12;
                        if (i4 + 12 > bArrCopyOf.length) {
                            break;
                        }
                        if (v(bArrCopyOf, i4, z) == 274) {
                            if (z) {
                                bArrCopyOf[i4 + 8] = (byte) 1;
                                bArrCopyOf[i4 + 9] = 0;
                            } else {
                                bArrCopyOf[i4 + 8] = 0;
                                bArrCopyOf[i4 + 9] = (byte) 1;
                            }
                            return bArrCopyOf;
                        }
                    }
                    return bArr;
                } catch (Exception unused) {
                }
            }

            public static byte[] s(Bitmap bitmap, byte[] bArr, String str, float f2, int i2, vg1 vg1Var, tf tfVar, int i3, te0 te0Var, float f3, boolean z, int i4, rs0 rs0Var, dk0 dk0Var, ng0 ng0Var) {
                int iE = ss0.e(i3);
                boolean z2 = te0Var != null && f3 > 0.001f;
                boolean z3 = iE != 0;
                boolean z4 = rs0Var.a || rs0Var.c;
                boolean z5 = rs0Var.b;
                boolean z6 = tfVar != null;
                boolean z7 = "4:3".equals(str) || "16:9".equals(str) || "1:1".equals(str) || "Full".equals(str) || "65:24".equals(str);
                boolean z8 = vg1Var != null;
                int[] iArrX = bArr != null ? x(bArr, i2) : new int[]{((i2 % 360) + 360) % 360, 0};
                int i5 = dk0Var.a;
                int i6 = dk0Var.b;
                RectF rectF = (RectF) dk0Var.d;
                int i7 = dk0Var.c;
                if (!yh.isSealIntact()) {
                    return bArr;
                }
                o20 o20VarI = rs.i(p20.a);
                byte[] bArrT = t(bitmap, bArr, iArrX, false, i4, i5, i6, rectF, i7, str, f2, false, vg1Var, tfVar, iE, te0Var, f3, z, z2, z3, z4, z5, rs0Var, z6, z7, z8, o20VarI.b() ? o20VarI.u : 95, ng0Var);
                return bArrT != null ? bArrT : bArr;
            }

            /* JADX WARN: Code duplicated, block: B:103:0x01bc A[Catch: all -> 0x0122, TryCatch #2 {all -> 0x0122, blocks: (B:68:0x00f6, B:70:0x0101, B:72:0x0109, B:74:0x0114, B:79:0x0125, B:86:0x018d, B:98:0x01a7, B:100:0x01ad, B:103:0x01bc, B:104:0x01c2, B:107:0x01cc, B:110:0x01d4, B:82:0x0181, B:85:0x0189), top: B:284:0x00f6 }] */
            /* JADX WARN: Code duplicated, block: B:106:0x01ca A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:112:0x01d8  */
            /* JADX WARN: Code duplicated, block: B:116:0x01e0 A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:118:0x01e5 A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:121:0x01ee A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:132:0x020b A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:136:0x0212  */
            /* JADX WARN: Code duplicated, block: B:137:0x0214  */
            /* JADX WARN: Code duplicated, block: B:140:0x0232 A[Catch: all -> 0x04ef, LOOP:0: B:139:0x0230->B:140:0x0232, LOOP_END, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:143:0x0286 A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:145:0x028e A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:147:0x02ec A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:149:0x02f4 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:152:0x02fa A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:155:0x030d A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:166:0x032f  */
            /* JADX WARN: Code duplicated, block: B:168:0x0333 A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:170:0x0338 A[Catch: all -> 0x04ef, TRY_LEAVE, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:173:0x0344 A[Catch: all -> 0x04ef, TRY_ENTER, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:178:0x0350  */
            /* JADX WARN: Code duplicated, block: B:180:0x0353 A[Catch: all -> 0x04ef, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:183:0x0359  */
            /* JADX WARN: Code duplicated, block: B:185:0x035c A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:190:0x0367  */
            /* JADX WARN: Code duplicated, block: B:192:0x036b A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:198:0x037e A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:202:0x038e A[Catch: all -> 0x04ef, LOOP:1: B:201:0x038c->B:202:0x038e, LOOP_END, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:205:0x03d2 A[Catch: all -> 0x04ef, TRY_LEAVE, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:208:0x03d8 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:212:0x03e0  */
            /* JADX WARN: Code duplicated, block: B:214:0x03e3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:215:0x03e5  */
            /* JADX WARN: Code duplicated, block: B:216:0x03e9  */
            /* JADX WARN: Code duplicated, block: B:218:0x03ef  */
            /* JADX WARN: Code duplicated, block: B:219:0x03f1 A[Catch: all -> 0x04ef, TRY_LEAVE, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:226:0x0400 A[Catch: all -> 0x0403, TRY_LEAVE, TryCatch #3 {all -> 0x0403, blocks: (B:224:0x03fa, B:226:0x0400), top: B:286:0x03fa }] */
            /* JADX WARN: Code duplicated, block: B:228:0x0405 A[Catch: all -> 0x04ef, TRY_ENTER, TryCatch #11 {all -> 0x04ef, blocks: (B:114:0x01db, B:116:0x01e0, B:118:0x01e5, B:122:0x01f0, B:130:0x0201, B:138:0x0215, B:140:0x0232, B:141:0x0280, B:143:0x0286, B:145:0x028e, B:147:0x02ec, B:153:0x0305, B:155:0x030d, B:157:0x0313, B:160:0x031d, B:165:0x032a, B:170:0x0338, B:173:0x0344, B:175:0x0348, B:180:0x0353, B:186:0x035e, B:193:0x036d, B:196:0x0374, B:200:0x0381, B:202:0x038e, B:205:0x03d2, B:217:0x03eb, B:228:0x0405, B:230:0x0409, B:232:0x040f, B:219:0x03f1, B:168:0x0333, B:152:0x02fa), top: B:300:0x01db }] */
            /* JADX WARN: Code duplicated, block: B:234:0x0416  */
            /* JADX WARN: Code duplicated, block: B:239:0x0429 A[Catch: all -> 0x0463, TRY_LEAVE, TryCatch #4 {all -> 0x0463, blocks: (B:237:0x0424, B:239:0x0429), top: B:288:0x0424 }] */
            /* JADX WARN: Code duplicated, block: B:249:0x04b7 A[Catch: all -> 0x04e8, TRY_LEAVE, TryCatch #6 {all -> 0x04e8, blocks: (B:247:0x0478, B:249:0x04b7, B:253:0x04bc, B:256:0x04d7, B:265:0x04e7, B:264:0x04e4), top: B:291:0x0478 }] */
            /* JADX WARN: Code duplicated, block: B:267:0x04ea A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
            /* JADX WARN: Code duplicated, block: B:284:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:288:0x0424 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:296:0x04f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:300:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:52:0x00b3 A[EDGE_INSN: B:52:0x00b3->B:53:0x00b5 BREAK  A[LOOP:2: B:23:0x0049->B:50:0x00a4]] */
            /* JADX WARN: Code duplicated, block: B:58:0x00c1 A[Catch: all -> 0x00af, TryCatch #12 {all -> 0x00af, blocks: (B:15:0x0035, B:17:0x0038, B:19:0x003f, B:23:0x0049, B:25:0x004e, B:27:0x0053, B:32:0x0061, B:34:0x0074, B:41:0x0081, B:43:0x0087, B:45:0x008f, B:47:0x0097, B:49:0x009f, B:55:0x00b9, B:56:0x00bd, B:58:0x00c1, B:61:0x00cc, B:63:0x00d0, B:66:0x00db, B:241:0x0437, B:65:0x00d6, B:60:0x00c7, B:50:0x00a4), top: B:302:0x0035 }] */
            /* JADX WARN: Code duplicated, block: B:60:0x00c7 A[Catch: all -> 0x00af, TryCatch #12 {all -> 0x00af, blocks: (B:15:0x0035, B:17:0x0038, B:19:0x003f, B:23:0x0049, B:25:0x004e, B:27:0x0053, B:32:0x0061, B:34:0x0074, B:41:0x0081, B:43:0x0087, B:45:0x008f, B:47:0x0097, B:49:0x009f, B:55:0x00b9, B:56:0x00bd, B:58:0x00c1, B:61:0x00cc, B:63:0x00d0, B:66:0x00db, B:241:0x0437, B:65:0x00d6, B:60:0x00c7, B:50:0x00a4), top: B:302:0x0035 }] */
            /* JADX WARN: Code duplicated, block: B:63:0x00d0 A[Catch: all -> 0x00af, TryCatch #12 {all -> 0x00af, blocks: (B:15:0x0035, B:17:0x0038, B:19:0x003f, B:23:0x0049, B:25:0x004e, B:27:0x0053, B:32:0x0061, B:34:0x0074, B:41:0x0081, B:43:0x0087, B:45:0x008f, B:47:0x0097, B:49:0x009f, B:55:0x00b9, B:56:0x00bd, B:58:0x00c1, B:61:0x00cc, B:63:0x00d0, B:66:0x00db, B:241:0x0437, B:65:0x00d6, B:60:0x00c7, B:50:0x00a4), top: B:302:0x0035 }] */
            /* JADX WARN: Code duplicated, block: B:65:0x00d6 A[Catch: all -> 0x00af, TryCatch #12 {all -> 0x00af, blocks: (B:15:0x0035, B:17:0x0038, B:19:0x003f, B:23:0x0049, B:25:0x004e, B:27:0x0053, B:32:0x0061, B:34:0x0074, B:41:0x0081, B:43:0x0087, B:45:0x008f, B:47:0x0097, B:49:0x009f, B:55:0x00b9, B:56:0x00bd, B:58:0x00c1, B:61:0x00cc, B:63:0x00d0, B:66:0x00db, B:241:0x0437, B:65:0x00d6, B:60:0x00c7, B:50:0x00a4), top: B:302:0x0035 }] */
            /* JADX WARN: Code duplicated, block: B:77:0x011d  */
            /* JADX WARN: Code duplicated, block: B:88:0x0193 A[ADDED_TO_REGION] */
            public static byte[] t(Bitmap bitmap, byte[] bArr, int[] iArr, boolean z, int i2, int i3, int i4, RectF rectF, int i5, String str, float f2, boolean z2, vg1 vg1Var, tf tfVar, int i6, te0 te0Var, float f3, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, rs0 rs0Var, boolean z8, boolean z9, boolean z10, int i7, ng0 ng0Var) {
                int i8;
                int i9;
                byte[] bArrCopyOfRange;
                Bitmap bitmapC;
                int width;
                int i10;
                int height;
                int i11;
                byte[] bArr2;
                Bitmap bitmapM;
                int i12;
                int i13;
                Bitmap bitmapCreateBitmap;
                long jElapsedRealtime;
                long jElapsedRealtime2;
                long jElapsedRealtime3;
                long jElapsedRealtime4;
                boolean z11;
                boolean z12;
                boolean z13;
                long j2;
                byte[] bArrF;
                Bitmap bitmap2;
                Bitmap bitmap3;
                byte[] byteArray;
                boolean zHasGainmap;
                float f4;
                int width2;
                int height2;
                int iMin;
                int[] iArr2;
                int i14;
                final int width3;
                int height3;
                boolean z14;
                int iMin2;
                final int[] iArr3;
                final float fMax;
                final float fMax2;
                int i15;
                int i16 = iArr[0];
                int i17 = iArr[1];
                boolean z15 = i3 == 1 || i3 == 2;
                boolean z16 = i4 == 1 || i4 == 2;
                if (bArr == null) {
                    bArrCopyOfRange = null;
                    if (bArrCopyOfRange != null) {
                        bArrCopyOfRange = r(bArrCopyOfRange);
                    }
                    if (i16 % 180 != 0) {
                        width = bitmap.getHeight();
                    } else {
                        width = bitmap.getWidth();
                    }
                    i10 = width;
                    if (i16 % 180 != 0) {
                        height = bitmap.getWidth();
                    } else {
                        height = bitmap.getHeight();
                    }
                    i11 = height;
                    bArr2 = bArrCopyOfRange;
                    bitmapM = m(bitmap, z9, str, f2, i16, z2, z3);
                    if (rectF != null) {
                        i12 = i10;
                        i13 = 16;
                        if (!bitmapM.isMutable()) {
                            Bitmap bitmapCopy = bitmapM.copy(Bitmap.Config.ARGB_8888, true);
                            bitmapM.recycle();
                            bitmapM = bitmapCopy;
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.38f);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (j) {
                            bitmapC = bitmapM;
                        } else {
                            bitmapC = bitmapM;
                        }
                        if (z) {
                            b(bitmapC, z4);
                        }
                        if (i2 > 0) {
                            o(bitmapC, i2, z4);
                        }
                        if (z15) {
                            a(bitmapC, i3);
                        }
                        if (z16) {
                            width3 = bitmapC.getWidth();
                            height3 = bitmapC.getHeight();
                            if (width3 > i13) {
                                if (i4 == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                iMin2 = Math.min(height3, 128);
                                iArr3 = new int[width3 * iMin2];
                                fMax = 1.0f / Math.max(1.0f, width3 - 1);
                                fMax2 = 1.0f / Math.max(1.0f, height3 - 1);
                                for (i15 = 0; i15 < height3; i15 += iMin2) {
                                    int iMin3 = Math.min(iMin2, height3 - i15);
                                    bitmapC.getPixels(iArr3, 0, width3, 0, i15, width3, iMin3);
                                    final int i18 = i15;
                                    final boolean z17 = z14;
                                    y(iMin3, new ck0() { // from class: vj0
                                        @Override // defpackage.ck0
                                        public final void c(int i19, int i20) {
                                            for (int i21 = i19; i21 < i20; i21++) {
                                                int i22 = i18 + i21;
                                                float f5 = 0.5f;
                                                float f6 = ((i22 * fMax2) - 0.5f) * 1.45f;
                                                float f7 = f6 * f6;
                                                int i23 = width3;
                                                int i24 = i21 * i23;
                                                int i25 = 0;
                                                while (i25 < i23) {
                                                    float f8 = ((i25 * fMax) - f5) * 1.68f;
                                                    float f9 = ((f8 * f8) + f7) - 0.16f;
                                                    boolean z18 = z17;
                                                    float fMin = 1.0f - Math.min(0.28f, Math.max(0.0f, f9 * (z18 ? 0.24f : 0.16f)));
                                                    int i26 = i24 + i25;
                                                    int[] iArr4 = iArr3;
                                                    int i27 = iArr4[i26];
                                                    float f10 = ((i27 >> 16) & 255) * 0.003921569f;
                                                    float f11 = ((i27 >> 8) & 255) * 0.003921569f;
                                                    float f12 = (i27 & 255) * 0.003921569f;
                                                    if (z18) {
                                                        float f13 = (f12 * 0.1f) + (f11 * 0.59f) + (f10 * 0.31f);
                                                        float fC = (((((z1.C(f13, 2.0f, 3.0f, f13 * f13) * 0.42f) + (f13 * 0.58f)) - 0.5f) * 1.16f) + 0.5f) * fMin;
                                                        int i28 = fk0.i((((1.0f - (Math.abs(fC - 0.5f) * 1.2f)) * (((((73856093 * i25) ^ (19349663 * i22)) & 65535) / 65535.0f) - 0.5f) * 0.028f) + fC) * 255.0f);
                                                        float f14 = i28;
                                                        iArr4[i26] = (i28 << 8) | (fk0.i(0.992f * f14) << 16) | (i27 & (-16777216)) | fk0.i(f14 * 1.012f);
                                                    } else {
                                                        float f15 = (f12 * 0.0722f) + (f11 * 0.7152f) + (f10 * 0.2126f);
                                                        float fC2 = f15 > 1.0E-4f ? ((z1.C(f15, 2.0f, 3.0f, f15 * f15) * 0.26f) + (0.74f * f15)) / f15 : 1.0f;
                                                        float f16 = f10 * fC2;
                                                        float f17 = f11 * fC2;
                                                        float f18 = f12 * fC2;
                                                        float f19 = (0.0722f * f18) + (0.7152f * f17) + (0.2126f * f16);
                                                        float fMax3 = Math.max(f16, Math.max(f17, f18));
                                                        float fMin2 = ((1.0f - ((fMax3 > 1.0E-4f ? (fMax3 - Math.min(f16, Math.min(f17, f18))) / fMax3 : 0.0f) * 0.75f)) * 0.14f) + 1.0f;
                                                        iArr4[i26] = (fk0.i((((((f16 - f19) * fMin2) + f19) * 1.015f) * fMin) * 255.0f) << 16) | (i27 & (-16777216)) | (fk0.i((((((f17 - f19) * fMin2) + f19) * 1.004f) * fMin) * 255.0f) << 8) | fk0.i((((f18 - f19) * fMin2) + f19) * 0.988f * fMin * 255.0f);
                                                    }
                                                    i25++;
                                                    f5 = 0.5f;
                                                    this = this;
                                                    i22 = i22;
                                                }
                                            }
                                        }
                                    });
                                    bitmapC.setPixels(iArr3, 0, width3, 0, i15, width3, iMin3);
                                }
                            }
                        }
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (ng0Var != null) {
                            ng0Var.b(0.62f);
                        }
                        if (z8) {
                            int i19 = i12;
                            uf.a(bitmapC, Math.max(0.0f, Math.min(1.0f, ((tfVar.a * i19) - ((i19 - bitmapC.getWidth()) * 0.5f)) / bitmapC.getWidth())), Math.max(0.0f, Math.min(1.0f, ((tfVar.b * i11) - ((i11 - bitmapC.getHeight()) * 0.5f)) / bitmapC.getHeight())), tfVar.c, tfVar.d, tfVar.e, tfVar.f, tfVar.g);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.76f);
                        }
                        if (z4) {
                            ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                        } else {
                            ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                        }
                        jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        if (!z10) {
                            if (z10) {
                                wg1.i(bitmapC, vg1Var);
                            }
                        } else if (z10) {
                            wg1.i(bitmapC, vg1Var);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.88f);
                        }
                        jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        if (!z2) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z2) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z2) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z12) {
                            width2 = bitmapC.getWidth();
                            height2 = bitmapC.getHeight();
                            if (width2 > 0) {
                                iMin = Math.min(height2, 128);
                                iArr2 = new int[width2 * iMin];
                                i14 = 0;
                                while (i14 < height2) {
                                    long j3 = jElapsedRealtime3;
                                    int iMin4 = Math.min(iMin, height2 - i14);
                                    bitmapC.getPixels(iArr2, 0, width2, 0, i14, width2, iMin4);
                                    y(iMin4, new f10(width2, iArr2));
                                    bitmapC.setPixels(iArr2, 0, width2, 0, i14, width2, iMin4);
                                    i14 += iMin;
                                    jElapsedRealtime3 = j3;
                                }
                            }
                        }
                        j2 = jElapsedRealtime3;
                        if (z11) {
                            if (Build.VERSION.SDK_INT >= 34) {
                                zHasGainmap = false;
                            } else {
                                zHasGainmap = false;
                            }
                            if (!zHasGainmap) {
                                if (z12) {
                                    f4 = 3.1f;
                                } else {
                                    f4 = 2.5f;
                                }
                                d(bitmapC, f4);
                            }
                        } else if (!z2) {
                            if (bitmapC.hasGainmap()) {
                                bitmapC.setGainmap(null);
                            }
                        }
                        if (z13) {
                            bArrF = null;
                        } else {
                            bArrF = null;
                        }
                        if (bArrF != null) {
                            if (bArrF.length >= 1024) {
                                bitmapC.recycle();
                                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                                StringBuilder sb = new StringBuilder();
                                bitmap = bitmapC;
                                sb.append("PostProc HEIF grade=");
                                sb.append(jElapsedRealtime2 - jElapsedRealtime);
                                sb.append("ms wm=");
                                sb.append(jElapsedRealtime4 - j2);
                                sb.append("ms enc=");
                                sb.append(jElapsedRealtime5 - jElapsedRealtime4);
                                sb.append("ms (");
                                sb.append(bArrF.length);
                                sb.append("B)");
                                Log.i("SmoothCam", sb.toString());
                                return bArrF;
                            }
                        }
                        bitmap2 = bitmapC;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1048576);
                        bitmap3 = bitmap2;
                        bitmap3.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
                        bitmap3.recycle();
                        byteArray = byteArrayOutputStream.toByteArray();
                        Log.i("SmoothCam", "PostProc grade=" + (jElapsedRealtime2 - jElapsedRealtime) + "ms wm=" + (jElapsedRealtime4 - j2) + "ms enc=" + (SystemClock.elapsedRealtime() - jElapsedRealtime4) + "ms (" + byteArray.length + "B)");
                        if (bArr2 != null) {
                            return byteArray;
                        }
                        return byteArray;
                    }
                    if (rectF.width() > 0.12f) {
                        i12 = i10;
                        i13 = 16;
                    } else {
                        i12 = i10;
                        i13 = 16;
                    }
                    if (!bitmapM.isMutable()) {
                        Bitmap bitmapCopy2 = bitmapM.copy(Bitmap.Config.ARGB_8888, true);
                        bitmapM.recycle();
                        bitmapM = bitmapCopy2;
                    }
                    if (ng0Var != null) {
                        ng0Var.b(0.38f);
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (j) {
                        bitmapC = bitmapM;
                    } else {
                        bitmapC = bitmapM;
                    }
                    if (z) {
                        b(bitmapC, z4);
                    }
                    if (i2 > 0) {
                        o(bitmapC, i2, z4);
                    }
                    if (z15) {
                        a(bitmapC, i3);
                    }
                    if (z16) {
                        width3 = bitmapC.getWidth();
                        height3 = bitmapC.getHeight();
                        if (width3 > i13) {
                            if (i4 == 1) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            iMin2 = Math.min(height3, 128);
                            iArr3 = new int[width3 * iMin2];
                            fMax = 1.0f / Math.max(1.0f, width3 - 1);
                            fMax2 = 1.0f / Math.max(1.0f, height3 - 1);
                            while (i15 < height3) {
                                int iMin5 = Math.min(iMin2, height3 - i15);
                                bitmapC.getPixels(iArr3, 0, width3, 0, i15, width3, iMin5);
                                final int i110 = i15;
                                final boolean z18 = z14;
                                y(iMin5, new ck0() { // from class: vj0
                                    @Override // defpackage.ck0
                                    public final void c(int i111, int i20) {
                                        for (int i21 = i111; i21 < i20; i21++) {
                                            int i22 = i110 + i21;
                                            float f5 = 0.5f;
                                            float f6 = ((i22 * fMax2) - 0.5f) * 1.45f;
                                            float f7 = f6 * f6;
                                            int i23 = width3;
                                            int i24 = i21 * i23;
                                            int i25 = 0;
                                            while (i25 < i23) {
                                                float f8 = ((i25 * fMax) - f5) * 1.68f;
                                                float f9 = ((f8 * f8) + f7) - 0.16f;
                                                boolean z19 = z18;
                                                float fMin = 1.0f - Math.min(0.28f, Math.max(0.0f, f9 * (z19 ? 0.24f : 0.16f)));
                                                int i26 = i24 + i25;
                                                int[] iArr4 = iArr3;
                                                int i27 = iArr4[i26];
                                                float f10 = ((i27 >> 16) & 255) * 0.003921569f;
                                                float f11 = ((i27 >> 8) & 255) * 0.003921569f;
                                                float f12 = (i27 & 255) * 0.003921569f;
                                                if (z19) {
                                                    float f13 = (f12 * 0.1f) + (f11 * 0.59f) + (f10 * 0.31f);
                                                    float fC = (((((z1.C(f13, 2.0f, 3.0f, f13 * f13) * 0.42f) + (f13 * 0.58f)) - 0.5f) * 1.16f) + 0.5f) * fMin;
                                                    int i28 = fk0.i((((1.0f - (Math.abs(fC - 0.5f) * 1.2f)) * (((((73856093 * i25) ^ (19349663 * i22)) & 65535) / 65535.0f) - 0.5f) * 0.028f) + fC) * 255.0f);
                                                    float f14 = i28;
                                                    iArr4[i26] = (i28 << 8) | (fk0.i(0.992f * f14) << 16) | (i27 & (-16777216)) | fk0.i(f14 * 1.012f);
                                                } else {
                                                    float f15 = (f12 * 0.0722f) + (f11 * 0.7152f) + (f10 * 0.2126f);
                                                    float fC2 = f15 > 1.0E-4f ? ((z1.C(f15, 2.0f, 3.0f, f15 * f15) * 0.26f) + (0.74f * f15)) / f15 : 1.0f;
                                                    float f16 = f10 * fC2;
                                                    float f17 = f11 * fC2;
                                                    float f18 = f12 * fC2;
                                                    float f19 = (0.0722f * f18) + (0.7152f * f17) + (0.2126f * f16);
                                                    float fMax3 = Math.max(f16, Math.max(f17, f18));
                                                    float fMin2 = ((1.0f - ((fMax3 > 1.0E-4f ? (fMax3 - Math.min(f16, Math.min(f17, f18))) / fMax3 : 0.0f) * 0.75f)) * 0.14f) + 1.0f;
                                                    iArr4[i26] = (fk0.i((((((f16 - f19) * fMin2) + f19) * 1.015f) * fMin) * 255.0f) << 16) | (i27 & (-16777216)) | (fk0.i((((((f17 - f19) * fMin2) + f19) * 1.004f) * fMin) * 255.0f) << 8) | fk0.i((((f18 - f19) * fMin2) + f19) * 0.988f * fMin * 255.0f);
                                                }
                                                i25++;
                                                f5 = 0.5f;
                                                this = this;
                                                i22 = i22;
                                            }
                                        }
                                    }
                                });
                                bitmapC.setPixels(iArr3, 0, width3, 0, i15, width3, iMin5);
                            }
                        }
                    }
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (ng0Var != null) {
                        ng0Var.b(0.62f);
                    }
                    if (z8) {
                        int i111 = i12;
                        uf.a(bitmapC, Math.max(0.0f, Math.min(1.0f, ((tfVar.a * i111) - ((i111 - bitmapC.getWidth()) * 0.5f)) / bitmapC.getWidth())), Math.max(0.0f, Math.min(1.0f, ((tfVar.b * i11) - ((i11 - bitmapC.getHeight()) * 0.5f)) / bitmapC.getHeight())), tfVar.c, tfVar.d, tfVar.e, tfVar.f, tfVar.g);
                    }
                    if (ng0Var != null) {
                        ng0Var.b(0.76f);
                    }
                    if (z4) {
                        ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                    } else {
                        ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                    }
                    jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    if (!z10) {
                        if (z10) {
                            wg1.i(bitmapC, vg1Var);
                        }
                    } else if (z10) {
                        wg1.i(bitmapC, vg1Var);
                    }
                    if (ng0Var != null) {
                        ng0Var.b(0.88f);
                    }
                    jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    if (!z2) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (z12) {
                        width2 = bitmapC.getWidth();
                        height2 = bitmapC.getHeight();
                        if (width2 > 0) {
                            iMin = Math.min(height2, 128);
                            iArr2 = new int[width2 * iMin];
                            i14 = 0;
                            while (i14 < height2) {
                                long j4 = jElapsedRealtime3;
                                int iMin6 = Math.min(iMin, height2 - i14);
                                bitmapC.getPixels(iArr2, 0, width2, 0, i14, width2, iMin6);
                                y(iMin6, new f10(width2, iArr2));
                                bitmapC.setPixels(iArr2, 0, width2, 0, i14, width2, iMin6);
                                i14 += iMin;
                                jElapsedRealtime3 = j4;
                            }
                        }
                    }
                    j2 = jElapsedRealtime3;
                    if (z11) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            zHasGainmap = false;
                        } else {
                            zHasGainmap = false;
                        }
                        if (!zHasGainmap) {
                            if (z12) {
                                f4 = 3.1f;
                            } else {
                                f4 = 2.5f;
                            }
                            d(bitmapC, f4);
                        }
                    } else if (!z2) {
                        if (bitmapC.hasGainmap()) {
                            bitmapC.setGainmap(null);
                        }
                    }
                    if (z13) {
                        bArrF = null;
                    } else {
                        bArrF = null;
                    }
                    if (bArrF != null) {
                        if (bArrF.length >= 1024) {
                            bitmapC.recycle();
                            long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                            StringBuilder sb2 = new StringBuilder();
                            bitmap = bitmapC;
                            sb2.append("PostProc HEIF grade=");
                            sb2.append(jElapsedRealtime2 - jElapsedRealtime);
                            sb2.append("ms wm=");
                            sb2.append(jElapsedRealtime4 - j2);
                            sb2.append("ms enc=");
                            sb2.append(jElapsedRealtime6 - jElapsedRealtime4);
                            sb2.append("ms (");
                            sb2.append(bArrF.length);
                            sb2.append("B)");
                            Log.i("SmoothCam", sb2.toString());
                            return bArrF;
                        }
                    }
                    bitmap2 = bitmapC;
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(1048576);
                    bitmap3 = bitmap2;
                    bitmap3.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream2);
                    bitmap3.recycle();
                    byteArray = byteArrayOutputStream2.toByteArray();
                    Log.i("SmoothCam", "PostProc grade=" + (jElapsedRealtime2 - jElapsedRealtime) + "ms wm=" + (jElapsedRealtime4 - j2) + "ms enc=" + (SystemClock.elapsedRealtime() - jElapsedRealtime4) + "ms (" + byteArray.length + "B)");
                    if (bArr2 != null) {
                        return byteArray;
                    }
                    return byteArray;
                }
                try {
                    if (bArr.length < 16) {
                        bArrCopyOfRange = null;
                        break;
                    }
                    byte b2 = 255;
                    if ((bArr[0] & 255) != 255 || (bArr[1] & 255) != 216) {
                        bArrCopyOfRange = null;
                        break;
                    }
                    int i20 = 2;
                    while (true) {
                        int i21 = i20 + 4;
                        if (i21 >= bArr.length || (bArr[i20] & b2) != b2 || (i8 = bArr[i20 + 1] & b2) == 218 || i8 == 217) {
                            bArrCopyOfRange = null;
                            break;
                        }
                        int i22 = i20 + 2;
                        int i23 = (bArr[i20 + 3] & 255) | ((bArr[i22] & b2) << 8);
                        if (i23 < 2 || (i9 = i22 + i23) > bArr.length) {
                            bArrCopyOfRange = null;
                            break;
                        }
                        if (i8 == 225 && i23 > 8 && bArr[i21] == 69 && bArr[i20 + 5] == 120 && bArr[i20 + 6] == 105 && bArr[i20 + 7] == 102) {
                            bArrCopyOfRange = Arrays.copyOfRange(bArr, i20, i9);
                            break;
                        }
                        i20 += i23 + 2;
                        b2 = 255;
                    }
                    if (bArrCopyOfRange != null && i16 != 0) {
                        bArrCopyOfRange = r(bArrCopyOfRange);
                    }
                    if (i16 % 180 != 0) {
                        width = bitmap.getHeight();
                    } else {
                        width = bitmap.getWidth();
                    }
                    i10 = width;
                    if (i16 % 180 != 0) {
                        height = bitmap.getWidth();
                    } else {
                        height = bitmap.getHeight();
                    }
                    i11 = height;
                    bArr2 = bArrCopyOfRange;
                    bitmapM = m(bitmap, z9, str, f2, i16, z2, z3);
                    if (rectF != null) {
                        i12 = i10;
                        i13 = 16;
                        if (!bitmapM.isMutable()) {
                            Bitmap bitmapCopy3 = bitmapM.copy(Bitmap.Config.ARGB_8888, true);
                            bitmapM.recycle();
                            bitmapM = bitmapCopy3;
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.38f);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (j) {
                            bitmapC = bitmapM;
                        } else {
                            bitmapC = bitmapM;
                        }
                        if (z) {
                            b(bitmapC, z4);
                        }
                        if (i2 > 0) {
                            o(bitmapC, i2, z4);
                        }
                        if (z15) {
                            a(bitmapC, i3);
                        }
                        if (z16) {
                            width3 = bitmapC.getWidth();
                            height3 = bitmapC.getHeight();
                            if (width3 > i13) {
                                if (i4 == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                iMin2 = Math.min(height3, 128);
                                iArr3 = new int[width3 * iMin2];
                                fMax = 1.0f / Math.max(1.0f, width3 - 1);
                                fMax2 = 1.0f / Math.max(1.0f, height3 - 1);
                                while (i15 < height3) {
                                    int iMin7 = Math.min(iMin2, height3 - i15);
                                    bitmapC.getPixels(iArr3, 0, width3, 0, i15, width3, iMin7);
                                    final int i112 = i15;
                                    final boolean z19 = z14;
                                    y(iMin7, new ck0() { // from class: vj0
                                        @Override // defpackage.ck0
                                        public final void c(int i113, int i24) {
                                            for (int i25 = i113; i25 < i24; i25++) {
                                                int i26 = i112 + i25;
                                                float f5 = 0.5f;
                                                float f6 = ((i26 * fMax2) - 0.5f) * 1.45f;
                                                float f7 = f6 * f6;
                                                int i27 = width3;
                                                int i28 = i25 * i27;
                                                int i29 = 0;
                                                while (i29 < i27) {
                                                    float f8 = ((i29 * fMax) - f5) * 1.68f;
                                                    float f9 = ((f8 * f8) + f7) - 0.16f;
                                                    boolean z110 = z19;
                                                    float fMin = 1.0f - Math.min(0.28f, Math.max(0.0f, f9 * (z110 ? 0.24f : 0.16f)));
                                                    int i210 = i28 + i29;
                                                    int[] iArr4 = iArr3;
                                                    int i211 = iArr4[i210];
                                                    float f10 = ((i211 >> 16) & 255) * 0.003921569f;
                                                    float f11 = ((i211 >> 8) & 255) * 0.003921569f;
                                                    float f12 = (i211 & 255) * 0.003921569f;
                                                    if (z110) {
                                                        float f13 = (f12 * 0.1f) + (f11 * 0.59f) + (f10 * 0.31f);
                                                        float fC = (((((z1.C(f13, 2.0f, 3.0f, f13 * f13) * 0.42f) + (f13 * 0.58f)) - 0.5f) * 1.16f) + 0.5f) * fMin;
                                                        int i212 = fk0.i((((1.0f - (Math.abs(fC - 0.5f) * 1.2f)) * (((((73856093 * i29) ^ (19349663 * i26)) & 65535) / 65535.0f) - 0.5f) * 0.028f) + fC) * 255.0f);
                                                        float f14 = i212;
                                                        iArr4[i210] = (i212 << 8) | (fk0.i(0.992f * f14) << 16) | (i211 & (-16777216)) | fk0.i(f14 * 1.012f);
                                                    } else {
                                                        float f15 = (f12 * 0.0722f) + (f11 * 0.7152f) + (f10 * 0.2126f);
                                                        float fC2 = f15 > 1.0E-4f ? ((z1.C(f15, 2.0f, 3.0f, f15 * f15) * 0.26f) + (0.74f * f15)) / f15 : 1.0f;
                                                        float f16 = f10 * fC2;
                                                        float f17 = f11 * fC2;
                                                        float f18 = f12 * fC2;
                                                        float f19 = (0.0722f * f18) + (0.7152f * f17) + (0.2126f * f16);
                                                        float fMax3 = Math.max(f16, Math.max(f17, f18));
                                                        float fMin2 = ((1.0f - ((fMax3 > 1.0E-4f ? (fMax3 - Math.min(f16, Math.min(f17, f18))) / fMax3 : 0.0f) * 0.75f)) * 0.14f) + 1.0f;
                                                        iArr4[i210] = (fk0.i((((((f16 - f19) * fMin2) + f19) * 1.015f) * fMin) * 255.0f) << 16) | (i211 & (-16777216)) | (fk0.i((((((f17 - f19) * fMin2) + f19) * 1.004f) * fMin) * 255.0f) << 8) | fk0.i((((f18 - f19) * fMin2) + f19) * 0.988f * fMin * 255.0f);
                                                    }
                                                    i29++;
                                                    f5 = 0.5f;
                                                    this = this;
                                                    i26 = i26;
                                                }
                                            }
                                        }
                                    });
                                    bitmapC.setPixels(iArr3, 0, width3, 0, i15, width3, iMin7);
                                }
                            }
                        }
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (ng0Var != null) {
                            ng0Var.b(0.62f);
                        }
                        if (z8) {
                            int i113 = i12;
                            uf.a(bitmapC, Math.max(0.0f, Math.min(1.0f, ((tfVar.a * i113) - ((i113 - bitmapC.getWidth()) * 0.5f)) / bitmapC.getWidth())), Math.max(0.0f, Math.min(1.0f, ((tfVar.b * i11) - ((i11 - bitmapC.getHeight()) * 0.5f)) / bitmapC.getHeight())), tfVar.c, tfVar.d, tfVar.e, tfVar.f, tfVar.g);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.76f);
                        }
                        if (z4) {
                            ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                        } else {
                            ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                        }
                        jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        if (!z10) {
                            if (z10) {
                                wg1.i(bitmapC, vg1Var);
                            }
                        } else if (z10) {
                            wg1.i(bitmapC, vg1Var);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.88f);
                        }
                        jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        if (!z2) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z2) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z2) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z12) {
                            width2 = bitmapC.getWidth();
                            height2 = bitmapC.getHeight();
                            if (width2 > 0) {
                                iMin = Math.min(height2, 128);
                                iArr2 = new int[width2 * iMin];
                                i14 = 0;
                                while (i14 < height2) {
                                    long j5 = jElapsedRealtime3;
                                    int iMin8 = Math.min(iMin, height2 - i14);
                                    bitmapC.getPixels(iArr2, 0, width2, 0, i14, width2, iMin8);
                                    y(iMin8, new f10(width2, iArr2));
                                    bitmapC.setPixels(iArr2, 0, width2, 0, i14, width2, iMin8);
                                    i14 += iMin;
                                    jElapsedRealtime3 = j5;
                                }
                            }
                        }
                        j2 = jElapsedRealtime3;
                        if (z11) {
                            if (Build.VERSION.SDK_INT >= 34) {
                                zHasGainmap = false;
                            } else {
                                zHasGainmap = false;
                            }
                            if (!zHasGainmap) {
                                if (z12) {
                                    f4 = 3.1f;
                                } else {
                                    f4 = 2.5f;
                                }
                                d(bitmapC, f4);
                            }
                        } else if (!z2) {
                            if (bitmapC.hasGainmap()) {
                                bitmapC.setGainmap(null);
                            }
                        }
                        if (z13) {
                            bArrF = null;
                        } else {
                            bArrF = null;
                        }
                        if (bArrF != null) {
                            if (bArrF.length >= 1024) {
                                bitmapC.recycle();
                                long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                                StringBuilder sb3 = new StringBuilder();
                                bitmap = bitmapC;
                                sb3.append("PostProc HEIF grade=");
                                sb3.append(jElapsedRealtime2 - jElapsedRealtime);
                                sb3.append("ms wm=");
                                sb3.append(jElapsedRealtime4 - j2);
                                sb3.append("ms enc=");
                                sb3.append(jElapsedRealtime7 - jElapsedRealtime4);
                                sb3.append("ms (");
                                sb3.append(bArrF.length);
                                sb3.append("B)");
                                Log.i("SmoothCam", sb3.toString());
                                return bArrF;
                            }
                        }
                        bitmap2 = bitmapC;
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(1048576);
                        bitmap3 = bitmap2;
                        bitmap3.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream3);
                        bitmap3.recycle();
                        byteArray = byteArrayOutputStream3.toByteArray();
                        Log.i("SmoothCam", "PostProc grade=" + (jElapsedRealtime2 - jElapsedRealtime) + "ms wm=" + (jElapsedRealtime4 - j2) + "ms enc=" + (SystemClock.elapsedRealtime() - jElapsedRealtime4) + "ms (" + byteArray.length + "B)");
                        if (bArr2 != null) {
                            return byteArray;
                        }
                        return byteArray;
                    }
                    try {
                        if (rectF.width() > 0.12f || rectF.height() <= 0.12f || (rectF.width() >= 0.98f && rectF.height() >= 0.98f)) {
                            i12 = i10;
                            i13 = 16;
                        } else {
                            float f5 = rectF.left;
                            float f6 = rectF.top;
                            float f7 = rectF.right;
                            float f8 = rectF.bottom;
                            int width4 = bitmapM.getWidth();
                            int height4 = bitmapM.getHeight();
                            float f9 = width4;
                            i12 = i10;
                            int iMax = Math.max(0, Math.min(width4 - 16, Math.round(f5 * f9)));
                            float f10 = height4;
                            int iMax2 = Math.max(0, Math.min(height4 - 16, Math.round(f6 * f10)));
                            int iMin9 = Math.min(width4 - iMax, Math.round((f7 - f5) * f9));
                            i13 = 16;
                            int iMax3 = Math.max(16, iMin9);
                            int iMax4 = Math.max(16, Math.min(height4 - iMax2, Math.round((f8 - f6) * f10)));
                            if ((iMax3 < width4 || iMax4 < height4) && (bitmapCreateBitmap = Bitmap.createBitmap(bitmapM, iMax, iMax2, iMax3, iMax4)) != null && bitmapCreateBitmap != bitmapM) {
                                bitmapM.recycle();
                                bitmapM = bitmapCreateBitmap;
                            }
                        }
                        if (!bitmapM.isMutable() && (z || i2 > 0 || z15 || z16 || z8 || z4 || z5 || z6 || z7 || (z10 && !vg1Var.a()))) {
                            Bitmap bitmapCopy4 = bitmapM.copy(Bitmap.Config.ARGB_8888, true);
                            bitmapM.recycle();
                            bitmapM = bitmapCopy4;
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.38f);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (j || i5 <= 0 || (bitmapC = c(bitmapM, i5)) == null || bitmapC == bitmapM) {
                            bitmapC = bitmapM;
                        } else {
                            bitmapM.recycle();
                        }
                        if (z) {
                            try {
                                b(bitmapC, z4);
                            } catch (Throwable unused) {
                            }
                        }
                        if (i2 > 0) {
                            o(bitmapC, i2, z4);
                        }
                        if (z15) {
                            a(bitmapC, i3);
                        }
                        if (z16 && bitmapC != null && !bitmapC.isRecycled() && (i4 == 1 || i4 == 2)) {
                            width3 = bitmapC.getWidth();
                            height3 = bitmapC.getHeight();
                            if (width3 > i13 && height3 > i13) {
                                if (i4 == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                iMin2 = Math.min(height3, 128);
                                iArr3 = new int[width3 * iMin2];
                                fMax = 1.0f / Math.max(1.0f, width3 - 1);
                                fMax2 = 1.0f / Math.max(1.0f, height3 - 1);
                                while (i15 < height3) {
                                    int iMin10 = Math.min(iMin2, height3 - i15);
                                    bitmapC.getPixels(iArr3, 0, width3, 0, i15, width3, iMin10);
                                    final int i114 = i15;
                                    final boolean z110 = z14;
                                    y(iMin10, new ck0() { // from class: vj0
                                        @Override // defpackage.ck0
                                        public final void c(int i115, int i24) {
                                            for (int i25 = i115; i25 < i24; i25++) {
                                                int i26 = i114 + i25;
                                                float f11 = 0.5f;
                                                float f12 = ((i26 * fMax2) - 0.5f) * 1.45f;
                                                float f13 = f12 * f12;
                                                int i27 = width3;
                                                int i28 = i25 * i27;
                                                int i29 = 0;
                                                while (i29 < i27) {
                                                    float f14 = ((i29 * fMax) - f11) * 1.68f;
                                                    float f15 = ((f14 * f14) + f13) - 0.16f;
                                                    boolean z111 = z110;
                                                    float fMin = 1.0f - Math.min(0.28f, Math.max(0.0f, f15 * (z111 ? 0.24f : 0.16f)));
                                                    int i210 = i28 + i29;
                                                    int[] iArr4 = iArr3;
                                                    int i211 = iArr4[i210];
                                                    float f16 = ((i211 >> 16) & 255) * 0.003921569f;
                                                    float f17 = ((i211 >> 8) & 255) * 0.003921569f;
                                                    float f18 = (i211 & 255) * 0.003921569f;
                                                    if (z111) {
                                                        float f19 = (f18 * 0.1f) + (f17 * 0.59f) + (f16 * 0.31f);
                                                        float fC = (((((z1.C(f19, 2.0f, 3.0f, f19 * f19) * 0.42f) + (f19 * 0.58f)) - 0.5f) * 1.16f) + 0.5f) * fMin;
                                                        int i212 = fk0.i((((1.0f - (Math.abs(fC - 0.5f) * 1.2f)) * (((((73856093 * i29) ^ (19349663 * i26)) & 65535) / 65535.0f) - 0.5f) * 0.028f) + fC) * 255.0f);
                                                        float f110 = i212;
                                                        iArr4[i210] = (i212 << 8) | (fk0.i(0.992f * f110) << 16) | (i211 & (-16777216)) | fk0.i(f110 * 1.012f);
                                                    } else {
                                                        float f111 = (f18 * 0.0722f) + (f17 * 0.7152f) + (f16 * 0.2126f);
                                                        float fC2 = f111 > 1.0E-4f ? ((z1.C(f111, 2.0f, 3.0f, f111 * f111) * 0.26f) + (0.74f * f111)) / f111 : 1.0f;
                                                        float f112 = f16 * fC2;
                                                        float f113 = f17 * fC2;
                                                        float f114 = f18 * fC2;
                                                        float f115 = (0.0722f * f114) + (0.7152f * f113) + (0.2126f * f112);
                                                        float fMax3 = Math.max(f112, Math.max(f113, f114));
                                                        float fMin2 = ((1.0f - ((fMax3 > 1.0E-4f ? (fMax3 - Math.min(f112, Math.min(f113, f114))) / fMax3 : 0.0f) * 0.75f)) * 0.14f) + 1.0f;
                                                        iArr4[i210] = (fk0.i((((((f112 - f115) * fMin2) + f115) * 1.015f) * fMin) * 255.0f) << 16) | (i211 & (-16777216)) | (fk0.i((((((f113 - f115) * fMin2) + f115) * 1.004f) * fMin) * 255.0f) << 8) | fk0.i((((f114 - f115) * fMin2) + f115) * 0.988f * fMin * 255.0f);
                                                    }
                                                    i29++;
                                                    f11 = 0.5f;
                                                    this = this;
                                                    i26 = i26;
                                                }
                                            }
                                        }
                                    });
                                    bitmapC.setPixels(iArr3, 0, width3, 0, i15, width3, iMin10);
                                }
                            }
                        }
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (ng0Var != null) {
                            ng0Var.b(0.62f);
                        }
                        if (z8) {
                            int i115 = i12;
                            uf.a(bitmapC, Math.max(0.0f, Math.min(1.0f, ((tfVar.a * i115) - ((i115 - bitmapC.getWidth()) * 0.5f)) / bitmapC.getWidth())), Math.max(0.0f, Math.min(1.0f, ((tfVar.b * i11) - ((i11 - bitmapC.getHeight()) * 0.5f)) / bitmapC.getHeight())), tfVar.c, tfVar.d, tfVar.e, tfVar.f, tfVar.g);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.76f);
                        }
                        if (z4 || z5 || z6 || z7) {
                            ss0.b(bitmapC, te0Var, f3, i6, rs0Var);
                        }
                        jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        if (!z10 && vg1Var.a()) {
                            Bitmap bitmapA = wg1.a(bitmapC, vg1Var);
                            if (bitmapA != null && bitmapA != bitmapC) {
                                if (Build.VERSION.SDK_INT >= 34) {
                                    try {
                                        if (bitmapA.hasGainmap()) {
                                            bitmapA.setGainmap(null);
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                bitmapC.recycle();
                                bitmapC = bitmapA;
                            }
                        } else if (z10) {
                            wg1.i(bitmapC, vg1Var);
                        }
                        if (ng0Var != null) {
                            ng0Var.b(0.88f);
                        }
                        try {
                            jElapsedRealtime4 = SystemClock.elapsedRealtime();
                            if (!z2 && i && yh.u()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z2 || !g) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (z2 || z11 || !(h || z12)) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (z12 && bitmapC != null && !bitmapC.isRecycled()) {
                                width2 = bitmapC.getWidth();
                                height2 = bitmapC.getHeight();
                                if (width2 > 0 && height2 > 0) {
                                    iMin = Math.min(height2, 128);
                                    iArr2 = new int[width2 * iMin];
                                    i14 = 0;
                                    while (i14 < height2) {
                                        long j6 = jElapsedRealtime3;
                                        int iMin11 = Math.min(iMin, height2 - i14);
                                        bitmapC.getPixels(iArr2, 0, width2, 0, i14, width2, iMin11);
                                        y(iMin11, new f10(width2, iArr2));
                                        bitmapC.setPixels(iArr2, 0, width2, 0, i14, width2, iMin11);
                                        i14 += iMin;
                                        jElapsedRealtime3 = j6;
                                    }
                                }
                            }
                            j2 = jElapsedRealtime3;
                            if (z11) {
                                if (Build.VERSION.SDK_INT >= 34 || bitmapC == null) {
                                    zHasGainmap = false;
                                } else {
                                    try {
                                        zHasGainmap = bitmapC.hasGainmap();
                                    } catch (Throwable unused3) {
                                        zHasGainmap = false;
                                    }
                                }
                                if (!zHasGainmap) {
                                    if (z12) {
                                        f4 = 3.1f;
                                    } else {
                                        f4 = 2.5f;
                                    }
                                    d(bitmapC, f4);
                                }
                            } else if (!z2 && Build.VERSION.SDK_INT >= 34 && bitmapC != null) {
                                try {
                                    if (bitmapC.hasGainmap()) {
                                        bitmapC.setGainmap(null);
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            if (z13 || l == null || !yh.p()) {
                                bArrF = null;
                            } else {
                                bArrF = yh.f(l, bitmapC, z12);
                            }
                            if (bArrF != null) {
                                try {
                                    if (bArrF.length >= 1024) {
                                        bitmapC.recycle();
                                        long jElapsedRealtime8 = SystemClock.elapsedRealtime();
                                        StringBuilder sb4 = new StringBuilder();
                                        bitmap = bitmapC;
                                        sb4.append("PostProc HEIF grade=");
                                        sb4.append(jElapsedRealtime2 - jElapsedRealtime);
                                        sb4.append("ms wm=");
                                        sb4.append(jElapsedRealtime4 - j2);
                                        sb4.append("ms enc=");
                                        sb4.append(jElapsedRealtime8 - jElapsedRealtime4);
                                        sb4.append("ms (");
                                        sb4.append(bArrF.length);
                                        sb4.append("B)");
                                        Log.i("SmoothCam", sb4.toString());
                                        return bArrF;
                                    }
                                } catch (Throwable unused5) {
                                }
                            }
                            bitmap2 = bitmapC;
                            try {
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream(1048576);
                                bitmap3 = bitmap2;
                                try {
                                    bitmap3.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream4);
                                    bitmap3.recycle();
                                    byteArray = byteArrayOutputStream4.toByteArray();
                                    Log.i("SmoothCam", "PostProc grade=" + (jElapsedRealtime2 - jElapsedRealtime) + "ms wm=" + (jElapsedRealtime4 - j2) + "ms enc=" + (SystemClock.elapsedRealtime() - jElapsedRealtime4) + "ms (" + byteArray.length + "B)");
                                    if (bArr2 != null || byteArray.length < 4) {
                                        return byteArray;
                                    }
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream(byteArray.length + bArr2.length);
                                        try {
                                            byteArrayOutputStream5.write(byteArray, 0, 2);
                                            byteArrayOutputStream5.write(bArr2);
                                            byteArrayOutputStream5.write(byteArray, 2, byteArray.length - 2);
                                            byte[] byteArray2 = byteArrayOutputStream5.toByteArray();
                                            byteArrayOutputStream5.close();
                                            return byteArray2;
                                        } catch (Throwable th) {
                                            try {
                                                byteArrayOutputStream5.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    } catch (Exception unused6) {
                                        return byteArray;
                                    }
                                } catch (Throwable unused7) {
                                    bitmapC = bitmap3;
                                    if (bitmapC != null) {
                                        try {
                                            bitmapC.recycle();
                                        } catch (Exception unused8) {
                                        }
                                    }
                                    return null;
                                }
                            } catch (Throwable unused9) {
                                bitmap3 = bitmap2;
                            }
                        } catch (Throwable unused10) {
                        }
                    } catch (Throwable unused11) {
                        bitmapC = bitmapM;
                    }
                } catch (Throwable unused12) {
                    bitmapC = bitmap;
                }
                if (bitmapC != null) {
                    bitmapC.recycle();
                }
                return null;
            }

            /* JADX WARN: Code duplicated, block: B:120:0x0164  */
            /* JADX WARN: Code duplicated, block: B:123:0x016a A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:126:0x0181  */
            /* JADX WARN: Code duplicated, block: B:127:0x0184  */
            /* JADX WARN: Code duplicated, block: B:131:0x0191  */
            /* JADX WARN: Code duplicated, block: B:132:0x0194 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:134:0x019a A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:135:0x01a1 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:137:0x01a9  */
            /* JADX WARN: Code duplicated, block: B:138:0x01ad A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:140:0x01b3  */
            /* JADX WARN: Code duplicated, block: B:141:0x01b7  */
            /* JADX WARN: Code duplicated, block: B:143:0x01bc A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:121:0x0166, B:123:0x016a, B:129:0x0189, B:143:0x01bc, B:145:0x01c2, B:132:0x0194, B:134:0x019a, B:135:0x01a1, B:138:0x01ad), top: B:200:0x0166 }] */
            /* JADX WARN: Code duplicated, block: B:149:0x01cf A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:163:0x01f1 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:179:0x024a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:180:0x024b A[Catch: all -> 0x012c, TryCatch #4 {all -> 0x012c, blocks: (B:115:0x0128, B:118:0x0131, B:170:0x021e, B:177:0x0230, B:180:0x024b, B:182:0x0257), top: B:202:0x0128 }] */
            /* JADX WARN: Code duplicated, block: B:182:0x0257 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #4 {all -> 0x012c, blocks: (B:115:0x0128, B:118:0x0131, B:170:0x021e, B:177:0x0230, B:180:0x024b, B:182:0x0257), top: B:202:0x0128 }] */
            /* JADX WARN: Code duplicated, block: B:184:0x025c  */
            /* JADX WARN: Code duplicated, block: B:189:0x0291  */
            /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
            public static byte[] u(byte[] bArr, boolean z, String str, float f2, boolean z2, int i2, vg1 vg1Var, tf tfVar, int i3, te0 te0Var, float f3, boolean z3, int i4, rs0 rs0Var, dk0 dk0Var, ng0 ng0Var) {
                BitmapFactory.Options options;
                int i5;
                long jMax;
                long jMaxMemory;
                int i6;
                String str2;
                String str3;
                float fMax;
                float fMax2;
                String str4;
                Bitmap bitmapDecodeByteArray;
                o20 o20VarI;
                int i7;
                byte[] bArrT;
                int i8;
                String str5 = "Full-Res heap guard (";
                int i9 = dk0Var.a;
                int i10 = z2 ? 0 : dk0Var.b;
                RectF rectF = (RectF) dk0Var.d;
                int i11 = dk0Var.c;
                boolean z4 = i9 == 1 || i9 == 2;
                boolean z5 = i10 == 1 || i10 == 2;
                int i12 = !z ? i4 : 0;
                tf tfVar2 = z2 ? null : tfVar;
                int iE = ss0.e(i3);
                boolean z6 = te0Var != null && f3 > 0.001f;
                boolean z7 = iE != 0;
                boolean z8 = rs0Var.a || rs0Var.c;
                boolean z9 = rs0Var.b;
                boolean z10 = tfVar2 != null;
                int i13 = i10;
                boolean z11 = "4:3".equals(str) || "16:9".equals(str) || "1:1".equals(str) || "Full".equals(str) || "65:24".equals(str);
                boolean z12 = vg1Var != null;
                int[] iArrX = x(bArr, i2);
                boolean z13 = iArrX[0] != 0;
                if (!yh.isSealIntact()) {
                    return bArr;
                }
                boolean z14 = !z2 && i && yh.u();
                boolean z15 = !z2 && g;
                boolean z16 = (z2 || z14 || (!h && !z15) || !yh.p()) ? false : true;
                if (!z && i12 <= 0 && !z4 && !z5 && !z11 && rectF == null && !z12 && !z13 && !z3 && !z10 && !z7 && !z6 && !z8 && !z9 && ((!j || i11 <= 0) && !z14 && !z15 && !z16)) {
                    if (ng0Var != null) {
                        ng0Var.b(0.95f);
                    }
                    return bArr;
                }
                String str6 = "SmoothCam";
                if (ng0Var == null) {
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    i5 = i12;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    jMax = ((long) Math.max(0, options.outWidth)) * ((long) Math.max(0, options.outHeight)) * 4;
                    jMaxMemory = Runtime.getRuntime().maxMemory();
                    i6 = options.outWidth;
                    if (i6 > 0) {
                        str2 = "SmoothCam";
                        i8 = options.outHeight;
                        if (i8 > 0) {
                            str5 = "Full-Res heap guard (";
                            fMax = Math.max(i6, i8) / Math.min(options.outWidth, options.outHeight);
                        }
                        fMax2 = 1.0f;
                        if (!"1:1".equals(str)) {
                            if ("Full".equals(str)) {
                                fMax2 = Math.max(1.0f, f2);
                            } else if ("16:9".equals(str)) {
                                fMax2 = 1.7777778f;
                            } else if ("65:24".equals(str)) {
                                fMax2 = 2.7083333f;
                            } else {
                                fMax2 = 1.3333334f;
                            }
                        }
                        if (z11) {
                        }
                        if (jMax > ((long) (jMaxMemory * 0.56d))) {
                        }
                        str4 = str2;
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inMutable = true;
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
                        if (bitmapDecodeByteArray == null) {
                            return bArr;
                        }
                        o20VarI = rs.i(p20.a);
                        if (o20VarI.b()) {
                            i7 = o20VarI.u;
                        } else {
                            i7 = 95;
                        }
                        str3 = str4;
                        bArrT = t(bitmapDecodeByteArray, bArr, iArrX, z, i5, i9, i13, rectF, i11, str, f2, z2, vg1Var, tfVar2, iE, te0Var, f3, z3, z6, z7, z8, z9, rs0Var, z10, z11, z12, i7, ng0Var);
                        if (bArrT != null) {
                            return bArrT;
                        }
                        return bArr;
                    }
                    str2 = "SmoothCam";
                    fMax = 0.0f;
                    fMax2 = 1.0f;
                    if (!"1:1".equals(str)) {
                        if ("Full".equals(str)) {
                            fMax2 = Math.max(1.0f, f2);
                        } else if ("16:9".equals(str)) {
                            fMax2 = 1.7777778f;
                        } else if ("65:24".equals(str)) {
                            fMax2 = 2.7083333f;
                        } else {
                            fMax2 = 1.3333334f;
                        }
                    }
                    if (z11) {
                    }
                    if (jMax > ((long) (jMaxMemory * 0.56d))) {
                    }
                    str4 = str2;
                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                    options3.inMutable = true;
                    options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options3);
                    if (bitmapDecodeByteArray == null) {
                        return bArr;
                    }
                    o20VarI = rs.i(p20.a);
                    if (o20VarI.b()) {
                        i7 = o20VarI.u;
                    } else {
                        i7 = 95;
                    }
                    str3 = str4;
                    bArrT = t(bitmapDecodeByteArray, bArr, iArrX, z, i5, i9, i13, rectF, i11, str, f2, z2, vg1Var, tfVar2, iE, te0Var, f3, z3, z6, z7, z8, z9, rs0Var, z10, z11, z12, i7, ng0Var);
                    if (bArrT != null) {
                        return bArrT;
                    }
                    return bArr;
                }
                try {
                    ng0Var.b(0.22f);
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    i5 = i12;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    jMax = ((long) Math.max(0, options.outWidth)) * ((long) Math.max(0, options.outHeight)) * 4;
                    jMaxMemory = Runtime.getRuntime().maxMemory();
                    i6 = options.outWidth;
                    if (i6 > 0) {
                        str2 = "SmoothCam";
                        try {
                            i8 = options.outHeight;
                            if (i8 > 0) {
                                str5 = "Full-Res heap guard (";
                                fMax = Math.max(i6, i8) / Math.min(options.outWidth, options.outHeight);
                            }
                            fMax2 = 1.0f;
                            if (!"1:1".equals(str)) {
                                if ("Full".equals(str)) {
                                    fMax2 = Math.max(1.0f, f2);
                                } else if ("16:9".equals(str)) {
                                    fMax2 = 1.7777778f;
                                } else if ("65:24".equals(str)) {
                                    fMax2 = 2.7083333f;
                                } else {
                                    fMax2 = 1.3333334f;
                                }
                            }
                            boolean z17 = (!z11 && ("65:24".equals(str) || Math.abs(fMax - fMax2) > 0.025f)) || z5 || rectF != null || z12 || z10 || z6 || z7 || z8 || z9 || z3;
                            if (jMax > ((long) (jMaxMemory * 0.56d)) || z17) {
                                str4 = str2;
                                BitmapFactory.Options options4 = new BitmapFactory.Options();
                                options4.inMutable = true;
                                options4.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options4);
                                if (bitmapDecodeByteArray == null) {
                                    return bArr;
                                }
                                o20VarI = rs.i(p20.a);
                                if (o20VarI.b()) {
                                    i7 = o20VarI.u;
                                } else {
                                    i7 = 95;
                                }
                                str3 = str4;
                                try {
                                    bArrT = t(bitmapDecodeByteArray, bArr, iArrX, z, i5, i9, i13, rectF, i11, str, f2, z2, vg1Var, tfVar2, iE, te0Var, f3, z3, z6, z7, z8, z9, rs0Var, z10, z11, z12, i7, ng0Var);
                                    if (bArrT != null) {
                                        return bArrT;
                                    }
                                    return bArr;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } else {
                                try {
                                    str6 = str2;
                                    try {
                                        Log.i(str6, str5 + options.outWidth + "x" + options.outHeight + "): keeping native full-sensor JPEG");
                                        if (ng0Var != null) {
                                            ng0Var.b(0.95f);
                                        }
                                        return bArr;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str3 = str6;
                                        Log.w(str3, "processCapturedPhoto fallback to raw JPEG", th);
                                        return bArr;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str6 = str2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = str2;
                        }
                    } else {
                        str2 = "SmoothCam";
                    }
                    fMax = 0.0f;
                    fMax2 = 1.0f;
                    if (!"1:1".equals(str)) {
                        if ("Full".equals(str)) {
                            fMax2 = Math.max(1.0f, f2);
                        } else if ("16:9".equals(str)) {
                            fMax2 = 1.7777778f;
                        } else if ("65:24".equals(str)) {
                            fMax2 = 2.7083333f;
                        } else {
                            fMax2 = 1.3333334f;
                        }
                    }
                    if (z11) {
                    }
                    if (jMax > ((long) (jMaxMemory * 0.56d))) {
                    }
                    str4 = str2;
                    BitmapFactory.Options options5 = new BitmapFactory.Options();
                    options5.inMutable = true;
                    options5.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options5);
                    if (bitmapDecodeByteArray == null) {
                        return bArr;
                    }
                    o20VarI = rs.i(p20.a);
                    if (o20VarI.b()) {
                        i7 = o20VarI.u;
                    } else {
                        i7 = 95;
                    }
                    str3 = str4;
                    bArrT = t(bitmapDecodeByteArray, bArr, iArrX, z, i5, i9, i13, rectF, i11, str, f2, z2, vg1Var, tfVar2, iE, te0Var, f3, z3, z6, z7, z8, z9, rs0Var, z10, z11, z12, i7, ng0Var);
                    if (bArrT != null) {
                        return bArrT;
                    }
                    return bArr;
                } catch (Throwable th5) {
                    th = th5;
                    str3 = str6;
                    Log.w(str3, "processCapturedPhoto fallback to raw JPEG", th);
                    return bArr;
                }
                Log.w(str3, "processCapturedPhoto fallback to raw JPEG", th);
                return bArr;
            }

            public static int v(byte[] bArr, int i2, boolean z) {
                int i3;
                int i4;
                if (z) {
                    i3 = bArr[i2] & 255;
                    i4 = (bArr[i2 + 1] & 255) << 8;
                } else {
                    i3 = (bArr[i2] & 255) << 8;
                    i4 = bArr[i2 + 1] & 255;
                }
                return i4 | i3;
            }

            public static byte[] w(File file) {
                if (file.exists() && file.length() > 0) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                            try {
                                byte[] bArr = new byte[16384];
                                while (true) {
                                    int i2 = fileInputStream.read(bArr);
                                    if (i2 <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        fileInputStream.close();
                                        return byteArray;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            fileInputStream.close();
                            throw th4;
                        }
                    } catch (Exception unused) {
                    }
                }
                return null;
            }

            public static int[] x(byte[] bArr, int i2) {
                int attributeInt;
                int i3;
                int i4 = ((i2 % 360) + 360) % 360;
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        attributeInt = new ExifInterface(byteArrayInputStream).getAttributeInt("Orientation", 0);
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    attributeInt = 0;
                }
                if (attributeInt == 6) {
                    return new int[]{90, 1};
                }
                if (attributeInt == 3) {
                    return new int[]{180, 1};
                }
                if (attributeInt == 8) {
                    return new int[]{270, 1};
                }
                if (attributeInt != 1 && attributeInt != 0) {
                    return new int[]{0, 1};
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                int i5 = options.outWidth;
                if (i5 <= 0 || (i3 = options.outHeight) <= 0 || i4 == 0) {
                    return new int[]{0, 1};
                }
                return ((i4 == 90 || i4 == 270) && i5 > i3) ? new int[]{i4, 0} : new int[]{0, 1};
            }

            public static void y(int i2, ck0 ck0Var) {
                if (i2 <= 0) {
                    return;
                }
                if (i2 >= 128) {
                    int i3 = b;
                    if (i3 > 1) {
                        int iMin = Math.min(i3, i2);
                        CountDownLatch countDownLatch = new CountDownLatch(iMin - 1);
                        int i4 = ((i2 + iMin) - 1) / iMin;
                        AtomicReference atomicReference = new AtomicReference();
                        for (int i5 = 1; i5 < iMin; i5++) {
                            int i6 = i5 * i4;
                            c.execute(new hy(i6, Math.min(i2, i6 + i4), atomicReference, ck0Var, countDownLatch));
                        }
                        try {
                            ck0Var.c(0, Math.min(i2, i4));
                        } catch (Throwable th) {
                            while (!atomicReference.compareAndSet(null, th) && atomicReference.get() == null) {
                            }
                        }
                        try {
                            countDownLatch.await();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                        Throwable th2 = (Throwable) atomicReference.get();
                        if (th2 != null) {
                            if (th2 instanceof RuntimeException) {
                                throw ((RuntimeException) th2);
                            }
                            if (!(th2 instanceof Error)) {
                                throw new RuntimeException(th2);
                            }
                            throw ((Error) th2);
                        }
                        return;
                    }
                }
                ck0Var.c(0, i2);
            }

            public static void z(boolean z) {
                a = z;
            }
        }
