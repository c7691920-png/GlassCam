package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class mh0 {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ mh0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public void a(yn ynVar, boolean z) {
        MainActivity mainActivity = this.a;
        CaptureResult.Key key = MainActivity.Gb;
        mainActivity.getClass();
        if (ynVar == null) {
            return;
        }
        boolean z2 = ynVar.g;
        mainActivity.L2 = z2;
        String str = ynVar.y;
        mainActivity.t5 = str;
        boolean z3 = false;
        fk0.a = z2 || "ENTRY / LITE".equalsIgnoreCase(str);
        int i = ynVar.r;
        if (i <= 0) {
            i = 1920;
        }
        int i2 = ynVar.s;
        if (i2 <= 0) {
            i2 = 1080;
        }
        boolean z4 = (i == mainActivity.u5 && i2 == mainActivity.v5) ? false : true;
        mainActivity.u5 = i;
        mainActivity.v5 = i2;
        int i3 = ynVar.F;
        mainActivity.w5 = i3 > 0 ? i3 : 1080;
        if (z4 && mainActivity.e0 != null && mainActivity.h != null && mainActivity.j != null && !mainActivity.r2) {
            mainActivity.j.post(new og0(5, mainActivity, mainActivity.e0.a));
        }
        mainActivity.x5 = ynVar.q;
        mainActivity.y5 = ynVar.u;
        mainActivity.z5 = ynVar.w;
        mainActivity.A5 = ynVar.x;
        mainActivity.B5 = ynVar.p;
        mainActivity.C5 = ynVar.G;
        mainActivity.D5 = ynVar.H;
        boolean zN = yh.n();
        boolean zQ = yh.q();
        if (z) {
            int iMin = ynVar.z;
            if (!zN) {
                iMin = Math.min(1, iMin);
            }
            mainActivity.v2 = iMin;
            mainActivity.t2 = ynVar.A;
            mainActivity.N6 = 30;
            LiquidGlass$GlassMode[] liquidGlass$GlassModeArrValues = LiquidGlass$GlassMode.values();
            int iMax = Math.max(0, Math.min(liquidGlass$GlassModeArrValues.length - 1, ynVar.B));
            mainActivity.a7.h(liquidGlass$GlassModeArrValues[iMax]);
            mainActivity.a7.k(ynVar.C);
            mainActivity.a7.g(ynVar.D);
            mainActivity.a7.m(ynVar.E);
            mainActivity.W7 = true;
            if (iMax == 0) {
                mainActivity.a7.l(40);
                mainActivity.a7.i(25);
                mainActivity.j8 = 62;
                mainActivity.o(62);
                mainActivity.m8 = 45;
                mainActivity.p(45);
                mainActivity.x7 = 26;
                mainActivity.X1 = true;
            }
        } else if (!zQ && mainActivity.v2 == 2) {
            mainActivity.v2 = 1;
        }
        if (zN && ynVar.z >= 2) {
            z3 = true;
        }
        mainActivity.M2 = z3;
        mainActivity.q5 = true;
        mainActivity.s5 = ynVar.O;
        mainActivity.q3();
        mainActivity.y();
        mainActivity.L4();
    }

    public void b(int i, int i2, boolean z) {
        MainActivity mainActivity = this.a;
        mainActivity.B0 = z;
        mainActivity.C0 = Math.max(10, Math.min(100, i));
        mainActivity.D0 = Math.max(4, Math.min(40, i2));
        yh.d(mainActivity.C0, mainActivity.D0, mainActivity.B0);
        mainActivity.q3();
    }

    public void c() {
        MainActivity mainActivity = this.a;
        if (mainActivity.n1 == null || !mainActivity.t1()) {
            return;
        }
        mainActivity.n1.D(mainActivity.J());
    }

    public void d(boolean z) {
        MainActivity mainActivity = this.a;
        mainActivity.o5 = false;
        jc0 jc0Var = mainActivity.a7;
        if (jc0Var != null) {
            jc0Var.D = false;
        }
        mainActivity.r5 = null;
        mainActivity.p5 = null;
        if (z) {
            mainActivity.k.post(new qg0(mainActivity, 14));
        }
    }

    public void e(int i) {
        sh0 sh0Var = new sh0(this, 0);
        CaptureResult.Key key = MainActivity.Gb;
        this.a.b4(i, null, sh0Var);
    }

    public void f(float f) {
        MainActivity mainActivity = this.a;
        ValueAnimator valueAnimator = mainActivity.m2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (mainActivity.I4(f)) {
            return;
        }
        mainActivity.m(MainActivity.R(f / mainActivity.C(), mainActivity.i2, mainActivity.j2));
    }

    public void g(int i, boolean z) {
        int iG = ss0.g(i);
        ss0.f = iG;
        float[] fArr = ss0.e[ss0.g(iG)];
        ss0.g = fArr[0];
        ss0.h = fArr[1];
        ss0.i = fArr[2];
        ss0.j = fArr[1];
        ss0.k = fArr[0];
        MainActivity mainActivity = this.a;
        CaptureResult.Key key = MainActivity.Gb;
        mainActivity.q3();
        if (this.a.E3 != null) {
            this.a.E3.w0 = !this.a.q2;
        }
        if (z) {
            this.a.a0();
            this.a.R3(true);
        } else {
            MainActivity mainActivity2 = this.a;
            if (mainActivity2.q2) {
                return;
            }
            mainActivity2.m4();
        }
    }
}
