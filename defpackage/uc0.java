package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;

/* JADX INFO: loaded from: classes.dex */
public final class uc0 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ LiquidGlass$LiquidSlider c;

    public uc0(LiquidGlass$LiquidSlider liquidGlass$LiquidSlider, boolean z) {
        this.c = liquidGlass$LiquidSlider;
        this.b = z;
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
        boolean z = this.b;
        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = this.c;
        if (z) {
            liquidGlass$LiquidSlider.x = 0.0f;
            return;
        }
        liquidGlass$LiquidSlider.w = 0.0f;
        liquidGlass$LiquidSlider.x = 0.0f;
        liquidGlass$LiquidSlider.r.c();
        if (Build.VERSION.SDK_INT >= 33) {
            liquidGlass$LiquidSlider.setRenderEffect(null);
        }
        liquidGlass$LiquidSlider.invalidate();
    }
}
