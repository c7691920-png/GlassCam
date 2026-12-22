package defpackage;

import android.animation.ValueAnimator;
import com.ellioxf.smoothcam.LiquidGlass$ShutterButton;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yc0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ LiquidGlass$ShutterButton b;

    public /* synthetic */ yc0(LiquidGlass$ShutterButton liquidGlass$ShutterButton, int i) {
        this.a = i;
        this.b = liquidGlass$ShutterButton;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LiquidGlass$ShutterButton liquidGlass$ShutterButton = this.b;
        switch (this.a) {
            case 0:
                int i = LiquidGlass$ShutterButton.q;
                liquidGlass$ShutterButton.getClass();
                liquidGlass$ShutterButton.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                liquidGlass$ShutterButton.invalidate();
                break;
            default:
                int i2 = LiquidGlass$ShutterButton.q;
                liquidGlass$ShutterButton.getClass();
                liquidGlass$ShutterButton.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                liquidGlass$ShutterButton.invalidate();
                break;
        }
    }
}
