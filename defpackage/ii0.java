package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ii0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup.LayoutParams b;
    public final /* synthetic */ MainActivity c;

    public /* synthetic */ ii0(MainActivity mainActivity, ViewGroup.LayoutParams layoutParams, int i) {
        this.a = i;
        this.c = mainActivity;
        this.b = layoutParams;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        gr0 gr0Var;
        FrameLayout frameLayout5;
        FrameLayout frameLayout6;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.c;
                mainActivity.n6 = null;
                if (!mainActivity.X5 && (liquidGlass$LiquidGlassPanel = mainActivity.a6) != null) {
                    liquidGlass$LiquidGlassPanel.setVisibility(8);
                    mainActivity.a6.setTranslationY(0.0f);
                }
                boolean z = mainActivity.X5;
                if (!z && (frameLayout2 = mainActivity.Pa) != null) {
                    frameLayout2.setAlpha(1.0f);
                } else if (z && (frameLayout = mainActivity.Pa) != null) {
                    frameLayout.setVisibility(4);
                }
                this.b.height = -2;
                mainActivity.Z5.requestLayout();
                break;
            case 1:
                MainActivity mainActivity2 = this.c;
                mainActivity2.P9 = null;
                if (!mainActivity2.E9 && (gr0Var = mainActivity2.F9) != null) {
                    gr0Var.setVisibility(8);
                    mainActivity2.F9.setTranslationY(0.0f);
                }
                boolean z2 = mainActivity2.E9;
                if (!z2 && (frameLayout4 = mainActivity2.Pa) != null) {
                    frameLayout4.setAlpha(1.0f);
                } else if (z2 && (frameLayout3 = mainActivity2.Pa) != null) {
                    frameLayout3.setVisibility(4);
                }
                this.b.height = -2;
                mainActivity2.Z5.requestLayout();
                break;
            default:
                MainActivity mainActivity3 = this.c;
                mainActivity3.p9 = null;
                if (!mainActivity3.o9 && (liquidGlass$LiquidGlassPanel2 = mainActivity3.h9) != null) {
                    liquidGlass$LiquidGlassPanel2.setVisibility(8);
                    mainActivity3.h9.setTranslationY(0.0f);
                    mainActivity3.h9.setScaleX(1.0f);
                    mainActivity3.h9.setScaleY(1.0f);
                }
                boolean z3 = mainActivity3.o9;
                if (!z3 && (frameLayout6 = mainActivity3.Pa) != null) {
                    frameLayout6.setAlpha(1.0f);
                    mainActivity3.Pa.setVisibility(0);
                } else if (z3 && (frameLayout5 = mainActivity3.Pa) != null) {
                    frameLayout5.setVisibility(4);
                }
                this.b.height = -2;
                mainActivity3.Z5.requestLayout();
                if (!mainActivity3.o9 && mainActivity3.Fa != null && !mainActivity3.h2 && mainActivity3.W != null && !mainActivity3.X5 && !mainActivity3.E9) {
                    mainActivity3.Z5.post(new x1(21, this));
                    break;
                }
                break;
        }
    }
}
