package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ff0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ ff0(int i, MainActivity mainActivity, String str) {
        this.a = i;
        this.b = mainActivity;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        si0 si0Var;
        String str = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.W0().remove(str);
                mainActivity.e3();
                mainActivity.X2(false);
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                if (!mainActivity.y1()) {
                    str.getClass();
                    switch (str) {
                        case "SETTINGS":
                            mainActivity.x2();
                            break;
                        case "WATERMARK":
                            mainActivity.U4 = !mainActivity.U4;
                            mainActivity.q3();
                            mainActivity.e3();
                            break;
                        case "EXPOSURE":
                            mainActivity.y2(6);
                            break;
                        case "EIS":
                            mainActivity.y2(8);
                            break;
                        case "HDR":
                            mainActivity.D4();
                            break;
                        case "LOG":
                            if (mainActivity.M0() && !mainActivity.y1() && mainActivity.M0()) {
                                int iD0 = mainActivity.D0();
                                if (iD0 == 0) {
                                    mainActivity.L3(1);
                                } else if (iD0 != 1) {
                                    mainActivity.L3(0);
                                } else {
                                    mainActivity.L3(mainActivity.C1() ? 2 : 0);
                                }
                                break;
                            }
                            break;
                        case "LUT":
                            if (mainActivity.I1()) {
                                if (mainActivity.X5) {
                                    mainActivity.E3(false);
                                }
                                if (!mainActivity.y1() && mainActivity.I1()) {
                                    if (!mainActivity.K1()) {
                                        String str2 = mainActivity.T5;
                                        if (str2 == null || str2.isEmpty() || ue0.l(mainActivity, str2).isEmpty()) {
                                            List listJ = ue0.j(mainActivity);
                                            str2 = listJ.isEmpty() ? "" : ((se0) listJ.get(0)).a;
                                        }
                                        if (!str2.isEmpty()) {
                                            if (mainActivity.S5 <= 0) {
                                                mainActivity.S5 = 100;
                                            }
                                            mainActivity.w3(str2);
                                        } else {
                                            Toast.makeText(mainActivity, r7.c("lut_none"), 0).show();
                                        }
                                    } else {
                                        mainActivity.w3("");
                                    }
                                    break;
                                }
                            }
                            break;
                        case "XML":
                            mainActivity.y2(20);
                            break;
                        case "GRID":
                            mainActivity.y2(13);
                            break;
                        case "LIVE":
                            mainActivity.E4();
                            break;
                        case "FLASH":
                            mainActivity.t0();
                            break;
                        case "LEVEL":
                            boolean z = !mainActivity.A4;
                            mainActivity.A4 = z;
                            mainActivity.h7.setShowLevel(z);
                            mainActivity.t8.setActiveStyle(mainActivity.A4, mainActivity.d);
                            mainActivity.S4();
                            mainActivity.q3();
                            mainActivity.e3();
                            break;
                        case "NIGHT":
                            if (!mainActivity.q2 && !mainActivity.J8) {
                                mainActivity.N3(!mainActivity.u4);
                                mainActivity.e3();
                                break;
                            }
                            break;
                        case "STYLE":
                            if (mainActivity.z1()) {
                                boolean z2 = !mainActivity.E9;
                                if (mainActivity.S7 != 0 || mainActivity.X5) {
                                    mainActivity.m1();
                                }
                                mainActivity.R3(z2);
                                break;
                            }
                            break;
                        case "TIMER":
                            mainActivity.y2(2);
                            break;
                        case "AI_COMPOSE":
                            if (!mainActivity.q2) {
                                mainActivity.z3(!mainActivity.Qa);
                                break;
                            }
                            break;
                        case "QUALITY":
                            mainActivity.y2(9);
                            break;
                        case "ASPECT":
                            mainActivity.y2(5);
                            break;
                        case "FILTER":
                            if (!mainActivity.q2) {
                                if (mainActivity.S7 != 0 || mainActivity.E9) {
                                    mainActivity.m1();
                                }
                                if (!mainActivity.z1()) {
                                    mainActivity.y9 = 1;
                                }
                                mainActivity.E3(!mainActivity.X5);
                                break;
                            }
                            break;
                        case "FULL_RES":
                            if (!mainActivity.q2) {
                                mainActivity.C4();
                                break;
                            }
                            break;
                    }
                }
                break;
            case 2:
                if (mainActivity.q2) {
                    if (!str.equals(mainActivity.K6)) {
                        mainActivity.K6 = str;
                        List list = (List) mainActivity.J6.get(str);
                        if (list != null && !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    si0Var = (si0) it.next();
                                    si0 si0Var2 = mainActivity.M6;
                                    if (si0Var2 == null || !si0Var.b.equals(si0Var2.b)) {
                                    }
                                } else {
                                    si0Var = null;
                                }
                            }
                            if (si0Var == null) {
                                si0Var = (si0) list.get(list.size() - 1);
                            }
                            mainActivity.M6 = si0Var;
                            if (!si0Var.d.contains(Integer.valueOf(mainActivity.N6))) {
                                mainActivity.N6 = mainActivity.M6.d.contains(30) ? 30 : ((Integer) mainActivity.M6.d.get(0)).intValue();
                            }
                        }
                        mainActivity.T();
                        mainActivity.e3();
                        mainActivity.m4();
                    }
                } else if (!str.equals(mainActivity.L6)) {
                    mainActivity.L6 = str;
                    mainActivity.e3();
                    if (mainActivity.E5) {
                        mainActivity.m4();
                    } else {
                        mainActivity.m0(mainActivity.b7.getWidth(), mainActivity.b7.getHeight());
                    }
                }
                mainActivity.X2(false);
                break;
            default:
                CaptureResult.Key key3 = MainActivity.Gb;
                ArrayList arrayListW0 = mainActivity.W0();
                int i = mainActivity.x7 == 26 ? 5 : 6;
                if (arrayListW0.size() >= i) {
                    Toast.makeText(mainActivity, "Maksimal " + i + " ikon di top bar", 0).show();
                } else if (!arrayListW0.contains(str)) {
                    arrayListW0.add(str);
                    mainActivity.e3();
                    mainActivity.X2(false);
                }
                break;
        }
    }
}
