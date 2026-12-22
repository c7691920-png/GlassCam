package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hy implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ hy(int i, int i2, AtomicReference atomicReference, ck0 ck0Var, CountDownLatch countDownLatch) {
        this.d = 4;
        this.g = i;
        this.h = i2;
        this.e = atomicReference;
        this.i = ck0Var;
        this.f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final File file;
        final int[] iArr;
        w10 w10Var;
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = (GalleryActivity) this.e;
                int i = galleryActivity.Z3;
                int i2 = this.g;
                if (i2 != i || galleryActivity.isFinishing() || galleryActivity.isDestroyed()) {
                    return;
                }
                int[] iArr2 = (int[]) this.i;
                int i3 = iArr2[0];
                galleryActivity.f0 = i3;
                int i4 = iArr2[1];
                galleryActivity.g0 = i4;
                int i5 = iArr2[2];
                galleryActivity.h0 = i5;
                galleryActivity.c0 = i3;
                galleryActivity.d0 = i4;
                galleryActivity.e0 = i5;
                galleryActivity.e();
                galleryActivity.x0(((h00) this.f).a, null, i2, false, this.h);
                return;
            case 1:
                final GalleryActivity galleryActivity2 = (GalleryActivity) this.e;
                final String str = (String) this.i;
                final h00 h00Var = (h00) this.f;
                final int i6 = this.g;
                final int i7 = this.h;
                Bitmap bitmapC = (Bitmap) galleryActivity2.n.get(str);
                if (bitmapC == null || bitmapC.isRecycled()) {
                    bitmapC = h00Var.d ? galleryActivity2.C(h00Var.a) : galleryActivity2.p(h00Var.a, 2048);
                    if (bitmapC != null) {
                        galleryActivity2.n.put(str, bitmapC);
                    }
                }
                final Bitmap bitmap = bitmapC;
                if (!h00Var.d && !h00Var.j) {
                    h00Var.k = galleryActivity2.R(h00Var.a);
                    h00Var.j = true;
                }
                int[] iArrU = null;
                if (h00Var.d || h00Var.k <= 1024 || i6 != galleryActivity2.Z3) {
                    file = null;
                    iArr = null;
                } else {
                    File fileS = galleryActivity2.s(h00Var.a, h00Var.k);
                    if (fileS != null && fileS.exists()) {
                        iArrU = galleryActivity2.U(Uri.fromFile(fileS));
                    }
                    file = fileS;
                    iArr = iArrU;
                }
                galleryActivity2.Q(i7 - 1);
                galleryActivity2.Q(i7 + 1);
                galleryActivity2.e.post(new Runnable() { // from class: fz
                    @Override // java.lang.Runnable
                    public final void run() {
                        GalleryActivity galleryActivity3 = galleryActivity2;
                        int i8 = galleryActivity3.Z3;
                        int i9 = i6;
                        File file2 = file;
                        if (i9 != i8 || galleryActivity3.isFinishing() || galleryActivity3.isDestroyed()) {
                            if (file2 != null) {
                                try {
                                    file2.delete();
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            }
                            return;
                        }
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            m00 m00Var = galleryActivity3.L;
                            m00Var.d = bitmap2;
                            m00Var.c();
                            m00Var.invalidate();
                            galleryActivity3.c0(true);
                        }
                        boolean z = galleryActivity3.I1;
                        h00 h00Var2 = h00Var;
                        if (z) {
                            galleryActivity3.P(h00Var2);
                        }
                        galleryActivity3.G0(i7);
                        if (file2 != null && file2.exists()) {
                            galleryActivity3.S = null;
                            File file3 = galleryActivity3.T;
                            if (file3 != null) {
                                try {
                                    file3.delete();
                                } catch (Exception unused2) {
                                }
                                galleryActivity3.T = null;
                            }
                            galleryActivity3.S = str;
                            galleryActivity3.T = file2;
                            int[] iArr3 = iArr;
                            if (iArr3 != null) {
                                galleryActivity3.U = iArr3[0];
                                galleryActivity3.V = iArr3[1];
                                galleryActivity3.W = iArr3[2];
                            }
                        }
                        galleryActivity3.N0(h00Var2);
                    }
                });
                return;
            case 2:
                c20 c20Var = (c20) this.e;
                int i8 = this.g;
                int i9 = this.h;
                Bitmap bitmap2 = (Bitmap) this.i;
                Bitmap bitmap3 = (Bitmap) this.f;
                if (i8 != c20Var.K || !c20Var.z || !c20Var.B || i9 != c20Var.b0 || (w10Var = c20Var.m0) == null) {
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (bitmap3 == null || bitmap3.isRecycled()) {
                        return;
                    }
                    bitmap3.recycle();
                    return;
                }
                Bitmap bitmap4 = c20Var.I;
                c20Var.I = bitmap2;
                w10Var.a(bitmap2);
                if (bitmap3 != null) {
                    Bitmap bitmap5 = c20Var.J;
                    c20Var.J = bitmap3;
                    w10 w10Var2 = c20Var.m0;
                    w10Var2.f = bitmap3;
                    w10Var2.invalidate();
                    if (bitmap5 != null && !bitmap5.isRecycled()) {
                        bitmap5.recycle();
                    }
                } else if (!c20Var.p.w) {
                    w10 w10Var3 = c20Var.m0;
                    w10Var3.f = null;
                    w10Var3.invalidate();
                }
                if (bitmap4 != null && bitmap4 != c20Var.o && bitmap4 != c20Var.H && !bitmap4.isRecycled()) {
                    bitmap4.recycle();
                }
                c20Var.D();
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                bi0 bi0Var = (bi0) this.e;
                int i10 = this.g;
                pi0 pi0Var = (pi0) this.i;
                sv0 sv0Var = (sv0) this.f;
                int i11 = this.h;
                if (i10 == bi0Var.n.K && bi0Var.n.E4 && !bi0Var.n.r2 && bi0Var.n.e0 == pi0Var && bi0Var.n.q2) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    boolean z = false;
                    boolean z2 = sv0Var != null && sv0Var == bi0Var.n.E3 && sv0Var.N3 <= i11 && jUptimeMillis - Math.max(bi0Var.n.k1, sv0Var.R) > 2200;
                    if (sv0Var == null && jUptimeMillis - bi0Var.n.k1 > 2600) {
                        z = true;
                    }
                    if (z2 && !bi0Var.n.m0) {
                        Log.w("SmoothCam", "Video freeze watchdog: GL pipe stalled -> switching to direct video");
                        bi0Var.n.m0 = true;
                        bi0Var.n.m4();
                        return;
                    } else {
                        if (!z || bi0Var.n.l0 || bi0Var.n.t2 >= 2) {
                            return;
                        }
                        Log.w("SmoothCam", "Video freeze watchdog: HAL stalled -> disabling HW stab and restarting session");
                        bi0Var.n.l0 = true;
                        bi0Var.n.m4();
                        return;
                    }
                }
                return;
            default:
                AtomicReference atomicReference = (AtomicReference) this.e;
                ck0 ck0Var = (ck0) this.i;
                int i12 = this.g;
                int i13 = this.h;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                if (i12 < i13) {
                    try {
                        if (atomicReference.get() == null) {
                            ck0Var.c(i12, i13);
                        }
                        break;
                    } catch (Throwable th) {
                        do {
                            try {
                                if (!atomicReference.compareAndSet(null, th)) {
                                    break;
                                }
                            } finally {
                                countDownLatch.countDown();
                            }
                        } while (atomicReference.get() == null);
                    }
                }
                return;
        }
    }

    public /* synthetic */ hy(c20 c20Var, int i, int i2, Bitmap bitmap, Bitmap bitmap2) {
        this.d = 2;
        this.e = c20Var;
        this.g = i;
        this.h = i2;
        this.i = bitmap;
        this.f = bitmap2;
    }

    public /* synthetic */ hy(GalleryActivity galleryActivity, String str, h00 h00Var, int i, int i2) {
        this.d = 1;
        this.e = galleryActivity;
        this.i = str;
        this.f = h00Var;
        this.g = i;
        this.h = i2;
    }

    public /* synthetic */ hy(Object obj, int i, Object obj2, Object obj3, int i2, int i3) {
        this.d = i3;
        this.e = obj;
        this.g = i;
        this.i = obj2;
        this.f = obj3;
        this.h = i2;
    }
}
