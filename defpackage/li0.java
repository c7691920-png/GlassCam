package defpackage;

import android.hardware.camera2.CameraManager;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class li0 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ MainActivity a;

    public li0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.a.E4 && this.a.n == null && this.a.e0 != null && this.a.e0.a.equals(str)) {
            MainActivity mainActivity = this.a;
            mainActivity.w2(mainActivity.e0);
        }
    }
}
