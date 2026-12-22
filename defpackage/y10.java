package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y10 extends View {
    public final Rect A;
    public final RectF B;
    public final RectF C;
    public final Bitmap[] d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public boolean j;
    public boolean k;
    public float l;
    public ValueAnimator m;
    public q10 n;
    public int o;
    public int p;
    public float q;
    public boolean r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public y10(Activity activity) {
        super(activity);
        this.d = new Bitmap[12];
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = false;
        this.k = false;
        this.l = 0.5f;
        this.o = 0;
        this.p = -1;
        this.q = 0.0f;
        this.r = false;
        this.s = new Paint(1);
        this.t = new Paint(1);
        Paint paint = new Paint(1);
        this.u = paint;
        this.v = new Paint(1);
        Paint paint2 = new Paint(1);
        this.w = paint2;
        this.x = new Paint(1);
        this.y = new Paint(1);
        Paint paint3 = new Paint(1);
        this.z = paint3;
        this.A = new Rect();
        this.B = new RectF();
        this.C = new RectF();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint3.setStyle(style);
        paint3.setShadowLayer(6.0f, 0.0f, 1.5f, 1996488704);
    }

    public final void a(float f) {
        RectF rectF = this.C;
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - rectF.left) / Math.max(1.0f, rectF.width())));
        long jMin = Math.min(this.e / 3, 350L);
        int iRound = Math.round(24.0f * fMax);
        if (iRound != this.p) {
            this.p = iRound;
            yh.m(this, 0);
        }
        long jRound = Math.round(fMax * this.e);
        int i = this.o;
        if (i == 1) {
            long jMax = Math.max(0L, Math.min(this.g - jMin, jRound));
            this.f = jMax;
            this.i = jMax;
            this.l = jMax / this.e;
            invalidate();
            q10 q10Var = this.n;
            if (q10Var != null) {
                q10Var.b(this.f, this.g);
                this.n.a(b(this.l), this.f, true);
                return;
            }
            return;
        }
        if (i == 2) {
            long jMin2 = Math.min(this.e, Math.max(this.f + jMin, jRound));
            this.g = jMin2;
            this.i = jMin2;
            this.l = jMin2 / this.e;
            invalidate();
            q10 q10Var2 = this.n;
            if (q10Var2 != null) {
                q10Var2.b(this.f, this.g);
                this.n.a(b(this.l), this.g, true);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m = null;
        }
        long jMax2 = Math.max(this.f, Math.min(this.g, jRound));
        this.i = jMax2;
        this.l = jMax2 / this.e;
        this.k = true;
        invalidate();
        q10 q10Var3 = this.n;
        if (q10Var3 != null) {
            q10Var3.a(b(this.l), this.i, false);
        }
    }

    public final float b(float f) {
        RectF rectF = this.C;
        return (rectF.width() * Math.max(0.0f, Math.min(1.0f, f))) + rectF.left;
    }

    public final void c(long j) {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m = null;
        }
        for (int i = 0; i < 12; i++) {
            Bitmap[] bitmapArr = this.d;
            Bitmap bitmap = bitmapArr[i];
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmapArr[i].recycle();
            }
            bitmapArr[i] = null;
        }
        long jMax = Math.max(0L, j);
        this.e = jMax;
        this.f = 0L;
        this.g = jMax;
        long j2 = jMax / 2;
        this.h = j2;
        this.i = j2;
        this.l = 0.5f;
        this.k = false;
        invalidate();
    }

    public final void d(long j) {
        long j2 = this.e;
        if (j2 > 0) {
            j = Math.min(j2, j);
        }
        long jMax = Math.max(0L, j);
        this.h = jMax;
        this.i = jMax;
        long j3 = this.e;
        this.l = j3 > 0 ? jMax / j3 : 0.5f;
        this.k = true;
        invalidate();
    }

    public final void e(long j, long j2) {
        long jMax;
        long jMax2 = Math.max(0L, j);
        this.f = jMax2;
        if (j2 > 0) {
            long j3 = this.e;
            if (j3 <= 0) {
                j3 = j2;
            }
            jMax = Math.max(jMax2, Math.min(j3, j2));
        } else {
            jMax = this.e;
        }
        this.g = jMax;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x013b  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float fMax;
        float f2;
        int i;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f3 = getResources().getDisplayMetrics().density;
        float f4 = f3 * 10.0f;
        float f5 = height;
        float f6 = f5 - f4;
        if (f6 <= 4.0f) {
            return;
        }
        float f7 = f3 * 14.0f;
        RectF rectF = this.C;
        float f8 = f3 * 2.0f;
        float f9 = width;
        rectF.set(f7, f4 + f8, f9 - f7, f5 - f8);
        if (this.e > 0 && rectF.width() > 1.0f) {
            float fWidth = (rectF.width() * Math.max(0.0f, Math.min(1.0f, this.h / this.e))) + rectF.left;
            Paint paint = this.x;
            paint.setColor(this.j ? -419430401 : -14934492);
            canvas.drawCircle(fWidth, f3 * 4.0f, 2.3f * f3, paint);
        }
        Paint paint2 = this.s;
        paint2.setColor(this.j ? -14144717 : -1197826908);
        float f10 = 1.0f;
        RectF rectF2 = rectF;
        canvas.drawRoundRect(0.0f, f4, f9, f5, f4, f4, paint2);
        float fWidth2 = rectF2.width() / 12.0f;
        int i2 = 0;
        while (i2 < 12) {
            RectF rectF3 = rectF2;
            float f11 = (i2 * fWidth2) + rectF3.left;
            float f12 = f11 + fWidth2 + 0.5f;
            Bitmap bitmap = this.d[i2];
            if (bitmap == null || bitmap.isRecycled()) {
                f4 = f4;
            } else {
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                if (width2 <= 0 || height2 <= 0) {
                    f4 = f4;
                } else {
                    float fMax2 = fWidth2 / Math.max(f10, rectF3.height());
                    float f13 = width2;
                    float f14 = height2;
                    float f15 = f13 / f14;
                    Rect rect = this.A;
                    if (f15 > fMax2) {
                        int iE = z1.e(f14, fMax2, 1);
                        int iMax = Math.max(0, (width2 - iE) / 2);
                        rect.set(iMax, 0, Math.min(width2, iE + iMax), height2);
                    } else {
                        int iMax2 = Math.max(1, Math.round(f13 / Math.max(0.01f, fMax2)));
                        int iMax3 = Math.max(0, (height2 - iMax2) / 2);
                        rect.set(0, iMax3, width2, Math.min(height2, iMax2 + iMax3));
                    }
                    RectF rectF4 = this.B;
                    rectF4.set(f11, rectF3.top, f12, rectF3.bottom);
                    canvas.drawBitmap(bitmap, rect, rectF4, (Paint) null);
                }
            }
            i2++;
            rectF2 = rectF3;
            f6 = f6;
            f5 = f5;
            f4 = f4;
            f10 = 1.0f;
        }
        float f16 = f4;
        float f17 = f5;
        float f18 = f6;
        RectF rectF5 = rectF2;
        long j = this.e;
        if (j > 0) {
            float f19 = this.f / j;
            f = 1.0f;
            fMax = Math.max(0.0f, Math.min(1.0f, f19));
        } else {
            f = 1.0f;
            fMax = 0.0f;
        }
        long j2 = this.e;
        float fMax3 = j2 > 0 ? Math.max(fMax, Math.min(f, this.g / j2)) : 1.0f;
        float fWidth3 = (rectF5.width() * fMax) + rectF5.left;
        float fWidth4 = (rectF5.width() * fMax3) + rectF5.left;
        Paint paint3 = this.t;
        paint3.setColor(-1728053248);
        float f20 = rectF5.left;
        if (fWidth3 > f20 + 1.0f) {
            f2 = 0.01f;
            canvas.drawRect(f20, rectF5.top, fWidth3, rectF5.bottom, paint3);
        } else {
            f2 = 0.01f;
        }
        float f21 = rectF5.right;
        if (fWidth4 < f21 - 1.0f) {
            canvas.drawRect(fWidth4, rectF5.top, f21, rectF5.bottom, paint3);
        }
        boolean z = fMax > f2 || fMax3 < 0.99f;
        int i3 = -13312;
        if (z) {
            i = -13312;
        } else {
            i = this.j ? -1426063361 : -1197826908;
        }
        Paint paint4 = this.u;
        paint4.setColor(i);
        float f22 = f3 * 2.2f;
        paint4.setStrokeWidth(f22);
        float f23 = rectF5.top;
        canvas.drawLine(fWidth3, f23, fWidth4, f23, paint4);
        float f24 = rectF5.bottom;
        canvas.drawLine(fWidth3, f24, fWidth4, f24, paint4);
        Paint paint5 = this.v;
        if (!z) {
            i3 = this.j ? -11841703 : -6644572;
        }
        paint5.setColor(i3);
        float f25 = f3 * 1.5f;
        float f26 = f3 * 7.0f;
        canvas.drawRoundRect(fWidth3 - f7, f16, fWidth3 + f25, f17, f26, f26, paint5);
        canvas.drawRoundRect(fWidth4 - f25, f16, fWidth4 + f7, f17, f26, f26, paint5);
        Paint paint6 = this.w;
        paint6.setColor(z ? -15460837 : -1);
        paint6.setStrokeWidth(1.9f * f3);
        float f27 = (f18 * 0.5f) + f16;
        float f28 = f7 * 0.5f;
        float f29 = fWidth3 - f28;
        float f30 = f29 + f22;
        float f31 = f3 * 4.5f;
        float f32 = f27 - f31;
        float f33 = f29 - f8;
        canvas.drawLine(f30, f32, f33, f27, paint6);
        float f34 = f27 + f31;
        canvas.drawLine(f33, f27, f30, f34, paint6);
        float f35 = f28 + fWidth4;
        float f36 = f35 - f22;
        float f37 = f35 + f8;
        canvas.drawLine(f36, f32, f37, f27, paint6);
        canvas.drawLine(f37, f27, f36, f34, paint6);
        if (!this.k || rectF5.width() <= 1.0f) {
            return;
        }
        float fMax4 = Math.max((f3 * 4.0f) + fWidth2, 24.0f * f3);
        float f38 = 0.4f * fMax4;
        float fMax5 = Math.max(fWidth3 + f38, Math.min(fWidth4 - f38, b(this.l)));
        float f39 = fMax4 * 0.5f;
        float f40 = fMax5 - f39;
        float f41 = fMax5 + f39;
        Paint paint7 = this.y;
        paint7.setColor(419430399);
        float f42 = f3 * 5.0f;
        canvas.drawRoundRect(f40, f16, f41, f17, f42, f42, paint7);
        Paint paint8 = this.z;
        paint8.setColor(-1);
        paint8.setStrokeWidth(2.6f * f3);
        float f43 = f3 * 1.0f;
        canvas.drawRoundRect(f40, f16 + f43, f41, f17 - f43, f42, f42, paint8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 3;
        if (this.e > 0) {
            RectF rectF = this.C;
            if (rectF.width() > 1.0f) {
                float f = getResources().getDisplayMetrics().density;
                float f2 = 14.0f * f;
                float f3 = this.f;
                float f4 = this.e;
                float f5 = this.g / f4;
                float fWidth = (rectF.width() * (f3 / f4)) + rectF.left;
                float fWidth2 = (rectF.width() * f5) + rectF.left;
                float x = motionEvent.getX();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.q = x;
                    this.r = false;
                    float f6 = f * 22.0f;
                    float f7 = f2 * 0.5f;
                    if (Math.abs(x - (fWidth - f7)) <= f6) {
                        this.o = 1;
                    } else if (Math.abs(x - (fWidth2 + f7)) <= f6) {
                        this.o = 2;
                    } else {
                        this.o = 3;
                    }
                    this.p = -1;
                    int i2 = this.o;
                    if (i2 == 1 || i2 == 2) {
                        a(x);
                    }
                    return true;
                }
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (Math.abs(x - this.q) > f * 6.0f) {
                            this.r = true;
                        }
                        a(x);
                        return true;
                    }
                    if (actionMasked != 3) {
                        return true;
                    }
                }
                if (this.o == 3 && !this.r) {
                    long jMax = Math.max(this.f, Math.min(this.g, Math.round(((Math.max(0, Math.min(11, (int) (Math.max(0.0f, Math.min(1.0f, (x - rectF.left) / Math.max(1.0f, rectF.width()))) * 12.0f))) + 0.5f) / 12.0f) * this.e)));
                    float f8 = jMax / this.e;
                    this.i = jMax;
                    this.k = true;
                    yh.m(this, 0);
                    ValueAnimator valueAnimator = this.m;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.l, Math.max(0.0f, Math.min(1.0f, f8)));
                    this.m = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(ad0.a(240L));
                    this.m.setInterpolator(ad0.g);
                    this.m.addUpdateListener(new cm(this, i));
                    this.m.start();
                    q10 q10Var = this.n;
                    if (q10Var != null) {
                        q10Var.a(b(f8), jMax, false);
                    }
                }
                this.o = 0;
                return true;
            }
        }
        return false;
    }
}
