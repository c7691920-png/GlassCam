package defpackage;

import android.hardware.camera2.CaptureResult;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ boolean[] f;
    public final /* synthetic */ FrameLayout g;
    public final /* synthetic */ LiquidGlass$LiquidGlassPanel h;

    public /* synthetic */ uf0(MainActivity mainActivity, boolean[] zArr, FrameLayout frameLayout, LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel, int i) {
        this.d = i;
        this.e = mainActivity;
        this.f = zArr;
        this.g = frameLayout;
        this.h = liquidGlass$LiquidGlassPanel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.h;
        final FrameLayout frameLayout = this.g;
        boolean[] zArr = this.f;
        final MainActivity mainActivity = this.e;
        final int i = 1;
        final int i2 = 0;
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                if (!zArr[0]) {
                    zArr[0] = true;
                    z1.t(180L, frameLayout.animate().alpha(0.0f));
                    liquidGlass$LiquidGlassPanel.animate().alpha(0.0f).scaleX(0.92f).scaleY(0.92f).setDuration(ad0.a(180L)).withEndAction(new Runnable() { // from class: sg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity mainActivity2 = mainActivity;
                            FrameLayout frameLayout2 = frameLayout;
                            switch (i2) {
                                case 0:
                                    CaptureResult.Key key2 = MainActivity.Gb;
                                    mainActivity2.getClass();
                                    try {
                                        mainActivity2.k7.removeView(frameLayout2);
                                    } catch (Exception unused) {
                                        return;
                                    }
                                    break;
                                default:
                                    CaptureResult.Key key3 = MainActivity.Gb;
                                    mainActivity2.getClass();
                                    try {
                                        mainActivity2.k7.removeView(frameLayout2);
                                    } catch (Exception unused2) {
                                        return;
                                    }
                                    break;
                            }
                        }
                    }).start();
                    break;
                }
                break;
            default:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.getClass();
                if (!zArr[0]) {
                    zArr[0] = true;
                    z1.t(170L, frameLayout.animate().alpha(0.0f));
                    liquidGlass$LiquidGlassPanel.animate().alpha(0.0f).scaleX(0.92f).scaleY(0.92f).setDuration(ad0.a(170L)).withEndAction(new Runnable() { // from class: sg0
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity mainActivity2 = mainActivity;
                            FrameLayout frameLayout2 = frameLayout;
                            switch (i) {
                                case 0:
                                    CaptureResult.Key key3 = MainActivity.Gb;
                                    mainActivity2.getClass();
                                    try {
                                        mainActivity2.k7.removeView(frameLayout2);
                                    } catch (Exception unused) {
                                        return;
                                    }
                                    break;
                                default:
                                    CaptureResult.Key key4 = MainActivity.Gb;
                                    mainActivity2.getClass();
                                    try {
                                        mainActivity2.k7.removeView(frameLayout2);
                                    } catch (Exception unused2) {
                                        return;
                                    }
                                    break;
                            }
                        }
                    }).start();
                    break;
                }
                break;
        }
    }
}
