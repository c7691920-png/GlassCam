package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                yh.m(view, 0);
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 1:
                ad adVar = (ad) obj;
                adVar.getClass();
                yh.m(view, 0);
                adVar.k(4);
                break;
            case 2:
                ((c20) obj).N(false);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key = MainActivity.Gb;
                LinearLayout linearLayout = (LinearLayout) obj;
                linearLayout.setVisibility(linearLayout.getVisibility() == 0 ? 8 : 0);
                break;
            case 4:
                CaptureResult.Key key2 = MainActivity.Gb;
                ((uf0) obj).run();
                break;
            default:
                CaptureResult.Key key3 = MainActivity.Gb;
                yh.m(view, 0);
                int[] iArr = (int[]) obj;
                iArr[0] = -iArr[0];
                view.animate().cancel();
                view.setScaleX(0.9f);
                view.setScaleY(0.9f);
                view.setRotation(iArr[0] * 7.0f);
                view.animate().scaleX(1.0f).scaleY(1.0f).rotation(0.0f).setDuration(ad0.a(420L)).setInterpolator(ad0.h).start();
                break;
        }
    }
}
