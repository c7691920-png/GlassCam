package com.ellioxf.smoothcam;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends View {
    public final OnboardingOverlay$IconKind d;
    public final Paint e;

    public a(MainActivity mainActivity, OnboardingOverlay$IconKind onboardingOverlay$IconKind) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.e = paint;
        this.d = onboardingOverlay$IconKind;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-7434605);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight()) / 24.0f;
        Paint paint = this.e;
        paint.setStrokeWidth(1.6f * fMin);
        int iOrdinal = this.d.ordinal();
        if (iOrdinal == 0) {
            Path path = new Path();
            float f = 4.0f * fMin;
            float f2 = 8.0f * fMin;
            path.moveTo(f, f2);
            path.lineTo(7.0f * fMin, f2);
            float f3 = 6.0f * fMin;
            path.lineTo(8.5f * fMin, f3);
            path.lineTo(15.5f * fMin, f3);
            path.lineTo(17.0f * fMin, f2);
            float f4 = 20.0f * fMin;
            path.lineTo(f4, f2);
            float f5 = 19.0f * fMin;
            path.lineTo(f4, f5);
            path.lineTo(f, f5);
            path.close();
            canvas.drawPath(path, paint);
            canvas.drawCircle(12.0f * fMin, 13.0f * fMin, fMin * 3.5f, paint);
            return;
        }
        if (iOrdinal == 1) {
            float f6 = fMin * 3.0f;
            canvas.drawRoundRect(new RectF(fMin * 9.0f, f6, 15.0f * fMin, 14.0f * fMin), f6, f6, paint);
            float f7 = fMin * 18.0f;
            canvas.drawArc(new RectF(5.0f * fMin, 4.0f * fMin, 19.0f * fMin, f7), 0.0f, 180.0f, false, paint);
            float f8 = fMin * 12.0f;
            canvas.drawLine(f8, f7, f8, fMin * 21.0f, paint);
            return;
        }
        if (iOrdinal == 2) {
            float f9 = 4.0f * fMin;
            float f10 = 20.0f * fMin;
            float f11 = fMin * 2.0f;
            canvas.drawRoundRect(new RectF(f9, f9, f10, f10), f11, f11, paint);
            float f12 = fMin * 9.0f;
            canvas.drawCircle(f12, f12, 1.5f * fMin, paint);
            Path path2 = new Path();
            float f13 = 17.0f * fMin;
            path2.moveTo(f9, f13);
            path2.lineTo(f12, 12.0f * fMin);
            float f14 = 13.0f * fMin;
            float f15 = fMin * 16.0f;
            path2.lineTo(f14, f15);
            path2.lineTo(f15, f14);
            path2.lineTo(f10, f13);
            canvas.drawPath(path2, paint);
            return;
        }
        if (iOrdinal == 3) {
            float f16 = 4.0f * fMin;
            float f17 = fMin * 8.0f;
            float f18 = fMin * 6.0f;
            canvas.drawLine(f16, f17, f16, f18, paint);
            canvas.drawLine(f16, f18, f17, f18, paint);
            float f19 = 16.0f * fMin;
            float f20 = 20.0f * fMin;
            canvas.drawLine(f19, f18, f20, f18, paint);
            canvas.drawLine(f20, f18, f20, f17, paint);
            float f21 = fMin * 18.0f;
            canvas.drawLine(f20, f19, f20, f21, paint);
            canvas.drawLine(f20, f21, f19, f21, paint);
            canvas.drawLine(f17, f21, f16, f21, paint);
            canvas.drawLine(f16, f21, f16, f19, paint);
            float f22 = 12.0f * fMin;
            canvas.drawCircle(f22, f22, fMin * 3.0f, paint);
            return;
        }
        if (iOrdinal == 4) {
            float f23 = fMin * 12.0f;
            float f24 = fMin * 8.0f;
            canvas.drawCircle(f23, f23, f24, paint);
            canvas.drawCircle(f23, f23, fMin * 3.0f, paint);
            canvas.drawLine(f23, fMin * 4.0f, f23, fMin * 9.0f, paint);
            canvas.drawLine(fMin * 18.9f, f24, fMin * 14.6f, fMin * 10.5f, paint);
            return;
        }
        if (iOrdinal != 5) {
            return;
        }
        float f25 = fMin * 2.0f;
        canvas.drawRoundRect(new RectF(fMin * 3.0f, 6.0f * fMin, 21.0f * fMin, fMin * 18.0f), f25, f25, paint);
        Path path3 = new Path();
        float f26 = 10.0f * fMin;
        path3.moveTo(f26, f26);
        float f27 = 14.0f * fMin;
        path3.lineTo(f27, fMin * 12.0f);
        path3.lineTo(f26, f27);
        path3.close();
        canvas.drawPath(path3, paint);
    }
}
