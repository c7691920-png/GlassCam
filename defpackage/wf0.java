package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ wf0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                mainActivity.k2 = MainActivity.R((float) Math.exp(((Float) valueAnimator.getAnimatedValue()).floatValue()), mainActivity.i2, mainActivity.j2);
                mainActivity.e5();
                mainActivity.u3(valueAnimator.getAnimatedFraction() >= 0.99f);
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.getClass();
                mainActivity.U9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mainActivity.A();
                break;
            default:
                CaptureResult.Key key3 = MainActivity.Gb;
                mainActivity.getClass();
                mainActivity.V9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mainActivity.A();
                break;
        }
    }
}
