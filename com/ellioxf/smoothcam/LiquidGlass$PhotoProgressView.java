package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import defpackage.ad0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$PhotoProgressView extends View {
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final RectF h;
    public int i;
    public float j;
    public float k;
    public float l;
    public long m;
    public boolean n;

    public LiquidGlass$PhotoProgressView(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.g = paint4;
        this.h = new RectF();
        this.i = -864197;
        this.j = 0.08f;
        this.k = 0.08f;
        this.l = 0.0f;
        this.m = 0L;
        this.n = false;
        paint.setColor(-1039002340);
        paint.setStyle(Paint.Style.FILL);
        paint2.setColor(1291845631);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ad0.g(context, 1.15f));
        paint3.setColor(788529151);
        paint3.setStyle(style);
        paint3.setStrokeWidth(ad0.g(context, 3.8f));
        paint4.setColor(this.i);
        paint4.setStyle(style);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setStrokeWidth(ad0.g(context, 4.0f));
        setVisibility(8);
        setAlpha(0.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        float fMin = Math.min(width, height) * 0.43f;
        canvas.drawCircle(f, f2, fMin, this.d);
        canvas.drawCircle(f, f2, fMin - 0.5f, this.e);
        float f3 = fMin * 0.68f;
        canvas.drawCircle(f, f2, f3, this.f);
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.m;
        long jMin = j > 0 ? Math.min(50L, Math.max(8L, jUptimeMillis - j)) : 16L;
        this.m = jUptimeMillis;
        if (this.n) {
            float f4 = this.k;
            this.k = z1.a(this.j, f4, 0.24f, f4);
            this.l = ((jMin * 0.24f) + this.l) % 360.0f;
        }
        float fMax = Math.max(40.0f, Math.min(360.0f, this.k * 360.0f));
        RectF rectF = this.h;
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        canvas.drawArc(rectF, this.l - 90.0f, fMax, false, this.g);
        if (this.n) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iF = ad0.f(getContext(), 72.0f);
        setMeasuredDimension(iF, iF);
    }

    public void setAccentColor(int i) {
        this.i = i;
        this.g.setColor(i);
        if (this.n) {
            invalidate();
        }
    }
}
