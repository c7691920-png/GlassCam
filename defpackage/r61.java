package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.NativeEngine;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r61 implements SensorEventListener {
    public static final float[] L2 = new float[25];
    public final float J0;
    public final float K0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;
    public float c1;
    public final SensorManager d;
    public float d1;
    public final boolean e;
    public float e1;
    public final boolean f;
    public float f1;
    public final float[] g;
    public float g1;
    public HandlerThread h;
    public Handler i;
    public long[] j2;
    public float[] k2;
    public float[] l2;
    public long[] n2;
    public long[] o2;
    public float[] p2;
    public float[] q2;
    public final Object j = new Object();
    public final long[] k = new long[8192];
    public final float[] l = new float[32768];
    public final float[] m = new float[32768];
    public final float[] n = new float[8192];
    public int o = 0;
    public int p = 0;
    public float q = 1.0f;
    public float r = 0.0f;
    public float s = 0.0f;
    public float t = 0.0f;
    public float u = 1.0f;
    public float v = 0.0f;
    public float w = 0.0f;
    public float x = 0.0f;
    public float y = 1.0f;
    public float z = 0.0f;
    public float A = 0.0f;
    public float B = 0.0f;
    public float C = 1.0f;
    public float D = 0.0f;
    public float E = 0.0f;
    public float F = 0.0f;
    public float G = 1.0f;
    public float H = 0.0f;
    public float I = 0.0f;
    public float J = 0.0f;
    public boolean K = false;
    public volatile boolean L = false;
    public long M = 0;
    public float N = 0.0f;
    public float O = 9.81f;
    public float P = 0.0f;
    public boolean Q = false;
    public float R = 0.0f;
    public float S = 0.0f;
    public volatile float T = 0.0f;
    public volatile int U = 0;
    public volatile boolean V = false;
    public volatile boolean W = true;
    public volatile boolean X = true;
    public volatile int Y = 0;
    public volatile boolean Z = true;
    public volatile boolean a0 = false;
    public volatile float b0 = 0.08f;
    public volatile float c0 = 0.07f;
    public volatile float d0 = 0.08f;
    public volatile float e0 = 1.15f;
    public volatile float f0 = 0.3f;
    public volatile float g0 = 0.5f;
    public final float[] h0 = new float[9];
    public final float[] i0 = new float[4];
    public final float[] j0 = new float[4];
    public final float[] k0 = new float[4];
    public long l0 = 0;
    public final float[] m0 = {1.0f, 0.0f, 0.0f, 0.0f};
    public boolean n0 = false;
    public float o0 = 0.0f;
    public long p0 = 0;
    public boolean q0 = false;
    public long r0 = Long.MIN_VALUE;
    public float s0 = 0.0f;
    public float t0 = 0.0f;
    public float u0 = 0.0f;
    public float v0 = 1.0f;
    public long w0 = 0;
    public final float[] x0 = new float[25];
    public final float[] y0 = new float[6];
    public final float[] z0 = new float[100];
    public final float[] A0 = new float[25];
    public final float[] B0 = new float[4];
    public final float[] C0 = new float[4];
    public final float[] D0 = new float[9];
    public final float[] E0 = new float[2];
    public final float[] F0 = new float[2];
    public final float[] G0 = new float[4];
    public final float[] H0 = new float[4];
    public final float[] I0 = new float[4];
    public float L0 = 0.0f;
    public float M0 = 0.0f;
    public boolean N0 = false;
    public float O0 = -1.0f;
    public float P0 = -1.0f;
    public float Q0 = 1.0f;
    public float R0 = 0.0f;
    public float S0 = 0.0f;
    public float T0 = 0.0f;
    public float U0 = 0.0f;
    public float h1 = 0.0f;
    public float i1 = 0.0f;
    public float j1 = 0.0f;
    public boolean k1 = false;
    public float l1 = 0.0f;
    public float m1 = 0.0f;
    public float n1 = 0.0f;
    public volatile float o1 = 1.0f;
    public volatile long p1 = 0;
    public boolean q1 = false;
    public long r1 = 0;
    public final float[] s1 = {1.0f, 0.0f, 0.0f, 0.0f};
    public final float[] t1 = {1.0f, 0.0f, 0.0f, 0.0f};
    public final float[] u1 = {1.0f, 0.0f, 0.0f, 0.0f};
    public final float[] v1 = {1.0f, 0.0f, 0.0f, 0.0f};
    public float w1 = 0.0f;
    public float x1 = 0.0f;
    public float y1 = 0.0f;
    public float z1 = 0.0f;
    public int A1 = 0;
    public final long[] B1 = new long[64];
    public final float[] C1 = new float[64];
    public final float[] D1 = new float[64];
    public final float[] E1 = new float[64];
    public int F1 = 0;
    public int G1 = 0;
    public float H1 = 0.0f;
    public float I1 = 0.0f;
    public float J1 = 0.0f;
    public long K1 = 0;
    public long L1 = 0;
    public long M1 = 0;
    public volatile long N1 = 0;
    public float O1 = 0.0f;
    public float P1 = 9.81f;
    public float Q1 = 0.0f;
    public boolean R1 = false;
    public float S1 = 0.0f;
    public float T1 = 0.0f;
    public float U1 = 1.0f;
    public float V1 = 0.0f;
    public boolean W1 = false;
    public float X1 = 1.0f;
    public float Y1 = 1.0f;
    public float Z1 = 0.0f;
    public float a2 = 0.0f;
    public float b2 = 0.0f;
    public float c2 = 0.0f;
    public float d2 = 0.0f;
    public float e2 = 0.0f;
    public float f2 = 0.0f;
    public float g2 = 0.0f;
    public final Object h2 = new Object();
    public volatile boolean i2 = false;
    public int m2 = 0;
    public int r2 = 0;
    public float s2 = 0.62f;
    public int t2 = 0;
    public final Object u2 = new Object();
    public long v2 = Long.MAX_VALUE;
    public long w2 = Long.MAX_VALUE;
    public long x2 = 0;
    public int y2 = 0;
    public long z2 = 0;
    public long A2 = 0;
    public boolean B2 = false;
    public volatile float C2 = 1.35f;
    public volatile float D2 = 1.0f;
    public volatile int E2 = 1;
    public volatile boolean F2 = true;
    public final float[] G2 = new float[4];
    public final float[] H2 = new float[3];
    public final float[] I2 = new float[3];
    public final float[] J2 = new float[4];
    public final float[] K2 = new float[3];

    static {
        float f = 0.0f;
        for (int i = -12; i <= 12; i++) {
            float f2 = i / 9.2f;
            float fExp = ((float) Math.exp((-0.5f) * f2 * f2)) * ((float) Math.cos((((double) i) * 1.5707963267948966d) / 13.0d));
            L2[i + 12] = fExp;
            f += fExp;
        }
        int i2 = 0;
        while (true) {
            float[] fArr = L2;
            if (i2 >= fArr.length) {
                return;
            }
            fArr[i2] = fArr[i2] / f;
            i2++;
        }
    }

    public r61(int i, MainActivity mainActivity, boolean z, boolean z2) {
        float[] fArr = new float[9];
        this.g = fArr;
        this.J0 = -1.0f;
        this.K0 = 0.0f;
        this.d = (SensorManager) mainActivity.getSystemService("sensor");
        this.f = z;
        int i2 = ((i % 360) + 360) % 360;
        this.e = z2;
        float f = z ? -1.0f : 1.0f;
        float f2 = z ? 1.0f : -1.0f;
        fArr[0] = f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = -1.0f;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = f2;
        if (i2 == 0) {
            this.J0 = 0.0f;
            this.K0 = 1.0f;
        } else if (i2 == 180) {
            this.J0 = 0.0f;
            this.K0 = -1.0f;
        } else if (i2 == 270) {
            this.J0 = z ? -1.0f : 1.0f;
            this.K0 = 0.0f;
        } else {
            this.J0 = z ? 1.0f : -1.0f;
            this.K0 = 0.0f;
        }
    }

    public static float B(float f, float f2) {
        if (f2 <= 1.0E-6f) {
            return 0.0f;
        }
        float fAbs = Math.abs(f);
        float f3 = 0.84f * f2;
        if (fAbs <= f3) {
            return f;
        }
        float f4 = f2 - f3;
        float fTanh = (f4 * ((float) Math.tanh((fAbs - f3) / Math.max(1.0E-6f, f4)))) + f3;
        return f >= 0.0f ? Math.min(f2, fTanh) : Math.max(-f2, -fTanh);
    }

    public static float d(float f, float f2) {
        float f3 = -f2;
        if (f < f3) {
            return f3;
        }
        return f > f2 ? f2 : f;
    }

    public static float e(int i, int i2) {
        double d = 0.7853982f;
        float fAbs = Math.abs((float) Math.cos(d));
        float fAbs2 = Math.abs((float) Math.sin(d));
        float fMax = Math.max(1.0f, i);
        float fMax2 = Math.max(1.0f, i2);
        return 1.0f / Math.max(z1.B(fMax2, fMax, fAbs2, fAbs), ((fMax / fMax2) * fAbs2) + fAbs);
    }

    public static boolean i(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < 4; i++) {
            float f7 = (i & 1) == 0 ? -f3 : f3;
            float f8 = (i & 2) == 0 ? -f4 : f4;
            float f9 = (f7 * f) - (f8 * f2);
            float f10 = (f8 * f) + (f7 * f2);
            float f11 = (fArr[1] * f10) + (fArr[0] * f9) + fArr[2];
            float f12 = (fArr[4] * f10) + (fArr[3] * f9) + fArr[5];
            float f13 = (fArr[7] * f10) + (fArr[6] * f9) + fArr[8];
            if (f13 < 0.25f) {
                fArr2[0] = 1000.0f;
                fArr2[1] = 1000.0f;
                return false;
            }
            float f14 = 1.0f / f13;
            float fAbs = Math.abs(f11 * f14);
            float fAbs2 = Math.abs(f12 * f14);
            if (fAbs > f5) {
                f5 = fAbs;
            }
            if (fAbs2 > f6) {
                f6 = fAbs2;
            }
        }
        fArr2[0] = f5;
        fArr2[1] = f6;
        return true;
    }

    public static void w(float f, float f2, float f3, float f4, float[] fArr) {
        float f5 = f * f4;
        float f6 = f2 * f4;
        float f7 = f3 * f4;
        float fSqrt = (float) Math.sqrt((f7 * f7) + (f6 * f6) + (f5 * f5));
        if (fSqrt < 1.0E-8f) {
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            return;
        }
        float f8 = f5 / fSqrt;
        float f9 = f6 / fSqrt;
        float f10 = f7 / fSqrt;
        double d = fSqrt;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f11 = 1.0f - fCos;
        fArr[0] = z1.A(f8, f8, f11, fCos);
        float f12 = f8 * f9 * f11;
        float f13 = f10 * fSin;
        fArr[1] = f12 - f13;
        float f14 = f8 * f10 * f11;
        float f15 = f9 * fSin;
        fArr[2] = f14 + f15;
        fArr[3] = f12 + f13;
        fArr[4] = z1.A(f9, f9, f11, fCos);
        float f16 = f9 * f10 * f11;
        float f17 = f8 * fSin;
        fArr[5] = f16 - f17;
        fArr[6] = f14 - f15;
        fArr[7] = f16 + f17;
        fArr[8] = z1.A(f10, f10, f11, fCos);
    }

    public final void A(boolean z) {
        if (this.L != z) {
            this.L = z;
            if (this.A1 < 6) {
                this.o1 = z ? 0.86f : 1.0f;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[Catch: all -> 0x003f, Exception -> 0x00ae, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ae, blocks: (B:40:0x008e, B:42:0x0098, B:46:0x00a4), top: B:79:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized boolean C() {
        boolean zRegisterListener;
        boolean zRegisterListener2;
        if (this.d != null && !this.B2) {
            HandlerThread handlerThread = new HandlerThread("SoftEis", -8);
            this.h = handlerThread;
            handlerThread.start();
            this.i = new Handler(this.h.getLooper());
            boolean z = true;
            Sensor defaultSensor = this.d.getDefaultSensor(1);
            boolean z2 = false;
            try {
                Sensor defaultSensor2 = this.d.getDefaultSensor(4);
                if (defaultSensor2 == null) {
                    defaultSensor2 = this.d.getDefaultSensor(16);
                }
                if (defaultSensor2 != null) {
                    try {
                        zRegisterListener = this.d.registerListener(this, defaultSensor2, 0, this.i);
                    } catch (SecurityException unused) {
                        zRegisterListener = this.d.registerListener(this, defaultSensor2, 1, this.i);
                    }
                    if (zRegisterListener) {
                        this.U = 1;
                        if (defaultSensor != null) {
                            try {
                                this.d.registerListener(this, defaultSensor, 1, this.i);
                            } catch (Exception unused2) {
                            }
                        }
                    }
                } else {
                    zRegisterListener = false;
                }
            } catch (Exception unused3) {
            }
            if (!zRegisterListener) {
                try {
                    Sensor defaultSensor3 = this.d.getDefaultSensor(15);
                    if (defaultSensor3 != null) {
                        try {
                            zRegisterListener = this.d.registerListener(this, defaultSensor3, 0, this.i);
                        } catch (SecurityException unused4) {
                            zRegisterListener = this.d.registerListener(this, defaultSensor3, 1, this.i);
                        }
                        if (zRegisterListener) {
                            this.U = 2;
                        }
                    }
                } catch (Exception unused5) {
                    zRegisterListener = false;
                }
            }
            if (zRegisterListener) {
                z2 = zRegisterListener;
            } else if (defaultSensor == null) {
                try {
                    defaultSensor = this.d.getDefaultSensor(9);
                    if (defaultSensor != null) {
                        zRegisterListener2 = this.d.registerListener(this, defaultSensor, 1, this.i);
                        if (zRegisterListener2) {
                            u();
                            this.U = 3;
                            this.V = true;
                        }
                        z2 = zRegisterListener2;
                    } else {
                        z2 = zRegisterListener;
                    }
                } catch (Exception unused6) {
                }
            } else if (defaultSensor != null) {
                try {
                    zRegisterListener2 = this.d.registerListener(this, defaultSensor, 1, this.i);
                } catch (SecurityException unused7) {
                    zRegisterListener2 = false;
                }
                if (zRegisterListener2) {
                    u();
                    this.U = 3;
                    this.V = true;
                }
                z2 = zRegisterListener2;
            } else {
                z2 = zRegisterListener;
            }
            if (z2 || (!this.Z && this.Y == 0)) {
                z = z2;
            } else {
                u();
                this.U = 4;
                this.V = true;
                HandlerThread handlerThread2 = this.h;
                if (handlerThread2 != null) {
                    handlerThread2.quitSafely();
                    this.h = null;
                }
                this.i = null;
            }
            this.B2 = z;
            if (!z) {
                F();
            } else if (this.U < 3 && this.i != null) {
                this.i.postDelayed(new ny(this.U, 2, this), 1200L);
            }
            return z;
        }
        return this.B2;
    }

    public final void D(float f, float f2, int i) {
        synchronized (this.h2) {
            this.j2 = new long[4096];
            this.k2 = new float[16384];
            this.l2 = new float[4096];
            this.m2 = 0;
            this.n2 = new long[1024];
            this.o2 = new long[1024];
            this.p2 = new float[1024];
            this.q2 = new float[1024];
            this.r2 = 0;
            this.s2 = f2 > 1.0E-4f ? f2 : this.g0;
            this.t2 = i;
            synchronized (this.j) {
                try {
                    int i2 = this.p;
                    if (i2 > 0) {
                        int iMin = Math.min(i2, 400);
                        int i3 = ((this.o - iMin) + 8192) % 8192;
                        for (int i4 = 0; i4 < iMin; i4++) {
                            int i5 = (i3 + i4) % 8192;
                            int i6 = i5 * 4;
                            long j = this.k[i5];
                            float[] fArr = this.l;
                            a(j, fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3], this.n[i5]);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.i2 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final String E() {
        float f;
        String str;
        String str2;
        String string;
        synchronized (this.j) {
            try {
                long j = this.z2;
                if (j > 10) {
                    long j2 = this.M;
                    long j3 = this.A2;
                    if (j2 > j3) {
                        f = (j * 1.0E9f) / (j2 - j3);
                    } else {
                        f = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                if (this.U == 1) {
                    str = "HybridGyro+Flow";
                } else if (this.U == 2) {
                    str = "HybridRotVec+Flow";
                } else {
                    str = this.U == 3 ? "VirtualGyro(Optical+Accel)" : "VirtualGyro(Optical)";
                }
                if (this.Y == 2) {
                    str2 = "360°";
                } else {
                    str2 = this.Y == 1 ? "±45°" : "OFF";
                }
                StringBuilder sb = new StringBuilder("Gyroflow");
                sb.append(this.W ? "3D" : "2D");
                sb.append("+Flow ");
                sb.append(str);
                sb.append(" ");
                Locale locale = Locale.US;
                sb.append(String.format(locale, "%.0fHz", Float.valueOf(f)));
                sb.append(" horizon=");
                sb.append(str2);
                sb.append(" ois=");
                sb.append(this.L ? "ON" : "OFF");
                sb.append(String.format(locale, " g=%.2f dt=%+.1fms flow=%.0f%%", Float.valueOf(this.o1), Float.valueOf(this.p1 * 1.0E-6f), Float.valueOf(this.z1 * 100.0f)));
                sb.append(" clock=");
                sb.append(this.e ? "REALTIME" : "UNKNOWN+offset");
                sb.append(String.format(locale, " roll=%.1f°", Float.valueOf(this.T)));
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public final synchronized void F() {
        this.B2 = false;
        try {
            SensorManager sensorManager = this.d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
        }
        HandlerThread handlerThread = this.h;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.h = null;
        }
        this.i = null;
    }

    public final void G(long j, float f, float f2, float f3) {
        int i = this.F1;
        this.B1[i] = j;
        this.C1[i] = f;
        this.D1[i] = f2;
        this.E1[i] = f3;
        this.F1 = (i + 1) % 64;
        int i2 = this.G1;
        if (i2 < 64) {
            this.G1 = i2 + 1;
        }
    }

    public final float H(float f, long j, boolean z) {
        if (!z || !this.F2) {
            this.v0 = 1.0f;
            this.w0 = j;
            return 1.0f;
        }
        long j2 = this.w0;
        if (j2 > 0 && j <= j2) {
            return this.v0;
        }
        float fMin = j2 > 0 ? Math.min(0.1f, (j - j2) * 1.0E-9f) : 0.033f;
        this.w0 = j;
        float fMax = f > 0.82f ? Math.max(0.9f, 1.0f - ((f - 0.82f) * 0.2f)) : 1.0f;
        float fExp = 1.0f - ((float) Math.exp((-fMin) / (fMax < this.v0 ? 0.24f : 2.8f)));
        float f2 = this.v0;
        float fA = z1.a(fMax, f2, fExp, f2);
        this.v0 = fA;
        if (fA > 0.9992f) {
            this.v0 = 1.0f;
        }
        return this.v0;
    }

    public final void I(float f, float f2) {
        if (Math.abs(f - this.O0) >= 1.0E-4f || Math.abs(f2 - this.P0) >= 0.5f) {
            float fMax = 1.0f / Math.max(0.001f, f);
            float fMin = Math.min(f2, 0.42f * fMax);
            if (fMin <= 1.0f || fMax <= 25.0f) {
                this.Q0 = 1.0f;
                this.R0 = 0.0f;
                this.S0 = 0.0f;
                this.T0 = 0.0f;
                this.U0 = 0.0f;
            } else {
                double dTan = Math.tan((((double) fMin) * 3.141592653589793d) / ((double) fMax));
                double d = dTan * dTan;
                double d2 = dTan * 1.4142135623730951d;
                double d3 = 1.0d / ((d2 + 1.0d) + d);
                float f3 = (float) (d * d3);
                this.Q0 = f3;
                this.R0 = (float) (d * 2.0d * d3);
                this.S0 = f3;
                this.T0 = (float) ((d - 1.0d) * 2.0d * d3);
                this.U0 = (float) (((1.0d - d2) + d) * d3);
            }
            this.O0 = f;
            this.P0 = f2;
        }
    }

    public final void J(float f, float f2, long j) {
        float fAtan2;
        float f3;
        double d;
        float f4;
        float f5;
        float f6;
        float fMax;
        float fCos;
        float f7;
        float f8;
        float f9 = this.r;
        float f10 = this.t;
        float f11 = this.q;
        float f12 = this.s;
        float fC = z1.C(f11, f12, f9 * f10, 2.0f);
        float fX = z1.x(f12, f10, f11 * f9, 2.0f);
        float f13 = (f10 * f10) + (((f11 * f11) - (f9 * f9)) - (f12 * f12));
        double d2 = fC;
        double d3 = fX;
        float fHypot = (float) Math.hypot(d2, d3);
        float fSqrt = (float) Math.sqrt((f13 * f13) + (fX * fX) + (fC * fC));
        float f14 = 0.0f;
        if (fSqrt < 0.001f) {
            fAtan2 = this.S;
        } else {
            float fMin = Math.min(1.0f, Math.max(0.0f, ((fHypot / fSqrt) - 0.06f) / 0.16f));
            if (fMin <= 0.001f) {
                fAtan2 = this.S;
            } else {
                if (!this.f) {
                    d2 = -fC;
                }
                fAtan2 = fMin * ((float) Math.atan2(d2, d3));
            }
        }
        float f15 = fAtan2 - this.S;
        while (f15 > 3.141592653589793d) {
            f15 -= 6.2831855f;
        }
        while (f15 < -3.141592653589793d) {
            f15 += 6.2831855f;
        }
        float f16 = this.R;
        if (f16 < 0.06f) {
            f3 = 0.022f;
        } else {
            f3 = f16 < 0.25f ? 0.012f : 0.004f;
        }
        this.S = (f15 * (this.z2 < 5 ? 1.0f : 1.0f - ((float) Math.exp((-f) / f3)))) + this.S;
        while (true) {
            float f17 = this.S;
            if (f17 <= 3.141592653589793d) {
                break;
            } else {
                this.S = f17 - 6.2831855f;
            }
        }
        while (true) {
            float f18 = this.S;
            d = f18;
            if (d >= -3.141592653589793d) {
                break;
            } else {
                this.S = f18 + 6.2831855f;
            }
        }
        this.T = (float) Math.toDegrees(d);
        float f19 = this.R;
        float f20 = -f;
        this.R = z1.a(1.0f, (float) Math.exp(f20 / 0.065f), f2 - f19, f19);
        if (!this.L || this.V) {
            f4 = 0.0045f;
        } else {
            f4 = this.R < 0.3f ? 0.024f : 0.016f;
        }
        float fExp = this.z2 < 3 ? 1.0f : 1.0f - ((float) Math.exp(f20 / f4));
        float f21 = this.u;
        float f22 = this.q;
        float f23 = this.v;
        float f24 = this.r;
        float f25 = this.w;
        float f26 = this.s;
        float f27 = (f25 * f26) + (f23 * f24) + (f21 * f22);
        float f28 = this.x;
        float f29 = this.t;
        float f30 = (f28 * f29) + f27 < 0.0f ? -1.0f : 1.0f;
        float fB = z1.b(f30, f22, f21, fExp, f21);
        this.u = fB;
        float fB2 = z1.b(f30, f24, f23, fExp, f23);
        this.v = fB2;
        float fB3 = z1.b(f30, f26, f25, fExp, f25);
        this.w = fB3;
        float fB4 = z1.b(f30, f29, f28, fExp, f28);
        this.x = fB4;
        float fSqrt2 = (float) Math.sqrt((fB4 * fB4) + (fB3 * fB3) + (fB2 * fB2) + (fB * fB));
        if (fSqrt2 > 1.0E-6f) {
            this.u /= fSqrt2;
            this.v /= fSqrt2;
            this.w /= fSqrt2;
            this.x /= fSqrt2;
        }
        float fAcos = (((float) Math.acos(Math.min(1.0f, Math.abs((this.x * this.J) + ((this.w * this.I) + ((this.v * this.H) + (this.u * this.G))))))) * 2.0f) / Math.max(0.015f, Math.min(this.b0, this.c0));
        float f31 = this.D2;
        if (this.Y != 0) {
            fMax = Math.max(this.e0, f31 * 1.3f);
        } else {
            if (this.a0) {
                f5 = this.e0;
                f6 = 1.95f;
            } else {
                f5 = this.e0;
                f6 = 1.55f;
            }
            fMax = Math.max(f5, f31 * f6);
        }
        float f32 = this.a0 ? 0.54f : 0.45f;
        float f33 = this.R;
        float f34 = f33 / f32;
        float fMax2 = Math.max(0.0f, Math.min(1.0f, (0.58f - f33) / 0.45f));
        float fExp2 = this.z2 < 3 ? 1.0f : 1.0f - ((float) Math.exp(f20 / Math.max(0.055f, Math.min(13.5f, Math.max(0.14f, ((((((Math.max(0.0f, Math.min(1.0f, (0.8f - fAcos) / 0.36f)) * 9.0f) + 7.5f) * fMax2) * fMax2) + 1.0f) * fMax) * (1.0f / (((0.9f * f34) * f34) + 1.0f)))) * 0.52f)));
        float f35 = this.y;
        float f36 = this.u;
        float f37 = this.z;
        float f38 = this.v;
        float f39 = this.A;
        float f40 = this.w;
        float f41 = (f39 * f40) + (f37 * f38) + (f35 * f36);
        float f42 = this.B;
        float f43 = this.x;
        float f44 = (f42 * f43) + f41 < 0.0f ? -1.0f : 1.0f;
        float fB5 = z1.b(f44, f36, f35, fExp2, f35);
        this.y = fB5;
        float fB6 = z1.b(f44, f38, f37, fExp2, f37);
        this.z = fB6;
        float fB7 = z1.b(f44, f40, f39, fExp2, f39);
        this.A = fB7;
        float fB8 = z1.b(f44, f43, f42, fExp2, f42);
        this.B = fB8;
        float fSqrt3 = (float) Math.sqrt((fB8 * fB8) + (fB7 * fB7) + (fB6 * fB6) + (fB5 * fB5));
        if (fSqrt3 > 1.0E-6f) {
            this.y /= fSqrt3;
            this.z /= fSqrt3;
            this.A /= fSqrt3;
            this.B /= fSqrt3;
        }
        float f45 = this.C;
        float f46 = this.y;
        float f47 = this.D;
        float f48 = this.z;
        float f49 = this.E;
        float f50 = this.A;
        float f51 = (f49 * f50) + (f47 * f48) + (f45 * f46);
        float f52 = this.F;
        float f53 = this.B;
        float f54 = (f52 * f53) + f51 < 0.0f ? -1.0f : 1.0f;
        float fB9 = z1.b(f54, f46, f45, fExp2, f45);
        this.C = fB9;
        float fB10 = z1.b(f54, f48, f47, fExp2, f47);
        this.D = fB10;
        float fB11 = z1.b(f54, f50, f49, fExp2, f49);
        this.E = fB11;
        float fB12 = z1.b(f54, f53, f52, fExp2, f52);
        this.F = fB12;
        float fSqrt4 = (float) Math.sqrt((fB12 * fB12) + (fB11 * fB11) + (fB10 * fB10) + (fB9 * fB9));
        if (fSqrt4 > 1.0E-6f) {
            this.C /= fSqrt4;
            this.D /= fSqrt4;
            this.E /= fSqrt4;
            this.F /= fSqrt4;
        }
        float f55 = this.G;
        float f56 = this.C;
        float f57 = this.H;
        float f58 = this.D;
        float f59 = this.I;
        float f60 = this.E;
        float f61 = (f59 * f60) + (f57 * f58) + (f55 * f56);
        float f62 = this.J;
        float f63 = this.F;
        float f64 = (f62 * f63) + f61 >= 0.0f ? 1.0f : -1.0f;
        float fB13 = z1.b(f64, f56, f55, fExp2, f55);
        this.G = fB13;
        float fB14 = z1.b(f64, f58, f57, fExp2, f57);
        this.H = fB14;
        float fB15 = z1.b(f64, f60, f59, fExp2, f59);
        this.I = fB15;
        float fB16 = z1.b(f64, f63, f62, fExp2, f62);
        this.J = fB16;
        float fSqrt5 = (float) Math.sqrt((fB16 * fB16) + (fB15 * fB15) + (fB14 * fB14) + (fB13 * fB13));
        if (fSqrt5 > 1.0E-6f) {
            this.G /= fSqrt5;
            this.H /= fSqrt5;
            this.I /= fSqrt5;
            this.J /= fSqrt5;
        }
        float[] fArr = this.g;
        float f65 = fArr[0];
        float f66 = fArr[4];
        float f67 = fArr[8];
        float f68 = this.u;
        float f69 = this.G;
        float f70 = this.v;
        float f71 = this.H;
        float f72 = this.w;
        float f73 = this.I;
        float f74 = this.x;
        float f75 = this.J;
        float f76 = (f74 * f75) + (f72 * f73) + (f70 * f71) + (f68 * f69);
        float f77 = (f74 * f73) + (((f68 * f71) - (f70 * f69)) - (f72 * f75));
        float f78 = (((f70 * f75) + (f68 * f73)) - (f72 * f69)) - (f74 * f71);
        float f79 = ((f72 * f71) + ((f68 * f75) - (f70 * f73))) - (f74 * f69);
        if (f76 < 0.0f) {
            f76 = -f76;
            f77 = -f77;
            f78 = -f78;
            f79 = -f79;
        }
        float fSqrt6 = (float) Math.sqrt((f79 * f79) + (f78 * f78) + (f77 * f77));
        if (fSqrt6 > 1.0E-6f) {
            float fAtan3 = (((float) Math.atan2(fSqrt6, f76)) * 2.0f) / fSqrt6;
            float f80 = f77 * f65 * fAtan3;
            float f81 = f78 * f66 * fAtan3;
            float f82 = f79 * f67 * fAtan3;
            float fB17 = B(f80, this.b0);
            float fB18 = B(f81, this.c0);
            float fB19 = this.Y != 0 ? 0.0f : B(f82, this.d0);
            if (Math.abs(fB17 - f80) > 1.0E-6f || Math.abs(fB18 - f81) > 1.0E-6f || Math.abs(fB19 - f82) > 1.0E-6f) {
                float f83 = f65 * fB17;
                float f84 = f66 * fB18;
                float f85 = f67 * fB19;
                float fSqrt7 = (float) Math.sqrt((f85 * f85) + (f84 * f84) + (f83 * f83));
                if (fSqrt7 < 1.0E-6f) {
                    f8 = 0.0f;
                    f7 = 0.0f;
                    fCos = 1.0f;
                } else {
                    double d4 = 0.5f * fSqrt7;
                    float fSin = ((float) Math.sin(d4)) / fSqrt7;
                    fCos = (float) Math.cos(d4);
                    f14 = f83 * fSin;
                    f7 = f84 * fSin;
                    f8 = f85 * fSin;
                }
                float f86 = this.u;
                float f87 = this.v;
                float f88 = this.w;
                float f89 = this.x;
                float f90 = (((f86 * fCos) - (f87 * f14)) - (f88 * f7)) - (f89 * f8);
                this.G = f90;
                float f91 = ((f88 * f8) + ((f87 * fCos) + (f86 * f14))) - (f89 * f7);
                this.H = f91;
                float f92 = (f89 * f14) + (f88 * fCos) + ((f86 * f7) - (f87 * f8));
                this.I = f92;
                float f93 = (f89 * fCos) + (((f87 * f7) + (f86 * f8)) - (f88 * f14));
                this.J = f93;
                float f94 = (f90 * 0.45f) + (this.y * 0.55f);
                this.y = f94;
                float f95 = (f91 * 0.45f) + (this.z * 0.55f);
                this.z = f95;
                float f96 = (f92 * 0.45f) + (this.A * 0.55f);
                this.A = f96;
                float f97 = (f93 * 0.45f) + (this.B * 0.55f);
                this.B = f97;
                float fSqrt8 = (float) Math.sqrt((f97 * f97) + (f96 * f96) + (f95 * f95) + (f94 * f94));
                if (fSqrt8 > 1.0E-6f) {
                    this.y /= fSqrt8;
                    this.z /= fSqrt8;
                    this.A /= fSqrt8;
                    this.B /= fSqrt8;
                }
                float f98 = (this.G * 0.55f) + (this.C * 0.45f);
                this.C = f98;
                float f99 = (this.H * 0.55f) + (this.D * 0.45f);
                this.D = f99;
                float f100 = (this.I * 0.55f) + (this.E * 0.45f);
                this.E = f100;
                float f101 = (this.J * 0.55f) + (this.F * 0.45f);
                this.F = f101;
                float fSqrt9 = (float) Math.sqrt((f101 * f101) + (f100 * f100) + (f99 * f99) + (f98 * f98));
                if (fSqrt9 > 1.0E-6f) {
                    this.C /= fSqrt9;
                    this.D /= fSqrt9;
                    this.E /= fSqrt9;
                    this.F /= fSqrt9;
                }
            }
        }
        long[] jArr = this.k;
        int i = this.o;
        jArr[i] = j;
        int i2 = i * 4;
        float[] fArr2 = this.l;
        fArr2[i2] = this.u;
        int i3 = i2 + 1;
        fArr2[i3] = this.v;
        int i4 = i2 + 2;
        fArr2[i4] = this.w;
        int i5 = i2 + 3;
        fArr2[i5] = this.x;
        float[] fArr3 = this.m;
        fArr3[i2] = this.G;
        fArr3[i3] = this.H;
        fArr3[i4] = this.I;
        fArr3[i5] = this.J;
        this.n[i] = this.S;
        this.o = (i + 1) % 8192;
        int i6 = this.p;
        if (i6 < 8192) {
            this.p = i6 + 1;
        }
        if (this.i2) {
            synchronized (this.h2) {
                try {
                    if (this.i2) {
                        a(j, this.u, this.v, this.w, this.x, this.S);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void K(long j, float f, float f2, float f3) {
        float fA;
        float f4;
        float fA2;
        float fA3 = 0.0f;
        if (!this.K) {
            if (this.R1) {
                z(this.O1, this.P1, this.Q1);
            } else {
                z(0.0f, 9.81f, 0.0f);
            }
        }
        long j2 = this.K1;
        if (j2 == 0) {
            this.K1 = j;
            this.M = j;
            this.A2 = j;
            return;
        }
        if (j <= this.M1) {
            return;
        }
        float f5 = (j - j2) * 1.0E-9f;
        this.K1 = j;
        if (f5 <= 0.0f) {
            return;
        }
        if (f5 > 0.25f) {
            f4 = 0.033f;
            fA2 = 0.0f;
            fA = 0.0f;
        } else {
            fA3 = f;
            fA = f3;
            f4 = f5;
            fA2 = f2;
        }
        float fSqrt = ((float) Math.sqrt((fA * fA) + ((fA2 * fA2) + (fA3 * fA3)))) / Math.max(f4, 0.004f);
        if (this.R1) {
            float f6 = this.O1;
            float f7 = this.P1;
            float f8 = (f7 * f7) + (f6 * f6);
            float f9 = this.Q1;
            float fSqrt2 = (float) Math.sqrt((f9 * f9) + f8);
            if (fSqrt2 > 7.5f && fSqrt2 < 12.2f) {
                float f10 = this.O1 / fSqrt2;
                float f11 = this.P1 / fSqrt2;
                float f12 = this.Q1 / fSqrt2;
                float f13 = this.r;
                float f14 = this.t;
                float f15 = this.q;
                float f16 = this.s;
                float fC = z1.C(f15, f16, f13 * f14, 2.0f);
                float fX = z1.x(f16, f14, f15 * f13, 2.0f);
                float f17 = (f14 * f14) + (((f15 * f15) - (f13 * f13)) - (f16 * f16));
                float f18 = (f11 * f17) - (f12 * fX);
                float f19 = (f12 * fC) - (f17 * f10);
                float f20 = (f10 * fX) - (f11 * fC);
                float f21 = this.S1 / 1.1f;
                float f22 = fSqrt / 0.9f;
                float f23 = (((1.0f / ((f21 * f21) + 1.0f)) * 0.88f * (1.0f / ((f22 * f22) + 1.0f))) + 0.12f) * (this.Y != 0 ? 2.4f : 1.2f);
                fA3 = z1.A(f23, f18, f4, fA3);
                fA2 = z1.A(f23, f19, f4, fA2);
                fA = z1.A(f23, f20, f4, fA);
            }
        }
        float fSqrt3 = (float) Math.sqrt((fA * fA) + (fA2 * fA2) + (fA3 * fA3));
        if (fSqrt3 > 1.0E-8f) {
            double d = 0.5f * fSqrt3;
            float fSin = ((float) Math.sin(d)) / fSqrt3;
            float fCos = (float) Math.cos(d);
            float f24 = fA3 * fSin;
            float f25 = fA2 * fSin;
            float f26 = fA * fSin;
            float f27 = this.q;
            float f28 = this.r;
            float f29 = this.s;
            float f30 = this.t;
            float f31 = (((f27 * fCos) - (f28 * f24)) - (f29 * f25)) - (f30 * f26);
            float f32 = ((f29 * f26) + ((f28 * fCos) + (f27 * f24))) - (f30 * f25);
            float f33 = (f30 * f24) + (f29 * fCos) + ((f27 * f25) - (f28 * f26));
            float f34 = (f30 * fCos) + (((f28 * f25) + (f27 * f26)) - (f29 * f24));
            float fSqrt4 = (float) Math.sqrt((f34 * f34) + (f33 * f33) + (f32 * f32) + (f31 * f31));
            if (Float.isFinite(fSqrt4) && fSqrt4 > 1.0E-6f) {
                this.q = f31 / fSqrt4;
                this.r = f32 / fSqrt4;
                this.s = f33 / fSqrt4;
                this.t = f34 / fSqrt4;
            }
        }
        this.z2++;
        this.M = j;
        this.M1 = j;
        J(f4, fSqrt, j);
    }

    public final void a(long j, float f, float f2, float f3, float f4, float f5) {
        int i = this.m2;
        if (i >= 260000) {
            return;
        }
        long[] jArr = this.j2;
        if (i >= jArr.length) {
            int iMin = Math.min(260000, jArr.length * 2);
            this.j2 = Arrays.copyOf(this.j2, iMin);
            this.k2 = Arrays.copyOf(this.k2, iMin * 4);
            this.l2 = Arrays.copyOf(this.l2, iMin);
        }
        long[] jArr2 = this.j2;
        int i2 = this.m2;
        jArr2[i2] = j;
        int i3 = i2 * 4;
        float[] fArr = this.k2;
        fArr[i3] = f;
        fArr[i3 + 1] = f2;
        fArr[i3 + 2] = f3;
        fArr[i3 + 3] = f4;
        this.l2[i2] = f5;
        this.m2 = i2 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0509  */
    /* JADX WARN: Code duplicated, block: B:115:0x050f  */
    /* JADX WARN: Code duplicated, block: B:117:0x052e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0540  */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v22 */
    public final boolean b(float[] fArr, float[] fArr2, float f, float f2, int i, float f3, float f4, float f5, float f6, float f7, long j, float[] fArr3) {
        float f8;
        float f9;
        float f10;
        float fSin;
        float fCos;
        float f11;
        int i2;
        float f12;
        float[] fArr4;
        float f13;
        float[] fArr5;
        long j2;
        ?? r5;
        float fMax = Math.max(1.0E-4f, f4);
        float fMax2 = Math.max(1.0E-4f, f5);
        float f14 = fMax * 0.55f;
        float f15 = fMax * 0.985f;
        float fMax3 = Math.max(f14, f15 - this.L0);
        float f16 = fMax2 * 0.55f;
        float f17 = 0.985f * fMax2;
        float fMax4 = Math.max(f16, f17 - this.M0);
        float f18 = fArr[0];
        float f19 = fArr2[0];
        float f20 = fArr[1];
        float f21 = fArr2[1];
        float f22 = fArr[2];
        float f23 = fArr2[2];
        float f24 = fArr[3];
        float f25 = fArr2[3];
        float f26 = (f24 * f25) + (f22 * f23) + (f20 * f21) + (f18 * f19);
        float f27 = (f24 * f23) + (((f18 * f21) - (f20 * f19)) - (f22 * f25));
        float f28 = (((f20 * f25) + (f18 * f23)) - (f22 * f19)) - (f24 * f21);
        float f29 = ((f22 * f21) + ((f18 * f25) - (f20 * f23))) - (f24 * f19);
        if (f26 < 0.0f) {
            f26 = -f26;
            f27 = -f27;
            f28 = -f28;
            f29 = -f29;
        }
        float f30 = f29;
        float fSqrt = (float) Math.sqrt((f29 * f29) + (f28 * f28) + (f27 * f27));
        float[] fArr6 = this.g;
        float f31 = fArr6[0];
        float f32 = fArr6[4];
        float f33 = fArr6[8];
        if (fSqrt > 1.0E-7f) {
            float fAtan2 = ((((float) Math.atan2(fSqrt, f26)) * 2.0f) * j()) / fSqrt;
            f9 = f31 * f27 * fAtan2;
            f10 = f32 * f28 * fAtan2;
            f8 = f33 * f30 * fAtan2;
        } else {
            f8 = 0.0f;
            f9 = 0.0f;
            f10 = 0.0f;
        }
        float f34 = f10 + f;
        float f35 = f9 - f2;
        boolean z = i != 0;
        float fB = B(f35, this.b0);
        float fB2 = B(f34, this.c0);
        float fB3 = z ? 0.0f : B(f8, this.d0);
        if (z) {
            double d = f3;
            fCos = (float) Math.cos(d);
            fSin = (float) Math.sin(d);
        } else {
            fSin = 0.0f;
            fCos = 1.0f;
        }
        if (!this.X) {
            float f36 = fMax * f6;
            float f37 = fMax2 * f7;
            w(0.0f, 0.0f, 0.0f, 1.0f, this.D0);
            if (!i(fCos, fSin, f36, f37, this.D0, this.E0)) {
                return false;
            }
            w(fB, fB2, fB3, 1.0f, this.D0);
            i(fCos, fSin, f36, f37, this.D0, this.F0);
            float f38 = this.F0[0];
            float f39 = this.E0[0];
            float fMax5 = (f38 - f39) / Math.max(1.0E-4f, fMax3 - f39);
            float f40 = this.F0[1];
            float f41 = this.E0[1];
            float fH = H(Math.max(0.0f, Math.max(fMax5, (f40 - f41) / Math.max(1.0E-4f, fMax4 - f41))), j, !z);
            float f42 = f6 * fH;
            float f43 = fH * f7;
            float f44 = fMax * f42;
            float f45 = fMax2 * f43;
            if (z) {
                float fAbs = Math.abs(fCos);
                float fAbs2 = Math.abs(fSin);
                float f46 = (f45 * fAbs2) + (f44 * fAbs);
                float f47 = (fAbs * f45) + (fAbs2 * f44);
                if (f46 > fMax3 || f47 > fMax4) {
                    float fMin = Math.min(fMax3 / Math.max(1.0E-5f, f46), fMax4 / Math.max(1.0E-5f, f47));
                    f42 *= fMin;
                    f43 *= fMin;
                    f44 = fMax * f42;
                    f45 = fMax2 * f43;
                }
            }
            w(0.0f, 0.0f, 0.0f, 1.0f, this.D0);
            float f48 = fCos;
            float f49 = fSin;
            float f50 = f44;
            float f51 = f45;
            i(f48, f49, f50, f51, this.D0, this.E0);
            w(fB, fB2, fB3, 1.0f, this.D0);
            boolean zI = i(f48, f49, f50, f51, this.D0, this.F0);
            float f52 = this.F0[0];
            float f53 = this.E0[0];
            float fMax6 = (f52 - f53) / Math.max(1.0E-4f, fMax3 - f53);
            float f54 = this.F0[1];
            float f55 = this.E0[1];
            float fMax7 = Math.max(0.0f, Math.max(fMax6, (f54 - f55) / Math.max(1.0E-4f, fMax4 - f55)));
            float fTanh = zI ? fMax7 > 0.82f ? ((((float) Math.tanh((fMax7 - 0.82f) / 0.18f)) * 0.18f) + 0.82f) / fMax7 : 1.0f : 0.35f;
            w(fB, fB2, fB3, fTanh, this.D0);
            if (i(fCos, fSin, f44, f45, this.D0, this.F0)) {
                float[] fArr7 = this.F0;
                if (fArr7[0] > fMax3 || fArr7[1] > fMax4) {
                    f11 = 0.0f;
                    for (i2 = 0; i2 < 8; i2++) {
                        f12 = (f11 + fTanh) * 0.5f;
                        w(fB, fB2, fB3, f12, this.D0);
                        if (i(fCos, fSin, f44, f45, this.D0, this.F0)) {
                            fArr4 = this.F0;
                            if (fArr4[0] <= fMax3 || fArr4[1] > fMax4) {
                                fTanh = f12;
                            } else {
                                f11 = f12;
                            }
                        } else {
                            fTanh = f12;
                        }
                    }
                    w(fB, fB2, fB3, f11, this.D0);
                }
            } else {
                f11 = 0.0f;
                while (i2 < 8) {
                    f12 = (f11 + fTanh) * 0.5f;
                    w(fB, fB2, fB3, f12, this.D0);
                    if (i(fCos, fSin, f44, f45, this.D0, this.F0)) {
                        fArr4 = this.F0;
                        if (fArr4[0] <= fMax3) {
                            fTanh = f12;
                        } else {
                            fTanh = f12;
                        }
                    } else {
                        fTanh = f12;
                    }
                }
                w(fB, fB2, fB3, f11, this.D0);
            }
            fArr3[0] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[2] = fCos;
            fArr3[3] = fSin;
            fArr3[4] = f42;
            fArr3[5] = f43;
            fArr3[6] = 1.0f;
            float[] fArr8 = this.D0;
            fArr3[7] = fArr8[0];
            fArr3[8] = fArr8[3];
            fArr3[9] = fArr8[6];
            fArr3[10] = fArr8[1];
            fArr3[11] = fArr8[4];
            fArr3[12] = fArr8[7];
            fArr3[13] = fArr8[2];
            fArr3[14] = fArr8[5];
            fArr3[15] = fArr8[8];
            this.q0 = false;
            this.L0 = 0.0f;
            this.M0 = 0.0f;
            return true;
        }
        float fMax8 = Math.max(f14, f15 - this.L0);
        float fMax9 = Math.max(f16, f17 - this.M0);
        if (z) {
            f13 = fB3;
        } else {
            float fAbs3 = Math.abs(fB3);
            if (fAbs3 < 0.0028f) {
                f13 = 0.0f;
            } else {
                if (fAbs3 < 0.0075f) {
                    float f56 = (fAbs3 - 0.0028f) / 0.0047f;
                    fB3 *= (3.0f - (f56 * 2.0f)) * f56 * f56;
                }
                f13 = fB3;
            }
        }
        float f57 = fMax * f6;
        float f58 = fMax2 * f7;
        float f59 = f13;
        boolean z2 = z;
        v(fB, fB2, f59, 0.0f, z2, f3, f57, f58, this.E0);
        v(fB, fB2, f59, 1.0f, z2, f3, f57, f58, this.F0);
        float[] fArr9 = this.F0;
        float f60 = fArr9[0];
        float[] fArr10 = this.E0;
        float f61 = fArr10[0];
        float fMax10 = (f60 - f61) / Math.max(1.0E-4f, fMax8 - f61);
        float f62 = fArr9[1];
        float f63 = fArr10[1];
        float fH2 = H(Math.max(0.0f, Math.max(fMax10, (f62 - f63) / Math.max(1.0E-4f, fMax9 - f63))), j, !z);
        float f64 = f6 * fH2;
        float f65 = fH2 * f7;
        float f66 = fMax * f64;
        float f67 = fMax2 * f65;
        if (z) {
            double d2 = f3;
            fArr5 = fArr10;
            float fAbs4 = Math.abs((float) Math.cos(d2));
            float fAbs5 = Math.abs((float) Math.sin(d2));
            float f68 = (f67 * fAbs5) + (f66 * fAbs4);
            float f69 = (fAbs4 * f67) + (fAbs5 * f66);
            if (f68 > fMax8 || f69 > fMax9) {
                float fMin2 = Math.min(fMax8 / Math.max(1.0E-5f, f68), fMax9 / Math.max(1.0E-5f, f69));
                f64 *= fMin2;
                f65 *= fMin2;
                f66 = fMax * f64;
                f67 = fMax2 * f65;
            }
        } else {
            fArr5 = fArr10;
        }
        float f70 = f65;
        float f71 = f64;
        float f72 = f66;
        float f73 = f67;
        float f74 = f13;
        boolean z3 = z;
        v(fB, fB2, f74, 0.0f, z3, f3, f72, f73, this.E0);
        v(fB, fB2, f74, 1.0f, z3, f3, f72, f73, this.F0);
        float f75 = fArr9[0];
        float f76 = fArr5[0];
        float fMax11 = (f75 - f76) / Math.max(1.0E-4f, fMax8 - f76);
        float f77 = fArr9[1];
        float f78 = fArr5[1];
        float fMax12 = Math.max(0.0f, Math.max(fMax11, (f77 - f78) / Math.max(1.0E-4f, fMax9 - f78)));
        float fTanh2 = fMax12 > 0.82f ? ((((float) Math.tanh((fMax12 - 0.82f) / 0.18f)) * 0.18f) + 0.82f) / fMax12 : 1.0f;
        v(fB, fB2, f13, fTanh2, z, f3, f72, f73, this.F0);
        if (fArr9[0] > fMax8 || fArr9[1] > fMax9) {
            int i3 = 0;
            float f79 = fTanh2;
            fTanh2 = 0.0f;
            for (int i4 = 8; i3 < i4; i4 = 8) {
                float f80 = (fTanh2 + f79) * 0.5f;
                int i5 = i3;
                v(fB, fB2, f13, f80, z, f3, f72, f73, this.F0);
                if (fArr9[0] > fMax8 || fArr9[1] > fMax9) {
                    f79 = f80;
                } else {
                    fTanh2 = f80;
                }
                i3 = i5 + 1;
            }
            v(fB, fB2, f13, fTanh2, z, f3, f72, f73, this.F0);
        }
        float[] fArr11 = this.J2;
        float fD = fArr11[0];
        float f81 = fArr11[1];
        float f82 = z ? f3 : f13 * fTanh2;
        float f83 = fArr11[2];
        float f84 = fArr11[3];
        if (this.q0) {
            j2 = j;
            if (j2 > this.r0) {
                float f85 = f82 - this.u0;
                while (f85 > 3.141592653589793d) {
                    f85 -= 6.2831855f;
                }
                while (f85 < -3.141592653589793d) {
                    f85 += 6.2831855f;
                }
                float fHypot = (float) Math.hypot(fD - this.s0, f81 - this.t0);
                if (fHypot < 4.5E-4f && Math.abs(f85) < 9.0E-4f) {
                    float fMin3 = (Math.min(1.0f, fHypot / 4.5E-4f) * 0.55f) + 0.45f;
                    float f86 = this.s0;
                    float fA = z1.a(fD, f86, fMin3, f86);
                    float f87 = this.t0;
                    float fA2 = z1.a(f81, f87, fMin3, f87);
                    float f88 = (f85 * fMin3) + this.u0;
                    double d3 = f88;
                    float fCos2 = (float) Math.cos(d3);
                    float fSin2 = (float) Math.sin(d3);
                    float fAbs6 = Math.abs(fCos2);
                    float fAbs7 = Math.abs(fSin2);
                    float fMax13 = Math.max(0.0f, fMax8 - ((f73 * fAbs7) + (f72 * fAbs6)));
                    float fMax14 = Math.max(0.0f, fMax9 - ((f73 * fAbs6) + (f72 * fAbs7)));
                    fD = d(fA, fMax13);
                    float fD2 = d(fA2, fMax14);
                    f83 = fCos2;
                    f82 = f88;
                    f84 = fSin2;
                    f81 = fD2;
                }
            }
        } else {
            j2 = j;
        }
        if (!this.q0 || j2 > this.r0) {
            r5 = 1;
            this.q0 = true;
            this.r0 = j2;
            this.s0 = fD;
            this.t0 = f81;
            this.u0 = f82;
        } else {
            r5 = 1;
        }
        fArr3[0] = fD;
        fArr3[r5] = f81;
        fArr3[2] = f83;
        fArr3[3] = f84;
        fArr3[4] = f71;
        fArr3[5] = f70;
        fArr3[6] = 0.0f;
        this.L0 = 0.0f;
        this.M0 = 0.0f;
        return r5;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[Catch: all -> 0x0027, Exception -> 0x00ab, TryCatch #2 {Exception -> 0x00ab, blocks: (B:24:0x002e, B:26:0x0038, B:30:0x004d, B:31:0x004f, B:35:0x0056, B:40:0x0068, B:28:0x0042, B:41:0x0069, B:43:0x0071, B:45:0x007b, B:47:0x0085, B:48:0x0087, B:54:0x0096, B:56:0x0099, B:57:0x009b, B:63:0x00aa), top: B:83:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[Catch: all -> 0x0027, Exception -> 0x00ab, TryCatch #2 {Exception -> 0x00ab, blocks: (B:24:0x002e, B:26:0x0038, B:30:0x004d, B:31:0x004f, B:35:0x0056, B:40:0x0068, B:28:0x0042, B:41:0x0069, B:43:0x0071, B:45:0x007b, B:47:0x0085, B:48:0x0087, B:54:0x0096, B:56:0x0099, B:57:0x009b, B:63:0x00aa), top: B:83:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void c(int i) {
        boolean zRegisterListener;
        Sensor defaultSensor;
        if (this.B2 && this.d != null && this.i != null) {
            synchronized (this.j) {
                if (this.U == i && this.z2 <= 0) {
                    try {
                        this.d.unregisterListener(this);
                    } catch (Exception unused) {
                    }
                    boolean zRegisterListener2 = false;
                    if (i == 1) {
                        try {
                            Sensor defaultSensor2 = this.d.getDefaultSensor(15);
                            if (defaultSensor2 != null) {
                                try {
                                    zRegisterListener = this.d.registerListener(this, defaultSensor2, 0, this.i);
                                } catch (SecurityException unused2) {
                                    zRegisterListener = this.d.registerListener(this, defaultSensor2, 1, this.i);
                                }
                                zRegisterListener2 = zRegisterListener;
                                if (zRegisterListener2) {
                                    synchronized (this.j) {
                                        this.U = 2;
                                        this.M = 0L;
                                    }
                                    this.i.postDelayed(new x1(28, this), 1200L);
                                    return;
                                }
                            }
                            defaultSensor = this.d.getDefaultSensor(1);
                            if (defaultSensor == null) {
                                defaultSensor = this.d.getDefaultSensor(9);
                            }
                            if (defaultSensor != null && (zRegisterListener2 = this.d.registerListener(this, defaultSensor, 1, this.i))) {
                                synchronized (this.j) {
                                    u();
                                    this.U = 3;
                                    this.V = true;
                                    this.M = 0L;
                                }
                            }
                            if (!zRegisterListener2) {
                                synchronized (this.j) {
                                    u();
                                    this.U = 4;
                                    this.V = true;
                                    this.M = 0L;
                                }
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        defaultSensor = this.d.getDefaultSensor(1);
                        if (defaultSensor == null) {
                            defaultSensor = this.d.getDefaultSensor(9);
                        }
                        if (defaultSensor != null) {
                            synchronized (this.j) {
                                u();
                                this.U = 3;
                                this.V = true;
                                this.M = 0L;
                            }
                        }
                        if (!zRegisterListener2) {
                            synchronized (this.j) {
                                u();
                                this.U = 4;
                                this.V = true;
                                this.M = 0L;
                            }
                        }
                    }
                }
            }
        }
    }

    public final float[] f(float[] fArr, float[] fArr2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = fArr[2];
        float f8 = fArr[3];
        float f9 = fArr2[0];
        float f10 = fArr2[1];
        float f11 = fArr2[2];
        float f12 = fArr2[3];
        float f13 = (f8 * f12) + (f7 * f11) + (f6 * f10) + (f5 * f9);
        float f14 = (f8 * f11) + (((f5 * f10) - (f6 * f9)) - (f7 * f12));
        float f15 = (((f6 * f12) + (f5 * f11)) - (f7 * f9)) - (f8 * f10);
        float f16 = ((f7 * f10) + ((f5 * f12) - (f6 * f11))) - (f8 * f9);
        if (f13 < 0.0f) {
            f2 = -f15;
            f = -f16;
            f4 = -f14;
            f3 = -f13;
        } else {
            f = f16;
            f2 = f15;
            f3 = f13;
            f4 = f14;
        }
        float[] fArr3 = this.h0;
        k(f3, f4, f2, f, fArr3);
        double dMax = Math.max(0.35f, fArr3[8]);
        float fAtan2 = (float) Math.atan2(fArr3[2], dMax);
        float[] fArr4 = this.K2;
        fArr4[0] = fAtan2;
        fArr4[1] = (float) Math.atan2(fArr3[5], dMax);
        fArr4[2] = (float) Math.atan2(fArr3[3], fArr3[0]);
        return fArr4;
    }

    public final void g(long j, long j2, float f, float f2, float f3, float f4, float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = this.J0;
        fArr[7] = this.K0;
        this.L0 = 0.0f;
        this.M0 = 0.0f;
        if (!this.Z || this.V || this.U > 2 || j2 <= 1500000) {
            return;
        }
        float fMax = Math.max(1.0E-4f, f > 1.0E-4f ? f : this.f0);
        float fMax2 = Math.max(1.0E-4f, f2 > 1.0E-4f ? f2 : this.g0);
        long jMin = Math.min(22000000L, j2) / 2;
        long jR = r(j, false) + this.p1;
        synchronized (this.j) {
            try {
                int i = this.p;
                if (i < 6) {
                    return;
                }
                int i2 = this.o;
                int i3 = ((i2 - i) + 8192) % 8192;
                int i4 = (i2 + 8191) % 8192;
                long j3 = jR - jMin;
                long[] jArr = this.k;
                if (j3 >= jArr[i3]) {
                    long j4 = jMin + jR;
                    if (j4 <= jArr[i4]) {
                        x(j3, this.G0);
                        x(jR, this.H0);
                        x(j4, this.I0);
                        float fJ = j() * 0.92f;
                        float[] fArr2 = this.g;
                        float f5 = fArr2[0];
                        float f6 = fArr2[4];
                        float f7 = fArr2[8];
                        float[] fArrT = t(f5, f6, f7, fJ, this.G0, this.H0);
                        float f8 = fArrT[0];
                        float f9 = fArrT[1];
                        float f10 = fArrT[2];
                        float[] fArrT2 = t(f5, f6, f7, fJ, this.I0, this.H0);
                        float f11 = fArrT2[0];
                        float f12 = fArrT2[1];
                        float f13 = -f8;
                        float f14 = -f11;
                        float f15 = (fArrT2[2] - f10) * 0.5f;
                        float fMax3 = Math.max(0.002f, Math.max(0.01f, 1.0f - f3) * fMax * 0.36f);
                        float fMax4 = Math.max(0.002f, Math.max(0.01f, 1.0f - f4) * fMax2 * 0.36f);
                        float fB = B((f12 - f9) * 0.5f, fMax3 * 0.78f);
                        float fB2 = B((f14 - f13) * 0.5f, 0.78f * fMax4);
                        float fB3 = B((f12 + f9) * 0.5f, fMax3 * 0.22f);
                        float fB4 = B((f14 + f13) * 0.5f, 0.22f * fMax4);
                        float fB5 = B(f15, Math.min(0.025f, Math.min(fMax3 / Math.max(1.0E-4f, fMax2), fMax4 / Math.max(1.0E-4f, fMax)) * 0.5f));
                        if ((Math.max(fMax, fMax2) * Math.abs(fB5)) + Math.abs(fB4) + Math.abs(fB3) + Math.abs(fB2) + Math.abs(fB) < 1.8E-4f) {
                            return;
                        }
                        this.L0 = (Math.abs(fB5) * fMax2) + Math.abs(fB3) + Math.abs(fB);
                        this.M0 = (Math.abs(fB5) * fMax) + Math.abs(fB4) + Math.abs(fB2);
                        fArr[0] = fB;
                        fArr[1] = fB2;
                        fArr[2] = fB5;
                        fArr[3] = 1.0f;
                        fArr[4] = fB3;
                        fArr[5] = fB4;
                        fArr[6] = this.J0;
                        fArr[7] = this.K0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(float f, float f2, int i, int i2) {
        float fHypot = ((float) Math.hypot(i, i2)) * 0.5f;
        float fMax = Math.max(1.0f, f);
        float f3 = 2.0f * fMax;
        this.f0 = i / f3;
        this.g0 = i2 / f3;
        if (this.Y == 2) {
            double dMax = Math.max(4.0f, ((Math.min(i, i2) * 0.5f) - (fHypot * f2)) * 0.9f);
            double d = fMax;
            this.c0 = (float) Math.atan2(dMax, d);
            this.b0 = (float) Math.atan2(dMax, d);
        } else {
            float f4 = 1.0f - f2;
            float fMax2 = Math.max(0.01f, f4) * this.f0 * 0.92f;
            float fMax3 = Math.max(0.01f, f4) * this.g0 * 0.92f;
            this.c0 = Math.max(0.001f, (float) Math.atan(fMax2));
            this.b0 = Math.max(0.001f, (float) Math.atan(fMax3));
        }
        float f5 = 1.0f - f2;
        this.d0 = Math.max(0.012f, Math.min(0.065f, Math.min(((Math.max(0.005f, f5) * this.f0) * 0.24f) / Math.max(1.0E-4f, Math.max(0.1f, f2) * this.g0), ((Math.max(0.005f, f5) * this.g0) * 0.24f) / Math.max(1.0E-4f, Math.max(0.1f, f2) * this.f0))));
    }

    public final float j() {
        if (this.V) {
            return 1.0f;
        }
        return this.o1;
    }

    public final void k(float f, float f2, float f3, float f4, float[] fArr) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3) + (f2 * f2));
        if (fSqrt >= 1.0E-7f) {
            double dAtan2 = ((float) Math.atan2(fSqrt, f)) * 2.0f * 1.0f * 0.5f;
            float fSin = ((float) Math.sin(dAtan2)) / fSqrt;
            float fCos = (float) Math.cos(dAtan2);
            float f5 = f2 * fSin;
            float f6 = f3 * fSin;
            float f7 = fSin * f4;
            float f8 = f6 * f6;
            float f9 = f7 * f7;
            float fZ = z1.z(f8, f9, 2.0f, 1.0f);
            float f10 = f5 * f6;
            float f11 = f7 * fCos;
            float f12 = f5 * f7;
            float f13 = f6 * fCos;
            float f14 = f5 * f5;
            float fZ2 = z1.z(f14, f9, 2.0f, 1.0f);
            float f15 = f6 * f7;
            float f16 = f5 * fCos;
            float f17 = (f15 - f16) * 2.0f;
            float f18 = (f15 + f16) * 2.0f;
            float fZ3 = z1.z(f14, f8, 2.0f, 1.0f);
            float[] fArr2 = this.g;
            float f19 = fArr2[0];
            float f20 = fArr2[4];
            float f21 = fArr2[8];
            fArr[0] = f19 * f19 * fZ;
            float f22 = f19 * f20;
            fArr[1] = (f10 - f11) * 2.0f * f22;
            float f23 = f19 * f21;
            fArr[2] = (f12 + f13) * 2.0f * f23;
            fArr[3] = f22 * (f10 + f11) * 2.0f;
            fArr[4] = f20 * f20 * fZ2;
            float f24 = f20 * f21;
            fArr[5] = f17 * f24;
            fArr[6] = f23 * (f12 - f13) * 2.0f;
            fArr[7] = f24 * f18;
            fArr[8] = f21 * f21 * fZ3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0403  */
    /* JADX WARN: Code duplicated, block: B:171:0x0459  */
    /* JADX WARN: Code duplicated, block: B:53:0x0196  */
    /* JADX WARN: Code duplicated, block: B:91:0x0213  */
    public final void l(long j, rg1 rg1Var, float f, float f2, float f3) {
        float fMin;
        float fD;
        float f4;
        boolean z;
        long j2;
        float f5;
        float f6;
        float f7;
        boolean z2;
        float f8;
        float f9;
        float f10;
        r61 r61Var = this;
        if (rg1Var == null) {
            return;
        }
        long jR = r61Var.r(j, false);
        if (r61Var.V) {
            r61Var.N1 = SystemClock.elapsedRealtimeNanos();
            boolean z3 = rg1Var.e && rg1Var.d >= 0.22f && Math.hypot((double) rg1Var.a, (double) rg1Var.b) < 0.3499999940395355d;
            if (z3) {
                float fAtan = (float) Math.atan(rg1Var.b);
                float f11 = (float) (-Math.atan(rg1Var.a));
                float fD2 = d(rg1Var.c, 0.04f) * 0.9f;
                float f12 = (f11 * f11) + (fAtan * fAtan);
                float f13 = f12 / (1.5999998E-7f + f12);
                float f14 = fAtan * f13;
                float f15 = f11 * f13;
                float f16 = fD2 * fD2;
                float f17 = (f16 / (9.000001E-8f + f16)) * fD2;
                float[] fArr = r61Var.g;
                float f18 = fArr[0];
                float f19 = fArr[4];
                float f20 = fArr[8];
                synchronized (r61Var.j) {
                    float f21 = f18 * f14;
                    try {
                        float f22 = r61Var.X1;
                        float f23 = f21 * f22;
                        float f24 = f19 * f15;
                        float f25 = f24 * f22;
                        float f26 = f20 * f17;
                        float f27 = f26 * r61Var.Y1;
                        if (r61Var.R1) {
                            float f28 = r61Var.O1;
                            float f29 = r61Var.P1;
                            float f30 = (f29 * f29) + (f28 * f28);
                            float f31 = r61Var.Q1;
                            float fSqrt = (float) Math.sqrt((f31 * f31) + f30);
                            if (fSqrt <= 8.0f || fSqrt >= 11.6f) {
                                z2 = z3;
                                f8 = f27;
                                f9 = f23;
                                f10 = f25;
                            } else {
                                float f32 = r61Var.O1 / fSqrt;
                                float f33 = r61Var.P1 / fSqrt;
                                float f34 = r61Var.Q1 / fSqrt;
                                if (!r61Var.W1 || r61Var.S1 >= 1.4f) {
                                    z2 = z3;
                                    f8 = f27;
                                    f9 = f23;
                                    f10 = f25;
                                } else {
                                    float f35 = r61Var.U1;
                                    float f36 = r61Var.V1;
                                    z2 = z3;
                                    float f37 = -((f35 * f34) - (f36 * f33));
                                    f8 = f27;
                                    float f38 = r61Var.T1;
                                    float f39 = -((f36 * f32) - (f38 * f34));
                                    float f40 = -((f38 * f33) - (f35 * f32));
                                    float f41 = (f26 * f34) + (f24 * f33) + (f21 * f32);
                                    float f42 = f21 - (f41 * f32);
                                    float f43 = f24 - (f41 * f33);
                                    float f44 = f26 - (f41 * f34);
                                    float f45 = (f39 * f39) + (f37 * f37);
                                    f10 = f25;
                                    f9 = f23;
                                    float fSqrt2 = (float) Math.sqrt((f40 * f40) + f45);
                                    if (fSqrt2 > 0.0035f && fSqrt2 < 0.12f) {
                                        r61Var.Z1 = (f39 * f43) + (f37 * f42) + (r61Var.Z1 * 0.995f);
                                        r61Var.a2 = (r61Var.a2 * 0.995f) + ((float) Math.sqrt(z1.x(f43, f43, f42 * f42, f45)));
                                        float f46 = f44 * f40;
                                        r61Var.b2 = (r61Var.b2 * 0.995f) + f46;
                                        float fAbs = (r61Var.c2 * 0.995f) + Math.abs(f46);
                                        r61Var.c2 = fAbs;
                                        float f47 = r61Var.a2;
                                        if (f47 > 0.0012f) {
                                            float f48 = r61Var.Z1 / f47;
                                            if (f48 < -0.25f) {
                                                r61Var.X1 = -1.0f;
                                            } else if (f48 > 0.25f) {
                                                r61Var.X1 = 1.0f;
                                            }
                                        }
                                        if (fAbs > 4.0E-4f) {
                                            float f49 = r61Var.b2 / fAbs;
                                            if (f49 < -0.2f) {
                                                r61Var.Y1 = -1.0f;
                                            } else if (f49 > 0.2f) {
                                                r61Var.Y1 = 1.0f;
                                            }
                                        }
                                    }
                                }
                                r61Var.T1 = f32;
                                r61Var.U1 = f33;
                                r61Var.V1 = f34;
                                r61Var.W1 = true;
                            }
                        } else {
                            z2 = z3;
                            f8 = f27;
                            f9 = f23;
                            f10 = f25;
                        }
                        K(jR, f9, f10, f8);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                z2 = z3;
                synchronized (r61Var.j) {
                    K(jR, 0.0f, 0.0f, 0.0f);
                }
            }
            float f50 = r61Var.d2;
            float fA = z1.a(z2 ? rg1Var.d : 0.0f, f50, 0.2f, f50);
            r61Var.d2 = fA;
            r61Var.z1 = fA;
            r61Var.H1 = z2 ? rg1Var.a : 0.0f;
            r61Var.I1 = z2 ? rg1Var.b : 0.0f;
            r61Var.J1 = z2 ? rg1Var.d : 0.0f;
            return;
        }
        if (r61Var.q1) {
            long j3 = r61Var.r1;
            if (jR > j3) {
                fMin = Math.min(0.1f, Math.max(0.004f, (jR - j3) * 1.0E-9f));
            } else {
                fMin = 0.033f;
            }
        } else {
            fMin = 0.033f;
        }
        if (rg1Var.e) {
            float f51 = rg1Var.d;
            if (f51 >= 0.22f) {
                float f52 = r61Var.z1;
                r61Var.z1 = z1.a(f51, f52, 0.25f, f52);
                float fMax = Math.max(1.0E-4f, f > 1.0E-4f ? f : r61Var.f0);
                float fMax2 = Math.max(1.0E-4f, f2 > 1.0E-4f ? f2 : r61Var.g0);
                float f53 = 1.0f - f3;
                float fMax3 = Math.max(0.02f, f53) * fMax * 0.94f;
                float fMax4 = Math.max(0.02f, f53) * fMax2 * 0.94f;
                if (r61Var.U <= 2) {
                    synchronized (r61Var.j) {
                        try {
                            if (r61Var.p >= 4) {
                                r61Var.x(r61Var.p1 + jR, r61Var.t1);
                                z = true;
                            } else {
                                z = false;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (z && r61Var.q1) {
                        long j4 = r61Var.r1;
                        if (jR <= j4 || jR - j4 >= 130000000) {
                            j2 = jR;
                            float fExp = (float) Math.exp((-fMin) / 0.35f);
                            r61Var.w1 *= fExp;
                            r61Var.x1 *= fExp;
                            r61Var.y1 = 0.0f;
                            f4 = 0.0f;
                            f5 = 0.0f;
                        } else {
                            float[] fArrF = r61Var.f(r61Var.t1, r61Var.s1);
                            float f54 = fArrF[0];
                            float f55 = fArrF[1];
                            float f56 = fMin;
                            float fHypot = (float) Math.hypot(f54, f55);
                            j2 = jR;
                            float fHypot2 = (float) Math.hypot(rg1Var.a, rg1Var.b);
                            if (rg1Var.d <= 0.55f || fHypot <= 0.0018f) {
                                r61Var = this;
                                f54 = f54;
                            } else {
                                if (fHypot >= 0.065f || fHypot2 <= 0.0012f || fHypot2 >= 0.085f) {
                                    r61Var = this;
                                    f54 = f54;
                                } else {
                                    float f57 = (rg1Var.b * f55) + (rg1Var.a * f54);
                                    if (f57 / Math.max(1.0E-6f, fHypot2 * fHypot) > 0.72f) {
                                        float fMax5 = f57 / Math.max(1.0E-7f, (f55 * f55) + (f54 * f54));
                                        if (fMax5 < 0.35f || fMax5 > 1.25f) {
                                            r61Var = this;
                                        } else {
                                            r61Var = this;
                                            r61Var.o1 = z1.a(Math.max(r61Var.L ? 0.45f : 0.78f, Math.min(1.08f, fMax5)), r61Var.o1, r61Var.A1 >= 25 ? 0.018f : 0.065f, r61Var.o1);
                                            r61Var.A1++;
                                        }
                                        float f58 = rg1Var.a;
                                        float f59 = rg1Var.b;
                                        float f60 = f58 - (r61Var.o1 * f54);
                                        float f61 = f59 - (r61Var.o1 * f55);
                                        float f62 = (f61 * f61) + (f60 * f60);
                                        synchronized (r61Var.j) {
                                            try {
                                                if (r61Var.p >= 8) {
                                                    r61Var.x((r61Var.r1 + r61Var.p1) - 4000000, r61Var.u1);
                                                    r61Var.x((j2 + r61Var.p1) - 4000000, r61Var.v1);
                                                    float[] fArrF2 = r61Var.f(r61Var.v1, r61Var.u1);
                                                    float f63 = rg1Var.a;
                                                    float f64 = rg1Var.b;
                                                    float f65 = f63 - (fArrF2[0] * r61Var.o1);
                                                    float f66 = f64 - (fArrF2[1] * r61Var.o1);
                                                    f6 = (f66 * f66) + (f65 * f65);
                                                    r61Var.x(r61Var.r1 + r61Var.p1 + 4000000, r61Var.u1);
                                                    r61Var.x(j2 + r61Var.p1 + 4000000, r61Var.v1);
                                                    float[] fArrF3 = r61Var.f(r61Var.v1, r61Var.u1);
                                                    float f67 = rg1Var.a;
                                                    float f68 = rg1Var.b;
                                                    float f69 = f67 - (fArrF3[0] * r61Var.o1);
                                                    float f70 = f68 - (fArrF3[1] * r61Var.o1);
                                                    f7 = (f70 * f70) + (f69 * f69);
                                                } else {
                                                    f6 = Float.MAX_VALUE;
                                                    f7 = Float.MAX_VALUE;
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        float f71 = f62 * 0.92f;
                                        if (f6 < f71 && f6 < f7) {
                                            r61Var.p1 = Math.max(-22000000L, r61Var.p1 - 350000);
                                        } else if (f7 < f71 && f7 < f6) {
                                            r61Var.p1 = Math.min(22000000L, r61Var.p1 + 350000);
                                        }
                                    } else {
                                        r61Var = this;
                                        f54 = f54;
                                    }
                                }
                            }
                            float f72 = rg1Var.a - (f54 * r61Var.o1);
                            float f73 = rg1Var.b - (f55 * r61Var.o1);
                            float fD3 = d(f72, fMax3 * 0.14f);
                            float fD4 = d(f73, 0.14f * fMax4);
                            float f74 = rg1Var.d * 0.62f;
                            float fExp2 = (float) Math.exp((-f56) / 0.42f);
                            r61Var.w1 = B(z1.x(fD3, f74, r61Var.w1, fExp2), fMax3 * 0.32f);
                            r61Var.x1 = B(z1.x(fD4, f74, r61Var.x1, fExp2), fMax4 * 0.32f);
                            r61Var.y1 = 0.0f;
                            f4 = fD3;
                            f5 = fD4;
                        }
                    } else {
                        j2 = jR;
                        float fExp3 = (float) Math.exp((-fMin) / 0.35f);
                        r61Var.w1 *= fExp3;
                        r61Var.x1 *= fExp3;
                        r61Var.y1 = 0.0f;
                        f4 = 0.0f;
                        f5 = 0.0f;
                    }
                    if (z) {
                        float[] fArr2 = r61Var.s1;
                        float[] fArr3 = r61Var.t1;
                        fArr2[0] = fArr3[0];
                        fArr2[1] = fArr3[1];
                        fArr2[2] = fArr3[2];
                        fArr2[3] = fArr3[3];
                        r61Var.r1 = j2;
                        r61Var.q1 = true;
                    }
                    fD = f5;
                } else {
                    float f75 = fMin;
                    float fD5 = d(rg1Var.a, fMax3 * 0.35f);
                    fD = d(rg1Var.b, 0.35f * fMax4);
                    float fMin2 = Math.min(0.95f, (rg1Var.d * 0.22f) + 0.78f);
                    float fExp4 = (float) Math.exp((-f75) / Math.max(0.28f, 1.15f / (((((float) Math.hypot(fD5, fD)) / Math.max(0.01f, f75)) * 2.2f) + 1.0f)));
                    r61Var = this;
                    r61Var.w1 = B(z1.x(fD5, fMin2, r61Var.w1, fExp4), fMax3 * 0.9f);
                    r61Var.x1 = B(z1.x(fD, fMin2, r61Var.x1, fExp4), fMax4 * 0.9f);
                    r61Var.y1 = B(((rg1Var.c * 0.55f * rg1Var.d) + r61Var.y1) * fExp4, 0.045f);
                    r61Var.r1 = jR;
                    r61Var.q1 = true;
                    f4 = fD5;
                }
                r61Var.H1 = f4;
                r61Var.I1 = fD;
                r61Var.J1 = rg1Var.d;
                G(j, r61Var.w1, r61Var.x1, r61Var.y1);
                return;
            }
        }
        float fExp5 = (float) Math.exp((-fMin) / 0.35f);
        float f76 = r61Var.w1 * fExp5;
        r61Var.w1 = f76;
        float f77 = r61Var.x1 * fExp5;
        r61Var.x1 = f77;
        float f78 = r61Var.y1 * fExp5;
        r61Var.y1 = f78;
        r61Var.z1 *= 0.85f;
        r61Var.H1 = 0.0f;
        r61Var.I1 = 0.0f;
        r61Var.J1 = 0.0f;
        r61Var.q1 = false;
        G(j, f76, f77, f78);
    }

    public final int m(int i, int i2, int i3, boolean z) {
        int i4 = 0;
        if ((!this.Z && this.Y == 0) || !q()) {
            return 0;
        }
        int iMax = (int) Math.max(3L, Math.min(16L, (z ? 44000000L : 86000000L) / Math.max(1L, (((long) Math.max(1, i2)) * ((long) Math.max(1, i3))) * 4)));
        int i5 = 6;
        if (i >= 45) {
            if (!z) {
                i5 = 7;
            }
        } else if (z) {
            i5 = 4;
        }
        if (this.E2 == 0) {
            i4 = 2;
        } else if (this.E2 == 2) {
            i4 = -1;
        }
        return Math.max(3, Math.min(Math.max(3, i5 + i4), iMax));
    }

    public final int n() {
        return this.U;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x035b  */
    /* JADX WARN: Code duplicated, block: B:189:0x070e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0719  */
    /* JADX WARN: Code duplicated, block: B:194:0x071d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0722  */
    /* JADX WARN: Code duplicated, block: B:201:0x072f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0732  */
    /* JADX WARN: Code duplicated, block: B:205:0x073c  */
    /* JADX WARN: Code duplicated, block: B:206:0x073f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0751  */
    /* JADX WARN: Code duplicated, block: B:243:0x083a  */
    /* JADX WARN: Code duplicated, block: B:246:0x086f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:248:0x0876  */
    /* JADX WARN: Code duplicated, block: B:251:0x0888  */
    /* JADX WARN: Code duplicated, block: B:252:0x088c  */
    /* JADX WARN: Code duplicated, block: B:254:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:258:0x08ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v17 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v0, types: [r61] */
    public final boolean o(long j, long j2, float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float fD;
        boolean z;
        float f5;
        long j3;
        float f6;
        int i;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        long j4;
        char c;
        char c2;
        char c3;
        ?? r28;
        float f13;
        float f14;
        ?? r12;
        float f15;
        float f16;
        float f17;
        float f18;
        float fCos;
        float fSin;
        float f19;
        float f20;
        char c4;
        ?? r29;
        float fAtan2;
        float f21;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 1.0f;
        fArr[3] = 0.0f;
        fArr[4] = f3;
        fArr[5] = f4;
        if (fArr.length >= 16) {
            fArr[6] = 0.0f;
        }
        if (fArr2 != null && fArr2.length > 0) {
            fArr2[0] = 0.0f;
        }
        long jR = r(j, false) + this.p1;
        synchronized (this.j) {
            try {
                int i2 = this.p;
                if (i2 < 4) {
                    return false;
                }
                int i3 = this.o;
                int i4 = ((i3 - i2) + 8192) % 8192;
                long[] jArr = this.k;
                long j5 = jArr[i4];
                long j6 = jArr[(i3 + 8191) % 8192];
                x(jR, this.i0);
                float fY = y(jR);
                long jMax = Math.max(0L, jR - j5);
                long jMax2 = Math.max(0L, j6 - jR);
                float f22 = 1.25f;
                long jMin = (long) ((this.a0 ? 225000000L : 195000000L) * (this.E2 == 0 ? 1.25f : this.E2 == 2 ? 0.78f : 1.0f));
                if (j2 > 40000000) {
                    jMin = Math.min(jMin, (long) (j2 * 0.94f));
                }
                long jMin2 = Math.min(jMax, jMax2);
                if (jMin2 >= jMin) {
                    this.l0 = jMin;
                } else {
                    long j7 = this.l0;
                    if (jMin2 > j7 || 18000000 + jMin2 < j7) {
                        this.l0 = jMin2;
                    }
                }
                long jMin3 = Math.min(this.l0, jMin2);
                if (jMin3 >= 35000000) {
                    boolean z2 = this.Y != 0;
                    if (NativeEngine.AVAILABLE) {
                        NativeEngine.gyroflowLookaheadQuatV2(this.k, this.l, this.n, this.o, this.p, 8192, jR, jMin3, this.a0, z2, this.D2, this.E2, this.y0);
                        float[] fArr3 = this.j0;
                        float[] fArr4 = this.y0;
                        fArr3[0] = fArr4[0];
                        fArr3[1] = fArr4[1];
                        fArr3[2] = fArr4[2];
                        fArr3[3] = fArr4[3];
                        fD = z2 ? fArr4[4] : fY;
                        f5 = fArr4[5];
                    } else {
                        for (int i5 = -12; i5 <= 12; i5++) {
                            long j8 = ((((long) i5) * jMin3) / 12) + jR;
                            int i6 = i5 + 12;
                            x(j8, this.k0);
                            int i7 = i6 * 4;
                            float[] fArr5 = this.z0;
                            float[] fArr6 = this.k0;
                            fArr5[i7] = fArr6[0];
                            fArr5[i7 + 1] = fArr6[1];
                            fArr5[i7 + 2] = fArr6[2];
                            fArr5[i7 + 3] = fArr6[3];
                            if (z2) {
                                this.A0[i6] = y(j8);
                            }
                        }
                        float[] fArr7 = this.z0;
                        float fAcos = ((float) Math.acos(Math.min(1.0f, Math.abs((fArr7[3] * fArr7[99]) + (fArr7[0] * fArr7[96]) + (fArr7[1] * fArr7[97]) + (fArr7[2] * fArr7[98]))))) * 2.0f;
                        float fAcos2 = 0.0f;
                        for (int i8 = 0; i8 < 24; i8++) {
                            int i9 = i8 * 4;
                            float[] fArr8 = this.z0;
                            fAcos2 += ((float) Math.acos(Math.min(1.0f, Math.abs((fArr8[i9 + 3] * fArr8[i9 + 7]) + (fArr8[i9] * fArr8[i9 + 4]) + (fArr8[i9 + 1] * fArr8[i9 + 5]) + (fArr8[i9 + 2] * fArr8[i9 + 6]))))) * 2.0f;
                        }
                        float fMin = fAcos2 > 1.0E-4f ? Math.min(1.0f, fAcos / fAcos2) : 0.0f;
                        float fMax = ((0.82f * fMin * fMin) + 0.18f) * (fAcos / Math.max(0.06f, (2 * jMin3) * 1.0E-9f));
                        float f23 = this.a0 ? 0.56f : 0.42f;
                        if (this.E2 != 0) {
                            f22 = this.E2 == 2 ? 0.78f : 1.0f;
                        }
                        float f24 = fMax / (f23 * f22);
                        float fMax2 = Math.max(1.35f, Math.min(13.5f, ((this.D2 * 0.65f) + 0.35f) * (((1.0f / (((f24 * 1.35f) * f24) + 1.0f)) * 8.0f) + 2.8f)));
                        float f25 = 0.5f / (fMax2 * fMax2);
                        float f26 = 0.0f;
                        for (int i10 = 0; i10 <= 12; i10++) {
                            float fExp = ((float) Math.exp((-(i10 * i10)) * f25)) * ((float) Math.cos((((double) i10) * 1.5707963267948966d) / 13.0d));
                            float[] fArr9 = this.x0;
                            fArr9[i10 + 12] = fExp;
                            fArr9[12 - i10] = fExp;
                            if (i10 != 0) {
                                fExp *= 2.0f;
                            }
                            f26 += fExp;
                        }
                        float fMax3 = 1.0f / Math.max(1.0E-6f, f26);
                        float[] fArr10 = this.i0;
                        float f27 = fArr10[0];
                        float f28 = fArr10[1];
                        float f29 = fArr10[2];
                        float f30 = fArr10[3];
                        f5 = fAcos;
                        float fA = 0.0f;
                        float f31 = 0.0f;
                        float fA2 = 0.0f;
                        int i11 = 0;
                        float f32 = 0.0f;
                        float f33 = 0.0f;
                        float fA3 = 0.0f;
                        while (i11 < 25) {
                            int i12 = i11 * 4;
                            float fCos2 = f33;
                            float[] fArr11 = this.z0;
                            float f34 = f31;
                            float f35 = fArr11[i12];
                            boolean z3 = z2;
                            float f36 = fArr11[i12 + 1];
                            float f37 = fA2;
                            float f38 = fArr11[i12 + 2];
                            float f39 = fArr11[i12 + 3];
                            float f40 = (f39 * f30) + ((f38 * f29) + ((f36 * f28) + (f35 * f27))) < 0.0f ? -1.0f : 1.0f;
                            float f41 = this.x0[i11] * fMax3;
                            fA3 = z1.A(f40, f35, f41, fA3);
                            float fA4 = z1.A(f40, f36, f41, f32);
                            fA = z1.A(f40, f38, f41, fA);
                            fA2 = z1.A(f40, f39, f41, f37);
                            if (z3) {
                                double d = this.A0[i11];
                                float fSin2 = (((float) Math.sin(d)) * f41) + f34;
                                fCos2 = (((float) Math.cos(d)) * f41) + fCos2;
                                f31 = fSin2;
                            } else {
                                f31 = f34;
                            }
                            i11++;
                            f32 = fA4;
                            f33 = fCos2;
                            f30 = f30;
                            z2 = z3;
                        }
                        float f42 = f30;
                        boolean z4 = z2;
                        float f43 = f31;
                        float f44 = fA2;
                        float f45 = f33;
                        if (!z4) {
                            fAtan2 = fY;
                        } else if ((f45 * f45) + (f43 * f43) > 1.0E-6f) {
                            fAtan2 = (float) Math.atan2(f43, f45);
                        } else {
                            fAtan2 = fY;
                        }
                        float fSqrt = (float) Math.sqrt((f44 * f44) + (fA * fA) + (f32 * f32) + (fA3 * fA3));
                        if (fSqrt > 1.0E-6f) {
                            f27 = fA3 / fSqrt;
                            f28 = f32 / fSqrt;
                            f29 = fA / fSqrt;
                            f21 = f44 / fSqrt;
                        } else {
                            f21 = f42;
                        }
                        float f46 = 0.0f;
                        float f47 = 0.0f;
                        float f48 = 0.0f;
                        int i13 = 0;
                        while (i13 < 25) {
                            int i14 = i13 * 4;
                            float[] fArr12 = this.z0;
                            float f49 = fArr12[i14];
                            float f50 = fArr12[i14 + 1];
                            float f51 = fArr12[i14 + 2];
                            float f52 = fArr12[i14 + 3];
                            float f53 = (f21 * f52) + (f29 * f51) + (f28 * f50) + (f27 * f49);
                            float f54 = (f21 * f51) + (((f27 * f50) - (f28 * f49)) - (f29 * f52));
                            float f55 = (((f28 * f52) + (f27 * f51)) - (f29 * f49)) - (f21 * f50);
                            float f56 = ((f50 * f29) + ((f52 * f27) - (f51 * f28))) - (f49 * f21);
                            if (f53 < 0.0f) {
                                f53 = -f53;
                                f54 = -f54;
                                f55 = -f55;
                                f56 = -f56;
                            }
                            float f57 = fAtan2;
                            float f58 = f28;
                            float f59 = f29;
                            float fSqrt2 = (float) Math.sqrt((f56 * f56) + (f55 * f55) + (f54 * f54));
                            if (fSqrt2 > 1.0E-7f) {
                                float fAtan3 = this.x0[i13] * fMax3 * ((((float) Math.atan2(fSqrt2, f53)) * 2.0f) / fSqrt2);
                                f46 = (f54 * fAtan3) + f46;
                                f47 = (f55 * fAtan3) + f47;
                                f48 = (f56 * fAtan3) + f48;
                            }
                            i13++;
                            f28 = f58;
                            f29 = f59;
                            fAtan2 = f57;
                        }
                        float f60 = fAtan2;
                        float f61 = f28;
                        float f62 = f29;
                        float fSqrt3 = (float) Math.sqrt((f48 * f48) + (f47 * f47) + (f46 * f46));
                        if (fSqrt3 > 1.0E-7f) {
                            double d2 = fSqrt3 * 0.5f;
                            float fSin3 = ((float) Math.sin(d2)) / fSqrt3;
                            float fCos3 = (float) Math.cos(d2);
                            float f63 = f46 * fSin3;
                            float f64 = f47 * fSin3;
                            float f65 = f48 * fSin3;
                            float f66 = (((f27 * fCos3) - (f61 * f63)) - (f62 * f64)) - (f21 * f65);
                            float f67 = ((f62 * f65) + ((f61 * fCos3) + (f27 * f63))) - (f21 * f64);
                            float f68 = (f21 * f63) + (f62 * fCos3) + ((f27 * f64) - (f61 * f65));
                            float f69 = (fCos3 * f21) + (((f61 * f64) + (f65 * f27)) - (f63 * f62));
                            float fSqrt4 = (float) Math.sqrt((f69 * f69) + (f68 * f68) + (f67 * f67) + (f66 * f66));
                            if (fSqrt4 > 1.0E-6f) {
                                float[] fArr13 = this.j0;
                                fArr13[0] = f66 / fSqrt4;
                                fArr13[1] = f67 / fSqrt4;
                                fArr13[2] = f68 / fSqrt4;
                                fArr13[3] = f69 / fSqrt4;
                            } else {
                                float[] fArr14 = this.j0;
                                fArr14[0] = f27;
                                fArr14[1] = f61;
                                fArr14[2] = f62;
                                fArr14[3] = f21;
                            }
                        } else {
                            float[] fArr15 = this.j0;
                            fArr15[0] = f27;
                            fArr15[1] = f61;
                            fArr15[2] = f62;
                            fArr15[3] = f21;
                        }
                        fD = f60;
                    }
                    z = true;
                } else {
                    jR = jR;
                    int i15 = this.p - 1;
                    if (jR <= j5) {
                        i15 = 0;
                    } else if (jR < j6) {
                        int i16 = 0;
                        for (int i17 = 1; i15 - i16 > i17; i17 = 1) {
                            int i18 = (i16 + i15) >>> i17;
                            if (this.k[(i4 + i18) % 8192] <= jR) {
                                i16 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        i15 = i16;
                    }
                    int i19 = ((i4 + i15) % 8192) * 4;
                    float[] fArr16 = this.j0;
                    float[] fArr17 = this.m;
                    fArr16[0] = fArr17[i19];
                    fArr16[1] = fArr17[i19 + 1];
                    fArr16[2] = fArr17[i19 + 2];
                    fArr16[3] = fArr17[i19 + 3];
                    fD = fY;
                    z = false;
                    f5 = 1.0f;
                }
                if (z && this.Z && q()) {
                    if (this.n0) {
                        j3 = jR;
                        long j9 = this.p0;
                        if (j3 > j9) {
                            float fMin2 = j9 > 0 ? Math.min(0.1f, (j3 - j9) * 1.0E-9f) : 0.033f;
                            this.p0 = j3;
                            float[] fArr18 = this.i0;
                            float f70 = fArr18[0];
                            float[] fArr19 = this.m0;
                            float fAcos3 = ((float) Math.acos(Math.min(1.0f, Math.abs((fArr18[3] * fArr19[3]) + (fArr18[2] * fArr19[2]) + (fArr18[1] * fArr19[1]) + (f70 * fArr19[0]))))) * 2.0f;
                            float fMax4 = Math.max(0.015f, Math.min(this.b0, this.c0)) * 0.56f;
                            float fMax5 = Math.max(0.0f, Math.min(1.0f, (0.055f - f5) / 0.035f));
                            float fMax6 = 0.96f * fMax5 * fMax5 * Math.max(0.0f, Math.min(1.0f, (fMax4 - fAcos3) / (fMax4 * 0.52f)));
                            float f71 = -fMin2;
                            float fExp2 = 1.0f - ((float) Math.exp(f71 / (fMax6 >= this.o0 ? 0.11f : 0.035f)));
                            float f72 = this.o0;
                            this.o0 = z1.a(fMax6, f72, fExp2, f72);
                            f6 = 1.0f;
                            float fExp3 = 1.0f - ((float) Math.exp(f71 / (fMax6 > 0.3f ? 4.2f : 0.045f)));
                            float[] fArr20 = this.m0;
                            float f73 = fArr20[0];
                            float[] fArr21 = this.j0;
                            float f74 = fArr21[0];
                            float f75 = fArr20[1];
                            float f76 = fArr21[1];
                            float f77 = fArr20[2];
                            float f78 = fArr21[2];
                            float f79 = (f77 * f78) + (f75 * f76) + (f73 * f74);
                            float f80 = fArr20[3];
                            float f81 = fArr21[3];
                            float f82 = (f80 * f81) + f79 < 0.0f ? -1.0f : 1.0f;
                            float fB = z1.b(f82, f74, f73, fExp3, f73);
                            fArr20[0] = fB;
                            float fB2 = z1.b(f82, f76, f75, fExp3, f75);
                            fArr20[1] = fB2;
                            float fB3 = z1.b(f82, f78, f77, fExp3, f77);
                            fArr20[2] = fB3;
                            float fB4 = z1.b(f82, f81, f80, fExp3, f80);
                            fArr20[3] = fB4;
                            float fSqrt5 = (float) Math.sqrt((fB4 * fB4) + (fB3 * fB3) + (fB2 * fB2) + (fB * fB));
                            if (fSqrt5 > 1.0E-6f) {
                                float[] fArr22 = this.m0;
                                fArr22[0] = fArr22[0] / fSqrt5;
                                fArr22[1] = fArr22[1] / fSqrt5;
                                fArr22[2] = fArr22[2] / fSqrt5;
                                fArr22[3] = fArr22[3] / fSqrt5;
                            }
                        } else {
                            f6 = 1.0f;
                        }
                        float f83 = this.o0;
                        if (f83 > 0.005f) {
                            float[] fArr23 = this.j0;
                            float f84 = fArr23[0];
                            float[] fArr24 = this.m0;
                            float f85 = fArr24[0];
                            float f86 = fArr23[1];
                            float f87 = fArr24[1];
                            float f88 = fArr23[2];
                            float f89 = fArr24[2];
                            float f90 = (f88 * f89) + (f86 * f87) + (f84 * f85);
                            float f91 = fArr23[3];
                            float f92 = fArr24[3];
                            float f93 = (f91 * f92) + f90 < 0.0f ? -1.0f : f6;
                            float fB5 = z1.b(f93, f85, f84, f83, f84);
                            fArr23[0] = fB5;
                            float fB6 = z1.b(f93, f87, f86, f83, f86);
                            fArr23[1] = fB6;
                            float fB7 = z1.b(f93, f89, f88, f83, f88);
                            fArr23[2] = fB7;
                            float fB8 = z1.b(f93, f92, f91, f83, f91);
                            fArr23[3] = fB8;
                            float fSqrt6 = (float) Math.sqrt((fB8 * fB8) + (fB7 * fB7) + (fB6 * fB6) + (fB5 * fB5));
                            if (fSqrt6 > 1.0E-6f) {
                                float[] fArr25 = this.j0;
                                fArr25[0] = fArr25[0] / fSqrt6;
                                fArr25[1] = fArr25[1] / fSqrt6;
                                fArr25[2] = fArr25[2] / fSqrt6;
                                fArr25[3] = fArr25[3] / fSqrt6;
                            }
                        }
                    } else {
                        float[] fArr26 = this.m0;
                        float[] fArr27 = this.j0;
                        fArr26[0] = fArr27[0];
                        fArr26[1] = fArr27[1];
                        fArr26[2] = fArr27[2];
                        fArr26[3] = fArr27[3];
                        this.n0 = true;
                        this.o0 = 0.0f;
                        j3 = jR;
                        this.p0 = j3;
                    }
                    i = this.Y;
                    if (i == 1) {
                        if (i == 2) {
                            fD = 0.0f;
                        }
                        if (fArr2 != 0 && fArr2.length > 0) {
                            fArr2[0] = fD;
                        }
                        f7 = 1.0E-4f;
                        if (f > 1.0E-4f) {
                            f8 = f;
                        } else {
                            f8 = this.f0;
                        }
                        float fMax7 = Math.max(1.0E-4f, f8);
                        if (f2 > 1.0E-4f) {
                            f9 = f2;
                        } else {
                            f9 = this.g0;
                        }
                        float fMax8 = Math.max(1.0E-4f, f9);
                        f10 = fMax7 * 0.985f;
                        f11 = fMax8 * 0.985f;
                        f12 = -fD;
                        if (this.Z || !q()) {
                            i = i;
                            j4 = j3;
                            f6 = f6;
                            f7 = 1.0E-4f;
                            f12 = f12;
                            c = 4;
                            c2 = 0;
                            c3 = 2;
                            r28 = 1;
                            f13 = 0.0f;
                            f14 = 0.0f;
                        } else {
                            if (this.V || !this.L) {
                                c3 = 2;
                                c4 = 1;
                                float[] fArr28 = this.H2;
                                c2 = 0;
                                fArr28[0] = 0.0f;
                                fArr28[1] = 0.0f;
                                fArr28[2] = 0.0f;
                            } else {
                                float[] fArr29 = this.H2;
                                fArr29[0] = 0.0f;
                                int i20 = 1;
                                fArr29[1] = 0.0f;
                                fArr29[2] = 0.0f;
                                if (this.G1 <= 0) {
                                    c4 = 1;
                                    c3 = 2;
                                } else {
                                    int i21 = -1;
                                    long j10 = 60000000;
                                    int i22 = 0;
                                    while (i22 < this.G1) {
                                        int i23 = (((this.F1 - i20) - i22) + 64) % 64;
                                        long jAbs = Math.abs(this.B1[i23] - j);
                                        if (jAbs < j10) {
                                            i21 = i23;
                                            if (jAbs < 2000000) {
                                                break;
                                            }
                                            j10 = jAbs;
                                        }
                                        i22++;
                                        i20 = 1;
                                    }
                                    if (i21 >= 0) {
                                        fArr29[0] = this.C1[i21];
                                        c4 = 1;
                                        fArr29[1] = this.D1[i21];
                                        c3 = 2;
                                        fArr29[2] = this.E1[i21];
                                    } else {
                                        c3 = 2;
                                        c4 = 1;
                                    }
                                }
                                c2 = 0;
                            }
                            if (!this.W || fArr.length < 16) {
                                j4 = j3;
                                r29 = c4;
                                c = 4;
                            } else {
                                float[] fArr30 = this.i0;
                                float[] fArr31 = this.j0;
                                float[] fArr32 = this.H2;
                                j4 = j3;
                                c = 4;
                                ?? r210 = c4;
                                r29 = r210;
                                if (b(fArr30, fArr31, fArr32[c2], fArr32[c4], i, f12, fMax7, fMax8, f3, f4, j4, fArr)) {
                                    return r210;
                                }
                            }
                            float[] fArrF = f(this.i0, this.j0);
                            float fJ = j() * fArrF[c2];
                            float fJ2 = j() * fArrF[r29 == true ? 1 : 0];
                            float[] fArr33 = this.H2;
                            f14 = fJ + fArr33[c2];
                            f13 = fArr33[r29 == true ? 1 : 0] + fJ2;
                            r28 = r29;
                        }
                        float fMax9 = Math.max(Math.abs(f14) / Math.max(f7, f10 - (fMax7 * f3)), Math.abs(f13) / Math.max(f7, f11 - (fMax8 * f4)));
                        if (this.Z || i != 0) {
                            r12 = c2;
                        } else {
                            r12 = r28;
                        }
                        float fH = H(fMax9, j4, r12);
                        f15 = f3 * fH;
                        f16 = fH * f4;
                        f17 = fMax7 * f15;
                        f18 = fMax8 * f16;
                        if (i == 0) {
                            fCos = f6;
                            fSin = 0.0f;
                        } else {
                            double d3 = f12;
                            fCos = (float) Math.cos(d3);
                            fSin = (float) Math.sin(d3);
                            float fAbs = Math.abs(fCos);
                            float fAbs2 = Math.abs(fSin);
                            f19 = (f18 * fAbs2) + (f17 * fAbs);
                            f20 = (f18 * fAbs) + (f17 * fAbs2);
                            if (f19 <= f10 || f20 > f11) {
                                float fMin3 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                                f15 *= fMin3;
                                f16 *= fMin3;
                                f17 = f19 * fMin3;
                                f18 = f20 * fMin3;
                            } else {
                                f18 = f20;
                                f17 = f19;
                            }
                        }
                        float fMax10 = Math.max(0.0f, f10 - f17);
                        float fMax11 = Math.max(0.0f, f11 - f18);
                        float fB9 = B(f14, fMax10);
                        float fB10 = B(f13, fMax11);
                        fArr[c2] = fB9;
                        fArr[r28] = fB10;
                        fArr[c3] = fCos;
                        fArr[3] = fSin;
                        fArr[c] = f15;
                        fArr[5] = f16;
                        return r28;
                    }
                    fD = d(fD, 0.7853982f);
                    if (fArr2 != 0) {
                        fArr2[0] = fD;
                    }
                    f7 = 1.0E-4f;
                    if (f > 1.0E-4f) {
                        f8 = f;
                    } else {
                        f8 = this.f0;
                    }
                    float fMax12 = Math.max(1.0E-4f, f8);
                    if (f2 > 1.0E-4f) {
                        f9 = f2;
                    } else {
                        f9 = this.g0;
                    }
                    float fMax13 = Math.max(1.0E-4f, f9);
                    f10 = fMax12 * 0.985f;
                    f11 = fMax13 * 0.985f;
                    f12 = -fD;
                    if (this.Z) {
                        i = i;
                        j4 = j3;
                        f6 = f6;
                        f7 = 1.0E-4f;
                        f12 = f12;
                        c = 4;
                        c2 = 0;
                        c3 = 2;
                        r28 = 1;
                        f13 = 0.0f;
                        f14 = 0.0f;
                    } else {
                        i = i;
                        j4 = j3;
                        f6 = f6;
                        f7 = 1.0E-4f;
                        f12 = f12;
                        c = 4;
                        c2 = 0;
                        c3 = 2;
                        r28 = 1;
                        f13 = 0.0f;
                        f14 = 0.0f;
                    }
                    float fMax14 = Math.max(Math.abs(f14) / Math.max(f7, f10 - (fMax12 * f3)), Math.abs(f13) / Math.max(f7, f11 - (fMax13 * f4)));
                    if (this.Z) {
                        r12 = c2;
                    } else {
                        r12 = c2;
                    }
                    float fH2 = H(fMax14, j4, r12);
                    f15 = f3 * fH2;
                    f16 = fH2 * f4;
                    f17 = fMax12 * f15;
                    f18 = fMax13 * f16;
                    if (i == 0) {
                        fCos = f6;
                        fSin = 0.0f;
                    } else {
                        double d4 = f12;
                        fCos = (float) Math.cos(d4);
                        fSin = (float) Math.sin(d4);
                        float fAbs3 = Math.abs(fCos);
                        float fAbs4 = Math.abs(fSin);
                        f19 = (f18 * fAbs4) + (f17 * fAbs3);
                        f20 = (f18 * fAbs3) + (f17 * fAbs4);
                        if (f19 <= f10) {
                            float fMin4 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                            f15 *= fMin4;
                            f16 *= fMin4;
                            f17 = f19 * fMin4;
                            f18 = f20 * fMin4;
                        } else {
                            float fMin5 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                            f15 *= fMin5;
                            f16 *= fMin5;
                            f17 = f19 * fMin5;
                            f18 = f20 * fMin5;
                        }
                    }
                    float fMax15 = Math.max(0.0f, f10 - f17);
                    float fMax16 = Math.max(0.0f, f11 - f18);
                    float fB11 = B(f14, fMax15);
                    float fB12 = B(f13, fMax16);
                    fArr[c2] = fB11;
                    fArr[r28] = fB12;
                    fArr[c3] = fCos;
                    fArr[3] = fSin;
                    fArr[c] = f15;
                    fArr[5] = f16;
                    return r28;
                }
                j3 = jR;
                f6 = 1.0f;
                i = this.Y;
                if (i == 1) {
                    if (i == 2) {
                        fD = 0.0f;
                    }
                    if (fArr2 != 0) {
                        fArr2[0] = fD;
                    }
                    f7 = 1.0E-4f;
                    if (f > 1.0E-4f) {
                        f8 = f;
                    } else {
                        f8 = this.f0;
                    }
                    float fMax17 = Math.max(1.0E-4f, f8);
                    if (f2 > 1.0E-4f) {
                        f9 = f2;
                    } else {
                        f9 = this.g0;
                    }
                    float fMax18 = Math.max(1.0E-4f, f9);
                    f10 = fMax17 * 0.985f;
                    f11 = fMax18 * 0.985f;
                    f12 = -fD;
                    if (this.Z) {
                        i = i;
                        j4 = j3;
                        f6 = f6;
                        f7 = 1.0E-4f;
                        f12 = f12;
                        c = 4;
                        c2 = 0;
                        c3 = 2;
                        r28 = 1;
                        f13 = 0.0f;
                        f14 = 0.0f;
                    } else {
                        i = i;
                        j4 = j3;
                        f6 = f6;
                        f7 = 1.0E-4f;
                        f12 = f12;
                        c = 4;
                        c2 = 0;
                        c3 = 2;
                        r28 = 1;
                        f13 = 0.0f;
                        f14 = 0.0f;
                    }
                    float fMax19 = Math.max(Math.abs(f14) / Math.max(f7, f10 - (fMax17 * f3)), Math.abs(f13) / Math.max(f7, f11 - (fMax18 * f4)));
                    if (this.Z) {
                        r12 = c2;
                    } else {
                        r12 = c2;
                    }
                    float fH3 = H(fMax19, j4, r12);
                    f15 = f3 * fH3;
                    f16 = fH3 * f4;
                    f17 = fMax17 * f15;
                    f18 = fMax18 * f16;
                    if (i == 0) {
                        fCos = f6;
                        fSin = 0.0f;
                    } else {
                        double d5 = f12;
                        fCos = (float) Math.cos(d5);
                        fSin = (float) Math.sin(d5);
                        float fAbs5 = Math.abs(fCos);
                        float fAbs6 = Math.abs(fSin);
                        f19 = (f18 * fAbs6) + (f17 * fAbs5);
                        f20 = (f18 * fAbs5) + (f17 * fAbs6);
                        if (f19 <= f10) {
                            float fMin6 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                            f15 *= fMin6;
                            f16 *= fMin6;
                            f17 = f19 * fMin6;
                            f18 = f20 * fMin6;
                        } else {
                            float fMin7 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                            f15 *= fMin7;
                            f16 *= fMin7;
                            f17 = f19 * fMin7;
                            f18 = f20 * fMin7;
                        }
                    }
                    float fMax110 = Math.max(0.0f, f10 - f17);
                    float fMax111 = Math.max(0.0f, f11 - f18);
                    float fB13 = B(f14, fMax110);
                    float fB14 = B(f13, fMax111);
                    fArr[c2] = fB13;
                    fArr[r28] = fB14;
                    fArr[c3] = fCos;
                    fArr[3] = fSin;
                    fArr[c] = f15;
                    fArr[5] = f16;
                    return r28;
                }
                fD = d(fD, 0.7853982f);
                if (fArr2 != 0) {
                    fArr2[0] = fD;
                }
                f7 = 1.0E-4f;
                if (f > 1.0E-4f) {
                    f8 = f;
                } else {
                    f8 = this.f0;
                }
                float fMax112 = Math.max(1.0E-4f, f8);
                if (f2 > 1.0E-4f) {
                    f9 = f2;
                } else {
                    f9 = this.g0;
                }
                float fMax113 = Math.max(1.0E-4f, f9);
                f10 = fMax112 * 0.985f;
                f11 = fMax113 * 0.985f;
                f12 = -fD;
                if (this.Z) {
                    i = i;
                    j4 = j3;
                    f6 = f6;
                    f7 = 1.0E-4f;
                    f12 = f12;
                    c = 4;
                    c2 = 0;
                    c3 = 2;
                    r28 = 1;
                    f13 = 0.0f;
                    f14 = 0.0f;
                } else {
                    i = i;
                    j4 = j3;
                    f6 = f6;
                    f7 = 1.0E-4f;
                    f12 = f12;
                    c = 4;
                    c2 = 0;
                    c3 = 2;
                    r28 = 1;
                    f13 = 0.0f;
                    f14 = 0.0f;
                }
                float fMax114 = Math.max(Math.abs(f14) / Math.max(f7, f10 - (fMax112 * f3)), Math.abs(f13) / Math.max(f7, f11 - (fMax113 * f4)));
                if (this.Z) {
                    r12 = c2;
                } else {
                    r12 = c2;
                }
                float fH4 = H(fMax114, j4, r12);
                f15 = f3 * fH4;
                f16 = fH4 * f4;
                f17 = fMax112 * f15;
                f18 = fMax113 * f16;
                if (i == 0) {
                    fCos = f6;
                    fSin = 0.0f;
                } else {
                    double d6 = f12;
                    fCos = (float) Math.cos(d6);
                    fSin = (float) Math.sin(d6);
                    float fAbs7 = Math.abs(fCos);
                    float fAbs8 = Math.abs(fSin);
                    f19 = (f18 * fAbs8) + (f17 * fAbs7);
                    f20 = (f18 * fAbs7) + (f17 * fAbs8);
                    if (f19 <= f10) {
                        float fMin8 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                        f15 *= fMin8;
                        f16 *= fMin8;
                        f17 = f19 * fMin8;
                        f18 = f20 * fMin8;
                    } else {
                        float fMin9 = Math.min(f10 / Math.max(1.0E-5f, f19), f11 / Math.max(1.0E-5f, f20));
                        f15 *= fMin9;
                        f16 *= fMin9;
                        f17 = f19 * fMin9;
                        f18 = f20 * fMin9;
                    }
                }
                float fMax115 = Math.max(0.0f, f10 - f17);
                float fMax116 = Math.max(0.0f, f11 - f18);
                float fB15 = B(f14, fMax115);
                float fB16 = B(f13, fMax116);
                fArr[c2] = fB15;
                fArr[r28] = fB16;
                fArr[c3] = fCos;
                fArr[3] = fSin;
                fArr[c] = f15;
                fArr[5] = f16;
                return r28;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (this.U == 1) {
            if (type != 1) {
                if (type == 4) {
                    long j = sensorEvent.timestamp;
                    float[] fArr = sensorEvent.values;
                    p(j, fArr[0], fArr[1], fArr[2]);
                    return;
                } else {
                    if (type == 16) {
                        float[] fArr2 = sensorEvent.values;
                        p(sensorEvent.timestamp, fArr2[0] - (fArr2.length >= 6 ? fArr2[3] : 0.0f), fArr2[1] - (fArr2.length >= 6 ? fArr2[4] : 0.0f), fArr2[2] - (fArr2.length >= 6 ? fArr2[5] : 0.0f));
                        return;
                    }
                    return;
                }
            }
            if (!this.Q) {
                float[] fArr3 = sensorEvent.values;
                this.N = fArr3[0];
                this.O = fArr3[1];
                this.P = fArr3[2];
                this.Q = true;
                return;
            }
            float f = this.N;
            float[] fArr4 = sensorEvent.values;
            this.N = z1.a(fArr4[0], f, 0.1f, f);
            float f2 = this.O;
            this.O = z1.a(fArr4[1], f2, 0.1f, f2);
            float f3 = this.P;
            this.P = z1.a(fArr4[2], f3, 0.1f, f3);
            return;
        }
        if (this.U == 2) {
            if (type == 15 || type == 11) {
                SensorManager.getQuaternionFromVector(this.G2, sensorEvent.values);
                long j2 = sensorEvent.timestamp;
                float[] fArr5 = this.G2;
                float f4 = fArr5[0];
                float f5 = fArr5[1];
                float f6 = fArr5[2];
                float f7 = fArr5[3];
                synchronized (this.j) {
                    try {
                        long j3 = this.M;
                        if (j3 == 0) {
                            this.M = j2;
                            this.A2 = j2;
                            this.G = f4;
                            this.C = f4;
                            this.y = f4;
                            this.u = f4;
                            this.q = f4;
                            this.H = f5;
                            this.D = f5;
                            this.z = f5;
                            this.v = f5;
                            this.r = f5;
                            this.I = f6;
                            this.E = f6;
                            this.A = f6;
                            this.w = f6;
                            this.s = f6;
                            this.J = f7;
                            this.F = f7;
                            this.B = f7;
                            this.x = f7;
                            this.t = f7;
                            this.K = true;
                        } else {
                            float f8 = (j2 - j3) * 1.0E-9f;
                            this.M = j2;
                            if (f8 > 0.0f && f8 <= 0.2f) {
                                this.z2++;
                                float fAcos = (((float) Math.acos(Math.min(1.0f, Math.abs((this.t * f7) + ((this.s * f6) + ((this.r * f5) + (this.q * f4))))))) * 2.0f) / Math.max(f8, 0.002f);
                                this.q = f4;
                                this.r = f5;
                                this.s = f6;
                                this.t = f7;
                                J(f8, fAcos, j2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            return;
        }
        if (this.U == 3) {
            if (type == 9 || type == 1) {
                long j4 = sensorEvent.timestamp;
                float[] fArr6 = sensorEvent.values;
                float f9 = fArr6[0];
                float f10 = fArr6[1];
                float f11 = fArr6[2];
                if (Float.isFinite(f9) && Float.isFinite(f10) && Float.isFinite(f11)) {
                    synchronized (this.j) {
                        try {
                            float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10) + (f9 * f9));
                            if (fSqrt < 1.0f) {
                                return;
                            }
                            if (!this.R1) {
                                this.O1 = f9;
                                this.P1 = f10;
                                this.Q1 = f11;
                                this.R1 = true;
                                this.L1 = j4;
                                this.N = f9;
                                this.O = f10;
                                this.P = f11;
                                this.Q = true;
                                if (!this.K) {
                                    z(f9, f10, f11);
                                }
                                return;
                            }
                            float f12 = (j4 - this.L1) * 1.0E-9f;
                            this.L1 = j4;
                            if (f12 > 0.0f && f12 <= 0.5f) {
                                float fAbs = Math.abs(fSqrt - 9.81f) / 1.8f;
                                float f13 = -f12;
                                float fExp = (1.0f - ((float) Math.exp(f13 / 0.12f))) * (1.0f / ((fAbs * fAbs) + 1.0f));
                                float f14 = this.O1;
                                float fA = z1.a(f9, f14, fExp, f14);
                                this.O1 = fA;
                                float f15 = this.P1;
                                float fA2 = z1.a(f10, f15, fExp, f15);
                                this.P1 = fA2;
                                float f16 = this.Q1;
                                float fA3 = z1.a(f11, f16, fExp, f16);
                                this.Q1 = fA3;
                                float f17 = f9 - fA;
                                float f18 = f10 - fA2;
                                float f19 = f11 - fA3;
                                float fSqrt2 = (float) Math.sqrt((f19 * f19) + (f18 * f18) + (f17 * f17));
                                float f20 = this.S1;
                                this.S1 = z1.a(1.0f, (float) Math.exp(f13 / 0.15f), fSqrt2 - f20, f20);
                                this.N = this.O1;
                                this.O = this.P1;
                                this.P = this.Q1;
                                this.Q = true;
                                if (SystemClock.elapsedRealtimeNanos() - this.N1 > 220000000) {
                                    K(j4, 0.0f, 0.0f, 0.0f);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b6 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0007, B:6:0x000b, B:8:0x000f, B:11:0x001c, B:13:0x0024, B:14:0x0028, B:16:0x002a, B:24:0x0048, B:26:0x004e, B:28:0x0054, B:30:0x005a, B:32:0x0064, B:34:0x006c, B:37:0x0076, B:39:0x0095, B:41:0x0099, B:43:0x00b6, B:44:0x00e6, B:46:0x00f6, B:50:0x00ff, B:52:0x0107, B:60:0x019b, B:67:0x01cd, B:69:0x01d1, B:73:0x01f8, B:75:0x0234, B:77:0x0250, B:78:0x0257, B:80:0x0261, B:82:0x029e, B:84:0x02a2, B:87:0x02ae, B:90:0x02b6, B:92:0x02bc, B:94:0x02e0, B:98:0x0343, B:99:0x0350, B:100:0x037e, B:101:0x0390, B:79:0x0259, B:53:0x0123, B:55:0x0168, B:57:0x016e, B:59:0x0174, B:103:0x0392, B:105:0x0394), top: B:109:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x029c  */
    public final void p(long j, float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        synchronized (this.j) {
            try {
                if (!this.K && this.Q) {
                    z(this.N, this.O, this.P);
                }
                long j2 = this.M;
                if (j2 == 0) {
                    this.M = j;
                    this.A2 = j;
                    return;
                }
                float f9 = (j - j2) * 1.0E-9f;
                this.M = j;
                if (f9 > 0.0f && f9 <= 0.5f) {
                    if (f9 > 0.05f) {
                        f9 = 0.05f;
                    }
                    if (Float.isFinite(f) && Float.isFinite(f2) && Float.isFinite(f3) && Math.abs(f) <= 25.0f && Math.abs(f2) <= 25.0f && Math.abs(f3) <= 25.0f) {
                        this.z2++;
                        if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) < 0.028f) {
                            if (this.Q) {
                                float f10 = this.N;
                                float f11 = this.O;
                                float f12 = (f11 * f11) + (f10 * f10);
                                float f13 = this.P;
                                if (Math.abs(((float) Math.sqrt((f13 * f13) + f12)) - 9.81f) < 0.55f) {
                                    float fMin = Math.min(0.05f, f9 / 1.4f);
                                    float f14 = this.e2;
                                    this.e2 = d(((f - f14) * fMin) + f14, 0.08f);
                                    float f15 = this.f2;
                                    this.f2 = d(((f2 - f15) * fMin) + f15, 0.08f);
                                    float f16 = this.g2;
                                    this.g2 = d(((f3 - f16) * fMin) + f16, 0.08f);
                                }
                            } else {
                                float fMin2 = Math.min(0.05f, f9 / 1.4f);
                                float f17 = this.e2;
                                this.e2 = d(((f - f17) * fMin2) + f17, 0.08f);
                                float f18 = this.f2;
                                this.f2 = d(((f2 - f18) * fMin2) + f18, 0.08f);
                                float f19 = this.g2;
                                this.g2 = d(((f3 - f19) * fMin2) + f19, 0.08f);
                            }
                        }
                        float f20 = f - this.e2;
                        float f21 = f2 - this.f2;
                        float f22 = f3 - this.g2;
                        I(f9, (!this.L || this.V) ? 20.5f : 9.5f);
                        if (this.N0) {
                            float f23 = this.Q0;
                            float f24 = this.R0;
                            float f25 = (this.V0 * f24) + (f23 * f20);
                            float f26 = this.S0;
                            float f27 = (this.W0 * f26) + f25;
                            float f28 = this.T0;
                            float f29 = f27 - (this.X0 * f28);
                            float f30 = this.U0;
                            float f31 = f29 - (this.Y0 * f30);
                            float f32 = ((((f23 * f21) + (this.Z0 * f24)) + (this.a1 * f26)) - (this.b1 * f28)) - (this.c1 * f30);
                            float f33 = ((((f23 * f22) + (f24 * this.d1)) + (f26 * this.e1)) - (f28 * this.f1)) - (f30 * this.g1);
                            if (Float.isFinite(f31) && Float.isFinite(f32) && Float.isFinite(f33)) {
                                this.W0 = this.V0;
                                this.V0 = f20;
                                this.Y0 = this.X0;
                                this.X0 = f31;
                                this.a1 = this.Z0;
                                this.Z0 = f21;
                                this.c1 = this.b1;
                                this.b1 = f32;
                                this.e1 = this.d1;
                                this.d1 = f22;
                                this.g1 = this.f1;
                                this.f1 = f33;
                                f20 = f31;
                                f21 = f32;
                                f22 = f33;
                            }
                        } else {
                            this.Y0 = f20;
                            this.X0 = f20;
                            this.W0 = f20;
                            this.V0 = f20;
                            this.c1 = f21;
                            this.b1 = f21;
                            this.a1 = f21;
                            this.Z0 = f21;
                            this.g1 = f22;
                            this.f1 = f22;
                            this.e1 = f22;
                            this.d1 = f22;
                            this.N0 = true;
                        }
                        float fSqrt = (float) Math.sqrt((f22 * f22) + (f21 * f21) + (f20 * f20));
                        if (fSqrt < 7.5E-4f) {
                            f20 = 0.0f;
                            f21 = 0.0f;
                            f22 = 0.0f;
                        } else if (fSqrt < 0.0024f) {
                            float f34 = (fSqrt - 7.5E-4f) / 0.00165f;
                            float fC = z1.C(f34, 2.0f, 3.0f, f34 * f34);
                            f20 *= fC;
                            f21 *= fC;
                            f22 *= fC;
                        }
                        if (this.Q) {
                            float f35 = this.N;
                            float f36 = this.O;
                            float f37 = (f36 * f36) + (f35 * f35);
                            float f38 = this.P;
                            float fSqrt2 = (float) Math.sqrt((f38 * f38) + f37);
                            float fAbs = Math.abs(fSqrt2 - 9.81f);
                            if (fSqrt2 <= 7.5f || fSqrt2 >= 12.2f) {
                                f4 = f9;
                            } else {
                                float f39 = this.N / fSqrt2;
                                float f40 = this.O / fSqrt2;
                                float f41 = this.P / fSqrt2;
                                float f42 = this.r;
                                float f43 = this.t;
                                float f44 = f42 * f43;
                                float f45 = this.q;
                                float f46 = this.s;
                                float fC2 = z1.C(f45, f46, f44, 2.0f);
                                f4 = f9;
                                float fX = z1.x(f46, f43, f45 * f42, 2.0f);
                                float f47 = (f43 * f43) + (((f45 * f45) - (f42 * f42)) - (f46 * f46));
                                float f48 = (f40 * f47) - (f41 * fX);
                                float f49 = (f41 * fC2) - (f47 * f39);
                                float f50 = (f39 * fX) - (f40 * fC2);
                                float f51 = fAbs / 0.85f;
                                float fSqrt3 = ((float) Math.sqrt((f22 * f22) + ((f21 * f21) + (f20 * f20)))) / 0.65f;
                                float f52 = (1.0f / ((fSqrt3 * fSqrt3) + 1.0f)) * (1.0f / ((f51 * f51) + 1.0f));
                                if (this.Y != 0) {
                                    f7 = 1.88f * f52;
                                    f8 = 0.12f;
                                } else {
                                    f7 = 0.22f * f52;
                                    f8 = 0.04f;
                                }
                                float f53 = f7 + f8;
                                float f54 = f52 * 0.018f;
                                this.l1 = d((f54 * f48 * f4) + this.l1, 0.035f);
                                this.m1 = d((f54 * f49 * f4) + this.m1, 0.035f);
                                float fD = d((f54 * f50 * f4) + this.n1, 0.035f);
                                this.n1 = fD;
                                f20 += (f48 * f53) + this.l1;
                                f21 += (f49 * f53) + this.m1;
                                f22 += (f53 * f50) + fD;
                            }
                        } else {
                            f4 = f9;
                        }
                        boolean z = this.k1;
                        if (z) {
                            f5 = 0.5f;
                            f6 = (this.h1 + f20) * 0.5f;
                        } else {
                            f5 = 0.5f;
                            f6 = f20;
                        }
                        float f55 = z ? (this.i1 + f21) * f5 : f21;
                        float f56 = z ? (this.j1 + f22) * f5 : f22;
                        this.h1 = f20;
                        this.i1 = f21;
                        this.j1 = f22;
                        this.k1 = true;
                        float f57 = f6 * f4;
                        float f58 = f55 * f4;
                        float f59 = f56 * f4;
                        float fSqrt4 = (float) Math.sqrt((f59 * f59) + (f58 * f58) + (f57 * f57));
                        if (fSqrt4 > 1.0E-8f) {
                            double d = 0.5f * fSqrt4;
                            float fSin = ((float) Math.sin(d)) / fSqrt4;
                            float fCos = (float) Math.cos(d);
                            float f60 = f57 * fSin;
                            float f61 = f58 * fSin;
                            float f62 = f59 * fSin;
                            float f63 = this.q;
                            float f64 = this.r;
                            float f65 = this.s;
                            float f66 = this.t;
                            float f67 = (((f63 * fCos) - (f64 * f60)) - (f65 * f61)) - (f66 * f62);
                            float f68 = ((f65 * f62) + ((f64 * fCos) + (f63 * f60))) - (f66 * f61);
                            float f69 = (f66 * f60) + (f65 * fCos) + ((f63 * f61) - (f64 * f62));
                            float f70 = (f66 * fCos) + (((f64 * f61) + (f63 * f62)) - (f65 * f60));
                            float fSqrt5 = (float) Math.sqrt((f70 * f70) + (f69 * f69) + (f68 * f68) + (f67 * f67));
                            if (!Float.isFinite(fSqrt5) || fSqrt5 <= 1.0E-6f) {
                                this.G = 1.0f;
                                this.C = 1.0f;
                                this.y = 1.0f;
                                this.u = 1.0f;
                                this.q = 1.0f;
                                this.H = 0.0f;
                                this.D = 0.0f;
                                this.z = 0.0f;
                                this.v = 0.0f;
                                this.r = 0.0f;
                                this.I = 0.0f;
                                this.E = 0.0f;
                                this.A = 0.0f;
                                this.w = 0.0f;
                                this.s = 0.0f;
                                this.J = 0.0f;
                                this.F = 0.0f;
                                this.B = 0.0f;
                                this.x = 0.0f;
                                this.t = 0.0f;
                                this.k1 = false;
                            } else {
                                this.q = f67 / fSqrt5;
                                this.r = f68 / fSqrt5;
                                this.s = f69 / fSqrt5;
                                this.t = f70 / fSqrt5;
                            }
                        }
                        J(f4, (float) Math.sqrt((f22 * f22) + (f21 * f21) + (f20 * f20)), j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        return this.U <= 2 || this.V;
    }

    public final long r(long j, boolean z) {
        if (this.e) {
            return j;
        }
        synchronized (this.u2) {
            try {
                int i = this.y2;
                if (i == 1) {
                    return j;
                }
                if (i == 2) {
                    return (SystemClock.elapsedRealtimeNanos() - System.nanoTime()) + j;
                }
                if (!z && i == 3) {
                    long j2 = this.v2;
                    if (j2 != Long.MAX_VALUE) {
                        return j + j2;
                    }
                }
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long jNanoTime = System.nanoTime();
                if (this.y2 == 0 && j > 0) {
                    long jAbs = Math.abs(jElapsedRealtimeNanos - j);
                    long jAbs2 = Math.abs(jNanoTime - j);
                    if (jAbs < 2000000000 && jAbs <= jAbs2) {
                        this.y2 = 1;
                        return j;
                    }
                    if (jAbs2 < 2000000000) {
                        this.y2 = 2;
                        return (jElapsedRealtimeNanos - jNanoTime) + j;
                    }
                    this.y2 = 3;
                }
                long j3 = (jElapsedRealtimeNanos - j) - 24000000;
                long j4 = this.v2;
                if (j4 == Long.MAX_VALUE) {
                    this.v2 = j3;
                    this.w2 = j3;
                    this.x2 = jElapsedRealtimeNanos;
                } else {
                    if (j3 < this.w2) {
                        this.w2 = j3;
                    }
                    if (j3 < j4) {
                        this.v2 = j3;
                    } else if (jElapsedRealtimeNanos - this.x2 > 5000000000L) {
                        this.v2 = j4 + ((this.w2 - j4) / 4);
                        this.w2 = j3;
                        this.x2 = jElapsedRealtimeNanos;
                    }
                }
                return j + this.v2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(long j, long j2) {
        int i;
        if (this.i2) {
            long jR = r(j2, false);
            float f = this.J1;
            float f2 = f >= 0.28f ? this.H1 : 0.0f;
            float f3 = f >= 0.28f ? this.I1 : 0.0f;
            synchronized (this.h2) {
                try {
                    if (this.i2 && (i = this.r2) < 72000) {
                        long[] jArr = this.n2;
                        if (i >= jArr.length) {
                            int iMin = Math.min(72000, jArr.length * 2);
                            this.n2 = Arrays.copyOf(this.n2, iMin);
                            this.o2 = Arrays.copyOf(this.o2, iMin);
                            this.p2 = Arrays.copyOf(this.p2, iMin);
                            this.q2 = Arrays.copyOf(this.q2, iMin);
                        }
                        long[] jArr2 = this.n2;
                        int i2 = this.r2;
                        jArr2[i2] = j;
                        this.o2[i2] = jR;
                        this.p2[i2] = f2;
                        this.q2[i2] = f3;
                        this.r2 = i2 + 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final float[] t(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2) {
        float f5 = fArr[0];
        float f6 = fArr2[0];
        float f7 = fArr[1];
        float f8 = fArr2[1];
        float f9 = fArr[2];
        float f10 = fArr2[2];
        float f11 = fArr[3];
        float f12 = fArr2[3];
        float f13 = (f11 * f12) + (f9 * f10) + (f7 * f8) + (f5 * f6);
        float f14 = (f11 * f10) + (((f5 * f8) - (f7 * f6)) - (f9 * f12));
        float f15 = (((f7 * f12) + (f5 * f10)) - (f9 * f6)) - (f11 * f8);
        float f16 = ((f9 * f8) + ((f5 * f12) - (f7 * f10))) - (f11 * f6);
        if (f13 < 0.0f) {
            f13 = -f13;
            f14 = -f14;
            f15 = -f15;
            f16 = -f16;
        }
        float fSqrt = (float) Math.sqrt((f16 * f16) + (f15 * f15) + (f14 * f14));
        float[] fArr3 = this.I2;
        if (fSqrt < 1.0E-7f) {
            fArr3[0] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[2] = 0.0f;
            return fArr3;
        }
        float fAtan2 = ((((float) Math.atan2(fSqrt, f13)) * 2.0f) * f4) / fSqrt;
        fArr3[0] = f * f14 * fAtan2;
        fArr3[1] = f2 * f15 * fAtan2;
        fArr3[2] = f3 * f16 * fAtan2;
        return fArr3;
    }

    public final void u() {
        synchronized (this.j) {
            this.K1 = 0L;
            this.L1 = 0L;
            this.M1 = 0L;
            this.N1 = 0L;
            this.R1 = false;
            this.S1 = 0.0f;
            this.W1 = false;
            this.d2 = 0.0f;
            this.Z1 = 0.0f;
            this.a2 = 0.0f;
            this.b2 = 0.0f;
            this.c2 = 0.0f;
        }
    }

    public final void v(float f, float f2, float f3, float f4, boolean z, float f5, float f6, float f7, float[] fArr) {
        double d = z ? f5 : f3 * f4;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f8 = 0.0f;
        float[] fArr2 = this.D0;
        w(f, f2, 0.0f, f4, fArr2);
        float fMax = 1.0f / Math.max(0.25f, fArr2[8]);
        float f9 = fArr2[2] * fMax;
        float f10 = fArr2[5] * fMax;
        float f11 = 0.0f;
        for (int i = 0; i < 4; i++) {
            float f12 = (i & 1) == 0 ? -f6 : f6;
            float f13 = (i & 2) == 0 ? -f7 : f7;
            float fAbs = Math.abs(((f12 * fCos) - (f13 * fSin)) + f9);
            float fAbs2 = Math.abs((f13 * fCos) + (f12 * fSin) + f10);
            if (fAbs > f8) {
                f8 = fAbs;
            }
            if (fAbs2 > f11) {
                f11 = fAbs2;
            }
        }
        fArr[0] = f8;
        fArr[1] = f11;
        float[] fArr3 = this.J2;
        fArr3[0] = f9;
        fArr3[1] = f10;
        fArr3[2] = fCos;
        fArr3[3] = fSin;
    }

    public final void x(long j, float[] fArr) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i2 = this.o;
        int i3 = this.p;
        int i4 = ((i2 - i3) + 8192) % 8192;
        int i5 = i3 - 1;
        long[] jArr = this.k;
        if (j <= jArr[i4]) {
            i = 0;
            i5 = 0;
        } else if (j >= jArr[(i2 + 8191) % 8192]) {
            i = i5;
        } else {
            int i6 = 0;
            while (i5 - i6 > 1) {
                int i7 = (i6 + i5) >>> 1;
                if (jArr[(i4 + i7) % 8192] <= j) {
                    i6 = i7;
                } else {
                    i5 = i7;
                }
            }
            int i8 = i5;
            i5 = i6;
            i = i8;
        }
        int i9 = (i5 + i4) % 8192;
        int i10 = (i4 + i) % 8192;
        int i11 = i9 * 4;
        float[] fArr2 = this.l;
        if (i9 == i10) {
            fArr[0] = fArr2[i11];
            fArr[1] = fArr2[i11 + 1];
            fArr[2] = fArr2[i11 + 2];
            fArr[3] = fArr2[i11 + 3];
            return;
        }
        long j2 = jArr[i10];
        long j3 = jArr[i9];
        long j4 = j2 - j3;
        float fMin = j4 > 0 ? Math.min(1.0f, Math.max(0.0f, (j - j3) / j4)) : 0.0f;
        int i12 = i10 * 4;
        int i13 = i11 + 1;
        int i14 = i12 + 1;
        int i15 = i11 + 2;
        int i16 = i12 + 2;
        int i17 = i11 + 3;
        int i18 = i12 + 3;
        float f6 = (fArr2[i17] * fArr2[i18]) + (fArr2[i15] * fArr2[i16]) + (fArr2[i13] * fArr2[i14]) + (fArr2[i11] * fArr2[i12]);
        float f7 = f6 < 0.0f ? -1.0f : 1.0f;
        float f8 = f6 * f7;
        if (f8 > 0.9995f) {
            f = 1.0f - fMin;
        } else {
            float fAcos = (float) Math.acos(Math.min(1.0f, f8));
            float fSin = 1.0f / ((float) Math.sin(fAcos));
            float fSin2 = ((float) Math.sin((1.0f - fMin) * fAcos)) * fSin;
            fMin = ((float) Math.sin(fMin * fAcos)) * fSin;
            f = fSin2;
        }
        float f9 = f7;
        float fA = z1.A(f9, fArr2[i12], fMin, fArr2[i11] * f);
        float fA2 = z1.A(f9, fArr2[i14], fMin, fArr2[i13] * f);
        float fA3 = z1.A(f9, fArr2[i16], fMin, fArr2[i15] * f);
        float fA4 = z1.A(f9, fArr2[i18], fMin, fArr2[i17] * f);
        float fSqrt = (float) Math.sqrt((fA4 * fA4) + (fA3 * fA3) + (fA2 * fA2) + (fA * fA));
        if (fSqrt > 1.0E-6f) {
            f4 = fA / fSqrt;
            float f10 = fA2 / fSqrt;
            f2 = fA3 / fSqrt;
            f5 = fA4 / fSqrt;
            f3 = f10;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 1.0f;
            f5 = 0.0f;
        }
        fArr[0] = f4;
        fArr[1] = f3;
        fArr[2] = f2;
        fArr[3] = f5;
    }

    public final float y(long j) {
        int i = this.o;
        int i2 = this.p;
        int i3 = ((i - i2) + 8192) % 8192;
        int i4 = i2 - 1;
        long[] jArr = this.k;
        int i5 = 0;
        if (j <= jArr[i3]) {
            i4 = 0;
        } else if (j >= jArr[(i + 8191) % 8192]) {
            i5 = i4;
        } else {
            while (i4 - i5 > 1) {
                int i6 = (i5 + i4) >>> 1;
                if (jArr[(i3 + i6) % 8192] <= j) {
                    i5 = i6;
                } else {
                    i4 = i6;
                }
            }
            int i7 = i5;
            i5 = i4;
            i4 = i7;
        }
        int i8 = (i4 + i3) % 8192;
        int i9 = (i3 + i5) % 8192;
        float fMin = 0.0f;
        if (i8 != i9) {
            long j2 = jArr[i9];
            long j3 = jArr[i8];
            long j4 = j2 - j3;
            if (j4 > 0) {
                fMin = Math.min(1.0f, Math.max(0.0f, (j - j3) / j4));
            }
        }
        float[] fArr = this.n;
        float f = fArr[i8];
        float f2 = fArr[i9] - f;
        while (f2 > 3.141592653589793d) {
            f2 -= 6.2831855f;
        }
        while (f2 < -3.141592653589793d) {
            f2 += 6.2831855f;
        }
        return (f2 * fMin) + f;
    }

    public final void z(float f, float f2, float f3) {
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        if (fSqrt < 4.0f) {
            return;
        }
        float f4 = f / fSqrt;
        float f5 = f2 / fSqrt;
        float f6 = f3 / fSqrt;
        if (f6 > 0.9999f) {
            this.q = 1.0f;
            this.r = 0.0f;
            this.s = 0.0f;
            this.t = 0.0f;
        } else if (f6 < -0.9999f) {
            this.q = 0.0f;
            this.r = 1.0f;
            this.s = 0.0f;
            this.t = 0.0f;
        } else {
            float f7 = -f4;
            float f8 = f6 + 1.0f;
            this.q = f8;
            this.r = f5;
            this.s = f7;
            this.t = 0.0f;
            float f9 = 0.0f * 0.0f;
            float fSqrt2 = (float) Math.sqrt(f9 + (f7 * f7) + (f5 * f5) + (f8 * f8));
            this.q /= fSqrt2;
            this.r /= fSqrt2;
            this.s /= fSqrt2;
            this.t /= fSqrt2;
        }
        float f10 = this.q;
        this.u = f10;
        float f11 = this.r;
        this.v = f11;
        float f12 = this.s;
        this.w = f12;
        float f13 = this.t;
        this.x = f13;
        this.y = f10;
        this.z = f11;
        this.A = f12;
        this.B = f13;
        this.C = f10;
        this.D = f11;
        this.E = f12;
        this.F = f13;
        this.G = f10;
        this.H = f11;
        this.I = f12;
        this.J = f13;
        this.K = true;
    }
}
