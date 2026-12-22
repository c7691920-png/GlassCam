package defpackage;

import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ wh0 e;

    public /* synthetic */ vh0(wh0 wh0Var, int i) {
        this.d = i;
        this.e = wh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                wh0 wh0Var = this.e;
                MainActivity mainActivity = wh0Var.c;
                mainActivity.k.removeCallbacks(mainActivity.j0);
                wh0Var.c.i0 = false;
                break;
            default:
                wh0 wh0Var2 = this.e;
                wh0Var2.getClass();
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity2 = wh0Var2.c;
                mainActivity2.I();
                if (mainActivity2.G8) {
                    mainActivity2.c3();
                }
                break;
        }
    }
}
