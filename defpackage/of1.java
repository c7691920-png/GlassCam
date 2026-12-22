package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class of1 {
    public static wh1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        wh1 wh1VarB = wh1.b(null, rootWindowInsets);
        uh1 uh1Var = wh1VarB.a;
        uh1Var.q(wh1VarB);
        uh1Var.d(view.getRootView());
        return wh1VarB;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
