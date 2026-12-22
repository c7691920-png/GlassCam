package defpackage;

import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ qg0(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strE;
        CameraManager cameraManager;
        String str;
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.e;
                mainActivity.e3();
                Toast.makeText(mainActivity, r7.c("true_log_fallback"), 1).show();
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = this.e;
                mainActivity2.getClass();
                Toast.makeText(mainActivity2, "Sensor orientasi tidak tersedia", 0).show();
                break;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity3 = this.e;
                mainActivity3.e3();
                Toast.makeText(mainActivity3, r7.c("true_log_fallback"), 1).show();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key4 = MainActivity.Gb;
                this.e.e3();
                break;
            case 4:
                CaptureResult.Key key5 = MainActivity.Gb;
                this.e.g4("NIGHT · tahan HP", true, 2500L);
                break;
            case 5:
                CaptureResult.Key key6 = MainActivity.Gb;
                this.e.Y4();
                break;
            case 6:
                MainActivity mainActivity4 = this.e;
                CaptureResult.Key key7 = MainActivity.Gb;
                mainActivity4.getClass();
                try {
                    ArrayList arrayList = new ArrayList();
                    for (pi0 pi0Var : new ArrayList(mainActivity4.V)) {
                        if (pi0Var != null && (str = pi0Var.a) != null) {
                            arrayList.add(str);
                        }
                    }
                    if (arrayList.isEmpty() && (cameraManager = mainActivity4.h) != null) {
                        try {
                            String[] cameraIdList = cameraManager.getCameraIdList();
                            if (cameraIdList != null) {
                                Collections.addAll(arrayList, cameraIdList);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    try {
                        r61 r61Var = mainActivity4.F3;
                        strE = r61Var != null ? r61Var.E() : "off";
                    } catch (Throwable unused2) {
                        strE = "err";
                    }
                    pb.b(mainActivity4, mainActivity4.k, pb.a(mainActivity4.h, arrayList, mainActivity4.t2, mainActivity4.q3, mainActivity4.G3, strE, new ArrayList(mainActivity4.y3), mainActivity4.E0(), new ArrayList(mainActivity4.z3), new ArrayList(mainActivity4.S6), mainActivity4.T6, mainActivity4.U6, mainActivity4.V6));
                } catch (Throwable th) {
                    mainActivity4.k.post(new w1(24, mainActivity4, th));
                    return;
                }
                break;
            case 7:
                MainActivity mainActivity5 = this.e;
                mainActivity5.P8.animate().cancel();
                mainActivity5.P8.setBackgroundColor(1509949440);
                mainActivity5.P8.setVisibility(0);
                mainActivity5.P8.setAlpha(0.75f);
                mainActivity5.P8.animate().alpha(0.0f).setDuration(95L).withEndAction(new qg0(mainActivity5, 12)).start();
                break;
            case 8:
                CaptureResult.Key key8 = MainActivity.Gb;
                MainActivity mainActivity6 = this.e;
                mainActivity6.T();
                mainActivity6.e3();
                break;
            case 9:
                CaptureResult.Key key9 = MainActivity.Gb;
                MainActivity mainActivity7 = this.e;
                mainActivity7.T();
                mainActivity7.e3();
                break;
            case 10:
                CaptureResult.Key key10 = MainActivity.Gb;
                MainActivity mainActivity8 = this.e;
                mainActivity8.getClass();
                Toast.makeText(mainActivity8, "2-Pass EIS fallback: raw video saved", 0).show();
                break;
            case 11:
                CaptureResult.Key key11 = MainActivity.Gb;
                MainActivity mainActivity9 = this.e;
                mainActivity9.getClass();
                Toast.makeText(mainActivity9, "HDR gagal diproses", 0).show();
                break;
            case 12:
                View view = this.e.P8;
                if (view != null) {
                    view.setVisibility(8);
                }
                break;
            case 13:
                CaptureResult.Key key12 = MainActivity.Gb;
                MainActivity mainActivity10 = this.e;
                mainActivity10.getClass();
                try {
                    if (mainActivity10.l3 == null) {
                        View view2 = new View(mainActivity10);
                        mainActivity10.l3 = view2;
                        mainActivity10.k7.addView(view2, new FrameLayout.LayoutParams(-1, -1));
                    }
                    mainActivity10.l3.animate().cancel();
                    mainActivity10.l3.setBackgroundColor((mainActivity10.X2 == 1 || mainActivity10.T2 == 2) ? -13942 : -1);
                    mainActivity10.l3.bringToFront();
                    mainActivity10.l3.setAlpha(1.0f);
                    mainActivity10.l3.setVisibility(0);
                    WindowManager.LayoutParams attributes = mainActivity10.getWindow().getAttributes();
                    if (mainActivity10.m3 == -2.0f) {
                        mainActivity10.m3 = attributes.screenBrightness;
                    }
                    attributes.screenBrightness = 1.0f;
                    mainActivity10.getWindow().setAttributes(attributes);
                } catch (Exception unused3) {
                    return;
                }
                break;
            case 14:
                CaptureResult.Key key13 = MainActivity.Gb;
                this.e.d4();
                break;
            case 15:
                CaptureResult.Key key14 = MainActivity.Gb;
                this.e.Z2();
                break;
            default:
                CaptureResult.Key key15 = MainActivity.Gb;
                this.e.Z2();
                break;
        }
    }
}
