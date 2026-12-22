package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ag0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ td0 f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;
    public final /* synthetic */ String i;
    public final /* synthetic */ float j;
    public final /* synthetic */ int k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ vg1 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ te0 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ rs0 q;
    public final /* synthetic */ long r;
    public final /* synthetic */ int s;
    public final /* synthetic */ boolean t;

    public /* synthetic */ ag0(MainActivity mainActivity, td0 td0Var, long j, int i, String str, float f, int i2, boolean z, vg1 vg1Var, int i3, te0 te0Var, float f2, rs0 rs0Var, long j2, int i4, boolean z2, int i5) {
        this.d = i5;
        this.e = mainActivity;
        this.f = td0Var;
        this.g = j;
        this.h = i;
        this.i = str;
        this.j = f;
        this.k = i2;
        this.l = z;
        this.m = vg1Var;
        this.n = i3;
        this.o = te0Var;
        this.p = f2;
        this.q = rs0Var;
        this.r = j2;
        this.s = i4;
        this.t = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vg1 vg1Var;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                td0 td0Var = this.f;
                long j = this.g;
                int i = this.h;
                String str = this.i;
                float f = this.j;
                int i2 = this.k;
                boolean z = this.l;
                vg1 vg1Var2 = this.m;
                int i3 = this.n;
                te0 te0Var = this.o;
                float f2 = this.p;
                rs0 rs0Var = this.q;
                long j2 = this.r;
                int i4 = this.s;
                boolean z2 = this.t;
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                synchronized (td0Var.h) {
                    try {
                        if (td0Var.s) {
                            vg1Var = vg1Var2;
                        } else {
                            long jNanoTime = System.nanoTime() / 1000;
                            vg1Var = vg1Var2;
                            if (!td0Var.o) {
                                td0Var.o = true;
                                td0Var.p = jNanoTime;
                            }
                            td0Var.q = jNanoTime;
                            td0.l(td0Var.t);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                mainActivity.Q0(true);
                mainActivity.j.postDelayed(new ef0(mainActivity, i, 5), 750L);
                mainActivity.j.postDelayed(new fi0(mainActivity, i, td0Var, SystemClock.uptimeMillis() + j + 6500, Math.max(140 + j, 1750L) + SystemClock.uptimeMillis(), str, f, i2, z, vg1Var, i3, te0Var, f2, rs0Var, j2, j, i4, z2), j + 80);
                return;
            default:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = this.e;
                mainActivity2.getClass();
                mainActivity2.m3(new ag0(mainActivity2, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, 0));
                return;
        }
    }
}
