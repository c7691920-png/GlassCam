package defpackage;

import android.hardware.camera2.CaptureResult;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class og0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ String f;

    public /* synthetic */ og0(int i, MainActivity mainActivity, String str) {
        this.d = i;
        this.e = mainActivity;
        this.f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.e;
                mainActivity.getClass();
                Toast.makeText(mainActivity, r7.c("lut_nopipe") + " (" + this.f + ")", 1).show();
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = this.e;
                mainActivity2.getClass();
                Toast.makeText(mainActivity2, r7.c("lut_nopipe") + " (" + this.f + ")", 1).show();
                break;
            case 2:
                MainActivity mainActivity3 = this.e;
                String str = this.f;
                if (mainActivity3.E4 && !mainActivity3.isFinishing() && !mainActivity3.isDestroyed() && mainActivity3.k6 != null && mainActivity3.l6 != null) {
                    mainActivity3.k.removeCallbacks(mainActivity3.m6);
                    mainActivity3.l6.setText(str);
                    mainActivity3.l6.setMaxWidth(Math.max(ad0.f(mainActivity3, 180.0f), mainActivity3.k7.getWidth() - ad0.f(mainActivity3, 48.0f)));
                    mainActivity3.k6.setRimHighlightColor((mainActivity3.d & 16777215) | (-1728053248));
                    ad0.c(mainActivity3.k6, true, -ad0.f(mainActivity3, 10.0f));
                    mainActivity3.k.postDelayed(mainActivity3.m6, 2200L);
                    break;
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity4 = this.e;
                mainActivity4.T();
                mainActivity4.e3();
                if (mainActivity4.S7 == 9) {
                    mainActivity4.X2(false);
                }
                Toast.makeText(mainActivity4, this.f, 1).show();
                break;
            case 4:
                CaptureResult.Key key4 = MainActivity.Gb;
                StringBuilder sb = new StringBuilder("Live Photo: kamera tidak punya klip rasio ");
                MainActivity mainActivity5 = this.e;
                sb.append(mainActivity5.B0(mainActivity5.L6));
                sb.append(", klip memakai ");
                sb.append(this.f);
                Toast.makeText(mainActivity5, sb.toString(), 1).show();
                break;
            default:
                MainActivity mainActivity6 = this.e;
                String str2 = this.f;
                CaptureResult.Key key5 = MainActivity.Gb;
                mainActivity6.getClass();
                try {
                    if (mainActivity6.e0 != null && str2.equals(mainActivity6.e0.a)) {
                        mainActivity6.z0(mainActivity6.h.getCameraCharacteristics(str2));
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
