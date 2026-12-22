package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class if0 implements vc0, xc, sc0, rc0, lc0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ if0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // defpackage.vc0
    public void a(int i) {
        int i2;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                mainActivity.a7.m(i);
                mainActivity.a5(i);
                LiquidGlassPreviewCard liquidGlassPreviewCard = mainActivity.d8;
                if (liquidGlassPreviewCard != null) {
                    liquidGlassPreviewCard.c();
                }
                mainActivity.q3();
                break;
            case 1:
                jc0 jc0Var = mainActivity.a7;
                if (jc0Var.F == LiquidGlass$GlassMode.e) {
                    jc0Var.g(i);
                    mainActivity.J4(i);
                } else {
                    jc0Var.k(i);
                    mainActivity.P4(i);
                }
                LiquidGlassPreviewCard liquidGlassPreviewCard2 = mainActivity.d8;
                if (liquidGlassPreviewCard2 != null) {
                    liquidGlassPreviewCard2.c();
                }
                mainActivity.q3();
                break;
            case 2:
                mainActivity.a7.l(i);
                mainActivity.X4(i);
                LiquidGlassPreviewCard liquidGlassPreviewCard3 = mainActivity.d8;
                if (liquidGlassPreviewCard3 != null) {
                    liquidGlassPreviewCard3.c();
                }
                mainActivity.q3();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                mainActivity.a7.i(i);
                mainActivity.Q4(i);
                LiquidGlassPreviewCard liquidGlassPreviewCard4 = mainActivity.d8;
                if (liquidGlassPreviewCard4 != null) {
                    liquidGlassPreviewCard4.c();
                }
                mainActivity.q3();
                break;
            case 4:
                mainActivity.j8 = i;
                mainActivity.o(i);
                mainActivity.q3();
                break;
            case 5:
                mainActivity.m8 = i;
                mainActivity.p(i);
                mainActivity.q3();
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            default:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                ThreadLocal threadLocal = qf.a;
                mainActivity.w2 = Math.round(((float) (Math.pow(11.428571701049805d, Math.max(0, Math.min(100, i)) / 100.0f) * 1.399999976158142d)) * 10.0f) / 10.0f;
                mainActivity.M4();
                mainActivity.r();
                mainActivity.q3();
                break;
            case 7:
                mainActivity.n2 = ((long) i) + 150;
                mainActivity.Z4();
                mainActivity.q3();
                break;
            case 11:
                if (!mainActivity.Ea) {
                    try {
                        int i3 = mainActivity.p6;
                        if (i3 == 0) {
                            int iRound = (int) Math.round(((double) mainActivity.q6) * Math.pow(((double) Math.max(mainActivity.q6 + 1, mainActivity.r6)) / ((double) mainActivity.q6), ((double) i) / 100.0d));
                            if (iRound < 200) {
                                i2 = 5;
                            } else if (iRound < 800) {
                                i2 = 10;
                            } else {
                                i2 = iRound < 3200 ? 25 : 50;
                            }
                            mainActivity.B6 = Integer.valueOf(Math.max(mainActivity.q6, Math.min(mainActivity.r6, Math.round(iRound / i2) * i2)));
                        } else if (i3 == 1) {
                            long jA1 = mainActivity.a1();
                            double dPow = Math.pow(jA1 / mainActivity.s6, ((double) i) / 100.0d);
                            long j = mainActivity.s6;
                            mainActivity.C6 = Long.valueOf(Math.max(j, Math.min(jA1, Math.round(j * dPow))));
                        } else if (i3 == 2) {
                            int i4 = mainActivity.v6;
                            mainActivity.D6 = Math.max(i4, Math.min(mainActivity.w6, i + i4));
                        } else if (i3 != 3) {
                            if (i3 == 4) {
                                float f = mainActivity.y6;
                                if (f > 0.0f) {
                                    mainActivity.I6 = Float.valueOf(MainActivity.R((i / 100.0f) * f, 0.0f, f));
                                }
                            }
                        } else if (mainActivity.A6) {
                            mainActivity.F6 = Integer.valueOf(Math.max(2000, Math.min(10000, (i * 100) + 2000)));
                        } else if (i >= 0) {
                            ArrayList arrayList = mainActivity.z6;
                            if (i < arrayList.size()) {
                                mainActivity.E6 = ((Integer) arrayList.get(i)).intValue();
                            }
                        }
                        mainActivity.c3();
                        mainActivity.s3();
                    } catch (Exception e) {
                        Log.w("SmoothCam", "pushRequestImmediate failed: " + e.getMessage());
                        return;
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xc
    public void b(boolean z) {
        switch (this.a) {
            case 8:
                MainActivity mainActivity = this.b;
                mainActivity.D4 = z;
                mainActivity.u8.setActiveStyle(z, mainActivity.d);
                ad0.c(mainActivity.i7, mainActivity.D4, -ad0.f(mainActivity, 10.0f));
                mainActivity.q3();
                break;
            default:
                MainActivity mainActivity2 = this.b;
                mainActivity2.Z6 = z;
                mainActivity2.v8.setActiveStyle(z, mainActivity2.d);
                ad0.c(mainActivity2.v7, mainActivity2.Z6, -ad0.f(mainActivity2, 12.0f));
                if (mainActivity2.Z6) {
                    mainActivity2.Z2();
                }
                mainActivity2.q3();
                break;
        }
    }

    public void c() {
        MainActivity mainActivity = this.b;
        if (mainActivity.ta) {
            return;
        }
        mainActivity.ta = true;
        mainActivity.k.post(mainActivity.ua);
    }

    public void d(boolean z) {
        switch (this.a) {
            case 15:
                MainActivity mainActivity = this.b;
                CaptureResult.Key key = MainActivity.Gb;
                if (!mainActivity.y1()) {
                    boolean zB2 = mainActivity.B2();
                    if (ss0.j()) {
                        mainActivity.z9 = true;
                    }
                    boolean zB3 = mainActivity.B2();
                    mainActivity.R4();
                    mainActivity.O4();
                    if (z) {
                        mainActivity.q3();
                        mainActivity.e3();
                    }
                    if (zB2 != zB3) {
                        mainActivity.h4();
                        mainActivity.m4();
                    } else if (mainActivity.E3 != null) {
                        mainActivity.E3.x0 = true ^ mainActivity.q2;
                    }
                    break;
                }
                break;
            default:
                MainActivity mainActivity2 = this.b;
                CaptureResult.Key key2 = MainActivity.Gb;
                if (!mainActivity2.y1()) {
                    boolean zB4 = mainActivity2.B2();
                    if (ss0.h() || ss0.l()) {
                        mainActivity2.z9 = true;
                    }
                    boolean zB5 = mainActivity2.B2();
                    mainActivity2.N4();
                    mainActivity2.O4();
                    if (z) {
                        mainActivity2.q3();
                        mainActivity2.e3();
                    }
                    if (zB4 != zB5) {
                        mainActivity2.h4();
                        mainActivity2.m4();
                    } else if (mainActivity2.E3 != null) {
                        mainActivity2.E3.w0 = true;
                    }
                    break;
                }
                break;
        }
    }
}
