package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import defpackage.ad0;
import defpackage.x1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$FocusRingView extends View {
    public static final float[] o = new float[8];
    public static final float[] p = new float[8];
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final RectF h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean l;
    public Runnable m;
    public final x1 n;

    static {
        for (int i = 0; i < 8; i++) {
            double d = ((double) i) * 0.7853981633974483d;
            o[i] = (float) Math.cos(d);
            p[i] = (float) Math.sin(d);
        }
    }

    public LiquidGlass$FocusRingView(Context context) {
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
        this.i = 0.5f;
        this.j = false;
        this.k = false;
        this.l = false;
        this.n = new x1(14, this);
        setClickable(false);
        setFocusable(false);
        setAlpha(0.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ad0.g(context, 1.6f));
        paint.setColor(-10742);
        paint2.setStyle(style);
        paint2.setStrokeWidth(ad0.g(context, 3.2f));
        paint2.setColor(956290570);
        paint3.setStyle(style);
        paint3.setStrokeWidth(ad0.g(context, 1.3f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(-855648758);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(-10742);
    }

    public final void a() {
        this.k = false;
        removeCallbacks(this.n);
        Runnable runnable = this.m;
        if (runnable != null) {
            runnable.run();
        }
        animate().alpha(0.0f).setDuration(240L).setInterpolator(ad0.j).start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n);
        animate().cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float fG = ad0.g(getContext(), 74.0f);
        float fG2 = ad0.g(getContext(), 4.0f);
        float fG3 = ad0.g(getContext(), 10.0f);
        float f = this.l ? width - fG : 0.0f;
        float f2 = (height - fG) * 0.5f;
        RectF rectF = this.h;
        rectF.set(f + fG2, f2 + fG2, (f + fG) - fG2, (f2 + fG) - fG2);
        canvas.drawRoundRect(rectF, fG3, fG3, this.e);
        Paint paint = this.d;
        canvas.drawRoundRect(rectF, fG3, fG3, paint);
        float fG4 = ad0.g(getContext(), 5.5f);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float f3 = rectF.top;
        canvas.drawLine(fCenterX, f3, fCenterX, f3 + fG4, paint);
        float f4 = rectF.bottom;
        canvas.drawLine(fCenterX, f4 - fG4, fCenterX, f4, paint);
        float f5 = rectF.left;
        canvas.drawLine(f5, fCenterY, f5 + fG4, fCenterY, paint);
        float f6 = rectF.right;
        canvas.drawLine(f6 - fG4, fCenterY, f6, fCenterY, paint);
        float fG5 = this.l ? ad0.g(getContext(), 18.0f) : ad0.g(getContext(), 20.0f) + fG;
        float fG6 = ad0.g(getContext(), 8.0f);
        float fG7 = height - ad0.g(getContext(), 8.0f);
        float f7 = fG7 - ((fG7 - fG6) * this.i);
        float fG8 = ad0.g(getContext(), 4.2f);
        float fG9 = ad0.g(getContext(), 10.5f);
        boolean z = this.j;
        Paint paint2 = this.f;
        if (z) {
            float f8 = f7 - fG9;
            if (f8 > fG6) {
                canvas.drawLine(fG5, fG6, fG5, f8, paint2);
            }
            float f9 = f7 + fG9;
            if (f9 < fG7) {
                canvas.drawLine(fG5, f9, fG5, fG7, paint2);
            }
        }
        canvas.drawCircle(fG5, f7, fG8, this.g);
        float fG10 = ad0.g(getContext(), 6.1f);
        float fG11 = ad0.g(getContext(), 8.4f);
        for (int i = 0; i < 8; i++) {
            float f10 = o[i];
            float f11 = p[i];
            canvas.drawLine((f10 * fG10) + fG5, (f11 * fG10) + f7, (f10 * fG11) + fG5, (f11 * fG11) + f7, paint2);
        }
    }

    public void setAccentColor(int i) {
        this.d.setColor(i);
        int i2 = 16777215 & i;
        this.e.setColor(939524096 | i2);
        this.f.setColor(i2 | (-872415232));
        this.g.setColor(i);
        invalidate();
    }

    public void setEvNorm(float f, boolean z) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        this.i = fMax;
        this.j = z || Math.abs(fMax - 0.5f) > 0.02f;
        x1 x1Var = this.n;
        removeCallbacks(x1Var);
        if (getAlpha() < 0.99f) {
            animate().cancel();
            setAlpha(1.0f);
        }
        if (!z) {
            postDelayed(x1Var, 2000L);
        }
        invalidate();
    }

    public void setOnFadeOut(Runnable runnable) {
        this.m = runnable;
    }
}
