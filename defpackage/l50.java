package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class l50 implements Runnable, ko0, View.OnAttachStateChangeListener {
    public WindowInsets d;
    public final int e;
    public final xh1 f;
    public boolean g;
    public boolean h;
    public wh1 i;

    public l50(xh1 xh1Var) {
        this.e = !xh1Var.r ? 1 : 0;
        this.f = xh1Var;
    }

    public final wh1 a(View view, wh1 wh1Var) {
        this.i = wh1Var;
        xh1 xh1Var = this.f;
        xh1Var.getClass();
        uh1 uh1Var = wh1Var.a;
        xh1Var.p.f(k2.C(uh1Var.f(8)));
        if (this.g) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.h) {
            xh1Var.q.f(k2.C(uh1Var.f(8)));
            xh1.a(xh1Var, wh1Var);
        }
        return xh1Var.r ? wh1.b : wh1Var;
    }

    public final void b(ih1 ih1Var) {
        this.g = false;
        this.h = false;
        wh1 wh1Var = this.i;
        if (ih1Var.a.a() != 0 && wh1Var != null) {
            xh1 xh1Var = this.f;
            xh1Var.getClass();
            uh1 uh1Var = wh1Var.a;
            xh1Var.q.f(k2.C(uh1Var.f(8)));
            xh1Var.p.f(k2.C(uh1Var.f(8)));
            xh1.a(xh1Var, wh1Var);
        }
        this.i = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.g) {
            this.g = false;
            this.h = false;
            wh1 wh1Var = this.i;
            if (wh1Var != null) {
                xh1 xh1Var = this.f;
                xh1Var.getClass();
                xh1Var.q.f(k2.C(wh1Var.a.f(8)));
                xh1.a(xh1Var, wh1Var);
                this.i = null;
            }
        }
    }
}
