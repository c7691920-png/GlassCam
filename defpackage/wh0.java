package defpackage;

import android.content.SharedPreferences;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.util.Log;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class wh0 extends CameraDevice.StateCallback {
    public final /* synthetic */ pi0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ MainActivity c;

    public wh0(MainActivity mainActivity, pi0 pi0Var, int i) {
        this.c = mainActivity;
        this.a = pi0Var;
        this.b = i;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        cameraDevice.close();
        if (this.c.n == cameraDevice) {
            this.c.n = null;
        }
        if (this.b != this.c.L.get()) {
            return;
        }
        this.c.v1 = "disconnected:id" + this.a.a;
        this.c.k.post(new w1(26, this, this.a));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        cameraDevice.close();
        if (this.c.n == cameraDevice) {
            this.c.n = null;
        }
        if (this.b != this.c.L.get()) {
            return;
        }
        this.c.v1 = "camErr:" + i + ":id" + this.a.a;
        StringBuilder sb = new StringBuilder("Camera onError: ");
        sb.append(this.c.v1);
        Log.w("SmoothCam", sb.toString());
        this.c.k.post(new vh0(this, 0));
        if (this.c.W2(this.a)) {
            return;
        }
        this.c.k.post(new w1(25, this, (i == 1 || i == 2) ? z1.m("Camera is in use by another app (", i, ")") : z1.m("Camera error (", i, ")")));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        boolean z;
        if (!this.c.E4 || this.c.e0 != this.a || this.b != this.c.L.get()) {
            cameraDevice.close();
            return;
        }
        this.c.n = cameraDevice;
        this.c.k0 = false;
        this.c.l0 = false;
        this.c.r3 = false;
        MainActivity mainActivity = this.c;
        mainActivity.v3 = 0;
        try {
            SharedPreferences sharedPreferences = mainActivity.getSharedPreferences("smoothcam_prefs", 0);
            StringBuilder sb = new StringBuilder("pipe_fail_v82_");
            sb.append(Build.VERSION.SDK_INT);
            z = sharedPreferences.getInt(sb.toString(), 0) >= 3;
        } catch (Exception unused) {
        }
        mainActivity.m0 = z;
        this.c.n0 = false;
        this.c.o0 = false;
        this.c.p0 = false;
        this.c.r1 = false;
        this.c.t = false;
        this.c.b4 = false;
        this.c.c4 = false;
        this.c.d4 = false;
        MainActivity mainActivity2 = this.c;
        mainActivity2.a4 = false;
        mainActivity2.k.post(new vh0(this, 1));
        this.c.m4();
    }
}
