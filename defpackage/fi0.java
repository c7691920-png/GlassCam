package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import android.util.Log;
import android.view.TextureView;
import com.ellioxf.smoothcam.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class fi0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ td0 e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ String h;
    public final /* synthetic */ float i;
    public final /* synthetic */ int j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ vg1 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ te0 n;
    public final /* synthetic */ float o;
    public final /* synthetic */ rs0 p;
    public final /* synthetic */ long q;
    public final /* synthetic */ long r;
    public final /* synthetic */ int s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ MainActivity u;

    public fi0(MainActivity mainActivity, int i, td0 td0Var, long j, long j2, String str, float f, int i2, boolean z, vg1 vg1Var, int i3, te0 te0Var, float f2, rs0 rs0Var, long j3, long j4, int i4, boolean z2) {
        this.u = mainActivity;
        this.d = i;
        this.e = td0Var;
        this.f = j;
        this.g = j2;
        this.h = str;
        this.i = f;
        this.j = i2;
        this.k = z;
        this.l = vg1Var;
        this.m = i3;
        this.n = te0Var;
        this.o = f2;
        this.p = rs0Var;
        this.q = j3;
        this.r = j4;
        this.s = i4;
        this.t = z2;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0106 A[PHI: r0
  0x0106: PHI (r0v7 byte[]) = (r0v6 byte[]), (r0v6 byte[]), (r0v23 byte[]) binds: [B:8:0x001f, B:45:0x00c2, B:54:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public final void run() {
        final byte[] bArr;
        if (this.d != this.u.N3.get() || !this.u.H5) {
            td0 td0Var = this.e;
            synchronized (td0Var.h) {
                td0Var.o = false;
            }
            return;
        }
        byte[] bArrU = this.u.N5;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (bArrU != null) {
            bArr = bArrU;
        } else {
            if (this.u.I5 && jUptimeMillis < this.f) {
                this.u.j.postDelayed(this, 50L);
                return;
            }
            if (!this.u.I5 && jUptimeMillis < this.g) {
                this.u.j.postDelayed(this, 60L);
                return;
            }
            Log.w("SmoothCam", "Live Photo HAL did not deliver JPEG; using unstretched live preview snapshot fallback");
            final MainActivity mainActivity = this.u;
            final String str = this.h;
            final float f = this.i;
            final int i = this.j;
            mainActivity.getClass();
            final byte[][] bArr2 = new byte[1][];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            pi0 pi0Var = mainActivity.e0;
            final boolean z = mainActivity.q1() && !mainActivity.c2;
            boolean z2 = pi0Var == null || pi0Var.h % 180 != 0;
            final int iMax = Math.max(320, z2 ? mainActivity.Q6 : mainActivity.P6);
            final int iMax2 = Math.max(320, z2 ? mainActivity.P6 : mainActivity.Q6);
            mainActivity.k.post(new Runnable() { // from class: fh0
                /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:52:0x00cf A[Catch: all -> 0x002c, TryCatch #3 {all -> 0x002c, blocks: (B:23:0x0047, B:25:0x004d, B:38:0x0082, B:42:0x0099, B:46:0x00b2, B:52:0x00cf, B:53:0x00d4, B:55:0x00dc, B:64:0x00ef, B:44:0x00a4, B:37:0x0080, B:28:0x0061, B:30:0x0069, B:31:0x006e), top: B:100:0x0047 }] */
                /* JADX WARN: Code duplicated, block: B:55:0x00dc A[Catch: all -> 0x002c, TryCatch #3 {all -> 0x002c, blocks: (B:23:0x0047, B:25:0x004d, B:38:0x0082, B:42:0x0099, B:46:0x00b2, B:52:0x00cf, B:53:0x00d4, B:55:0x00dc, B:64:0x00ef, B:44:0x00a4, B:37:0x0080, B:28:0x0061, B:30:0x0069, B:31:0x006e), top: B:100:0x0047 }] */
                /* JADX WARN: Code duplicated, block: B:64:0x00ef A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #3 {all -> 0x002c, blocks: (B:23:0x0047, B:25:0x004d, B:38:0x0082, B:42:0x0099, B:46:0x00b2, B:52:0x00cf, B:53:0x00d4, B:55:0x00dc, B:64:0x00ef, B:44:0x00a4, B:37:0x0080, B:28:0x0061, B:30:0x0069, B:31:0x006e), top: B:100:0x0047 }] */
                /* JADX WARN: Code duplicated, block: B:68:0x0114  */
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmap;
                    Bitmap bitmapCreateBitmap;
                    float fMax;
                    int iMax3;
                    int iMax4;
                    Matrix matrix;
                    int i2;
                    TextureView textureView;
                    MainActivity mainActivity2 = mainActivity;
                    int i3 = iMax;
                    int i4 = iMax2;
                    String str2 = str;
                    float f2 = f;
                    boolean z3 = z;
                    int i5 = i;
                    byte[][] bArr3 = bArr2;
                    CountDownLatch countDownLatch2 = countDownLatch;
                    CaptureResult.Key key = MainActivity.Gb;
                    mainActivity2.getClass();
                    try {
                        boolean z4 = true;
                        boolean z5 = (mainActivity2.E3 == null || (textureView = mainActivity2.c7) == null || !textureView.isAvailable()) ? false : true;
                        TextureView textureView2 = z5 ? mainActivity2.c7 : mainActivity2.b7;
                        bitmap = (textureView2 == null || !textureView2.isAvailable()) ? null : textureView2.getBitmap(i3, i4);
                        if (bitmap != null) {
                            try {
                                if (bitmap.isRecycled()) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    if ("1:1".equals(str2)) {
                                        fMax = 1.0f;
                                    } else if ("Full".equals(str2)) {
                                        fMax = Math.max(1.0f, f2);
                                    } else {
                                        fMax = "16:9".equals(str2) ? 1.7777778f : 1.3333334f;
                                    }
                                    if (width < height) {
                                        fMax = 1.0f / fMax;
                                    }
                                    float f3 = width;
                                    float f4 = height;
                                    float f5 = f3 / f4;
                                    try {
                                        if (Math.abs(f5 - fMax) > 0.02f) {
                                            if (f5 > fMax) {
                                                iMax3 = Math.max(16, Math.round(f4 * fMax));
                                            } else {
                                                iMax4 = Math.max(16, Math.round(f3 / fMax));
                                                iMax3 = width;
                                            }
                                            int iMax5 = Math.max(0, (width - iMax3) / 2);
                                            int iMax6 = Math.max(0, (height - iMax4) / 2);
                                            matrix = new Matrix();
                                            if (z5 || !z3) {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                matrix.postScale(-1.0f, 1.0f);
                                            }
                                            i2 = ((i5 % 360) + 360) % 360;
                                            if (i2 != 0) {
                                                matrix.postRotate(i2);
                                            }
                                            bitmapCreateBitmap = (iMax5 <= 0 || iMax6 > 0 || iMax3 != width || iMax4 != height || z4 || i2 != 0) ? Bitmap.createBitmap(bitmap, iMax5, iMax6, iMax3, iMax4, matrix, true) : bitmap;
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(262144);
                                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 94, byteArrayOutputStream);
                                            bArr3[0] = byteArrayOutputStream.toByteArray();
                                        } else {
                                            iMax3 = width;
                                        }
                                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(262144);
                                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 94, byteArrayOutputStream2);
                                        bArr3[0] = byteArrayOutputStream2.toByteArray();
                                    } catch (Throwable unused) {
                                        if (bitmapCreateBitmap != null && bitmapCreateBitmap != bitmap && !bitmapCreateBitmap.isRecycled()) {
                                            try {
                                                bitmapCreateBitmap.recycle();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        if (bitmap != null && !bitmap.isRecycled()) {
                                        }
                                        countDownLatch2.countDown();
                                    }
                                    iMax4 = height;
                                    int iMax7 = Math.max(0, (width - iMax3) / 2);
                                    int iMax8 = Math.max(0, (height - iMax4) / 2);
                                    matrix = new Matrix();
                                    if (z5) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        matrix.postScale(-1.0f, 1.0f);
                                    }
                                    i2 = ((i5 % 360) + 360) % 360;
                                    if (i2 != 0) {
                                        matrix.postRotate(i2);
                                    }
                                    if (iMax7 <= 0) {
                                    }
                                }
                            } catch (Throwable unused3) {
                                bitmapCreateBitmap = null;
                                if (bitmapCreateBitmap != null) {
                                    bitmapCreateBitmap.recycle();
                                }
                                if (bitmap != null) {
                                    try {
                                        bitmap.recycle();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                countDownLatch2.countDown();
                            }
                        } else {
                            bitmapCreateBitmap = null;
                        }
                        if (bitmapCreateBitmap != null && bitmapCreateBitmap != bitmap && !bitmapCreateBitmap.isRecycled()) {
                            try {
                                bitmapCreateBitmap.recycle();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    } catch (Throwable unused6) {
                        bitmap = null;
                    }
                    countDownLatch2.countDown();
                }
            });
            try {
                countDownLatch.await(450L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            byte[] bArr3 = bArr2[0];
            if (bArr3 != null) {
                this.u.G4();
                try {
                    boolean z3 = this.k;
                    bArrU = fk0.u(bArr3, z3, this.h, this.i, true, 0, this.l, null, this.m, this.n, this.o, false, (z3 || this.u.j3) ? 0 : 1, this.p, fk0.l(true), null);
                    bArr = bArrU;
                } catch (Throwable unused2) {
                    bArr = bArr3;
                }
            } else {
                bArr = bArrU;
            }
        }
        this.u.N5 = null;
        if (bArr == null) {
            td0 td0Var2 = this.e;
            synchronized (td0Var2.h) {
                td0Var2.o = false;
            }
            this.u.H5 = false;
            this.u.F0(this.d);
            MainActivity mainActivity2 = this.u;
            mainActivity2.k.post(mainActivity2.h6);
            this.u.k.post(new x1(20, this));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        int i2 = this.d;
        final ao aoVar = new ao(this, atomicBoolean, i2, 5);
        this.u.U4(i2, 0.78f, null);
        ExecutorService executorService = this.u.O5;
        final td0 td0Var3 = this.e;
        final long j = this.q;
        final long j2 = this.r;
        final int i3 = this.s;
        final boolean z4 = this.t;
        executorService.execute(new Runnable() { // from class: ei0
            @Override // java.lang.Runnable
            public final void run() {
                long jC;
                String strB;
                boolean z5;
                fi0 fi0Var = this.d;
                td0 td0Var4 = td0Var3;
                long j3 = j;
                long j4 = j2;
                int i4 = i3;
                ao aoVar2 = aoVar;
                byte[] bArr4 = bArr;
                boolean z6 = z4;
                fi0Var.getClass();
                try {
                    File file = new File(fi0Var.u.getCacheDir(), "live_tmp_" + System.currentTimeMillis() + ".mp4");
                    try {
                        jC = td0Var4.c(file, j3, j4, i4, aoVar2);
                        aoVar2.run();
                    } catch (Throwable th) {
                        try {
                            Log.w("SmoothCam", "Live clip mux crashed", th);
                            aoVar2.run();
                            jC = -1;
                        } catch (Throwable th2) {
                            aoVar2.run();
                            throw th2;
                        }
                    }
                    boolean z7 = true;
                    if (jC < 0) {
                        synchronized (td0Var4.h) {
                            try {
                                z5 = (td0Var4.k == null || td0Var4.i.isEmpty()) ? false : true;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        if (!z5) {
                            fi0Var.u.L5 = true;
                        }
                    }
                    byte[] bArrW = jC >= 0 ? fk0.w(file) : null;
                    file.delete();
                    if (bArrW == null || bArrW.length <= 1024) {
                        z7 = false;
                    }
                    String strP3 = fi0Var.u.p3(z7 ? fk0.q(bArr4, bArrW, jC) : bArr4, z7);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 12;
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr4, 0, bArr4.length, options);
                    if (bitmapDecodeByteArray != null) {
                        fi0Var.u.I3(bitmapDecodeByteArray);
                    }
                    if (z7) {
                        strB = r7.b(z6 ? "toast_live_hdr_saved" : "toast_live_saved", strP3);
                    } else {
                        strB = r7.b("toast_live_fallback", strP3);
                    }
                    if (z7) {
                        fi0Var.u.j4(strB);
                    } else {
                        fi0Var.u.k.post(new w1(28, fi0Var, strB));
                    }
                } catch (Throwable th4) {
                    try {
                        Log.w("SmoothCam", "Live Photo background save error", th4);
                    } finally {
                        aoVar2.run();
                    }
                }
            }
        });
    }
}
