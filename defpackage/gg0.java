package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg0 implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gg0(MainActivity mainActivity, Cif cif, boolean z, boolean z2) {
        this.e = mainActivity;
        this.h = cif;
        this.f = z;
        this.g = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                Cif cif = (Cif) this.h;
                boolean z = this.f;
                boolean z2 = this.g;
                mainActivity.m.set(false);
                if (!mainActivity.E4 || mainActivity.isFinishing() || mainActivity.isDestroyed() || !mainActivity.o1() || mainActivity.v2 != 2) {
                    cif.o();
                } else if (!z) {
                    cif.o();
                    mainActivity.v2 = 1;
                    mainActivity.q3();
                    mainActivity.L4();
                    Toast.makeText(mainActivity, r7.c("toast_ai_fallback"), 0).show();
                } else {
                    Cif cif2 = mainActivity.I2;
                    if (cif2 != null && cif2 != cif) {
                        cif2.o();
                    }
                    mainActivity.I2 = cif;
                    cif.K = mainActivity.E2;
                    cif.m(mainActivity.F4);
                    if (z2) {
                        mainActivity.J2 = 0;
                        mainActivity.q3();
                        Toast.makeText(mainActivity, "Depth Anything V2 gagal dimuat, pakai MiDaS", 0).show();
                    }
                    mainActivity.r();
                }
                break;
            default:
                MainActivity mainActivity2 = this.e;
                boolean z3 = this.f;
                MeteringRectangle meteringRectangle = (MeteringRectangle) this.h;
                boolean z4 = this.g;
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity2.getClass();
                try {
                    CaptureRequest.Builder builder = mainActivity2.p;
                    CameraCaptureSession cameraCaptureSession = mainActivity2.o;
                    if (builder != null && cameraCaptureSession != null && mainActivity2.I6 == null) {
                        if (z3) {
                            mainActivity2.C = new MeteringRectangle[]{meteringRectangle};
                            builder.set(CaptureRequest.CONTROL_AF_REGIONS, mainActivity2.C);
                            builder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(mainActivity2.q2 ? 3 : 4));
                        }
                        if (z4) {
                            mainActivity2.D = new MeteringRectangle[]{meteringRectangle};
                            builder.set(CaptureRequest.CONTROL_AE_REGIONS, mainActivity2.D);
                        }
                        cameraCaptureSession.setRepeatingRequest(builder.build(), mainActivity2.ub, mainActivity2.j);
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }

    public /* synthetic */ gg0(MainActivity mainActivity, boolean z, MeteringRectangle meteringRectangle, boolean z2) {
        this.e = mainActivity;
        this.f = z;
        this.h = meteringRectangle;
        this.g = z2;
    }
}
