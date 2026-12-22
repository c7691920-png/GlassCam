package defpackage;

import android.animation.ValueAnimator;
import android.hardware.camera2.CaptureResult;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hf0 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ hf0(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float f;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                ((MainActivity) this.b).f1(motionEvent);
                return true;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                if (mainActivity.E3 == null) {
                    return false;
                }
                mainActivity.f1(motionEvent);
                return true;
            case 2:
                MainActivity mainActivity2 = (MainActivity) this.b;
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    mainActivity2.jb = true;
                    mainActivity2.kb = motionEvent.getRawX();
                    mainActivity2.lb = motionEvent.getRawY();
                    float fC = mainActivity2.C() * mainActivity2.k2;
                    mainActivity2.mb = fC;
                    mainActivity2.nb = (float) Math.log(Math.max(0.1f, fC));
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    mainActivity2.ob = jUptimeMillis;
                    mainActivity2.pb = jUptimeMillis;
                    mainActivity2.Ka.setPressedVisual(true);
                    if (!mainActivity2.r2 && !mainActivity2.eb && mainActivity2.P()) {
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        mainActivity2.k.removeCallbacks(mainActivity2.qb);
                        mainActivity2.k.postDelayed(mainActivity2.qb, 230L);
                    }
                } else if (actionMasked == 1) {
                    mainActivity2.jb = false;
                    mainActivity2.k.removeCallbacks(mainActivity2.qb);
                    mainActivity2.Ka.setPressedVisual(false);
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (mainActivity2.eb) {
                        if (!mainActivity2.fb) {
                            mainActivity2.n4();
                        }
                    } else if (actionMasked == 1 && Math.hypot(motionEvent.getRawX() - mainActivity2.kb, motionEvent.getRawY() - mainActivity2.lb) < ad0.f(mainActivity2, 72.0f)) {
                        mainActivity2.v2();
                    }
                } else if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return false;
                    }
                    mainActivity2.jb = false;
                    mainActivity2.k.removeCallbacks(mainActivity2.qb);
                    mainActivity2.Ka.setPressedVisual(false);
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (mainActivity2.eb) {
                        if (!mainActivity2.fb) {
                            mainActivity2.n4();
                        }
                    } else if (actionMasked == 1) {
                        mainActivity2.v2();
                    }
                } else {
                    float rawY = mainActivity2.lb - motionEvent.getRawY();
                    float rawX = motionEvent.getRawX() - mainActivity2.kb;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - mainActivity2.ob;
                    if (!mainActivity2.eb && mainActivity2.jb && mainActivity2.P()) {
                        if (jUptimeMillis2 >= 110 && (rawY > ad0.f(mainActivity2, 18.0f) || rawX > ad0.f(mainActivity2, 24.0f))) {
                            mainActivity2.k.removeCallbacks(mainActivity2.qb);
                            mainActivity2.E();
                        }
                    } else if (mainActivity2.eb && !mainActivity2.fb) {
                        if (rawX <= ad0.f(mainActivity2, 14.0f) || Math.abs(rawY) >= ad0.f(mainActivity2, 68.0f) || mainActivity2.Ma == null) {
                            LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity2.Ma;
                            if (liquidGlass$CircleIconButton != null) {
                                liquidGlass$CircleIconButton.setTranslationX(0.0f);
                                mainActivity2.Ma.setScaleX(1.0f);
                                mainActivity2.Ma.setScaleY(1.0f);
                                mainActivity2.Ma.setActive(false, mainActivity2.d);
                            }
                        } else {
                            float fR = MainActivity.R(rawX / ad0.f(mainActivity2, 62.0f), 0.0f, 1.0f);
                            mainActivity2.Ma.setTranslationX((-fR) * ad0.f(mainActivity2, 8.0f));
                            float f2 = (0.2f * fR) + 1.0f;
                            mainActivity2.Ma.setScaleX(f2);
                            mainActivity2.Ma.setScaleY(f2);
                            mainActivity2.Ma.setActive(fR >= 0.78f, mainActivity2.d);
                            if (fR >= 1.0f) {
                                if (mainActivity2.eb && !mainActivity2.fb) {
                                    mainActivity2.fb = true;
                                    yh.m(mainActivity2.Ka, 2);
                                    mainActivity2.Ka.setState(true, true);
                                    mainActivity2.P3(true, true);
                                }
                            }
                        }
                        float f3 = ad0.f(mainActivity2, 12.0f);
                        if (rawY > f3) {
                            f = rawY - f3;
                        } else {
                            f = rawY < (-f3) ? rawY + f3 : 0.0f;
                        }
                        if (Math.abs(f) > 0.0f && mainActivity2.e0 != null) {
                            ValueAnimator valueAnimator = mainActivity2.m2;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float fC2 = mainActivity2.C();
                            float fR2 = MainActivity.R((float) (Math.pow(2.0d, f / ad0.f(mainActivity2, 135.0f)) * ((double) mainActivity2.mb)), mainActivity2.i2 * fC2, mainActivity2.j2 * fC2);
                            float fR3 = MainActivity.R(fR2 / fC2, mainActivity2.i2, mainActivity2.j2);
                            if (Math.abs(fR3 - mainActivity2.k2) > 0.002f) {
                                mainActivity2.k2 = fR3;
                                mainActivity2.e5();
                                mainActivity2.u3(false);
                                float fLog = (float) Math.log(Math.max(0.1f, fR2));
                                long jUptimeMillis3 = SystemClock.uptimeMillis();
                                if (Math.abs(fLog - mainActivity2.nb) >= 0.16f && jUptimeMillis3 - mainActivity2.pb >= 32) {
                                    mainActivity2.nb = fLog;
                                    mainActivity2.pb = jUptimeMillis3;
                                    yh.m(mainActivity2.Ka, 0);
                                }
                            }
                        }
                    }
                }
                return true;
            default:
                vt vtVar = (vt) this.b;
                vtVar.getClass();
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    if (!vtVar.r) {
                        vtVar.r = true;
                        yh.m(view, 0);
                        vtVar.k();
                    }
                } else {
                    if (actionMasked2 != 1 && actionMasked2 != 3) {
                        return false;
                    }
                    if (vtVar.r) {
                        vtVar.r = false;
                        vtVar.k();
                    }
                }
                return true;
        }
    }
}
