package com.ellioxf.smoothcam;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.LiquidGlass$LiquidModeSwitcher;
import defpackage.ad0;
import defpackage.ed0;
import defpackage.if0;
import defpackage.jc0;
import defpackage.nc0;
import defpackage.nd0;
import defpackage.pc0;
import defpackage.qc0;
import defpackage.rc0;
import defpackage.sc0;
import defpackage.w0;
import defpackage.x1;
import defpackage.yh;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$LiquidModeSwitcher extends FrameLayout {
    public static final /* synthetic */ int L = 0;
    public rc0 A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final x1 K;
    public final String[] d;
    public final jc0 e;
    public final int f;
    public final int g;
    public final int h;
    public final LiquidGlass$LiquidGlassPanel i;
    public final LiquidGlass$LiquidGlassPanel j;
    public final qc0 k;
    public final RuntimeShader l;
    public final float[] m;
    public final float[] n;
    public final float[] o;
    public int p;
    public float q;
    public float r;
    public long s;
    public final ed0 t;
    public int u;
    public int v;
    public ValueAnimator w;
    public ValueAnimator x;
    public ValueAnimator y;
    public sc0 z;

    public LiquidGlass$LiquidModeSwitcher(MainActivity mainActivity, jc0 jc0Var) {
        super(mainActivity);
        this.d = new String[]{"TIME-LAPSE", "SLO-MO", "CINEMATIC", "VIDEO", "PHOTO", "PORTRAIT", "XPAN", "NIGHT", "PRO"};
        this.m = new float[9];
        this.n = new float[9];
        this.o = new float[9];
        this.p = 4;
        this.q = 4.0f;
        this.r = 4.0f;
        this.s = 0L;
        this.t = new ed0();
        this.u = 4;
        this.v = -10742;
        this.B = 0.0f;
        this.C = 0.0f;
        this.D = 1.0f;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = new x1(16, this);
        this.e = jc0Var;
        setClickable(true);
        setClipChildren(false);
        setClipToPadding(false);
        this.f = ad0.f(mainActivity, 4.0f);
        this.g = ad0.f(mainActivity, 38.0f);
        this.h = ViewConfiguration.get(mainActivity).getScaledTouchSlop();
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                w0.n();
                this.l = w0.b();
            } catch (Exception unused) {
                this.l = null;
            }
        }
        qc0 qc0Var = new qc0(this, mainActivity);
        this.k = qc0Var;
        qc0Var.a();
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(mainActivity, jc0Var);
        this.i = liquidGlass$LiquidGlassPanel;
        liquidGlass$LiquidGlassPanel.setTintColor(840046116);
        liquidGlass$LiquidGlassPanel.setRimHighlightColor(1258291199);
        addView(liquidGlass$LiquidGlassPanel, new FrameLayout.LayoutParams(ad0.f(mainActivity, 214.0f), (this.f * 2) + this.g, 17));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(mainActivity, jc0Var);
        this.j = liquidGlass$LiquidGlassPanel2;
        liquidGlass$LiquidGlassPanel2.setTintColor(974132258);
        liquidGlass$LiquidGlassPanel2.setRimHighlightColor(687865855);
        addView(liquidGlass$LiquidGlassPanel2, new FrameLayout.LayoutParams(Math.round(this.n[4]), this.g, 17));
        addView(qc0Var, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public final void a() {
        jc0 jc0Var;
        int width = getWidth();
        float fC = c(this.q);
        float fMin = Math.min(1.0f, Math.abs(this.G));
        ed0 ed0Var = this.t;
        float fA = ed0Var.a();
        float fB = ed0Var.b();
        float f = this.E;
        float fX = z1.x(fMin, 0.05f, (0.12f * f) + 1.0f, fA);
        float fC2 = z1.C(fMin, 0.03f, (f * 0.22f) + 1.0f, fB);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
        ViewGroup.LayoutParams layoutParams = liquidGlass$LiquidGlassPanel.getLayoutParams();
        int iRound = Math.round(fC);
        if (layoutParams != null && layoutParams.width != iRound) {
            layoutParams.width = iRound;
            liquidGlass$LiquidGlassPanel.setLayoutParams(layoutParams);
        }
        liquidGlass$LiquidGlassPanel.setScaleX(fX);
        liquidGlass$LiquidGlassPanel.setScaleY(fC2);
        float f2 = ed0Var.g;
        float f3 = ed0Var.h;
        if (f3 < 0.015f) {
            f3 = 0.0f;
        }
        liquidGlass$LiquidGlassPanel.setMovingGlint(f2, Math.max(f3, this.E * 0.45f));
        liquidGlass$LiquidGlassPanel.setTintColor(Color.argb(Math.max(30, Math.round(58.0f - (this.E * 22.0f))), 16, 21, 36));
        liquidGlass$LiquidGlassPanel.setRimHighlightColor(Color.argb(z1.d(this.E, 34.0f, 40.0f), 255, 255, 255));
        liquidGlass$LiquidGlassPanel.setTranslationX(0.0f);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.i;
        if (width > 0) {
            int iRound2 = Math.round(b(width));
            ViewGroup.LayoutParams layoutParams2 = liquidGlass$LiquidGlassPanel2.getLayoutParams();
            if (layoutParams2 != null && layoutParams2.width != iRound2) {
                layoutParams2.width = iRound2;
                liquidGlass$LiquidGlassPanel2.setLayoutParams(layoutParams2);
            }
        }
        liquidGlass$LiquidGlassPanel2.setTintColor(Color.argb(Math.round((1.0f - this.F) * 50.0f), 18, 22, 36));
        liquidGlass$LiquidGlassPanel2.setRimHighlightColor(Color.argb(Math.round((1.0f - this.F) * 74.0f), 255, 255, 255));
        liquidGlass$LiquidGlassPanel2.setAlpha(Math.max(0.0f, 1.0f - (this.F * 1.05f)));
        boolean zO = jc0.o();
        qc0 qc0Var = this.k;
        if (!zO && Build.VERSION.SDK_INT >= 33 && this.l != null && qc0Var.getWidth() > 0 && qc0Var.getHeight() > 0) {
            if (this.E <= 0.01f || ((jc0Var = this.e) != null && jc0Var.F == LiquidGlass$GlassMode.f)) {
                qc0Var.setRenderEffect(null);
            } else {
                try {
                    float width2 = qc0Var.getWidth() * 0.5f;
                    float height = qc0Var.getHeight() * 0.5f;
                    float f4 = fC * 0.5f * fX;
                    float f5 = this.g * 0.5f * fC2;
                    this.l.setFloatUniform("uCenter", width2, height);
                    this.l.setFloatUniform("uHalfSize", f4, f5);
                    this.l.setFloatUniform("uRadius", f5);
                    this.l.setFloatUniform("uLift", this.E);
                    qc0Var.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.l, "content"));
                } catch (Throwable unused) {
                    jc0.J = true;
                    nd0.a();
                }
            }
        }
        qc0Var.invalidate();
    }

    public final float b(int i) {
        float f = i;
        float fMin = Math.min(ad0.g(getContext(), 224.0f), Math.max(ad0.g(getContext(), 168.0f), f - ad0.g(getContext(), 120.0f)));
        return ((f - fMin) * this.F) + fMin;
    }

    public final float c(float f) {
        float fMax = Math.max(0.0f, Math.min(8.0f, f));
        int iFloor = (int) Math.floor(fMax);
        int iMin = Math.min(8, iFloor + 1);
        float f2 = fMax - iFloor;
        float[] fArr = this.n;
        float f3 = fArr[iFloor];
        return z1.a(fArr[iMin], f3, f2, f3);
    }

    public final float d(float f) {
        float fG;
        float fMax = Math.max(0.0f, Math.min(8.0f, f));
        int iFloor = (int) Math.floor(fMax);
        int iMin = Math.min(8, iFloor + 1);
        float f2 = fMax - iFloor;
        float[] fArr = this.o;
        float f3 = fArr[iFloor];
        float fA = z1.a(fArr[iMin], f3, f2, f3);
        if (f < 0.0f) {
            fG = ad0.g(getContext(), 76.0f);
        } else {
            if (f <= 8.0f) {
                return fA;
            }
            f -= 8.0f;
            fG = ad0.g(getContext(), 76.0f);
        }
        return (fG * f) + fA;
    }

    public final void e(RectF rectF) {
        int[] iArr = new int[2];
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
        liquidGlass$LiquidGlassPanel.getLocationInWindow(iArr);
        int i = iArr[0];
        rectF.set(i, iArr[1], liquidGlass$LiquidGlassPanel.getWidth() + i, liquidGlass$LiquidGlassPanel.getHeight() + iArr[1]);
    }

    public final void f() {
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
        liquidGlass$LiquidGlassPanel.setVisibility(0);
        liquidGlass$LiquidGlassPanel.animate().cancel();
        liquidGlass$LiquidGlassPanel.setScaleX(1.09f);
        liquidGlass$LiquidGlassPanel.setScaleY(1.12f);
        liquidGlass$LiquidGlassPanel.animate().scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(320L)).setInterpolator(ad0.h).start();
    }

    public final void g(int i, boolean z) {
        sc0 sc0Var;
        int i2 = 1;
        int i3 = 0;
        int iMax = Math.max(0, Math.min(8, i));
        if (isEnabled() || !z) {
            boolean z2 = this.p != iMax;
            this.p = iMax;
            if (z && z2 && this.u != iMax) {
                yh.m(this, 1);
            }
            this.u = iMax;
            float f = this.q;
            float f2 = iMax;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            this.w = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(ad0.a(360L));
            this.w.setInterpolator(ad0.g);
            this.w.addUpdateListener(new nc0(this, i3));
            this.w.addListener(new pc0(this, i2));
            this.w.start();
            if (z && z2 && (sc0Var = this.z) != null) {
                CaptureResult.Key key = MainActivity.Gb;
                ((if0) sc0Var).b.r2(iMax);
            }
        }
    }

    public LiquidGlass$LiquidGlassPanel getDockBgPanel() {
        return this.i;
    }

    public final void h(final boolean z) {
        int i = 0;
        if (this.I == z) {
            return;
        }
        this.I = z;
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.x = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 190L : 340L));
        this.x.setInterpolator(z ? ad0.g : ad0.h);
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oc0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i2 = LiquidGlass$LiquidModeSwitcher.L;
                LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = this.a;
                liquidGlass$LiquidModeSwitcher.getClass();
                liquidGlass$LiquidModeSwitcher.E = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                if (!z) {
                    liquidGlass$LiquidModeSwitcher.G *= 0.85f;
                }
                liquidGlass$LiquidModeSwitcher.a();
            }
        });
        this.x.addListener(new pc0(this, i));
        this.x.start();
    }

    public final void i(boolean z) {
        int i = 1;
        if (this.J == z) {
            return;
        }
        this.J = z;
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
        this.y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 220L : 320L));
        this.y.setInterpolator(z ? ad0.g : ad0.i);
        this.y.addUpdateListener(new nc0(this, i));
        this.y.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            a();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        int width = getWidth();
        x1 x1Var = this.K;
        ed0 ed0Var = this.t;
        if (actionMasked == 0) {
            float f = width * 0.5f;
            float fB = b(width) * 0.5f;
            float f2 = (f - fB) - ad0.f(getContext(), 6.0f);
            float f3 = f + fB + ad0.f(getContext(), 6.0f);
            if (this.F < 0.3f && (x < f2 || x > f3)) {
                return false;
            }
            removeCallbacks(x1Var);
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.B = x;
            this.C = x;
            float f4 = this.q;
            this.D = f4;
            this.r = f4;
            this.s = System.nanoTime();
            this.G = 0.0f;
            ed0Var.c();
            this.H = false;
            this.u = Math.max(0, Math.min(8, Math.round(this.q)));
            yh.m(this, 0);
            i(true);
            h(true);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float f5 = x - this.B;
                float f6 = x - this.C;
                this.C = x;
                if (!this.H && Math.abs(f5) > this.h * 0.45f) {
                    this.H = true;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (this.H) {
                    float fG = ad0.g(getContext(), 78.0f);
                    long jNanoTime = System.nanoTime();
                    float fMax = Math.max(0.004f, Math.min(0.05f, (jNanoTime - this.s) * 1.0E-9f));
                    this.s = jNanoTime;
                    this.G = (Math.max(-1.0f, Math.min(1.0f, f6 / ad0.g(getContext(), 20.0f))) * 0.4f) + (this.G * 0.6f);
                    ed0Var.d(f6 / fMax, getResources().getDisplayMetrics().density, 0.72f);
                    float f7 = this.D - (f5 / fG);
                    if (f7 < 0.0f) {
                        this.q = f7 * 0.24f;
                    } else if (f7 > 8.0f) {
                        this.q = z1.a(f7, 8.0f, 0.24f, 8.0f);
                    } else {
                        this.q = f7;
                    }
                    int iMax = Math.max(0, Math.min(8, Math.round(this.q)));
                    if (iMax != this.u) {
                        this.u = iMax;
                        yh.m(this, 1);
                    }
                    a();
                }
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        this.G = 0.0f;
        h(false);
        if (this.H) {
            g(Math.max(0, Math.min(8, Math.round(this.q))), true);
        } else if (actionMasked == 1) {
            float f8 = width * 0.5f;
            float fD = (x - f8) + d(this.q);
            int i3 = this.p;
            float f9 = Float.MAX_VALUE;
            for (int i4 = 0; i4 < 9; i4++) {
                float fAbs = Math.abs(fD - this.o[i4]);
                if (fAbs < f9) {
                    i3 = i4;
                    f9 = fAbs;
                }
            }
            if (i3 == this.p) {
                float fC = c(this.q) * 0.48f;
                if (x < f8 - fC && (i2 = this.p) > 0) {
                    i3 = i2 - 1;
                } else if (x > f8 + fC && (i = this.p) < 8) {
                    i3 = i + 1;
                }
            }
            g(i3, true);
        } else {
            g(this.p, false);
        }
        this.H = false;
        postDelayed(x1Var, 320L);
        return true;
    }

    public void setAccentColor(int i) {
        this.v = i;
        this.k.invalidate();
    }

    public void setIndicatorVisible(boolean z) {
        this.j.setVisibility(z ? 0 : 4);
    }

    public void setModeLabels(String[] strArr) {
        if (strArr == null || strArr.length != 9) {
            return;
        }
        for (int i = 0; i < 9; i++) {
            String str = strArr[i];
            if (str != null && !str.isEmpty()) {
                this.d[i] = strArr[i];
            }
        }
        this.k.a();
        a();
    }

    public void setOnExpandProgressListener(rc0 rc0Var) {
        this.A = rc0Var;
    }

    public void setOnModeSelectedListener(sc0 sc0Var) {
        this.z = sc0Var;
    }
}
