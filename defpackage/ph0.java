package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ph0 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ MainActivity c;

    public ph0(MainActivity mainActivity, boolean[] zArr) {
        this.c = mainActivity;
        this.b = zArr;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            return;
        }
        MainActivity mainActivity = this.c;
        if (mainActivity.S7 != 0) {
            return;
        }
        mainActivity.Q7.setVisibility(8);
        mainActivity.Q7.setCornerRadiusDp(34.0f);
        mainActivity.Q7.setScaleX(1.0f);
        mainActivity.Q7.setScaleY(1.0f);
        mainActivity.Q7.setTranslationX(0.0f);
        mainActivity.Q7.setTranslationY(0.0f);
        mainActivity.Q7.setAlpha(1.0f);
        mainActivity.R7.setAlpha(1.0f);
        mainActivity.Q3(0.0f);
        if (this.b[0]) {
            return;
        }
        mainActivity.Oa.f();
    }
}
