package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ hp0 b;

    public /* synthetic */ gp0(hp0 hp0Var, int i) {
        this.a = i;
        this.b = hp0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                hp0 hp0Var = this.b;
                hp0Var.getClass();
                hp0Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hp0Var.invalidate();
                break;
            default:
                hp0 hp0Var2 = this.b;
                hp0Var2.getClass();
                hp0Var2.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!hp0Var2.m) {
                    hp0Var2.j *= 0.9f;
                    hp0Var2.k *= 0.9f;
                }
                hp0Var2.invalidate();
                break;
        }
    }
}
