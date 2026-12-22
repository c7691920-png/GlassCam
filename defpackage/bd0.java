package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class bd0 {
    public static final float[] C = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final Object D = new Object();
    public static bd0 E;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public FloatBuffer r;
    public ByteBuffer s;
    public int[] v;
    public int[] w;
    public int[] x;
    public cd0 y;
    public EGLDisplay a = EGL14.EGL_NO_DISPLAY;
    public EGLContext b = EGL14.EGL_NO_CONTEXT;
    public EGLSurface c = EGL14.EGL_NO_SURFACE;
    public int d = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public long t = -1;
    public int u = 0;
    public boolean z = false;
    public boolean A = false;
    public int B = 0;

    public static int a(String str, int i) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        throw new RuntimeException("GLSL compile error");
    }

    public static bd0 d() {
        bd0 bd0Var;
        synchronized (D) {
            try {
                if (E == null) {
                    E = new bd0();
                }
                bd0Var = E;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bd0Var;
    }

    public static int g(int[] iArr, int i, int i2, float f, float f2) {
        float fMax = Math.max(0.0f, Math.min(i - 1.001f, f));
        float fMax2 = Math.max(0.0f, Math.min(i2 - 1.001f, f2));
        int i3 = (int) fMax;
        int i4 = (int) fMax2;
        int iMin = Math.min(i - 1, i3 + 1);
        int iMin2 = Math.min(i2 - 1, i4 + 1);
        float f3 = fMax - i3;
        float f4 = fMax2 - i4;
        int i5 = i4 * i;
        int i6 = iArr[i5 + i3];
        int i7 = iArr[i5 + iMin];
        int i8 = iMin2 * i;
        int i9 = iArr[i3 + i8];
        int i10 = iArr[i8 + iMin];
        float f5 = 1.0f - f3;
        float f6 = 1.0f - f4;
        float f7 = f5 * f6;
        float f8 = f6 * f3;
        float f9 = f5 * f4;
        float f10 = f3 * f4;
        int iD = z1.d((i10 >> 16) & 255, f10, (((i9 >> 16) & 255) * f9) + (((i7 >> 16) & 255) * f8) + (((i6 >> 16) & 255) * f7));
        int iD2 = z1.d((i10 >> 8) & 255, f10, (((i9 >> 8) & 255) * f9) + (((i7 >> 8) & 255) * f8) + (((i6 >> 8) & 255) * f7));
        float f11 = i10 & 255;
        return Math.max(0, Math.min(255, z1.d(f11, f10, ((i9 & 255) * f9) + ((i7 & 255) * f8) + ((i6 & 255) * f7)))) | (Math.max(0, Math.min(255, iD)) << 16) | (-16777216) | (Math.max(0, Math.min(255, iD2)) << 8);
    }

    public final void b() {
        EGLSurface eGLSurface;
        try {
            EGLDisplay eGLDisplay = this.a;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGLContext eGLContext = this.b;
                if (eGLContext != EGL14.EGL_NO_CONTEXT && (eGLSurface = this.c) != EGL14.EGL_NO_SURFACE) {
                    EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
                    int i = this.n;
                    if (i != 0) {
                        GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
                        this.n = 0;
                    }
                    int i2 = this.m;
                    if (i2 != 0) {
                        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
                        this.m = 0;
                    }
                    int i3 = this.o;
                    if (i3 != 0) {
                        GLES20.glDeleteTextures(1, new int[]{i3}, 0);
                        this.o = 0;
                    }
                    int i4 = this.d;
                    if (i4 != 0) {
                        GLES20.glDeleteProgram(i4);
                        this.d = 0;
                    }
                }
                EGLDisplay eGLDisplay2 = this.a;
                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                EGLSurface eGLSurface3 = this.c;
                if (eGLSurface3 != EGL14.EGL_NO_SURFACE) {
                    EGL14.eglDestroySurface(this.a, eGLSurface3);
                    this.c = EGL14.EGL_NO_SURFACE;
                }
                EGLContext eGLContext2 = this.b;
                if (eGLContext2 != EGL14.EGL_NO_CONTEXT) {
                    EGL14.eglDestroyContext(this.a, eGLContext2);
                    this.b = EGL14.EGL_NO_CONTEXT;
                }
                EGL14.eglReleaseThread();
            }
        } catch (Throwable unused) {
        }
        this.a = EGL14.EGL_NO_DISPLAY;
        this.p = 0;
        this.q = 0;
        this.t = -1L;
        this.z = false;
    }

    public final boolean c() {
        if (this.z) {
            return true;
        }
        if (this.A) {
            return false;
        }
        try {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            this.a = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                this.A = true;
                b();
                return false;
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                this.A = true;
                b();
                return false;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (EGL14.eglChooseConfig(this.a, new int[]{12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] > 0) {
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                this.b = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    this.A = true;
                    b();
                    return false;
                }
                EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.a, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                this.c = eGLSurfaceEglCreatePbufferSurface;
                if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                    this.A = true;
                    b();
                    return false;
                }
                if (!EGL14.eglMakeCurrent(this.a, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.b)) {
                    this.A = true;
                    b();
                    return false;
                }
                int iA = a("attribute vec2 aPos;\nvarying vec2 vUv;\nvoid main() {\n  gl_Position = vec4(aPos, 0.0, 1.0);\n  vUv = aPos * 0.5 + 0.5;\n}\n", 35633);
                int iA2 = a("#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vUv;\nuniform sampler2D uTex;\nuniform vec4 uSrcUvRect;\nuniform vec2 uSize;\nuniform float uRadius;\nuniform float uRefract;\nuniform float uBlur;\nuniform float uDispersion;\n\nfloat sdRoundedBox(vec2 p, vec2 b, float r) {\n  vec2 q = abs(p) - b + vec2(r);\n  return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;\n}\n\n// Smooth 13-tap dual-ring Gaussian blur (matches Android 13-16 RenderEffect smoothness!)\nvec3 sampleBlur(vec2 uv, float b) {\n  vec2 lo = uSrcUvRect.xy;\n  vec2 hi = uSrcUvRect.xy + uSrcUvRect.zw;\n  vec3 center = texture2D(uTex, clamp(uv, lo, hi)).rgb;\n  if (b <= 0.0005) return center;\n  vec3 sum = center * 0.16;\n  float bIn = b * 0.52;\n  vec2 d1 = vec2(bIn * 0.707, bIn * 0.707);\n  vec2 d2 = vec2(bIn * 0.707, -bIn * 0.707);\n  sum += texture2D(uTex, clamp(uv + d1, lo, hi)).rgb * 0.09;\n  sum += texture2D(uTex, clamp(uv - d1, lo, hi)).rgb * 0.09;\n  sum += texture2D(uTex, clamp(uv + d2, lo, hi)).rgb * 0.09;\n  sum += texture2D(uTex, clamp(uv - d2, lo, hi)).rgb * 0.09;\n  vec2 o1 = vec2(b, 0.0);\n  vec2 o2 = vec2(0.0, b);\n  vec2 o3 = vec2(b * 0.707, b * 0.707);\n  vec2 o4 = vec2(b * 0.707, -b * 0.707);\n  sum += texture2D(uTex, clamp(uv + o1, lo, hi)).rgb * 0.065;\n  sum += texture2D(uTex, clamp(uv - o1, lo, hi)).rgb * 0.065;\n  sum += texture2D(uTex, clamp(uv + o2, lo, hi)).rgb * 0.065;\n  sum += texture2D(uTex, clamp(uv - o2, lo, hi)).rgb * 0.065;\n  sum += texture2D(uTex, clamp(uv + o3, lo, hi)).rgb * 0.055;\n  sum += texture2D(uTex, clamp(uv - o3, lo, hi)).rgb * 0.055;\n  sum += texture2D(uTex, clamp(uv + o4, lo, hi)).rgb * 0.055;\n  sum += texture2D(uTex, clamp(uv - o4, lo, hi)).rgb * 0.055;\n  return sum;\n}\n\nvoid main() {\n  vec2 halfSize = uSize * 0.5;\n  float minHalf = min(halfSize.x, halfSize.y);\n  float r = min(uRadius, minHalf);\n  vec2 p = (vUv - 0.5) * uSize;\n  float d = sdRoundedBox(p, halfSize, r);\n  float edgeDist = max(0.0, -d);\n  vec2 baseUv = uSrcUvRect.xy + vUv * uSrcUvRect.zw;\n  float bezel = clamp(minHalf * 0.88, 7.0, 30.0);\n  // Fast-path flat glass interior: crystal clear optical glass + rich vibrancy\n  if (edgeDist >= bezel || uRefract <= 0.2) {\n    vec3 flatCol = sampleBlur(baseUv, uBlur);\n    float lumaF = dot(flatCol, vec3(0.299, 0.587, 0.114));\n    flatCol = mix(vec3(lumaF), flatCol, 1.38) * 1.03 + vec3(0.008);\n    gl_FragColor = vec4(clamp(flatCol, 0.0, 1.0), 1.0);\n    return;\n  }\n  // Soft squircle 3D glass height profile h(t) = (1 - (1-t)^4)^0.25 (zero seam)\n  float t = clamp(edgeDist / bezel, 0.004, 0.996);\n  float om = 1.0 - t;\n  float om2 = om * om;\n  float base = max(0.0004, 1.0 - om2 * om2);\n  float h = pow(base, 0.25);\n  float dh = min(16.0, (om2 * om) * pow(base, -0.75));\n  // Exact Snell's Law ray refraction calibrated to millkivey/liquid-glass (IOR = 1.50)\n  float depth = uRefract * 1.72;\n  float gap = uRefract * 0.74;\n  float slope = min(16.0, dh * (depth / bezel));\n  float a = atan(slope);\n  float b = asin(clamp(sin(a) / 1.50, -0.99, 0.99));\n  float bend = min((h * depth + gap) * tan(a - b), minHalf * 0.92);\n\n  // Smooth corner normal r2 eliminates 45-degree diagonal miter creases\n  float r2 = min(max(r, bezel), minHalf);\n  vec2 eps = vec2(1.0, 0.0);\n  vec2 nrm = vec2(\n    sdRoundedBox(p + eps.xy, halfSize, r2) - sdRoundedBox(p - eps.xy, halfSize, r2),\n    sdRoundedBox(p + eps.yx, halfSize, r2) - sdRoundedBox(p - eps.yx, halfSize, r2)\n  );\n  nrm /= max(length(nrm), 0.0001);\n\n  vec2 invSize = 1.0 / max(uSize, vec2(1.0));\n  vec2 shiftUv = (nrm * bend * invSize) * uSrcUvRect.zw;\n  vec2 refrUv = baseUv - shiftUv;\n\n  vec3 col;\n  if (uDispersion > 0.001) {\n    vec2 tangent = vec2(nrm.y, -nrm.x);\n    float ft = clamp((t - 0.54) / 0.46, 0.0, 1.0);\n    float dispFade = 1.0 - ft * ft * (3.0 - 2.0 * ft);\n    float prismPx = dispFade * (0.42 + min(1.85, bend * 0.11)) * uDispersion;\n    vec2 dispUv = ((tangent * prismPx + nrm * (prismPx * 0.30)) * invSize) * uSrcUvRect.zw;\n    float cr = sampleBlur(refrUv - dispUv, uBlur).r;\n    float cg = sampleBlur(refrUv, uBlur).g;\n    float cb = sampleBlur(refrUv + dispUv, uBlur).b;\n    col = vec3(cr, cg, cb);\n  } else {\n    col = sampleBlur(refrUv, uBlur);\n  }\n\n  // Rich crystal vibrancy + physical directional rim catchlight & opposite exit bounce\n  float luma = dot(col, vec3(0.299, 0.587, 0.114));\n  col = mix(vec3(luma), col, 1.38) * 1.03 + vec3(0.008);\n  float f = dot(nrm, normalize(vec2(-0.35, -0.94)));\n  float lit = (f > 0.0 ? 1.0 : 0.68) * pow(abs(f), 1.6);\n  float uLine = (edgeDist / 1.20 - 0.75) / 0.62;\n  float rimLine = 0.21 * exp(-(uLine * uLine)) * (0.24 + 0.76 * lit);\n  float uGlow = max(0.0, edgeDist - 0.85) / 3.0;\n  float rimGlow = 0.045 * exp(-(uGlow * uGlow)) * lit;\n  float uShade = (edgeDist + 0.2) / 0.55;\n  float contactShade = 0.075 * exp(-(uShade * uShade));\n  float hi = rimLine + rimGlow - rimLine * rimGlow;\n  col = col * (1.0 - contactShade) + vec3(hi);\n  gl_FragColor = vec4(clamp(col, 0.0, 1.0), 1.0);\n}\n", 35632);
                int iGlCreateProgram = GLES20.glCreateProgram();
                this.d = iGlCreateProgram;
                GLES20.glAttachShader(iGlCreateProgram, iA);
                GLES20.glAttachShader(this.d, iA2);
                GLES20.glLinkProgram(this.d);
                GLES20.glDeleteShader(iA);
                GLES20.glDeleteShader(iA2);
                int[] iArr3 = new int[1];
                GLES20.glGetProgramiv(this.d, 35714, iArr3, 0);
                if (iArr3[0] == 0) {
                    this.A = true;
                    b();
                    return false;
                }
                this.e = GLES20.glGetAttribLocation(this.d, "aPos");
                this.f = GLES20.glGetUniformLocation(this.d, "uTex");
                this.g = GLES20.glGetUniformLocation(this.d, "uSrcUvRect");
                this.h = GLES20.glGetUniformLocation(this.d, "uSize");
                this.i = GLES20.glGetUniformLocation(this.d, "uRadius");
                this.j = GLES20.glGetUniformLocation(this.d, "uRefract");
                this.k = GLES20.glGetUniformLocation(this.d, "uBlur");
                this.l = GLES20.glGetUniformLocation(this.d, "uDispersion");
                float[] fArr = C;
                FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.r = floatBufferAsFloatBuffer;
                floatBufferAsFloatBuffer.put(fArr).position(0);
                int[] iArr4 = new int[2];
                GLES20.glGenTextures(2, iArr4, 0);
                int i = iArr4[0];
                this.m = i;
                this.o = iArr4[1];
                GLES20.glBindTexture(3553, i);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glBindTexture(3553, this.o);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                int[] iArr5 = new int[1];
                GLES20.glGenFramebuffers(1, iArr5, 0);
                this.n = iArr5[0];
                EGLDisplay eGLDisplay = this.a;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                this.z = true;
                this.t = -1L;
                return true;
            }
            this.A = true;
            b();
            return false;
        } catch (Throwable unused) {
            b();
            int i2 = this.B + 1;
            this.B = i2;
            if (i2 >= 3) {
                this.A = true;
            }
            return false;
        }
    }

    public final Bitmap e(Bitmap bitmap, Rect rect, int i, int i2, float f, float f2, float f3, boolean z, Bitmap bitmap2, long j) {
        float f4;
        float f5;
        if (bitmap != null && !bitmap.isRecycled() && rect != null && i > 0 && i2 > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                float fMin = Math.min(1.0f, (jc0.K ? 128 : 192) / Math.max(i, i2));
                int iE = z1.e(i, fMin, 16);
                int iE2 = z1.e(i2, fMin, 16);
                synchronized (D) {
                    if (!this.A && c()) {
                        try {
                            EGLDisplay eGLDisplay = this.a;
                            EGLSurface eGLSurface = this.c;
                            try {
                                if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.b)) {
                                    throw new IllegalStateException("eglMakeCurrent failed");
                                }
                                int i3 = this.p;
                                if (iE > i3 || iE2 > this.q) {
                                    this.p = Math.max(i3, iE);
                                    this.q = Math.max(this.q, iE2);
                                    GLES20.glBindTexture(3553, this.o);
                                    GLES20.glTexImage2D(3553, 0, 6408, this.p, this.q, 0, 6408, 5121, null);
                                    GLES20.glBindFramebuffer(36160, this.n);
                                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.o, 0);
                                    int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                                    if (iGlCheckFramebufferStatus != 36053) {
                                        throw new IllegalStateException("Incomplete FBO: 0x" + Integer.toHexString(iGlCheckFramebufferStatus));
                                    }
                                } else {
                                    GLES20.glBindFramebuffer(36160, this.n);
                                }
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, this.m);
                                int iIdentityHashCode = (System.identityHashCode(bitmap) ^ (width << 16)) ^ height;
                                if (j < 0 || j != this.t || iIdentityHashCode != this.u) {
                                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                                    this.t = j;
                                    this.u = iIdentityHashCode;
                                }
                                float f6 = width;
                                float fMax = Math.max(0.0f, Math.min(1.0f, rect.left / f6));
                                float f7 = height;
                                float fMax2 = Math.max(0.0f, Math.min(1.0f, rect.top / f7));
                                float fMax3 = Math.max(fMax + 0.001f, Math.min(1.0f, rect.right / f6));
                                float fMax4 = Math.max(0.001f + fMax2, Math.min(1.0f, rect.bottom / f7));
                                GLES20.glViewport(0, 0, iE, iE2);
                                GLES20.glUseProgram(this.d);
                                GLES20.glUniform1i(this.f, 0);
                                GLES20.glUniform4f(this.g, fMax, fMax2, fMax3 - fMax, fMax4 - fMax2);
                                GLES20.glUniform2f(this.h, iE, iE2);
                                GLES20.glUniform1f(this.i, f * fMin);
                                GLES20.glUniform1f(this.j, z ? f2 * fMin * 1.08f : 0.0f);
                                float fMax5 = Math.max(0.0f, Math.min(1.0f, f3));
                                if (z) {
                                    f4 = fMax5 * 0.022f;
                                    f5 = 0.0022f;
                                } else {
                                    f4 = fMax5 * 0.046f;
                                    f5 = 0.012f;
                                }
                                GLES20.glUniform1f(this.k, f4 + f5);
                                GLES20.glUniform1f(this.l, z ? 1.0f : 0.0f);
                                GLES20.glEnableVertexAttribArray(this.e);
                                GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.r);
                                GLES20.glDrawArrays(5, 0, 4);
                                GLES20.glDisableVertexAttribArray(this.e);
                                GLES20.glUseProgram(0);
                                int i4 = iE * iE2 * 4;
                                ByteBuffer byteBuffer = this.s;
                                if (byteBuffer == null || byteBuffer.capacity() < i4) {
                                    this.s = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
                                }
                                this.s.position(0);
                                GLES20.glReadPixels(0, 0, iE, iE2, 6408, 5121, this.s);
                                GLES20.glBindFramebuffer(36160, 0);
                                EGLDisplay eGLDisplay2 = this.a;
                                EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                                Bitmap bitmapCreateBitmap = (bitmap2 == null || bitmap2.isRecycled() || bitmap2.getWidth() != iE || bitmap2.getHeight() != iE2) ? Bitmap.createBitmap(iE, iE2, Bitmap.Config.ARGB_8888) : bitmap2;
                                this.s.position(0);
                                bitmapCreateBitmap.copyPixelsFromBuffer(this.s);
                                return bitmapCreateBitmap;
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                        }
                        b();
                        int i5 = this.B + 1;
                        this.B = i5;
                        if (i5 >= 3) {
                            this.A = true;
                        }
                    }
                    return f(bitmap, rect, i, i2, f, f2, f3, z, bitmap2);
                }
            }
        }
        return null;
    }

    public final Bitmap f(Bitmap bitmap, Rect rect, int i, int i2, float f, float f2, float f3, boolean z, Bitmap bitmap2) {
        int i3;
        float f4;
        float fA;
        float f5;
        float f6;
        float fC;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i4 = 0;
            int iMax = Math.max(0, Math.min(width - 1, rect.left));
            int iMax2 = Math.max(0, Math.min(height - 1, rect.top));
            int iMax3 = Math.max(iMax + 1, Math.min(width, rect.right));
            int iMax4 = Math.max(iMax2 + 1, Math.min(height, rect.bottom));
            float fMin = Math.min(1.0f, 64.0f / Math.max(i, i2));
            int iMax5 = Math.max(12, Math.round(i * fMin));
            int iMax6 = Math.max(12, Math.round(i2 * fMin));
            int i5 = iMax5 * iMax6;
            int[] iArr = this.v;
            if (iArr == null || iArr.length < i5) {
                this.v = new int[i5];
                this.w = new int[i5];
                this.x = new int[i5];
            }
            int i6 = iMax3 - iMax;
            int i7 = iMax4 - iMax2;
            int i8 = 0;
            while (i8 < iMax6) {
                int iMin = Math.min(i7 - 1, (i8 * i7) / iMax6) + iMax2;
                int i9 = i8 * iMax5;
                for (int i10 = i4; i10 < iMax5; i10++) {
                    this.v[i9 + i10] = bitmap.getPixel(Math.min(i6 - 1, (i10 * i6) / iMax5) + iMax, iMin);
                }
                i8++;
                i4 = 0;
            }
            int iMax7 = Math.max(1, z1.d(Math.max(0.0f, Math.min(1.0f, f3)), 3.0f, 1.0f));
            for (int i11 = 0; i11 < iMax6; i11++) {
                int i12 = i11 * iMax5;
                for (int i13 = 0; i13 < iMax5; i13++) {
                    int iMin2 = Math.min(iMax5 - 1, i13 + iMax7);
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = 0;
                    for (int iMax8 = Math.max(0, i13 - iMax7); iMax8 <= iMin2; iMax8++) {
                        int i18 = this.v[i12 + iMax8];
                        i14 += (i18 >> 16) & 255;
                        i16 += (i18 >> 8) & 255;
                        i17 += i18 & 255;
                        i15++;
                    }
                    this.w[i12 + i13] = ((i14 / i15) << 16) | (-16777216) | ((i16 / i15) << 8) | (i17 / i15);
                }
            }
            float f7 = z ? 1.26f : 1.15f;
            for (int i19 = 0; i19 < iMax6; i19++) {
                int iMax9 = Math.max(0, i19 - iMax7);
                int iMin3 = Math.min(iMax6 - 1, i19 + iMax7);
                int i20 = i19 * iMax5;
                int i21 = 0;
                while (i21 < iMax5) {
                    int i22 = iMax9;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    while (i22 <= iMin3) {
                        int i27 = iMax7;
                        int i28 = this.w[(i22 * iMax5) + i21];
                        i26 += (i28 >> 16) & 255;
                        i23 += (i28 >> 8) & 255;
                        i25 += i28 & 255;
                        i24++;
                        i22++;
                        iMax7 = i27;
                        iMax9 = iMax9;
                        iMin3 = iMin3;
                    }
                    int i29 = iMax7;
                    int i30 = iMax9;
                    float f8 = i24;
                    float f9 = i26 / f8;
                    float f10 = i23 / f8;
                    float f11 = i25 / f8;
                    float f12 = (0.114f * f11) + (0.587f * f10) + (0.299f * f9);
                    this.v[i20 + i21] = (Math.max(0, Math.min(255, Math.round(((((f9 - f12) * f7) + f12) * 1.04f) + 4.0f))) << 16) | (-16777216) | (Math.max(0, Math.min(255, Math.round(((((f10 - f12) * f7) + f12) * 1.04f) + 4.0f))) << 8) | Math.max(0, Math.min(255, Math.round(((((f11 - f12) * f7) + f12) * 1.04f) + 4.0f)));
                    i21++;
                    iMax7 = i29;
                    iMax9 = i30;
                    iMin3 = iMin3;
                }
            }
            int[] iArr2 = this.v;
            float f13 = f2 * fMin;
            if (z && f13 > 0.25f) {
                float f14 = 0.5f;
                float f15 = iMax5 * 0.5f;
                float f16 = iMax6 * 0.5f;
                float fMin2 = Math.min(f15, f16);
                float fMin3 = Math.min(fMin * f, fMin2);
                float fMax = Math.max(3.5f, Math.min(0.85f * fMin2, 14.0f));
                float f17 = 1.45f * f13;
                float f18 = f13 * 0.58f;
                cd0 cd0Var = this.y;
                if (cd0Var == null || Math.abs(cd0Var.a - fMax) >= 0.35f || Math.abs(cd0Var.b - f17) >= 0.35f || Math.abs(cd0Var.c - f18) >= 0.35f || Math.abs(cd0Var.d - 1.5f) >= 0.01f) {
                    this.y = new cd0(fMax, f17, f18);
                }
                float fMin4 = Math.min(Math.max(fMin3, fMax), fMin2);
                float f19 = fMin2 * 0.88f;
                int i31 = 0;
                while (i31 < iMax6) {
                    float f20 = i31;
                    float f21 = (f20 + f14) - f16;
                    int i32 = i31 * iMax5;
                    int i33 = 0;
                    while (i33 < iMax5) {
                        float f22 = i33;
                        float f23 = (f22 + f14) - f15;
                        float f24 = fMin3;
                        float fMax2 = Math.max(0.0f, -wi0.a0(f23, f21, f15, f16, fMin3));
                        if (fMax2 >= fMax) {
                            int i34 = i32 + i33;
                            this.x[i34] = this.v[i34];
                            f4 = f15;
                            f6 = fMin4;
                            i3 = i33;
                        } else {
                            i3 = i33;
                            float fA0 = wi0.a0(f23 + 0.75f, f21, f15, f16, fMin4) - wi0.a0(f23 - 0.75f, f21, f15, f16, fMin4);
                            int i35 = iMax5;
                            float fA1 = wi0.a0(f23, f21 + 0.75f, f15, f16, fMin4) - wi0.a0(f23, f21 - 0.75f, f15, f16, fMin4);
                            float f25 = fMin4;
                            f4 = f15;
                            float fHypot = (float) Math.hypot(fA0, fA1);
                            float f26 = fHypot > 1.0E-4f ? fA0 / fHypot : 0.0f;
                            float f27 = fHypot > 1.0E-4f ? fA1 / fHypot : 0.0f;
                            float[] fArr = this.y.e;
                            if (fMax2 <= 0.0f) {
                                fA = fArr[0];
                            } else {
                                float f28 = fMax2 * 2.0f;
                                int i36 = (int) f28;
                                if (i36 >= fArr.length - 1) {
                                    fA = 0.0f;
                                } else {
                                    float f29 = f28 - i36;
                                    float f30 = fArr[i36];
                                    fA = z1.a(fArr[i36 + 1], f30, f29, f30);
                                }
                            }
                            float fMin5 = Math.min(fA, f19);
                            float f31 = f22 - (f26 * fMin5);
                            float f32 = f20 - (f27 * fMin5);
                            if (fMax <= 0.001f || fMax2 >= fMax) {
                                f5 = 0.0f;
                            } else {
                                float fMax3 = Math.max(0.0f, Math.min(1.0f, ((fMax2 / fMax) - 0.58f) / 0.42f));
                                f5 = 1.0f - ((3.0f - (fMax3 * 2.0f)) * (fMax3 * fMax3));
                            }
                            float fMin6 = (Math.min(0.95f, fMin5 * 0.085f) + 0.22f) * f5;
                            float f33 = 0.26f * fMin6;
                            float f34 = (f26 * f33) + (f27 * fMin6);
                            float f35 = (f33 * f27) + ((-f26) * fMin6);
                            f6 = f25;
                            iMax5 = i35;
                            int iG = g(this.v, iMax5, iMax6, f31 - f34, f32 - f35);
                            int iG2 = g(this.v, iMax5, iMax6, f31, f32);
                            int iG3 = g(this.v, iMax5, iMax6, f31 + f34, f32 + f35);
                            if (fMax2 < -0.5f) {
                                fC = 0.0f;
                            } else {
                                float f36 = (f27 * (-0.924f)) - (f26 * 0.382f);
                                float fMax4 = fMax2 / Math.max(0.25f, 1.0f);
                                float fPow = (f36 > 0.0f ? 1.0f : 0.52f) * ((float) Math.pow(Math.abs(f36), 1.6d));
                                float fMin7 = Math.min(1.0f, fMax2 + 0.5f);
                                float fMax5 = ((fMax4 / Math.max(0.35f, 1.15f)) - 0.75f) / 0.62f;
                                float fX = z1.x(0.72f, fPow, 0.28f, Math.min(1.0f, 0.13f) * ((float) Math.exp(-(fMax5 * fMax5))));
                                float fMax6 = Math.max(0.0f, fMax4 - 0.8f) / 2.8f;
                                float fMin8 = Math.min(1.0f, 0.032f) * ((float) Math.exp(-(fMax6 * fMax6))) * fPow;
                                fC = z1.C(fX, fMin8, fX + fMin8, fMin7);
                            }
                            float f37 = (fMax2 + 0.2f) / 0.55f;
                            float fExp = 1.0f - (0.055f * ((float) Math.exp(-(f37 * f37))));
                            float f38 = fC * 255.0f;
                            this.x[i32 + i3] = (Math.max(0, Math.min(255, z1.d((iG >> 16) & 255, fExp, f38))) << 16) | (-16777216) | (Math.max(0, Math.min(255, z1.d((iG2 >> 8) & 255, fExp, f38))) << 8) | Math.max(0, Math.min(255, z1.d(iG3 & 255, fExp, f38)));
                        }
                        i33 = i3 + 1;
                        f19 = f19;
                        fMin4 = f6;
                        fMin3 = f24;
                        i31 = i31;
                        f16 = f16;
                        f15 = f4;
                        f14 = 0.5f;
                    }
                    f19 = f19;
                    i31++;
                    fMin3 = fMin3;
                    f16 = f16;
                    f15 = f15;
                    f14 = 0.5f;
                    fMin4 = fMin4;
                }
                iArr2 = this.x;
            }
            Bitmap bitmapCreateBitmap = (bitmap2 == null || bitmap2.isRecycled() || bitmap2.getWidth() != iMax5 || bitmap2.getHeight() != iMax6) ? Bitmap.createBitmap(iMax5, iMax6, Bitmap.Config.ARGB_8888) : bitmap2;
            bitmapCreateBitmap.setPixels(iArr2, 0, iMax5, 0, 0, iMax5, iMax6);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }
}
