package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ int f;
    public final /* synthetic */ pi0 g;

    public /* synthetic */ pf0(MainActivity mainActivity, int i, pi0 pi0Var, int i2) {
        this.d = i2;
        this.e = mainActivity;
        this.f = i;
        this.g = pi0Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:145:0x0291 A[Catch: Exception -> 0x00bd, TRY_ENTER, TryCatch #4 {Exception -> 0x00bd, blocks: (B:40:0x009e, B:42:0x00ae, B:44:0x00b2, B:49:0x00c0, B:51:0x00c9, B:55:0x00e3, B:56:0x00f1, B:58:0x0135, B:70:0x0170, B:73:0x017c, B:75:0x0182, B:77:0x018e, B:78:0x0192, B:80:0x019e, B:84:0x01a7, B:95:0x01d4, B:103:0x01e9, B:113:0x0204, B:142:0x0261, B:145:0x0291, B:147:0x0299, B:150:0x02ab, B:152:0x02b3, B:156:0x02c0, B:158:0x02c6, B:164:0x037c, B:159:0x02f9, B:160:0x0323, B:162:0x0354, B:163:0x0373, B:50:0x00c7), top: B:195:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0298  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ab A[Catch: Exception -> 0x00bd, TRY_ENTER, TryCatch #4 {Exception -> 0x00bd, blocks: (B:40:0x009e, B:42:0x00ae, B:44:0x00b2, B:49:0x00c0, B:51:0x00c9, B:55:0x00e3, B:56:0x00f1, B:58:0x0135, B:70:0x0170, B:73:0x017c, B:75:0x0182, B:77:0x018e, B:78:0x0192, B:80:0x019e, B:84:0x01a7, B:95:0x01d4, B:103:0x01e9, B:113:0x0204, B:142:0x0261, B:145:0x0291, B:147:0x0299, B:150:0x02ab, B:152:0x02b3, B:156:0x02c0, B:158:0x02c6, B:164:0x037c, B:159:0x02f9, B:160:0x0323, B:162:0x0354, B:163:0x0373, B:50:0x00c7), top: B:195:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:162:0x0354 A[Catch: Exception -> 0x00bd, TryCatch #4 {Exception -> 0x00bd, blocks: (B:40:0x009e, B:42:0x00ae, B:44:0x00b2, B:49:0x00c0, B:51:0x00c9, B:55:0x00e3, B:56:0x00f1, B:58:0x0135, B:70:0x0170, B:73:0x017c, B:75:0x0182, B:77:0x018e, B:78:0x0192, B:80:0x019e, B:84:0x01a7, B:95:0x01d4, B:103:0x01e9, B:113:0x0204, B:142:0x0261, B:145:0x0291, B:147:0x0299, B:150:0x02ab, B:152:0x02b3, B:156:0x02c0, B:158:0x02c6, B:164:0x037c, B:159:0x02f9, B:160:0x0323, B:162:0x0354, B:163:0x0373, B:50:0x00c7), top: B:195:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x016f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Instruction removed from duplicated block: B:162:0x0354, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        CameraCharacteristics cameraCharacteristics;
        boolean z5;
        String str;
        String lowerCase;
        boolean zW1;
        CameraCharacteristics cameraCharacteristics2;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                int i = this.f;
                pi0 pi0Var = this.g;
                if (i == mainActivity.L.get() && mainActivity.E4 && mainActivity.n == null && mainActivity.e0 == pi0Var) {
                    mainActivity.v1 = "openTimeout:id" + pi0Var.a;
                    Log.w("SmoothCam", "Camera open timeout: " + mainActivity.v1);
                    mainActivity.W2(pi0Var);
                    break;
                }
                break;
            case 1:
                MainActivity mainActivity2 = this.e;
                int i2 = this.f;
                pi0 pi0Var2 = this.g;
                if (i2 == mainActivity2.L.get() && mainActivity2.E4 && !mainActivity2.isFinishing() && !mainActivity2.isDestroyed()) {
                    if (mainActivity2.n == null || pi0Var2 != null) {
                        if (mainActivity2.V.isEmpty()) {
                            mainActivity2.M2();
                        }
                        if (pi0Var2 == null && (!mainActivity2.h2 || (pi0Var2 = mainActivity2.d0) == null)) {
                            pi0Var2 = mainActivity2.W;
                        }
                        if (pi0Var2 == null) {
                            mainActivity2.v1 = "no_camera_available";
                            mainActivity2.k.post(new bf0(mainActivity2, 25));
                            break;
                        } else {
                            mainActivity2.Y(false);
                            if (i2 == mainActivity2.L.get() && mainActivity2.E4) {
                                mainActivity2.e0 = pi0Var2;
                                mainActivity2.G1 = 0;
                                try {
                                    CameraCharacteristics cameraCharacteristics3 = mainActivity2.h.getCameraCharacteristics(pi0Var2.a);
                                    mainActivity2.q = cameraCharacteristics3;
                                    float fMax = (pi0Var2 != mainActivity2.W || (mainActivity2.Z == null && !mainActivity2.E1.contains(pi0Var2.a))) ? pi0Var2.e : Math.max(1.0f, pi0Var2.e);
                                    mainActivity2.i2 = fMax;
                                    float f = pi0Var2.f;
                                    mainActivity2.j2 = f;
                                    float fR = MainActivity.R(1.0f, fMax, f);
                                    mainActivity2.k2 = fR;
                                    cd cdVar = mainActivity2.f;
                                    String str2 = pi0Var2.a;
                                    boolean z6 = pi0Var2.b == 0;
                                    float f2 = mainActivity2.i2;
                                    float f3 = mainActivity2.j2;
                                    cdVar.getClass();
                                    g60.v(str2, "cameraId");
                                    p71 p71Var = cdVar.a;
                                    while (true) {
                                        Object value = p71Var.getValue();
                                        float f4 = f3;
                                        float f5 = f2;
                                        String str3 = str2;
                                        if (p71Var.i(value, bd.a((bd) value, null, str2, z6, vn0.m(fR, f2, f3), f5, f4, false, 0L, 0, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134217665))) {
                                            mainActivity2.N2 = false;
                                            mainActivity2.O2 = null;
                                            if (Build.VERSION.SDK_INT >= 30) {
                                                try {
                                                    Range range = (Range) cameraCharacteristics3.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
                                                    if (range == null || ((Float) range.getUpper()).floatValue() <= ((Float) range.getLower()).floatValue() + 0.05f) {
                                                        z = true;
                                                    } else {
                                                        z = true;
                                                        try {
                                                            mainActivity2.N2 = true;
                                                            mainActivity2.O2 = range;
                                                            break;
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                } catch (Exception unused2) {
                                                }
                                            } else {
                                                z = true;
                                            }
                                            int[] iArr = (int[]) cameraCharacteristics3.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                                            mainActivity2.X6 = iArr != null ? MainActivity.E1(iArr) : "-";
                                            int[] iArr2 = (int[]) cameraCharacteristics3.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                                            mainActivity2.Y6 = iArr2 != null ? MainActivity.E1(iArr2) : "-";
                                            Boolean bool = (Boolean) cameraCharacteristics3.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                                            mainActivity2.n3 = (bool == null || !bool.booleanValue()) ? false : z;
                                            mainActivity2.y4 = MainActivity.q0(18, (int[]) cameraCharacteristics3.get(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES));
                                            if (Build.VERSION.SDK_INT >= 33) {
                                                try {
                                                    if (yi0.u(cameraCharacteristics3) && yh.i() > 0 && yh.o()) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                } catch (Throwable unused3) {
                                                }
                                            } else {
                                                z2 = false;
                                            }
                                            mainActivity2.q0 = z2;
                                            if (Build.VERSION.SDK_INT >= 33) {
                                                try {
                                                    if (!yi0.u(cameraCharacteristics3) || yh.i() <= 0) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = z;
                                                    }
                                                } catch (Throwable unused4) {
                                                }
                                            } else {
                                                z3 = false;
                                            }
                                            mainActivity2.d1 = z3;
                                            try {
                                                int[] iArr3 = (int[]) cameraCharacteristics3.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                                                if (iArr3 == null) {
                                                    z4 = false;
                                                } else {
                                                    int length = iArr3.length;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 >= length) {
                                                            z4 = false;
                                                        } else if (iArr3[i3] == z) {
                                                            z4 = z;
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable unused5) {
                                            }
                                            mainActivity2.e1 = z4;
                                            try {
                                                if (Build.VERSION.SDK_INT < 31 || !g60.P(cameraCharacteristics3)) {
                                                    Size[] sizeArrK = yh.k(cameraCharacteristics3);
                                                    if (sizeArrK != null && sizeArrK.length >= 2) {
                                                        int length2 = sizeArrK.length;
                                                        long j = 0;
                                                        int i4 = 0;
                                                        boolean z7 = false;
                                                        while (i4 < length2) {
                                                            Size size = sizeArrK[i4];
                                                            CameraCharacteristics cameraCharacteristics4 = cameraCharacteristics3;
                                                            long width = ((long) size.getWidth()) * ((long) size.getHeight());
                                                            if (width > j) {
                                                                j = width;
                                                            }
                                                            if (width >= 8000000 && width <= 16500000) {
                                                                z7 = z;
                                                            }
                                                            i4++;
                                                            cameraCharacteristics3 = cameraCharacteristics4;
                                                        }
                                                        cameraCharacteristics = cameraCharacteristics3;
                                                        if (j < 20000000 || !z7) {
                                                        }
                                                        mainActivity2.f1 = z5;
                                                        mainActivity2.g1 = yh.l(cameraCharacteristics);
                                                        mainActivity2.h1 = yh.j(mainActivity2.g1);
                                                        mainActivity2.b1 = false;
                                                        mainActivity2.c1 = false;
                                                        mainActivity2.k.post(new bf0(mainActivity2, 26));
                                                        mainActivity2.T6 = null;
                                                        mainActivity2.U6 = null;
                                                        mainActivity2.V6 = "n/a";
                                                        str = Build.MANUFACTURER;
                                                        if (str != null) {
                                                            lowerCase = str.toLowerCase(Locale.US);
                                                        } else {
                                                            lowerCase = "";
                                                        }
                                                        zW1 = MainActivity.w1(cameraCharacteristics);
                                                        if (!lowerCase.contains("xiaomi") || lowerCase.contains("poco") || lowerCase.contains("redmi")) {
                                                            cameraCharacteristics2 = cameraCharacteristics;
                                                            StringBuilder sb = new StringBuilder();
                                                            sb.append("Xiaomi prevEIS=");
                                                            sb.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.previewSupported"));
                                                            sb.append(" 60fpsEIS=");
                                                            sb.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.60fpsSupported"));
                                                            sb.append(" zoomEIS=");
                                                            sb.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.PreviewZoomEIS"));
                                                            sb.append(zW1 ? " mtkEIS=" + MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode") + " recState=" + MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates") : "");
                                                            mainActivity2.W6 = sb.toString();
                                                        } else if (!zW1 || MainActivity.B1(cameraCharacteristics)) {
                                                            cameraCharacteristics2 = cameraCharacteristics;
                                                            mainActivity2.W6 = "anti=" + MainActivity.R2(cameraCharacteristics2, "com.transsion.availantivideoMode") + " zoomEis=" + MainActivity.R2(cameraCharacteristics2, "com.transsion.availableZoomEis");
                                                        } else {
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append("MTK eismode=");
                                                            cameraCharacteristics2 = cameraCharacteristics;
                                                            sb2.append(MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode"));
                                                            sb2.append(" prevEIS=");
                                                            sb2.append(MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.previeweis"));
                                                            sb2.append(" recState=");
                                                            sb2.append(MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates"));
                                                            mainActivity2.W6 = sb2.toString();
                                                        }
                                                        mainActivity2.y0(cameraCharacteristics2);
                                                        mainActivity2.v0(cameraCharacteristics2);
                                                        mainActivity2.z0(cameraCharacteristics2);
                                                        mainActivity2.w0(cameraCharacteristics2);
                                                        mainActivity2.j.postDelayed(new pf0(mainActivity2, i2, pi0Var2, 0), 3500L);
                                                        mainActivity2.h.openCamera(pi0Var2.a, new wh0(mainActivity2, pi0Var2, i2), mainActivity2.j);
                                                    } else {
                                                        cameraCharacteristics = cameraCharacteristics3;
                                                    }
                                                    z5 = false;
                                                    mainActivity2.f1 = z5;
                                                    mainActivity2.g1 = yh.l(cameraCharacteristics);
                                                    mainActivity2.h1 = yh.j(mainActivity2.g1);
                                                    mainActivity2.b1 = false;
                                                    mainActivity2.c1 = false;
                                                    mainActivity2.k.post(new bf0(mainActivity2, 26));
                                                    mainActivity2.T6 = null;
                                                    mainActivity2.U6 = null;
                                                    mainActivity2.V6 = "n/a";
                                                    str = Build.MANUFACTURER;
                                                    if (str != null) {
                                                        lowerCase = str.toLowerCase(Locale.US);
                                                    } else {
                                                        lowerCase = "";
                                                    }
                                                    zW1 = MainActivity.w1(cameraCharacteristics);
                                                    if (lowerCase.contains("xiaomi")) {
                                                        cameraCharacteristics2 = cameraCharacteristics;
                                                        StringBuilder sb3 = new StringBuilder();
                                                        sb3.append("Xiaomi prevEIS=");
                                                        sb3.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.previewSupported"));
                                                        sb3.append(" 60fpsEIS=");
                                                        sb3.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.60fpsSupported"));
                                                        sb3.append(" zoomEIS=");
                                                        sb3.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.PreviewZoomEIS"));
                                                        if (zW1) {
                                                        }
                                                        sb3.append(zW1 ? " mtkEIS=" + MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode") + " recState=" + MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates") : "");
                                                        mainActivity2.W6 = sb3.toString();
                                                    } else {
                                                        cameraCharacteristics2 = cameraCharacteristics;
                                                        StringBuilder sb4 = new StringBuilder();
                                                        sb4.append("Xiaomi prevEIS=");
                                                        sb4.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.previewSupported"));
                                                        sb4.append(" 60fpsEIS=");
                                                        sb4.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.60fpsSupported"));
                                                        sb4.append(" zoomEIS=");
                                                        sb4.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.PreviewZoomEIS"));
                                                        if (zW1) {
                                                        }
                                                        sb4.append(zW1 ? " mtkEIS=" + MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode") + " recState=" + MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates") : "");
                                                        mainActivity2.W6 = sb4.toString();
                                                    }
                                                    mainActivity2.y0(cameraCharacteristics2);
                                                    mainActivity2.v0(cameraCharacteristics2);
                                                    mainActivity2.z0(cameraCharacteristics2);
                                                    mainActivity2.w0(cameraCharacteristics2);
                                                    mainActivity2.j.postDelayed(new pf0(mainActivity2, i2, pi0Var2, 0), 3500L);
                                                    mainActivity2.h.openCamera(pi0Var2.a, new wh0(mainActivity2, pi0Var2, i2), mainActivity2.j);
                                                } else {
                                                    cameraCharacteristics = cameraCharacteristics3;
                                                }
                                                z5 = z;
                                                break;
                                            } catch (Throwable unused6) {
                                            }
                                            mainActivity2.f1 = z5;
                                            mainActivity2.g1 = yh.l(cameraCharacteristics);
                                            mainActivity2.h1 = yh.j(mainActivity2.g1);
                                            mainActivity2.b1 = false;
                                            mainActivity2.c1 = false;
                                            mainActivity2.k.post(new bf0(mainActivity2, 26));
                                            mainActivity2.T6 = null;
                                            mainActivity2.U6 = null;
                                            mainActivity2.V6 = "n/a";
                                            str = Build.MANUFACTURER;
                                            if (str != null) {
                                                lowerCase = str.toLowerCase(Locale.US);
                                            } else {
                                                lowerCase = "";
                                            }
                                            zW1 = MainActivity.w1(cameraCharacteristics);
                                            if (lowerCase.contains("xiaomi")) {
                                                cameraCharacteristics2 = cameraCharacteristics;
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append("Xiaomi prevEIS=");
                                                sb5.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.previewSupported"));
                                                sb5.append(" 60fpsEIS=");
                                                sb5.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.60fpsSupported"));
                                                sb5.append(" zoomEIS=");
                                                sb5.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.PreviewZoomEIS"));
                                                if (zW1) {
                                                }
                                                sb5.append(zW1 ? " mtkEIS=" + MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode") + " recState=" + MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates") : "");
                                                mainActivity2.W6 = sb5.toString();
                                            } else {
                                                cameraCharacteristics2 = cameraCharacteristics;
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append("Xiaomi prevEIS=");
                                                sb6.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.previewSupported"));
                                                sb6.append(" 60fpsEIS=");
                                                sb6.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.60fpsSupported"));
                                                sb6.append(" zoomEIS=");
                                                sb6.append(MainActivity.Q2(cameraCharacteristics2, "xiaomi.capabilities.videoStabilization.PreviewZoomEIS"));
                                                if (zW1) {
                                                }
                                                sb6.append(zW1 ? " mtkEIS=" + MainActivity.i1(cameraCharacteristics2, "com.mediatek.eisfeature.eismode") + " recState=" + MainActivity.R2(cameraCharacteristics2, "com.mediatek.streamingfeature.availableRecordStates") : "");
                                                mainActivity2.W6 = sb6.toString();
                                            }
                                            mainActivity2.y0(cameraCharacteristics2);
                                            mainActivity2.v0(cameraCharacteristics2);
                                            mainActivity2.z0(cameraCharacteristics2);
                                            mainActivity2.w0(cameraCharacteristics2);
                                            mainActivity2.j.postDelayed(new pf0(mainActivity2, i2, pi0Var2, 0), 3500L);
                                            mainActivity2.h.openCamera(pi0Var2.a, new wh0(mainActivity2, pi0Var2, i2), mainActivity2.j);
                                        } else {
                                            str2 = str3;
                                            f3 = f4;
                                            f2 = f5;
                                        }
                                    }
                                } catch (Exception e) {
                                    if (mainActivity2.W2(pi0Var2)) {
                                        return;
                                    }
                                    mainActivity2.k.post(new qf0(mainActivity2, e, 0));
                                    return;
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                MainActivity mainActivity3 = this.e;
                mainActivity3.a7.D = false;
                mainActivity3.V();
                mainActivity3.r3(this.g, ((long) this.f) * 450);
                break;
            default:
                MainActivity mainActivity4 = this.e;
                mainActivity4.a7.D = false;
                mainActivity4.V();
                mainActivity4.r3(this.g, ((long) this.f) * 450);
                break;
        }
    }

    public /* synthetic */ pf0(MainActivity mainActivity, pi0 pi0Var, int i, int i2) {
        this.d = i2;
        this.e = mainActivity;
        this.g = pi0Var;
        this.f = i;
    }
}
