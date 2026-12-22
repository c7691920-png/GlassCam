package defpackage;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ kg0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = true;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.b;
                mainActivity.A0();
                mainActivity.w3("");
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = this.b;
                mainActivity2.A0();
                mainActivity2.G2();
                break;
            case 2:
                MainActivity mainActivity3 = this.b;
                if (!mainActivity3.L8) {
                    boolean zB2 = mainActivity3.B2();
                    mainActivity3.L8 = true;
                    mainActivity3.q3();
                    mainActivity3.d5();
                    mainActivity3.m0(mainActivity3.b7.getWidth(), mainActivity3.b7.getHeight());
                    if (mainActivity3.E3 != null) {
                        sv0 sv0Var = mainActivity3.E3;
                        sv0Var.getClass();
                        sv0Var.y0 = ss0.e(7);
                    } else if (zB2 != mainActivity3.B2()) {
                        mainActivity3.m4();
                    }
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                MainActivity mainActivity4 = this.b;
                if (mainActivity4.L8) {
                    boolean zB3 = mainActivity4.B2();
                    mainActivity4.L8 = false;
                    mainActivity4.q3();
                    mainActivity4.d5();
                    mainActivity4.m0(mainActivity4.b7.getWidth(), mainActivity4.b7.getHeight());
                    if (mainActivity4.E3 != null) {
                        sv0 sv0Var2 = mainActivity4.E3;
                        sv0Var2.getClass();
                        sv0Var2.y0 = ss0.e(0);
                    } else if (zB3 != mainActivity4.B2()) {
                        mainActivity4.m4();
                    }
                }
                break;
            case 4:
                MainActivity mainActivity5 = this.b;
                mainActivity5.T2 = mainActivity5.X2 != 1 ? 1 : 2;
                mainActivity5.q3();
                mainActivity5.e3();
                mainActivity5.X2(false);
                break;
            case 5:
                MainActivity mainActivity6 = this.b;
                if (!mainActivity6.E5) {
                    mainActivity6.E4();
                }
                mainActivity6.X2(false);
                break;
            case 6:
                MainActivity mainActivity7 = this.b;
                if (mainActivity7.E5) {
                    mainActivity7.E4();
                }
                mainActivity7.X2(false);
                break;
            case 7:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity8 = this.b;
                mainActivity8.J3(1);
                mainActivity8.X2(false);
                break;
            case 8:
                CaptureResult.Key key4 = MainActivity.Gb;
                MainActivity mainActivity9 = this.b;
                mainActivity9.J3(2);
                mainActivity9.X2(false);
                break;
            case 9:
                MainActivity mainActivity10 = this.b;
                mainActivity10.N3(!mainActivity10.u4);
                mainActivity10.X2(false);
                break;
            case 10:
                MainActivity mainActivity11 = this.b;
                if (mainActivity11.u4) {
                    mainActivity11.N3(false);
                } else {
                    mainActivity11.J3(0);
                }
                mainActivity11.X2(false);
                break;
            case 11:
                MainActivity mainActivity12 = this.b;
                mainActivity12.T2 = 0;
                mainActivity12.q3();
                mainActivity12.e3();
                mainActivity12.X2(false);
                break;
            case 12:
                MainActivity mainActivity13 = this.b;
                mainActivity13.D6 = 0;
                mainActivity13.s3();
                mainActivity13.c5();
                mainActivity13.X2(false);
                break;
            case 13:
                CaptureResult.Key key5 = MainActivity.Gb;
                MainActivity mainActivity14 = this.b;
                mainActivity14.j3();
                mainActivity14.X2(false);
                break;
            case 14:
                MainActivity mainActivity15 = this.b;
                if (mainActivity15.u2 == 0) {
                    mainActivity15.u2 = 2;
                    if (mainActivity15.Q != 0) {
                        mainActivity15.Q = 0;
                        mainActivity15.q2(true);
                    }
                } else {
                    mainActivity15.u2 = 0;
                }
                mainActivity15.q3();
                mainActivity15.e3();
                if (!mainActivity15.w4()) {
                    mainActivity15.m4();
                }
                mainActivity15.X2(false);
                break;
            case 15:
                MainActivity mainActivity16 = this.b;
                if (mainActivity16.t2 == 2 && mainActivity16.u2 == 0 && !mainActivity16.r3 && !mainActivity16.l0) {
                    z = false;
                }
                mainActivity16.t2 = 2;
                mainActivity16.u2 = 0;
                mainActivity16.r3 = false;
                mainActivity16.l0 = false;
                mainActivity16.v3 = 0;
                if (z) {
                    mainActivity16.q3();
                    mainActivity16.e3();
                    if (!mainActivity16.w4()) {
                        mainActivity16.m4();
                    }
                }
                mainActivity16.X2(false);
                break;
            case 16:
                MainActivity mainActivity17 = this.b;
                if (!mainActivity17.r2) {
                    EditText editText = new EditText(mainActivity17);
                    editText.setHint("e.g. 8004 or 0x8021 (empty = Auto)");
                    if (mainActivity17.w3 >= 0) {
                        editText.setText("0x" + Integer.toHexString(mainActivity17.w3).toUpperCase(Locale.US));
                    }
                    editText.setSingleLine(true);
                    int iF = ad0.f(mainActivity17, 18.0f);
                    FrameLayout frameLayout = new FrameLayout(mainActivity17);
                    frameLayout.setPadding(iF, ad0.f(mainActivity17, 8.0f), iF, ad0.f(mainActivity17, 4.0f));
                    frameLayout.addView(editText);
                    new AlertDialog.Builder(mainActivity17, R.style.Theme.DeviceDefault.Dialog.Alert).setTitle(r7.c("eis_custom_session") + " (Hex)").setView(frameLayout).setNegativeButton(r7.c("cancel"), (DialogInterface.OnClickListener) null).setNeutralButton(r7.c("auto"), new yf0(mainActivity17, 0)).setPositiveButton(r7.c("apply"), new dy(mainActivity17, editText, 2)).show();
                    break;
                }
                break;
            case 17:
                MainActivity mainActivity18 = this.b;
                if (!mainActivity18.r2) {
                    yh.m(view, 0);
                    boolean z2 = mainActivity18.H0;
                    mainActivity18.H0 = true ^ z2;
                    if (!z2 && mainActivity18.t2 == 2 && mainActivity18.u2 == 0) {
                        mainActivity18.t2 = 3;
                    }
                    mainActivity18.q3();
                    mainActivity18.e3();
                    if (mainActivity18.q2) {
                        mainActivity18.m4();
                    }
                    mainActivity18.X2(false);
                    break;
                }
                break;
            case 18:
                MainActivity mainActivity19 = this.b;
                mainActivity19.S2 = 1;
                mainActivity19.q3();
                mainActivity19.e3();
                mainActivity19.s3();
                mainActivity19.X2(false);
                break;
            case 19:
                MainActivity mainActivity20 = this.b;
                if (!mainActivity20.r2) {
                    mainActivity20.e1(!mainActivity20.x0, "ois_enabled");
                    mainActivity20.X2(false);
                    break;
                }
                break;
            case 20:
                CaptureResult.Key key6 = MainActivity.Gb;
                this.b.m1();
                break;
            case 21:
                MainActivity mainActivity21 = this.b;
                if (mainActivity21.n4) {
                    mainActivity21.n4 = false;
                    mainActivity21.x(false);
                    mainActivity21.q3();
                    if (mainActivity21.q2 && !mainActivity21.w4()) {
                        mainActivity21.m4();
                    }
                }
                mainActivity21.X2(false);
                break;
            case 22:
                MainActivity mainActivity22 = this.b;
                if (!mainActivity22.n4) {
                    mainActivity22.n4 = true;
                    mainActivity22.x(true);
                    mainActivity22.q3();
                    if (mainActivity22.q2 && !mainActivity22.w4()) {
                        mainActivity22.m4();
                    }
                }
                mainActivity22.X2(false);
                break;
            case 23:
                MainActivity mainActivity23 = this.b;
                if (mainActivity23.N6 != 25) {
                    mainActivity23.N6 = 25;
                    mainActivity23.T();
                    mainActivity23.e3();
                    if (mainActivity23.o6) {
                        mainActivity23.c3();
                    }
                    if (!mainActivity23.w4()) {
                        mainActivity23.m4();
                    }
                }
                mainActivity23.X2(false);
                break;
            case 24:
                MainActivity mainActivity24 = this.b;
                mainActivity24.B4(mainActivity24.R5);
                break;
            case 25:
                MainActivity mainActivity25 = this.b;
                mainActivity25.S2 = 2;
                mainActivity25.q3();
                mainActivity25.e3();
                mainActivity25.s3();
                mainActivity25.X2(false);
                break;
            case 26:
                MainActivity mainActivity26 = this.b;
                boolean z3 = !mainActivity26.A4;
                mainActivity26.A4 = z3;
                mainActivity26.h7.setShowLevel(z3);
                mainActivity26.t8.setActiveStyle(mainActivity26.A4, mainActivity26.d);
                mainActivity26.S4();
                mainActivity26.q3();
                mainActivity26.e3();
                mainActivity26.X2(false);
                break;
            case 27:
                MainActivity mainActivity27 = this.b;
                boolean z4 = !mainActivity27.B4;
                mainActivity27.B4 = z4;
                mainActivity27.h7.setShowCrosshair(z4);
                mainActivity27.q3();
                mainActivity27.e3();
                mainActivity27.X2(false);
                break;
            case 28:
                MainActivity mainActivity28 = this.b;
                boolean z5 = !mainActivity28.C4;
                mainActivity28.C4 = z5;
                mainActivity28.h7.setShowPeaking(z5);
                mainActivity28.q3();
                mainActivity28.e3();
                mainActivity28.X2(false);
                break;
            default:
                CaptureResult.Key key7 = MainActivity.Gb;
                MainActivity mainActivity29 = this.b;
                ArrayList arrayListW0 = mainActivity29.W0();
                arrayListW0.clear();
                if (mainActivity29.x7 == 26) {
                    arrayListW0.addAll(Arrays.asList(mainActivity29.q2 ? new String[]{"FLASH", "EIS", "LUT", "LOG"} : new String[]{"NIGHT", "FLASH", "LIVE", "HDR", "LUT"}));
                } else {
                    arrayListW0.addAll(Arrays.asList(mainActivity29.q2 ? new String[]{"FLASH", "EIS", "QUALITY", "ASPECT", "LUT", "LOG"} : new String[]{"FLASH", "LIVE", "HDR", "ASPECT", "FILTER", "LUT"}));
                }
                mainActivity29.e3();
                mainActivity29.X2(false);
                break;
        }
    }
}
