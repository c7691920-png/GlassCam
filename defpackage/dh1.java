package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dh1 implements View.OnApplyWindowInsetsListener {
    public final l50 a;
    public wh1 b;

    public dh1(View view, l50 l50Var) {
        wh1 wh1VarB;
        this.a = l50Var;
        Field field = vf1.a;
        wh1 wh1VarA = of1.a(view);
        if (wh1VarA != null) {
            int i = Build.VERSION.SDK_INT;
            wh1VarB = (i >= 30 ? new mh1(wh1VarA) : i >= 29 ? new lh1(wh1VarA) : new kh1(wh1VarA)).b();
        } else {
            wh1VarB = null;
        }
        this.b = wh1VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        uh1 uh1Var;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = wh1.b(view, windowInsets);
            return eh1.h(view, windowInsets);
        }
        wh1 wh1VarB = wh1.b(view, windowInsets);
        if (this.b == null) {
            Field field = vf1.a;
            this.b = of1.a(view);
        }
        if (this.b == null) {
            this.b = wh1VarB;
            return eh1.h(view, windowInsets);
        }
        l50 l50VarI = eh1.i(view);
        if (l50VarI != null && Objects.equals(l50VarI.d, windowInsets)) {
            return eh1.h(view, windowInsets);
        }
        wh1 wh1Var = this.b;
        int i = 1;
        int i2 = 0;
        while (true) {
            uh1Var = wh1VarB.a;
            if (i > 256) {
                break;
            }
            if (!uh1Var.f(i).equals(wh1Var.a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return eh1.h(view, windowInsets);
        }
        wh1 wh1Var2 = this.b;
        if ((i2 & 8) != 0) {
            interpolator = uh1Var.f(8).d > wh1Var2.a.f(8).d ? eh1.d : eh1.e;
        } else {
            interpolator = eh1.f;
        }
        ih1 ih1Var = new ih1(i2, interpolator, 160L);
        ih1Var.a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(ih1Var.a.a());
        k50 k50VarF = uh1Var.f(i2);
        k50 k50VarF2 = wh1Var2.a.f(i2);
        int iMin = Math.min(k50VarF.a, k50VarF2.a);
        int i3 = k50VarF.b;
        int i4 = k50VarF2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = k50VarF.c;
        int i6 = k50VarF2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = k50VarF.d;
        int i8 = i2;
        int i9 = k50VarF2.d;
        q7 q7Var = new q7(22, k50.b(iMin, iMin2, iMin3, Math.min(i7, i9)), k50.b(Math.max(k50VarF.a, k50VarF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
        eh1.e(view, windowInsets, false);
        duration.addUpdateListener(new ch1(ih1Var, wh1VarB, wh1Var2, i8, view));
        duration.addListener(new rz(ih1Var, view, 1));
        ip0 ip0Var = new ip0(view, new q30(view, ih1Var, q7Var, duration));
        view.getViewTreeObserver().addOnPreDrawListener(ip0Var);
        view.addOnAttachStateChangeListener(ip0Var);
        this.b = wh1VarB;
        return eh1.h(view, windowInsets);
    }
}
