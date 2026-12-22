package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cf0(KeyEvent.Callback callback, Object obj, int i) {
        this.a = i;
        this.b = callback;
        this.c = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.c;
        KeyEvent.Callback callback = this.b;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) callback;
                mainActivity.getClass();
                ((ViewGroup.LayoutParams) obj).height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mainActivity.Z5.requestLayout();
                break;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity2 = (MainActivity) callback;
                mainActivity2.getClass();
                ((ViewGroup.LayoutParams) obj).height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mainActivity2.Z5.requestLayout();
                break;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                MainActivity mainActivity3 = (MainActivity) callback;
                mainActivity3.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj;
                if (layoutParams != null) {
                    layoutParams.height = iIntValue;
                    mainActivity3.wa.setLayoutParams(layoutParams);
                }
                mainActivity3.wa.setAlpha(Math.max(0.0f, Math.min(1.0f, valueAnimator.getAnimatedFraction() * 1.15f)));
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key4 = MainActivity.Gb;
                MainActivity mainActivity4 = (MainActivity) callback;
                mainActivity4.getClass();
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) obj;
                if (layoutParams2 != null) {
                    layoutParams2.height = iIntValue2;
                    mainActivity4.wa.setLayoutParams(layoutParams2);
                }
                mainActivity4.wa.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 4:
                CaptureResult.Key key5 = MainActivity.Gb;
                MainActivity mainActivity5 = (MainActivity) callback;
                mainActivity5.getClass();
                ((ViewGroup.LayoutParams) obj).height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mainActivity5.Z5.requestLayout();
                break;
            default:
                sz szVar = (sz) callback;
                szVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szVar.j = fFloatValue;
                View view = (View) obj;
                view.setTranslationY(fFloatValue);
                if (szVar.d != null) {
                    szVar.d.c(szVar.getScrollY(), Math.max(0, view.getHeight() - szVar.getHeight()));
                }
                szVar.invalidate();
                break;
        }
    }
}
