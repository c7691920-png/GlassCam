package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ bi0 e;

    public /* synthetic */ yh0(bi0 bi0Var, int i) {
        this.d = i;
        this.e = bi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                bi0 bi0Var = this.e;
                bi0Var.getClass();
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = bi0Var.n;
                mainActivity.e3();
                Toast.makeText(mainActivity, r7.c("true_log_fallback"), 1).show();
                break;
            case 1:
                bi0 bi0Var2 = this.e;
                bi0Var2.getClass();
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = bi0Var2.n;
                mainActivity2.c3();
                Toast.makeText(mainActivity2, r7.c("raw_session_fallback"), 0).show();
                break;
            case 2:
                bi0 bi0Var3 = this.e;
                bi0Var3.getClass();
                Toast.makeText(bi0Var3.n, r7.c("lut_nopipe"), 1).show();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                bi0 bi0Var4 = this.e;
                MainActivity mainActivity3 = bi0Var4.n;
                mainActivity3.k.removeCallbacks(mainActivity3.j0);
                bi0Var4.n.i0 = false;
                break;
            case 4:
                bi0 bi0Var5 = this.e;
                bi0Var5.getClass();
                CaptureResult.Key key3 = MainActivity.Gb;
                bi0Var5.n.c(false);
                break;
            case 5:
                bi0 bi0Var6 = this.e;
                if (bi0Var6.n.eb && !bi0Var6.n.hb && bi0Var6.n.E4) {
                    bi0Var6.n.r2 = true;
                    bi0Var6.n.s2 = SystemClock.uptimeMillis();
                    MainActivity mainActivity4 = bi0Var6.n;
                    ad0.c(mainActivity4.t7, true, -ad0.f(mainActivity4, 10.0f));
                    MainActivity mainActivity5 = bi0Var6.n;
                    mainActivity5.k.post(mainActivity5.tb);
                } else {
                    bi0Var6.n.n4();
                }
                break;
            case 6:
                bi0 bi0Var7 = this.e;
                MainActivity mainActivity6 = bi0Var7.n;
                mainActivity6.a7.D = false;
                if (mainActivity6.O7) {
                    mainActivity6.P7 = 2;
                }
                if (!mainActivity6.w1 && bi0Var7.n.E4) {
                    MainActivity mainActivity7 = bi0Var7.n;
                    mainActivity7.k.removeCallbacks(mainActivity7.y1);
                    MainActivity mainActivity8 = bi0Var7.n;
                    mainActivity8.k.postDelayed(mainActivity8.y1, mainActivity8.L2 ? 3200L : 2000L);
                }
                bi0Var7.n.Z2();
                bi0Var7.n.e5();
                Float f = bi0Var7.n.l2;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    MainActivity mainActivity9 = bi0Var7.n;
                    mainActivity9.l2 = null;
                    mainActivity9.m(fFloatValue);
                }
                break;
            default:
                bi0 bi0Var8 = this.e;
                bi0Var8.getClass();
                CaptureResult.Key key4 = MainActivity.Gb;
                MainActivity mainActivity10 = bi0Var8.n;
                if (!mainActivity10.w4()) {
                    mainActivity10.m4();
                }
                break;
        }
    }
}
