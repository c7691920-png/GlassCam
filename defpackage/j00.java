package defpackage;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ScaleGestureDetector;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class j00 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ j00(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                m00 m00Var = (m00) this.b;
                m00Var.B.removeCallbacks(m00Var.C);
                m00Var.v = true;
                ValueAnimator valueAnimator = m00Var.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    m00Var.r = null;
                }
                float fMax = Math.max(1.0f, Math.min(5.0f, scaleGestureDetector.getScaleFactor() * m00Var.m));
                float f = fMax / m00Var.m;
                float width = m00Var.getWidth() * 0.5f;
                float height = m00Var.getHeight() * 0.5f;
                m00Var.n = (scaleGestureDetector.getFocusX() - width) + ((m00Var.n - (scaleGestureDetector.getFocusX() - width)) * f);
                m00Var.o = (scaleGestureDetector.getFocusY() - height) + ((m00Var.o - (scaleGestureDetector.getFocusY() - height)) * f);
                m00Var.m = fMax;
                m00Var.b();
                m00Var.invalidate();
                gz gzVar = m00Var.D;
                if (gzVar != null) {
                    gzVar.c();
                }
                return true;
            default:
                MainActivity mainActivity = (MainActivity) this.b;
                if (mainActivity.h2 || mainActivity.W == null) {
                    return false;
                }
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || scaleFactor <= 0.0f) {
                    return false;
                }
                float fC = mainActivity.C() * mainActivity.k2 * scaleFactor;
                if (!mainActivity.I4(fC)) {
                    float fC2 = mainActivity.C();
                    float fR = MainActivity.R(fC / fC2, mainActivity.i2, mainActivity.j2);
                    if (Math.abs(fR - mainActivity.k2) > 0.001f) {
                        mainActivity.k2 = fR;
                        mainActivity.e5();
                        mainActivity.u3(false);
                        float fLog = (float) Math.log(Math.max(0.1f, fC2 * fR));
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (Math.abs(fLog - mainActivity.N4) >= 0.16f && jUptimeMillis - mainActivity.O4 >= 32) {
                            mainActivity.N4 = fLog;
                            mainActivity.O4 = jUptimeMillis;
                            yh.m(mainActivity.k7, 0);
                        }
                    }
                }
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                mainActivity.k.removeCallbacks(mainActivity.P4);
                mainActivity.M4 = true;
                mainActivity.K4 = false;
                ValueAnimator valueAnimator = mainActivity.m2;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                mainActivity.N4 = (float) Math.log(Math.max(0.1f, mainActivity.C() * mainActivity.k2));
                return (mainActivity.h2 || mainActivity.W == null) ? false : true;
            default:
                return super.onScaleBegin(scaleGestureDetector);
        }
    }
}
