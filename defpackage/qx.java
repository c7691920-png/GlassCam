package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qx implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qx(KeyEvent.Callback callback, Object obj, boolean z, int i) {
        this.d = i;
        this.f = callback;
        this.g = obj;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                GalleryActivity galleryActivity = (GalleryActivity) this.f;
                int width = galleryActivity.c1.getWidth();
                if (width > 0) {
                    int paddingLeft = galleryActivity.c1.getPaddingLeft();
                    FrameLayout frameLayout = (FrameLayout) this.g;
                    int width2 = ((frameLayout.getWidth() / 2) + (frameLayout.getLeft() + paddingLeft)) - (width / 2);
                    if (!this.e) {
                        galleryActivity.c1.scrollTo(Math.max(0, width2), 0);
                    } else {
                        galleryActivity.c1.smoothScrollTo(Math.max(0, width2), 0);
                    }
                    break;
                }
                break;
            case 1:
                c20 c20Var = (c20) this.f;
                Uri uri = (Uri) this.g;
                boolean z = this.e;
                c20Var.t1 = false;
                if (uri == null) {
                    Toast.makeText(c20Var.d, m20.e("Gagal menyimpan foto"), 0).show();
                } else {
                    Toast.makeText(c20Var.d, m20.e(z ? "Live Photo saved" : "Disimpan ke SmoothCam"), 0).show();
                    c20Var.o(false);
                    gz gzVar = c20Var.h;
                    if (gzVar != null) {
                        int[] iArr = GalleryActivity.f4;
                        GalleryActivity galleryActivity2 = gzVar.e;
                        galleryActivity2.y();
                        galleryActivity2.A(uri.toString(), "image/jpeg");
                    }
                }
                break;
            case 2:
                CaptureResult.Key key = MainActivity.Gb;
                final MainActivity mainActivity = (MainActivity) this.f;
                mainActivity.getClass();
                final String str = (String) this.g;
                final te0 te0VarG = ue0.g(mainActivity, str);
                Handler handler = mainActivity.k;
                final boolean z2 = this.e;
                handler.post(new Runnable() { // from class: rg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity mainActivity2 = mainActivity;
                        if (str.equals(mainActivity2.R5)) {
                            te0 te0Var = te0VarG;
                            boolean z3 = z2;
                            if (te0Var != null) {
                                mainActivity2.s2(z3);
                                return;
                            }
                            mainActivity2.R5 = "";
                            mainActivity2.f.a("", mainActivity2.J1());
                            mainActivity2.q3();
                            mainActivity2.e3();
                            mainActivity2.X2(false);
                            Toast.makeText(mainActivity2, r7.c("lut_failed"), 0).show();
                            mainActivity2.s2(z3);
                        }
                    }
                });
                break;
            default:
                MainActivity mainActivity2 = (MainActivity) this.f;
                boolean z3 = this.e;
                MeteringRectangle[] meteringRectangleArr = (MeteringRectangle[]) this.g;
                mainActivity2.Z2 = false;
                mainActivity2.Y2 = false;
                mainActivity2.c3 = false;
                mainActivity2.p3 = false;
                try {
                    CaptureRequest.Builder builder = mainActivity2.p;
                    CameraCaptureSession cameraCaptureSession = mainActivity2.o;
                    if (builder != null && cameraCaptureSession != null) {
                        builder.set(CaptureRequest.FLASH_MODE, 0);
                        if (Build.VERSION.SDK_INT >= 35) {
                            try {
                                builder.set(CaptureRequest.FLASH_STRENGTH_LEVEL, null);
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                        if (!z3) {
                            builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                            builder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.valueOf(mainActivity2.F4));
                            if (mainActivity2.w6 > mainActivity2.v6) {
                                builder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(mainActivity2.D6));
                            }
                            builder.set(CaptureRequest.SENSOR_SENSITIVITY, null);
                            builder.set(CaptureRequest.SENSOR_EXPOSURE_TIME, null);
                            builder.set(CaptureRequest.SENSOR_FRAME_DURATION, null);
                            builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
                        }
                        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_TRIGGER;
                        builder.set(key2, 2);
                        cameraCaptureSession.capture(builder.build(), null, mainActivity2.j);
                        builder.set(key2, 0);
                    }
                    break;
                } catch (Exception unused2) {
                }
                mainActivity2.O2();
                break;
        }
    }

    public /* synthetic */ qx(MainActivity mainActivity, boolean z, MeteringRectangle[] meteringRectangleArr) {
        this.d = 3;
        this.f = mainActivity;
        this.e = z;
        this.g = meteringRectangleArr;
    }
}
