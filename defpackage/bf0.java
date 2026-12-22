package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import com.ellioxf.smoothcam.LiquidGlass$CamIconView;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.LiquidGlass$ProAudioStripView;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ bf0(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ui1 ui1Var;
        ui1 ui1Var2;
        int iD0;
        pi0 pi0Var;
        int i = 0;
        switch (this.d) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = this.e;
                mainActivity.getClass();
                try {
                    File cacheDir = mainActivity.getCacheDir();
                    File[] fileArrListFiles = cacheDir != null ? cacheDir.listFiles() : null;
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        while (i < length) {
                            File file = fileArrListFiles[i];
                            String name = file.getName();
                            if (name.startsWith("rec_tmp_") || name.startsWith("slowmo_tmp_") || name.startsWith("slowmo_out_") || name.startsWith("live_tmp_") || name.startsWith("post_stab_") || name.startsWith("heif_tmp_") || name.startsWith("rot_")) {
                                file.delete();
                            }
                            i++;
                        }
                    }
                } catch (Exception unused) {
                }
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        String[] strArr = {"%SmoothCam%"};
                        mainActivity.getContentResolver().delete(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "relative_path LIKE ? AND (_size = 0 OR is_pending = 1)", strArr);
                        mainActivity.getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "relative_path LIKE ? AND (_size = 0 OR is_pending = 1)", strArr);
                        return;
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                this.e.d4();
                return;
            case 2:
                MainActivity mainActivity2 = this.e;
                if (!mainActivity2.E9 || (ui1Var = mainActivity2.Fa) == null) {
                    return;
                }
                ui1Var.setVisibility(4);
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                MainActivity mainActivity3 = this.e;
                if (!mainActivity3.o9 || (ui1Var2 = mainActivity3.Fa) == null) {
                    return;
                }
                ui1Var2.setVisibility(4);
                return;
            case 4:
                MainActivity mainActivity4 = this.e;
                mainActivity4.sa.f();
                mu0 mu0Var = mainActivity4.sa;
                synchronized (mu0Var.j) {
                    try {
                        mu0Var.d = 0.0f;
                        mu0Var.e = 0.0f;
                        mu0Var.f = 0.0f;
                        mu0Var.g = 0.0f;
                        mu0Var.h = -54.0f;
                        for (int i2 = 0; i2 < 14; i2++) {
                            mu0Var.a[i2] = 0.0f;
                        }
                        while (i < 48) {
                            mu0Var.b[i] = 0.0f;
                            i++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if0 if0Var = mu0Var.i;
                if (if0Var != null) {
                    if0Var.c();
                    return;
                }
                return;
            case 5:
                this.e.sa.f();
                return;
            case 6:
                MainActivity mainActivity5 = this.e;
                mainActivity5.N7.setVisibility(8);
                mainActivity5.N7.setImageBitmap(null);
                return;
            case 7:
                MainActivity mainActivity6 = this.e;
                ad0.c(mainActivity6.f6, false, -ad0.f(mainActivity6, 10.0f));
                return;
            case 8:
                MainActivity mainActivity7 = this.e;
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = mainActivity7.k6;
                if (liquidGlass$LiquidGlassPanel != null) {
                    ad0.c(liquidGlass$LiquidGlassPanel, false, -ad0.f(mainActivity7, 10.0f));
                    return;
                }
                return;
            case 9:
                MainActivity mainActivity8 = this.e;
                mainActivity8.ta = false;
                LiquidGlass$ProAudioStripView liquidGlass$ProAudioStripView = mainActivity8.qa;
                if (liquidGlass$ProAudioStripView == null || mainActivity8.sa == null || liquidGlass$ProAudioStripView.getVisibility() != 0) {
                    return;
                }
                LiquidGlass$ProAudioStripView liquidGlass$ProAudioStripView2 = mainActivity8.qa;
                mu0 mu0Var2 = mainActivity8.sa;
                if (mu0Var2 == null) {
                    liquidGlass$ProAudioStripView2.getClass();
                    return;
                }
                float[] fArr = liquidGlass$ProAudioStripView2.o;
                float[] fArr2 = liquidGlass$ProAudioStripView2.p;
                float[] fArr3 = liquidGlass$ProAudioStripView2.q;
                synchronized (mu0Var2.j) {
                    if (fArr != null) {
                        try {
                            System.arraycopy(mu0Var2.a, 0, fArr, 0, Math.min(14, fArr.length));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (fArr2 != null) {
                        int iMin = Math.min(48, fArr2.length);
                        for (int i3 = 0; i3 < iMin; i3++) {
                            fArr2[i3] = mu0Var2.b[(mu0Var2.c + i3) % 48];
                        }
                    }
                    if (fArr3 != null && fArr3.length >= 5) {
                        fArr3[0] = mu0Var2.d;
                        fArr3[1] = mu0Var2.e;
                        fArr3[2] = mu0Var2.f;
                        fArr3[3] = mu0Var2.g;
                        fArr3[4] = mu0Var2.h;
                    }
                    break;
                }
                liquidGlass$ProAudioStripView2.invalidate();
                return;
            case 10:
                CaptureResult.Key key3 = MainActivity.Gb;
                this.e.E();
                return;
            case 11:
                CaptureResult.Key key4 = MainActivity.Gb;
                this.e.V();
                return;
            case 12:
                MainActivity mainActivity9 = this.e;
                if (!mainActivity9.E || mainActivity9.F4) {
                    return;
                }
                mainActivity9.E = false;
                mainActivity9.s3();
                return;
            case 13:
                MainActivity mainActivity10 = this.e;
                if (mainActivity10.n == null || mainActivity10.e0 == null || mainActivity10.y1() || mainActivity10.r1()) {
                    return;
                }
                if (mainActivity10.q2) {
                    pi0 pi0Var2 = mainActivity10.e0;
                    int i4 = mainActivity10.K2;
                    iD0 = i4 < 0 ? mainActivity10.d0(pi0Var2) : (i4 + (mainActivity10.r1() ? 0 : mainActivity10.Q)) % 360;
                } else {
                    iD0 = mainActivity10.d0(mainActivity10.e0);
                }
                if (mainActivity10.q2 && !mainActivity10.r2 && iD0 != mainActivity10.R) {
                    mainActivity10.m4();
                    return;
                } else {
                    if (mainActivity10.q2 || !mainActivity10.E5 || mainActivity10.H5 || iD0 == mainActivity10.S) {
                        return;
                    }
                    mainActivity10.m4();
                    return;
                }
            case 14:
                CaptureResult.Key key5 = MainActivity.Gb;
                this.e.O2();
                return;
            case 15:
                this.e.i0 = false;
                return;
            case 16:
                MainActivity mainActivity11 = this.e;
                if (mainActivity11.w1 || !mainActivity11.E4 || mainActivity11.n == null || (pi0Var = mainActivity11.e0) == null) {
                    return;
                }
                if (pi0Var.g && pi0Var != mainActivity11.X) {
                    Log.w("SmoothCam", "Watchdog: cam " + pi0Var.a + " produced 0 frames -> blocking SAT ID & switching to physMainCam");
                    mainActivity11.l2(pi0Var.a);
                    if (pi0Var == mainActivity11.Y) {
                        mainActivity11.Y = null;
                    }
                    if (pi0Var.a.equals(mainActivity11.K1)) {
                        mainActivity11.K1 = "";
                        mainActivity11.q3();
                    }
                    pi0 pi0Var3 = mainActivity11.X;
                    if (pi0Var3 != null && pi0Var3 != pi0Var) {
                        mainActivity11.X = pi0Var3;
                        mainActivity11.W = pi0Var3;
                        mainActivity11.x0(pi0Var3);
                        mainActivity11.h4();
                        mainActivity11.w2(pi0Var3);
                        return;
                    }
                }
                if (mainActivity11.t1 < 1) {
                    mainActivity11.t1++;
                    Log.w("SmoothCam", "Watchdog: cam " + pi0Var.a + " produced 0 frames -> retrying open once");
                    mainActivity11.h4();
                    mainActivity11.w2(pi0Var);
                    return;
                }
                return;
            case 17:
                MainActivity mainActivity12 = this.e;
                mainActivity12.Q2 = false;
                mainActivity12.P2 = SystemClock.uptimeMillis();
                mainActivity12.O2();
                return;
            case 18:
                MainActivity mainActivity13 = this.e;
                if (mainActivity13.M3 || mainActivity13.K3 || mainActivity13.H5 || mainActivity13.p3) {
                    mainActivity13.K3 = false;
                    mainActivity13.H5 = false;
                    mainActivity13.p3 = false;
                    mainActivity13.F0(-1);
                    return;
                }
                return;
            case 19:
                MainActivity mainActivity14 = this.e;
                if (mainActivity14.M4 || mainActivity14.K4 || mainActivity14.r2) {
                    return;
                }
                mainActivity14.L4 = true;
                View view = mainActivity14.j7;
                if (view == null) {
                    view = mainActivity14.k7;
                }
                yh.m(view, 1);
                mainActivity14.H4(mainActivity14.H4, mainActivity14.I4, true);
                return;
            case 20:
                MainActivity mainActivity15 = this.e;
                CaptureResult.Key key6 = MainActivity.Gb;
                mainActivity15.Y(true);
                mainActivity15.h3();
                Cif cif = mainActivity15.I2;
                if (cif != null) {
                    try {
                        cif.o();
                        break;
                    } catch (Exception unused3) {
                    }
                    mainActivity15.I2 = null;
                }
                mainActivity15.f3();
                if (mainActivity15.r != null) {
                    try {
                        mainActivity15.r.close();
                        break;
                    } catch (Exception unused4) {
                    }
                    mainActivity15.r = null;
                }
                mainActivity15.b0();
                return;
            case 21:
                this.e.Ma.setVisibility(8);
                return;
            case 22:
                MainActivity mainActivity16 = this.e;
                ad adVar = mainActivity16.n1;
                if (adVar != null) {
                    adVar.setVisibility(8);
                    mainActivity16.n1.setScaleX(1.0f);
                    mainActivity16.n1.setScaleY(1.0f);
                }
                mainActivity16.T4();
                return;
            case 23:
                MainActivity mainActivity17 = this.e;
                if (mainActivity17.F) {
                    mainActivity17.F = false;
                    if (!mainActivity17.E4 || mainActivity17.isFinishing() || mainActivity17.isDestroyed()) {
                        return;
                    }
                    mainActivity17.s3();
                    return;
                }
                return;
            case 24:
                MainActivity mainActivity18 = this.e;
                mainActivity18.i0 = false;
                ValueAnimator valueAnimator = mainActivity18.m2;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    return;
                }
                return;
            case 25:
                MainActivity mainActivity19 = this.e;
                mainActivity19.k.removeCallbacks(mainActivity19.j0);
                mainActivity19.i0 = false;
                Toast.makeText(mainActivity19, "Camera unavailable", 0).show();
                return;
            case 26:
                CaptureResult.Key key7 = MainActivity.Gb;
                this.e.e3();
                return;
            case 27:
                MainActivity mainActivity20 = this.e;
                mainActivity20.j1 = false;
                if (!mainActivity20.E4 || mainActivity20.isFinishing() || mainActivity20.isDestroyed()) {
                    mainActivity20.r2 = true;
                    mainActivity20.F4();
                    return;
                }
                mainActivity20.r2 = true;
                mainActivity20.s2 = SystemClock.uptimeMillis();
                ad0.c(mainActivity20.t7, true, -ad0.f(mainActivity20, 10.0f));
                mainActivity20.b5();
                mainActivity20.k.post(mainActivity20.tb);
                mainActivity20.Ka.setState(true, true);
                mainActivity20.W();
                mainActivity20.X();
                mainActivity20.T4();
                mainActivity20.Oa.setEnabled(false);
                mainActivity20.La.setEnabled(false);
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = mainActivity20.G7;
                if (liquidGlass$LiquidGlassPanel2 != null) {
                    liquidGlass$LiquidGlassPanel2.setEnabled(false);
                }
                LiquidGlass$CamIconView liquidGlass$CamIconView = mainActivity20.J7;
                if (liquidGlass$CamIconView != null) {
                    liquidGlass$CamIconView.setEnabled(false);
                }
                mainActivity20.Na.setEnabled(false);
                LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity20.Z8;
                if (liquidGlass$CircleIconButton != null) {
                    liquidGlass$CircleIconButton.setEnabled(false);
                }
                mainActivity20.V4();
                return;
            case 28:
                MainActivity mainActivity21 = this.e;
                mainActivity21.P8.animate().cancel();
                mainActivity21.P8.setBackgroundColor(mainActivity21.L8 ? -419430401 : -670430707);
                mainActivity21.P8.setVisibility(0);
                mainActivity21.P8.setAlpha(0.85f);
                mainActivity21.P8.animate().alpha(0.0f).setDuration(190L).withEndAction(new sf0(mainActivity21, 18)).start();
                return;
            default:
                CaptureResult.Key key8 = MainActivity.Gb;
                MainActivity mainActivity22 = this.e;
                mainActivity22.getClass();
                try {
                    View view2 = mainActivity22.l3;
                    if (view2 != null) {
                        view2.animate().cancel();
                        mainActivity22.l3.setVisibility(8);
                    }
                    if (mainActivity22.m3 != -2.0f) {
                        WindowManager.LayoutParams attributes = mainActivity22.getWindow().getAttributes();
                        attributes.screenBrightness = mainActivity22.m3;
                        mainActivity22.getWindow().setAttributes(attributes);
                        mainActivity22.m3 = -2.0f;
                        return;
                    }
                    return;
                } catch (Exception unused5) {
                    return;
                }
        }
    }
}
