package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import defpackage.ad0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$ProAudioStripView extends View {
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final RectF n;
    public final float[] o;
    public final float[] p;
    public final float[] q;
    public int r;

    public LiquidGlass$ProAudioStripView(Context context) {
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
        Paint paint9 = new Paint(1);
        this.l = paint9;
        Paint paint10 = new Paint(1);
        this.m = paint10;
        this.n = new RectF();
        this.o = new float[14];
        this.p = new float[48];
        this.q = new float[5];
        this.r = -10742;
        paint.setColor(-922746881);
        paint.setTextSize(ad0.g(context, 7.8f));
        paint.setTypeface(ad0.m(700));
        paint.setTextAlign(Paint.Align.LEFT);
        paint2.setColor(-922746881);
        paint2.setTextSize(ad0.g(context, 8.0f));
        paint2.setTypeface(Typeface.MONOSPACE);
        paint2.setTextAlign(Paint.Align.RIGHT);
        paint3.setColor(687865855);
        paint4.setColor(-13318311);
        paint5.setColor(-10742);
        paint6.setColor(-50384);
        paint7.setColor(-285212673);
        paint8.setColor(-520093697);
        paint9.setColor(-385886710);
        paint10.setColor(654311423);
        paint10.setStrokeWidth(Math.max(1.0f, ad0.g(context, 0.7f)));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f4 * 0.5f;
        RectF rectF = this.n;
        float f8 = f4 + f2;
        rectF.set(f, f2, f + f3, f8);
        canvas.drawRoundRect(rectF, f7, f7, this.f);
        float fMax = Math.max(0.0f, Math.min(1.0f, f5)) * f3;
        if (fMax > 0.5f) {
            float f9 = 0.68f * f3;
            float f10 = 0.88f * f3;
            rectF.set(f, f2, Math.min(fMax, f9) + f, f8);
            canvas.drawRoundRect(rectF, f7, f7, this.g);
            if (fMax > f9) {
                rectF.set((f9 + f) - f7, f2, Math.min(fMax, f10) + f, f8);
                canvas.drawRect(rectF, this.h);
            }
            if (fMax > f10) {
                rectF.set((f10 + f) - f7, f2, fMax + f, f8);
                canvas.drawRoundRect(rectF, f7, f7, this.i);
            }
        }
        if (f6 > 0.03f) {
            float fMin = Math.min(f3 - ad0.g(getContext(), 1.5f), f6 * f3) + f;
            rectF.set(fMin, f2 - ad0.g(getContext(), 0.4f), ad0.g(getContext(), 1.6f) + fMin, ad0.g(getContext(), 0.4f) + f8);
            canvas.drawRect(rectF, this.j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fG = ad0.g(getContext(), 6.0f);
        float f = width - (2.0f * fG);
        float fG2 = ad0.g(getContext(), 7.0f);
        float f2 = (0.41f * f) + fG;
        float f3 = f2 + fG2;
        float f4 = (0.7f * f) + fG;
        float f5 = f4 + fG2;
        float f6 = fG + f;
        float fG3 = ad0.g(getContext(), 4.0f);
        float fG4 = height - ad0.g(getContext(), 4.0f);
        float f7 = fG2 * 0.5f;
        float f8 = f2 + f7;
        Paint paint = this.m;
        canvas.drawLine(f8, fG3, f8, fG4, paint);
        float f9 = f4 + f7;
        canvas.drawLine(f9, fG3, f9, fG4, paint);
        float[] fArr = this.q;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float fG5 = fG + ad0.g(getContext(), 10.0f);
        float fMax = Math.max(ad0.g(getContext(), 20.0f), (f2 - ad0.g(getContext(), 27.0f)) - fG5);
        float fG6 = ad0.g(getContext(), 4.2f);
        float f15 = fG6 * 0.5f;
        float f16 = (0.34f * height) - f15;
        float f17 = (0.68f * height) - f15;
        float fG7 = (f16 + fG6) - ad0.g(getContext(), 0.3f);
        Paint paint2 = this.d;
        canvas.drawText("L", fG, fG7, paint2);
        canvas.drawText("R", fG, (f17 + fG6) - ad0.g(getContext(), 0.3f), paint2);
        a(canvas, fG5, f16, fMax, fG6, f10, f12);
        a(canvas, fG5, f17, fMax, fG6, f11, f13);
        int iRound = Math.round(f14);
        String str = iRound <= -52 ? "-∞" : iRound + "dB";
        Paint paint3 = this.e;
        paint3.setColor(iRound >= -3 ? -47814 : iRound >= -12 ? this.r : -1191182337);
        float f18 = height * 0.5f;
        canvas.drawText(str, f2, ad0.g(getContext(), 3.0f) + f18, paint3);
        float fG8 = ad0.g(getContext(), 4.0f);
        float fG9 = height - ad0.g(getContext(), 4.0f);
        float fMax2 = Math.max(1.0f, fG9 - fG8);
        float f19 = (f4 - f3) / 14.0f;
        float f20 = 0.62f;
        float fMax3 = Math.max(ad0.g(getContext(), 1.5f), f19 * 0.62f);
        int i = 0;
        while (true) {
            rectF = this.n;
            if (i >= 14) {
                break;
            }
            float fMax4 = Math.max(0.06f, this.o[i]);
            float f21 = (i * f19) + f3;
            float f22 = fMax4 * fMax2;
            Paint paint4 = this.k;
            paint4.setColor(fMax4 > 0.85f ? -47814 : fMax4 > f20 ? this.r : -855638017);
            rectF.set(f21, fG9 - f22, f21 + fMax3, fG9);
            float f23 = 0.45f * fMax3;
            canvas.drawRoundRect(rectF, f23, f23, paint4);
            i++;
            f20 = 0.62f;
        }
        float fMax5 = Math.max(1.0f, (height - ad0.g(getContext(), 6.0f)) * 0.5f);
        float f24 = (f6 - f5) / 48.0f;
        float fMax6 = Math.max(1.0f, 0.66f * f24);
        for (int i2 = 0; i2 < 48; i2++) {
            float f25 = i2;
            float f26 = (f25 * f24) + f5;
            float fMax7 = Math.max(0.05f, this.p[i2]) * fMax5;
            float fB = z1.B(f25, 47.0f, 0.58f, 0.42f);
            Paint paint5 = this.l;
            paint5.setAlpha(Math.round(fB * 235.0f));
            rectF.set(f26, f18 - fMax7, f26 + fMax6, fMax7 + f18);
            float f27 = fMax6 * 0.5f;
            canvas.drawRoundRect(rectF, f27, f27, paint5);
        }
    }

    public void setAccentColor(int i) {
        this.r = i;
        this.l.setColor((i & 16777215) | (-536870912));
        invalidate();
    }
}
