package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.ViewTreeObserver;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class oh0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ MainActivity d;

    public oh0(MainActivity mainActivity) {
        this.d = mainActivity;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        MainActivity mainActivity = this.d;
        mainActivity.Q7.getViewTreeObserver().removeOnPreDrawListener(this);
        mainActivity.o8 = null;
        if (mainActivity.S7 == 0) {
            mainActivity.Q7.setVisibility(8);
            return true;
        }
        float width = mainActivity.Q7.getWidth();
        float height = mainActivity.Q7.getHeight();
        if (width <= 1.0f || height <= 1.0f || mainActivity.Oa == null) {
            mainActivity.Q7.setAlpha(1.0f);
            mainActivity.R7.setAlpha(1.0f);
            return true;
        }
        RectF rectF = new RectF();
        mainActivity.Oa.e(rectF);
        int[] iArr = new int[2];
        mainActivity.k7.getLocationInWindow(iArr);
        float f = width * 0.5f;
        float left = mainActivity.Q7.getLeft() + iArr[0] + f;
        float top = mainActivity.Q7.getTop() + iArr[1];
        float f2 = height * 0.5f;
        final float fMax = Math.max(0.18f, rectF.width() / width);
        final float fMax2 = Math.max(0.12f, rectF.height() / height);
        final float fCenterX = rectF.centerX() - left;
        final float fCenterY = rectF.centerY() - (top + f2);
        final float fMin = (Math.min(width, height) * 0.5f) / mainActivity.getResources().getDisplayMetrics().density;
        mainActivity.Oa.setIndicatorVisible(false);
        mainActivity.Q7.setPivotX(f);
        mainActivity.Q7.setPivotY(f2);
        mainActivity.Q7.setScaleX(fMax);
        mainActivity.Q7.setScaleY(fMax2);
        mainActivity.Q7.setTranslationX(fCenterX);
        mainActivity.Q7.setTranslationY(fCenterY);
        mainActivity.Q7.setCornerRadiusDp(Math.min(fMin, 34.0f / Math.max(0.25f, fMax2)));
        mainActivity.Q7.setAlpha(0.96f);
        mainActivity.R7.setTranslationY(ad0.f(mainActivity, 10.0f));
        mainActivity.Q3(ad0.f(mainActivity, 14.0f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ad0.a(440L));
        valueAnimatorOfFloat.setInterpolator(ad0.h);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nh0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                oh0 oh0Var = this.a;
                oh0Var.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f3 = fMax;
                float fA = z1.a(1.0f, f3, fFloatValue, f3);
                float f4 = fMax2;
                float fA2 = z1.a(1.0f, f4, fFloatValue, f4);
                MainActivity mainActivity2 = oh0Var.d;
                mainActivity2.Q7.setScaleX(fA);
                mainActivity2.Q7.setScaleY(fA2);
                float f5 = 1.0f - fFloatValue;
                mainActivity2.Q7.setTranslationX(fCenterX * f5);
                mainActivity2.Q7.setTranslationY(fCenterY * f5);
                mainActivity2.Q7.setAlpha(Math.min(1.0f, (0.08f * animatedFraction) + 0.92f));
                mainActivity2.Q7.setCornerRadiusDp((Math.max(0.0f, 1.0f - (1.45f * animatedFraction)) * (Math.min(fMin, 96.0f) - 34.0f)) + 34.0f);
                mainActivity2.R7.setAlpha(Math.max(0.0f, Math.min(1.0f, (animatedFraction - 0.1f) / 0.5f)));
                mainActivity2.R7.setTranslationY(Math.max(0.0f, f5) * MainActivity.a(mainActivity2, 10.0f));
                mainActivity2.Q3(MainActivity.a(mainActivity2, 14.0f) * ((float) Math.pow(Math.max(0.0f, 1.0f - animatedFraction), 1.5d)));
            }
        });
        valueAnimatorOfFloat.addListener(new dm(2, this));
        mainActivity.n8 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        return false;
    }
}
