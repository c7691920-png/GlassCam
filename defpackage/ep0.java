package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a20 b;

    public /* synthetic */ ep0(a20 a20Var, int i) {
        this.a = i;
        this.b = a20Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                a20 a20Var = this.b;
                a20Var.getClass();
                a20Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a20Var.invalidate();
                break;
            case 1:
                a20 a20Var2 = this.b;
                a20Var2.getClass();
                a20Var2.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a20Var2.invalidate();
                break;
            default:
                a20 a20Var3 = this.b;
                a20Var3.getClass();
                a20Var3.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a20Var3.invalidate();
                break;
        }
    }
}
