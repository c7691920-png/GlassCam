package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class b20 extends View {
    public final Bitmap[] d;
    public long e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public q10 j;
    public int k;
    public int l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Rect s;
    public final RectF t;
    public final RectF u;

    public b20(Activity activity) {
        super(activity);
        this.d = new Bitmap[10];
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = false;
        this.k = 0;
        this.l = -1;
        this.m = new Paint(1);
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.o = paint;
        this.p = new Paint(1);
        Paint paint2 = new Paint(1);
        this.q = paint2;
        Paint paint3 = new Paint(1);
        this.r = paint3;
        this.s = new Rect();
        this.t = new RectF();
        this.u = new RectF();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint3.setShadowLayer(4.0f, 0.0f, 1.0f, -2013265920);
    }

    public final void a(float f) {
        RectF rectF = this.u;
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - rectF.left) / Math.max(1.0f, rectF.width())));
        long jMin = Math.min(this.e / 3, 400L);
        int iRound = Math.round(24.0f * fMax);
        if (iRound != this.l) {
            this.l = iRound;
            yh.m(this, 0);
        }
        long jRound = Math.round(fMax * this.e);
        int i = this.k;
        if (i == 1) {
            long jMax = Math.max(0L, Math.min(this.g - jMin, jRound));
            this.f = jMax;
            this.h = jMax;
        } else if (i == 2) {
            long jMin2 = Math.min(this.e, Math.max(this.f + jMin, jRound));
            this.g = jMin2;
            this.h = jMin2;
        } else {
            this.h = Math.max(this.f, Math.min(this.g, jRound));
        }
        invalidate();
        q10 q10Var = this.j;
        if (q10Var != null) {
            long j = this.f;
            long j2 = this.g;
            long j3 = this.h;
            c20 c20Var = q10Var.a;
            v10 v10Var = c20Var.p;
            v10Var.s = j;
            v10Var.t = j2;
            c20Var.L(j3);
            c20Var.c0(j3);
            c20Var.R();
            if (c20Var.g1 != null) {
                Handler handler = c20Var.g;
                o00 o00Var = c20Var.s1;
                handler.removeCallbacks(o00Var);
                handler.postDelayed(o00Var, 1000L);
            }
        }
    }

    public final void b(long j) {
        for (int i = 0; i < 10; i++) {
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
        this.h = 0L;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        float f3 = f2 * 10.0f;
        float f4 = f2 * 14.0f;
        RectF rectF = this.u;
        float f5 = f2 * 2.0f;
        float f6 = width;
        float f7 = height;
        rectF.set(f4, f5, f6 - f4, f7 - f5);
        Paint paint2 = this.m;
        paint2.setColor(this.i ? -14144717 : -1197826908);
        canvas.drawRoundRect(0.0f, 0.0f, f6, f7, f3, f3, paint2);
        float fWidth = rectF.width() / 10.0f;
        int i2 = 0;
        while (true) {
            paint = this.n;
            if (i2 >= 10) {
                break;
            }
            float f8 = (i2 * fWidth) + rectF.left;
            RectF rectF2 = this.t;
            rectF2.set(f8, rectF.top, f8 + fWidth + 0.5f, rectF.bottom);
            Bitmap bitmap = this.d[i2];
            if (bitmap == null || bitmap.isRecycled()) {
                paint.setColor(this.i ? -12960184 : -8683896);
                canvas.drawRect(rectF2, paint);
            } else {
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                Rect rect = this.s;
                rect.set(0, 0, width2, height2);
                canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
            }
            i2++;
        }
        long j = this.e;
        float fMax = j > 0 ? Math.max(0.0f, Math.min(1.0f, this.f / j)) : 0.0f;
        long j2 = this.e;
        float fMax2 = j2 > 0 ? Math.max(fMax, Math.min(1.0f, this.g / j2)) : 1.0f;
        float fWidth2 = (rectF.width() * fMax) + rectF.left;
        float fWidth3 = (rectF.width() * fMax2) + rectF.left;
        paint.setColor(-1728053248);
        float f9 = rectF.left;
        if (fWidth2 > f9) {
            f = 0.0f;
            canvas.drawRect(f9, rectF.top, fWidth2, rectF.bottom, paint);
        } else {
            f = 0.0f;
        }
        float f10 = rectF.right;
        if (fWidth3 < f10) {
            canvas.drawRect(fWidth3, rectF.top, f10, rectF.bottom, paint);
        }
        boolean z = fMax > 0.01f || fMax2 < 0.99f;
        int i3 = -13312;
        if (z) {
            i = -13312;
        } else {
            i = this.i ? -1426063361 : -1197826908;
        }
        Paint paint3 = this.o;
        paint3.setColor(i);
        paint3.setStrokeWidth(2.4f * f2);
        float f11 = f2 * 1.2f;
        canvas.drawRect(fWidth2, f11, fWidth3, f7 - f11, paint3);
        Paint paint4 = this.p;
        if (!z) {
            i3 = this.i ? -11841703 : -6644572;
        }
        paint4.setColor(i3);
        float f12 = f2 * 1.5f;
        float f13 = f2 * 7.0f;
        canvas.drawRoundRect(fWidth2 - f4, 0.0f, fWidth2 + f12, f7, f13, f13, paint4);
        canvas.drawRoundRect(fWidth3 - f12, 0.0f, fWidth3 + f4, f7, f13, f13, paint4);
        Paint paint5 = this.q;
        paint5.setColor(z ? -15460837 : -1);
        paint5.setStrokeWidth(1.9f * f2);
        float f14 = f7 * 0.5f;
        float f15 = f4 * 0.5f;
        float f16 = fWidth2 - f15;
        float f17 = f2 * 2.2f;
        float f18 = f16 + f17;
        float f19 = f2 * 4.5f;
        float f20 = f14 - f19;
        float f21 = f16 - f5;
        canvas.drawLine(f18, f20, f21, f14, paint5);
        float f22 = f19 + f14;
        canvas.drawLine(f21, f14, f18, f22, paint5);
        float f23 = fWidth3 + f15;
        float f24 = f23 - f17;
        float f25 = f23 + f5;
        canvas.drawLine(f24, f20, f25, f14, paint5);
        canvas.drawLine(f25, f14, f24, f22, paint5);
        long j3 = this.e;
        float fWidth4 = (rectF.width() * (j3 > 0 ? Math.max(fMax, Math.min(fMax2, this.h / j3)) : f)) + rectF.left;
        Paint paint6 = this.r;
        paint6.setColor(-1);
        canvas.drawRoundRect(fWidth4 - f5, 0.0f, fWidth4 + f5, f7, f5, f5, paint6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.e > 0) {
            RectF rectF = this.u;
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
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            a(x);
                            return true;
                        }
                        if (actionMasked != 3) {
                            return true;
                        }
                    }
                    this.k = 0;
                    return true;
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                float f6 = f * 24.0f;
                float f7 = f2 * 0.5f;
                if (Math.abs(x - (fWidth - f7)) <= f6) {
                    this.k = 1;
                } else if (Math.abs(x - (fWidth2 + f7)) <= f6) {
                    this.k = 2;
                } else {
                    this.k = 3;
                }
                this.l = -1;
                q10 q10Var = this.j;
                if (q10Var != null) {
                    int i = this.k;
                    boolean z = i == 1 || i == 2;
                    c20 c20Var = q10Var.a;
                    if (z) {
                        c20Var.x();
                    }
                    if (c20Var.g1 != null) {
                        c20Var.g.removeCallbacks(c20Var.s1);
                        c20Var.g1.animate().cancel();
                        c20Var.g1.setAlpha(1.0f);
                        c20Var.g1.setVisibility(0);
                    }
                }
                a(x);
                return true;
            }
        }
        return false;
    }
}
