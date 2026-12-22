package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class uc extends View {
    public boolean d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public ValueAnimator i;
    public ValueAnimator j;
    public xc k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final RectF q;
    public final RectF r;
    public final Matrix s;
    public LinearGradient t;
    public final ArgbEvaluator u;

    public uc(Context context) {
        super(context);
        this.d = false;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = false;
        Paint paint = new Paint(1);
        this.l = paint;
        Paint paint2 = new Paint(1);
        this.m = paint2;
        Paint paint3 = new Paint(1);
        this.n = paint3;
        Paint paint4 = new Paint(1);
        this.o = paint4;
        Paint paint5 = new Paint(1);
        this.p = paint5;
        this.q = new RectF();
        this.r = new RectF();
        this.s = new Matrix();
        this.u = new ArgbEvaluator();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint4.setStyle(Paint.Style.STROKE);
        paint5.setStyle(style);
        paint5.setColor(838860800);
    }

    public final void a(boolean z) {
        float f = z ? 1.0f : 0.0f;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f, f);
        this.j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 130L : 290L));
        this.j.setInterpolator(z ? ad0.j : ad0.h);
        this.j.addUpdateListener(new tc(this, 0));
        this.j.start();
    }

    public final void b(boolean z, boolean z2) {
        this.d = z;
        float f = z ? 1.0f : 0.0f;
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.i = null;
        }
        if (!z2) {
            this.e = f;
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.e, f);
        this.i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(290L));
        this.i.setInterpolator(ad0.h);
        this.i.addUpdateListener(new tc(this, 1));
        this.i.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.i = null;
        }
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.j = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 1.0f || height <= 1.0f) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, this.e));
        float fMax2 = Math.max(0.0f, Math.min(1.0f, this.f));
        float f = height * 0.5f;
        RectF rectF = this.q;
        rectF.set(0.0f, 0.0f, width, height);
        int iIntValue = ((Integer) this.u.evaluate(fMax, -13027011, -13318311)).intValue();
        Paint paint = this.l;
        paint.setColor(iIntValue);
        canvas.drawRoundRect(rectF, f, f, paint);
        float f2 = 0.1f * height;
        float f3 = 0.56f * width;
        float f4 = 2.0f * f2;
        float fSin = (float) Math.sin(((double) fMax) * 3.141592653589793d);
        float f5 = ((0.22f * fMax2) + (0.16f * fSin) + 1.0f) * f3;
        float f6 = (fMax * ((width - f4) - f3)) + (f3 * 0.5f) + f2;
        float f7 = (height - f4) * ((0.3f * fMax2) + (1.0f - (fSin * 0.08f))) * 0.5f;
        Paint paint2 = this.p;
        paint2.setColor(Color.argb(Math.round(52.0f - (12.0f * fMax2)), 0, 0, 0));
        RectF rectF2 = this.r;
        float f8 = f5 * 0.5f;
        float f9 = f6 - f8;
        float f10 = f - f7;
        float f11 = f2 * 0.5f;
        float f12 = f8 + f6;
        float f13 = f + f7;
        rectF2.set(f9, f10 + f11, f12, f11 + f13);
        canvas.drawRoundRect(rectF2, f7, f7, paint2);
        int iRound = Math.round(255.0f - (29.0f * fMax2));
        Paint paint3 = this.m;
        paint3.setColor(Color.argb(Math.max(224, iRound), 255, 255, 255));
        rectF2.set(f9, f10, f12, f13);
        canvas.drawRoundRect(rectF2, f7, f7, paint3);
        if (fMax2 > 0.02f) {
            if (this.t == null) {
                this.t = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1895825407, 419430399, 83886079, 1117710591}, new float[]{0.0f, 0.35f, 0.72f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.s;
            matrix.setScale(1.0f, Math.max(1.0f, f7));
            matrix.postTranslate(f6, f);
            this.t.setLocalMatrix(matrix);
            Paint paint4 = this.n;
            paint4.setShader(this.t);
            paint4.setAlpha(Math.round(255.0f * fMax2));
            canvas.drawRoundRect(rectF2, f7, f7, paint4);
            Paint paint5 = this.o;
            paint5.setStrokeWidth(Math.max(1.2f, height * 0.05f));
            paint5.setColor(Color.argb(Math.round(fMax2 * 240.0f), 255, 255, 255));
            canvas.drawRoundRect(rectF2, f7, f7, paint5);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.g = motionEvent.getX();
            this.h = false;
            a(true);
            return true;
        }
        if (actionMasked == 2) {
            if (Math.abs(motionEvent.getX() - this.g) > getHeight() * 0.25f) {
                this.h = true;
            }
            if (this.h) {
                this.e = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / Math.max(1.0f, getWidth())));
                invalidate();
            }
            return true;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return super.onTouchEvent(motionEvent);
        }
        a(false);
        if (actionMasked == 1) {
            boolean z2 = this.d;
            if (!this.h ? !z2 : this.e >= 0.5f) {
                z = true;
            }
            b(z, true);
            xc xcVar = this.k;
            if (xcVar != null && z != z2) {
                xcVar.b(z);
            }
        } else {
            b(this.d, true);
        }
        return true;
    }
}
