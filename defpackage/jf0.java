package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jf0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ jf0(MainActivity mainActivity, int i, int i2) {
        this.a = i2;
        this.b = mainActivity;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iC;
        float fMax = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.b;
                boolean z2 = mainActivity.za;
                int i = this.c;
                if (z2 && mainActivity.p6 == i) {
                    mainActivity.O3(false, true);
                } else {
                    mainActivity.p6 = i;
                    mainActivity.O3(true, true);
                }
                mainActivity.c3();
                break;
            case 1:
                MainActivity mainActivity2 = this.b;
                int i2 = this.c;
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity2.getClass();
                yh.m(view, 1);
                int iE = ss0.e(i2);
                if (!mainActivity2.y1() && iE != mainActivity2.Q5) {
                    boolean zB2 = mainActivity2.B2();
                    mainActivity2.Q5 = iE;
                    boolean z3 = mainActivity2.z1() && (iE != 0 || mainActivity2.K1() || ss0.l() || ss0.h() || mainActivity2.z9);
                    mainActivity2.q3();
                    mainActivity2.H();
                    HorizontalScrollView horizontalScrollView = mainActivity2.b6;
                    if (horizontalScrollView != null && mainActivity2.c6 != null) {
                        horizontalScrollView.post(new nf0(mainActivity2, true, 0));
                    }
                    mainActivity2.e3();
                    if (mainActivity2.e6 != null) {
                        String upperCase = r7.a(iE).toUpperCase(Locale.US);
                        mainActivity2.e6.setText(upperCase);
                        if (mainActivity2.X5) {
                            mainActivity2.e6.setVisibility(0);
                            mainActivity2.e6.setAlpha(1.0f);
                        } else {
                            mainActivity2.g4(upperCase, z3, 800L);
                        }
                    }
                    if (zB2 != z3) {
                        mainActivity2.h4();
                        mainActivity2.m4();
                    } else if (mainActivity2.E3 != null) {
                        sv0 sv0Var = mainActivity2.E3;
                        sv0Var.getClass();
                        sv0Var.y0 = ss0.e(iE);
                    }
                    break;
                }
                break;
            case 2:
                MainActivity mainActivity3 = this.b;
                int i3 = this.c;
                if (mainActivity3.X8 != i3) {
                    mainActivity3.X8 = i3;
                    if (mainActivity3.E3 != null) {
                        mainActivity3.E3.I(mainActivity3.X8);
                    }
                    mainActivity3.e3();
                    mainActivity3.q3();
                    mainActivity3.Y4();
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity4 = this.b;
                if (!mainActivity4.y1() && mainActivity4.M0() && mainActivity4.W5 != (iC = ue0.c(this.c))) {
                    mainActivity4.W5 = iC;
                    mainActivity4.q3();
                    mainActivity4.N2();
                    mainActivity4.X2(false);
                    mainActivity4.g4("TRUE LOG · " + ue0.k(mainActivity4.W5) + " · 10-BIT", true, 900L);
                    break;
                }
                break;
            case 4:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity5 = this.b;
                mainActivity5.getClass();
                int iMax = Math.max(1, Math.min(100, this.c));
                if (iMax != mainActivity5.S5) {
                    mainActivity5.S5 = iMax;
                    mainActivity5.q3();
                    mainActivity5.N2();
                    mainActivity5.X2(false);
                    break;
                }
                break;
            case 5:
                CaptureResult.Key key4 = MainActivity.Gb;
                MainActivity mainActivity6 = this.b;
                mainActivity6.getClass();
                yh.m(view, 0);
                mainActivity6.U4 = true;
                mainActivity6.W4 = this.c;
                mainActivity6.q3();
                mainActivity6.e3();
                mainActivity6.X2(false);
                break;
            case 6:
                MainActivity mainActivity7 = this.b;
                int i4 = this.c;
                if (mainActivity7.E9) {
                    mainActivity7.y3(i4, Integer.compare(i4, ss0.f));
                }
                break;
            case 7:
                CaptureResult.Key key5 = MainActivity.Gb;
                MainActivity mainActivity8 = this.b;
                if (!mainActivity8.y1()) {
                    int i5 = this.c;
                    mainActivity8.M8 = i5;
                    mainActivity8.q3();
                    mainActivity8.d5();
                    mainActivity8.m0(mainActivity8.b7.getWidth(), mainActivity8.b7.getHeight());
                    if (i5 == 30) {
                        fMax = mainActivity8.Z != null ? mainActivity8.H1 : Math.max(mainActivity8.i2, 0.6f);
                    } else if (i5 == 90) {
                        fMax = 2.0f;
                    }
                    if (!mainActivity8.h2 && !mainActivity8.I4(fMax)) {
                        mainActivity8.m(MainActivity.R(fMax / Math.max(0.1f, mainActivity8.C()), mainActivity8.i2, mainActivity8.j2));
                        break;
                    }
                }
                break;
            case 8:
                MainActivity mainActivity9 = this.b;
                int i6 = mainActivity9.Q4;
                int i7 = this.c;
                if (i6 != i7) {
                    mainActivity9.Q4 = i7;
                    mainActivity9.q3();
                    mainActivity9.e3();
                }
                mainActivity9.X2(false);
                break;
            case 9:
                MainActivity mainActivity10 = this.b;
                int i8 = mainActivity10.G5;
                int i9 = this.c;
                if (i8 != i9) {
                    yh.m(view, 0);
                    mainActivity10.G5 = i9;
                    mainActivity10.q3();
                    mainActivity10.e3();
                    if (mainActivity10.E5 && !mainActivity10.q2) {
                        mainActivity10.m4();
                    }
                }
                mainActivity10.X2(false);
                break;
            case 10:
                MainActivity mainActivity11 = this.b;
                int i10 = this.c;
                if (mainActivity11.t2 == i10 && mainActivity11.u2 == 0 && !mainActivity11.r3 && !mainActivity11.l0) {
                    z = false;
                }
                mainActivity11.t2 = i10;
                mainActivity11.u2 = 0;
                mainActivity11.r3 = false;
                mainActivity11.l0 = false;
                mainActivity11.v3 = 0;
                if (z) {
                    mainActivity11.q3();
                    mainActivity11.e3();
                    if (!mainActivity11.w4()) {
                        mainActivity11.m4();
                    }
                }
                mainActivity11.X2(false);
                break;
            case 11:
                MainActivity mainActivity12 = this.b;
                int i11 = this.c;
                if (!mainActivity12.r2) {
                    mainActivity12.w3 = i11;
                    mainActivity12.x3 = false;
                    mainActivity12.l0 = false;
                    mainActivity12.q3();
                    mainActivity12.m4();
                    mainActivity12.X2(false);
                    break;
                }
                break;
            case 12:
                MainActivity mainActivity13 = this.b;
                int i12 = mainActivity13.u2;
                int i13 = this.c;
                if (i12 != i13) {
                    mainActivity13.u2 = i13;
                    mainActivity13.q3();
                    mainActivity13.e3();
                    mainActivity13.m4();
                }
                mainActivity13.X2(false);
                break;
            case 13:
                MainActivity mainActivity14 = this.b;
                int i14 = this.c;
                if (mainActivity14.N6 != i14) {
                    mainActivity14.N6 = i14;
                    mainActivity14.a4 = false;
                    mainActivity14.Z3 = false;
                    mainActivity14.b4 = false;
                    mainActivity14.c4 = false;
                    mainActivity14.d4 = false;
                    mainActivity14.m2(mainActivity14.M6, mainActivity14.N6);
                    mainActivity14.T();
                    mainActivity14.e3();
                    if (mainActivity14.o6) {
                        mainActivity14.c3();
                    }
                    if (!mainActivity14.w4()) {
                        mainActivity14.m4();
                    }
                }
                mainActivity14.X2(false);
                break;
            case 14:
                MainActivity mainActivity15 = this.b;
                int i15 = mainActivity15.O6;
                int i16 = this.c;
                if (i15 != i16) {
                    mainActivity15.O6 = i16;
                    mainActivity15.q3();
                    if (!mainActivity15.w4()) {
                        mainActivity15.m4();
                    }
                }
                mainActivity15.X2(false);
                break;
            case 15:
                MainActivity mainActivity16 = this.b;
                int i17 = mainActivity16.z4;
                int i18 = this.c;
                if (i17 != i18) {
                    mainActivity16.z4 = i18;
                    mainActivity16.h7.setGridMode(i18);
                    mainActivity16.s8.setActiveStyle(mainActivity16.z4 != 0, mainActivity16.d);
                    mainActivity16.q3();
                    mainActivity16.e3();
                }
                mainActivity16.X2(false);
                break;
            case 16:
                MainActivity mainActivity17 = this.b;
                int i19 = mainActivity17.J2;
                int i20 = this.c;
                if (i19 != i20) {
                    if (!Cif.f(mainActivity17, i20)) {
                        StringBuilder sb = new StringBuilder("Model ");
                        sb.append(i20 == 1 ? "Depth Anything V2" : "MiDaS");
                        sb.append(" belum ada di assets/ (");
                        sb.append(i20 == 1 ? "depth_anything_v2_small.tflite" : "midas_small.tflite");
                        sb.append(").");
                        Toast.makeText(mainActivity17, sb.toString(), 1).show();
                    } else {
                        mainActivity17.J2 = i20;
                        mainActivity17.q3();
                        Cif cif = mainActivity17.I2;
                        mainActivity17.I2 = null;
                        mainActivity17.j.post(new w1(16, mainActivity17, cif));
                        mainActivity17.L4();
                        mainActivity17.X2(false);
                    }
                    break;
                }
                break;
            default:
                MainActivity mainActivity18 = this.b;
                int i21 = mainActivity18.W2;
                int i22 = this.c;
                if (i21 != i22) {
                    mainActivity18.W2 = i22;
                    mainActivity18.q3();
                    mainActivity18.X2(false);
                }
                break;
        }
    }
}
