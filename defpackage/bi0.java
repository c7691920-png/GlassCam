package defpackage;

import android.content.SharedPreferences;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class bi0 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ CaptureRequest.Builder b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ CameraCharacteristics e;
    public final /* synthetic */ pi0 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ StreamConfigurationMap h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ MainActivity n;

    public bi0(MainActivity mainActivity, int i, CaptureRequest.Builder builder, boolean z, int i2, CameraCharacteristics cameraCharacteristics, pi0 pi0Var, boolean z2, StreamConfigurationMap streamConfigurationMap, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.n = mainActivity;
        this.a = i;
        this.b = builder;
        this.c = z;
        this.d = i2;
        this.e = cameraCharacteristics;
        this.f = pi0Var;
        this.g = z2;
        this.h = streamConfigurationMap;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = z6;
        this.m = z7;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        Handler handler = this.n.k;
        final boolean z = this.m;
        final boolean z2 = this.g;
        final int i = this.a;
        final pi0 pi0Var = this.f;
        final boolean z3 = this.i;
        final int i2 = this.d;
        final boolean z4 = this.j;
        final boolean z5 = this.k;
        final boolean z6 = this.c;
        final boolean z7 = this.l;
        handler.post(new Runnable() { // from class: xh0
            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                si0 si0Var;
                si0 si0Var2;
                si0 si0Var3;
                si0 si0Var4;
                bi0 bi0Var = this.d;
                int i4 = i;
                pi0 pi0Var2 = pi0Var;
                boolean z8 = z3;
                int i5 = i2;
                boolean z9 = z4;
                boolean z10 = z5;
                boolean z11 = z6;
                boolean z12 = z7;
                boolean z13 = z;
                boolean z14 = z2;
                MainActivity mainActivity = bi0Var.n;
                mainActivity.k.removeCallbacks(mainActivity.j0);
                bi0Var.n.i0 = false;
                if (i4 == bi0Var.n.K && bi0Var.n.e0 == pi0Var2) {
                    MainActivity mainActivity2 = bi0Var.n;
                    mainActivity2.a7.D = false;
                    qi0 qi0VarF = mainActivity2.f();
                    MainActivity mainActivity3 = bi0Var.n;
                    boolean z15 = mainActivity3.q2;
                    if (z15 && qi0VarF == null && z8) {
                        mainActivity3.c4 = true;
                        bi0Var.n.b4 = false;
                        bi0Var.n.e4 = false;
                        bi0Var.n.m4();
                        return;
                    }
                    if (z15 && qi0VarF == null && mainActivity3.N6 >= 50 && !mainActivity3.d4 && (!bi0Var.n.i4.isEmpty() || !bi0Var.n.j4.isEmpty())) {
                        bi0Var.n.d4 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity4 = bi0Var.n;
                    boolean z16 = mainActivity4.q2;
                    if (z16 && qi0VarF == null && mainActivity4.N6 >= 50 && !mainActivity4.a4) {
                        mainActivity4.a4 = true;
                        mainActivity4.m4();
                        return;
                    }
                    if (z16 && qi0VarF == null && (si0Var3 = mainActivity4.M6) != null && !si0Var3.e) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(bi0Var.n.M6.b);
                        sb.append(" ");
                        String strO = z1.o(sb, bi0Var.n.N6, "fps");
                        MainActivity mainActivity5 = bi0Var.n;
                        List list = (List) mainActivity5.J6.get(mainActivity5.K6);
                        if (list != null) {
                            Iterator it = list.iterator();
                            si0Var4 = null;
                            while (it.hasNext()) {
                                si0 si0Var5 = (si0) it.next();
                                Iterator it2 = it;
                                if (si0Var5.e) {
                                    si0Var4 = si0Var5;
                                }
                                it = it2;
                            }
                        } else {
                            si0Var4 = null;
                        }
                        if (si0Var4 == null && bi0Var.n.J6.containsKey("16:9")) {
                            Iterator it3 = ((List) bi0Var.n.J6.get("16:9")).iterator();
                            while (it3.hasNext()) {
                                si0 si0Var6 = (si0) it3.next();
                                Iterator it4 = it3;
                                if (si0Var6.e) {
                                    si0Var4 = si0Var6;
                                }
                                it3 = it4;
                            }
                        }
                        if (si0Var4 != null) {
                            MainActivity mainActivity6 = bi0Var.n;
                            if (si0Var4 != mainActivity6.M6) {
                                mainActivity6.K6 = si0Var4.a;
                                mainActivity6.M6 = si0Var4;
                                if (!si0Var4.f && mainActivity6.N6 >= 60) {
                                    mainActivity6.N6 = 30;
                                }
                                mainActivity6.T();
                                bi0Var.n.e3();
                                MainActivity mainActivity7 = bi0Var.n;
                                String str = mainActivity7.s4;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(si0Var4.b);
                                sb2.append(" ");
                                Toast.makeText(mainActivity7, r7.b("vid_fallback_hw_fmt", strO, str, z1.o(sb2, bi0Var.n.N6, "fps")), 1).show();
                                bi0Var.n.m4();
                                return;
                            }
                        }
                    }
                    MainActivity mainActivity8 = bi0Var.n;
                    if (mainActivity8.q2 && !mainActivity8.Z3 && (qi0VarF != null || mainActivity8.N6 > 30)) {
                        mainActivity8.Z3 = true;
                        boolean z17 = qi0VarF != null;
                        if (z17) {
                            mainActivity8.V8 = false;
                        }
                        mainActivity8.N6 = 30;
                        mainActivity8.T();
                        bi0Var.n.e3();
                        bi0Var.n.Y4();
                        MainActivity mainActivity9 = bi0Var.n;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(z17 ? "Slow-mo" : "60 fps");
                        sb3.append(" tidak didukung kombinasi ini (Maks HW: ");
                        sb3.append(bi0Var.n.s4);
                        sb3.append("), kembali ke 30 fps");
                        Toast.makeText(mainActivity9, sb3.toString(), 1).show();
                        bi0Var.n.m4();
                        return;
                    }
                    if (i5 != 0 && mainActivity8.w3 >= 0 && !mainActivity8.x3) {
                        mainActivity8.x3 = true;
                        Toast.makeText(mainActivity8, "EIS Session ID 0x" + Integer.toHexString(i5).toUpperCase(Locale.US) + " rejected -> Auto (0x0)", 0).show();
                        bi0Var.n.m4();
                        return;
                    }
                    if (z9 && !mainActivity8.o0) {
                        bi0Var.n.o0 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    if (z10 && !bi0Var.n.g0) {
                        bi0Var.n.g0 = true;
                        if (bi0Var.n.w4()) {
                            return;
                        }
                        bi0Var.n.m4();
                        return;
                    }
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 33) {
                        MainActivity mainActivity10 = bi0Var.n;
                        if (mainActivity10.q2 && !z11 && !mainActivity10.k0) {
                            bi0Var.n.k0 = true;
                            bi0Var.n.m4();
                            return;
                        }
                    }
                    MainActivity mainActivity11 = bi0Var.n;
                    if (mainActivity11.q2 && !mainActivity11.l0 && (bi0Var.n.q3 != 0 || bi0Var.n.t2 < 2)) {
                        bi0Var.n.l0 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity12 = bi0Var.n;
                    if (mainActivity12.q2 && z12 && !mainActivity12.p0) {
                        bi0Var.n.p0 = true;
                        bi0Var.n.k.post(new yh0(bi0Var, 0));
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity13 = bi0Var.n;
                    if (mainActivity13.q2 && z13 && !mainActivity13.b1) {
                        bi0Var.n.b1 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity14 = bi0Var.n;
                    if (!mainActivity14.q2 && !mainActivity14.u0 && !mainActivity14.c1) {
                        bi0Var.n.c1 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity15 = bi0Var.n;
                    if (!mainActivity15.q2 && mainActivity15.E5 && !mainActivity15.r1) {
                        bi0Var.n.r1 = true;
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity16 = bi0Var.n;
                    if (!mainActivity16.q2 && mainActivity16.s != null && !mainActivity16.t) {
                        bi0Var.n.t = true;
                        bi0Var.n.k.post(new yh0(bi0Var, 1));
                        bi0Var.n.m4();
                        return;
                    }
                    if (z14 && !bi0Var.n.m0) {
                        bi0Var.n.m0 = true;
                        MainActivity mainActivity17 = bi0Var.n;
                        mainActivity17.getClass();
                        try {
                            SharedPreferences sharedPreferences = mainActivity17.getSharedPreferences("smoothcam_prefs", 0);
                            String str2 = "pipe_fail_v82_" + i6;
                            sharedPreferences.edit().putInt(str2, sharedPreferences.getInt(str2, 0) + 1).apply();
                        } catch (Exception unused) {
                        }
                        MainActivity mainActivity18 = bi0Var.n;
                        if (mainActivity18.q2 && (mainActivity18.K1() || bi0Var.n.n())) {
                            bi0Var.n.k.post(new yh0(bi0Var, 2));
                        }
                        bi0Var.n.m4();
                        return;
                    }
                    if (!bi0Var.n.n0) {
                        bi0Var.n.n0 = true;
                        bi0Var.n.k0 = true;
                        bi0Var.n.v1 = "cfgFail->legacy";
                        bi0Var.n.m4();
                        return;
                    }
                    MainActivity mainActivity19 = bi0Var.n;
                    if (mainActivity19.q2 && (si0Var = mainActivity19.M6) != null && Math.min(si0Var.c.getWidth(), bi0Var.n.M6.c.getHeight()) > 720) {
                        MainActivity mainActivity20 = bi0Var.n;
                        List<si0> list2 = (List) mainActivity20.J6.get(mainActivity20.K6);
                        if (list2 != null) {
                            int iMin = Math.min(bi0Var.n.M6.c.getWidth(), bi0Var.n.M6.c.getHeight());
                            si0Var2 = null;
                            for (si0 si0Var7 : list2) {
                                int iMin2 = Math.min(si0Var7.c.getWidth(), si0Var7.c.getHeight());
                                if (iMin2 < iMin && (si0Var2 == null || iMin2 > Math.min(si0Var2.c.getWidth(), si0Var2.c.getHeight()))) {
                                    si0Var2 = si0Var7;
                                }
                            }
                        } else {
                            si0Var2 = null;
                        }
                        if (si0Var2 != null) {
                            MainActivity mainActivity21 = bi0Var.n;
                            mainActivity21.M6 = si0Var2;
                            if (!si0Var2.d.contains(Integer.valueOf(mainActivity21.N6))) {
                                MainActivity mainActivity22 = bi0Var.n;
                                mainActivity22.N6 = mainActivity22.M6.d.contains(30) ? 30 : ((Integer) bi0Var.n.M6.d.get(0)).intValue();
                            }
                            bi0Var.n.T();
                            bi0Var.n.e3();
                            bi0Var.n.m4();
                            return;
                        }
                    }
                    if (pi0Var2 != null) {
                        MainActivity mainActivity23 = bi0Var.n;
                        if (((pi0Var2 == mainActivity23.W && pi0Var2.g && pi0Var2 != mainActivity23.X) || pi0Var2 == mainActivity23.Z) && !mainActivity23.f0) {
                            if (!mainActivity23.q2 || pi0Var2 != mainActivity23.Y || mainActivity23.g0) {
                                bi0Var.n.W2(pi0Var2);
                                return;
                            }
                            bi0Var.n.g0 = true;
                            if (bi0Var.n.w4()) {
                                return;
                            }
                            bi0Var.n.m4();
                            return;
                        }
                    }
                    if (bi0Var.n.gb || bi0Var.n.eb) {
                        i3 = 0;
                        bi0Var.n.c(false);
                    } else {
                        i3 = 0;
                    }
                    Toast.makeText(bi0Var.n, "Session gagal (coba turunkan FPS/resolusi atau EIS: OFF)", i3).show();
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        boolean z;
        final boolean z2;
        pi0 pi0Var;
        if (this.a != this.n.K) {
            try {
                cameraCaptureSession.close();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.n.o = cameraCaptureSession;
        this.n.p = this.b;
        this.n.W3 = this.c;
        MainActivity mainActivity = this.n;
        mainActivity.Z3 = false;
        mainActivity.f0 = false;
        mainActivity.s1 = 0;
        this.n.k.post(new yh0(this, 3));
        this.n.O2();
        final sv0 sv0Var = this.n.E3;
        final int i = this.n.q3;
        final int i2 = this.d;
        if (this.n.q2 && !this.c && MainActivity.B1(this.e)) {
            MainActivity mainActivity2 = this.n;
            CameraCharacteristics cameraCharacteristics = this.e;
            mainActivity2.getClass();
            if (!MainActivity.k1(cameraCharacteristics) || (pi0Var = this.f) == null || this.n.t3.contains(pi0Var.a)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        MainActivity mainActivity3 = this.n;
        if (mainActivity3.q2 && !this.c && mainActivity3.t2 < 2 && !mainActivity3.l0 && (i != 0 || z || i2 != 0)) {
            final MainActivity mainActivity4 = this.n;
            final int i3 = this.a;
            final pi0 pi0Var2 = this.f;
            final CameraCharacteristics cameraCharacteristics2 = this.e;
            final boolean z3 = z;
            mainActivity4.k.postDelayed(new Runnable() { // from class: gh0
                /* JADX WARN: Code restructure failed: missing block: B:70:0x011b, code lost:
                
                    if (r19 < 18) goto L71;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        Method dump skipped, instruction units count: 484
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gh0.run():void");
                }
            }, 450L);
            final MainActivity mainActivity5 = this.n;
            final int i4 = this.a;
            final pi0 pi0Var3 = this.f;
            final CameraCharacteristics cameraCharacteristics3 = this.e;
            final boolean z4 = z;
            mainActivity5.k.postDelayed(new Runnable() { // from class: gh0
                /* JADX WARN: Code restructure failed: missing block: B:70:0x011b, code lost:
                
                    if (r19 < 18) goto L71;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        Method dump skipped, instruction units count: 484
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gh0.run():void");
                }
            }, 1150L);
        }
        Handler handler = this.n.j;
        final int i5 = this.a;
        final pi0 pi0Var4 = this.f;
        final boolean z5 = z;
        handler.postDelayed(new Runnable() { // from class: zh0
            @Override // java.lang.Runnable
            public final void run() {
                bi0 bi0Var = this.d;
                int i6 = i5;
                pi0 pi0Var5 = pi0Var4;
                sv0 sv0Var2 = sv0Var;
                int i7 = i2;
                int i8 = i;
                boolean z6 = z5;
                if (i6 == bi0Var.n.K && bi0Var.n.E4 && !bi0Var.n.r2 && bi0Var.n.e0 == pi0Var5) {
                    boolean z7 = sv0Var2 != null && sv0Var2 == bi0Var.n.E3 && sv0Var2.N3 == 0;
                    if (bi0Var.n.u1 <= 0 || z7) {
                        MainActivity mainActivity6 = bi0Var.n;
                        StringBuilder sb = new StringBuilder("0frames:id");
                        sb.append(pi0Var5 != null ? pi0Var5.a : "?");
                        sb.append(" pipe=");
                        sb.append(sv0Var2 != null);
                        sb.append(" legacy=");
                        sb.append(bi0Var.n.n0);
                        mainActivity6.v1 = sb.toString();
                        Log.w("SmoothCam", "Watchdog: " + bi0Var.n.v1);
                        if (sv0Var2 != null && !bi0Var.n.m0) {
                            bi0Var.n.m0 = true;
                            bi0Var.n.m4();
                            return;
                        }
                        MainActivity mainActivity7 = bi0Var.n;
                        if (!mainActivity7.q2 && mainActivity7.E5 && !mainActivity7.r1) {
                            bi0Var.n.r1 = true;
                            bi0Var.n.m4();
                            return;
                        }
                        MainActivity mainActivity8 = bi0Var.n;
                        boolean z8 = mainActivity8.q2;
                        if (z8 && i7 != 0 && !mainActivity8.x3) {
                            mainActivity8.x3 = true;
                            mainActivity8.m4();
                            return;
                        }
                        if (z8 && ((i8 != 0 || z6) && !mainActivity8.l0)) {
                            if (z6 && pi0Var5 != null) {
                                bi0Var.n.t3.add(pi0Var5.a);
                            }
                            bi0Var.n.l0 = true;
                            bi0Var.n.m4();
                            return;
                        }
                        if (!bi0Var.n.n0) {
                            bi0Var.n.n0 = true;
                            bi0Var.n.k0 = true;
                            bi0Var.n.m4();
                            return;
                        }
                        if (pi0Var5 != null) {
                            MainActivity mainActivity9 = bi0Var.n;
                            if (pi0Var5 == mainActivity9.W && pi0Var5 != mainActivity9.X && (pi0Var5.g || !mainActivity9.F1.contains(pi0Var5.a))) {
                                bi0Var.n.W2(pi0Var5);
                                return;
                            }
                        }
                        if (bi0Var.n.s1 < 3) {
                            bi0Var.n.s1++;
                            bi0Var.n.w2(pi0Var5);
                        }
                    }
                }
            }
        }, 1850L);
        MainActivity mainActivity6 = this.n;
        if (mainActivity6.q2 && !this.c && !this.g && mainActivity6.N6 >= 50 && mainActivity6.M6 != null && !mainActivity6.W8) {
            if (mainActivity6.c4 || this.n.b4) {
                z2 = false;
            } else if (MainActivity.O0(this.e, this.h, this.n.M6.c, true) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            Handler handler2 = this.n.j;
            final int i6 = this.a;
            final pi0 pi0Var5 = this.f;
            handler2.postDelayed(new Runnable() { // from class: ai0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity mainActivity7;
                    pi0 pi0Var6;
                    bi0 bi0Var = this.d;
                    int i7 = i6;
                    pi0 pi0Var7 = pi0Var5;
                    boolean z6 = z2;
                    if (i7 == bi0Var.n.K && bi0Var.n.E4 && !bi0Var.n.r2 && bi0Var.n.e0 == pi0Var7) {
                        MainActivity mainActivity8 = bi0Var.n;
                        if (mainActivity8.q2 && mainActivity8.N6 >= 50 && !mainActivity8.W3) {
                            float f = bi0Var.n.m4;
                            if (f <= 5.0f || f >= 44.0f) {
                                return;
                            }
                            Log.w("SmoothCam", "60fps HAL watchdog: measured " + f + "fps in SESSION_REGULAR -> upgrading HAL path");
                            if (z6) {
                                bi0Var.n.b4 = true;
                                bi0Var.n.m4();
                            } else {
                                if (pi0Var7 == null || !pi0Var7.g || (pi0Var6 = (mainActivity7 = bi0Var.n).X) == null || pi0Var7 == pi0Var6 || mainActivity7.h4.contains(pi0Var7.a)) {
                                    return;
                                }
                                bi0Var.n.h4.add(pi0Var7.a);
                                bi0Var.n.k.post(new yh0(bi0Var, 7));
                            }
                        }
                    }
                }
            }, 1450L);
        }
        MainActivity mainActivity7 = this.n;
        if (mainActivity7.q2 && !this.c) {
            mainActivity7.k1 = SystemClock.uptimeMillis();
            this.n.j.postDelayed(new hy(this, this.a, this.f, sv0Var, sv0Var != null ? sv0Var.N3 : 0, 3), 3200L);
        }
        if (this.n.gb) {
            this.n.gb = false;
            if (this.n.hb || !this.n.eb || !this.n.E4) {
                this.n.k.post(new yh0(this, 4));
            } else if (this.n.H != null) {
                try {
                    this.n.H.start();
                    this.n.J = true;
                    if (this.n.E3 != null) {
                        this.n.E3.D();
                    }
                    this.n.O2();
                    this.n.k.post(new yh0(this, 5));
                } catch (Exception e) {
                    this.n.k.post(new w1(27, this, e));
                }
            }
        }
        this.n.k.post(new yh0(this, 6));
    }
}
