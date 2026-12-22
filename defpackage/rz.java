package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class rz extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rz(Object obj, View view, int i) {
        this.a = i;
        this.c = obj;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                sz szVar = (sz) this.c;
                szVar.j = 0.0f;
                this.b.setTranslationY(0.0f);
                Runnable runnable = szVar.e;
                if (runnable != null) {
                    szVar.post(runnable);
                }
                break;
            default:
                ih1 ih1Var = (ih1) this.c;
                ih1Var.a.c(1.0f);
                eh1.d(this.b, ih1Var);
                break;
        }
    }
}
