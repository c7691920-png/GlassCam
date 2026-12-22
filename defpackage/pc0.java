package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import com.ellioxf.smoothcam.LiquidGlass$LiquidModeSwitcher;

/* JADX INFO: loaded from: classes.dex */
public final class pc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ LiquidGlass$LiquidModeSwitcher b;

    public /* synthetic */ pc0(LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher, int i) {
        this.a = i;
        this.b = liquidGlass$LiquidModeSwitcher;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = this.b;
                if (!liquidGlass$LiquidModeSwitcher.I) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        liquidGlass$LiquidModeSwitcher.k.setRenderEffect(null);
                    }
                    ValueAnimator valueAnimator = liquidGlass$LiquidModeSwitcher.w;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        liquidGlass$LiquidModeSwitcher.t.c();
                        liquidGlass$LiquidModeSwitcher.j.setMovingGlint(0.0f, 0.0f);
                    }
                }
                break;
            default:
                LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher2 = this.b;
                if (!liquidGlass$LiquidModeSwitcher2.I) {
                    liquidGlass$LiquidModeSwitcher2.t.c();
                    liquidGlass$LiquidModeSwitcher2.j.setMovingGlint(0.0f, 0.0f);
                    liquidGlass$LiquidModeSwitcher2.a();
                }
                break;
        }
    }
}
