package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.hardware.camera2.CaptureResult;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dc implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ ad e;

    public /* synthetic */ dc(ad adVar, int i) {
        this.d = i;
        this.e = adVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity;
        FrameLayout frameLayout;
        float f;
        String string;
        int i = 2;
        ad adVar = this.e;
        switch (this.d) {
            case 0:
                mh0 mh0Var = adVar.d;
                if (mh0Var != null) {
                    CaptureResult.Key key = MainActivity.Gb;
                    MainActivity mainActivity2 = mh0Var.a;
                    mainActivity2.a0();
                    mainActivity2.y2(20);
                }
                break;
            case 1:
                adVar.k(2);
                break;
            case 2:
                mh0 mh0Var2 = adVar.d;
                if (mh0Var2 != null && (frameLayout = (mainActivity = mh0Var2.a).k7) != null) {
                    vt vtVar = mainActivity.o1;
                    if (vtVar != null) {
                        frameLayout.removeView(vtVar);
                        mainActivity.o1 = null;
                    }
                    vt vtVar2 = new vt(mainActivity, new mh0(mainActivity));
                    mainActivity.o1 = vtVar2;
                    mainActivity.k7.addView(vtVar2, new FrameLayout.LayoutParams(-1, -1));
                    mainActivity.o1.d(mainActivity.rb, mainActivity.sb);
                    mainActivity.o1.bringToFront();
                    mainActivity.o1.setAlpha(0.0f);
                    mainActivity.o1.setTranslationX(ad0.f(mainActivity, 30.0f));
                    mainActivity.o1.setScaleX(0.985f);
                    mainActivity.o1.setScaleY(0.985f);
                    mainActivity.o1.animate().alpha(1.0f).translationX(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(300L)).setInterpolator(ad0.g).withLayer().start();
                    break;
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                mh0 mh0Var3 = adVar.d;
                if (mh0Var3 != null) {
                    mh0Var3.e(0);
                }
                break;
            case 4:
                mh0 mh0Var4 = adVar.d;
                if (mh0Var4 != null) {
                    mh0Var4.e(1);
                }
                break;
            case 5:
                mh0 mh0Var5 = adVar.d;
                if (mh0Var5 != null) {
                    mh0Var5.e(2);
                }
                break;
            case 6:
                mh0 mh0Var6 = adVar.d;
                if (mh0Var6 != null) {
                    mh0Var6.e(3);
                }
                break;
            case 7:
                mh0 mh0Var7 = adVar.d;
                if (mh0Var7 != null) {
                    mh0Var7.e(4);
                }
                break;
            case 8:
                mh0 mh0Var8 = adVar.d;
                if (mh0Var8 != null) {
                    mh0Var8.e(5);
                }
                break;
            case 9:
                mh0 mh0Var9 = adVar.d;
                if (mh0Var9 != null) {
                    MainActivity mainActivity3 = mh0Var9.a;
                    ArrayList<pi0> arrayList = mainActivity3.V;
                    if (arrayList.isEmpty()) {
                        string = "No cameras probed yet.";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        pi0 pi0Var = mainActivity3.W;
                        float f2 = 5.0f;
                        if (pi0Var != null) {
                            f = pi0Var.c;
                            if (f <= 5.0f) {
                                f = 24.0f;
                            }
                        } else {
                            f = 24.0f;
                        }
                        for (pi0 pi0Var2 : arrayList) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            String str = pi0Var2.b == 0 ? "FRONT" : "BACK";
                            String str2 = mainActivity3.F1.contains(pi0Var2.a) ? "listed" : pi0Var2.m ? "HIDDEN-SUB" : "HIDDEN";
                            int i2 = pi0Var2.b;
                            float f3 = pi0Var2.c;
                            sb.append(String.format(Locale.US, "ID %-2s · %s · %s · %.0fmm%s · %dMP · f/%.1f", pi0Var2.a, str, str2, Float.valueOf(f3), (i2 != 1 || f3 <= f2) ? "" : String.format(Locale.US, " (%.1fx)", Float.valueOf(f3 / f)), Integer.valueOf(pi0Var2.l), Float.valueOf(pi0Var2.j)));
                            if (pi0Var2.k >= 10.0f) {
                                sb.append(" · Macro");
                            }
                            f2 = 5.0f;
                        }
                        string = sb.toString();
                    }
                    new AlertDialog.Builder(mainActivity3).setTitle(r7.c("set_camid_all") + " (" + mainActivity3.V.size() + ")").setMessage(string).setPositiveButton(r7.c("camid_rescan"), new qh(i, mh0Var9)).setNegativeButton(r7.c("ok"), (DialogInterface.OnClickListener) null).show();
                }
                break;
            case 10:
                adVar.k(5);
                break;
            case 11:
                adVar.k(3);
                break;
            case 12:
                if (adVar.m == 1) {
                    adVar.q();
                }
                break;
            case 13:
                if (adVar.m == 1) {
                    adVar.q();
                }
                break;
            case 14:
                adVar.o();
                break;
            default:
                adVar.k(1);
                break;
        }
    }
}
