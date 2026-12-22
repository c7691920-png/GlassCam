package com.ellioxf.smoothcam;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import defpackage.ad0;
import defpackage.cm;
import defpackage.if0;
import defpackage.lc0;
import defpackage.yh;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$CineApertureRulerView extends View {
    public static final float[] q = {1.4f, 1.6f, 1.8f, 2.0f, 2.2f, 2.5f, 2.8f, 3.2f, 3.5f, 4.0f, 4.5f, 5.0f, 5.6f, 6.3f, 7.1f, 8.0f, 9.0f, 10.0f, 11.0f, 13.0f, 14.0f, 16.0f};
    public static final boolean[] r = {true, false, false, true, false, false, true, false, false, true, false, false, true, false, false, true, false, false, true, false, false, true};
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public float g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public long n;
    public ValueAnimator o;
    public lc0 p;

    public LiquidGlass$CineApertureRulerView(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = 6.0f;
        this.h = 6;
        this.i = -10742;
        this.j = 0.0f;
        this.k = 6.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0L;
        setClickable(true);
        setFocusable(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setColor(this.i);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setColor((this.i & 16777215) | 1107296256);
    }

    public static float a(float f) {
        float fMax = Math.max(0.0f, Math.min(22 - 1.0f, f));
        int iFloor = (int) Math.floor(fMax);
        int iMin = Math.min(21, iFloor + 1);
        float f2 = fMax - iFloor;
        float[] fArr = q;
        float f3 = fArr[iFloor];
        float fA = z1.a(fArr[iMin], f3, f2, f3);
        return fA >= 10.0f ? Math.round(fA) : Math.round(fA * 10.0f) / 10.0f;
    }

    public float getFNumber() {
        return a(this.g);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float width = getWidth();
        float height = getHeight();
        if (width <= 2.0f || height <= 2.0f) {
            return;
        }
        float f3 = 0.5f * width;
        float f4 = height * 0.52f;
        float fG = ad0.g(getContext(), 13.5f);
        float fMin = Math.min(width * 0.42f, ad0.g(getContext(), 118.0f));
        float fG2 = ad0.g(getContext(), 6.8f);
        float fG3 = ad0.g(getContext(), 7.8f);
        Paint paint = this.d;
        paint.setStrokeWidth(ad0.g(getContext(), 1.55f));
        int i = 0;
        while (i < 22) {
            float f5 = (i - this.g) * fG;
            float fAbs = Math.abs(f5);
            if (fAbs > fMin) {
                f = fG;
                f2 = fG2;
            } else {
                float fMin2 = Math.min(1.0f, fAbs / ad0.g(getContext(), 5.5f));
                f = fG;
                f2 = fG2;
                float fPow = (float) Math.pow(Math.max(0.0f, 1.0f - (fAbs / Math.max(1.0f, fMin))), 1.35d);
                boolean[] zArr = r;
                int iRound = Math.round((zArr[i] ? 215 : 138) * fPow * fMin2);
                if (iRound > 2) {
                    paint.setColor(Color.argb(iRound, 255, 255, 255));
                    float f6 = zArr[i] ? fG3 : f2;
                    float f7 = f3 + f5;
                    canvas.drawLine(f7, f4 - f6, f7, f4 + f6, paint);
                }
            }
            i++;
            fG = f;
            fG2 = f2;
        }
        float fG4 = ad0.g(getContext(), 12.2f);
        Paint paint2 = this.f;
        paint2.setStrokeWidth(ad0.g(getContext(), 4.6f));
        float f8 = f4 - fG4;
        float f9 = fG4 + f4;
        canvas.drawLine(f3, f8, f3, f9, paint2);
        Paint paint3 = this.e;
        paint3.setStrokeWidth(ad0.g(getContext(), 2.2f));
        canvas.drawLine(f3, f8, f3, f9, paint3);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSize(ad0.f(getContext(), 44.0f), i2));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float fG = ad0.g(getContext(), 13.5f);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o = null;
            }
            float x = motionEvent.getX();
            this.j = x;
            this.l = x;
            this.n = SystemClock.uptimeMillis();
            this.k = this.g;
            this.m = 0.0f;
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 1 && actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            int iMax = Math.max(0, Math.min(21, Math.round(this.g + Math.max(-3.5f, Math.min(3.5f, this.m * 0.1f)))));
            ValueAnimator valueAnimator2 = this.o;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.g, iMax);
            this.o = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(ad0.a(260L));
            this.o.setInterpolator(ad0.i);
            this.o.addUpdateListener(new cm(this, 4));
            this.o.start();
            return true;
        }
        float x2 = motionEvent.getX();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.m = ((((this.l - x2) / fG) / (Math.max(4L, jUptimeMillis - this.n) * 0.001f)) * 0.45f) + (this.m * 0.55f);
        this.l = x2;
        this.n = jUptimeMillis;
        float fMax = Math.max(0.0f, Math.min(22 - 1.0f, ((this.j - x2) / fG) + this.k));
        this.g = fMax;
        int iRound = Math.round(fMax);
        if (iRound != this.h) {
            this.h = iRound;
            yh.m(this, 0);
        }
        lc0 lc0Var = this.p;
        if (lc0Var != null) {
            float fA = a(this.g);
            MainActivity mainActivity = ((if0) lc0Var).b;
            mainActivity.w2 = fA;
            mainActivity.M4();
            mainActivity.r();
            mainActivity.q3();
        }
        invalidate();
        return true;
    }

    public void setAccentColor(int i) {
        this.i = i;
        this.e.setColor(i);
        this.f.setColor((i & 16777215) | 1107296256);
        invalidate();
    }

    public void setFNumber(float f) {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        float[] fArr = q;
        float fMax = Math.max(fArr[0], Math.min(fArr[21], f));
        float f2 = Float.MAX_VALUE;
        int i = 0;
        for (int i2 = 0; i2 < 22; i2++) {
            float fAbs = Math.abs(fArr[i2] - fMax);
            if (fAbs < f2) {
                i = i2;
                f2 = fAbs;
            }
        }
        this.g = i;
        this.h = i;
        invalidate();
    }

    public void setOnApertureChangeListener(lc0 lc0Var) {
        this.p = lc0Var;
    }
}
