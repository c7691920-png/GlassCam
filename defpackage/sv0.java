package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class sv0 implements SurfaceTexture.OnFrameAvailableListener {
    public static final float[] c4 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static volatile String d4 = "";
    public static volatile String e4 = "";
    public int A;
    public int A0;
    public int A1;
    public volatile int A2;
    public int A3;
    public int B;
    public int B0;
    public int B1;
    public volatile int B2;
    public int B3;
    public int C;
    public int C0;
    public final int[] C1;
    public volatile boolean C2;
    public int C3;
    public int D;
    public volatile int D0;
    public int[] D1;
    public boolean D2;
    public ByteBuffer D3;
    public int E;
    public volatile int E0;
    public long[] E1;
    public boolean E2;
    public byte[] E3;
    public int F;
    public int F0;
    public long[] F1;
    public boolean F2;
    public ByteBuffer F3;
    public int G;
    public volatile te0 G0;
    public long[] G1;
    public float G2;
    public ByteBuffer G3;
    public int H;
    public volatile boolean H0;
    public long[] H1;
    public long H2;
    public byte[] H3;
    public int I;
    public volatile float I0;
    public long[] I1;
    public int I2;
    public int[] I3;
    public int J;
    public te0 J0;
    public float[] J1;
    public int J2;
    public final rv0 J3;
    public int K;
    public SurfaceTexture K0;
    public boolean[] K1;
    public int K2;
    public final rv0 K3;
    public int L;
    public Surface L0;
    public int L1;
    public int L2;
    public volatile boolean L3;
    public volatile boolean M;
    public FloatBuffer M0;
    public int M1;
    public int M2;
    public volatile boolean M3;
    public volatile boolean N;
    public final r61 N0;
    public int N1;
    public int N2;
    public volatile int N3;
    public long O;
    public final float O0;
    public long O1;
    public int O2;
    public volatile int O3;
    public volatile long P;
    public volatile float P0;
    public long P1;
    public int P2;
    public int P3;
    public volatile long Q;
    public final float[] Q0;
    public int Q1;
    public int Q2;
    public boolean Q3;
    public volatile long R;
    public final float[] R0;
    public boolean R1;
    public int R2;
    public volatile ng0 R3;
    public boolean S;
    public final float[] S0;
    public long S1;
    public int S2;
    public volatile int S3;
    public boolean T;
    public final float[] T0;
    public boolean T1;
    public int T2;
    public volatile int T3;
    public boolean U;
    public final int[] U0;
    public boolean U1;
    public int U2;
    public long U3;
    public int V;
    public volatile boolean V0;
    public int V1;
    public int V2;
    public long V3;
    public int W;
    public boolean W0;
    public int W1;
    public int W2;
    public long W3;
    public int X;
    public boolean X0;
    public int X1;
    public int X2;
    public long X3;
    public int Y;
    public int Y0;
    public int Y1;
    public int Y2;
    public boolean Y3;
    public int Z;
    public int Z0;
    public final int[] Z1;
    public int Z2;
    public final Object Z3;
    public final Surface a;
    public int a0;
    public int a1;
    public final int[] a2;
    public int a3;
    public final AtomicInteger a4;
    public final Surface b;
    public int b0;
    public int b1;
    public int b2;
    public int b3;
    public volatile boolean b4;
    public final int c;
    public int c0;
    public int c1;
    public int c2;
    public int c3;
    public final int d;
    public int d0;
    public int d1;
    public ByteBuffer d2;
    public int d3;
    public final int e;
    public int e0;
    public int e1;
    public int e2;
    public int e3;
    public final int f;
    public int f0;
    public int f1;
    public final sg1 f2;
    public int f3;
    public final int g;
    public int g0;
    public int g1;
    public final rg1 g2;
    public int g3;
    public final boolean h;
    public int h0;
    public int h1;
    public volatile boolean h2;
    public int h3;
    public HandlerThread i;
    public int i0;
    public int i1;
    public volatile float i2;
    public int i3;
    public Handler j;
    public int j0;
    public int j1;
    public volatile float j2;
    public int j3;
    public EGLDisplay k;
    public int k0;
    public int k1;
    public volatile int k2;
    public int k3;
    public EGLContext l;
    public int l0;
    public int l1;
    public volatile boolean l2;
    public float l3;
    public EGLConfig m;
    public int m0;
    public int m1;
    public volatile qv0 m2;
    public long m3;
    public EGLSurface n;
    public int n0;
    public int n1;
    public volatile long n2;
    public final int[] n3;
    public EGLSurface o;
    public int o0;
    public int o1;
    public volatile boolean o2;
    public int o3;
    public EGLSurface p;
    public int p0;
    public int p1;
    public volatile float p2;
    public int p3;
    public volatile int q;
    public int q0;
    public int q1;
    public volatile float q2;
    public int q3;
    public volatile int r;
    public int r0;
    public int r1;
    public volatile float r2;
    public int r3;
    public volatile int s;
    public int s0;
    public int s1;
    public volatile float s2;
    public int s3;
    public int t;
    public int t0;
    public int t1;
    public volatile float t2;
    public int t3;
    public int u;
    public int u0;
    public int u1;
    public volatile float u2;
    public int u3;
    public int v;
    public int v0;
    public int v1;
    public volatile float v2;
    public int v3;
    public int w;
    public volatile boolean w0;
    public int w1;
    public volatile int w2;
    public int w3;
    public int x;
    public volatile boolean x0;
    public int x1;
    public volatile int x2;
    public int x3;
    public int y;
    public volatile int y0;
    public int y1;
    public volatile byte[] y2;
    public int y3;
    public int z;
    public int z0;
    public int z1;
    public volatile int[] z2;
    public int z3;

    public sv0(Surface surface, int i, int i2, boolean z, r61 r61Var, float f) {
        this(null, surface, i, i2, z, 0, r61Var, f, false);
    }

    public static void L(int i) {
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
    }

    public static void b(int i, int i2, int i3, int i4, int i5) {
        int iG = ss0.g(i);
        if (iG == 0) {
            if (i2 >= 0) {
                GLES20.glUniform4f(i2, 0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            return;
        }
        float[] fArr = ss0.e[ss0.g(iG)];
        float f = fArr[2];
        if (i2 >= 0) {
            GLES20.glUniform4f(i2, fArr[0] * f, fArr[1] * f, f, fArr[4] * f);
        }
        if (i3 >= 0) {
            GLES20.glUniform4f(i3, (fArr[3] * f) + 1.0f, fArr[7] * f, fArr[6] * f, fArr[5] * f);
        }
        if (i4 >= 0) {
            GLES20.glUniform4f(i4, (fArr[8] * f) + 1.0f, (fArr[9] * f) + 1.0f, (fArr[10] * f) + 1.0f, fArr[14] * f);
        }
        if (i5 >= 0) {
            GLES20.glUniform3f(i5, fArr[11] * f, fArr[12] * f, fArr[13] * f);
        }
    }

    public static void c(int i, int i2) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(3553, i2);
    }

    public static int d(String str, String str2) {
        int iG = g(str, 35633);
        int iG2 = g(str2, 35632);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iG);
        GLES20.glAttachShader(iGlCreateProgram, iG2);
        GLES20.glBindAttribLocation(iGlCreateProgram, 0, "aPosition");
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iG);
        GLES20.glDeleteShader(iG2);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        throw new RuntimeException("link: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
    }

    public static int g(String str, int i) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new RuntimeException("shader: " + strGlGetShaderInfoLog);
    }

    public static int q(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        if (i > 0 && i2 > 0) {
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        }
        return iArr[0];
    }

    public final void A(boolean z, float f, boolean z2) {
        this.i2 = Math.max(5.0E-4f, f);
        this.j2 = 4.0f;
        this.l2 = z2;
        this.h2 = z;
        if (z) {
            return;
        }
        this.D2 = false;
        this.G2 = 0.0f;
    }

    public final void B(byte[] bArr, int i, int i2, int[] iArr) {
        synchronized (this.Z3) {
            this.y2 = bArr;
            this.z2 = iArr;
            this.A2 = i;
            this.B2 = i2;
            this.C2 = true;
        }
    }

    public final void C() {
        this.b4 = true;
        x();
    }

    public final void D() {
        int iIncrementAndGet = this.a4.incrementAndGet();
        if (!this.L3) {
            long jNanoTime = System.nanoTime();
            Handler handler = this.j;
            if (handler != null && !this.M3) {
                handler.post(new g10(this, iIncrementAndGet, jNanoTime));
                return;
            }
            this.J3.b(jNanoTime);
            this.P1 = jNanoTime;
            this.Q1 = 0;
            this.R1 = false;
            this.O = Long.MIN_VALUE;
            this.S1 = -1L;
            this.U3 = 0L;
            this.V3 = Long.MIN_VALUE;
            this.W3 = Long.MIN_VALUE;
        }
        this.L3 = true;
    }

    public final void E(boolean z) {
        this.x0 = z;
    }

    public final void F(Surface surface, int i, int i2, int i3) {
        Handler handler = this.j;
        if (handler == null || this.M3) {
            return;
        }
        CountDownLatch countDownLatch = (surface != null || Thread.currentThread() == this.i) ? null : new CountDownLatch(1);
        boolean zPost = handler.post(new hf(this, i, i2, i3, surface, countDownLatch));
        if (countDownLatch == null || !zPost) {
            return;
        }
        try {
            countDownLatch.await(350L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void G(te0 te0Var, float f) {
        this.I0 = Math.max(0.0f, Math.min(1.0f, f));
        this.G0 = te0Var;
        this.H0 = true;
    }

    public final void H(boolean z) {
        this.w0 = z;
    }

    public final void I(int i) {
        int iMax = Math.max(1, i);
        int iMax2 = Math.max(24, 30);
        this.S3 = iMax;
        this.T3 = iMax2;
        Handler handler = this.j;
        if (handler != null && !this.M3 && Thread.currentThread() != this.i) {
            handler.post(new x1(25, this));
            return;
        }
        this.U3 = 0L;
        this.V3 = Long.MIN_VALUE;
        this.W3 = Long.MIN_VALUE;
    }

    public final void J(float f) {
        this.P0 = Math.max(0.3f, f);
        x();
        if (this.N0 == null || !this.N) {
            return;
        }
        r61 r61Var = this.N0;
        float fMax = this.e / (Math.max(1.0f, this.O0 * this.P0) * 2.0f);
        float fMax2 = this.f / (Math.max(1.0f, this.O0 * this.P0) * 2.0f);
        r61Var.getClass();
        if (fMax <= 1.0E-4f || fMax2 <= 1.0E-4f) {
            return;
        }
        synchronized (r61Var.h2) {
            try {
                if (r61Var.i2) {
                    r61Var.s2 = fMax2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void K() {
        HandlerThread handlerThread = new HandlerThread("RecorderPipe", -4);
        this.i = handlerThread;
        handlerThread.start();
        this.j = new Handler(this.i.getLooper());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Exception[] excArr = new Exception[1];
        this.j.post(new y1(this, excArr, countDownLatch, 13));
        if (countDownLatch.await(4L, TimeUnit.SECONDS) && excArr[0] == null && this.L0 != null) {
            return;
        }
        y();
        Exception exc = excArr[0];
        if (exc == null) {
            throw new RuntimeException("RecorderPipe init timeout");
        }
    }

    public final void M() {
        int i;
        synchronized (this.Z3) {
            try {
                if (this.C2) {
                    byte[] bArr = this.y2;
                    int[] iArr = this.z2;
                    int i2 = this.A2;
                    int i3 = this.B2;
                    this.C2 = false;
                    if (bArr == null || iArr == null || i2 <= 0 || i3 <= 0 || bArr.length < (i = i2 * i3) || iArr.length < i) {
                        return;
                    }
                    ByteBuffer byteBuffer = this.F3;
                    if (byteBuffer == null || byteBuffer.capacity() < i) {
                        this.F3 = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                    }
                    ByteBuffer byteBuffer2 = this.G3;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < i * 4) {
                        this.G3 = ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder());
                    }
                    byte[] bArr2 = this.H3;
                    if (bArr2 == null || bArr2.length < i * 4) {
                        this.H3 = new byte[i * 4];
                    }
                    this.F3.clear();
                    this.F3.put(bArr, 0, i).position(0);
                    byte[] bArr3 = this.H3;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < i) {
                        int i6 = iArr[i4];
                        bArr3[i5] = (byte) ((i6 >> 16) & 255);
                        bArr3[i5 + 1] = (byte) ((i6 >> 8) & 255);
                        bArr3[i5 + 2] = (byte) (i6 & 255);
                        bArr3[i5 + 3] = -1;
                        i4++;
                        i5 += 4;
                    }
                    this.G3.clear();
                    this.G3.put(bArr3, 0, i * 4).position(0);
                    GLES20.glPixelStorei(3317, 1);
                    GLES20.glBindTexture(3553, this.t3);
                    GLES20.glTexImage2D(3553, 0, 6409, i2, i3, 0, 6409, 5121, this.F3);
                    GLES20.glBindTexture(3553, this.u3);
                    GLES20.glTexImage2D(3553, 0, 6408, i2, i3, 0, 6408, 5121, this.G3);
                    this.B3 = i2;
                    this.C3 = i3;
                    this.D2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(int i, int i2, int i3, int i4) {
        if (i >= 0) {
            GLES20.glUniform1f(i, this.D0);
        }
        if (i2 >= 0) {
            GLES20.glUniform1f(i2, this.E0);
        }
        if (this.H0) {
            this.H0 = false;
            te0 te0Var = this.G0;
            try {
                if (te0Var == null) {
                    this.J0 = null;
                } else {
                    if (this.F0 == 0) {
                        int[] iArr = new int[1];
                        GLES20.glGenTextures(1, iArr, 0);
                        this.F0 = iArr[0];
                    }
                    int iMin = Math.min(te0Var.a, 33);
                    while (GLES20.glGetError() != 0) {
                    }
                    GLES20.glActiveTexture(33987);
                    GLES20.glBindTexture(3553, this.F0);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexParameteri(3553, 10242, 33071);
                    GLES20.glTexParameteri(3553, 10243, 33071);
                    GLES20.glPixelStorei(3317, 4);
                    GLES20.glTexImage2D(3553, 0, 6408, iMin * iMin, iMin, 0, 6408, 5121, te0Var.a());
                    int iGlGetError = GLES20.glGetError();
                    GLES20.glActiveTexture(33984);
                    if (iGlGetError != 0) {
                        te0Var = null;
                    }
                    this.J0 = te0Var;
                }
            } catch (RuntimeException unused) {
                this.J0 = null;
            }
        }
        te0 te0Var2 = this.J0;
        float f = this.I0;
        float f2 = 0.0f;
        if (te0Var2 == null || f <= 0.001f || this.F0 == 0) {
            if (this.u != 0) {
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(3553, this.u);
                GLES20.glActiveTexture(33984);
            }
            if (i3 >= 0) {
                GLES20.glUniform1i(i3, 3);
            }
            if (i4 >= 0) {
                GLES20.glUniform4f(i4, 0.0f, 33.0f, 0.0f, 0.0f);
                return;
            }
            return;
        }
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.F0);
        GLES20.glActiveTexture(33984);
        if (i3 >= 0) {
            GLES20.glUniform1i(i3, 3);
        }
        if (te0Var2.c && this.D0 == 0) {
            f2 = 1.0f;
        }
        if (i4 >= 0) {
            GLES20.glUniform4f(i4, 1.0f, Math.min(te0Var2.a, 33), f, f2);
        }
    }

    public final EGLConfig e(boolean z) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        if (!EGL14.eglChooseConfig(this.k, z ? new int[]{12324, 10, 12323, 10, 12322, 10, 12321, 2, 12352, 68, 12610, 1, 12344} : new int[]{12324, 10, 12323, 10, 12322, 10, 12321, 2, 12352, 68, 12344}, 0, eGLConfigArr, 0, 1, iArr, 0) || iArr[0] <= 0) {
            return null;
        }
        return eGLConfigArr[0];
    }

    public final EGLConfig[] f(boolean z) {
        int i;
        EGLConfig[] eGLConfigArr = new EGLConfig[16];
        int[] iArr = new int[1];
        return (!EGL14.eglChooseConfig(this.k, z ? new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12610, 1, 12344} : new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 16, iArr, 0) || (i = iArr[0]) <= 0) ? new EGLConfig[0] : (EGLConfig[]) Arrays.copyOf(eGLConfigArr, Math.min(i, 16));
    }

    public final float h() {
        float f;
        r61 r61Var = this.N0;
        if (r61Var == null) {
            return this.b4 ? 1.0f : 0.93f;
        }
        int i = r61Var.Y;
        if (i == 2) {
            return Math.min(0.47f, ((float) (((double) Math.min(this.e, this.f)) / Math.hypot(this.e, this.f))) * 0.94f);
        }
        if (i == 1) {
            return Math.min(0.55f, r61.e(this.e, this.f) * 0.95f);
        }
        if (this.N) {
            return 0.88f;
        }
        if (this.b4) {
            f = this.N0.a0 ? 0.86f : 0.92f;
            float f2 = (50 - s61.c) / 50.0f;
            return Math.max(0.6f, Math.min(0.97f, (f2 >= 0.0f ? f2 * 0.06f : f2 * 0.07f) + f));
        }
        f = this.N0.a0 ? 0.8f : 0.86f;
        float f3 = (50 - s61.c) / 50.0f;
        return Math.max(0.6f, Math.min(0.97f, (f3 >= 0.0f ? f3 * 0.06f : f3 * 0.07f) + f));
    }

    public final void i() {
        int[] iArr = this.C1;
        try {
            int[] iArr2 = this.D1;
            if (iArr2 != null) {
                GLES20.glDeleteTextures(iArr2.length, iArr2, 0);
                this.D1 = null;
            }
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                iArr[0] = 0;
            }
            int i = this.Y0;
            if (i != 0) {
                GLES20.glDeleteProgram(i);
                this.Y0 = 0;
            }
            int i2 = this.c1;
            if (i2 != 0) {
                GLES20.glDeleteProgram(i2);
                this.c1 = 0;
            }
        } catch (Exception unused) {
        }
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.W0 = false;
    }

    public final void j() {
        int[] iArr = this.Z1;
        int[] iArr2 = this.a2;
        try {
            if (iArr2[0] != 0) {
                GLES20.glDeleteTextures(1, iArr2, 0);
                iArr2[0] = 0;
            }
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                iArr[0] = 0;
            }
            int i = this.V1;
            if (i != 0) {
                GLES20.glDeleteProgram(i);
                this.V1 = 0;
            }
        } catch (Exception unused) {
        }
        this.T1 = false;
        this.d2 = null;
        sg1 sg1Var = this.f2;
        sg1Var.i = false;
        sg1Var.j = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    public final void k(int i, int i2, int i3) {
        int iRound;
        int i4;
        int i5;
        int i6;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glClear(16384);
        int i7 = (i3 == 1 || i3 == 3) ? this.w3 : this.v3;
        int i8 = (i3 == 1 || i3 == 3) ? this.v3 : this.w3;
        if (i7 <= 0 || i8 <= 0 || i <= 0 || i2 <= 0) {
            iRound = i;
            i4 = i2;
            i5 = 0;
            i6 = 0;
        } else {
            float f = i7 / i8;
            float f2 = i;
            float f3 = i2;
            float f4 = f2 / f3;
            if (Math.abs(f - f4) > 0.02f) {
                iRound = f > f4 ? Math.round(f3 * f) : i;
                int iRound2 = f > f4 ? i2 : Math.round(f2 / f);
                i6 = (i2 - iRound2) / 2;
                i4 = iRound2;
                i5 = (i - iRound) / 2;
            } else {
                iRound = i;
                i4 = i2;
                i5 = 0;
                i6 = 0;
            }
        }
        c(0, this.o3);
        c(1, this.r3);
        c(2, this.q3);
        c(3, this.p3);
        GLES20.glActiveTexture(33984);
        GLES20.glUseProgram(this.L2);
        GLES20.glUniform1i(this.d3, 0);
        GLES20.glUniform1i(this.e3, 1);
        GLES20.glUniform1i(this.f3, 2);
        int i9 = this.g3;
        if (i9 >= 0) {
            GLES20.glUniform1i(i9, 3);
        }
        int i10 = this.h3;
        if (i10 >= 0) {
            GLES20.glUniform2f(i10, 1.0f / Math.max(1.0f, this.x3), 1.0f / Math.max(1.0f, this.y3));
        }
        GLES20.glUniform1f(this.i3, this.i2 * this.y3 * this.G2);
        GLES20.glUniform1f(this.j3, this.l2 ? 1.0f : 0.0f);
        u(this.L2, this.k3, i5, i6, iRound, i4, i3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x0277  */
    /* JADX WARN: Code duplicated, block: B:120:0x0279  */
    /* JADX WARN: Code duplicated, block: B:122:0x027d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0285  */
    /* JADX WARN: Code duplicated, block: B:128:0x028c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0290  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0303  */
    /* JADX WARN: Code duplicated, block: B:157:0x0307  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x011c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0123  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:56:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182  */
    /* JADX WARN: Code duplicated, block: B:74:0x0189  */
    /* JADX WARN: Code duplicated, block: B:77:0x0190  */
    /* JADX WARN: Code duplicated, block: B:79:0x0196  */
    /* JADX WARN: Code duplicated, block: B:80:0x0199  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    public final void l(int i, int i2, int i3, int i4, boolean z, long j, boolean z2) {
        float f;
        boolean z3;
        int i5;
        int i6;
        float f2;
        float f3;
        float f4;
        float f5;
        ?? r6;
        int i7;
        int i8;
        int i9;
        ?? r11;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        float f6;
        int i18;
        float f7;
        int i19;
        double radians;
        int i20;
        int i21;
        int i22;
        float[] fArr;
        int i23;
        int i24;
        int i25;
        int i26;
        float f8;
        int i27;
        float f9;
        float f10;
        int iMax;
        float f11 = this.J1[i];
        if (f11 <= 0.1f) {
            f11 = this.P0;
        }
        float f12 = this.O0 * f11;
        float fH = h();
        if (z2) {
            if (i4 == 1 || i4 == 3) {
                f10 = i3;
                iMax = Math.max(1, i2);
            } else {
                f10 = i2;
                iMax = Math.max(1, i3);
            }
            float f13 = f10 / iMax;
            float fMax = this.e / Math.max(1, this.f);
            if (Math.abs(f13 - fMax) <= 0.02f) {
                f = fH;
            } else if (f13 < fMax) {
                float f14 = (f13 / fMax) * fH;
                f = fH;
                fH = f14;
            } else {
                f = (fMax / f13) * fH;
            }
        } else {
            f = fH;
        }
        float f15 = f12 * 2.0f;
        float f16 = this.e / f15;
        float f17 = this.f / f15;
        this.R0[3] = 0.0f;
        if (z && this.N0 != null) {
            long j2 = this.G1[i];
            long j3 = j2 / 2;
            long jMax = this.E1[i] + Math.max(0L, Math.min(18000000L, this.H1[i] / 2));
            if (j3 <= 0) {
                j3 = 5500000;
            }
            long j4 = jMax + j3;
            long jMax2 = ((long) Math.max(0, this.L1 - 1)) * j;
            boolean z4 = false;
            float f18 = fH;
            float f19 = f;
            this.N0.g(j4, j2, f16, f17, f18, f19, this.R0);
            z3 = z4;
            if (this.N0.o(j4, jMax2, f16, f17, f18, f19, this.Q0, this.T0)) {
                float[] fArr2 = this.Q0;
                f5 = fArr2[0];
                float f20 = fArr2[1];
                f3 = fArr2[2];
                float f21 = fArr2[3];
                i5 = 4;
                float f22 = fArr2[4];
                i6 = 5;
                f = fArr2[5];
                fH = f22;
                f4 = f21;
                f2 = f20;
                r6 = z4;
            }
            GLES20.glViewport(r6, r6, i2, i3);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            GLES20.glUseProgram(this.c1);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.D1[i]);
            i7 = this.d1;
            if (i7 >= 0) {
                GLES20.glUniform1i(i7, r6);
            }
            i8 = this.e1;
            if (i8 >= 0) {
                GLES20.glUniform1i(i8, i4);
            }
            i9 = this.f1;
            if (i9 >= 0) {
                GLES20.glUniform4f(i9, f5, f2, f3, f4);
            }
            if (z || this.N0 == null || this.Q0[6] <= 0.5f) {
                r11 = r6;
            } else {
                r11 = 1;
            }
            i10 = this.G;
            if (i10 >= 0) {
                if (r11 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                GLES20.glUniform1f(i10, f9);
            }
            if (r11 != 0 && (i27 = this.F) >= 0) {
                GLES20.glUniformMatrix3fv(i27, 1, r6, this.Q0, 7);
            }
            i11 = this.H;
            if (i11 >= 0) {
                float[] fArr3 = this.R0;
                GLES20.glUniform4f(i11, fArr3[r6], fArr3[1], fArr3[2], fArr3[3]);
            }
            i12 = this.I;
            if (i12 >= 0) {
                float[] fArr4 = this.R0;
                GLES20.glUniform4f(i12, fArr4[i5], fArr4[i6], fArr4[6], fArr4[7]);
            }
            i13 = this.g1;
            if (i13 >= 0) {
                GLES20.glUniform2f(i13, f16, f17);
            }
            i14 = this.h1;
            if (i14 >= 0) {
                GLES20.glUniform2f(i14, fH, f);
            }
            i15 = this.i1;
            if (i15 >= 0) {
                if (this.K1[i]) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                GLES20.glUniform1f(i15, f8);
            }
            a(this.A1, this.B1, this.z1, this.y1);
            i16 = this.y0;
            if (i16 != 0) {
                i17 = this.j1;
                if (i17 >= 0) {
                    f6 = 0.0f;
                    GLES20.glUniform1f(i17, 0.0f);
                }
                if (this.w0 || !ss0.l()) {
                    i18 = this.n1;
                    if (i18 >= 0) {
                        f7 = 0.0f;
                        GLES20.glUniform1f(i18, 0.0f);
                    }
                    i19 = this.s1;
                    if (i19 >= 0) {
                        GLES20.glUniform1f(i19, f7);
                    }
                    if ((!this.w0 || this.x0) && ss0.j()) {
                        radians = Math.toRadians(ss0.r);
                        i20 = this.t1;
                        if (i20 >= 0) {
                            GLES20.glUniform1f(i20, 1.0f);
                        }
                        i21 = this.u1;
                        if (i21 >= 0) {
                            GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                        }
                    } else {
                        int i28 = this.t1;
                        if (i28 >= 0) {
                            GLES20.glUniform1f(i28, 0.0f);
                        }
                    }
                    if (this.w0 || !ss0.h()) {
                        i22 = this.v1;
                        if (i22 >= 0) {
                            GLES20.glUniform1f(i22, 0.0f);
                        }
                    } else {
                        int i29 = this.v1;
                        if (i29 >= 0) {
                            GLES20.glUniform1f(i29, 1.0f);
                        }
                        int i30 = this.w1;
                        if (i30 >= 0) {
                            GLES20.glUniform4f(i30, ss0.l, ss0.o, ss0.n, ss0.m);
                        }
                        int i31 = this.x1;
                        if (i31 >= 0) {
                            int i32 = this.v0 + 1;
                            this.v0 = i32;
                            GLES20.glUniform1f(i31, (i32 & 255) * 0.137f);
                        }
                    }
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
                    GLES20.glDrawArrays(i6, 0, i5);
                    GLES20.glDisableVertexAttribArray(0);
                }
                float fMax2 = Math.max(f6, Math.min(1.0f, ss0.i));
                float[] fArr5 = ss0.e[ss0.g(ss0.f)];
                int i33 = this.n1;
                if (i33 >= 0) {
                    GLES20.glUniform1f(i33, 1.0f);
                }
                int i34 = this.o1;
                if (i34 >= 0) {
                    GLES20.glUniform4f(i34, ss0.g * fMax2, ss0.h * fMax2, fMax2, fArr5[i5] * fMax2);
                }
                int i35 = this.p1;
                if (i35 >= 0) {
                    GLES20.glUniform4f(i35, (fArr5[3] * fMax2) + 1.0f, fArr5[7] * fMax2, fArr5[6] * fMax2, fArr5[i6] * fMax2);
                }
                int i36 = this.q1;
                if (i36 >= 0) {
                    GLES20.glUniform4f(i36, (fArr5[8] * fMax2) + 1.0f, (fArr5[9] * fMax2) + 1.0f, (fArr5[10] * fMax2) + 1.0f, fArr5[14] * fMax2);
                }
                int i37 = this.r1;
                if (i37 >= 0) {
                    GLES20.glUniform3f(i37, fArr5[11] * fMax2, fArr5[12] * fMax2, fArr5[13] * fMax2);
                }
                f7 = 0.0f;
                i19 = this.s1;
                if (i19 >= 0) {
                    GLES20.glUniform1f(i19, f7);
                }
                if (this.w0) {
                    radians = Math.toRadians(ss0.r);
                    i20 = this.t1;
                    if (i20 >= 0) {
                        GLES20.glUniform1f(i20, 1.0f);
                    }
                    i21 = this.u1;
                    if (i21 >= 0) {
                        GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                    }
                } else {
                    radians = Math.toRadians(ss0.r);
                    i20 = this.t1;
                    if (i20 >= 0) {
                        GLES20.glUniform1f(i20, 1.0f);
                    }
                    i21 = this.u1;
                    if (i21 >= 0) {
                        GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                    }
                }
                if (this.w0) {
                    i22 = this.v1;
                    if (i22 >= 0) {
                        GLES20.glUniform1f(i22, 0.0f);
                    }
                } else {
                    i22 = this.v1;
                    if (i22 >= 0) {
                        GLES20.glUniform1f(i22, 0.0f);
                    }
                }
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
                GLES20.glDrawArrays(i6, 0, i5);
                GLES20.glDisableVertexAttribArray(0);
            }
            fArr = ss0.a[ss0.e(i16)];
            i23 = this.j1;
            if (i23 >= 0) {
                GLES20.glUniform1f(i23, 1.0f);
            }
            i24 = this.k1;
            if (i24 >= 0) {
                GLES20.glUniform4f(i24, fArr[r6], fArr[1], fArr[2], fArr[3]);
            }
            i25 = this.l1;
            if (i25 >= 0) {
                GLES20.glUniform4f(i25, fArr[i5], fArr[i6], fArr[6], fArr[7]);
            }
            i26 = this.m1;
            if (i26 >= 0) {
                GLES20.glUniform3f(i26, fArr[8], fArr[9], fArr[10]);
            }
            f6 = 0.0f;
            if (this.w0) {
                i18 = this.n1;
                if (i18 >= 0) {
                    f7 = 0.0f;
                    GLES20.glUniform1f(i18, 0.0f);
                } else {
                    f7 = 0.0f;
                }
            } else {
                i18 = this.n1;
                if (i18 >= 0) {
                    f7 = 0.0f;
                    GLES20.glUniform1f(i18, 0.0f);
                } else {
                    f7 = 0.0f;
                }
            }
            i19 = this.s1;
            if (i19 >= 0) {
                GLES20.glUniform1f(i19, f7);
            }
            if (this.w0) {
                radians = Math.toRadians(ss0.r);
                i20 = this.t1;
                if (i20 >= 0) {
                    GLES20.glUniform1f(i20, 1.0f);
                }
                i21 = this.u1;
                if (i21 >= 0) {
                    GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                }
            } else {
                radians = Math.toRadians(ss0.r);
                i20 = this.t1;
                if (i20 >= 0) {
                    GLES20.glUniform1f(i20, 1.0f);
                }
                i21 = this.u1;
                if (i21 >= 0) {
                    GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                }
            }
            if (this.w0) {
                i22 = this.v1;
                if (i22 >= 0) {
                    GLES20.glUniform1f(i22, 0.0f);
                }
            } else {
                i22 = this.v1;
                if (i22 >= 0) {
                    GLES20.glUniform1f(i22, 0.0f);
                }
            }
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
            GLES20.glDrawArrays(i6, 0, i5);
            GLES20.glDisableVertexAttribArray(0);
        }
        z3 = false;
        i5 = 4;
        i6 = 5;
        f2 = 0.0f;
        f3 = 1.0f;
        f4 = 0.0f;
        f5 = 0.0f;
        r6 = z3;
        GLES20.glViewport(r6, r6, i2, i3);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.c1);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.D1[i]);
        i7 = this.d1;
        if (i7 >= 0) {
            GLES20.glUniform1i(i7, r6);
        }
        i8 = this.e1;
        if (i8 >= 0) {
            GLES20.glUniform1i(i8, i4);
        }
        i9 = this.f1;
        if (i9 >= 0) {
            GLES20.glUniform4f(i9, f5, f2, f3, f4);
        }
        if (z) {
            r11 = r6;
        } else {
            r11 = r6;
        }
        i10 = this.G;
        if (i10 >= 0) {
            if (r11 != 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.0f;
            }
            GLES20.glUniform1f(i10, f9);
        }
        if (r11 != 0) {
            GLES20.glUniformMatrix3fv(i27, 1, r6, this.Q0, 7);
        }
        i11 = this.H;
        if (i11 >= 0) {
            float[] fArr6 = this.R0;
            GLES20.glUniform4f(i11, fArr6[r6], fArr6[1], fArr6[2], fArr6[3]);
        }
        i12 = this.I;
        if (i12 >= 0) {
            float[] fArr7 = this.R0;
            GLES20.glUniform4f(i12, fArr7[i5], fArr7[i6], fArr7[6], fArr7[7]);
        }
        i13 = this.g1;
        if (i13 >= 0) {
            GLES20.glUniform2f(i13, f16, f17);
        }
        i14 = this.h1;
        if (i14 >= 0) {
            GLES20.glUniform2f(i14, fH, f);
        }
        i15 = this.i1;
        if (i15 >= 0) {
            if (this.K1[i]) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            GLES20.glUniform1f(i15, f8);
        }
        a(this.A1, this.B1, this.z1, this.y1);
        i16 = this.y0;
        if (i16 != 0) {
            i17 = this.j1;
            if (i17 >= 0) {
                f6 = 0.0f;
                GLES20.glUniform1f(i17, 0.0f);
            }
            if (this.w0) {
                i18 = this.n1;
                if (i18 >= 0) {
                    f7 = 0.0f;
                    GLES20.glUniform1f(i18, 0.0f);
                } else {
                    f7 = 0.0f;
                }
            } else {
                i18 = this.n1;
                if (i18 >= 0) {
                    f7 = 0.0f;
                    GLES20.glUniform1f(i18, 0.0f);
                } else {
                    f7 = 0.0f;
                }
            }
            i19 = this.s1;
            if (i19 >= 0) {
                GLES20.glUniform1f(i19, f7);
            }
            if (this.w0) {
                radians = Math.toRadians(ss0.r);
                i20 = this.t1;
                if (i20 >= 0) {
                    GLES20.glUniform1f(i20, 1.0f);
                }
                i21 = this.u1;
                if (i21 >= 0) {
                    GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                }
            } else {
                radians = Math.toRadians(ss0.r);
                i20 = this.t1;
                if (i20 >= 0) {
                    GLES20.glUniform1f(i20, 1.0f);
                }
                i21 = this.u1;
                if (i21 >= 0) {
                    GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
                }
            }
            if (this.w0) {
                i22 = this.v1;
                if (i22 >= 0) {
                    GLES20.glUniform1f(i22, 0.0f);
                }
            } else {
                i22 = this.v1;
                if (i22 >= 0) {
                    GLES20.glUniform1f(i22, 0.0f);
                }
            }
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
            GLES20.glDrawArrays(i6, 0, i5);
            GLES20.glDisableVertexAttribArray(0);
        }
        fArr = ss0.a[ss0.e(i16)];
        i23 = this.j1;
        if (i23 >= 0) {
            GLES20.glUniform1f(i23, 1.0f);
        }
        i24 = this.k1;
        if (i24 >= 0) {
            GLES20.glUniform4f(i24, fArr[r6], fArr[1], fArr[2], fArr[3]);
        }
        i25 = this.l1;
        if (i25 >= 0) {
            GLES20.glUniform4f(i25, fArr[i5], fArr[i6], fArr[6], fArr[7]);
        }
        i26 = this.m1;
        if (i26 >= 0) {
            GLES20.glUniform3f(i26, fArr[8], fArr[9], fArr[10]);
        }
        f6 = 0.0f;
        if (this.w0) {
            i18 = this.n1;
            if (i18 >= 0) {
                f7 = 0.0f;
                GLES20.glUniform1f(i18, 0.0f);
            } else {
                f7 = 0.0f;
            }
        } else {
            i18 = this.n1;
            if (i18 >= 0) {
                f7 = 0.0f;
                GLES20.glUniform1f(i18, 0.0f);
            } else {
                f7 = 0.0f;
            }
        }
        i19 = this.s1;
        if (i19 >= 0) {
            GLES20.glUniform1f(i19, f7);
        }
        if (this.w0) {
            radians = Math.toRadians(ss0.r);
            i20 = this.t1;
            if (i20 >= 0) {
                GLES20.glUniform1f(i20, 1.0f);
            }
            i21 = this.u1;
            if (i21 >= 0) {
                GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
            }
        } else {
            radians = Math.toRadians(ss0.r);
            i20 = this.t1;
            if (i20 >= 0) {
                GLES20.glUniform1f(i20, 1.0f);
            }
            i21 = this.u1;
            if (i21 >= 0) {
                GLES20.glUniform4f(i21, ss0.p, Math.max(0.15f, ss0.q + 1.0f), (float) Math.cos(radians), (float) Math.sin(radians));
            }
        }
        if (this.w0) {
            i22 = this.v1;
            if (i22 >= 0) {
                GLES20.glUniform1f(i22, 0.0f);
            }
        } else {
            i22 = this.v1;
            if (i22 >= 0) {
                GLES20.glUniform1f(i22, 0.0f);
            }
        }
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
        GLES20.glDrawArrays(i6, 0, i5);
        GLES20.glDisableVertexAttribArray(0);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x057b */
    /* JADX WARN: Code duplicated, block: B:111:0x0281  */
    /* JADX WARN: Code duplicated, block: B:203:0x052f A[PHI: r1 r7
  0x052f: PHI (r1v35 float) = (r1v32 float), (r1v32 float), (r1v38 float) binds: [B:192:0x04c1, B:194:0x04cc, B:196:0x04dd] A[DONT_GENERATE, DONT_INLINE]
  0x052f: PHI (r7v56 float) = (r7v54 float), (r7v54 float), (r7v59 float) binds: [B:192:0x04c1, B:194:0x04cc, B:196:0x04dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:217:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:225:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:228:0x05eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:230:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:237:0x0603  */
    /* JADX WARN: Code duplicated, block: B:240:0x0609  */
    /* JADX WARN: Code duplicated, block: B:243:0x061b  */
    /* JADX WARN: Code duplicated, block: B:246:0x063b  */
    /* JADX WARN: Code duplicated, block: B:248:0x063f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0642  */
    /* JADX WARN: Code duplicated, block: B:253:0x0659  */
    /* JADX WARN: Code duplicated, block: B:254:0x0693  */
    /* JADX WARN: Code duplicated, block: B:268:0x0715  */
    /* JADX WARN: Code duplicated, block: B:271:0x071f  */
    /* JADX WARN: Code duplicated, block: B:286:0x076e  */
    /* JADX WARN: Code duplicated, block: B:295:0x078f  */
    /* JADX WARN: Code duplicated, block: B:298:0x0796  */
    /* JADX WARN: Code duplicated, block: B:307:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(long r48, int r50, int r51, int r52, boolean r53, boolean r54, boolean r55, boolean r56) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv0.m(long, int, int, int, boolean, boolean, boolean, boolean):void");
    }

    public final void n() {
        if (this.E2) {
            return;
        }
        this.v3 = this.e;
        this.w3 = this.f;
        float fMax = Math.max(this.V0 ? 4.5f : 3.75f, Math.min(this.e, this.f) / (this.V0 ? 260.0f : 320.0f));
        this.x3 = Math.max(64, Math.round(this.e / fMax));
        this.y3 = Math.max(64, Math.round(this.f / fMax));
        int i = this.e;
        int i2 = this.f;
        if (i <= i2) {
            this.z3 = 128;
            this.A3 = Math.max(16, Math.round((i2 * 128.0f) / i));
        } else {
            this.A3 = 128;
            this.z3 = Math.max(16, Math.round((i * 128.0f) / i2));
        }
        this.I2 = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "precision mediump float;\nvarying vec2 vUv;\nuniform sampler2D sSrc;\nuniform vec2 uStep;\nvoid main() {\n  vec3 c = texture2D(sSrc, vUv + vec2(-1.0, -1.0) * uStep).rgb;\n  c += texture2D(sSrc, vUv + vec2( 1.0, -1.0) * uStep).rgb;\n  c += texture2D(sSrc, vUv + vec2(-1.0,  1.0) * uStep).rgb;\n  c += texture2D(sSrc, vUv + vec2( 1.0,  1.0) * uStep).rgb;\n  gl_FragColor = vec4(c * 0.25, 1.0);\n}\n");
        this.J2 = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform sampler2D sB;\nuniform sampler2D sD;\nuniform sampler2D sA;\nuniform vec2 uDSize;\nvoid main() {\n  vec3 g = texture2D(sB, vUv).rgb;\n  vec2 p = vUv * uDSize;\n  vec2 c0 = floor(p);\n  float acc = 0.0; float ws = 0.0;\n  for (int j = 0; j < 3; j++) {\n    for (int i = 0; i < 3; i++) {\n      vec2 q = c0 + vec2(float(i) - 1.0, float(j) - 1.0) + 0.5;\n      vec2 uq = clamp(q / uDSize, vec2(0.0), vec2(1.0));\n      vec2 tq = vec2(uq.x, 1.0 - uq.y);\n      vec3 ga = texture2D(sA, tq).rgb;\n      vec3 dg = g - ga;\n      vec2 dp = q - p;\n      float w = exp(-dot(dp, dp) * 0.45 - dot(dg, dg) * 145.0);\n      acc += texture2D(sD, tq).r * w;\n      ws += w;\n    }\n  }\n  float d = (ws > 1e-5) ? acc / ws : texture2D(sD, vec2(vUv.x, 1.0 - vUv.y)).r;\n  d = (d < 0.055) ? 0.0 : d;\n  gl_FragColor = vec4(d, d, d, 1.0);\n}\n");
        this.K2 = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform sampler2D sB;\nuniform sampler2D sM;\nuniform vec2 uInvB;\nuniform float uMaxCocB;\nuniform float uBoost;\nuniform float uStyle;\nuniform float uSwap;\nuniform float uTaps;\nfloat coc01(float d) { return clamp((d - 0.06) / 0.94, 0.0, 1.0); }\nvoid main() {\n  float d0 = texture2D(sM, vUv).r;\n  float r0 = coc01(d0) * uMaxCocB;\n  vec3 c0 = texture2D(sB, vUv).rgb;\n  if (r0 < 0.5) { gl_FragColor = vec4(c0, 1.0); return; }\n  float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))) * 6.2831853;\n  vec3 acc = vec3(0.0); float ws = 0.0;\n  vec2 pc = (vUv - 0.5) / uInvB;\n  float pl = max(length(pc), 1e-3);\n  float dn = clamp(pl / (0.5 * length(1.0 / uInvB)), 0.0, 1.0);\n  vec2 rd = pc / pl; vec2 tg = vec2(-rd.y, rd.x);\n  float taps = max(12.0, min(28.0, uTaps));\n  for (int k = 0; k < 28; k++) {\n    float fk = float(k);\n    if (fk >= taps) break;\n    float rr = sqrt((fk + 0.5) / taps);\n    float th = fk * 2.39996323 + jitter;\n    vec2 off = vec2(cos(th), sin(th)) * rr;\n    float sw8 = 1.0;\n    if (uStyle > 0.5) {\n      if (uStyle < 1.5 || uStyle > 3.5) {\n        float a = dot(off, rd); float b = dot(off, tg);\n        if (uStyle < 1.5) {\n          a *= 1.0 - 0.55 * dn;\n          b = b * (1.0 + 0.2 * dn) + 0.4 * dn * (a * a - 0.25);\n          sw8 = 0.55 + 0.9 * rr * rr;\n        } else {\n          a *= (1.0 - 0.62 * dn) * (1.0 - 0.45 * dn * abs(b));\n        }\n        off = a * rd + b * tg;\n      } else if (uStyle < 2.5) {\n        if (uSwap > 0.5) off = off.yx;\n        off.x *= 0.5;\n        if (uSwap > 0.5) off = off.yx;\n      } else {\n        float sec = 0.8975979;\n        float m = mod(th, sec) - sec * 0.5;\n        off *= 0.9009689 / cos(m);\n      }\n    }\n    vec2 uq = vUv + off * r0 * uInvB;\n    float rq = coc01(texture2D(sM, uq).r) * uMaxCocB;\n    float fgGuard = smoothstep(0.25, 0.90, rq);\n    float w = clamp(rq - rr * r0 + 0.75, 0.0, 1.0) * fgGuard;\n    vec3 c = texture2D(sB, uq).rgb;\n    float lum = dot(c, vec3(0.299, 0.587, 0.114));\n    float hl = clamp((lum - 0.667) * 4.0, 0.0, 1.0);\n    w *= (1.0 + uBoost * hl * hl) * sw8;\n    acc += c * w; ws += w;\n  }\n  gl_FragColor = vec4((ws > 1e-4) ? acc / ws : c0, 1.0);\n}\n");
        this.L2 = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform sampler2D sS;\nuniform sampler2D sC;\nuniform sampler2D sM;\nuniform sampler2D sB;\nuniform vec2 uInvB;\nuniform float uMaxCocB;\nuniform float uShowDepth;\nfloat coc01(float d) { return clamp((d - 0.06) / 0.94, 0.0, 1.0); }\nvec3 heat(float t) {\n  return clamp(vec3(1.5 - abs(4.0 * t - 3.0), 1.5 - abs(4.0 * t - 2.0), 1.5 - abs(4.0 * t - 1.0)), 0.0, 1.0);\n}\nvoid main() {\n  vec3 s = texture2D(sS, vUv).rgb;\n  vec2 dx = vec2(uInvB.x, 0.0);\n  vec2 dy = vec2(0.0, uInvB.y);\n  float dc = texture2D(sM, vUv).r;\n  float dl = texture2D(sM, vUv - dx).r;\n  float dr = texture2D(sM, vUv + dx).r;\n  float du = texture2D(sM, vUv - dy).r;\n  float dd = texture2D(sM, vUv + dy).r;\n  float dMax = max(dc, max(max(dl, dr), max(du, dd)));\n  float dMin = min(dc, min(min(dl, dr), min(du, dd)));\n  if (uShowDepth < 0.5) {\n    if (dMax < 0.05) { gl_FragColor = vec4(s, 1.0); return; }\n    if (dMin > 0.90 && coc01(dMin) * uMaxCocB > 2.45) { gl_FragColor = vec4(texture2D(sC, vUv).rgb, 1.0); return; }\n  }\n  vec3 bc = texture2D(sB, vUv).rgb;\n  vec3 bl = texture2D(sB, vUv - dx).rgb;\n  vec3 br = texture2D(sB, vUv + dx).rgb;\n  vec3 bu = texture2D(sB, vUv - dy).rgb;\n  vec3 bd = texture2D(sB, vUv + dy).rgb;\n  vec3 e0 = s - bc; float w0 = exp(-dot(e0, e0) * 160.0) + 1e-4;\n  vec3 e1 = s - bl; float w1 = exp(-dot(e1, e1) * 160.0) * 0.7;\n  vec3 e2 = s - br; float w2 = exp(-dot(e2, e2) * 160.0) * 0.7;\n  vec3 e3 = s - bu; float w3 = exp(-dot(e3, e3) * 160.0) * 0.7;\n  vec3 e4 = s - bd; float w4 = exp(-dot(e4, e4) * 160.0) * 0.7;\n  float d = (dc * w0 + dl * w1 + dr * w2 + du * w3 + dd * w4) / (w0 + w1 + w2 + w3 + w4);\n  float wb = smoothstep(0.45, 2.4, coc01(d) * uMaxCocB);\n  vec3 o = mix(s, texture2D(sC, vUv).rgb, wb);\n  if (uShowDepth > 0.5) { o = mix(o, heat(1.0 - d), 0.62); }\n  gl_FragColor = vec4(o, 1.0);\n}\n");
        this.M2 = GLES20.glGetUniformLocation(this.I2, "sSrc");
        this.N2 = GLES20.glGetUniformLocation(this.I2, "uStep");
        this.O2 = GLES20.glGetUniformLocation(this.I2, "uRot90");
        this.P2 = GLES20.glGetUniformLocation(this.J2, "sB");
        this.Q2 = GLES20.glGetUniformLocation(this.J2, "sD");
        this.R2 = GLES20.glGetUniformLocation(this.J2, "sA");
        this.S2 = GLES20.glGetUniformLocation(this.J2, "uDSize");
        this.T2 = GLES20.glGetUniformLocation(this.J2, "uRot90");
        this.U2 = GLES20.glGetUniformLocation(this.K2, "sB");
        this.V2 = GLES20.glGetUniformLocation(this.K2, "sM");
        this.W2 = GLES20.glGetUniformLocation(this.K2, "uInvB");
        this.X2 = GLES20.glGetUniformLocation(this.K2, "uMaxCocB");
        this.Y2 = GLES20.glGetUniformLocation(this.K2, "uBoost");
        this.Z2 = GLES20.glGetUniformLocation(this.K2, "uStyle");
        this.a3 = GLES20.glGetUniformLocation(this.K2, "uSwap");
        this.b3 = GLES20.glGetUniformLocation(this.K2, "uTaps");
        this.c3 = GLES20.glGetUniformLocation(this.K2, "uRot90");
        this.d3 = GLES20.glGetUniformLocation(this.L2, "sS");
        this.e3 = GLES20.glGetUniformLocation(this.L2, "sC");
        this.f3 = GLES20.glGetUniformLocation(this.L2, "sM");
        this.g3 = GLES20.glGetUniformLocation(this.L2, "sB");
        this.h3 = GLES20.glGetUniformLocation(this.L2, "uInvB");
        this.i3 = GLES20.glGetUniformLocation(this.L2, "uMaxCocB");
        this.j3 = GLES20.glGetUniformLocation(this.L2, "uShowDepth");
        this.k3 = GLES20.glGetUniformLocation(this.L2, "uRot90");
        GLES20.glGenFramebuffers(1, this.n3, 0);
        this.o3 = q(this.v3, this.w3);
        this.p3 = q(this.x3, this.y3);
        this.q3 = q(this.x3, this.y3);
        this.r3 = q(this.x3, this.y3);
        this.s3 = q(this.z3, this.A3);
        this.t3 = q(0, 0);
        this.u3 = q(0, 0);
        this.D3 = ByteBuffer.allocateDirect(this.z3 * this.A3 * 4).order(ByteOrder.nativeOrder());
        int i3 = this.z3 * this.A3;
        this.E3 = new byte[i3 * 4];
        this.I3 = new int[i3];
        GLES20.glBindFramebuffer(36160, this.n3[0]);
        int[] iArr = {this.o3, this.p3, this.q3, this.r3, this.s3};
        for (int i4 = 0; i4 < 5; i4++) {
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[i4], 0);
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                GLES20.glBindFramebuffer(36160, 0);
                throw new RuntimeException("bokeh FBO incomplete");
            }
        }
        GLES20.glBindFramebuffer(36160, 0);
        this.E2 = true;
    }

    public final void o(int i) {
        boolean z;
        if (this.W0 && this.L1 == i) {
            return;
        }
        i();
        if (i < 3) {
            return;
        }
        boolean z2 = true;
        try {
            int iD = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "#extension GL_OES_EGL_image_external : require\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform samplerExternalOES sTex;\nuniform mat4 uTexMatrix;\nvoid main() {\n  vec2 uv = (uTexMatrix * vec4(vUv, 0.0, 1.0)).xy;\n  gl_FragColor = vec4(texture2D(sTex, uv).rgb, 1.0);\n}\n");
            this.Y0 = iD;
            this.Z0 = GLES20.glGetUniformLocation(iD, "sTex");
            this.a1 = GLES20.glGetUniformLocation(this.Y0, "uTexMatrix");
            this.b1 = GLES20.glGetUniformLocation(this.Y0, "uRot90");
            int iD2 = d("attribute vec4 aPosition;\nvarying vec2 vNdc;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vNdc = n;\n}\n", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vNdc;\nuniform sampler2D sRing;\nuniform vec4 uEis2D;\nuniform mat3 uEisRot;\nuniform float uEis3D;\nuniform vec4 uRsLin;\nuniform vec4 uRsQuad;\nuniform vec2 uHalf;\nuniform vec2 uCropXY;\nuniform float uFlipX;\nuniform float uFOn;\nuniform vec4 uFA;\nuniform vec4 uFB;\nuniform vec3 uFM;\nvec3 photoFilterBase(vec3 c) {\n  if (uFOn < 0.5) return c;\n  if (uFM.x + uFM.y + uFM.z > 0.01) {\n    c = vec3(dot(c, uFM));\n  } else {\n    float l = dot(c, vec3(0.299, 0.587, 0.114));\n    c = mix(vec3(l), c, uFA.x);\n  }\n  c = clamp(c * uFB.yzw, 0.0001, 1.0);\n  c = pow(max(c, vec3(0.0001)), vec3(uFA.w));\n  c = (c - 0.5) * uFA.y + 0.5 + uFA.z;\n  c = uFB.x + c * (1.0 - uFB.x);\n  return clamp(c, 0.0, 1.0);\n}\nuniform float uPOn;\nuniform vec4 uPA;\nuniform vec4 uPB;\nuniform vec4 uPC;\nuniform vec3 uPS;\nuniform float uSplitOn;\nuniform vec4 uLA, uLB, uLC;\nuniform vec3 uLS;\nuniform vec4 uRA, uRB, uRC;\nuniform vec3 uRS;\nvec3 applyPaletteParams(vec3 c, vec4 pa, vec4 pb, vec4 pc, vec3 ps) {\n  if (pa.z < 0.001) return c;\n  float l = dot(c, vec3(0.299, 0.587, 0.114));\n  float rw = clamp((c.r - c.g - 0.02) * 6.25, 0.0, 1.0)\n      * clamp((c.r - c.b - 0.02) * 5.0, 0.0, 1.0)\n      * clamp((c.g - c.b + 0.14) * 5.5, 0.0, 1.0);\n  float hiM = clamp((l - 0.08) * 1.30, 0.0, 1.0);\n  float omt = 1.0 - l;\n  c *= mix(vec3(1.0), pc.xyz, hiM);\n  c *= (1.0 + ps * (omt * omt));\n  if (abs(pc.w) > 0.001) {\n    float sw = rw * pc.w;\n    c.r += 0.045 * sw;\n    c.b -= 0.032 * sw;\n  }\n  c = clamp(c, 0.0001, 1.0);\n  if (abs(pa.y) > 0.002 || abs(pb.z) > 0.002) {\n    float ch = max(c.r, max(c.g, c.b)) - min(c.r, min(c.g, c.b));\n    float colDelta = pa.y + pb.z * (1.0 - 0.55 * ch) * (1.0 - 0.45 * rw);\n    float satAmt = colDelta >= 0.0 ? (1.0 + colDelta * (1.0 - 0.40 * rw)) : max(0.0, 1.0 + pa.y);\n    float l2 = dot(c, vec3(0.299, 0.587, 0.114));\n    c = mix(vec3(l2), c, satAmt);\n  }\n  if (pb.y > 0.001) {\n    float pan = dot(c, vec3(0.32, 0.57, 0.11));\n    c = mix(c, vec3(pan), clamp(pb.y, 0.0, 1.0));\n  }\n  float gam = clamp(1.0 - 0.42 * pa.x - 0.24 * pa.w, 0.40, 2.15);\n  if (abs(gam - 1.0) > 0.003) {\n    c = pow(max(c, vec3(0.0001)), vec3(gam));\n  }\n  float con = clamp(pb.x - 0.34 * pa.x, 0.65, 1.85);\n  if (abs(con - 1.0) > 0.003) {\n    float sAmt = clamp((con - 1.0) * 0.65, -0.35, 0.85);\n    vec3 sc = c * c * (3.0 - 2.0 * c);\n    c += (sc - c) * sAmt;\n    c = (c - 0.5) * mix(con, 1.0, 0.45) + 0.5;\n  }\n  if (pb.w > 0.001) {\n    c = pb.w + c * (1.0 - pb.w);\n  }\n  return clamp(c, 0.0, 1.0);\n}\nvec3 photoPalette(vec3 c, float cardRegion) {\n  if (uSplitOn > 0.5) {\n    if (cardRegion < -0.5) return applyPaletteParams(c, uLA, uLB, uLC, uLS);\n    if (cardRegion > 0.5) return applyPaletteParams(c, uRA, uRB, uRC, uRS);\n  }\n  if (uPOn < 0.5) return c;\n  return applyPaletteParams(c, uPA, uPB, uPC, uPS);\n}\nuniform float uFxOn;\nuniform vec4 uFx;\nuniform float uFxSeed;\nvec3 filmFx(vec3 c, vec2 st, vec3 bloomGlow) {\n  if (uFxOn < 0.5) return c;\n  if (uFx.w > 0.001) {\n    vec3 gw = bloomGlow * vec3(1.0, 0.88, 0.76) * (uFx.w * 0.75);\n    c = 1.0 - (1.0 - c) * (1.0 - clamp(gw, 0.0, 0.85));\n  }\n  if (uFx.x > 0.001) {\n    float lb = dot(c, vec3(0.299, 0.587, 0.114));\n    float sc = smoothstep(0.0, 1.0, lb);\n    vec3 bl = mix(vec3(sc), c * (0.55 + 0.90 * sc), 0.38);\n    c = mix(c, clamp(bl, 0.0, 1.0), uFx.x);\n  }\n  if (uFx.y > 0.001) {\n    vec2 dv = (st - 0.5) * 1.414;\n    c *= 1.0 - uFx.y * 0.62 * smoothstep(0.32, 1.08, length(dv));\n  }\n  if (uFx.z > 0.001) {\n    float lg = dot(c, vec3(0.299, 0.587, 0.114));\n    float n = fract(sin(dot(st * 917.0 + uFxSeed, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;\n    c += n * (uFx.z * 0.13) * (0.35 + 0.65 * 4.0 * lg * (1.0 - lg));\n  }\n  return clamp(c, 0.0, 1.0);\n}\nuniform float uLchOn;\nuniform vec4 uLch;\nvec3 applyLch(vec3 c) {\n  if (uLchOn < 0.5) return c;\n  vec3 lin = pow(max(c, vec3(0.0001)), vec3(2.2));\n  float l = 0.4122214708 * lin.r + 0.5363325363 * lin.g + 0.0514459929 * lin.b;\n  float m = 0.2119034982 * lin.r + 0.6806995451 * lin.g + 0.1073969566 * lin.b;\n  float s = 0.0883024619 * lin.r + 0.2817188376 * lin.g + 0.6299787005 * lin.b;\n  float l_ = pow(max(l, 1e-6), 0.33333334);\n  float m_ = pow(max(m, 1e-6), 0.33333334);\n  float s_ = pow(max(s, 1e-6), 0.33333334);\n  float L = 0.2104542553 * l_ + 0.7936177850 * m_ - 0.0040720468 * s_;\n  float a = 1.9779984951 * l_ - 2.4285922050 * m_ + 0.4505937099 * s_;\n  float b = 0.0259040371 * l_ + 0.7827717662 * m_ - 0.8086757660 * s_;\n  L = clamp(L + uLch.x * 0.24 * (1.0 - 0.35 * abs(L - 0.5)), 0.0, 1.0);\n  float a2 = (a * uLch.z - b * uLch.w) * uLch.y;\n  float b2 = (a * uLch.w + b * uLch.z) * uLch.y;\n  float l2 = L + 0.3963377774 * a2 + 0.2158037573 * b2;\n  float m2 = L - 0.1055613458 * a2 - 0.0638541728 * b2;\n  float s2 = L - 0.0894841775 * a2 - 1.2914855480 * b2;\n  float l3 = l2 * l2 * l2;\n  float m3 = m2 * m2 * m2;\n  float s3 = s2 * s2 * s2;\n  vec3 outLin = vec3(\n    4.0767416621 * l3 - 3.3077115913 * m3 + 0.2309699292 * s3,\n   -1.2684380046 * l3 + 2.6097574011 * m3 - 0.3413193965 * s3,\n   -0.0041960863 * l3 - 0.7034186147 * m3 + 1.7076147010 * s3\n  );\n  return pow(clamp(outLin, 0.0, 1.0), vec3(0.45454545));\n}\nvec3 photoFilter(vec3 c) { return applyLch(photoPalette(photoFilterBase(c), 0.0)); }\nvec3 photoFilterSplit(vec3 c, float cardRegion) { return applyLch(photoPalette(photoFilterBase(c), cardRegion)); }\n#ifdef GL_FRAGMENT_PRECISION_HIGH\n#define LUTP highp\n#else\n#define LUTP mediump\n#endif\nuniform sampler2D sLut;\nuniform LUTP vec4 uLut;\nvec3 srgbToAppleLog(vec3 c) {\n  LUTP vec3 s = clamp(c, 0.0, 1.0);\n  LUTP vec3 linSrgb = mix(s / 12.92, pow((s + 0.055) / 1.055, vec3(2.4)), step(vec3(0.04045), s));\n  LUTP vec3 lin = max(vec3(\n    dot(linSrgb, vec3(0.627404, 0.329283, 0.043313)),\n    dot(linSrgb, vec3(0.069097, 0.919540, 0.011362)),\n    dot(linSrgb, vec3(0.016391, 0.088013, 0.895595))), vec3(0.0));\n  LUTP vec3 lo = 47.28711236 * (lin + 0.05641088) * (lin + 0.05641088);\n  LUTP vec3 hi = 0.08550479 * log2(max(lin, vec3(0.01)) + 0.00964052) + 0.69336945;\n  return clamp(mix(lo, hi, step(vec3(0.01), lin)), 0.0, 1.0);\n}\nvec3 applyLut(vec3 c) {\n  if (uLut.x < 0.5) return c;\n  LUTP float n = uLut.y;\n  LUTP vec3 cc = (uLut.w > 0.5) ? srgbToAppleLog(c) : clamp(c, 0.0, 1.0);\n  LUTP float bz = cc.b * (n - 1.0);\n  LUTP float z0 = floor(bz);\n  LUTP float z1 = min(z0 + 1.0, n - 1.0);\n  LUTP float t = bz - z0;\n  LUTP float inv = 1.0 / (n * n);\n  LUTP float rx = cc.r * (n - 1.0) + 0.5;\n  LUTP float gy = (cc.g * (n - 1.0) + 0.5) / n;\n  vec3 a = texture2D(sLut, vec2((z0 * n + rx) * inv, gy)).rgb;\n  vec3 b = texture2D(sLut, vec2((z1 * n + rx) * inv, gy)).rgb;\n  return mix(c, mix(a, b, t), uLut.z);\n}\nuniform LUTP float uLog;\nuniform LUTP float uLogProfile;\nvec3 fakeLog(vec3 c) {\n  if (uLog < 0.5) return c;\n  if (uLog <= 1.5) return srgbToAppleLog(c);\n  LUTP vec3 e = clamp(c, 0.0, 1.0);\n  LUTP vec3 loHlg = (e * e) / 3.0;\n  LUTP vec3 hiHlg = (exp((e - 0.55991073) / 0.17883277) + 0.28466892) / 12.0;\n  LUTP vec3 lin = mix(loHlg, hiHlg, step(vec3(0.5), e)) * 12.0;\n  if (uLogProfile > 0.5 && uLogProfile < 1.5) {\n    LUTP vec3 sg = max(vec3(\n      dot(lin, vec3(1.038144, -0.095453, 0.057309)),\n      dot(lin, vec3(0.047949,  0.793862, 0.158189)),\n      dot(lin, vec3(0.030132,  0.040886, 0.928982))), vec3(0.0));\n    LUTP vec3 sLo = (6774.248417 * sg + 95.0) / 1023.0;\n    LUTP vec3 sHi = (420.0 + log((max(sg, vec3(0.01125)) + 0.01) / 0.19) * 0.43429448 * 261.5) / 1023.0;\n    return clamp(mix(sLo, sHi, step(vec3(0.01125), sg)), 0.0, 1.0);\n  }\n  if (uLogProfile >= 1.5 && uLogProfile < 2.5) {\n    LUTP vec3 vg = max(vec3(\n      dot(lin, vec3(0.929855, 0.012366, 0.057779)),\n      dot(lin, vec3(0.026563, 0.872136, 0.101301)),\n      dot(lin, vec3(0.007960, 0.029203, 0.962837))), vec3(0.0));\n    LUTP vec3 vLo = 5.6 * vg + 0.125;\n    LUTP vec3 vHi = 0.241514 * log(max(vg, vec3(0.01)) + 0.00873) * 0.43429448 + 0.598206;\n    return clamp(mix(vLo, vHi, step(vec3(0.01), vg)), 0.0, 1.0);\n  }\n  if (uLogProfile >= 2.5) {\n    LUTP vec3 cy = max(lin / 0.9, vec3(0.0));\n    LUTP vec3 cLo = 1.9754798 * cy + 0.12512219;\n    LUTP vec3 cHi = 0.36726845 * log(14.98325 * max(cy, vec3(0.014)) + 1.0) * 0.43429448 + 0.12240537;\n    return clamp(mix(cLo, cHi, step(vec3(0.014), cy)), 0.0, 1.0);\n  }\n  LUTP vec3 lo = 47.28711236 * (lin + 0.05641088) * (lin + 0.05641088);\n  LUTP vec3 hi = 0.08550479 * log2(max(lin, vec3(0.01)) + 0.00964052) + 0.69336945;\n  return clamp(mix(lo, hi, step(vec3(0.01), lin)), 0.0, 1.0);\n}\nvoid main() {\n  vec2 pCam = vec2(vNdc.x * uHalf.x * uCropXY.x, -vNdc.y * uHalf.y * uCropXY.y);\n  vec2 pRot = vec2(pCam.x * uEis2D.z - pCam.y * uEis2D.w, pCam.x * uEis2D.w + pCam.y * uEis2D.z);\n  vec2 qCam = pRot + uEis2D.xy;\n  if (uEis3D > 0.5) { vec3 rr = uEisRot * vec3(pRot, 1.0); qCam = rr.xy / max(rr.z, 0.25); }\n  if (uRsLin.w > 0.5) {\n    float rsS = clamp(dot(qCam / max(uHalf, vec2(1e-4)), uRsQuad.zw), -1.0, 1.0);\n    float rsRoll = uRsLin.z * rsS;\n    qCam = vec2(qCam.x - qCam.y * rsRoll, qCam.y + qCam.x * rsRoll) + uRsLin.xy * rsS + uRsQuad.xy * (rsS * rsS);\n  }\n  vec2 st = clamp(vec2(qCam.x / (2.0 * uHalf.x) + 0.5, 0.5 - qCam.y / (2.0 * uHalf.y)), 0.0, 1.0);\n  if (uFlipX > 0.5) { st.x = 1.0 - st.x; }\n  vec3 c = texture2D(sRing, st).rgb;\n  vec3 bloomGlow = vec3(0.0);\n  if (uFxOn > 0.5 && uFx.w > 0.001) {\n    float br = 0.0045 + uFx.w * 0.0055;\n    vec3 s1 = texture2D(sRing, clamp(st + vec2(br, br), 0.0, 1.0)).rgb;\n    vec3 s2 = texture2D(sRing, clamp(st + vec2(-br, br), 0.0, 1.0)).rgb;\n    vec3 s3 = texture2D(sRing, clamp(st + vec2(br, -br), 0.0, 1.0)).rgb;\n    vec3 s4 = texture2D(sRing, clamp(st + vec2(-br, -br), 0.0, 1.0)).rgb;\n    vec3 avg = (c + s1 + s2 + s3 + s4) * 0.2;\n    float bl = dot(avg, vec3(0.299, 0.587, 0.114));\n    bloomGlow = max(avg * smoothstep(0.68, 1.0, bl), vec3(0.0));\n  }\n  gl_FragColor = vec4(filmFx(photoFilter(applyLut(fakeLog(c))), st, bloomGlow), 1.0);\n}\n");
            this.c1 = iD2;
            this.d1 = GLES20.glGetUniformLocation(iD2, "sRing");
            this.e1 = GLES20.glGetUniformLocation(this.c1, "uRot90");
            this.f1 = GLES20.glGetUniformLocation(this.c1, "uEis2D");
            this.F = GLES20.glGetUniformLocation(this.c1, "uEisRot");
            this.G = GLES20.glGetUniformLocation(this.c1, "uEis3D");
            this.H = GLES20.glGetUniformLocation(this.c1, "uRsLin");
            this.I = GLES20.glGetUniformLocation(this.c1, "uRsQuad");
            this.g1 = GLES20.glGetUniformLocation(this.c1, "uHalf");
            this.h1 = GLES20.glGetUniformLocation(this.c1, "uCropXY");
            this.i1 = GLES20.glGetUniformLocation(this.c1, "uFlipX");
            this.j1 = GLES20.glGetUniformLocation(this.c1, "uFOn");
            this.k1 = GLES20.glGetUniformLocation(this.c1, "uFA");
            this.l1 = GLES20.glGetUniformLocation(this.c1, "uFB");
            this.m1 = GLES20.glGetUniformLocation(this.c1, "uFM");
            this.n1 = GLES20.glGetUniformLocation(this.c1, "uPOn");
            this.o1 = GLES20.glGetUniformLocation(this.c1, "uPA");
            this.p1 = GLES20.glGetUniformLocation(this.c1, "uPB");
            this.q1 = GLES20.glGetUniformLocation(this.c1, "uPC");
            this.r1 = GLES20.glGetUniformLocation(this.c1, "uPS");
            this.s1 = GLES20.glGetUniformLocation(this.c1, "uSplitOn");
            this.v1 = GLES20.glGetUniformLocation(this.c1, "uFxOn");
            this.w1 = GLES20.glGetUniformLocation(this.c1, "uFx");
            this.x1 = GLES20.glGetUniformLocation(this.c1, "uFxSeed");
            this.t1 = GLES20.glGetUniformLocation(this.c1, "uLchOn");
            this.u1 = GLES20.glGetUniformLocation(this.c1, "uLch");
            this.y1 = GLES20.glGetUniformLocation(this.c1, "uLut");
            this.z1 = GLES20.glGetUniformLocation(this.c1, "sLut");
            this.A1 = GLES20.glGetUniformLocation(this.c1, "uLog");
            this.B1 = GLES20.glGetUniformLocation(this.c1, "uLogProfile");
            GLES20.glGenFramebuffers(1, this.C1, 0);
            int[] iArr = new int[i];
            this.D1 = iArr;
            GLES20.glGenTextures(i, iArr, 0);
            boolean z3 = this.h && !this.V0;
            int i2 = z3 ? 32857 : 6408;
            int i3 = z3 ? 33640 : 5121;
            while (GLES20.glGetError() != 0) {
            }
            GLES20.glBindFramebuffer(36160, this.C1[0]);
            int i4 = 0;
            while (i4 < i) {
                GLES20.glBindTexture(3553, this.D1[i4]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                try {
                    GLES20.glTexImage2D(3553, 0, i2, this.e, this.f, 0, 6408, i3, null);
                    int iGlGetError = GLES20.glGetError();
                    if (iGlGetError != 0 && z3) {
                        GLES20.glTexImage2D(3553, 0, 6408, this.e, this.f, 0, 6408, 5121, null);
                        i2 = 6408;
                        i3 = 5121;
                        iGlGetError = GLES20.glGetError();
                        z3 = false;
                    }
                    if (iGlGetError != 0) {
                        GLES20.glBindFramebuffer(36160, 0);
                        throw new RuntimeException("lookahead tex error 0x" + Integer.toHexString(iGlGetError));
                    }
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.D1[i4], 0);
                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                        GLES20.glBindFramebuffer(36160, 0);
                        throw new RuntimeException("lookahead FBO incomplete");
                    }
                    i4++;
                    z2 = true;
                } catch (RuntimeException unused) {
                    z = true;
                    this.X0 = z;
                    i();
                }
            }
            GLES20.glBindFramebuffer(36160, 0);
            this.E1 = new long[i];
            this.F1 = new long[i];
            this.G1 = new long[i];
            this.H1 = new long[i];
            this.I1 = new long[i];
            this.J1 = new float[i];
            this.K1 = new boolean[i];
            this.L1 = i;
            this.M1 = 0;
            this.N1 = 0;
            z = true;
            try {
                this.W0 = true;
            } catch (RuntimeException unused2) {
                this.X0 = z;
                i();
            }
        } catch (RuntimeException unused3) {
            z = z2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0144 A[PHI: r32 r33
  0x0144: PHI (r32v1 int) = (r32v0 int), (r32v5 int) binds: [B:115:0x015a, B:109:0x0141] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r33v1 long) = (r33v0 long), (r33v5 long) binds: [B:115:0x015a, B:109:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:159:0x0201 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0203 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0213  */
    /* JADX WARN: Code duplicated, block: B:163:0x0214 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0230 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0251 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0267 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:170:0x026f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0273 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:174:0x028c A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0296  */
    /* JADX WARN: Code duplicated, block: B:176:0x0299  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a5 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:180:0x02b1 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02b5 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:185:0x02c4 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:187:0x02c9 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:190:0x02d6 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:192:0x02db A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:195:0x02e4 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:196:0x02ef A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:198:0x02f3 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:207:0x033f A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0356 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0379 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0381  */
    /* JADX WARN: Code duplicated, block: B:218:0x038e A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:220:0x0395 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:224:0x03a0 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:225:0x03be A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:227:0x03ca A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:229:0x03ce A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:231:0x03d6 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:232:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:251:0x0434 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0451 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0456 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x0458 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:257:0x046b A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:272:0x04be A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:274:0x04c9 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:276:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:277:0x04da A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:280:0x04ea A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:283:0x0501 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0505 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:287:0x050b A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0510 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:293:0x051c A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0520 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0526 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0529 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0532 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:302:0x0546 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:308:0x056f  */
    /* JADX WARN: Code duplicated, block: B:309:0x0570 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:320:0x0595  */
    /* JADX WARN: Code duplicated, block: B:321:0x0596 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:328:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:329:0x05b8 A[Catch: Exception -> 0x0042, TryCatch #1 {Exception -> 0x0042, blocks: (B:6:0x000c, B:11:0x0017, B:14:0x0023, B:17:0x0036, B:24:0x004a, B:26:0x0056, B:30:0x005e, B:31:0x0061, B:33:0x0073, B:37:0x007e, B:39:0x0085, B:41:0x0089, B:43:0x008d, B:45:0x0091, B:47:0x0095, B:49:0x0099, B:52:0x009e, B:54:0x00ae, B:56:0x00c3, B:58:0x00c7, B:65:0x00de, B:67:0x00e4, B:69:0x00e8, B:71:0x00ec, B:73:0x00f0, B:75:0x00f4, B:77:0x00f8, B:89:0x010e, B:93:0x0115, B:95:0x0119, B:100:0x0122, B:108:0x0135, B:120:0x0163, B:123:0x016b, B:136:0x01b2, B:138:0x01b6, B:160:0x0203, B:164:0x021b, B:167:0x0251, B:169:0x0267, B:172:0x0273, B:174:0x028c, B:178:0x02a5, B:180:0x02b1, B:182:0x02b5, B:183:0x02be, B:185:0x02c4, B:188:0x02cc, B:190:0x02d6, B:193:0x02de, B:195:0x02e4, B:210:0x0368, B:212:0x0379, B:216:0x0385, B:237:0x0401, B:239:0x0405, B:244:0x041c, B:247:0x0426, B:249:0x0430, B:251:0x0434, B:252:0x043d, B:254:0x0451, B:258:0x047c, B:260:0x0486, B:264:0x0495, B:256:0x0458, B:257:0x046b, B:265:0x0499, B:268:0x04b0, B:270:0x04ba, B:272:0x04be, B:274:0x04c9, B:278:0x04e1, B:281:0x04fd, B:283:0x0501, B:291:0x0518, B:293:0x051c, B:301:0x0532, B:303:0x0555, B:302:0x0546, B:295:0x0520, B:297:0x0526, B:299:0x052b, B:298:0x0529, B:285:0x0505, B:287:0x050b, B:290:0x0513, B:289:0x0510, B:277:0x04da, B:280:0x04ea, B:306:0x0569, B:311:0x0574, B:313:0x057e, B:309:0x0570, B:314:0x0587, B:316:0x058b, B:318:0x058f, B:323:0x059a, B:325:0x05a4, B:321:0x0596, B:326:0x05a7, B:330:0x05c0, B:329:0x05b8, B:218:0x038e, B:220:0x0395, B:222:0x0399, B:224:0x03a0, B:225:0x03be, B:227:0x03ca, B:229:0x03ce, B:231:0x03d6, B:196:0x02ef, B:198:0x02f3, B:200:0x02f7, B:202:0x032e, B:204:0x0333, B:207:0x033f, B:208:0x0356, B:192:0x02db, B:187:0x02c9, B:163:0x0214, B:165:0x0230, B:142:0x01cc, B:146:0x01d5, B:148:0x01db, B:150:0x01e8, B:152:0x01ec, B:128:0x017e, B:130:0x018a, B:132:0x0197, B:114:0x014c, B:80:0x00fd, B:83:0x0102, B:85:0x0106, B:87:0x010a, B:61:0x00d3, B:63:0x00d7, B:20:0x003f, B:23:0x0045, B:331:0x05c3, B:333:0x05cd, B:335:0x05d1, B:337:0x05d7, B:9:0x0013), top: B:352:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0114  */
    /* JADX WARN: Instruction removed from duplicated block: B:224:0x03a0, please report this as an issue */
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) throws Throwable {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        long j;
        int i2;
        boolean z4;
        long j2;
        boolean z5;
        boolean z6;
        long j3;
        float f;
        long j4;
        int i3;
        long j5;
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2;
        long jNanoTime;
        long j6;
        EGLSurface eGLSurface3;
        EGLSurface eGLSurface4;
        EGLSurface eGLSurface5;
        EGLSurface eGLSurface6;
        long jA;
        int i4;
        int iV;
        int i5;
        int i6;
        int iV2;
        int i7;
        rv0 rv0Var;
        long jNanoTime2;
        int iV3;
        int iV4;
        float f2;
        int i8;
        boolean z7;
        long j7;
        long j8;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface7;
        int i9;
        int iV5;
        int i10;
        int iV6;
        long j9;
        long j10;
        boolean z8;
        int iEglGetError;
        ng0 ng0Var;
        long jA2;
        char c;
        long jMax;
        long j11;
        long j12;
        long j13;
        rv0 rv0Var2;
        long jNanoTime3;
        int i11;
        r61 r61Var;
        boolean z9;
        int iT;
        if (this.M3) {
            return;
        }
        long jNanoTime4 = System.nanoTime();
        try {
            EGLSurface eGLSurface8 = this.o;
            EGLSurface eGLSurface9 = EGL14.EGL_NO_SURFACE;
            if (eGLSurface8 == eGLSurface9) {
                eGLSurface8 = this.n;
            }
            if (eGLSurface8 != eGLSurface9 && EGL14.eglMakeCurrent(this.k, eGLSurface8, eGLSurface8, this.l)) {
                this.K0.updateTexImage();
                this.K0.getTransformMatrix(this.S0);
                int i12 = 0;
                while (true) {
                    if (i12 >= 16) {
                        Matrix.setIdentityM(this.S0, 0);
                        break;
                    } else if (this.S0[i12] != 0.0f) {
                        break;
                    } else {
                        i12++;
                    }
                }
                long timestamp = this.K0.getTimestamp();
                r61 r61Var2 = this.N0;
                if (r61Var2 != null && !r61Var2.e && timestamp > 0) {
                    r61Var2.r(timestamp, true);
                }
                long jMax2 = 1000000000 / ((long) Math.max(15, this.O3));
                boolean z10 = this.L3 && this.n != EGL14.EGL_NO_SURFACE;
                boolean zS = s(timestamp);
                if (zS || this.N0 == null || this.X0 || this.h2 || this.o2 || this.b4 || this.N || this.N0.m(this.O3, this.e, this.f, this.V0) < 3) {
                    if (this.N1 > 0) {
                        this.N1 = 0;
                        this.M1 = 0;
                    }
                    z = false;
                    i = -1;
                } else {
                    o(this.N0.m(this.O3, this.e, this.f, this.V0));
                    if (!this.W0 || this.L1 < 3) {
                        z9 = false;
                        iT = -1;
                    } else {
                        iT = t(timestamp, jNanoTime4);
                        z9 = true;
                    }
                    z = z9;
                    i = iT;
                }
                float f3 = this.P0;
                boolean z11 = this.M;
                if (zS || this.b4 || (r61Var = this.N0) == null || (!r61Var.V ? !(!r61Var.i2 && (!r61Var.L || (!r61Var.Z && r61Var.Y == 0))) : r61Var.Z || r61Var.Y != 0 || r61Var.i2)) {
                    z2 = false;
                } else if (this.o2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                r61 r61Var3 = this.N0;
                boolean z12 = r61Var3 != null && r61Var3.V;
                if (!z12) {
                    int i13 = this.e2 + 1;
                    this.e2 = i13;
                    z3 = i13 % 3 == 0;
                }
                if (z12) {
                    if (z) {
                        i2 = i;
                        j = timestamp;
                        if (this.X3 > ((long) (jMax2 * 0.9f))) {
                            z4 = false;
                        }
                    } else {
                        j = timestamp;
                        i2 = i;
                    }
                    z4 = true;
                } else {
                    j = timestamp;
                    i2 = i;
                    if (this.m3 <= ((long) (jMax2 * 0.65f))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z2 && z3 && z4) {
                    boolean z13 = z();
                    if (!z13 || z) {
                        j2 = j;
                        z6 = z13;
                        z5 = false;
                    } else {
                        j2 = j;
                        w(f3, j2, z11);
                        z6 = z13;
                        z5 = true;
                    }
                } else {
                    j2 = j;
                    if (z2 && z12) {
                        sg1 sg1Var = this.f2;
                        sg1Var.i = false;
                        sg1Var.j = 0L;
                    } else if (!z2) {
                        sg1 sg1Var2 = this.f2;
                        sg1Var2.i = false;
                        sg1Var2.j = 0L;
                        r61 r61Var4 = this.N0;
                        if (r61Var4 != null) {
                            r61Var4.q1 = false;
                            r61Var4.r1 = 0L;
                            r61Var4.w1 = 0.0f;
                            r61Var4.x1 = 0.0f;
                            r61Var4.y1 = 0.0f;
                            r61Var4.F1 = 0;
                            r61Var4.G1 = 0;
                            r61Var4.H1 = 0.0f;
                            r61Var4.I1 = 0.0f;
                            r61Var4.J1 = 0.0f;
                        }
                    }
                    z5 = false;
                    z6 = false;
                }
                if (z10) {
                    int i14 = this.S3;
                    if (z) {
                        long j14 = this.I1[i2];
                        long j15 = this.F1[i2];
                        if (j14 == this.S1) {
                            f2 = f3;
                            i8 = i14;
                        } else if (this.R1) {
                            f2 = f3;
                            i8 = i14;
                        } else {
                            i8 = i14;
                            if (i8 <= 1) {
                                int i15 = this.N1;
                                int i16 = this.L1;
                                if (i15 >= i16) {
                                    f2 = f3;
                                    if (j15 < this.P1 - 10000000 && (i11 = this.Q1) < i16) {
                                        this.Q1 = i11 + 1;
                                    }
                                    if (z7) {
                                        if (z) {
                                            rv0Var2 = this.J3;
                                            long j16 = this.E1[i2];
                                            jNanoTime3 = this.F1[i2];
                                            if (jNanoTime3 <= 0) {
                                                rv0Var2.getClass();
                                                jNanoTime3 = System.nanoTime();
                                            }
                                            long jA3 = rv0Var2.a(j16, jNanoTime3, jMax2);
                                            j4 = jMax2;
                                            jA2 = jA3;
                                            c = 1;
                                        } else {
                                            rv0 rv0Var3 = this.J3;
                                            rv0Var3.getClass();
                                            j4 = jMax2;
                                            jA2 = rv0Var3.a(j2, System.nanoTime(), j4);
                                            c = 1;
                                        }
                                        if (i8 > c) {
                                            jMax = 1000000000 / ((long) Math.max(24, this.T3));
                                            j11 = ((long) i8) * jMax;
                                            j12 = this.V3;
                                            if (j12 == Long.MIN_VALUE) {
                                                this.V3 = jA2;
                                                this.W3 = jA2;
                                                this.U3 = 0L;
                                                j7 = j2;
                                                j8 = jA2;
                                            } else {
                                                j7 = j2;
                                                long jMax3 = Math.max(0L, Math.min(j11, jA2 - j12));
                                                this.V3 = jA2;
                                                j13 = this.U3 + jMax3;
                                                this.U3 = j13;
                                                if (j13 >= j11) {
                                                    this.U3 = j13 - j11;
                                                    jA2 = this.W3 + jMax;
                                                    this.W3 = jA2;
                                                    j8 = jA2;
                                                } else {
                                                    j8 = jA2;
                                                    z7 = false;
                                                }
                                            }
                                        } else {
                                            j7 = j2;
                                            j8 = jA2;
                                        }
                                    } else {
                                        j7 = j2;
                                        j4 = jMax2;
                                        z11 = z11;
                                        jNanoTime4 = jNanoTime4;
                                        j8 = 0;
                                    }
                                    if (z7) {
                                        eGLDisplay = this.k;
                                        eGLSurface7 = this.n;
                                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface7, eGLSurface7, this.l)) {
                                            if (!this.S) {
                                                EGL14.eglSwapInterval(this.k, 0);
                                                this.S = true;
                                            }
                                            EGLSurface eGLSurface10 = this.n;
                                            if (this.g != 0) {
                                                i9 = this.f;
                                            } else {
                                                i9 = this.e;
                                            }
                                            iV5 = v(eGLSurface10, 12375, i9);
                                            EGLSurface eGLSurface11 = this.n;
                                            if (this.g != 0) {
                                                i10 = this.e;
                                            } else {
                                                i10 = this.f;
                                            }
                                            i3 = 12374;
                                            iV6 = v(eGLSurface11, 12374, i10);
                                            if (zS) {
                                                k(iV5, iV6, this.g);
                                                f = f2;
                                                j3 = j7;
                                            } else {
                                                if (this.N || this.N0 == null) {
                                                    f = f2;
                                                    j9 = j7;
                                                    if (z) {
                                                        j3 = j9;
                                                        l(i2, iV5, iV6, this.g, true, j4, true);
                                                    } else {
                                                        j3 = j9;
                                                        m(j3, iV5, iV6, this.g, false, true, false, true);
                                                    }
                                                } else {
                                                    long j17 = j7;
                                                    f = f2;
                                                    m(j17, iV5, iV6, this.g, false, false, true, true);
                                                    long jMax4 = Math.max(0L, Math.min(35000000L, this.P));
                                                    long jMax5 = Math.max(0L, Math.min(18000000L, this.Q / 2)) + j17;
                                                    j3 = j17;
                                                    j10 = (jMax4 > 0 ? jMax4 / 2 : 5500000L) + jMax5;
                                                    z8 = true;
                                                }
                                                EGLExt.eglPresentationTimeANDROID(this.k, this.n, j8);
                                                if (EGL14.eglSwapBuffers(this.k, this.n)) {
                                                    this.V = 0;
                                                    this.R1 = true;
                                                    if (this.O == Long.MIN_VALUE) {
                                                        this.O = j8;
                                                    }
                                                    if (z) {
                                                        this.S1 = this.I1[i2];
                                                    }
                                                    if (z8) {
                                                        this.N0.s(Math.max(0L, (j8 - this.O) / 1000), j10);
                                                    }
                                                } else {
                                                    iEglGetError = EGL14.eglGetError();
                                                    if (iEglGetError != 12301 || iEglGetError == 12302) {
                                                        this.L3 = false;
                                                        if (!this.Q3 && !this.M3) {
                                                            this.Q3 = true;
                                                            ng0Var = this.R3;
                                                            if (ng0Var != null) {
                                                                ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                                            }
                                                        }
                                                    } else {
                                                        int i17 = this.V + 1;
                                                        this.V = i17;
                                                        if (i17 >= 6) {
                                                            this.L3 = false;
                                                            if (!this.Q3) {
                                                                this.Q3 = true;
                                                                ng0Var = this.R3;
                                                                if (ng0Var != null) {
                                                                    ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z8 = false;
                                            j10 = 0;
                                            EGLExt.eglPresentationTimeANDROID(this.k, this.n, j8);
                                            if (EGL14.eglSwapBuffers(this.k, this.n)) {
                                                iEglGetError = EGL14.eglGetError();
                                                if (iEglGetError != 12301) {
                                                    this.L3 = false;
                                                    if (!this.Q3) {
                                                        this.Q3 = true;
                                                        ng0Var = this.R3;
                                                        if (ng0Var != null) {
                                                            ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                                        }
                                                    }
                                                } else {
                                                    this.L3 = false;
                                                    if (!this.Q3) {
                                                        this.Q3 = true;
                                                        ng0Var = this.R3;
                                                        if (ng0Var != null) {
                                                            ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.V = 0;
                                                this.R1 = true;
                                                if (this.O == Long.MIN_VALUE) {
                                                    this.O = j8;
                                                }
                                                if (z) {
                                                    this.S1 = this.I1[i2];
                                                }
                                                if (z8) {
                                                    this.N0.s(Math.max(0L, (j8 - this.O) / 1000), j10);
                                                }
                                            }
                                        } else {
                                            f = f2;
                                            j3 = j7;
                                            i3 = 12374;
                                        }
                                    } else {
                                        f = f2;
                                        j3 = j7;
                                        i3 = 12374;
                                    }
                                } else {
                                    f2 = f3;
                                }
                            } else {
                                f2 = f3;
                            }
                        }
                        z7 = false;
                        if (z7) {
                            if (z) {
                                rv0Var2 = this.J3;
                                long j18 = this.E1[i2];
                                jNanoTime3 = this.F1[i2];
                                if (jNanoTime3 <= 0) {
                                    rv0Var2.getClass();
                                    jNanoTime3 = System.nanoTime();
                                }
                                long jA4 = rv0Var2.a(j18, jNanoTime3, jMax2);
                                j4 = jMax2;
                                jA2 = jA4;
                                c = 1;
                            } else {
                                rv0 rv0Var4 = this.J3;
                                rv0Var4.getClass();
                                j4 = jMax2;
                                jA2 = rv0Var4.a(j2, System.nanoTime(), j4);
                                c = 1;
                            }
                            if (i8 > c) {
                                jMax = 1000000000 / ((long) Math.max(24, this.T3));
                                j11 = ((long) i8) * jMax;
                                j12 = this.V3;
                                if (j12 == Long.MIN_VALUE) {
                                    this.V3 = jA2;
                                    this.W3 = jA2;
                                    this.U3 = 0L;
                                    j7 = j2;
                                    j8 = jA2;
                                } else {
                                    j7 = j2;
                                    long jMax6 = Math.max(0L, Math.min(j11, jA2 - j12));
                                    this.V3 = jA2;
                                    j13 = this.U3 + jMax6;
                                    this.U3 = j13;
                                    if (j13 >= j11) {
                                        this.U3 = j13 - j11;
                                        jA2 = this.W3 + jMax;
                                        this.W3 = jA2;
                                        j8 = jA2;
                                    } else {
                                        j8 = jA2;
                                        z7 = false;
                                    }
                                }
                            } else {
                                j7 = j2;
                                j8 = jA2;
                            }
                        } else {
                            j7 = j2;
                            j4 = jMax2;
                            z11 = z11;
                            jNanoTime4 = jNanoTime4;
                            j8 = 0;
                        }
                        if (z7) {
                            eGLDisplay = this.k;
                            eGLSurface7 = this.n;
                            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface7, eGLSurface7, this.l)) {
                                if (!this.S) {
                                    EGL14.eglSwapInterval(this.k, 0);
                                    this.S = true;
                                }
                                EGLSurface eGLSurface12 = this.n;
                                if (this.g != 0) {
                                    i9 = this.f;
                                } else {
                                    i9 = this.e;
                                }
                                iV5 = v(eGLSurface12, 12375, i9);
                                EGLSurface eGLSurface13 = this.n;
                                if (this.g != 0) {
                                    i10 = this.e;
                                } else {
                                    i10 = this.f;
                                }
                                i3 = 12374;
                                iV6 = v(eGLSurface13, 12374, i10);
                                if (zS) {
                                    k(iV5, iV6, this.g);
                                    f = f2;
                                    j3 = j7;
                                } else {
                                    if (this.N) {
                                    }
                                    f = f2;
                                    j9 = j7;
                                    if (z) {
                                        j3 = j9;
                                        l(i2, iV5, iV6, this.g, true, j4, true);
                                    } else {
                                        j3 = j9;
                                        m(j3, iV5, iV6, this.g, false, true, false, true);
                                    }
                                }
                                z8 = false;
                                j10 = 0;
                                EGLExt.eglPresentationTimeANDROID(this.k, this.n, j8);
                                if (EGL14.eglSwapBuffers(this.k, this.n)) {
                                    iEglGetError = EGL14.eglGetError();
                                    if (iEglGetError != 12301) {
                                        this.L3 = false;
                                        if (!this.Q3) {
                                            this.Q3 = true;
                                            ng0Var = this.R3;
                                            if (ng0Var != null) {
                                                ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                            }
                                        }
                                    } else {
                                        this.L3 = false;
                                        if (!this.Q3) {
                                            this.Q3 = true;
                                            ng0Var = this.R3;
                                            if (ng0Var != null) {
                                                ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                            }
                                        }
                                    }
                                } else {
                                    this.V = 0;
                                    this.R1 = true;
                                    if (this.O == Long.MIN_VALUE) {
                                        this.O = j8;
                                    }
                                    if (z) {
                                        this.S1 = this.I1[i2];
                                    }
                                    if (z8) {
                                        this.N0.s(Math.max(0L, (j8 - this.O) / 1000), j10);
                                    }
                                }
                            } else {
                                f = f2;
                                j3 = j7;
                                i3 = 12374;
                            }
                        } else {
                            f = f2;
                            j3 = j7;
                            i3 = 12374;
                        }
                    } else {
                        f2 = f3;
                        i8 = i14;
                    }
                    z7 = true;
                    if (z7) {
                        if (z) {
                            rv0Var2 = this.J3;
                            long j19 = this.E1[i2];
                            jNanoTime3 = this.F1[i2];
                            if (jNanoTime3 <= 0) {
                                rv0Var2.getClass();
                                jNanoTime3 = System.nanoTime();
                            }
                            long jA5 = rv0Var2.a(j19, jNanoTime3, jMax2);
                            j4 = jMax2;
                            jA2 = jA5;
                            c = 1;
                        } else {
                            rv0 rv0Var5 = this.J3;
                            rv0Var5.getClass();
                            j4 = jMax2;
                            jA2 = rv0Var5.a(j2, System.nanoTime(), j4);
                            c = 1;
                        }
                        if (i8 > c) {
                            jMax = 1000000000 / ((long) Math.max(24, this.T3));
                            j11 = ((long) i8) * jMax;
                            j12 = this.V3;
                            if (j12 == Long.MIN_VALUE) {
                                this.V3 = jA2;
                                this.W3 = jA2;
                                this.U3 = 0L;
                                j7 = j2;
                                j8 = jA2;
                            } else {
                                j7 = j2;
                                long jMax7 = Math.max(0L, Math.min(j11, jA2 - j12));
                                this.V3 = jA2;
                                j13 = this.U3 + jMax7;
                                this.U3 = j13;
                                if (j13 >= j11) {
                                    this.U3 = j13 - j11;
                                    jA2 = this.W3 + jMax;
                                    this.W3 = jA2;
                                    j8 = jA2;
                                } else {
                                    j8 = jA2;
                                    z7 = false;
                                }
                            }
                        } else {
                            j7 = j2;
                            j8 = jA2;
                        }
                    } else {
                        j7 = j2;
                        j4 = jMax2;
                        z11 = z11;
                        jNanoTime4 = jNanoTime4;
                        j8 = 0;
                    }
                    if (z7) {
                        eGLDisplay = this.k;
                        eGLSurface7 = this.n;
                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface7, eGLSurface7, this.l)) {
                            if (!this.S) {
                                EGL14.eglSwapInterval(this.k, 0);
                                this.S = true;
                            }
                            EGLSurface eGLSurface14 = this.n;
                            if (this.g != 0) {
                                i9 = this.f;
                            } else {
                                i9 = this.e;
                            }
                            iV5 = v(eGLSurface14, 12375, i9);
                            EGLSurface eGLSurface15 = this.n;
                            if (this.g != 0) {
                                i10 = this.e;
                            } else {
                                i10 = this.f;
                            }
                            i3 = 12374;
                            iV6 = v(eGLSurface15, 12374, i10);
                            if (zS) {
                                k(iV5, iV6, this.g);
                                f = f2;
                                j3 = j7;
                            } else {
                                if (this.N) {
                                }
                                f = f2;
                                j9 = j7;
                                if (z) {
                                    j3 = j9;
                                    l(i2, iV5, iV6, this.g, true, j4, true);
                                } else {
                                    j3 = j9;
                                    m(j3, iV5, iV6, this.g, false, true, false, true);
                                }
                            }
                            z8 = false;
                            j10 = 0;
                            EGLExt.eglPresentationTimeANDROID(this.k, this.n, j8);
                            if (EGL14.eglSwapBuffers(this.k, this.n)) {
                                iEglGetError = EGL14.eglGetError();
                                if (iEglGetError != 12301) {
                                    this.L3 = false;
                                    if (!this.Q3) {
                                        this.Q3 = true;
                                        ng0Var = this.R3;
                                        if (ng0Var != null) {
                                            ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                        }
                                    }
                                } else {
                                    this.L3 = false;
                                    if (!this.Q3) {
                                        this.Q3 = true;
                                        ng0Var = this.R3;
                                        if (ng0Var != null) {
                                            ng0Var.a("encoder eglSwapBuffers failed (0x" + Integer.toHexString(iEglGetError) + ")");
                                        }
                                    }
                                }
                            } else {
                                this.V = 0;
                                this.R1 = true;
                                if (this.O == Long.MIN_VALUE) {
                                    this.O = j8;
                                }
                                if (z) {
                                    this.S1 = this.I1[i2];
                                }
                                if (z8) {
                                    this.N0.s(Math.max(0L, (j8 - this.O) / 1000), j10);
                                }
                            }
                        } else {
                            f = f2;
                            j3 = j7;
                            i3 = 12374;
                        }
                    } else {
                        f = f2;
                        j3 = j7;
                        i3 = 12374;
                    }
                } else {
                    j3 = j2;
                    f = f3;
                    j4 = jMax2;
                    z11 = z11;
                    i3 = 12374;
                    jNanoTime4 = jNanoTime4;
                }
                float f4 = zS ? 0.8f : 0.9f;
                if (z10 && !this.Y3) {
                    j5 = j4;
                    boolean z14 = Math.max(this.X3, this.m3) > ((long) (((float) j5) * f4));
                    this.Y3 = z14;
                    eGLSurface = this.o;
                    if (eGLSurface != EGL14.EGL_NO_SURFACE && !z14 && EGL14.eglMakeCurrent(this.k, eGLSurface, eGLSurface, this.l)) {
                        if (!this.T) {
                            EGL14.eglSwapInterval(this.k, 0);
                            this.T = true;
                        }
                        iV3 = v(this.o, 12375, this.e);
                        iV4 = v(this.o, i3, this.f);
                        if (zS) {
                            k(iV3, iV4, 0);
                        } else if (z) {
                            l(i2, iV3, iV4, 0, !this.b4, j5, false);
                        } else {
                            m(j3, iV3, iV4, 0, true, !this.b4, this.b4, false);
                        }
                        if (!EGL14.eglSwapBuffers(this.k, this.o) && EGL14.eglGetError() == 12301) {
                            try {
                                EGL14.eglDestroySurface(this.k, this.o);
                            } catch (Exception unused) {
                            }
                            this.o = EGL14.EGL_NO_SURFACE;
                        }
                    }
                    this.N3++;
                    this.R = SystemClock.uptimeMillis();
                    this.P3 = 0;
                    eGLSurface2 = this.p;
                    if (eGLSurface2 != EGL14.EGL_NO_SURFACE && !z10 && EGL14.eglMakeCurrent(this.k, eGLSurface2, eGLSurface2, this.l)) {
                        if (!this.U) {
                            EGL14.eglSwapInterval(this.k, 0);
                            this.U = true;
                        }
                        if (z) {
                            rv0Var = this.K3;
                            long j20 = this.E1[i2];
                            jNanoTime2 = this.F1[i2];
                            if (jNanoTime2 > 0) {
                                rv0Var.getClass();
                                jNanoTime2 = System.nanoTime();
                            }
                            jA = rv0Var.a(j20, jNanoTime2, 33333333L);
                        } else {
                            rv0 rv0Var6 = this.K3;
                            rv0Var6.getClass();
                            jA = rv0Var6.a(j3, System.nanoTime(), 33333333L);
                        }
                        long j21 = jA;
                        if (this.r > 0) {
                            iV = this.r;
                        } else {
                            EGLSurface eGLSurface16 = this.p;
                            if (this.q != 0) {
                                i4 = this.f;
                            } else {
                                i4 = this.e;
                            }
                            iV = v(eGLSurface16, 12375, i4);
                        }
                        i5 = iV;
                        if (this.s > 0) {
                            iV2 = this.s;
                        } else {
                            EGLSurface eGLSurface17 = this.p;
                            if (this.q != 0) {
                                i6 = this.e;
                            } else {
                                i6 = this.f;
                            }
                            iV2 = v(eGLSurface17, i3, i6);
                        }
                        i7 = iV2;
                        if (z) {
                            l(i2, i5, i7, this.q, true, j5, true);
                        } else {
                            m(j3, i5, i7, this.q, false, true, false, true);
                        }
                        EGLExt.eglPresentationTimeANDROID(this.k, this.p, j21);
                        EGL14.eglSwapBuffers(this.k, this.p);
                    }
                    if (z6 && !z5) {
                        eGLSurface5 = this.o;
                        eGLSurface6 = EGL14.EGL_NO_SURFACE;
                        if (eGLSurface5 != eGLSurface6) {
                            eGLSurface5 = this.n;
                        }
                        if (eGLSurface5 != eGLSurface6 && EGL14.eglMakeCurrent(this.k, eGLSurface5, eGLSurface5, this.l)) {
                            w(f, j3, z11);
                        }
                    }
                    if (this.E2 && this.h2) {
                        eGLSurface3 = this.o;
                        eGLSurface4 = EGL14.EGL_NO_SURFACE;
                        if (eGLSurface3 != eGLSurface4) {
                            eGLSurface3 = this.n;
                        }
                        if (eGLSurface3 != eGLSurface4 && EGL14.eglMakeCurrent(this.k, eGLSurface3, eGLSurface3, this.l)) {
                            r(j5);
                        }
                    }
                    jNanoTime = System.nanoTime() - jNanoTime4;
                    this.X3 = jNanoTime;
                    j6 = this.m3;
                    if (j6 == 0) {
                        jNanoTime = ((j6 * 7) + jNanoTime) / 8;
                    }
                    this.m3 = jNanoTime;
                    return;
                }
                j5 = j4;
                this.Y3 = z14;
                eGLSurface = this.o;
                if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                    if (!this.T) {
                        EGL14.eglSwapInterval(this.k, 0);
                        this.T = true;
                    }
                    iV3 = v(this.o, 12375, this.e);
                    iV4 = v(this.o, i3, this.f);
                    if (zS) {
                        k(iV3, iV4, 0);
                    } else if (z) {
                        l(i2, iV3, iV4, 0, !this.b4, j5, false);
                    } else {
                        m(j3, iV3, iV4, 0, true, !this.b4, this.b4, false);
                    }
                    if (!EGL14.eglSwapBuffers(this.k, this.o)) {
                        EGL14.eglDestroySurface(this.k, this.o);
                        this.o = EGL14.EGL_NO_SURFACE;
                    }
                }
                this.N3++;
                this.R = SystemClock.uptimeMillis();
                this.P3 = 0;
                eGLSurface2 = this.p;
                if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                    if (!this.U) {
                        EGL14.eglSwapInterval(this.k, 0);
                        this.U = true;
                    }
                    if (z) {
                        rv0Var = this.K3;
                        long j22 = this.E1[i2];
                        jNanoTime2 = this.F1[i2];
                        if (jNanoTime2 > 0) {
                            rv0Var.getClass();
                            jNanoTime2 = System.nanoTime();
                        }
                        jA = rv0Var.a(j22, jNanoTime2, 33333333L);
                    } else {
                        rv0 rv0Var7 = this.K3;
                        rv0Var7.getClass();
                        jA = rv0Var7.a(j3, System.nanoTime(), 33333333L);
                    }
                    long j23 = jA;
                    if (this.r > 0) {
                        iV = this.r;
                    } else {
                        EGLSurface eGLSurface18 = this.p;
                        if (this.q != 0) {
                            i4 = this.f;
                        } else {
                            i4 = this.e;
                        }
                        iV = v(eGLSurface18, 12375, i4);
                    }
                    i5 = iV;
                    if (this.s > 0) {
                        iV2 = this.s;
                    } else {
                        EGLSurface eGLSurface19 = this.p;
                        if (this.q != 0) {
                            i6 = this.e;
                        } else {
                            i6 = this.f;
                        }
                        iV2 = v(eGLSurface19, i3, i6);
                    }
                    i7 = iV2;
                    if (z) {
                        l(i2, i5, i7, this.q, true, j5, true);
                    } else {
                        m(j3, i5, i7, this.q, false, true, false, true);
                    }
                    EGLExt.eglPresentationTimeANDROID(this.k, this.p, j23);
                    EGL14.eglSwapBuffers(this.k, this.p);
                }
                if (z6) {
                    eGLSurface5 = this.o;
                    eGLSurface6 = EGL14.EGL_NO_SURFACE;
                    if (eGLSurface5 != eGLSurface6) {
                        eGLSurface5 = this.n;
                    }
                    if (eGLSurface5 != eGLSurface6) {
                        w(f, j3, z11);
                    }
                }
                if (this.E2) {
                    eGLSurface3 = this.o;
                    eGLSurface4 = EGL14.EGL_NO_SURFACE;
                    if (eGLSurface3 != eGLSurface4) {
                        eGLSurface3 = this.n;
                    }
                    if (eGLSurface3 != eGLSurface4) {
                        r(j5);
                    }
                }
                jNanoTime = System.nanoTime() - jNanoTime4;
                this.X3 = jNanoTime;
                j6 = this.m3;
                if (j6 == 0) {
                    jNanoTime = ((j6 * 7) + jNanoTime) / 8;
                }
                this.m3 = jNanoTime;
                return;
            }
            int i18 = this.P3 + 1;
            this.P3 = i18;
            if (i18 < 8 || this.Q3) {
                return;
            }
            this.Q3 = true;
            ng0 ng0Var2 = this.R3;
            if (ng0Var2 != null) {
                ng0Var2.a("eglMakeCurrent failed");
            }
        } catch (Exception e) {
            int i19 = this.P3 + 1;
            this.P3 = i19;
            if (i19 < 5 || this.Q3 || this.M3) {
                return;
            }
            this.Q3 = true;
            ng0 ng0Var3 = this.R3;
            if (ng0Var3 != null) {
                ng0Var3.a(String.valueOf(e.getMessage()));
            }
        }
    }

    public final void p() {
        EGLConfig eGLConfigE;
        EGLContext eGLContextEglCreateContext;
        EGLConfig eGLConfigE2;
        Surface surface;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.k = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            e4 = "no EGL display";
            throw new RuntimeException(e4);
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            e4 = "eglInitialize failed";
            throw new RuntimeException(e4);
        }
        if (this.h) {
            eGLConfigE = e(true);
            if (eGLConfigE == null) {
                eGLConfigE = e(false);
            }
            if (eGLConfigE == null) {
                e4 = "no 10-bit EGL config";
                throw new RuntimeException(e4);
            }
            EGLContext eGLContextEglCreateContext2 = EGL14.eglCreateContext(this.k, eGLConfigE, EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
            this.l = eGLContextEglCreateContext2;
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            if (eGLContextEglCreateContext2 == eGLContext) {
                this.l = EGL14.eglCreateContext(this.k, eGLConfigE, eGLContext, new int[]{12440, 2, 12344}, 0);
            }
            if (this.l != EGL14.EGL_NO_CONTEXT && (surface = this.a) != null) {
                this.n = EGL14.eglCreateWindowSurface(this.k, eGLConfigE, surface, new int[]{12344}, 0);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, f(true));
            Collections.addAll(arrayList, f(false));
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    eGLConfigE = null;
                    break;
                }
                EGLConfig eGLConfig = (EGLConfig) it.next();
                if (eGLConfig != null && (eGLContextEglCreateContext = EGL14.eglCreateContext(this.k, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0)) != EGL14.EGL_NO_CONTEXT) {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.EGL_NO_SURFACE;
                    Surface surface2 = this.a;
                    if (surface2 == null || (eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.k, eGLConfig, surface2, new int[]{12344}, 0)) != EGL14.EGL_NO_SURFACE) {
                        this.l = eGLContextEglCreateContext;
                        this.n = eGLSurfaceEglCreateWindowSurface;
                        eGLConfigE = eGLConfig;
                        break;
                    }
                    EGL14.eglDestroyContext(this.k, eGLContextEglCreateContext);
                }
            }
            if (eGLConfigE == null) {
                e4 = "no compatible EGL config/surface";
                throw new RuntimeException(e4);
            }
        }
        this.m = eGLConfigE;
        if (this.l == EGL14.EGL_NO_CONTEXT) {
            e4 = "no EGL context";
            throw new RuntimeException(e4);
        }
        if (this.a != null && this.n == EGL14.EGL_NO_SURFACE) {
            e4 = this.h ? "no 10-bit EGL encoder surface" : "no EGL encoder surface";
            throw new RuntimeException(e4);
        }
        Surface surface3 = this.b;
        if (surface3 != null) {
            EGLSurface eGLSurfaceEglCreateWindowSurface2 = EGL14.eglCreateWindowSurface(this.k, eGLConfigE, surface3, new int[]{12344}, 0);
            this.o = eGLSurfaceEglCreateWindowSurface2;
            if (eGLSurfaceEglCreateWindowSurface2 == EGL14.EGL_NO_SURFACE) {
                if (this.h) {
                    eGLConfigE2 = e(false);
                } else {
                    EGLConfig[] eGLConfigArrF = f(false);
                    eGLConfigE2 = eGLConfigArrF.length > 0 ? eGLConfigArrF[0] : null;
                }
                if (eGLConfigE2 != null) {
                    this.o = EGL14.eglCreateWindowSurface(this.k, eGLConfigE2, this.b, new int[]{12344}, 0);
                }
            }
            if (this.h && this.o == EGL14.EGL_NO_SURFACE) {
                e4 = "no 10-bit EGL preview surface";
                throw new RuntimeException(e4);
            }
            EGLSurface eGLSurface = this.o;
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                if (EGL14.eglMakeCurrent(this.k, eGLSurface, eGLSurface, this.l)) {
                    EGL14.eglSwapInterval(this.k, 0);
                    String strGlGetString = GLES20.glGetString(7937);
                    String strGlGetString2 = GLES20.glGetString(7938);
                    StringBuilder sb = new StringBuilder();
                    if (strGlGetString == null) {
                        strGlGetString = "?";
                    }
                    sb.append(strGlGetString);
                    sb.append(" | ");
                    if (strGlGetString2 == null) {
                        strGlGetString2 = "?";
                    }
                    sb.append(strGlGetString2);
                    d4 = sb.toString();
                } else {
                    try {
                        EGL14.eglDestroySurface(this.k, this.o);
                    } catch (Exception unused) {
                    }
                    this.o = EGL14.EGL_NO_SURFACE;
                }
            }
            if (this.h && this.o == EGL14.EGL_NO_SURFACE) {
                throw new RuntimeException("no 10-bit EGL preview surface");
            }
        }
        EGLSurface eGLSurface2 = this.o;
        EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
        if (eGLSurface2 == eGLSurface3) {
            eGLSurface2 = this.n;
        }
        if (eGLSurface2 == eGLSurface3) {
            throw new RuntimeException("no EGL surface");
        }
        if (!EGL14.eglMakeCurrent(this.k, eGLSurface2, eGLSurface2, this.l)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
        EGL14.eglSwapInterval(this.k, 0);
        int iG = g("attribute vec4 aPosition;\nvarying vec2 vNdc;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vNdc = n;\n}\n", 35633);
        int iG2 = g("#extension GL_OES_EGL_image_external : require\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vNdc;\nuniform samplerExternalOES sTex;\nuniform mat4 uTexMatrix;\nuniform vec4 uEis2D;\nuniform mat3 uEisRot;\nuniform float uEis3D;\nuniform vec4 uRsLin;\nuniform vec4 uRsQuad;\nuniform vec2 uHalf;\nuniform vec2 uCropXY;\nuniform float uFlipX;\nuniform vec4 uStyleCard;\nuniform vec4 uStylePrev;\nuniform float uFOn;\nuniform vec4 uFA;\nuniform vec4 uFB;\nuniform vec3 uFM;\nvec3 photoFilterBase(vec3 c) {\n  if (uFOn < 0.5) return c;\n  if (uFM.x + uFM.y + uFM.z > 0.01) {\n    c = vec3(dot(c, uFM));\n  } else {\n    float l = dot(c, vec3(0.299, 0.587, 0.114));\n    c = mix(vec3(l), c, uFA.x);\n  }\n  c = clamp(c * uFB.yzw, 0.0001, 1.0);\n  c = pow(max(c, vec3(0.0001)), vec3(uFA.w));\n  c = (c - 0.5) * uFA.y + 0.5 + uFA.z;\n  c = uFB.x + c * (1.0 - uFB.x);\n  return clamp(c, 0.0, 1.0);\n}\nuniform float uPOn;\nuniform vec4 uPA;\nuniform vec4 uPB;\nuniform vec4 uPC;\nuniform vec3 uPS;\nuniform float uSplitOn;\nuniform vec4 uLA, uLB, uLC;\nuniform vec3 uLS;\nuniform vec4 uRA, uRB, uRC;\nuniform vec3 uRS;\nvec3 applyPaletteParams(vec3 c, vec4 pa, vec4 pb, vec4 pc, vec3 ps) {\n  if (pa.z < 0.001) return c;\n  float l = dot(c, vec3(0.299, 0.587, 0.114));\n  float rw = clamp((c.r - c.g - 0.02) * 6.25, 0.0, 1.0)\n      * clamp((c.r - c.b - 0.02) * 5.0, 0.0, 1.0)\n      * clamp((c.g - c.b + 0.14) * 5.5, 0.0, 1.0);\n  float hiM = clamp((l - 0.08) * 1.30, 0.0, 1.0);\n  float omt = 1.0 - l;\n  c *= mix(vec3(1.0), pc.xyz, hiM);\n  c *= (1.0 + ps * (omt * omt));\n  if (abs(pc.w) > 0.001) {\n    float sw = rw * pc.w;\n    c.r += 0.045 * sw;\n    c.b -= 0.032 * sw;\n  }\n  c = clamp(c, 0.0001, 1.0);\n  if (abs(pa.y) > 0.002 || abs(pb.z) > 0.002) {\n    float ch = max(c.r, max(c.g, c.b)) - min(c.r, min(c.g, c.b));\n    float colDelta = pa.y + pb.z * (1.0 - 0.55 * ch) * (1.0 - 0.45 * rw);\n    float satAmt = colDelta >= 0.0 ? (1.0 + colDelta * (1.0 - 0.40 * rw)) : max(0.0, 1.0 + pa.y);\n    float l2 = dot(c, vec3(0.299, 0.587, 0.114));\n    c = mix(vec3(l2), c, satAmt);\n  }\n  if (pb.y > 0.001) {\n    float pan = dot(c, vec3(0.32, 0.57, 0.11));\n    c = mix(c, vec3(pan), clamp(pb.y, 0.0, 1.0));\n  }\n  float gam = clamp(1.0 - 0.42 * pa.x - 0.24 * pa.w, 0.40, 2.15);\n  if (abs(gam - 1.0) > 0.003) {\n    c = pow(max(c, vec3(0.0001)), vec3(gam));\n  }\n  float con = clamp(pb.x - 0.34 * pa.x, 0.65, 1.85);\n  if (abs(con - 1.0) > 0.003) {\n    float sAmt = clamp((con - 1.0) * 0.65, -0.35, 0.85);\n    vec3 sc = c * c * (3.0 - 2.0 * c);\n    c += (sc - c) * sAmt;\n    c = (c - 0.5) * mix(con, 1.0, 0.45) + 0.5;\n  }\n  if (pb.w > 0.001) {\n    c = pb.w + c * (1.0 - pb.w);\n  }\n  return clamp(c, 0.0, 1.0);\n}\nvec3 photoPalette(vec3 c, float cardRegion) {\n  if (uSplitOn > 0.5) {\n    if (cardRegion < -0.5) return applyPaletteParams(c, uLA, uLB, uLC, uLS);\n    if (cardRegion > 0.5) return applyPaletteParams(c, uRA, uRB, uRC, uRS);\n  }\n  if (uPOn < 0.5) return c;\n  return applyPaletteParams(c, uPA, uPB, uPC, uPS);\n}\nuniform float uFxOn;\nuniform vec4 uFx;\nuniform float uFxSeed;\nvec3 filmFx(vec3 c, vec2 st, vec3 bloomGlow) {\n  if (uFxOn < 0.5) return c;\n  if (uFx.w > 0.001) {\n    vec3 gw = bloomGlow * vec3(1.0, 0.88, 0.76) * (uFx.w * 0.75);\n    c = 1.0 - (1.0 - c) * (1.0 - clamp(gw, 0.0, 0.85));\n  }\n  if (uFx.x > 0.001) {\n    float lb = dot(c, vec3(0.299, 0.587, 0.114));\n    float sc = smoothstep(0.0, 1.0, lb);\n    vec3 bl = mix(vec3(sc), c * (0.55 + 0.90 * sc), 0.38);\n    c = mix(c, clamp(bl, 0.0, 1.0), uFx.x);\n  }\n  if (uFx.y > 0.001) {\n    vec2 dv = (st - 0.5) * 1.414;\n    c *= 1.0 - uFx.y * 0.62 * smoothstep(0.32, 1.08, length(dv));\n  }\n  if (uFx.z > 0.001) {\n    float lg = dot(c, vec3(0.299, 0.587, 0.114));\n    float n = fract(sin(dot(st * 917.0 + uFxSeed, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;\n    c += n * (uFx.z * 0.13) * (0.35 + 0.65 * 4.0 * lg * (1.0 - lg));\n  }\n  return clamp(c, 0.0, 1.0);\n}\nuniform float uLchOn;\nuniform vec4 uLch;\nvec3 applyLch(vec3 c) {\n  if (uLchOn < 0.5) return c;\n  vec3 lin = pow(max(c, vec3(0.0001)), vec3(2.2));\n  float l = 0.4122214708 * lin.r + 0.5363325363 * lin.g + 0.0514459929 * lin.b;\n  float m = 0.2119034982 * lin.r + 0.6806995451 * lin.g + 0.1073969566 * lin.b;\n  float s = 0.0883024619 * lin.r + 0.2817188376 * lin.g + 0.6299787005 * lin.b;\n  float l_ = pow(max(l, 1e-6), 0.33333334);\n  float m_ = pow(max(m, 1e-6), 0.33333334);\n  float s_ = pow(max(s, 1e-6), 0.33333334);\n  float L = 0.2104542553 * l_ + 0.7936177850 * m_ - 0.0040720468 * s_;\n  float a = 1.9779984951 * l_ - 2.4285922050 * m_ + 0.4505937099 * s_;\n  float b = 0.0259040371 * l_ + 0.7827717662 * m_ - 0.8086757660 * s_;\n  L = clamp(L + uLch.x * 0.24 * (1.0 - 0.35 * abs(L - 0.5)), 0.0, 1.0);\n  float a2 = (a * uLch.z - b * uLch.w) * uLch.y;\n  float b2 = (a * uLch.w + b * uLch.z) * uLch.y;\n  float l2 = L + 0.3963377774 * a2 + 0.2158037573 * b2;\n  float m2 = L - 0.1055613458 * a2 - 0.0638541728 * b2;\n  float s2 = L - 0.0894841775 * a2 - 1.2914855480 * b2;\n  float l3 = l2 * l2 * l2;\n  float m3 = m2 * m2 * m2;\n  float s3 = s2 * s2 * s2;\n  vec3 outLin = vec3(\n    4.0767416621 * l3 - 3.3077115913 * m3 + 0.2309699292 * s3,\n   -1.2684380046 * l3 + 2.6097574011 * m3 - 0.3413193965 * s3,\n   -0.0041960863 * l3 - 0.7034186147 * m3 + 1.7076147010 * s3\n  );\n  return pow(clamp(outLin, 0.0, 1.0), vec3(0.45454545));\n}\nvec3 photoFilter(vec3 c) { return applyLch(photoPalette(photoFilterBase(c), 0.0)); }\nvec3 photoFilterSplit(vec3 c, float cardRegion) { return applyLch(photoPalette(photoFilterBase(c), cardRegion)); }\n#ifdef GL_FRAGMENT_PRECISION_HIGH\n#define LUTP highp\n#else\n#define LUTP mediump\n#endif\nuniform sampler2D sLut;\nuniform LUTP vec4 uLut;\nvec3 srgbToAppleLog(vec3 c) {\n  LUTP vec3 s = clamp(c, 0.0, 1.0);\n  LUTP vec3 linSrgb = mix(s / 12.92, pow((s + 0.055) / 1.055, vec3(2.4)), step(vec3(0.04045), s));\n  LUTP vec3 lin = max(vec3(\n    dot(linSrgb, vec3(0.627404, 0.329283, 0.043313)),\n    dot(linSrgb, vec3(0.069097, 0.919540, 0.011362)),\n    dot(linSrgb, vec3(0.016391, 0.088013, 0.895595))), vec3(0.0));\n  LUTP vec3 lo = 47.28711236 * (lin + 0.05641088) * (lin + 0.05641088);\n  LUTP vec3 hi = 0.08550479 * log2(max(lin, vec3(0.01)) + 0.00964052) + 0.69336945;\n  return clamp(mix(lo, hi, step(vec3(0.01), lin)), 0.0, 1.0);\n}\nvec3 applyLut(vec3 c) {\n  if (uLut.x < 0.5) return c;\n  LUTP float n = uLut.y;\n  LUTP vec3 cc = (uLut.w > 0.5) ? srgbToAppleLog(c) : clamp(c, 0.0, 1.0);\n  LUTP float bz = cc.b * (n - 1.0);\n  LUTP float z0 = floor(bz);\n  LUTP float z1 = min(z0 + 1.0, n - 1.0);\n  LUTP float t = bz - z0;\n  LUTP float inv = 1.0 / (n * n);\n  LUTP float rx = cc.r * (n - 1.0) + 0.5;\n  LUTP float gy = (cc.g * (n - 1.0) + 0.5) / n;\n  vec3 a = texture2D(sLut, vec2((z0 * n + rx) * inv, gy)).rgb;\n  vec3 b = texture2D(sLut, vec2((z1 * n + rx) * inv, gy)).rgb;\n  return mix(c, mix(a, b, t), uLut.z);\n}\nuniform LUTP float uLog;\nuniform LUTP float uLogProfile;\nvec3 fakeLog(vec3 c) {\n  if (uLog < 0.5) return c;\n  if (uLog <= 1.5) return srgbToAppleLog(c);\n  LUTP vec3 e = clamp(c, 0.0, 1.0);\n  LUTP vec3 loHlg = (e * e) / 3.0;\n  LUTP vec3 hiHlg = (exp((e - 0.55991073) / 0.17883277) + 0.28466892) / 12.0;\n  LUTP vec3 lin = mix(loHlg, hiHlg, step(vec3(0.5), e)) * 12.0;\n  if (uLogProfile > 0.5 && uLogProfile < 1.5) {\n    LUTP vec3 sg = max(vec3(\n      dot(lin, vec3(1.038144, -0.095453, 0.057309)),\n      dot(lin, vec3(0.047949,  0.793862, 0.158189)),\n      dot(lin, vec3(0.030132,  0.040886, 0.928982))), vec3(0.0));\n    LUTP vec3 sLo = (6774.248417 * sg + 95.0) / 1023.0;\n    LUTP vec3 sHi = (420.0 + log((max(sg, vec3(0.01125)) + 0.01) / 0.19) * 0.43429448 * 261.5) / 1023.0;\n    return clamp(mix(sLo, sHi, step(vec3(0.01125), sg)), 0.0, 1.0);\n  }\n  if (uLogProfile >= 1.5 && uLogProfile < 2.5) {\n    LUTP vec3 vg = max(vec3(\n      dot(lin, vec3(0.929855, 0.012366, 0.057779)),\n      dot(lin, vec3(0.026563, 0.872136, 0.101301)),\n      dot(lin, vec3(0.007960, 0.029203, 0.962837))), vec3(0.0));\n    LUTP vec3 vLo = 5.6 * vg + 0.125;\n    LUTP vec3 vHi = 0.241514 * log(max(vg, vec3(0.01)) + 0.00873) * 0.43429448 + 0.598206;\n    return clamp(mix(vLo, vHi, step(vec3(0.01), vg)), 0.0, 1.0);\n  }\n  if (uLogProfile >= 2.5) {\n    LUTP vec3 cy = max(lin / 0.9, vec3(0.0));\n    LUTP vec3 cLo = 1.9754798 * cy + 0.12512219;\n    LUTP vec3 cHi = 0.36726845 * log(14.98325 * max(cy, vec3(0.014)) + 1.0) * 0.43429448 + 0.12240537;\n    return clamp(mix(cLo, cHi, step(vec3(0.014), cy)), 0.0, 1.0);\n  }\n  LUTP vec3 lo = 47.28711236 * (lin + 0.05641088) * (lin + 0.05641088);\n  LUTP vec3 hi = 0.08550479 * log2(max(lin, vec3(0.01)) + 0.00964052) + 0.69336945;\n  return clamp(mix(lo, hi, step(vec3(0.01), lin)), 0.0, 1.0);\n}\nvoid main() {\n  vec2 effNdc = vNdc;\n  float cardRegion = 0.0;\n  if (uSplitOn > 0.5) {\n    float cL = uStyleCard.x;\n    float cW = max(uStyleCard.y, 0.001);\n    float pitch = max(uStyleCard.z, cW);\n    float uCard = (vNdc.x - cL) / cW;\n    float uLeft = (vNdc.x - (cL - pitch)) / cW;\n    float uRight = (vNdc.x - (cL + pitch)) / cW;\n    float u = -1.0;\n    if (uCard >= 0.0 && uCard <= 1.0) {\n      u = uCard;\n      cardRegion = 0.0;\n    } else if (uLeft >= 0.0 && uLeft <= 1.0) {\n      u = uLeft;\n      cardRegion = -1.0;\n    } else if (uRight >= 0.0 && uRight <= 1.0) {\n      u = uRight;\n      cardRegion = 1.0;\n    }\n    float v = (uStylePrev.x - vNdc.y) / max(uStylePrev.x - uStylePrev.y, 0.001);\n    if (u < 0.0 || u > 1.0 || v < 0.0 || v > 1.0) {\n      gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0);\n      return;\n    }\n    float bufU = (u - 0.5) * uStylePrev.z + 0.5;\n    float bufV = (v - 0.5) * uStylePrev.w + 0.5;\n    if (bufU < 0.0 || bufU > 1.0 || bufV < 0.0 || bufV > 1.0) {\n      gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0);\n      return;\n    }\n    effNdc = vec2(bufU * 2.0 - 1.0, 1.0 - bufV * 2.0);\n  }\n  vec2 pCam = vec2(effNdc.x * uHalf.x * uCropXY.x, -effNdc.y * uHalf.y * uCropXY.y);\n  vec2 pRot = vec2(pCam.x * uEis2D.z - pCam.y * uEis2D.w, pCam.x * uEis2D.w + pCam.y * uEis2D.z);\n  vec2 qCam = pRot + uEis2D.xy;\n  if (uEis3D > 0.5) { vec3 rr = uEisRot * vec3(pRot, 1.0); qCam = rr.xy / max(rr.z, 0.25); }\n  if (uRsLin.w > 0.5) {\n    float rsS = clamp(dot(qCam / max(uHalf, vec2(1e-4)), uRsQuad.zw), -1.0, 1.0);\n    float rsRoll = uRsLin.z * rsS;\n    qCam = vec2(qCam.x - qCam.y * rsRoll, qCam.y + qCam.x * rsRoll) + uRsLin.xy * rsS + uRsQuad.xy * (rsS * rsS);\n  }\n  vec2 st = vec2(qCam.x / (2.0 * uHalf.x) + 0.5, 0.5 - qCam.y / (2.0 * uHalf.y));\n  st = clamp(st, 0.0, 1.0);\n  if (uFlipX > 0.5) { st.x = 1.0 - st.x; }\n  vec2 uv = (uTexMatrix * vec4(st, 0.0, 1.0)).xy;\n  vec3 c = texture2D(sTex, uv).rgb;\n  vec3 bloomGlow = vec3(0.0);\n  if (uFxOn > 0.5 && uFx.w > 0.001 && abs(cardRegion) < 0.5) {\n    float br = 0.0045 + uFx.w * 0.0055;\n    vec3 s1 = texture2D(sTex, (uTexMatrix * vec4(clamp(st + vec2(br, br), 0.0, 1.0), 0.0, 1.0)).xy).rgb;\n    vec3 s2 = texture2D(sTex, (uTexMatrix * vec4(clamp(st + vec2(-br, br), 0.0, 1.0), 0.0, 1.0)).xy).rgb;\n    vec3 s3 = texture2D(sTex, (uTexMatrix * vec4(clamp(st + vec2(br, -br), 0.0, 1.0), 0.0, 1.0)).xy).rgb;\n    vec3 s4 = texture2D(sTex, (uTexMatrix * vec4(clamp(st + vec2(-br, -br), 0.0, 1.0), 0.0, 1.0)).xy).rgb;\n    vec3 avg = (c + s1 + s2 + s3 + s4) * 0.2;\n    float bl = dot(avg, vec3(0.299, 0.587, 0.114));\n    bloomGlow = max(avg * smoothstep(0.68, 1.0, bl), vec3(0.0));\n  }\n  gl_FragColor = vec4(filmFx(photoFilterSplit(applyLut(fakeLog(c)), cardRegion), st, bloomGlow), 1.0);\n}\n", 35632);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iG);
        GLES20.glAttachShader(iGlCreateProgram, iG2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iG);
        GLES20.glDeleteShader(iG2);
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
        if (iArr2[0] == 0) {
            throw new RuntimeException("link: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        }
        this.v = iGlCreateProgram;
        this.w = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
        this.x = GLES20.glGetUniformLocation(this.v, "sTex");
        this.y = GLES20.glGetUniformLocation(this.v, "uRot90");
        this.z = GLES20.glGetUniformLocation(this.v, "uTexMatrix");
        this.A = GLES20.glGetUniformLocation(this.v, "uEis2D");
        this.B = GLES20.glGetUniformLocation(this.v, "uEisRot");
        this.C = GLES20.glGetUniformLocation(this.v, "uEis3D");
        this.D = GLES20.glGetUniformLocation(this.v, "uRsLin");
        this.E = GLES20.glGetUniformLocation(this.v, "uRsQuad");
        this.J = GLES20.glGetUniformLocation(this.v, "uHalf");
        this.K = GLES20.glGetUniformLocation(this.v, "uCropXY");
        this.L = GLES20.glGetUniformLocation(this.v, "uFlipX");
        this.W = GLES20.glGetUniformLocation(this.v, "uFOn");
        this.X = GLES20.glGetUniformLocation(this.v, "uFA");
        this.Y = GLES20.glGetUniformLocation(this.v, "uFB");
        this.Z = GLES20.glGetUniformLocation(this.v, "uFM");
        this.a0 = GLES20.glGetUniformLocation(this.v, "uPOn");
        this.b0 = GLES20.glGetUniformLocation(this.v, "uPA");
        this.c0 = GLES20.glGetUniformLocation(this.v, "uPB");
        this.d0 = GLES20.glGetUniformLocation(this.v, "uPC");
        this.e0 = GLES20.glGetUniformLocation(this.v, "uPS");
        this.h0 = GLES20.glGetUniformLocation(this.v, "uSplitOn");
        this.i0 = GLES20.glGetUniformLocation(this.v, "uStyleCard");
        this.j0 = GLES20.glGetUniformLocation(this.v, "uStylePrev");
        this.k0 = GLES20.glGetUniformLocation(this.v, "uLA");
        this.l0 = GLES20.glGetUniformLocation(this.v, "uLB");
        this.m0 = GLES20.glGetUniformLocation(this.v, "uLC");
        this.n0 = GLES20.glGetUniformLocation(this.v, "uLS");
        this.o0 = GLES20.glGetUniformLocation(this.v, "uRA");
        this.p0 = GLES20.glGetUniformLocation(this.v, "uRB");
        this.q0 = GLES20.glGetUniformLocation(this.v, "uRC");
        this.r0 = GLES20.glGetUniformLocation(this.v, "uRS");
        this.s0 = GLES20.glGetUniformLocation(this.v, "uFxOn");
        this.t0 = GLES20.glGetUniformLocation(this.v, "uFx");
        this.u0 = GLES20.glGetUniformLocation(this.v, "uFxSeed");
        this.f0 = GLES20.glGetUniformLocation(this.v, "uLchOn");
        this.g0 = GLES20.glGetUniformLocation(this.v, "uLch");
        this.z0 = GLES20.glGetUniformLocation(this.v, "uLut");
        this.A0 = GLES20.glGetUniformLocation(this.v, "sLut");
        this.B0 = GLES20.glGetUniformLocation(this.v, "uLog");
        this.C0 = GLES20.glGetUniformLocation(this.v, "uLogProfile");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.M0 = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(c4).position(0);
        int[] iArr3 = new int[2];
        GLES20.glGenTextures(2, iArr3, 0);
        this.t = iArr3[0];
        this.u = iArr3[1];
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.u);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        ByteBuffer byteBufferPut = ByteBuffer.allocateDirect(4).put(new byte[]{0, 0, 0, -1});
        byteBufferPut.position(0);
        GLES20.glTexImage2D(3553, 0, 6408, 1, 1, 0, 6408, 5121, byteBufferPut);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.t);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.t);
        this.K0 = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.c, this.d);
        this.K0.setOnFrameAvailableListener(this, this.j);
        this.L0 = new Surface(this.K0);
    }

    public final void r(long j) {
        int i;
        qv0 qv0Var = this.m2;
        if (qv0Var == null || !this.h2 || this.F2 || !this.E2 || qv0Var.p()) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jMax = this.n2;
        if (this.L3) {
            jMax = Math.max(jMax, this.m3 > ((long) (((float) j) * 0.72f)) ? 175L : 105L);
        }
        if (jUptimeMillis - this.H2 < jMax) {
            return;
        }
        try {
            try {
                GLES20.glBindFramebuffer(36160, this.n3[0]);
                L(this.s3);
                c(0, this.p3);
                GLES20.glUseProgram(this.I2);
                GLES20.glUniform1i(this.M2, 0);
                GLES20.glUniform2f(this.N2, 0.5f / Math.max(1.0f, this.x3), 0.5f / Math.max(1.0f, this.y3));
                u(this.I2, this.O2, 0, 0, this.z3, this.A3, 0);
                this.D3.clear();
                GLES20.glPixelStorei(3333, 1);
                GLES20.glReadPixels(0, 0, this.z3, this.A3, 6408, 5121, this.D3);
                GLES20.glBindFramebuffer(36160, 0);
                this.D3.position(0);
                int i2 = this.z3 * this.A3 * 4;
                byte[] bArr = this.E3;
                if (bArr == null || bArr.length < i2) {
                    this.E3 = new byte[i2];
                }
                this.D3.get(this.E3, 0, i2);
                byte[] bArr2 = this.E3;
                int[] iArr = this.I3;
                int i3 = this.z3 * 4;
                int i4 = 0;
                while (true) {
                    i = this.A3;
                    if (i4 >= i) {
                        break;
                    }
                    int i5 = ((i - 1) - i4) * this.z3;
                    int i6 = i4 * i3;
                    int i7 = 0;
                    while (i7 < this.z3) {
                        iArr[i5 + i7] = ((bArr2[i6] & 255) << 16) | (-16777216) | ((bArr2[i6 + 1] & 255) << 8) | (bArr2[i6 + 2] & 255);
                        i7++;
                        i6 += 4;
                    }
                    i4++;
                }
                if (qv0Var.m(this.z3, i, iArr)) {
                    this.H2 = jUptimeMillis;
                }
            } catch (RuntimeException unused) {
                GLES20.glBindFramebuffer(36160, 0);
            }
        } catch (Exception unused2) {
        }
    }

    public final boolean s(long j) throws Throwable {
        float f;
        if (this.F2) {
            return false;
        }
        boolean z = this.h2;
        if (!z && this.G2 <= 0.001f) {
            return false;
        }
        try {
            n();
            M();
            float f2 = (z && this.D2) ? 1.0f : 0.0f;
            float f3 = this.G2;
            float fA = z1.a(f2, f3, 0.22f, f3);
            this.G2 = fA;
            if (Math.abs(f2 - fA) < 0.01f) {
                this.G2 = f2;
            }
            GLES20.glBindFramebuffer(36160, this.n3[0]);
            L(this.o3);
            m(j, this.v3, this.w3, 0, false, true, false, false);
            L(this.p3);
            c(0, this.o3);
            GLES20.glUseProgram(this.I2);
            GLES20.glUniform1i(this.M2, 0);
            GLES20.glUniform2f(this.N2, 1.0f / (this.x3 * 4.0f), 1.0f / (this.y3 * 4.0f));
            u(this.I2, this.O2, 0, 0, this.x3, this.y3, 0);
            boolean z2 = this.G2 > 0.001f && this.D2;
            if (z2) {
                L(this.q3);
                c(0, this.p3);
                c(1, this.t3);
                c(2, this.u3);
                GLES20.glUseProgram(this.J2);
                GLES20.glUniform1i(this.P2, 0);
                GLES20.glUniform1i(this.Q2, 1);
                GLES20.glUniform1i(this.R2, 2);
                GLES20.glUniform2f(this.S2, this.B3, this.C3);
                u(this.J2, this.T2, 0, 0, this.x3, this.y3, 0);
                float f4 = this.i2 * this.y3 * this.G2;
                long jMax = 1000000000 / ((long) Math.max(15, this.O3));
                long j2 = this.m3;
                float f5 = j2 > 0 ? j2 / jMax : 0.5f;
                if (this.V0) {
                    f = 16.0f;
                } else if (f5 > 0.85f) {
                    f = 14.0f;
                } else if (f5 > 0.65f) {
                    f = 20.0f;
                } else {
                    f = this.L3 ? 22.0f : 26.0f;
                }
                float f6 = this.l3;
                this.l3 = z1.a(f, f6, 0.15f, f6);
                L(this.r3);
                c(0, this.p3);
                c(1, this.q3);
                GLES20.glUseProgram(this.K2);
                GLES20.glUniform1i(this.U2, 0);
                GLES20.glUniform1i(this.V2, 1);
                GLES20.glUniform2f(this.W2, 1.0f / this.x3, 1.0f / this.y3);
                GLES20.glUniform1f(this.X2, f4);
                GLES20.glUniform1f(this.Y2, this.j2);
                GLES20.glUniform1f(this.Z2, this.k2);
                GLES20.glUniform1f(this.a3, this.g != 0 ? 1.0f : 0.0f);
                int i = this.b3;
                if (i >= 0) {
                    GLES20.glUniform1f(i, Math.round(this.l3));
                }
                u(this.K2, this.c3, 0, 0, this.x3, this.y3, 0);
            }
            GLES20.glBindFramebuffer(36160, 0);
            return z2;
        } catch (RuntimeException unused) {
            this.F2 = true;
            try {
                GLES20.glBindFramebuffer(36160, 0);
            } catch (Exception unused2) {
            }
            return false;
        }
    }

    public final int t(long j, long j2) {
        int i = this.M1;
        GLES20.glBindFramebuffer(36160, this.C1[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.D1[i], 0);
        GLES20.glViewport(0, 0, this.e, this.f);
        GLES20.glUseProgram(this.Y0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.t);
        int i2 = this.Z0;
        if (i2 >= 0) {
            GLES20.glUniform1i(i2, 0);
        }
        int i3 = this.b1;
        if (i3 >= 0) {
            GLES20.glUniform1i(i3, 0);
        }
        int i4 = this.a1;
        if (i4 >= 0) {
            GLES20.glUniformMatrix4fv(i4, 1, false, this.S0, 0);
        }
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(0);
        GLES20.glBindFramebuffer(36160, 0);
        this.E1[i] = j;
        this.F1[i] = j2;
        this.G1[i] = Math.max(0L, Math.min(35000000L, this.P));
        this.H1[i] = Math.max(0L, Math.min(66000000L, this.Q));
        long[] jArr = this.I1;
        long j3 = this.O1 + 1;
        this.O1 = j3;
        jArr[i] = j3;
        this.J1[i] = this.P0;
        this.K1[i] = this.M;
        int i5 = this.L1;
        int i6 = (i + 1) % i5;
        this.M1 = i6;
        int i7 = this.N1;
        if (i7 < i5) {
            this.N1 = i7 + 1;
        }
        if (this.N1 >= i5) {
            return i6;
        }
        return 0;
    }

    public final void u(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        GLES20.glViewport(i3, i4, i5, i6);
        GLES20.glUseProgram(i);
        if (i2 >= 0) {
            GLES20.glUniform1i(i2, i7);
        }
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(0);
    }

    public final int v(EGLSurface eGLSurface, int i, int i2) {
        int i3;
        EGLDisplay eGLDisplay = this.k;
        int[] iArr = this.U0;
        return (!EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i, iArr, 0) || (i3 = iArr[0]) <= 0) ? i2 : i3;
    }

    public final void w(float f, long j, boolean z) {
        if (!this.T1 || this.d2 == null || this.N0 == null) {
            return;
        }
        try {
            try {
                GLES20.glBindFramebuffer(36160, this.Z1[0]);
                this.d2.position(0);
                GLES20.glReadPixels(0, 0, this.b2, this.c2, 6408, 5121, this.d2);
                GLES20.glBindFramebuffer(36160, 0);
                long jMax = Math.max(0L, Math.min(35000000L, this.P)) / 2;
                long jMax2 = j + Math.max(0L, Math.min(18000000L, this.Q / 2));
                if (jMax <= 0) {
                    jMax = 5500000;
                }
                long j2 = jMax + jMax2;
                float fMax = this.O0 * Math.max(0.3f, f);
                float fMax2 = this.e / (Math.max(1.0f, fMax) * 2.0f);
                float fMax3 = this.f / (Math.max(1.0f, fMax) * 2.0f);
                this.f2.b(this.d2, this.b2, this.c2, j2, fMax2, fMax3, f, z, this.g2);
                this.N0.l(j2, this.g2, fMax2, fMax3, h());
            } catch (Exception unused) {
            }
        } catch (Throwable unused2) {
            GLES20.glBindFramebuffer(36160, 0);
        }
    }

    public final void x() {
        r61 r61Var = this.N0;
        if (r61Var != null) {
            r61Var.h(this.O0 * this.P0, h(), this.e, this.f);
        }
    }

    public final void y() {
        if (this.M3) {
            return;
        }
        this.M3 = true;
        boolean zAwait = false;
        this.L3 = false;
        this.m2 = null;
        this.o2 = false;
        HandlerThread handlerThread = this.i;
        if (this.j == null || handlerThread == null) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.j.post(new pv0(this, countDownLatch, 1));
        try {
            zAwait = countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        handlerThread.quitSafely();
        if (zAwait) {
            return;
        }
        Log.w("SmoothCam", "RecorderPipe.release() timed out waiting for GL thread");
    }

    public final boolean z() {
        int i = this.f;
        int i2 = this.e;
        if (!this.U1) {
            boolean z = this.T1;
            int[] iArr = this.Z1;
            int[] iArr2 = this.a2;
            if (!z || iArr[0] == 0 || iArr2[0] == 0) {
                try {
                    int iMax = Math.max(1, Math.min(i2, i));
                    int iMin = (Math.min(114, Math.max(64, Math.round((Math.max(iMax, Math.max(i2, i)) / iMax) * 64))) + 1) & (-2);
                    this.b2 = i2 <= i ? 64 : iMin;
                    this.c2 = i2 <= i ? iMin : 64;
                    int iD = d("attribute vec4 aPosition;\nvarying vec2 vUv;\nuniform int uRot90;\nvoid main() {\n  gl_Position = aPosition;\n  vec2 n = aPosition.xy;\n  if (uRot90 == 1) { n = vec2(-aPosition.y, aPosition.x); }\n  else if (uRot90 == 3) { n = vec2(aPosition.y, -aPosition.x); }\n  vUv = n * 0.5 + 0.5;\n}\n", "#extension GL_OES_EGL_image_external : require\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform samplerExternalOES sTex;\nuniform mat4 uTexMatrix;\nvoid main() {\n  vec2 uv = (uTexMatrix * vec4(vUv, 0.0, 1.0)).xy;\n  gl_FragColor = vec4(texture2D(sTex, uv).rgb, 1.0);\n}\n");
                    this.V1 = iD;
                    this.W1 = GLES20.glGetUniformLocation(iD, "sTex");
                    this.X1 = GLES20.glGetUniformLocation(this.V1, "uTexMatrix");
                    this.Y1 = GLES20.glGetUniformLocation(this.V1, "uRot90");
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GLES20.glGenTextures(1, iArr2, 0);
                    while (GLES20.glGetError() != 0) {
                    }
                    GLES20.glBindTexture(3553, iArr2[0]);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexParameteri(3553, 10242, 33071);
                    GLES20.glTexParameteri(3553, 10243, 33071);
                    GLES20.glTexImage2D(3553, 0, 6408, this.b2, this.c2, 0, 6408, 5121, null);
                    GLES20.glBindFramebuffer(36160, iArr[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[0], 0);
                    int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                    GLES20.glBindFramebuffer(36160, 0);
                    if (iGlCheckFramebufferStatus != 36053 || GLES20.glGetError() != 0) {
                        throw new RuntimeException("visual FBO incomplete");
                    }
                    this.d2 = ByteBuffer.allocateDirect(this.b2 * this.c2 * 4).order(ByteOrder.nativeOrder());
                    this.T1 = true;
                } catch (Throwable unused) {
                    this.U1 = true;
                    j();
                }
            }
            try {
                try {
                    GLES20.glBindFramebuffer(36160, iArr[0]);
                    GLES20.glViewport(0, 0, this.b2, this.c2);
                    GLES20.glUseProgram(this.V1);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(36197, this.t);
                    int i3 = this.W1;
                    if (i3 >= 0) {
                        GLES20.glUniform1i(i3, 0);
                    }
                    int i4 = this.Y1;
                    if (i4 >= 0) {
                        GLES20.glUniform1i(i4, 0);
                    }
                    int i5 = this.X1;
                    if (i5 >= 0) {
                        GLES20.glUniformMatrix4fv(i5, 1, false, this.S0, 0);
                    }
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.M0);
                    GLES20.glDrawArrays(5, 0, 4);
                    GLES20.glDisableVertexAttribArray(0);
                    GLES20.glBindFramebuffer(36160, 0);
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            } catch (Throwable unused3) {
                GLES20.glBindFramebuffer(36160, 0);
                return false;
            }
        }
        return false;
    }

    public sv0(Surface surface, Surface surface2, int i, int i2, boolean z, int i3, r61 r61Var, float f, boolean z2) {
        this.k = EGL14.EGL_NO_DISPLAY;
        this.l = EGL14.EGL_NO_CONTEXT;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.n = eGLSurface;
        this.o = eGLSurface;
        this.p = eGLSurface;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.u = 0;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.M = false;
        this.N = false;
        this.O = Long.MIN_VALUE;
        this.P = 11000000L;
        this.Q = 8000000L;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = 0;
        this.f0 = -1;
        this.g0 = -1;
        this.v0 = 0;
        this.w0 = false;
        this.x0 = false;
        this.y0 = 0;
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = 0;
        this.H0 = false;
        this.I0 = 1.0f;
        this.P0 = 1.0f;
        this.Q0 = new float[16];
        this.R0 = new float[8];
        this.S0 = new float[16];
        this.T0 = new float[1];
        this.U0 = new int[1];
        this.V0 = false;
        this.W0 = false;
        this.X0 = false;
        this.Y0 = 0;
        this.Z0 = -1;
        this.a1 = -1;
        this.b1 = -1;
        this.c1 = 0;
        this.d1 = -1;
        this.e1 = -1;
        this.f1 = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.z1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.C1 = new int[1];
        this.L1 = 0;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = 0L;
        this.P1 = 0L;
        this.Q1 = 0;
        this.R1 = false;
        this.S1 = -1L;
        this.T1 = false;
        this.U1 = false;
        this.V1 = 0;
        this.W1 = -1;
        this.X1 = -1;
        this.Y1 = -1;
        this.Z1 = new int[1];
        this.a2 = new int[1];
        this.b2 = 0;
        this.c2 = 0;
        this.e2 = 0;
        this.f2 = new sg1();
        this.g2 = new rg1();
        this.h2 = false;
        this.i2 = 0.03f;
        this.j2 = 4.0f;
        this.k2 = 0;
        this.l2 = false;
        this.n2 = 115L;
        this.o2 = false;
        this.p2 = -1.0f;
        this.q2 = 2.0f;
        this.r2 = 2.0f;
        this.s2 = 1.0f;
        this.t2 = -1.0f;
        this.u2 = 1.0f;
        this.v2 = 1.0f;
        this.w2 = 0;
        this.x2 = 0;
        this.C2 = false;
        this.D2 = false;
        this.E2 = false;
        this.F2 = false;
        this.G2 = 0.0f;
        this.H2 = 0L;
        this.M2 = -1;
        this.N2 = -1;
        this.O2 = -1;
        this.P2 = -1;
        this.Q2 = -1;
        this.R2 = -1;
        this.S2 = -1;
        this.T2 = -1;
        this.U2 = -1;
        this.V2 = -1;
        this.W2 = -1;
        this.X2 = -1;
        this.Y2 = -1;
        this.Z2 = -1;
        this.a3 = -1;
        this.b3 = -1;
        this.c3 = -1;
        this.d3 = -1;
        this.e3 = -1;
        this.f3 = -1;
        this.g3 = -1;
        this.h3 = -1;
        this.i3 = -1;
        this.j3 = -1;
        this.k3 = -1;
        this.l3 = 24.0f;
        this.m3 = 0L;
        this.n3 = new int[1];
        this.J3 = new rv0();
        this.K3 = new rv0();
        this.L3 = false;
        this.M3 = false;
        this.N3 = 0;
        this.O3 = 30;
        this.P3 = 0;
        this.Q3 = false;
        this.S3 = 1;
        this.T3 = 30;
        this.U3 = 0L;
        this.V3 = Long.MIN_VALUE;
        this.W3 = Long.MIN_VALUE;
        this.X3 = 0L;
        this.Y3 = false;
        this.Z3 = new Object();
        this.a4 = new AtomicInteger(0);
        this.b4 = false;
        this.a = surface;
        this.b = surface2;
        int i4 = i;
        this.c = i4;
        this.d = i2;
        int i5 = z ? i2 : i4;
        this.e = i5;
        i4 = z ? i4 : i2;
        this.f = i4;
        this.g = i3;
        this.N0 = r61Var;
        this.h = z2;
        float fMax = f > 0.0f ? f : Math.max(i5, i4) * 0.85f;
        this.O0 = fMax;
        if (r61Var != null) {
            r61Var.h(fMax, h(), i5, i4);
        }
    }
}
