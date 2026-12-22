package com.ellioxf.smoothcam;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import defpackage.ad0;
import defpackage.ed0;
import defpackage.jc0;
import defpackage.uc0;
import defpackage.vc0;
import defpackage.w0;
import defpackage.wc0;
import defpackage.yh;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$LiquidSlider extends View {
    public static final /* synthetic */ int G = 0;
    public int A;
    public long B;
    public ValueAnimator C;
    public vc0 D;
    public wc0 E;
    public final float[] F;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final RectF l;
    public LinearGradient m;
    public final Matrix n;
    public SweepGradient o;
    public final Matrix p;
    public final RuntimeShader q;
    public final ed0 r;
    public int s;
    public int t;
    public int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public long z;

    public LiquidGlass$LiquidSlider(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.g = paint4;
        Paint paint5 = new Paint(1);
        this.h = paint5;
        Paint paint6 = new Paint(1);
        this.i = paint6;
        Paint paint7 = new Paint(1);
        this.j = paint7;
        Paint paint8 = new Paint(1);
        this.k = paint8;
        this.l = new RectF();
        this.n = new Matrix();
        this.p = new Matrix();
        this.r = new ed0();
        this.s = 100;
        this.t = 0;
        this.u = -10742;
        this.v = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = 0L;
        this.A = -1;
        this.B = 0L;
        this.F = new float[2];
        setClickable(true);
        paint.setColor(922746879);
        paint2.setColor(this.u);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setStrokeWidth(ad0.g(context, 0.8f));
        paint3.setColor(1174405119);
        paint4.setColor(1426063360);
        paint5.setColor(-167772161);
        paint6.setStyle(Paint.Style.FILL);
        paint7.setStyle(style);
        paint7.setStrokeWidth(ad0.g(context, 1.35f));
        paint7.setColor(-285212673);
        paint8.setStyle(style);
        paint8.setStrokeWidth(ad0.g(context, 1.4f));
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                w0.n();
                this.q = w0.b();
            } catch (Exception unused) {
                this.q = null;
            }
        }
    }

    public final void a(final boolean z) {
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float f = this.w;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.v, z ? 1.0f : 0.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 240L : 400L));
        this.C.setInterpolator(ad0.h);
        this.C.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tc0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i = LiquidGlass$LiquidSlider.G;
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = this.a;
                liquidGlass$LiquidSlider.getClass();
                liquidGlass$LiquidSlider.v = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float animatedFraction = valueAnimator2.getAnimatedFraction();
                if (z) {
                    liquidGlass$LiquidSlider.x = ((float) Math.sin(((double) animatedFraction) * 3.141592653589793d * 2.0d)) * ((float) Math.exp(((double) (-animatedFraction)) * 4.0d)) * 0.16f;
                } else {
                    float f2 = -animatedFraction;
                    double d = ((double) animatedFraction) * 3.141592653589793d;
                    liquidGlass$LiquidSlider.w = f * ((float) Math.exp(5.2f * f2)) * ((float) Math.cos(1.7999999523162842d * d));
                    liquidGlass$LiquidSlider.x = (-((float) Math.sin(d * 2.2d))) * ((float) Math.exp(((double) f2) * 4.5d)) * 0.14f;
                    liquidGlass$LiquidSlider.r.d(0.0f, liquidGlass$LiquidSlider.getResources().getDisplayMetrics().density, 1.0f);
                }
                liquidGlass$LiquidSlider.c();
                liquidGlass$LiquidSlider.invalidate();
            }
        });
        this.C.addListener(new uc0(this, z));
        this.C.start();
    }

    public final void b(float[] fArr) {
        float fMax = Math.max(0.0f, Math.min(1.22f, this.v));
        float fMin = Math.min(1.0f, Math.abs(this.w));
        ed0 ed0Var = this.r;
        float fA = ed0Var.a();
        float fB = ed0Var.b();
        float f = this.x;
        float fC = z1.C(f, 0.85f, 1.0f, fB);
        fArr[0] = ((0.24f * fMin) + (0.62f * fMax) + 1.0f) * ad0.g(getContext(), 13.0f) * (f + 1.0f) * fA;
        fArr[1] = (((fMax * 0.64f) + 1.0f) - (fMin * 0.12f)) * ad0.g(getContext(), 9.2f) * fC;
    }

    public final void c() {
        float[] fArr = this.F;
        if (jc0.o() || Build.VERSION.SDK_INT < 33 || this.q == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, this.v));
        if (fMax <= 0.01f) {
            setRenderEffect(null);
            return;
        }
        try {
            float fG = ad0.g(getContext(), 20.0f);
            float fMax2 = this.t / Math.max(1, this.s);
            b(fArr);
            this.q.setFloatUniform("uCenter", (Math.max(1.0f, width - (2.0f * fG)) * fMax2) + fG, height * 0.5f);
            this.q.setFloatUniform("uHalfSize", fArr[0], fArr[1]);
            this.q.setFloatUniform("uRadius", fArr[1]);
            this.q.setFloatUniform("uLift", fMax);
            setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.q, "content"));
        } catch (Exception unused) {
        }
    }

    public final void d(float f, boolean z) {
        float fG = ad0.g(getContext(), 20.0f);
        int iRound = Math.round(Math.max(0.0f, Math.min(1.0f, (f - fG) / Math.max(1.0f, getWidth() - (2.0f * fG)))) * this.s);
        int i = this.s;
        int iMax = i > 24 ? Math.max(1, i / 20) : 1;
        int i2 = iMax > 1 ? iRound / iMax : iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (z) {
            this.A = i2;
            this.B = jUptimeMillis;
            yh.m(this, 0);
        } else if (iRound != this.t) {
            if ((iRound == 0 || iRound == this.s) && jUptimeMillis - this.B >= 16) {
                this.A = i2;
                this.B = jUptimeMillis;
                yh.m(this, 1);
            } else if (i2 != this.A && jUptimeMillis - this.B >= 26) {
                this.A = i2;
                this.B = jUptimeMillis;
                yh.m(this, 0);
            }
        }
        if (iRound != this.t) {
            this.t = iRound;
            vc0 vc0Var = this.D;
            if (vc0Var != null) {
                vc0Var.a(iRound);
            }
        }
        c();
        invalidate();
    }

    public int getMax() {
        return this.s;
    }

    public int getProgress() {
        return this.t;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.C = null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            setRenderEffect(null);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fG = ad0.g(getContext(), 20.0f);
        float fG2 = ad0.g(getContext(), 6.5f);
        float f = height * 0.5f;
        float f2 = width - fG;
        float fA = z1.a(f2, fG, this.t / Math.max(1, this.s), fG);
        RectF rectF = this.l;
        float f3 = 0.5f * fG2;
        float f4 = f - f3;
        float f5 = f + f3;
        rectF.set(fG, f4, f2, f5);
        canvas.drawRoundRect(rectF, f3, f3, this.d);
        rectF.set(fG, f4, Math.max(fG2 + fG, fA), f5);
        canvas.drawRoundRect(rectF, f3, f3, this.e);
        rectF.set(fG, f4, f2, f5);
        canvas.drawRoundRect(rectF, f3, f3, this.f);
        float fMax = Math.max(0.0f, Math.min(1.0f, this.v));
        float[] fArr = this.F;
        b(fArr);
        float f6 = fArr[0];
        float f7 = fArr[1];
        Paint paint = this.g;
        paint.setColor(Color.argb(Math.round(82.0f - (30.0f * fMax)), 0, 0, 0));
        float f8 = fA - f6;
        float f9 = f - f7;
        float f10 = f6 + fA;
        float f11 = f + f7;
        rectF.set(f8, ad0.g(getContext(), 1.5f) + f9, f10, ad0.g(getContext(), 1.5f) + f11);
        canvas.drawRoundRect(rectF, f7, f7, paint);
        boolean z = (jc0.o() || Build.VERSION.SDK_INT < 33 || this.q == null) ? false : true;
        int iRound = z ? Math.round(245.0f - (213.0f * fMax)) : Math.round(245.0f - (184.0f * fMax));
        Paint paint2 = this.h;
        boolean z2 = z;
        paint2.setColor(Color.argb(Math.max(30, iRound), 245, 249, 255));
        rectF.set(f8, f9, f10, f11);
        canvas.drawRoundRect(rectF, f7, f7, paint2);
        if (fMax > 0.02f) {
            if (this.m == null) {
                this.m = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{2030043135, 452984831, 117440511, 1151265023}, new float[]{0.0f, 0.34f, 0.72f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.n;
            matrix.setScale(1.0f, Math.max(1.0f, f7));
            matrix.postTranslate(fA, f);
            this.m.setLocalMatrix(matrix);
            Paint paint3 = this.i;
            paint3.setShader(this.m);
            paint3.setAlpha(Math.round((z2 ? 165.0f : 235.0f) * fMax));
            canvas.drawRoundRect(rectF, f7, f7, paint3);
        }
        Paint paint4 = this.j;
        paint4.setStrokeWidth(ad0.g(getContext(), (0.3f * fMax) + 1.05f));
        paint4.setColor(Color.argb(Math.round((110.0f * fMax) + 112.0f), 242, 248, 255));
        canvas.drawRoundRect(rectF, f7, f7, paint4);
        ed0 ed0Var = this.r;
        float f12 = ed0Var.h;
        if (f12 < 0.015f) {
            f12 = 0.0f;
        }
        float fMax2 = Math.max(f12, 0.35f * fMax);
        if (fMax2 <= 0.02f || fMax <= 0.04f) {
            return;
        }
        if (this.o == null) {
            this.o = new SweepGradient(0.0f, 0.0f, new int[]{0, -855684988, -855650234, -868566273, -859543297, 0, 0, -855684988, -855650234, -868566273, -859543297, 0}, new float[]{0.0f, 0.06f, 0.14f, 0.22f, 0.28f, 0.34f, 0.5f, 0.56f, 0.64f, 0.72f, 0.78f, 0.84f});
        }
        Matrix matrix2 = this.p;
        matrix2.setRotate(ed0Var.g * 360.0f);
        matrix2.postTranslate(fA, f);
        this.o.setLocalMatrix(matrix2);
        Paint paint5 = this.k;
        paint5.setShader(this.o);
        paint5.setAlpha(Math.max(0, Math.min(255, Math.round(fMax2 * fMax * 125.0f))));
        canvas.drawRoundRect(rectF, f7, f7, paint5);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSize(ad0.f(getContext(), 42.0f), i2));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        ed0 ed0Var = this.r;
        if (actionMasked == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.y = motionEvent.getX();
            this.z = System.nanoTime();
            this.w = 0.0f;
            ed0Var.c();
            wc0 wc0Var = this.E;
            if (wc0Var != null) {
                wc0Var.o();
            }
            a(true);
            d(motionEvent.getX(), true);
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 1 && actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            a(false);
            wc0 wc0Var2 = this.E;
            if (wc0Var2 != null) {
                wc0Var2.l(this.t);
            }
            return true;
        }
        float x = motionEvent.getX() - this.y;
        this.y = motionEvent.getX();
        long jNanoTime = System.nanoTime();
        float fMax = Math.max(0.004f, Math.min(0.05f, (jNanoTime - this.z) * 1.0E-9f));
        this.z = jNanoTime;
        this.w = (Math.max(-1.0f, Math.min(1.0f, x / ad0.g(getContext(), 13.0f))) * 0.5f) + (this.w * 0.5f);
        ed0Var.d(x / fMax, getResources().getDisplayMetrics().density, 1.15f);
        d(motionEvent.getX(), false);
        return true;
    }

    public void setAccentColor(int i) {
        this.u = i;
        this.e.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.42f);
    }

    public void setMax(int i) {
        int iMax = Math.max(1, i);
        this.s = iMax;
        if (this.t > iMax) {
            this.t = iMax;
        }
        invalidate();
    }

    public void setOnChangeListener(vc0 vc0Var) {
        this.D = vc0Var;
    }

    public void setOnTrackingListener(wc0 wc0Var) {
        this.E = wc0Var;
    }

    public void setProgress(int i) {
        this.t = Math.max(0, Math.min(this.s, i));
        invalidate();
    }

    public void setTrackColors(int i, int i2) {
        this.d.setColor(i);
        this.f.setColor(i2);
        invalidate();
    }
}
