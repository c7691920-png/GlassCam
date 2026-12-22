package defpackage;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ GalleryActivity b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ zx(GalleryActivity galleryActivity, float f, float f2, float f3, float f4, int i) {
        this.a = i;
        this.b = galleryActivity;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f = this.f;
        float f2 = this.e;
        float f3 = this.d;
        float f4 = this.c;
        GalleryActivity galleryActivity = this.b;
        switch (this.a) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float fA = z1.a(1.0f, f4, fFloatValue, f4);
                float fA2 = z1.a(1.0f, f3, fFloatValue, f3);
                galleryActivity.u3.setScaleX(fA);
                galleryActivity.u3.setScaleY(fA2);
                float f5 = 1.0f - fFloatValue;
                galleryActivity.u3.setTranslationX(f2 * f5);
                galleryActivity.u3.setTranslationY(f * f5);
                galleryActivity.u3.setAlpha((Math.min(1.0f, fFloatValue * 1.4f) * 0.25f) + 0.75f);
                galleryActivity.N3 = Math.max(0.0f, (f5 * 24.0f) / Math.max(0.25f, Math.min(fA, fA2)));
                galleryActivity.u3.invalidateOutline();
                if (valueAnimator.getAnimatedFraction() * 100.0f > 5.0f) {
                    galleryActivity.g0(false);
                }
                break;
            case 1:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float fA3 = z1.a(1.0f, f4, fFloatValue2, f4);
                float fA4 = z1.a(1.0f, f3, fFloatValue2, f3);
                galleryActivity.q0.setScaleX(fA3);
                galleryActivity.q0.setScaleY(fA4);
                float f6 = 1.0f - fFloatValue2;
                galleryActivity.q0.setTranslationX(f2 * f6);
                galleryActivity.q0.setTranslationY(f * f6);
                galleryActivity.q0.setAlpha((Math.min(1.0f, 2.0f * fFloatValue2) * 0.14f) + 0.86f);
                galleryActivity.r0 = Math.max(0.0f, (f6 * 12.0f) / Math.max(0.25f, Math.min(fA3, fA4)));
                galleryActivity.q0.invalidateOutline();
                float fMax = Math.max(0.0f, Math.min(1.0f, (fFloatValue2 - 0.35f) / 0.65f));
                LinearLayout linearLayout = galleryActivity.w0;
                if (linearLayout != null) {
                    linearLayout.setAlpha(fMax);
                }
                LinearLayout linearLayout2 = galleryActivity.b1;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(fMax);
                }
                break;
            case 2:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.getClass();
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float fA5 = z1.a(f4, 1.0f, fFloatValue3, 1.0f);
                float fA6 = z1.a(f3, 1.0f, fFloatValue3, 1.0f);
                galleryActivity.q0.setScaleX(fA5);
                galleryActivity.q0.setScaleY(fA6);
                galleryActivity.q0.setTranslationX(f2 * fFloatValue3);
                galleryActivity.q0.setTranslationY(f * fFloatValue3);
                galleryActivity.q0.setAlpha(fFloatValue3 <= 0.62f ? 1.0f : Math.max(0.0f, 1.0f - ((fFloatValue3 - 0.62f) / 0.38f)));
                galleryActivity.r0 = Math.max(0.0f, (14.0f * fFloatValue3) / Math.max(0.25f, Math.min(fA5, fA6)));
                galleryActivity.q0.invalidateOutline();
                float fMax2 = Math.max(0.0f, 1.0f - (fFloatValue3 * 3.2f));
                LinearLayout linearLayout3 = galleryActivity.w0;
                if (linearLayout3 != null) {
                    linearLayout3.setAlpha(fMax2);
                }
                LinearLayout linearLayout4 = galleryActivity.b1;
                if (linearLayout4 != null) {
                    linearLayout4.setAlpha(fMax2);
                }
                break;
            default:
                int[] iArr4 = GalleryActivity.f4;
                galleryActivity.getClass();
                float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float fA7 = z1.a(f4, 1.0f, fFloatValue4, 1.0f);
                float fA8 = z1.a(f3, 1.0f, fFloatValue4, 1.0f);
                galleryActivity.u3.setScaleX(fA7);
                galleryActivity.u3.setScaleY(fA8);
                galleryActivity.u3.setTranslationX(f2 * fFloatValue4);
                galleryActivity.u3.setTranslationY(f * fFloatValue4);
                galleryActivity.u3.setAlpha(fFloatValue4 > 0.65f ? Math.max(0.0f, 1.0f - ((fFloatValue4 - 0.65f) / 0.35f)) : 1.0f);
                galleryActivity.N3 = Math.max(0.0f, (fFloatValue4 * 24.0f) / Math.max(0.25f, Math.min(fA7, fA8)));
                galleryActivity.u3.invalidateOutline();
                break;
        }
    }
}
