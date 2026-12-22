package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class rh1 extends qh1 {
    public k50 n;
    public k50 o;
    public k50 p;

    public rh1(wh1 wh1Var, WindowInsets windowInsets) {
        super(wh1Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.uh1
    public k50 h() {
        if (this.o == null) {
            this.o = k50.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.uh1
    public k50 j() {
        if (this.n == null) {
            this.n = k50.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // defpackage.uh1
    public k50 l() {
        if (this.p == null) {
            this.p = k50.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // defpackage.ph1, defpackage.uh1
    public void r(k50 k50Var) {
    }
}
