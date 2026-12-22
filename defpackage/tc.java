package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ uc b;

    public /* synthetic */ tc(uc ucVar, int i) {
        this.a = i;
        this.b = ucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                uc ucVar = this.b;
                ucVar.getClass();
                ucVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucVar.invalidate();
                break;
            default:
                uc ucVar2 = this.b;
                ucVar2.getClass();
                ucVar2.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucVar2.invalidate();
                break;
        }
    }
}
