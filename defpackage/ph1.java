package defpackage;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class ph1 extends oh1 {
    public k50 m;

    public ph1(wh1 wh1Var, WindowInsets windowInsets) {
        super(wh1Var, windowInsets);
        this.m = null;
    }

    @Override // defpackage.uh1
    public wh1 b() {
        return wh1.b(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.uh1
    public wh1 c() {
        return wh1.b(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.uh1
    public final k50 i() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = k50.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // defpackage.uh1
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // defpackage.uh1
    public void r(k50 k50Var) {
        this.m = k50Var;
    }
}
