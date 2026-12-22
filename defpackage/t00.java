package defpackage;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.media.MediaMetadataRetriever;
import android.view.KeyEvent;
import com.ellioxf.smoothcam.MainActivity;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t00 implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ KeyEvent.Callback i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ t00(c20 c20Var, int i, int i2, File file, long j, boolean z, vg1 vg1Var, v10 v10Var, ArrayList arrayList) {
        this.i = c20Var;
        this.e = i;
        this.g = i2;
        this.j = file;
        this.h = j;
        this.f = z;
        this.k = vg1Var;
        this.l = v10Var;
        this.m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Bitmap bitmapCreateScaledBitmap;
        switch (this.d) {
            case 0:
                c20 c20Var = (c20) this.i;
                int i = this.e;
                int i2 = this.g;
                File file = (File) this.j;
                long j = this.h;
                boolean z = this.f;
                vg1 vg1Var = (vg1) this.k;
                v10 v10Var = (v10) this.l;
                ArrayList arrayList = (ArrayList) this.m;
                if (i == c20Var.K && i2 == c20Var.b0) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                        long j2 = j * 1000;
                        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(j2, 3);
                        if (frameAtTime == null) {
                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(j2, 2);
                        }
                        Bitmap bitmap2 = frameAtTime;
                        if (bitmap2 != null) {
                            if (!z || vg1Var == null || bitmap2.isRecycled()) {
                                bitmap = null;
                            } else {
                                int iMax = Math.max(bitmap2.getWidth(), bitmap2.getHeight());
                                if (iMax > 1080) {
                                    float f = 1080.0f / iMax;
                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, Math.max(2, Math.round(bitmap2.getWidth() * f)), Math.max(2, Math.round(bitmap2.getHeight() * f)), true);
                                } else {
                                    bitmapCreateScaledBitmap = bitmap2;
                                }
                                Bitmap bitmapG = c20.G(bitmapCreateScaledBitmap, v10Var, arrayList, vg1Var);
                                if (bitmapCreateScaledBitmap != bitmap2 && !bitmapCreateScaledBitmap.isRecycled()) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                bitmap = bitmapG;
                            }
                            c20Var.g.post(new hy(c20Var, i, i2, bitmap2, bitmap));
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused2) {
                        return;
                    }
                    break;
                }
                break;
            default:
                MainActivity mainActivity = (MainActivity) this.i;
                int i3 = this.e;
                w1 w1Var = (w1) this.j;
                boolean z2 = this.f;
                CaptureRequest.Builder builder = (CaptureRequest.Builder) this.k;
                int i4 = this.g;
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) this.l;
                cg0 cg0Var = (cg0) this.m;
                long j3 = this.h;
                CaptureResult.Key key = MainActivity.Gb;
                if (!mainActivity.R0(i3)) {
                    mainActivity.Z2 = true;
                    mainActivity.Y2 = true;
                    try {
                        if (z2) {
                            builder.set(CaptureRequest.FLASH_MODE, 2);
                        } else {
                            mainActivity.w(builder);
                            builder.set(CaptureRequest.FLASH_MODE, 2);
                        }
                        mainActivity.S3(builder, i4);
                        cameraCaptureSession.capture(builder.build(), null, mainActivity.j);
                        cameraCaptureSession.setRepeatingRequest(builder.build(), mainActivity.ub, mainActivity.j);
                        break;
                    } catch (Exception unused3) {
                    }
                    mainActivity.j.postDelayed(cg0Var, j3);
                } else {
                    w1Var.run();
                }
                break;
        }
    }

    public /* synthetic */ t00(MainActivity mainActivity, int i, w1 w1Var, boolean z, CaptureRequest.Builder builder, int i2, CameraCaptureSession cameraCaptureSession, cg0 cg0Var, long j) {
        this.i = mainActivity;
        this.e = i;
        this.j = w1Var;
        this.f = z;
        this.k = builder;
        this.g = i2;
        this.l = cameraCaptureSession;
        this.m = cg0Var;
        this.h = j;
    }
}
