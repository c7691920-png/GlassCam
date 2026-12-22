package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class f00 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ g00 b;

    public f00(g00 g00Var) {
        this.b = g00Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g00 g00Var;
        gz gzVar;
        if (this.a || (gzVar = (g00Var = this.b).g) == null) {
            return;
        }
        gzVar.b(g00Var.h);
    }
}
