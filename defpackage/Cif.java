package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.gpu.GpuDelegateFactory;

/* JADX INFO: renamed from: if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Cif {
    public static final float[] I0 = new float[256];
    public static final float[] J0 = new float[256];
    public static final float[] K0 = new float[256];
    public int A;
    public int[] A0;
    public int B;
    public float[] B0;
    public float C;
    public float[] C0;
    public float D;
    public final byte[] D0;
    public float E;
    public final byte[] E0;
    public boolean F;
    public boolean F0;
    public volatile float G;
    public volatile float G0;
    public volatile float H;
    public volatile String H0;
    public volatile boolean I;
    public volatile float J;
    public volatile wf K;
    public volatile long L;
    public volatile float M;
    public volatile float N;
    public volatile long O;
    public volatile boolean P;
    public final Object Q;
    public volatile boolean R;
    public volatile float S;
    public volatile float T;
    public volatile boolean U;
    public final AtomicInteger V;
    public int W;
    public int X;
    public float[] Y;
    public float[] Z;
    public final Context a;
    public float[] a0;
    public final int b;
    public float[] b0;
    public int[] c0;
    public final int[][] d0;
    public Interpreter e;
    public final byte[][] e0;
    public GpuDelegate f;
    public int f0;
    public HandlerThread g;
    public int g0;
    public Handler h;
    public int h0;
    public volatile sv0 i;
    public long i0;
    public float[] j0;
    public final int[] k0;
    public final float[] l0;
    public final float[] m0;
    public int n0;
    public int o0;
    public int p0;
    public DataType q;
    public int q0;
    public DataType r;
    public int[] r0;
    public int s;
    public int[] s0;
    public ByteBuffer t;
    public int[] t0;
    public ByteBuffer u;
    public int[] u0;
    public FloatBuffer v;
    public int[] v0;
    public FloatBuffer w;
    public int[] w0;
    public float[] x;
    public int x0;
    public float[] y;
    public int y0;
    public float[] z;
    public int[] z0;
    public volatile String c = "midas_small.tflite";
    public final Object d = new Object();
    public final AtomicBoolean j = new AtomicBoolean(false);
    public volatile boolean k = false;
    public volatile float l = 0.0f;
    public int m = 256;
    public int n = 256;
    public int o = 256;
    public int p = 256;

    static {
        for (int i = 0; i < 256; i++) {
            float f = i * 0.003921569f;
            I0[i] = (f - 0.485f) / 0.229f;
            J0[i] = (f - 0.456f) / 0.224f;
            K0[i] = (f - 0.406f) / 0.225f;
        }
    }

    public Cif(Context context, int i) {
        DataType dataType = DataType.FLOAT32;
        this.q = dataType;
        this.r = dataType;
        this.s = 0;
        this.C = 0.0f;
        this.D = 1.0f;
        this.E = 0.85f;
        this.F = false;
        this.G = 0.5f;
        this.H = 0.45f;
        this.I = false;
        this.J = 0.3f;
        this.L = 0L;
        this.M = 0.5f;
        this.N = 0.45f;
        this.O = -100000L;
        this.P = false;
        this.Q = new Object();
        this.R = false;
        this.S = 0.5f;
        this.T = 0.45f;
        this.U = false;
        this.V = new AtomicInteger();
        this.W = -1;
        this.X = 0;
        this.d0 = new int[2][];
        this.e0 = new byte[2][];
        this.f0 = 0;
        this.i0 = 0L;
        this.k0 = new int[256];
        this.l0 = new float[256];
        this.m0 = new float[2];
        this.n0 = 0;
        this.o0 = 0;
        this.p0 = 0;
        this.q0 = 0;
        this.x0 = 0;
        this.y0 = 0;
        this.D0 = new byte[768];
        this.E0 = new byte[768];
        this.F0 = false;
        this.G0 = 0.0f;
        this.H0 = "?";
        this.a = context.getApplicationContext();
        this.b = i == 1 ? 1 : 0;
    }

    public static String c(Context context, String str) {
        long longVersionCode;
        long declaredLength = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception unused) {
            longVersionCode = 0;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
            try {
                declaredLength = assetFileDescriptorOpenFd.getDeclaredLength();
                assetFileDescriptorOpenFd.close();
            } catch (Throwable th) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
        return "ai_gpu_vc" + longVersionCode + "_" + declaredLength;
    }

    public static boolean f(Context context, int i) {
        try {
            InputStream inputStreamOpen = context.getApplicationContext().getAssets().open(i == 1 ? "depth_anything_v2_small.tflite" : "midas_small.tflite");
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static MappedByteBuffer g(Context context, String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                try {
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                    channel.close();
                    fileInputStream.close();
                    assetFileDescriptorOpenFd.close();
                    return map;
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (assetFileDescriptorOpenFd != null) {
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    public final void a(MappedByteBuffer mappedByteBuffer, int i) {
        Interpreter interpreter;
        if (this.f == null || (interpreter = this.e) == null) {
            return;
        }
        try {
            float fP = p(interpreter);
            if (fP <= 42.0f) {
                Log.i("CinematicAi", "Benchmark: GPU " + fP + "ms (kept)");
                return;
            }
            Interpreter.Options options = new Interpreter.Options();
            options.setNumThreads(i);
            options.setUseXNNPACK(true);
            Interpreter interpreter2 = null;
            try {
                Interpreter interpreter3 = new Interpreter(mappedByteBuffer, options);
                try {
                    float fP2 = p(interpreter3);
                    Log.i("CinematicAi", "Benchmark: GPU " + fP + "ms vs CPU " + fP2 + "ms");
                    if (fP2 < fP * 0.85f) {
                        Interpreter interpreter4 = this.e;
                        GpuDelegate gpuDelegate = this.f;
                        this.e = interpreter3;
                        this.f = null;
                        this.H0 = "CPU";
                        try {
                            interpreter4.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            gpuDelegate.close();
                        } catch (Throwable unused2) {
                        }
                    } else {
                        interpreter2 = interpreter3;
                    }
                    if (interpreter2 != null) {
                        try {
                            interpreter2.close();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    interpreter2 = interpreter3;
                    if (interpreter2 != null) {
                        try {
                            interpreter2.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            Log.w("CinematicAi", "Backend benchmark skipped", th3);
        }
    }

    public final float[] b(float[] fArr, int i, int i2, boolean z, float f, float f2, boolean z2, float[] fArr2, int[] iArr) {
        int i3;
        float f3;
        float f4;
        float[] fArr3;
        float f5;
        float[] fArr4;
        int i4 = i * i2;
        int i5 = 0;
        if (z) {
            int i6 = i - 1;
            int iF = z1.f(f, i6, i6, 0);
            int i7 = i2 - 1;
            int iF2 = z1.f(f2, i7, i7, 0);
            int iF3 = z1.f(Math.min(i, i2), 0.04f, 7, 2);
            int i8 = -iF3;
            int i9 = 0;
            int i10 = i8;
            while (true) {
                fArr4 = this.l0;
                if (i10 > iF3) {
                    break;
                }
                int iMax = Math.max(i5, Math.min(i7, iF2 + i10));
                int i11 = i8;
                while (i11 <= iF3) {
                    int i12 = i7;
                    int iMax2 = Math.max(i5, Math.min(i6, iF + i11));
                    if (i9 < fArr4.length) {
                        fArr4[i9] = fArr[(iMax * i) + iMax2];
                        i9++;
                    }
                    i11++;
                    i7 = i12;
                    i5 = 0;
                }
                i10++;
                i5 = 0;
            }
            Arrays.sort(fArr4, i5, i9);
            f3 = fArr4[i9 / 2];
            i3 = 0;
        } else {
            int i13 = 64;
            float[] fArr5 = new float[64];
            int i14 = i / 8;
            int i15 = (i * 7) / 8;
            int i16 = i2 / 8;
            int i17 = (i2 * 7) / 8;
            float f6 = 0.0f;
            while (true) {
                float f7 = 2.0f;
                if (i16 >= i17) {
                    break;
                }
                float f8 = 0.5f;
                float f9 = (((i16 + 0.5f) / i2) - 0.5f) * 2.0f;
                int i18 = i16 * i;
                int i19 = i14;
                while (i19 < i15) {
                    float f10 = (((i19 + f8) / i) - f8) * f7;
                    float f11 = 1.0f - (((f9 * f9) + (f10 * f10)) * 0.275f);
                    if (f11 < 0.2f) {
                        f11 = 0.2f;
                    }
                    int i20 = (int) ((fArr[i18 + i19] * 63.0f) + 0.5f);
                    if (i20 > 63) {
                        i20 = 63;
                    }
                    fArr5[i20] = fArr5[i20] + f11;
                    f6 += f11;
                    i19++;
                    f7 = 2.0f;
                    f8 = 0.5f;
                }
                i16++;
                i13 = 64;
            }
            int i21 = i13;
            float[] fArr6 = new float[i21];
            int i22 = 0;
            while (i22 < i21) {
                int i23 = i22 + 1;
                fArr6[i22] = ((fArr5[i22] * 2.0f) + fArr5[Math.max(0, i22 - 1)] + fArr5[Math.min(63, i23)]) * 0.25f;
                i22 = i23;
            }
            i3 = 0;
            float f12 = f6 * 0.1f;
            int i24 = 63;
            float f13 = 0.0f;
            while (true) {
                if (i24 < 0) {
                    i24 = 50;
                    break;
                }
                f13 += fArr6[i24];
                if (f13 >= f12) {
                    break;
                }
                i24--;
            }
            f3 = i24 / 63.0f;
        }
        if (z2) {
            float fAbs = Math.abs(f3 - this.E);
            if (this.R) {
                f5 = 0.03f;
            } else if (this.X > 0) {
                f5 = 0.44f;
            } else if (fAbs < 0.016f) {
                f5 = 0.05f;
            } else {
                f5 = fAbs < 0.055f ? 0.22f : 0.4f;
            }
            f4 = 1.0f;
            f3 = (f3 * f5) + ((1.0f - f5) * this.E);
            this.E = f3;
        } else {
            f4 = 1.0f;
        }
        boolean zEquals = "midas_small.tflite".equals(this.c);
        float f14 = zEquals ? 0.098f : 0.09f;
        float f15 = zEquals ? 0.42f : 0.46f;
        float[] fArr7 = new float[256];
        for (int i25 = i3; i25 < 256; i25++) {
            float f16 = i25 * 0.003921569f;
            if (f16 <= f3) {
                fArr7[i25] = qf.n(f14, f15, f3 - f16);
            } else {
                fArr7[i25] = qf.n(0.115f, 0.48f, f16 - f3) * 0.84f;
            }
        }
        for (int i26 = i3; i26 < i4; i26++) {
            fArr2[i26] = fArr7[(int) ((fArr[i26] * 255.0f) + 0.5f)];
        }
        float f17 = this.J;
        if (!z2 || (fArr3 = this.b0) == null || fArr3.length != i4) {
            fArr3 = new float[i4];
        }
        float[] fArr8 = fArr3;
        qf.k(iArr, fArr2, fArr8, (pf) qf.a.get(), i, i2, (z2 || f17 <= 0.65f) ? 2 : 3, (f17 * 0.00135f) + 1.8E-4f);
        for (int i27 = i3; i27 < i4; i27++) {
            float f18 = qf.f(fArr8[i27]);
            fArr8[i27] = f18 < 0.065f ? 0.0f : f18 > 0.965f ? f4 : (f18 - 0.065f) * 1.1111112f;
        }
        return fArr8;
    }

    public final boolean d(float[] fArr) {
        if (this.R) {
            if (!this.U) {
                return false;
            }
            fArr[0] = this.S;
            fArr[1] = this.T;
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = jElapsedRealtime - this.O < 900;
        if (this.I && (!z || jElapsedRealtime - this.L < 4500)) {
            fArr[0] = this.G;
            fArr[1] = this.H;
            return true;
        }
        if (!z) {
            return false;
        }
        fArr[0] = this.M;
        fArr[1] = this.N;
        return true;
    }

    public final String e() {
        return this.H0;
    }

    public final float h(int i, int i2, int[] iArr) {
        byte[] bArr;
        float length;
        int i3 = 0;
        while (true) {
            bArr = this.E0;
            if (i3 >= 24) {
                break;
            }
            int iMin = Math.min(i2 - 2, (i3 * i2) / 24);
            for (int i4 = 0; i4 < 32; i4++) {
                int iMin2 = (iMin * i) + Math.min(i - 2, (i4 * i) / 32);
                int i5 = 0;
                for (int i6 = 0; i6 < 4; i6++) {
                    int i7 = iArr[((i6 >> 1) * i) + iMin2 + (i6 & 1)];
                    i5 += (((i7 & 255) * 29) + ((((i7 >> 8) & 255) * 150) + (((i7 >> 16) & 255) * 77))) >> 8;
                }
                bArr[(i3 * 32) + i4] = (byte) (i5 >> 2);
            }
            i3++;
        }
        boolean z = this.F0;
        byte[] bArr2 = this.D0;
        if (z) {
            int iAbs = 0;
            for (int i8 = 0; i8 < bArr.length; i8++) {
                iAbs += Math.abs((bArr[i8] & 255) - (bArr2[i8] & 255));
            }
            length = iAbs / bArr.length;
        } else {
            length = 255.0f;
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.F0 = true;
        return length;
    }

    public final boolean i(int[] iArr, int i, int i2, boolean z, boolean z2, float[] fArr) {
        int i3;
        int i4;
        float f;
        float f2;
        int i5 = i * i2;
        if (iArr.length < i5 || fArr.length < i5) {
            return false;
        }
        synchronized (this.d) {
            try {
                if (this.k && this.e != null) {
                    j(iArr, i, i2, false, this.y);
                    if (z2) {
                        float[] fArr2 = this.j0;
                        if (fArr2 == null || fArr2.length != this.y.length) {
                            this.j0 = new float[this.y.length];
                        }
                        j(iArr, i, i2, true, this.j0);
                        for (int i6 = 0; i6 < this.o; i6++) {
                            int i7 = this.p * i6;
                            int i8 = 0;
                            while (true) {
                                int i9 = this.p;
                                if (i8 < i9) {
                                    float[] fArr3 = this.y;
                                    int i10 = i7 + i8;
                                    fArr3[i10] = (fArr3[i10] + this.j0[((i9 - 1) - i8) + i7]) * 0.5f;
                                    i8++;
                                }
                            }
                        }
                    }
                    boolean zEquals = "midas_small.tflite".equals(this.c);
                    int i11 = this.p * this.o;
                    float f3 = Float.MAX_VALUE;
                    float f4 = -3.4028235E38f;
                    for (int i12 = 0; i12 < i11; i12++) {
                        float f5 = this.y[i12];
                        if (f5 < f3) {
                            f3 = f5;
                        }
                        if (f5 > f4) {
                            f4 = f5;
                        }
                    }
                    float fMax = Math.max(1.0E-6f, f4 - f3);
                    if (zEquals && this.p >= 4 && this.o >= 4) {
                        float[] fArr4 = this.C0;
                        if (fArr4 == null || fArr4.length != i11) {
                            this.C0 = new float[i11];
                        }
                        System.arraycopy(this.y, 0, this.C0, 0, i11);
                        float f6 = 0.075f * fMax;
                        int i13 = 1;
                        for (int i14 = 1; i13 < this.o - i14; i14 = 1) {
                            int i15 = this.p * i13;
                            int i16 = i14;
                            while (true) {
                                int i17 = this.p;
                                if (i16 < i17 - 1) {
                                    int i18 = i15 + i16;
                                    float f7 = f4;
                                    float[] fArr5 = this.C0;
                                    float f8 = fArr5[i18];
                                    int i19 = i15;
                                    float f9 = fArr5[i18 - i17];
                                    float f10 = fArr5[i17 + i18];
                                    int i20 = i5;
                                    float f11 = fArr5[i18 - 1];
                                    float f12 = fArr5[i18 + 1];
                                    boolean z3 = zEquals;
                                    float f13 = f3;
                                    float fMin = Math.min(Math.min(f9, f10), Math.min(f11, f12));
                                    int i21 = i11;
                                    if (f8 > Math.max(Math.max(f9, f10), Math.max(f11, f12)) + f6 || f8 < fMin - f6) {
                                        this.y[i18] = (f9 + f10 + f11 + f12) * 0.25f;
                                    }
                                    i16++;
                                    f4 = f7;
                                    zEquals = z3;
                                    i15 = i19;
                                    i5 = i20;
                                    f3 = f13;
                                    i11 = i21;
                                }
                            }
                            i13++;
                        }
                    }
                    boolean z4 = zEquals;
                    int i22 = i11;
                    float f14 = f3;
                    float f15 = f4;
                    int i23 = i5;
                    if (this.x0 != i || this.y0 != this.p || this.z0 == null) {
                        this.z0 = new int[i];
                        this.A0 = new int[i];
                        this.B0 = new float[i];
                        for (int i24 = 0; i24 < i; i24++) {
                            float f16 = (((i24 + 0.5f) * this.p) / i) - 0.5f;
                            int iFloor = (int) Math.floor(f16);
                            this.B0[i24] = f16 - iFloor;
                            this.A0[i24] = Math.min(this.p - 1, iFloor + 1);
                            this.z0[i24] = Math.max(0, iFloor);
                        }
                        this.x0 = i;
                        this.y0 = this.p;
                    }
                    int[] iArr2 = this.z0;
                    int[] iArr3 = this.A0;
                    float[] fArr6 = this.B0;
                    for (int i25 = 0; i25 < i2; i25++) {
                        float f17 = (((i25 + 0.5f) * this.o) / i2) - 0.5f;
                        int iFloor2 = (int) Math.floor(f17);
                        float f18 = f17 - iFloor2;
                        int iMin = Math.min(this.o - 1, iFloor2 + 1);
                        int iMax = Math.max(0, iFloor2);
                        int i26 = this.p;
                        int i27 = iMax * i26;
                        int i28 = iMin * i26;
                        int i29 = i25 * i;
                        for (int i30 = 0; i30 < i; i30++) {
                            float f19 = fArr6[i30];
                            float[] fArr7 = this.y;
                            int i31 = iArr2[i30];
                            float f20 = 1.0f - f19;
                            float f21 = fArr7[i27 + i31] * f20;
                            int i32 = iArr3[i30];
                            fArr[i29 + i30] = (((fArr7[i28 + i32] * f19) + (fArr7[i28 + i31] * f20)) * f18) + ((1.0f - f18) * ((fArr7[i27 + i32] * f19) + f21));
                        }
                    }
                    float f22 = 255.0f / fMax;
                    int[] iArr4 = this.k0;
                    Arrays.fill(iArr4, 0);
                    int i33 = 0;
                    while (true) {
                        i3 = 255;
                        i4 = i22;
                        if (i33 >= i4) {
                            break;
                        }
                        int i34 = (int) ((this.y[i33] - f14) * f22);
                        if (i34 < 0) {
                            i3 = 0;
                        } else if (i34 <= 255) {
                            i3 = i34;
                        }
                        iArr4[i3] = iArr4[i3] + 1;
                        i33++;
                        i22 = i4;
                    }
                    float f23 = i4;
                    int i35 = (int) ((z4 ? 0.02f : 0.015f) * f23);
                    int i36 = (int) (f23 * (z4 ? 0.98f : 0.985f));
                    boolean z5 = false;
                    int i37 = 0;
                    int i38 = 0;
                    for (int i39 = 0; i39 < 256; i39++) {
                        i37 += iArr4[i39];
                        if (!z5 && i37 > i35) {
                            i38 = i39;
                            z5 = true;
                        }
                        if (i37 >= i36) {
                            i3 = i39;
                            break;
                        }
                    }
                    float f24 = (i38 / f22) + f14;
                    float f25 = ((i3 + 1) / f22) + f14;
                    if (f25 - f24 < fMax * 0.15f) {
                        f2 = f15;
                        f = f14;
                    } else {
                        f = f24;
                        f2 = f25;
                    }
                    if (z) {
                        if (this.F) {
                            float fMax2 = Math.max(0.001f, this.D - this.C);
                            float f26 = this.R ? 0.03f : this.G0 < 3.5f ? 0.12f : 0.28f;
                            float f27 = fMax2 * 0.01f;
                            if (Math.abs(f - this.C) > f27) {
                                this.C = (f * f26) + ((1.0f - f26) * this.C);
                            }
                            if (Math.abs(f2 - this.D) > f27) {
                                this.D = (f2 * f26) + ((1.0f - f26) * this.D);
                            }
                        } else {
                            this.C = f;
                            this.D = f2;
                            this.F = true;
                        }
                        f = this.C;
                        f2 = this.D;
                    }
                    float fMax3 = 1.0f / Math.max(0.001f, f2 - f);
                    if (!z4) {
                        for (int i40 = 0; i40 < i23; i40++) {
                            float f28 = (fArr[i40] - f) * fMax3;
                            if (f28 < 0.0f) {
                                f28 = 0.0f;
                            } else if (f28 > 1.0f) {
                                f28 = 1.0f;
                            }
                            fArr[i40] = f28;
                        }
                        return true;
                    }
                    for (int i41 = 0; i41 < i23; i41++) {
                        float f29 = (fArr[i41] - f) * fMax3;
                        if (f29 < 0.0f) {
                            f29 = 0.0f;
                        } else if (f29 > 1.0f) {
                            f29 = 1.0f;
                        }
                        float fB = z1.b(f29, 2.0f, 1.0f, (1.0f - f29) * 0.16f * f29, f29);
                        if (fB < 0.0f) {
                            fB = 0.0f;
                        } else if (fB > 1.0f) {
                            fB = 1.0f;
                        }
                        fArr[i41] = fB;
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(int[] iArr, int i, int i2, boolean z, float[] fArr) {
        int i3;
        int i4;
        int i5 = 0;
        if (this.n0 != i || this.o0 != i2 || this.p0 != this.n || this.q0 != this.m || this.r0 == null) {
            int i6 = this.n;
            float f = i / i6;
            int i7 = this.m;
            float f2 = i2 / i7;
            int i8 = i - 1;
            int i9 = i2 - 1;
            this.r0 = new int[i6];
            this.s0 = new int[i6];
            this.t0 = new int[i6];
            this.u0 = new int[i7];
            this.v0 = new int[i7];
            this.w0 = new int[i7];
            int i10 = 0;
            while (i10 < this.n) {
                float f3 = ((i10 + 0.5f) * f) - 0.5f;
                int iMax = Math.max(i5, Math.min(i8, (int) Math.floor(f3)));
                this.r0[i10] = iMax;
                this.s0[i10] = Math.min(i8, iMax + 1);
                this.t0[i10] = Math.round(Math.max(0.0f, Math.min(1.0f, f3 - iMax)) * 256.0f);
                i10++;
                i5 = 0;
            }
            int i11 = 0;
            while (true) {
                i3 = this.m;
                if (i11 >= i3) {
                    break;
                }
                float f4 = ((i11 + 0.5f) * f2) - 0.5f;
                int iMax2 = Math.max(0, Math.min(i9, (int) Math.floor(f4)));
                this.u0[i11] = iMax2 * i;
                this.v0[i11] = Math.min(i9, iMax2 + 1) * i;
                this.w0[i11] = Math.round(Math.max(0.0f, Math.min(1.0f, f4 - iMax2)) * 256.0f);
                i11++;
            }
            this.n0 = i;
            this.o0 = i2;
            this.p0 = this.n;
            this.q0 = i3;
        }
        this.t.position(0);
        int[] iArr2 = this.r0;
        int[] iArr3 = this.s0;
        int[] iArr4 = this.t0;
        int[] iArr5 = this.u0;
        int[] iArr6 = this.v0;
        int[] iArr7 = this.w0;
        if (this.q == DataType.UINT8) {
            for (int i12 = 0; i12 < this.m; i12++) {
                int i13 = iArr5[i12];
                int i14 = iArr6[i12];
                int i15 = iArr7[i12];
                int i16 = 256 - i15;
                int i17 = 0;
                while (true) {
                    int i18 = this.n;
                    if (i17 < i18) {
                        int i19 = z ? (i18 - 1) - i17 : i17;
                        int i20 = iArr2[i19];
                        int i21 = iArr3[i19];
                        int i22 = iArr4[i19];
                        int i23 = 256 - i22;
                        int[] iArr8 = iArr4;
                        int i24 = iArr[i13 + i20];
                        int i25 = i13;
                        int i26 = iArr[i13 + i21];
                        int i27 = iArr[i20 + i14];
                        int i28 = i14;
                        int i29 = iArr[i14 + i21];
                        this.t.put((byte) (((((((i29 >> 16) & 255) * i22) + (((i27 >> 16) & 255) * i23)) * i15) + (((((i26 >> 16) & 255) * i22) + (((i24 >> 16) & 255) * i23)) * i16)) >> 16));
                        this.t.put((byte) (((((((i29 >> 8) & 255) * i22) + (((i27 >> 8) & 255) * i23)) * i15) + (((((i26 >> 8) & 255) * i22) + (((i24 >> 8) & 255) * i23)) * i16)) >> 16));
                        this.t.put((byte) ((((((i29 & 255) * i22) + ((i27 & 255) * i23)) * i15) + ((((i26 & 255) * i22) + ((i24 & 255) * i23)) * i16)) >> 16));
                        i17++;
                        iArr4 = iArr8;
                        i13 = i25;
                        iArr3 = iArr3;
                        i14 = i28;
                        iArr2 = iArr2;
                        iArr7 = iArr7;
                        iArr6 = iArr6;
                    }
                }
            }
            i4 = 0;
        } else {
            int i30 = 0;
            for (int i31 = 0; i31 < this.m; i31++) {
                int i32 = iArr5[i31];
                int i33 = iArr6[i31];
                int i34 = iArr7[i31];
                int i35 = 256 - i34;
                int i36 = 0;
                while (true) {
                    int i37 = this.n;
                    if (i36 < i37) {
                        int i38 = z ? (i37 - 1) - i36 : i36;
                        int i39 = iArr2[i38];
                        int i40 = iArr3[i38];
                        int i41 = iArr4[i38];
                        int i42 = 256 - i41;
                        int i43 = iArr[i32 + i39];
                        int i44 = iArr[i32 + i40];
                        int i45 = iArr[i39 + i33];
                        int i46 = iArr[i40 + i33];
                        int i47 = i32;
                        int i48 = i33;
                        int i49 = ((((((i46 >> 16) & 255) * i41) + (((i45 >> 16) & 255) * i42)) * i34) + (((((i44 >> 16) & 255) * i41) + (((i43 >> 16) & 255) * i42)) * i35)) >> 16;
                        int[] iArr9 = iArr5;
                        int i50 = ((((((i46 >> 8) & 255) * i41) + (((i45 >> 8) & 255) * i42)) * i34) + (((((i44 >> 8) & 255) * i41) + (((i43 >> 8) & 255) * i42)) * i35)) >> 16;
                        int i51 = (((((i46 & 255) * i41) + ((i45 & 255) * i42)) * i34) + ((((i44 & 255) * i41) + ((i43 & 255) * i42)) * i35)) >> 16;
                        float[] fArr2 = this.x;
                        fArr2[i30] = I0[i49 & 255];
                        int i52 = i30 + 2;
                        fArr2[i30 + 1] = J0[i50 & 255];
                        i30 += 3;
                        fArr2[i52] = K0[i51 & 255];
                        i36++;
                        i32 = i47;
                        i33 = i48;
                        iArr5 = iArr9;
                    }
                }
            }
            FloatBuffer floatBuffer = this.v;
            if (floatBuffer != null) {
                floatBuffer.clear();
                i4 = 0;
                this.v.put(this.x, 0, i30);
            } else {
                i4 = 0;
                this.t.asFloatBuffer().put(this.x, 0, i30);
            }
        }
        this.t.position(i4);
        this.u.position(i4);
        this.e.run(this.t, this.u);
        this.u.position(i4);
        if (this.r != DataType.FLOAT32) {
            for (int i53 = i4; i53 < fArr.length; i53++) {
                fArr[i53] = this.u.get() & 255;
            }
            return;
        }
        FloatBuffer floatBuffer2 = this.w;
        if (floatBuffer2 == null) {
            this.u.asFloatBuffer().get(fArr);
        } else {
            floatBuffer2.clear();
            this.w.get(fArr);
        }
    }

    public final void k(float f, float f2) {
        float f3 = qf.f(f);
        float f4 = qf.f(f2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this.Q) {
            try {
                if (this.R) {
                    return;
                }
                boolean z = jElapsedRealtime - this.O < 900;
                float f5 = this.M;
                float f6 = this.N;
                if (z) {
                    this.M = (f3 * 0.48f) + (f5 * 0.52f);
                    this.N = (f4 * 0.48f) + (0.52f * f6);
                } else {
                    this.M = f3;
                    this.N = f4;
                }
                this.O = jElapsedRealtime;
                boolean z2 = !z || Math.abs(this.M - f5) + Math.abs(this.N - f6) > 0.018f;
                if (z2) {
                    this.V.incrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(float f, float f2) {
        synchronized (this.Q) {
            this.G = qf.f(f);
            this.H = qf.f(f2);
            this.I = true;
            this.L = SystemClock.elapsedRealtime();
        }
        this.V.incrementAndGet();
    }

    public final void m(boolean z) {
        synchronized (this.Q) {
            try {
                if (z == this.R) {
                    return;
                }
                if (z) {
                    float[] fArr = new float[2];
                    this.U = d(fArr);
                    this.S = fArr[0];
                    this.T = fArr[1];
                }
                this.R = z;
                this.V.incrementAndGet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    public final boolean n(boolean z) {
        final boolean z2;
        File cacheDir;
        File[] fileArrListFiles;
        boolean z3;
        synchronized (this.d) {
            try {
                if (this.k) {
                    return true;
                }
                if (!yh.q()) {
                    Log.w("CinematicAi", "Cinematic AI requires a supported native ABI (arm64-v8a / armeabi-v7a / x86).");
                    return false;
                }
                try {
                    ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
                    if (activityManager != null) {
                        if (!activityManager.isLowRamDevice()) {
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            long j = memoryInfo.totalMem;
                            z3 = (j <= 0 || j > 4500000000L) ? z : false;
                        }
                    }
                    z2 = z3;
                } catch (Throwable unused) {
                    z2 = z;
                }
                try {
                    Context context = this.a;
                    int i = this.b;
                    final String str = f(context, i) ? i == 1 ? "depth_anything_v2_small.tflite" : "midas_small.tflite" : i == 1 ? "midas_small.tflite" : "depth_anything_v2_small.tflite";
                    this.c = str;
                    final MappedByteBuffer mappedByteBufferG = g(this.a, str);
                    final int iMin = Math.min(4, Math.max(2, Runtime.getRuntime().availableProcessors() / 2));
                    HandlerThread handlerThread = new HandlerThread("CinematicAI", -1);
                    this.g = handlerThread;
                    handlerThread.start();
                    this.h = new Handler(this.g.getLooper());
                    final String strC = c(this.a, str);
                    if (z2 && (cacheDir = this.a.getCacheDir()) != null && cacheDir.isDirectory() && (fileArrListFiles = cacheDir.listFiles()) != null) {
                        for (File file : fileArrListFiles) {
                            if (file != null && file.isFile()) {
                                String name = file.getName();
                                if (name.startsWith("midas_") || name.startsWith("depth_anything_") || (name.startsWith("ai_gpu_vc") && !name.startsWith(strC))) {
                                    try {
                                        file.delete();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        }
                    }
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final Throwable[] thArr = new Throwable[1];
                    this.h.post(new Runnable() { // from class: ff
                        /* JADX WARN: Code duplicated, block: B:31:0x0109 A[Catch: all -> 0x0084, TryCatch #1 {all -> 0x0084, blocks: (B:22:0x009c, B:24:0x00a0, B:28:0x00cb, B:29:0x00e3, B:31:0x0109, B:32:0x0112, B:34:0x0116, B:35:0x011f, B:37:0x01a0, B:18:0x007e, B:21:0x0088, B:25:0x00ac), top: B:49:0x0023, inners: #3 }] */
                        /* JADX WARN: Code duplicated, block: B:34:0x0116 A[Catch: all -> 0x0084, TryCatch #1 {all -> 0x0084, blocks: (B:22:0x009c, B:24:0x00a0, B:28:0x00cb, B:29:0x00e3, B:31:0x0109, B:32:0x0112, B:34:0x0116, B:35:0x011f, B:37:0x01a0, B:18:0x007e, B:21:0x0088, B:25:0x00ac), top: B:49:0x0023, inners: #3 }] */
                        /* JADX WARN: Code duplicated, block: B:37:0x01a0 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #1 {all -> 0x0084, blocks: (B:22:0x009c, B:24:0x00a0, B:28:0x00cb, B:29:0x00e3, B:31:0x0109, B:32:0x0112, B:34:0x0116, B:35:0x011f, B:37:0x01a0, B:18:0x007e, B:21:0x0088, B:25:0x00ac), top: B:49:0x0023, inners: #3 }] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Throwable[] thArr2;
                            int[] iArrShape;
                            int[] iArrShape2;
                            Cif cif = this.d;
                            boolean z4 = z2;
                            String str2 = strC;
                            MappedByteBuffer mappedByteBuffer = mappedByteBufferG;
                            int i2 = iMin;
                            String str3 = str;
                            Throwable[] thArr3 = thArr;
                            CountDownLatch countDownLatch2 = countDownLatch;
                            cif.getClass();
                            try {
                                if (z4) {
                                    try {
                                        GpuDelegateFactory.Options options = new GpuDelegateFactory.Options();
                                        options.setPrecisionLossAllowed(true);
                                        options.setInferencePreference(1);
                                        try {
                                            options.setSerializationParams(cif.a.getCacheDir().getAbsolutePath(), str2);
                                        } catch (Throwable unused3) {
                                        }
                                        GpuDelegate gpuDelegate = new GpuDelegate(options);
                                        Interpreter.Options options2 = new Interpreter.Options();
                                        options2.addDelegate((Delegate) gpuDelegate);
                                        thArr2 = thArr3;
                                        try {
                                            cif.e = new Interpreter(mappedByteBuffer, options2);
                                            cif.f = gpuDelegate;
                                            cif.H0 = "GPU";
                                            Log.i("CinematicAi", "Using TFLite GPU Delegate (FP16 OpenCL/GLES, cache=" + str2 + ")");
                                        } catch (Throwable th) {
                                            try {
                                                gpuDelegate.close();
                                            } catch (Throwable unused4) {
                                            }
                                            try {
                                                Log.w("CinematicAi", "GPU Delegate init failed, falling back to XNNPACK", th);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                Log.w("CinematicAi", "GPU Delegate unavailable, falling back to XNNPACK", th);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        thArr2 = thArr3;
                                    }
                                } else {
                                    thArr2 = thArr3;
                                    Log.i("CinematicAi", "Skipping TFLite GPU Delegate on entry/low-RAM host; using XNNPACK CPU (" + i2 + " threads)");
                                }
                                if (cif.e == null) {
                                    Interpreter.Options options3 = new Interpreter.Options();
                                    options3.setNumThreads(i2);
                                    options3.setUseXNNPACK(true);
                                    try {
                                        cif.e = new Interpreter(mappedByteBuffer, options3);
                                        cif.H0 = "CPU";
                                        Log.i("CinematicAi", "Using TFLite XNNPACK CPU (" + i2 + " threads)");
                                    } catch (Throwable th4) {
                                        Log.w("CinematicAi", "XNNPACK init failed, retrying CPU", th4);
                                        Interpreter.Options options4 = new Interpreter.Options();
                                        options4.setNumThreads(i2);
                                        options4.setUseXNNPACK(false);
                                        cif.e = new Interpreter(mappedByteBuffer, options4);
                                    }
                                    Tensor inputTensor = cif.e.getInputTensor(0);
                                    Tensor outputTensor = cif.e.getOutputTensor(0);
                                    iArrShape = inputTensor.shape();
                                    iArrShape2 = outputTensor.shape();
                                    cif.q = inputTensor.dataType();
                                    cif.r = outputTensor.dataType();
                                    if (iArrShape.length >= 3) {
                                        cif.m = iArrShape[1];
                                        cif.n = iArrShape[2];
                                    }
                                    if (iArrShape2.length >= 3) {
                                        cif.o = iArrShape2[1];
                                        cif.p = iArrShape2[2];
                                    }
                                    Log.i("CinematicAi", "Depth model " + str3 + " loaded! in=" + Arrays.toString(iArrShape) + " " + cif.q + " out=" + Arrays.toString(iArrShape2) + " " + cif.r);
                                    cif.t = ByteBuffer.allocateDirect(inputTensor.numBytes()).order(ByteOrder.nativeOrder());
                                    cif.u = ByteBuffer.allocateDirect(outputTensor.numBytes()).order(ByteOrder.nativeOrder());
                                    cif.v = cif.t.asFloatBuffer();
                                    cif.w = cif.u.asFloatBuffer();
                                    cif.x = new float[cif.m * cif.n * 3];
                                    cif.y = new float[cif.o * cif.p];
                                    if (z4) {
                                        cif.a(mappedByteBuffer, i2);
                                    }
                                } else {
                                    Tensor inputTensor2 = cif.e.getInputTensor(0);
                                    Tensor outputTensor2 = cif.e.getOutputTensor(0);
                                    iArrShape = inputTensor2.shape();
                                    iArrShape2 = outputTensor2.shape();
                                    cif.q = inputTensor2.dataType();
                                    cif.r = outputTensor2.dataType();
                                    if (iArrShape.length >= 3) {
                                        cif.m = iArrShape[1];
                                        cif.n = iArrShape[2];
                                    }
                                    if (iArrShape2.length >= 3) {
                                        cif.o = iArrShape2[1];
                                        cif.p = iArrShape2[2];
                                    }
                                    Log.i("CinematicAi", "Depth model " + str3 + " loaded! in=" + Arrays.toString(iArrShape) + " " + cif.q + " out=" + Arrays.toString(iArrShape2) + " " + cif.r);
                                    cif.t = ByteBuffer.allocateDirect(inputTensor2.numBytes()).order(ByteOrder.nativeOrder());
                                    cif.u = ByteBuffer.allocateDirect(outputTensor2.numBytes()).order(ByteOrder.nativeOrder());
                                    cif.v = cif.t.asFloatBuffer();
                                    cif.w = cif.u.asFloatBuffer();
                                    cif.x = new float[cif.m * cif.n * 3];
                                    cif.y = new float[cif.o * cif.p];
                                    if (z4) {
                                        cif.a(mappedByteBuffer, i2);
                                    }
                                }
                            } catch (Throwable th5) {
                                try {
                                    thArr2[0] = th5;
                                } finally {
                                    countDownLatch2.countDown();
                                }
                            }
                        }
                    });
                    if (countDownLatch.await(25L, TimeUnit.SECONDS) && thArr[0] == null && this.e != null) {
                        this.s = 0;
                        this.F = false;
                        this.k = true;
                        this.z = null;
                        this.Z = null;
                        this.c0 = null;
                        this.g0 = 0;
                        this.F0 = false;
                        this.W = -1;
                        this.X = 0;
                        this.i0 = 0L;
                        return true;
                    }
                    Throwable th = thArr[0];
                    if (th != null) {
                        Log.e("CinematicAi", "Init error", th);
                    }
                    o();
                    return false;
                } catch (Throwable th2) {
                    Log.e("CinematicAi", "CinematicAiEngine.start() failed", th2);
                    o();
                    return false;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void o() {
        sv0 sv0Var = this.i;
        this.i = null;
        if (sv0Var != null) {
            sv0Var.m2 = null;
            sv0Var.n2 = Math.max(40L, 55L);
        }
        this.k = false;
        HandlerThread handlerThread = this.g;
        Handler handler = this.h;
        this.g = null;
        this.h = null;
        if (handler == null || handlerThread == null || !handlerThread.isAlive()) {
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            synchronized (this.d) {
                try {
                    Interpreter interpreter = this.e;
                    if (interpreter != null) {
                        try {
                            interpreter.close();
                        } catch (Throwable unused) {
                        }
                        this.e = null;
                    }
                    GpuDelegate gpuDelegate = this.f;
                    if (gpuDelegate != null) {
                        try {
                            gpuDelegate.close();
                        } catch (Throwable unused2) {
                        }
                        this.f = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            handler.post(new w1(4, this, countDownLatch));
            try {
                countDownLatch.await(800L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused3) {
            }
            handlerThread.quitSafely();
        }
        this.j.set(false);
    }

    public final float p(Interpreter interpreter) {
        float f = 0.0f;
        for (int i = 0; i < 4; i++) {
            this.t.position(0);
            this.u.position(0);
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            interpreter.run(this.t, this.u);
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
            if (i >= 1) {
                f = (jElapsedRealtimeNanos2 / 1000000.0f) + f;
            }
        }
        return f / 3.0f;
    }
}
