package com.ellioxf.smoothcam;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import defpackage.ad0;
import defpackage.yc0;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$ShutterButton extends View {
    public static final /* synthetic */ int q = 0;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public float g;
    public float h;
    public boolean i;
    public long j;
    public SweepGradient k;
    public final Matrix l;
    public float m;
    public float n;
    public ValueAnimator o;
    public ValueAnimator p;

    public LiquidGlass$ShutterButton(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new RectF();
        this.g = 0.0f;
        this.h = 1.0f;
        this.i = false;
        this.j = 0L;
        this.l = new Matrix();
        this.m = -1.0f;
        this.n = -1.0f;
        setClickable(true);
        setFocusable(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ad0.g(context, 3.6f));
        paint.setColor(-117440513);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(587202559);
        paint3.setStyle(style);
        paint3.setColor(-1);
    }

    public final void a(float f, long j, TimeInterpolator timeInterpolator) {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.h, f);
        this.p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j);
        this.p.setInterpolator(timeInterpolator);
        this.p.addUpdateListener(new yc0(this, 1));
        this.p.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth() * 0.5f;
        float height = getHeight() * 0.5f;
        float fMin = Math.min(width, height) - ad0.g(getContext(), 0.75f);
        if (this.i) {
            fMin -= ad0.g(getContext(), 4.2f);
        }
        float f = this.h;
        float f2 = fMin * f;
        float f3 = ((((fMin * 0.43f) * f) - f2) * this.g) + f2;
        float fG = ((ad0.g(getContext(), 9.0f) - f3) * this.g) + f3;
        boolean z = this.i;
        RectF rectF = this.f;
        if (z) {
            if (this.k == null || Math.abs(width - this.m) > 1.0f || Math.abs(height - this.n) > 1.0f) {
                this.m = width;
                this.n = height;
                this.k = new SweepGradient(width, height, new int[]{-37987, -3180557, -9532417, -11738926, -26014, -37987}, (float[]) null);
            }
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.j) * 0.001f;
            float fSin = (((float) Math.sin(2.8f * fUptimeMillis)) * 0.15f) + 0.85f;
            Matrix matrix = this.l;
            matrix.setRotate((fUptimeMillis * 65.0f) % 360.0f, width, height);
            this.k.setLocalMatrix(matrix);
            float fG2 = ad0.g(getContext(), 2.2f);
            rectF.set((width - f3) - fG2, (height - f3) - fG2, width + f3 + fG2, height + f3 + fG2);
            float f4 = fG2 + fG;
            Paint paint = this.d;
            paint.setShader(this.k);
            paint.setAlpha(Math.round(fSin * 95.0f));
            paint.setStrokeWidth(ad0.g(getContext(), 4.8f));
            canvas.drawRoundRect(rectF, f4, f4, paint);
            paint.setAlpha(245);
            paint.setStrokeWidth(ad0.g(getContext(), 2.4f));
            canvas.drawRoundRect(rectF, f4, f4, paint);
            paint.setShader(null);
            postInvalidateOnAnimation();
        }
        rectF.set(width - f3, height - f3, width + f3, height + f3);
        canvas.drawRoundRect(rectF, fG, fG, this.e);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            a(0.87f, ad0.a(90L), ad0.j);
        } else if (actionMasked == 1 || actionMasked == 3) {
            a(1.0f, ad0.a(340L), ad0.h);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAiComposeRing(boolean z) {
        if (this.i != z) {
            this.i = z;
            if (z) {
                this.j = SystemClock.uptimeMillis();
            }
            invalidate();
        }
    }

    public void setPressedVisual(boolean z) {
        a(z ? 0.87f : 1.0f, ad0.a(z ? 90L : 340L), z ? ad0.j : ad0.h);
    }

    public void setQuickTakeVisual(boolean z) {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g = 0.0f;
        this.e.setColor(z ? -50384 : -1);
        a(z ? 0.74f : 1.0f, ad0.a(220L), ad0.h);
    }

    public void setState(boolean z, boolean z2) {
        this.e.setColor(z ? -50384 : -1);
        float f = z2 ? 1.0f : 0.0f;
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.g, f);
        this.o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(350L));
        this.o.setInterpolator(ad0.g);
        this.o.addUpdateListener(new yc0(this, 0));
        this.o.start();
        invalidate();
    }
}
