package defpackage;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j5 implements du0, fw0, Runnable, Choreographer.FrameCallback {
    public static long j;
    public final View d;
    public boolean f;
    public boolean h;
    public long i;
    public final lm0 e = new lm0(new bu0[16]);
    public final Choreographer g = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public j5(View view) {
        float refreshRate;
        this.d = view;
        if (j == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            j = (long) (1000000000 / refreshRate);
        }
    }

    @Override // defpackage.fw0
    public final void a() {
        this.h = false;
        this.d.removeCallbacks(this);
        this.g.removeFrameCallback(this);
    }

    @Override // defpackage.du0
    public final void b(bu0 bu0Var) {
        this.e.b(bu0Var);
        if (this.f) {
            return;
        }
        this.f = true;
        this.d.post(this);
    }

    @Override // defpackage.fw0
    public final void c() {
        this.h = true;
    }

    @Override // defpackage.fw0
    public final void d() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        if (this.h) {
            this.i = j2;
            this.d.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        lm0 lm0Var = this.e;
        if (lm0Var.k() || !this.f || !this.h || this.d.getWindowVisibility() != 0) {
            this.f = false;
            return;
        }
        i5 i5Var = new i5(this.i + j);
        boolean z = false;
        while (lm0Var.l() && !z) {
            if (i5Var.a() <= 0 || ((bu0) lm0Var.d[0]).a(i5Var)) {
                z = true;
            } else {
                lm0Var.n(0);
            }
        }
        if (z) {
            this.g.postFrameCallback(this);
        } else {
            this.f = false;
        }
    }
}
