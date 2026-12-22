package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class mf1 implements View.OnApplyWindowInsetsListener {
    public wh1 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ko0 c;

    public mf1(View view, ko0 ko0Var) {
        this.b = view;
        this.c = ko0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        wh1 wh1VarB = wh1.b(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        ko0 ko0Var = this.c;
        if (i < 30) {
            nf1.a(windowInsets, this.b);
            if (wh1VarB.equals(this.a)) {
                return ((l50) ko0Var).a(view, wh1VarB).a();
            }
        }
        this.a = wh1VarB;
        wh1 wh1VarA = ((l50) ko0Var).a(view, wh1VarB);
        if (i >= 30) {
            return wh1VarA.a();
        }
        Field field = vf1.a;
        lf1.c(view);
        return wh1VarA.a();
    }
}
