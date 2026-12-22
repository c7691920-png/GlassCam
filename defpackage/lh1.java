package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class lh1 extends nh1 {
    public final WindowInsets.Builder c;

    public lh1() {
        this.c = lw0.d();
    }

    @Override // defpackage.nh1
    public wh1 b() {
        a();
        wh1 wh1VarB = wh1.b(null, this.c.build());
        wh1VarB.a.p(this.b);
        return wh1VarB;
    }

    @Override // defpackage.nh1
    public void d(k50 k50Var) {
        this.c.setMandatorySystemGestureInsets(k50Var.d());
    }

    @Override // defpackage.nh1
    public void e(k50 k50Var) {
        this.c.setStableInsets(k50Var.d());
    }

    @Override // defpackage.nh1
    public void f(k50 k50Var) {
        this.c.setSystemGestureInsets(k50Var.d());
    }

    @Override // defpackage.nh1
    public void g(k50 k50Var) {
        this.c.setSystemWindowInsets(k50Var.d());
    }

    @Override // defpackage.nh1
    public void h(k50 k50Var) {
        this.c.setTappableElementInsets(k50Var.d());
    }

    public lh1(wh1 wh1Var) {
        WindowInsets.Builder builderD;
        super(wh1Var);
        WindowInsets windowInsetsA = wh1Var.a();
        if (windowInsetsA != null) {
            builderD = lw0.e(windowInsetsA);
        } else {
            builderD = lw0.d();
        }
        this.c = builderD;
    }
}
