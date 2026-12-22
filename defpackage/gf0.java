package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf0 implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ gf0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                if (!mainActivity.y1()) {
                    mainActivity.y2(2);
                }
                break;
            case 1:
                if (!mainActivity.q2 && !mainActivity.y1()) {
                    mainActivity.y2(4);
                }
                break;
            case 2:
                CaptureResult.Key key2 = MainActivity.Gb;
                if (!mainActivity.y1() && mainActivity.I1()) {
                    mainActivity.y2(19);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key3 = MainActivity.Gb;
                if (!mainActivity.y1() && mainActivity.M0()) {
                    mainActivity.y2(19);
                }
                break;
            case 4:
                CaptureResult.Key key4 = MainActivity.Gb;
                if (!mainActivity.y1() && mainActivity.z1()) {
                    mainActivity.y2(10);
                }
                break;
            case 5:
                if (!mainActivity.q2 && !mainActivity.y1()) {
                    mainActivity.y2(4);
                }
                break;
            case 6:
                CaptureResult.Key key5 = MainActivity.Gb;
                mainActivity.j3();
                Toast.makeText(mainActivity, r7.c("pro_reset_toast"), 0).show();
                break;
            case 7:
                CaptureResult.Key key6 = MainActivity.Gb;
                mainActivity.getClass();
                yh.m(view, 1);
                mainActivity.y2(17);
                break;
            case 8:
                CaptureResult.Key key7 = MainActivity.Gb;
                mainActivity.getClass();
                yh.m(view, 1);
                mainActivity.y2(17);
                break;
            case 9:
                CaptureResult.Key key8 = MainActivity.Gb;
                mainActivity.getClass();
                yh.m(view, 1);
                mainActivity.y2(17);
                break;
            default:
                CaptureResult.Key key9 = MainActivity.Gb;
                if (!mainActivity.y1()) {
                    mainActivity.y2(2);
                }
                break;
        }
        return true;
    }
}
