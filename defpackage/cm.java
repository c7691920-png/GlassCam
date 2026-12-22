package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$CineApertureRulerView;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cm implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ cm(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = false;
        View view = this.b;
        switch (this.a) {
            case 0:
                em emVar = (em) view;
                emVar.getClass();
                emVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                emVar.invalidate();
                break;
            case 1:
                g00 g00Var = (g00) view;
                g00Var.getClass();
                g00Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g00Var.a();
                gz gzVar = g00Var.g;
                if (gzVar != null) {
                    gzVar.a(g00Var.i);
                }
                break;
            case 2:
                m00 m00Var = (m00) view;
                m00Var.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m00Var.p = fFloatValue;
                gz gzVar2 = m00Var.D;
                if (gzVar2 != null) {
                    GalleryActivity galleryActivity = gzVar2.e;
                    galleryActivity.i0 = fFloatValue;
                    galleryActivity.f();
                }
                m00Var.invalidate();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                y10 y10Var = (y10) view;
                y10Var.getClass();
                y10Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y10Var.invalidate();
                q10 q10Var = y10Var.n;
                if (q10Var != null) {
                    float fB = y10Var.b(y10Var.l);
                    boolean z2 = y10Var.k;
                    c20 c20Var = q10Var.a;
                    if (z2) {
                        v10 v10Var = c20Var.p;
                        if (v10Var.u && Math.abs(c20Var.F - v10Var.v) > 60) {
                            z = true;
                        }
                    }
                    c20Var.a0(fB, z);
                }
                break;
            case 4:
                float[] fArr = LiquidGlass$CineApertureRulerView.q;
                LiquidGlass$CineApertureRulerView liquidGlass$CineApertureRulerView = (LiquidGlass$CineApertureRulerView) view;
                liquidGlass$CineApertureRulerView.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                liquidGlass$CineApertureRulerView.g = fFloatValue2;
                int iRound = Math.round(fFloatValue2);
                if (iRound != liquidGlass$CineApertureRulerView.h) {
                    liquidGlass$CineApertureRulerView.h = iRound;
                    yh.m(liquidGlass$CineApertureRulerView, 0);
                }
                lc0 lc0Var = liquidGlass$CineApertureRulerView.p;
                if (lc0Var != null) {
                    float fA = LiquidGlass$CineApertureRulerView.a(liquidGlass$CineApertureRulerView.g);
                    MainActivity mainActivity = ((if0) lc0Var).b;
                    mainActivity.w2 = fA;
                    mainActivity.M4();
                    mainActivity.r();
                    mainActivity.q3();
                }
                liquidGlass$CineApertureRulerView.invalidate();
                break;
            case 5:
                cp0 cp0Var = (cp0) view;
                cp0Var.getClass();
                cp0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cp0Var.invalidate();
                break;
            case 6:
                fp0 fp0Var = (fp0) view;
                fp0Var.getClass();
                fp0Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fp0Var.invalidate();
                break;
            default:
                ui1 ui1Var = (ui1) view;
                ui1Var.getClass();
                ui1Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ui1Var.invalidate();
                break;
        }
    }
}
