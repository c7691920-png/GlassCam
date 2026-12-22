package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hi0 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public hi0(MainActivity mainActivity, int i, int i2, float[] fArr, int i3) {
        this.e = mainActivity;
        this.a = i;
        this.b = i2;
        this.c = fArr;
        this.d = i3;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        ArrayList arrayList;
        synchronized (this.e.I3) {
            try {
                if (this.e.K3 && this.e.P3 == this.a) {
                    MainActivity mainActivity = this.e;
                    mainActivity.O3 = Math.max(0, mainActivity.O3 - 1);
                    if (this.e.I3.size() >= this.e.O3) {
                        this.e.K3 = false;
                        arrayList = new ArrayList(this.e.I3);
                        this.e.I3.clear();
                    } else {
                        arrayList = null;
                    }
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null) {
                        if (arrayList2.isEmpty()) {
                            this.e.getClass();
                            this.e.F0(this.a);
                            return;
                        }
                        rs0 rs0VarC = ss0.c(this.e.z1());
                        this.e.G4();
                        MainActivity mainActivity2 = this.e;
                        int i = this.a;
                        int i2 = this.b;
                        mainActivity2.H0(arrayList2, i, i2, this.c.length, this.d, i2 == 2 ? 2 : 0, rs0VarC);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
