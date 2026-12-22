package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ki0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup.LayoutParams b;
    public final /* synthetic */ ValueAnimator c;
    public final /* synthetic */ MainActivity d;

    public /* synthetic */ ki0(MainActivity mainActivity, ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator, int i) {
        this.a = i;
        this.d = mainActivity;
        this.b = layoutParams;
        this.c = valueAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup.LayoutParams layoutParams;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.d;
                if (mainActivity.za && (layoutParams = this.b) != null) {
                    layoutParams.height = -2;
                    mainActivity.wa.setLayoutParams(layoutParams);
                    mainActivity.wa.setAlpha(1.0f);
                }
                if (mainActivity.xa == this.c) {
                    mainActivity.xa = null;
                }
                break;
            default:
                MainActivity mainActivity2 = this.d;
                if (!mainActivity2.za) {
                    mainActivity2.wa.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams2 = this.b;
                    if (layoutParams2 != null) {
                        layoutParams2.height = -2;
                        mainActivity2.wa.setLayoutParams(layoutParams2);
                    }
                    mainActivity2.wa.setAlpha(1.0f);
                }
                if (mainActivity2.xa == this.c) {
                    mainActivity2.xa = null;
                }
                break;
        }
    }
}
