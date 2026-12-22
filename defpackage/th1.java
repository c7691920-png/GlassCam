package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class th1 extends rh1 {
    public static final wh1 q = wh1.b(null, WindowInsets.CONSUMED);

    public th1(wh1 wh1Var, WindowInsets windowInsets) {
        super(wh1Var, windowInsets);
    }

    @Override // defpackage.oh1, defpackage.uh1
    public final void d(View view) {
    }

    @Override // defpackage.oh1, defpackage.uh1
    public k50 f(int i) {
        return k50.c(this.c.getInsets(vh1.a(i)));
    }

    @Override // defpackage.oh1, defpackage.uh1
    public k50 g(int i) {
        return k50.c(this.c.getInsetsIgnoringVisibility(vh1.a(i)));
    }

    @Override // defpackage.oh1, defpackage.uh1
    public boolean o(int i) {
        return this.c.isVisible(vh1.a(i));
    }
}
