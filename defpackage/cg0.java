package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cg0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Runnable g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ Runnable k;

    public /* synthetic */ cg0(MainActivity mainActivity, int i, Runnable runnable, Runnable runnable2, long j, long j2, Runnable runnable3, int i2) {
        this.d = i2;
        this.e = mainActivity;
        this.f = i;
        this.j = runnable;
        this.g = runnable2;
        this.h = j;
        this.i = j2;
        this.k = runnable3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        long j3;
        long j4;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                int i = this.f;
                w1 w1Var = (w1) this.j;
                Runnable runnable = this.g;
                long j5 = this.h;
                long j6 = this.i;
                qx qxVar = (qx) this.k;
                CaptureResult.Key key = MainActivity.Gb;
                if (!mainActivity.R0(i)) {
                    mainActivity.f3 = 0L;
                    mainActivity.g3 = false;
                    try {
                        runnable.run();
                        break;
                    } catch (Exception unused) {
                    }
                    if (mainActivity.e3 > 0) {
                        j2 = mainActivity.e3 / 1000000;
                        j = 18;
                    } else {
                        j = 18;
                        j2 = 14;
                    }
                    mainActivity.B(SystemClock.uptimeMillis(), j5, j6, Math.max(22L, Math.min(56L, j2 + j)), qxVar);
                } else {
                    w1Var.run();
                }
                break;
            default:
                MainActivity mainActivity2 = this.e;
                int i2 = this.f;
                w1 w1Var2 = (w1) this.j;
                Runnable runnable2 = this.g;
                long j7 = this.h;
                long j8 = this.i;
                sf0 sf0Var = (sf0) this.k;
                CaptureResult.Key key2 = MainActivity.Gb;
                if (!mainActivity2.R0(i2)) {
                    mainActivity2.f3 = 0L;
                    mainActivity2.g3 = false;
                    try {
                        runnable2.run();
                        break;
                    } catch (Exception unused2) {
                    }
                    if (mainActivity2.e3 > 0) {
                        j4 = mainActivity2.e3 / 1000000;
                        j3 = 18;
                    } else {
                        j3 = 18;
                        j4 = 14;
                    }
                    mainActivity2.B(SystemClock.uptimeMillis(), j7, j8, Math.max(24L, Math.min(56L, j4 + j3)), sf0Var);
                } else {
                    w1Var2.run();
                }
                break;
        }
    }
}
