package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yg0 implements Runnable {
    public final /* synthetic */ MainActivity d;
    public final /* synthetic */ Image e;
    public final /* synthetic */ TotalCaptureResult f;
    public final /* synthetic */ CameraCharacteristics g;
    public final /* synthetic */ int h;

    public /* synthetic */ yg0(MainActivity mainActivity, Image image, TotalCaptureResult totalCaptureResult, CameraCharacteristics cameraCharacteristics, int i) {
        this.d = mainActivity;
        this.e = image;
        this.f = totalCaptureResult;
        this.g = cameraCharacteristics;
        this.h = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.d;
        Image image = this.e;
        TotalCaptureResult totalCaptureResult = this.f;
        CameraCharacteristics cameraCharacteristics = this.g;
        int i = this.h;
        CaptureResult.Key key = MainActivity.Gb;
        mainActivity.getClass();
        try {
            mainActivity.i5(image, totalCaptureResult, cameraCharacteristics, i);
            if (mainActivity.xb.decrementAndGet() == 0) {
                synchronized (mainActivity.yb) {
                    Iterator it = mainActivity.yb.iterator();
                    while (it.hasNext()) {
                        try {
                            ((ImageReader) it.next()).close();
                        } catch (Exception unused) {
                        }
                    }
                    mainActivity.yb.clear();
                }
            }
        } catch (Throwable th) {
            if (mainActivity.xb.decrementAndGet() == 0) {
                synchronized (mainActivity.yb) {
                    Iterator it2 = mainActivity.yb.iterator();
                    while (it2.hasNext()) {
                        try {
                            ((ImageReader) it2.next()).close();
                        } catch (Exception unused2) {
                        }
                    }
                    mainActivity.yb.clear();
                }
            }
            throw th;
        }
    }
}
