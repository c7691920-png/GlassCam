package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class ch1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ih1 a;
    public final /* synthetic */ wh1 b;
    public final /* synthetic */ wh1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ch1(ih1 ih1Var, wh1 wh1Var, wh1 wh1Var2, int i, View view) {
        this.a = ih1Var;
        this.b = wh1Var;
        this.c = wh1Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        nh1 lh1Var;
        nh1 nh1Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ih1 ih1Var = this.a;
        ih1Var.a.c(animatedFraction);
        float fB = ih1Var.a.b();
        PathInterpolator pathInterpolator = eh1.d;
        int i = Build.VERSION.SDK_INT;
        wh1 wh1Var = this.b;
        if (i >= 30) {
            lh1Var = new mh1(wh1Var);
        } else {
            lh1Var = i >= 29 ? new lh1(wh1Var) : new kh1(wh1Var);
        }
        int i2 = 1;
        while (i2 <= 256) {
            int i3 = this.d & i2;
            uh1 uh1Var = wh1Var.a;
            if (i3 == 0) {
                lh1Var.c(i2, uh1Var.f(i2));
                nh1Var = lh1Var;
            } else {
                k50 k50VarF = uh1Var.f(i2);
                k50 k50VarF2 = this.c.a.f(i2);
                int i4 = k50VarF.a;
                float f = 1.0f - fB;
                int i5 = (int) (((double) ((i4 - k50VarF2.a) * f)) + 0.5d);
                int i6 = k50VarF2.b;
                int i7 = k50VarF.b;
                int i8 = (int) (((double) ((i7 - i6) * f)) + 0.5d);
                int i9 = k50VarF2.c;
                int i10 = k50VarF.c;
                int i11 = (int) (((double) ((i10 - i9) * f)) + 0.5d);
                int i12 = k50VarF2.d;
                int i13 = k50VarF.d;
                float f2 = (i13 - i12) * f;
                nh1Var = lh1Var;
                int i14 = (int) (((double) f2) + 0.5d);
                int iMax = Math.max(0, i4 - i5);
                int iMax2 = Math.max(0, i7 - i8);
                int iMax3 = Math.max(0, i10 - i11);
                int iMax4 = Math.max(0, i13 - i14);
                if (iMax != i5 || iMax2 != i8 || iMax3 != i11 || iMax4 != i14) {
                    k50VarF = k50.b(iMax, iMax2, iMax3, iMax4);
                }
                nh1Var.c(i2, k50VarF);
            }
            i2 <<= 1;
            fB = fB;
            lh1Var = nh1Var;
            ih1Var = ih1Var;
        }
        wh1 wh1VarB = lh1Var.b();
        Collections.singletonList(ih1Var);
        eh1.f(this.e, wh1VarB);
    }
}
