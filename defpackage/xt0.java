package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;

/* JADX INFO: loaded from: classes.dex */
public abstract class xt0 {
    public static Interpreter b = null;
    public static volatile boolean c = false;
    public static volatile boolean d = false;
    public static int e = 256;
    public static int f = 256;
    public static int g = 256;
    public static int h = 256;
    public static int i = 6;
    public static ByteBuffer k;
    public static ByteBuffer l;
    public static FloatBuffer m;
    public static FloatBuffer n;
    public static float[] o;
    public static float[] p;
    public static final Object a = new Object();
    public static DataType j = DataType.FLOAT32;
    public static final float[] q = new float[256];

    static {
        for (int i2 = 0; i2 < 256; i2++) {
            q[i2] = (i2 - 127.5f) * 0.007843138f;
        }
    }

    public static boolean a(Context context) {
        boolean z = false;
        if (c) {
            return d && b != null;
        }
        synchronized (a) {
            try {
                if (c) {
                    if (d && b != null) {
                        z = true;
                    }
                    return z;
                }
                c = true;
                if (context == null || !yh.hasSupportedTfliteAbi()) {
                    return false;
                }
                try {
                    AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("selfie_multiclass_256x256.tflite");
                    try {
                        FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
                        try {
                            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                            fileInputStream.close();
                            try {
                                assetFileDescriptorOpenFd.close();
                            } catch (Exception unused) {
                            }
                            Interpreter.Options options = new Interpreter.Options();
                            int iMax = Math.max(2, Math.min(4, Runtime.getRuntime().availableProcessors() - 1));
                            options.setNumThreads(iMax);
                            try {
                                options.setUseXNNPACK(true);
                            } catch (Throwable unused2) {
                            }
                            Interpreter interpreter = new Interpreter(map, options);
                            Tensor inputTensor = interpreter.getInputTensor(0);
                            Tensor outputTensor = interpreter.getOutputTensor(0);
                            int[] iArrShape = inputTensor.shape();
                            int[] iArrShape2 = outputTensor.shape();
                            DataType dataType = inputTensor.dataType();
                            j = dataType;
                            if (iArrShape.length == 4) {
                                e = iArrShape[1];
                                f = iArrShape[2];
                            }
                            if (iArrShape2.length == 4) {
                                g = iArrShape2[1];
                                h = iArrShape2[2];
                                i = iArrShape2[3];
                            }
                            int i2 = f * e * 3;
                            DataType dataType2 = DataType.UINT8;
                            int i3 = i2 * (dataType == dataType2 ? 1 : 4);
                            int i4 = h * g * i * 4;
                            k = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                            l = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
                            if (j != dataType2) {
                                m = k.asFloatBuffer();
                                o = new float[f * e * 3];
                            }
                            n = l.asFloatBuffer();
                            p = new float[h * g * i];
                            b = interpreter;
                            d = true;
                            Log.i("PortraitMattingAI", "Loaded MediaPipe Portrait AI (" + f + "x" + e + " -> " + h + "x" + g + "x" + i + ", threads=" + iMax + ")");
                            return true;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Exception unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    Log.w("PortraitMattingAI", "Portrait AI model unavailable: " + th4.getMessage());
                    d = false;
                    return false;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public static v1 b(Context context, int[] iArr, int i2, int i3, float f2, float f3, float[] fArr) {
        float f4;
        int i4;
        float f5;
        int i5;
        int i6;
        boolean z;
        float[] fArr2;
        boolean z2;
        float f6;
        float fC;
        float f7;
        float f8;
        float fMax;
        float f9;
        float fMax2;
        int i7 = i2;
        int i8 = i3;
        if (i7 < 16 || i8 < 16 || !a(context)) {
            return null;
        }
        synchronized (a) {
            Interpreter interpreter = b;
            if (interpreter == null) {
                return null;
            }
            try {
                float f10 = i7;
                float f11 = i8;
                float fMin = Math.min(f / f10, e / f11);
                int iMax = Math.max(1, Math.round(f10 * fMin));
                int iMax2 = Math.max(1, Math.round(f11 * fMin));
                int i9 = (f - iMax) / 2;
                int i10 = (e - iMax2) / 2;
                float fMax3 = 1.0f / Math.max(1.0E-5f, fMin);
                k.rewind();
                int i11 = 0;
                if (j == DataType.UINT8) {
                    int i12 = 0;
                    while (i12 < e) {
                        int iMax3 = Math.max(i11, Math.min(i8 - 1, (int) (((i12 - i10) + 0.5f) * fMax3))) * i7;
                        int i13 = (i12 < i10 || i12 >= i10 + iMax2) ? i11 : 1;
                        while (i11 < f) {
                            if (i13 == 0 || i11 < i9 || i11 >= i9 + iMax) {
                                k.put((byte) 0).put((byte) 0).put((byte) 0);
                            } else {
                                int i14 = iArr[Math.max(0, Math.min(i7 - 1, (int) (((i11 - i9) + 0.5f) * fMax3))) + iMax3];
                                k.put((byte) ((i14 >> 16) & 255)).put((byte) ((i14 >> 8) & 255)).put((byte) (i14 & 255));
                            }
                            i11++;
                            i13 = i13;
                            iMax3 = iMax3;
                            f10 = f10;
                        }
                        i12++;
                        i11 = 0;
                    }
                    f4 = f10;
                    k.rewind();
                    i4 = iMax;
                    f5 = f11;
                    i5 = iMax2;
                    i6 = i10;
                } else {
                    f4 = f10;
                    float[] fArr3 = o;
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < e) {
                        float f12 = (((i15 - i10) + 0.5f) * fMax3) - 0.5f;
                        int i17 = i8 - 1;
                        float[] fArr4 = fArr3;
                        int iMax4 = Math.max(0, Math.min(i17, (int) Math.floor(f12)));
                        int iMin = Math.min(i17, iMax4 + 1);
                        float fMax4 = Math.max(0.0f, Math.min(1.0f, f12 - iMax4));
                        int i18 = iMax4 * i7;
                        int i19 = iMin * i7;
                        boolean z3 = i15 >= i10 && i15 < i10 + iMax2;
                        float f13 = f11;
                        int i20 = iMax2;
                        int i21 = 0;
                        while (i21 < f) {
                            if (!z3 || i21 < i9 || i21 >= i9 + iMax) {
                                fArr4[i16] = 0.0f;
                                int i22 = i16 + 2;
                                fArr4[i16 + 1] = 0.0f;
                                i16 += 3;
                                fArr4[i22] = 0.0f;
                            } else {
                                float f14 = (((i21 - i9) + 0.5f) * fMax3) - 0.5f;
                                int i23 = i7 - 1;
                                int iMax5 = Math.max(0, Math.min(i23, (int) Math.floor(f14)));
                                int iMin2 = Math.min(i23, iMax5 + 1);
                                float fMax5 = Math.max(0.0f, Math.min(1.0f, f14 - iMax5));
                                int i24 = iArr[i18 + iMax5];
                                int i25 = iArr[i18 + iMin2];
                                int i26 = iArr[iMax5 + i19];
                                int i27 = iArr[iMin2 + i19];
                                float f15 = 1.0f - fMax5;
                                float f16 = 1.0f - fMax4;
                                float f17 = f15 * f16;
                                float f18 = f16 * fMax5;
                                float f19 = f15 * fMax4;
                                float f20 = fMax5 * fMax4;
                                float[] fArr5 = q;
                                fArr4[i16] = fArr5[Math.max(0, Math.min(255, (int) ((((i27 >> 16) & 255) * f20) + (((i26 >> 16) & 255) * f19) + (((i25 >> 16) & 255) * f18) + (((i24 >> 16) & 255) * f17) + 0.5f)))];
                                int i28 = i16 + 2;
                                fArr4[i16 + 1] = fArr5[Math.max(0, Math.min(255, (int) ((((i27 >> 8) & 255) * f20) + (((i26 >> 8) & 255) * f19) + (((i25 >> 8) & 255) * f18) + (((i24 >> 8) & 255) * f17) + 0.5f)))];
                                i16 += 3;
                                fArr4[i28] = fArr5[Math.max(0, Math.min(255, (int) (((i27 & 255) * f20) + ((i26 & 255) * f19) + ((i25 & 255) * f18) + ((i24 & 255) * f17) + 0.5f)))];
                            }
                            i21++;
                            i7 = i2;
                            iMax = iMax;
                            fMax3 = fMax3;
                            i10 = i10;
                            z3 = z3;
                            i18 = i18;
                            i19 = i19;
                            fMax4 = fMax4;
                        }
                        i15++;
                        i7 = i2;
                        i8 = i3;
                        fArr3 = fArr4;
                        f11 = f13;
                        iMax2 = i20;
                    }
                    i4 = iMax;
                    f5 = f11;
                    i5 = iMax2;
                    i6 = i10;
                    m.rewind();
                    m.put(fArr3);
                }
                l.rewind();
                interpreter.run(k, l);
                n.rewind();
                n.get(p);
                int i29 = i;
                int i30 = 2;
                if (i29 >= 2) {
                    int i31 = g / 2;
                    int i32 = h;
                    int i33 = ((i31 * i32) + (i32 / 2)) * i29;
                    float f21 = 0.0f;
                    int i34 = 0;
                    while (true) {
                        if (i34 >= i) {
                            z = true;
                            break;
                        }
                        float f22 = p[i33 + i34];
                        if (f22 >= -0.02f && f22 <= 1.02f) {
                            f21 += f22;
                            i34++;
                        }
                        z = false;
                        break;
                    }
                    if (z && Math.abs(f21 - 1.0f) > 0.05f) {
                        z = false;
                    }
                } else {
                    z = true;
                }
                int i35 = h * g;
                float[] fArr6 = new float[i35];
                float[] fArr7 = new float[i35];
                float[] fArr8 = new float[i35];
                int i36 = 0;
                while (i36 < i35) {
                    int i37 = i;
                    int i38 = i36 * i37;
                    if (i37 == 1) {
                        fMax2 = p[i38];
                        if (fMax2 < 0.0f || fMax2 > 1.0f) {
                            fMax2 = 1.0f / (((float) Math.exp(-fMax2)) + 1.0f);
                        }
                        fMax = 1.0f - fMax2;
                        f7 = 1.0f;
                        f9 = 0.0f;
                    } else {
                        if (z) {
                            fMax = Math.max(0.0f, Math.min(1.0f, p[i38]));
                            float fMax6 = i > 1 ? Math.max(0.0f, Math.min(1.0f, p[i38 + 1])) : 0.0f;
                            f9 = fMax6;
                            fMax2 = Math.max(0.0f, Math.min(1.0f, (1.0f - fMax) - fMax6));
                            f7 = 1.0f;
                        } else {
                            float f23 = p[i38];
                            for (int i39 = 1; i39 < i; i39++) {
                                float f24 = p[i38 + i39];
                                if (f24 > f23) {
                                    f23 = f24;
                                }
                            }
                            float fExp = (float) Math.exp(p[i38] - f23);
                            float f25 = fExp + 0.0f;
                            float fExp2 = i > 1 ? (float) Math.exp(p[i38 + 1] - f23) : 0.0f;
                            float fExp3 = f25 + fExp2;
                            int i40 = i30;
                            while (i40 < i) {
                                fExp3 += (float) Math.exp(p[i38 + i40] - f23);
                                i40++;
                                z = z;
                            }
                            z = z;
                            f7 = 1.0f;
                            float fMax7 = 1.0f / Math.max(1.0E-6f, fExp3);
                            float f26 = fExp * fMax7;
                            float f27 = fExp2 * fMax7;
                            f8 = 0.0f;
                            float fMax8 = Math.max(0.0f, Math.min(1.0f, (1.0f - f26) - f27));
                            fMax = f26;
                            f9 = f27;
                            fMax2 = fMax8;
                        }
                        fArr6[i36] = Math.max(f8, Math.min(f7, f7 - fMax));
                        fArr7[i36] = fMax2;
                        fArr8[i36] = f9;
                        i36++;
                        z = z;
                        i30 = 2;
                    }
                    f8 = 0.0f;
                    fArr6[i36] = Math.max(f8, Math.min(f7, f7 - fMax));
                    fArr7[i36] = fMax2;
                    fArr8[i36] = f9;
                    i36++;
                    z = z;
                    i30 = 2;
                }
                float fMax9 = h / Math.max(1, f);
                float fMax10 = g / Math.max(1, e);
                float f28 = i9 * fMax9;
                float f29 = i6 * fMax10;
                float f30 = i4 * fMax9;
                float f31 = i5 * fMax10;
                int i41 = i2;
                int i42 = i3;
                int i43 = i41 * i42;
                float[] fArr9 = new float[i43];
                float[] fArr10 = new float[i43];
                float[] fArr11 = new float[i43];
                float f32 = 0.0f;
                int i44 = 0;
                int i45 = 0;
                float f33 = 0.0f;
                int i46 = 0;
                while (true) {
                    if (i44 >= i42) {
                        break;
                    }
                    float f34 = i44;
                    float f35 = f31;
                    float f36 = ((((f34 + 0.5f) / f5) * f31) + f29) - 0.5f;
                    float f37 = f29;
                    int i47 = i43;
                    int iMax6 = Math.max(0, Math.min(g - 1, (int) Math.floor(f36)));
                    int iMin3 = Math.min(g - 1, iMax6 + 1);
                    float fMax11 = Math.max(0.0f, Math.min(1.0f, f36 - iMax6));
                    int i48 = h;
                    int i49 = iMax6 * i48;
                    int i50 = iMin3 * i48;
                    int i51 = i44 * i41;
                    int i52 = i44;
                    float f38 = f33;
                    int i53 = 0;
                    int i54 = i45;
                    float f39 = f32;
                    while (i53 < i41) {
                        float f40 = ((((i53 + 0.5f) / f4) * f30) + f28) - 0.5f;
                        float f41 = f28;
                        float[] fArr12 = fArr10;
                        float[] fArr13 = fArr11;
                        int iMax7 = Math.max(0, Math.min(h - 1, (int) Math.floor(f40)));
                        int iMin4 = Math.min(h - 1, iMax7 + 1);
                        float fMax12 = Math.max(0.0f, Math.min(1.0f, f40 - iMax7));
                        float f42 = 1.0f - fMax12;
                        float f43 = 1.0f - fMax11;
                        float f44 = f42 * f43;
                        float f45 = f43 * fMax12;
                        float f46 = f42 * fMax11;
                        float f47 = fMax12 * fMax11;
                        int i55 = i49 + iMax7;
                        int i56 = i49 + iMin4;
                        int i57 = iMax7 + i50;
                        int i58 = iMin4 + i50;
                        float f48 = (fArr6[i58] * f47) + (fArr6[i57] * f46) + (fArr6[i56] * f45) + (fArr6[i55] * f44);
                        float f49 = (fArr8[i58] * f47) + (fArr8[i57] * f46) + (fArr8[i56] * f45) + (fArr8[i55] * f44);
                        float f50 = (fArr7[i58] * f47) + (fArr7[i57] * f46) + (fArr7[i56] * f45) + (fArr7[i55] * f44);
                        int i59 = i51 + i53;
                        fArr9[i59] = f48;
                        fArr12[i59] = f49;
                        fArr13[i59] = f50;
                        if (f48 > 0.55f) {
                            i54++;
                            f39 += f34 * f48;
                            f38 += f48;
                        }
                        if (f50 > 0.62f) {
                            i46++;
                        }
                        i53++;
                        i41 = i2;
                        fArr10 = fArr12;
                        f28 = f41;
                        fArr11 = fArr13;
                    }
                    i44 = i52 + 1;
                    i41 = i2;
                    i42 = i3;
                    f32 = f39;
                    i45 = i54;
                    i43 = i47;
                    f31 = f35;
                    f33 = f38;
                    f29 = f37;
                }
                int i60 = i43;
                float[] fArr14 = fArr10;
                float[] fArr15 = fArr11;
                float fMax13 = i45 / Math.max(1, i60);
                float fMax14 = i46 / Math.max(1, i60);
                if (fMax13 >= 0.025f && fMax14 >= 0.015f && fMax13 <= 0.94f) {
                    int i61 = i2;
                    int i62 = i61 - 1;
                    int iMax8 = Math.max(0, Math.min(i62, Math.round(i62 * f2)));
                    int i63 = i3 - 1;
                    int iMax9 = Math.max(0, Math.min(i63, Math.round(i63 * f3)));
                    int iMax10 = Math.max(4, Math.min(i2, i3) / 14);
                    int i64 = -iMax10;
                    int i65 = i64;
                    float f51 = 0.0f;
                    while (i65 <= iMax10) {
                        boolean z4 = false;
                        int iMax11 = Math.max(0, Math.min(i63, iMax9 + i65));
                        int i66 = i64;
                        while (i66 <= iMax10) {
                            int i67 = i62;
                            float f52 = fArr9[(iMax11 * i61) + Math.max(0, Math.min(i62, iMax8 + i66))];
                            if (f52 > f51) {
                                f51 = f52;
                            }
                            i66 += 2;
                            z4 = false;
                            i62 = i67;
                        }
                        i65 += 2;
                        i62 = i62;
                    }
                    if (f51 < 0.18f) {
                        fArr2 = fArr;
                        if (fArr2 != null && fArr2.length == i60) {
                            return null;
                        }
                    } else {
                        fArr2 = fArr;
                    }
                    if (fArr2 == null || fArr2.length != i60) {
                        z2 = false;
                        f6 = 1.0f;
                    } else {
                        f6 = 1.0f;
                        z2 = true;
                    }
                    float fMax15 = f33 > f6 ? (f32 / f33) / Math.max(f6, f5) : 0.55f;
                    float[] fArr16 = new float[i60];
                    int i68 = 0;
                    while (i68 < i3) {
                        float fMax16 = i68 / Math.max(1, i63);
                        float f53 = 0.72f;
                        float f54 = 0.68f;
                        float fMax17 = (Math.max(0.0f, Math.min(1.0f, 1.15f - (fMax16 * 0.72f))) * 0.32f) + 0.68f;
                        float f55 = fMax15 + 0.3f;
                        float f56 = 0.35f;
                        if (fMax16 > Math.min(0.88f, f55)) {
                            fMax17 = z1.C(Math.max(0.0f, Math.min(1.0f, (fMax16 - Math.min(0.88f, f55)) / 0.25f)), 0.35f, 1.0f, fMax17);
                        }
                        int i69 = i68 * i61;
                        int i70 = 0;
                        while (i70 < i61) {
                            int i71 = i69 + i70;
                            float f57 = fArr9[i71];
                            float f58 = fArr14[i71];
                            if (fArr15[i71] >= f53 || (f57 >= 0.86f && f58 < f56)) {
                                fC = 0.0f;
                            } else if (f58 > 0.15f) {
                                fC = Math.max(0.0f, Math.min(1.0f, (0.82f - f57) / f54));
                            } else {
                                float fMax18 = Math.max(0.0f, Math.min(1.0f, (0.7f - f57) / 0.42f));
                                fC = z1.C(fMax18, 2.0f, 3.0f, fMax18 * fMax18);
                            }
                            if (fC <= 0.002f) {
                                fArr16[i71] = 0.0f;
                            } else {
                                fArr16[i71] = Math.max(0.0f, Math.min(1.0f, fC * (z2 ? (Math.max(Math.max(0.0f, Math.min(1.0f, fArr2[i71])), fMax17 * 0.62f) * 0.52f) + 0.48f : fMax17)));
                            }
                            i70++;
                            i61 = i2;
                            f56 = 0.35f;
                            f53 = 0.72f;
                            f54 = 0.68f;
                        }
                        i68++;
                        i61 = i2;
                    }
                    return new v1(1, fArr16);
                }
                return null;
            } catch (Throwable th) {
                Log.w("PortraitMattingAI", "Portrait AI inference failed: " + th.getMessage());
                return null;
            }
        }
    }
}
