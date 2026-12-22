package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.OrientationEventListener;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends OrientationEventListener {
    public final /* synthetic */ MainActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(MainActivity mainActivity, MainActivity mainActivity2) {
        super(mainActivity2);
        this.a = mainActivity;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        if (i == -1) {
            return;
        }
        CaptureResult.Key key = MainActivity.Gb;
        MainActivity mainActivity = this.a;
        boolean z = true;
        int i2 = 270;
        if (mainActivity.r1()) {
            int i3 = mainActivity.Q;
            if (i3 != 0) {
                if (i3 != 90 && i3 != 270) {
                    z = false;
                }
                mainActivity.Q = 0;
                mainActivity.q2(z);
                return;
            }
            return;
        }
        int i4 = mainActivity.Q;
        if (i >= 330 || i < 30) {
            i2 = 0;
        } else if (i >= 60 && i < 120) {
            i2 = 90;
        } else if (i >= 150 && i < 210) {
            i2 = 180;
        } else if (i < 240 || i >= 300) {
            i2 = i4;
        }
        if (i2 != i4) {
            boolean zU1 = mainActivity.u1();
            mainActivity.Q = i2;
            mainActivity.q2(zU1 != mainActivity.u1());
        }
    }
}
