package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class di0 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ CameraCharacteristics b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MainActivity e;

    public di0(MainActivity mainActivity, boolean z, CameraCharacteristics cameraCharacteristics, int i, boolean z2) {
        this.e = mainActivity;
        this.a = z;
        this.b = cameraCharacteristics;
        this.c = i;
        this.d = z2;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        this.e.g3 = true;
        if (this.a) {
            this.e.u2(null, totalCaptureResult, this.b, this.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        Log.w("SmoothCam", "Still capture failed (reason=" + captureFailure.getReason() + ", retry=" + this.d + ", live=" + this.e.H5 + ")");
        if (!this.d || this.a) {
            this.e.g3 = true;
        }
        if (this.a) {
            synchronized (this.e.v) {
                Image image = this.e.w;
                if (image != null) {
                    try {
                        image.close();
                    } catch (Exception unused) {
                    }
                    this.e.w = null;
                }
                MainActivity mainActivity = this.e;
                mainActivity.x = null;
                mainActivity.y = null;
            }
        }
        if (this.d && !this.a) {
            this.e.j.postDelayed(new x1(19, this), 50L);
        } else {
            if (this.e.K3 || this.e.H5) {
                return;
            }
            this.e.F0(-1);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        if (this.e.f3 == 0) {
            this.e.f3 = SystemClock.uptimeMillis();
        }
    }
}
