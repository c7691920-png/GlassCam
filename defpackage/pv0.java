package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pv0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ sv0 e;
    public final /* synthetic */ CountDownLatch f;

    public /* synthetic */ pv0(sv0 sv0Var, CountDownLatch countDownLatch, int i) {
        this.d = i;
        this.e = sv0Var;
        this.f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EGLContext eGLContext;
        switch (this.d) {
            case 0:
                sv0 sv0Var = this.e;
                CountDownLatch countDownLatch = this.f;
                sv0Var.L3 = false;
                countDownLatch.countDown();
                break;
            default:
                sv0 sv0Var2 = this.e;
                sv0Var2.getClass();
                try {
                    SurfaceTexture surfaceTexture = sv0Var2.K0;
                    if (surfaceTexture != null) {
                        surfaceTexture.release();
                    }
                    break;
                } catch (Exception unused) {
                }
                try {
                    Surface surface = sv0Var2.L0;
                    if (surface != null) {
                        surface.release();
                    }
                    break;
                } catch (Exception unused2) {
                }
                try {
                    EGLDisplay eGLDisplay = sv0Var2.k;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = sv0Var2.o;
                        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                        if (eGLSurface == eGLSurface2 && (eGLSurface = sv0Var2.n) == eGLSurface2) {
                            eGLSurface = sv0Var2.p;
                        }
                        if (eGLSurface != eGLSurface2 && (eGLContext = sv0Var2.l) != EGL14.EGL_NO_CONTEXT && EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext)) {
                            sv0Var2.i();
                            sv0Var2.j();
                            GLES20.glDeleteTextures(10, new int[]{sv0Var2.t, sv0Var2.u, sv0Var2.o3, sv0Var2.p3, sv0Var2.q3, sv0Var2.r3, sv0Var2.s3, sv0Var2.t3, sv0Var2.u3, sv0Var2.F0}, 0);
                            int[] iArr = sv0Var2.n3;
                            if (iArr[0] != 0) {
                                GLES20.glDeleteFramebuffers(1, iArr, 0);
                            }
                            int i = sv0Var2.v;
                            if (i != 0) {
                                GLES20.glDeleteProgram(i);
                            }
                            int i2 = sv0Var2.I2;
                            if (i2 != 0) {
                                GLES20.glDeleteProgram(i2);
                            }
                            int i3 = sv0Var2.J2;
                            if (i3 != 0) {
                                GLES20.glDeleteProgram(i3);
                            }
                            int i4 = sv0Var2.K2;
                            if (i4 != 0) {
                                GLES20.glDeleteProgram(i4);
                            }
                            int i5 = sv0Var2.L2;
                            if (i5 != 0) {
                                GLES20.glDeleteProgram(i5);
                            }
                        }
                        EGLDisplay eGLDisplay2 = sv0Var2.k;
                        EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
                        EGLSurface eGLSurface4 = sv0Var2.o;
                        if (eGLSurface4 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(sv0Var2.k, eGLSurface4);
                        }
                        EGLSurface eGLSurface5 = sv0Var2.n;
                        if (eGLSurface5 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(sv0Var2.k, eGLSurface5);
                        }
                        EGLSurface eGLSurface6 = sv0Var2.p;
                        if (eGLSurface6 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(sv0Var2.k, eGLSurface6);
                        }
                        EGLContext eGLContext2 = sv0Var2.l;
                        if (eGLContext2 != EGL14.EGL_NO_CONTEXT) {
                            EGL14.eglDestroyContext(sv0Var2.k, eGLContext2);
                        }
                        EGL14.eglReleaseThread();
                    }
                    break;
                } catch (Exception unused3) {
                }
                sv0Var2.L0 = null;
                sv0Var2.K0 = null;
                EGLSurface eGLSurface7 = EGL14.EGL_NO_SURFACE;
                sv0Var2.o = eGLSurface7;
                sv0Var2.n = eGLSurface7;
                sv0Var2.p = eGLSurface7;
                sv0Var2.l = EGL14.EGL_NO_CONTEXT;
                sv0Var2.k = EGL14.EGL_NO_DISPLAY;
                sv0Var2.D3 = null;
                sv0Var2.E3 = null;
                sv0Var2.F3 = null;
                sv0Var2.G3 = null;
                sv0Var2.H3 = null;
                sv0Var2.I3 = null;
                this.f.countDown();
                break;
        }
    }
}
