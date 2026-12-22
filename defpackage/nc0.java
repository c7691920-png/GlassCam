package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.LiquidGlass$LiquidModeSwitcher;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ LiquidGlass$LiquidModeSwitcher b;

    public /* synthetic */ nc0(LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher, int i) {
        this.a = i;
        this.b = liquidGlass$LiquidModeSwitcher;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = this.b;
        switch (this.a) {
            case 0:
                int i = LiquidGlass$LiquidModeSwitcher.L;
                liquidGlass$LiquidModeSwitcher.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = fFloatValue - liquidGlass$LiquidModeSwitcher.r;
                liquidGlass$LiquidModeSwitcher.r = fFloatValue;
                liquidGlass$LiquidModeSwitcher.q = fFloatValue;
                liquidGlass$LiquidModeSwitcher.t.d(ad0.g(liquidGlass$LiquidModeSwitcher.getContext(), 78.0f) * f * 60.0f, liquidGlass$LiquidModeSwitcher.getResources().getDisplayMetrics().density, 0.72f);
                liquidGlass$LiquidModeSwitcher.a();
                break;
            default:
                int i2 = LiquidGlass$LiquidModeSwitcher.L;
                liquidGlass$LiquidModeSwitcher.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                liquidGlass$LiquidModeSwitcher.F = fFloatValue2;
                rc0 rc0Var = liquidGlass$LiquidModeSwitcher.A;
                if (rc0Var != null) {
                    CaptureResult.Key key = MainActivity.Gb;
                    MainActivity mainActivity = ((if0) rc0Var).b;
                    mainActivity.getClass();
                    float fMax = Math.max(0.0f, 1.0f - (1.45f * fFloatValue2));
                    float f2 = (0.32f * fMax) + 0.68f;
                    boolean z = fFloatValue2 < 0.35f;
                    LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = mainActivity.Ha;
                    if (liquidGlass$LiquidGlassPanel != null) {
                        liquidGlass$LiquidGlassPanel.setAlpha(fMax);
                        mainActivity.Ha.setScaleX(f2);
                        mainActivity.Ha.setScaleY(f2);
                        mainActivity.Ha.setClickable(z);
                    }
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity.Na;
                    if (liquidGlass$CircleIconButton != null) {
                        liquidGlass$CircleIconButton.setAlpha(fMax);
                        mainActivity.Na.setScaleX(f2);
                        mainActivity.Na.setScaleY(f2);
                        mainActivity.Na.setClickable(z);
                    }
                }
                liquidGlass$LiquidModeSwitcher.a();
                break;
        }
    }
}
