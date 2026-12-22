package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a00 b;

    public /* synthetic */ yz(a00 a00Var, int i) {
        this.a = i;
        this.b = a00Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                a00 a00Var = this.b;
                a00Var.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = fFloatValue - a00Var.o;
                a00Var.o = fFloatValue;
                a00Var.n = fFloatValue;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                a00Var.s = (1.0f - animatedFraction) * ((float) Math.sin(((double) Math.min(1.0f, 1.3f * animatedFraction)) * 3.141592653589793d)) * 0.55f;
                a00Var.q.d(Math.max(1.0f, a00Var.getWidth() / Math.max(1, a00Var.f)) * f * 60.0f, a00Var.getResources().getDisplayMetrics().density, 0.78f);
                a00Var.b();
                break;
            default:
                a00 a00Var2 = this.b;
                a00Var2.getClass();
                a00Var2.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a00Var2.b();
                break;
        }
    }
}
