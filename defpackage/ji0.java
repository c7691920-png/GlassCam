package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ji0 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ MainActivity c;

    public ji0(MainActivity mainActivity, float f) {
        this.c = mainActivity;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        MainActivity mainActivity = this.c;
        mainActivity.ha = null;
        if (this.a) {
            return;
        }
        mainActivity.U9 = this.b;
        mainActivity.A();
        if (mainActivity.E9 || mainActivity.U9 > 0.005f) {
            return;
        }
        ri0 ri0Var = mainActivity.T9;
        if (ri0Var != null) {
            ri0Var.setVisibility(8);
        }
        mainActivity.g3();
    }
}
