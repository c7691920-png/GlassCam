package com.ellioxf.smoothcam;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.ad0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
public class CamIconView extends View {
    public int d;
    public int e;
    public String f;
    public int g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Path l;
    public final RectF m;
    public DashPathEffect n;
    public float o;

    public CamIconView(MainActivity mainActivity, int i) {
        super(mainActivity);
        this.e = 0;
        this.f = "";
        this.g = -1;
        Paint paint = new Paint(1);
        this.h = paint;
        Paint paint2 = new Paint(1);
        this.i = paint2;
        Paint paint3 = new Paint(1);
        this.j = paint3;
        Paint paint4 = new Paint(1);
        this.k = paint4;
        this.l = new Path();
        this.m = new RectF();
        this.o = -1.0f;
        this.d = i;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(ad0.m(700));
        paint4.setStyle(style);
        paint4.setColor(-15197664);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        CamIconView camIconView;
        float width = getWidth();
        float height = getHeight();
        float fMin = Math.min(width, height);
        if (fMin <= 1.0f) {
        }
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        Paint paint = this.h;
        paint.setColor(this.g);
        Paint paint2 = this.i;
        paint2.setColor(this.g);
        Paint paint3 = this.j;
        paint3.setColor(this.g);
        int i = this.d;
        RectF rectF = this.m;
        Path path = this.l;
        switch (i) {
            case 1:
                float f3 = 0.042f * fMin;
                path.reset();
                float f4 = 1.0f * f3;
                float f5 = 8.5f * f3;
                path.moveTo(f + f4, f2 - f5);
                float f6 = (0.6f * f3) + f2;
                path.lineTo(f - (5.2f * f3), f6);
                path.lineTo(f - (f3 * 0.3f), f6);
                path.lineTo(f - (2.0f * f3), f2 + f5);
                float f7 = f2 - f4;
                path.lineTo((5.0f * f3) + f, f7);
                path.lineTo((0.2f * f3) + f, f7);
                path.close();
                canvas.drawPath(path, paint);
                int i2 = this.e;
                if (i2 == 1) {
                    float f8 = (4.4f * f3) + f;
                    float f9 = (4.8f * f3) + f2;
                    canvas.drawCircle(f8, f9, 3.5f * f3, paint);
                    paint3.setColor(-15460837);
                    paint3.setTextSize(f3 * 4.7f);
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    canvas.drawText("A", f8, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, f9), paint3);
                } else if (i2 == 0) {
                    float fC = z1.c(fMin, 0.075f, f3, 6.8f, paint2);
                    canvas.drawLine(f - fC, f2 - fC, f + fC, f2 + fC, paint2);
                }
                String str = this.f;
                if (str != null && !str.isEmpty()) {
                    float f10 = fMin * 0.25f;
                    float f11 = f + f10;
                    float f12 = f2 - f10;
                    canvas.drawCircle(f11, f12, fMin * 0.16f, paint);
                    paint3.setColor(-15460837);
                    paint3.setTextSize(fMin * 0.17f);
                    Paint.FontMetrics fontMetrics2 = paint3.getFontMetrics();
                    canvas.drawText(this.f, f11, z1.z(fontMetrics2.ascent, fontMetrics2.descent, 0.5f, f12), paint3);
                    paint3.setColor(this.g);
                    break;
                }
                break;
            case 2:
                float f13 = 0.36f * fMin;
                float f14 = 0.22f * fMin;
                float f15 = fMin * 0.09f;
                float f16 = 0.06f * fMin;
                paint2.setStrokeWidth(f16);
                if (this.n == null || Math.abs(fMin - this.o) > 0.5f) {
                    this.o = fMin;
                    this.n = new DashPathEffect(new float[]{f16, 0.065f * fMin}, 0.0f);
                }
                paint2.setPathEffect(this.n);
                canvas.drawCircle(f, f2, f13, paint2);
                paint2.setPathEffect(null);
                canvas.drawCircle(f, f2, f14, paint2);
                canvas.drawCircle(f, f2, f15, paint);
                if (this.e == 0) {
                    float fC2 = z1.c(fMin, 0.075f, f13, 0.95f, paint2);
                    canvas.drawLine(f - fC2, f2 - fC2, f + fC2, f2 + fC2, paint2);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                float f17 = 0.48f * fMin;
                float f18 = fMin * 0.78f * 0.5f;
                float f19 = f17 * 0.5f;
                rectF.set(f - f18, f2 - f19, f18 + f, f19 + f2);
                float fC3 = z1.c(fMin, 0.062f, fMin, 0.12f, paint2);
                canvas.drawRoundRect(rectF, fC3, fC3, paint2);
                boolean z = this.e == 2;
                paint3.setTextSize((z ? 0.225f : 0.26f) * fMin);
                Paint.FontMetrics fontMetrics3 = paint3.getFontMetrics();
                canvas.drawText(z ? "HDR+" : "HDR", f, z1.z(fontMetrics3.ascent, fontMetrics3.descent, 0.5f, f2), paint3);
                if (this.e == 0) {
                    float fC4 = z1.c(fMin, 0.07f, fMin, 0.34f, paint2);
                    canvas.drawLine(f - fC4, f2 - fC4, f + fC4, f2 + fC4, paint2);
                }
                break;
            case 4:
            case 8:
                float f20 = 0.36f * fMin;
                float f21 = 0.15f * fMin;
                float f22 = fMin * 0.08f;
                paint2.setStrokeWidth(0.07f * fMin);
                path.reset();
                float f23 = f - f20;
                float f24 = f2 - f20;
                float f25 = f24 + f21;
                path.moveTo(f23, f25);
                float f26 = f24 + f22;
                path.lineTo(f23, f26);
                float f27 = f23 + f22;
                path.quadTo(f23, f24, f27, f24);
                float f28 = f23 + f21;
                path.lineTo(f28, f24);
                float f29 = f + f20;
                float f30 = f29 - f21;
                path.moveTo(f30, f24);
                float f31 = f29 - f22;
                path.lineTo(f31, f24);
                path.quadTo(f29, f24, f29, f26);
                path.lineTo(f29, f25);
                float f32 = f2 + f20;
                float f33 = f32 - f21;
                path.moveTo(f29, f33);
                float f34 = f32 - f22;
                path.lineTo(f29, f34);
                path.quadTo(f29, f32, f31, f32);
                path.lineTo(f30, f32);
                path.moveTo(f28, f32);
                path.lineTo(f27, f32);
                path.quadTo(f23, f32, f23, f34);
                path.lineTo(f23, f33);
                canvas.drawPath(path, paint2);
                String str2 = this.f.isEmpty() ? "4:3" : this.f;
                paint3.setTextSize(fMin * (str2.length() >= 4 ? 0.22f : 0.27f));
                Paint.FontMetrics fontMetrics4 = paint3.getFontMetrics();
                canvas.drawText(str2, f, z1.z(fontMetrics4.ascent, fontMetrics4.descent, 0.5f, f2), paint3);
                break;
            case 5:
                float fC5 = z1.c(fMin, 0.082f, fMin, 0.19f, paint2);
                float f35 = f2 - (0.11f * fMin);
                float f36 = f - fC5;
                float f37 = f + fC5;
                canvas.drawLine(f36, f35, f37, f35, paint2);
                canvas.drawLine(f, f35 - fC5, f, f35 + fC5, paint2);
                float f38 = (fMin * 0.24f) + f2;
                canvas.drawLine(f36, f38, f37, f38, paint2);
                break;
            case 6:
                float fC6 = z1.c(fMin, 0.068f, fMin, 0.3f, paint2);
                float f39 = f - fC6;
                float f40 = f + fC6;
                float f41 = fMin * 0.075f;
                float f42 = fMin * 0.2f;
                float f43 = f2 - f42;
                canvas.drawLine(f39, f43, f40, f43, paint2);
                canvas.drawCircle(f - (0.1f * fMin), f43, f41, paint);
                canvas.drawLine(f39, f2, f40, f2, paint2);
                canvas.drawCircle((0.12f * fMin) + f, f2, f41, paint);
                float f44 = f2 + f42;
                canvas.drawLine(f39, f44, f40, f44, paint2);
                canvas.drawCircle(f - (fMin * 0.04f), f44, f41, paint);
                break;
            case 7:
                float f45 = fMin * 0.065f;
                paint2.setStrokeWidth(f45);
                float f46 = 0.44f * fMin * 0.5f;
                float f47 = 0.36f * fMin * 0.5f;
                rectF.set(f - f46, f2 - f47, f + f46, f47 + f2);
                float f48 = fMin * 0.08f;
                canvas.drawRoundRect(rectF, f48, f48, paint2);
                float f49 = fMin * 0.38f;
                float f50 = fMin * 0.22f;
                float f51 = f2 - f50;
                float f52 = 0.16f * fMin;
                float f53 = f50 + f2;
                rectF.set(f - f49, f51, f - f52, f53);
                canvas.drawArc(rectF, 130.0f, 100.0f, false, paint2);
                rectF.set(f + f52, f51, f + f49, f53);
                canvas.drawArc(rectF, -50.0f, 100.0f, false, paint2);
                int i3 = this.e;
                if (i3 == 1) {
                    canvas.drawCircle(f, f2, f45, paint);
                } else if (i3 == 2) {
                    float fC7 = z1.c(fMin, 0.075f, fMin, 0.34f, paint2);
                    canvas.drawLine(f - fC7, f2 - fC7, f + fC7, f2 + fC7, paint2);
                } else if (i3 == 3) {
                    canvas.drawCircle(f, f2, z1.c(fMin, 0.052f, fMin, 0.11f, paint2), paint2);
                    canvas.drawCircle(f, f2, fMin * 0.036f, paint);
                }
                break;
            case 9:
                float fC8 = z1.c(fMin, 0.062f, fMin, 0.3f, paint2);
                float f54 = f - fC8;
                float f55 = f2 - fC8;
                float f56 = f + fC8;
                float f57 = f2 + fC8;
                rectF.set(f54, f55, f56, f57);
                float f58 = fMin * 0.07f;
                canvas.drawRoundRect(rectF, f58, f58, paint2);
                if (this.e == 2) {
                    float f59 = f - f58;
                    canvas.drawLine(f59, f55, f59, f57, paint2);
                    float f60 = f + f58;
                    canvas.drawLine(f60, f55, f60, f57, paint2);
                    float f61 = f2 - f58;
                    canvas.drawLine(f54, f61, f56, f61, paint2);
                    float f62 = f2 + f58;
                    canvas.drawLine(f54, f62, f56, f62, paint2);
                } else {
                    float f63 = fMin * 0.1f;
                    float f64 = f - f63;
                    canvas.drawLine(f64, f55, f64, f57, paint2);
                    float f65 = f + f63;
                    canvas.drawLine(f65, f55, f65, f57, paint2);
                    float f66 = f2 - f63;
                    canvas.drawLine(f54, f66, f56, f66, paint2);
                    float f67 = f2 + f63;
                    canvas.drawLine(f54, f67, f56, f67, paint2);
                    if (this.e == 0) {
                        paint2.setStrokeWidth(f58);
                        float f68 = fMin * 0.34f;
                        canvas.drawLine(f - f68, f2 - f68, f + f68, f2 + f68, paint2);
                    }
                }
                break;
            case 10:
                float fC9 = z1.c(fMin, 0.072f, fMin, 0.36f, paint2);
                float f69 = fMin * 0.12f;
                canvas.drawLine(f - fC9, f2, f - f69, f2, paint2);
                canvas.drawLine(f + f69, f2, f + fC9, f2, paint2);
                canvas.drawCircle(f, f2, fMin * 0.06f, paint);
                break;
            case 11:
                float fC10 = z1.c(fMin, 0.065f, fMin, 0.17f, paint2);
                float f70 = fMin * 0.11f;
                float f71 = fMin * 0.12f;
                paint2.setColor((this.g & 16777215) | (-1728053248));
                float f72 = f2 + f70;
                canvas.drawCircle(f - f71, f72, fC10, paint2);
                canvas.drawCircle(f + f71, f72, fC10, paint2);
                paint2.setColor(this.g);
                canvas.drawCircle(f, f2 - (f70 * 0.85f), fC10, paint2);
                break;
            case 12:
                float f73 = fMin * 0.068f;
                float f74 = 0.21f * fMin;
                float f75 = fMin * 0.19f;
                int i4 = 0;
                while (i4 < 2) {
                    float f76 = f75 * 0.5f;
                    float f77 = i4 == 0 ? f2 - f76 : f76 + f2;
                    for (int i5 = -1; i5 <= 1; i5++) {
                        canvas.drawCircle((i5 * f74) + f, f77, f73, paint);
                    }
                    i4++;
                }
                break;
            case 13:
                float fC11 = z1.c(fMin, 0.075f, fMin, 0.26f, paint2);
                rectF.set(f - fC11, f2 - fC11, f + fC11, f2 + fC11);
                canvas.drawArc(rectF, 200.0f, 130.0f, false, paint2);
                canvas.drawArc(rectF, 20.0f, 130.0f, false, paint2);
                float f78 = fMin * 0.095f;
                float f79 = fC11 * 0.86f;
                float f80 = f + f79;
                float f81 = fC11 * 0.48f;
                float f82 = f2 - f81;
                float f83 = f78 * 0.1f;
                canvas.drawLine(f80, f82, f80 - f83, f82 - f78, paint2);
                float f84 = f78 * 0.95f;
                float f85 = f78 * 0.15f;
                canvas.drawLine(f80, f82, f80 - f84, f82 + f85, paint2);
                float f86 = f - f79;
                float f87 = f81 + f2;
                canvas.drawLine(f86, f87, f86 + f83, f87 + f78, paint2);
                canvas.drawLine(f86, f87, f86 + f84, f87 - f85, paint2);
                break;
            case 14:
                float fC12 = z1.c(fMin, 0.085f, fMin, 0.12f, paint2);
                float f88 = fMin * 0.2f;
                path.reset();
                float f89 = (0.7f * fC12) + f;
                path.moveTo(f89, f2 - f88);
                path.lineTo(f - fC12, f2);
                path.lineTo(f89, f2 + f88);
                canvas.drawPath(path, paint2);
                break;
            case 15:
                canvas.drawCircle(f, f2, z1.c(fMin, 0.07f, fMin, 0.34f, paint2), paint2);
                canvas.drawCircle(f, f2 - (0.14f * fMin), 0.048f * fMin, paint);
                paint2.setStrokeWidth(fMin * 0.08f);
                canvas.drawLine(f, f2 - (0.02f * fMin), f, (fMin * 0.18f) + f2, paint2);
                break;
            case 16:
                float f90 = 0.46f * fMin;
                float fC13 = z1.c(fMin, 0.065f, fMin, 0.68f, paint2) * 0.5f;
                float f91 = f2 - (0.4f * f90);
                float f92 = 0.6f * f90;
                rectF.set(f - fC13, f91, fC13 + f, f2 + f92);
                float f93 = fMin * 0.1f;
                canvas.drawRoundRect(rectF, f93, f93, paint2);
                path.reset();
                float f94 = 0.16f * fMin;
                path.moveTo(f - f94, f91);
                float f95 = f2 - f92;
                path.lineTo(f - f93, f95);
                path.lineTo(f + f93, f95);
                path.lineTo(f + f94, f91);
                canvas.drawPath(path, paint2);
                canvas.drawCircle(f, (f90 * 0.1f) + f2, fMin * 0.13f, paint2);
                break;
            case 17:
                float fC14 = z1.c(fMin, 0.065f, fMin, 0.48f, paint2);
                float f96 = 0.34f * fMin;
                float f97 = f - f96;
                float f98 = 0.4f * fMin * 0.5f;
                float f99 = fC14 + f97;
                rectF.set(f97, f2 - f98, f99, f98 + f2);
                float f100 = fMin * 0.09f;
                canvas.drawRoundRect(rectF, f100, f100, paint2);
                path.reset();
                float f101 = (0.03f * fMin) + f99;
                float f102 = 0.07f * fMin;
                path.moveTo(f101, f2 - f102);
                float f103 = f + f96;
                float f104 = fMin * 0.17f;
                path.lineTo(f103, f2 - f104);
                path.lineTo(f103, f2 + f104);
                path.lineTo(f101, f2 + f102);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 18:
                float fC15 = z1.c(fMin, 0.072f, fMin, 0.28f, paint2);
                float f105 = f - fC15;
                float f106 = fC15 + f;
                float f107 = 0.24f * fMin;
                float f108 = f2 + f107;
                float f109 = f2 - f107;
                path.reset();
                path.moveTo(f105, f108);
                float f110 = 0.04f * fMin;
                float f111 = f + f110;
                path.cubicTo(f - f110, f108, f111, f109, f106, f109);
                canvas.drawPath(path, paint2);
                float f112 = fMin * 0.068f;
                canvas.drawCircle(f105, f108, f112, paint);
                canvas.drawCircle(f106, f109, f112, paint);
                paint2.setStrokeWidth(0.05f * fMin);
                canvas.drawLine(f105, f108, f111, f108, paint2);
                canvas.drawCircle((0.08f * fMin) + f, f108, fMin * 0.048f, paint2);
                break;
            case 19:
                float fC16 = z1.c(fMin, 0.068f, fMin, 0.28f, paint2);
                float f113 = (0.05f * fMin) + f2;
                canvas.drawCircle(f, f113, fC16, paint2);
                float f114 = 0.09f * fMin;
                float f115 = f113 - fC16;
                float f116 = f115 - f114;
                canvas.drawLine(f - f114, f116, f + f114, f116, paint2);
                canvas.drawLine(f, f116, f, f115, paint2);
                if (this.e <= 0 || this.f.isEmpty()) {
                    canvas.drawLine(f, f113, (fC16 * 0.48f) + f, f113 - (fC16 * 0.42f), paint2);
                    if (this.e == 0 && this.f.isEmpty()) {
                        float fC17 = z1.c(fMin, 0.072f, fMin, 0.33f, paint2);
                        canvas.drawLine(f - fC17, f2 - (fMin * 0.3f), f + fC17, (fMin * 0.36f) + f2, paint2);
                    }
                } else {
                    paint3.setTextSize(fMin * 0.24f);
                    Paint.FontMetrics fontMetrics5 = paint3.getFontMetrics();
                    canvas.drawText(this.f, f, z1.z(fontMetrics5.ascent, fontMetrics5.descent, 0.5f, f113), paint3);
                }
                break;
            case 20:
                float fC18 = z1.c(fMin, 0.064f, fMin, 0.32f, paint2);
                float f117 = f - fC18;
                float f118 = f2 - fC18;
                float f119 = f + fC18;
                float f120 = fC18 + f2;
                rectF.set(f117, f118, f119, f120);
                float f121 = fMin * 0.09f;
                canvas.drawRoundRect(rectF, f121, f121, paint2);
                float f122 = 0.12f * fMin;
                float f123 = 0.44f * fMin * 0.5f;
                rectF.set(f - f123, (f120 - f122) - f121, f + f123, f120 - f121);
                float f124 = f122 * 0.5f;
                canvas.drawRoundRect(rectF, f124, f124, paint);
                if (this.e == 0) {
                    float fC19 = z1.c(fMin, 0.072f, fMin, 0.34f, paint2);
                    canvas.drawLine(f - fC19, f2 - fC19, f + fC19, f2 + fC19, paint2);
                }
                break;
            case 21:
                canvas.drawCircle(f, f2, z1.c(fMin, 0.062f, fMin, 0.34f, paint2), paint2);
                paint3.setColor(this.g);
                paint3.setTextSize(fMin * 0.44f);
                paint3.setTypeface(Typeface.create(Typeface.SERIF, 3));
                Paint.FontMetrics fontMetrics6 = paint3.getFontMetrics();
                canvas.drawText("f", f - (fMin * 0.02f), z1.z(fontMetrics6.ascent, fontMetrics6.descent, 0.5f, f2), paint3);
                break;
            case 22:
                paint2.setStrokeWidth(0.075f * fMin);
                paint.setColor(this.g);
                float f125 = 0.44f * fMin;
                float f126 = 0.34f * fMin;
                float f127 = f2 - (0.1f * f126);
                float f128 = 0.5f * f125;
                rectF.set(f - f128, f127, f128 + f, f126 + f127);
                float f129 = fMin * 0.09f;
                canvas.drawRoundRect(rectF, f129, f129, paint);
                float f130 = f125 * 0.3f;
                float f131 = f127 - (1.45f * f130);
                float f132 = f - f130;
                float f133 = f + f130;
                rectF.set(f132, f131, f133, (2.0f * f130) + f131);
                canvas.drawArc(rectF, 180.0f, 180.0f, false, paint2);
                float f134 = f131 + f130;
                float f135 = (0.02f * fMin) + f127;
                canvas.drawLine(f132, f134, f132, f135, paint2);
                if (this.e == 1) {
                    canvas.drawLine(f133, f134, f133, f135, paint2);
                } else {
                    canvas.drawLine(f133, f134, f133, f127 - (fMin * 0.04f), paint2);
                }
                break;
            case 23:
                float fC20 = z1.c(fMin, 0.068f, fMin, 0.1f, paint2);
                float f136 = fMin * 0.34f;
                canvas.drawLine(f - f136, f2, f - fC20, f2, paint2);
                canvas.drawLine(f + fC20, f2, f + f136, f2, paint2);
                canvas.drawLine(f, f2 - f136, f, f2 - fC20, paint2);
                canvas.drawLine(f, f2 + fC20, f, f2 + f136, paint2);
                canvas.drawCircle(f, f2, fMin * 0.045f, paint);
                break;
            case 24:
                float fC21 = z1.c(fMin, 0.068f, fMin, 0.34f, paint2);
                float f137 = fMin * 0.12f;
                float f138 = f - fC21;
                float f139 = f2 - fC21;
                float f140 = f138 + f137;
                canvas.drawLine(f138, f139, f140, f139, paint2);
                float f141 = f139 + f137;
                canvas.drawLine(f138, f139, f138, f141, paint2);
                float f142 = f + fC21;
                float f143 = f142 - f137;
                canvas.drawLine(f142, f139, f143, f139, paint2);
                canvas.drawLine(f142, f139, f142, f141, paint2);
                float f144 = fC21 + f2;
                canvas.drawLine(f138, f144, f140, f144, paint2);
                float f145 = f144 - f137;
                canvas.drawLine(f138, f144, f138, f145, paint2);
                canvas.drawLine(f142, f144, f143, f144, paint2);
                canvas.drawLine(f142, f144, f142, f145, paint2);
                path.reset();
                float f146 = 0.24f * fMin;
                float f147 = (0.08f * fMin) + f2;
                path.moveTo(f - f146, f147);
                float f148 = 0.11f * fMin;
                path.lineTo(f - f148, f2 - (0.16f * fMin));
                path.lineTo(f, (fMin * 0.04f) + f2);
                path.lineTo((fMin * 0.1f) + f, f2 - f148);
                path.lineTo(f + f146, f147);
                canvas.drawPath(path, paint2);
                break;
            case 25:
                float f149 = 0.78f * fMin * 0.5f;
                float f150 = 0.48f * fMin * 0.5f;
                rectF.set(f - f149, f2 - f150, f149 + f, f150 + f2);
                float fC22 = z1.c(fMin, 0.062f, fMin, 0.12f, paint2);
                canvas.drawRoundRect(rectF, fC22, fC22, paint2);
                paint3.setTextSize(fMin * 0.25f);
                Paint.FontMetrics fontMetrics7 = paint3.getFontMetrics();
                canvas.drawText("LUT", f, z1.z(fontMetrics7.ascent, fontMetrics7.descent, 0.5f, f2), paint3);
                break;
            case 26:
                float f151 = 0.78f * fMin;
                float f152 = fMin * 0.48f;
                float f153 = f151 * 0.5f;
                float f154 = f152 * 0.5f;
                rectF.set(f - f153, f2 - f154, f153 + f, f154 + f2);
                if (this.e == 2) {
                    float f155 = 0.12f * fMin;
                    canvas.drawRoundRect(rectF, f155, f155, paint);
                    paint3.setColor(-15460837);
                    paint3.setTextSize(fMin * 0.24f);
                    Paint.FontMetrics fontMetrics8 = paint3.getFontMetrics();
                    canvas.drawText("LOG", f - (0.05f * fMin), z1.z(fontMetrics8.ascent, fontMetrics8.descent, 0.5f, f2), paint3);
                    float f156 = (f151 * 0.44f) + f;
                    float f157 = f2 - (f152 * 0.48f);
                    this.k.setColor(-15460837);
                    canvas.drawCircle(f156, f157, 0.145f * fMin, this.k);
                    paint3.setColor(this.g);
                    paint3.setTextSize(fMin * 0.155f);
                    Paint.FontMetrics fontMetrics9 = paint3.getFontMetrics();
                    canvas.drawText("10", f156, z1.z(fontMetrics9.ascent, fontMetrics9.descent, 0.5f, f157), paint3);
                } else {
                    float fC23 = z1.c(fMin, 0.062f, fMin, 0.12f, paint2);
                    canvas.drawRoundRect(rectF, fC23, fC23, paint2);
                    paint3.setTextSize(fMin * 0.25f);
                    Paint.FontMetrics fontMetrics10 = paint3.getFontMetrics();
                    canvas.drawText("LOG", f, z1.z(fontMetrics10.ascent, fontMetrics10.descent, 0.5f, f2), paint3);
                }
                break;
            case 27:
                float f158 = fMin * 0.3f;
                paint2.setStrokeWidth(0.072f * fMin);
                path.reset();
                Path path2 = new Path();
                float f159 = f - (0.03f * fMin);
                float f160 = (0.02f * fMin) + f2;
                Path.Direction direction = Path.Direction.CW;
                path2.addCircle(f159, f160, f158, direction);
                Path path3 = new Path();
                path3.addCircle((0.56f * f158) + f159, f160 - (0.42f * f158), f158 * 0.84f, direction);
                path2.op(path3, Path.Op.DIFFERENCE);
                if (this.e >= 1) {
                    canvas.drawPath(path2, paint);
                } else {
                    canvas.drawPath(path2, paint2);
                }
                canvas.drawCircle((0.16f * fMin) + f, f2 - (fMin * 0.22f), 0.045f * fMin, paint);
                canvas.drawCircle((fMin * 0.27f) + f, f2 - (0.08f * fMin), fMin * 0.032f, paint);
                break;
            case 28:
                float f161 = 0.34f * fMin;
                paint2.setStrokeWidth(0.068f * fMin);
                rectF.set(f - f161, f2 - f161, f + f161, f161 + f2);
                float f162 = fMin * 0.16f;
                canvas.drawRoundRect(rectF, f162, f162, paint2);
                float f163 = 0.38f * fMin;
                float f164 = (-f163) * 0.5f;
                float f165 = f163 / 3.0f;
                float f166 = fMin * 0.036f;
                int i6 = 0;
                while (true) {
                    if (i6 < 4) {
                        int i7 = 0;
                        for (int i8 = 4; i7 < i8; i8 = 4) {
                            canvas.drawCircle((i7 * f165) + f + f164, (i6 * f165) + f2 + f164, i6 == 1 && i7 == 2 ? 1.45f * f166 : f166, paint);
                            i7++;
                        }
                        i6++;
                    }
                    break;
                }
                break;
            case 29:
                float f167 = fMin * 0.34f;
                float f168 = fMin * 0.24f;
                paint2.setStrokeWidth(fMin * 0.068f);
                canvas.drawCircle(f, f2, f168, paint2);
                canvas.drawCircle(f, f2, 0.115f * fMin, paint2);
                paint2.setStrokeWidth(fMin * 0.072f);
                for (int i9 = 0; i9 < 8; i9++) {
                    double d = ((double) i9) * 0.7853981633974483d;
                    float fCos = (float) Math.cos(d);
                    float fSin = (float) Math.sin(d);
                    float f169 = (fMin * 0.02f) + f168;
                    canvas.drawLine((fCos * f169) + f, (f169 * fSin) + f2, (fCos * f167) + f, (fSin * f167) + f2, paint2);
                }
                break;
            case 30:
                float fC24 = z1.c(fMin, 0.072f, fMin, 0.28f, paint2);
                rectF.set(f - fC24, f2 - fC24, f + fC24, fC24 + f2);
                float f170 = fMin * 0.12f;
                canvas.drawRoundRect(rectF, f170, f170, paint2);
                float f171 = fMin * 0.14f;
                path.reset();
                float f172 = f2 - f171;
                path.moveTo(f, f172);
                path.quadTo(f, f2, f + f171, f2);
                path.quadTo(f, f2, f, f2 + f171);
                path.quadTo(f, f2, f - f171, f2);
                path.quadTo(f, f2, f, f172);
                path.close();
                canvas.drawPath(path, paint);
                break;
            case 31:
                float fC25 = z1.c(fMin, 0.082f, fMin, 0.27f, paint2);
                rectF.set(f - fC25, f2 - fC25, f + fC25, f2 + fC25);
                canvas.drawArc(rectF, -55.0f, 290.0f, false, paint2);
                float fCos2 = (((float) Math.cos(Math.toRadians(-55.0d))) * fC25) + f;
                float fSin2 = (fC25 * ((float) Math.sin(Math.toRadians(-55.0d)))) + f2;
                float f173 = fMin * 0.13f;
                path.reset();
                path.moveTo((0.2f * f173) + fCos2, fSin2 - (0.85f * f173));
                path.lineTo((0.65f * f173) + fCos2, (0.25f * f173) + fSin2);
                path.lineTo(fCos2 - (0.55f * f173), (f173 * 0.1f) + fSin2);
                path.close();
                canvas.drawPath(path, paint);
                break;
            case 32:
                float fC26 = z1.c(fMin, 0.088f, fMin, 0.22f, paint2);
                float f174 = f - fC26;
                float f175 = f2 - fC26;
                float f176 = f + fC26;
                float f177 = f2 + fC26;
                canvas.drawLine(f174, f175, f176, f177, paint2);
                canvas.drawLine(f176, f175, f174, f177, paint2);
                break;
            case 33:
                float f178 = 0.44f * fMin;
                float f179 = 0.3f * fMin;
                paint2.setStrokeWidth(0.068f * fMin);
                float f180 = f2 - f179;
                float f181 = f + f178;
                rectF.set(f - f178, f180, f181, f2 + f179);
                float f182 = 0.12f * fMin;
                canvas.drawRoundRect(rectF, f182, f182, paint2);
                String str3 = this.f;
                String str4 = (str3 == null || str3.isEmpty()) ? "MAX" : this.f;
                if (str4.length() >= 5) {
                    f179 = 0.23f * fMin;
                } else if (str4.length() == 4) {
                    f179 = fMin * 0.26f;
                }
                paint3.setTextSize(f179);
                Paint.FontMetrics fontMetrics11 = paint3.getFontMetrics();
                canvas.drawText(str4, f, z1.z(fontMetrics11.ascent, fontMetrics11.descent, 0.5f, f2), paint3);
                if (this.e == 1) {
                    float f183 = 0.09f * fMin;
                    canvas.drawCircle(f181 - f183, f180 + f183, fMin * 0.045f, paint);
                }
                break;
            case 34:
                float f184 = 0.43f * fMin;
                float f185 = 0.3f * fMin;
                paint2.setStrokeWidth(0.068f * fMin);
                float f186 = f - f184;
                float f187 = f2 - f185;
                float f188 = f184 + f;
                rectF.set(f186, f187, f188, f2 + f185);
                float f189 = 0.12f * fMin;
                canvas.drawRoundRect(rectF, f189, f189, paint2);
                String str5 = this.f;
                String str6 = (str5 == null || str5.isEmpty()) ? "XML" : this.f;
                if (str6.length() >= 4) {
                    f185 = fMin * 0.25f;
                }
                paint3.setTextSize(f185);
                Paint.FontMetrics fontMetrics12 = paint3.getFontMetrics();
                canvas.drawText(str6, f, z1.z(fontMetrics12.ascent, fontMetrics12.descent, 0.5f, f2), paint3);
                if (this.e == 1) {
                    float f190 = 0.09f * fMin;
                    canvas.drawCircle(f188 - f190, f187 + f190, fMin * 0.045f, paint);
                }
                break;
            case 35:
                float f191 = 0.35f * fMin;
                float f192 = 0.145f * fMin;
                float f193 = 0.085f * fMin;
                float f194 = f - f191;
                float f195 = f2 - f191;
                float f196 = f + f191;
                float f197 = f191 + f2;
                paint2.setStrokeWidth(0.074f * fMin);
                path.reset();
                float f198 = f195 + f192;
                path.moveTo(f194, f198);
                float f199 = f195 + f193;
                path.lineTo(f194, f199);
                float f200 = f194 + f193;
                path.quadTo(f194, f195, f200, f195);
                float f201 = f194 + f192;
                path.lineTo(f201, f195);
                canvas.drawPath(path, paint2);
                path.reset();
                float f202 = f196 - f192;
                path.moveTo(f202, f195);
                float f203 = f196 - f193;
                path.lineTo(f203, f195);
                path.quadTo(f196, f195, f196, f199);
                path.lineTo(f196, f198);
                canvas.drawPath(path, paint2);
                path.reset();
                float f204 = f197 - f192;
                path.moveTo(f194, f204);
                float f205 = f197 - f193;
                path.lineTo(f194, f205);
                path.quadTo(f194, f197, f200, f197);
                path.lineTo(f201, f197);
                canvas.drawPath(path, paint2);
                path.reset();
                path.moveTo(f202, f197);
                path.lineTo(f203, f197);
                path.quadTo(f196, f197, f196, f205);
                path.lineTo(f196, f204);
                canvas.drawPath(path, paint2);
                paint2.setStrokeWidth(0.056f * fMin);
                canvas.drawCircle(f, f2, 0.155f * fMin, paint2);
                canvas.drawCircle(f, f2, 0.058f * fMin, paint);
                if (this.e >= 2) {
                    float f206 = fMin * 0.055f;
                    float f207 = fMin * 0.01f;
                    canvas.drawLine(f, f195 - f207, f, f195 + f206, paint2);
                    canvas.drawLine(f, f197 - f206, f, f197 + f207, paint2);
                    canvas.drawLine(f194 - f207, f2, f194 + f206, f2, paint2);
                    canvas.drawLine(f196 - f206, f2, f196 + f207, f2, paint2);
                }
                break;
            case 36:
                camIconView = this;
                canvas.drawCircle(f, f2, z1.c(fMin, 0.064f, fMin, 0.37f, paint2), paint2);
                paint3.setTypeface(Typeface.create(Typeface.SERIF, 3));
                paint3.setTextSize(fMin * 0.5f);
                Paint.FontMetrics fontMetrics13 = paint3.getFontMetrics();
                canvas.drawText("ƒ", f - (fMin * 0.02f), z1.z(fontMetrics13.ascent, fontMetrics13.descent, 0.5f, f2), paint3);
                paint3.setTypeface(ad0.m(700));
                break;
            case 37:
                paint2.setStrokeWidth(fMin * 0.068f);
                path.reset();
                float f208 = 0.2f * fMin;
                float f209 = f - f208;
                float f210 = f2 - (0.25f * fMin);
                path.moveTo(f209, f210);
                float f211 = f2 - (0.02f * fMin);
                path.lineTo(f209, f211);
                float f212 = 0.14f * fMin;
                float f213 = f2 + f212;
                float f214 = f + f208;
                path.cubicTo(f209, f213, f214, f213, f214, f211);
                path.lineTo(f214, f210);
                float f215 = 0.09f * fMin;
                float f216 = f2 - f212;
                path.lineTo(f + f215, f216);
                float f217 = 0.28f * fMin;
                float f218 = f2 - f217;
                path.lineTo(f, f218);
                path.lineTo(f - f215, f216);
                path.close();
                canvas.drawPath(path, paint2);
                canvas.drawLine(f, f2 + f215, f, (0.33f * fMin) + f2, paint2);
                path.reset();
                float f219 = (0.29f * fMin) + f2;
                path.moveTo(f, f219);
                float f220 = 0.18f * fMin;
                float f221 = (fMin * 0.27f) + f2;
                float f222 = 0.23f * fMin;
                float f223 = (0.15f * fMin) + f2;
                path.quadTo(f - f220, f221, f - f222, f223);
                path.moveTo(f, f219);
                path.quadTo(f220 + f, f221, f222 + f, f223);
                canvas.drawPath(path, paint2);
                camIconView = this;
                if (camIconView.e == 0) {
                    paint2.setStrokeWidth(fMin * 0.062f);
                    canvas.drawLine(f - f217, f218, f + f217, f2 + f217, paint2);
                }
                break;
            case 38:
                float f224 = 0.34f * fMin;
                float f225 = 0.14f * fMin;
                float f226 = 0.08f * fMin;
                float f227 = f - f224;
                float f228 = f2 - f224;
                float f229 = f + f224;
                float f230 = f224 + f2;
                float f231 = 0.07f * fMin;
                paint2.setStrokeWidth(f231);
                path.reset();
                float f232 = f228 + f225;
                path.moveTo(f227, f232);
                float f233 = f228 + f226;
                path.lineTo(f227, f233);
                float f234 = f227 + f226;
                path.quadTo(f227, f228, f234, f228);
                float f235 = f227 + f225;
                path.lineTo(f235, f228);
                float f236 = f229 - f225;
                path.moveTo(f236, f228);
                float f237 = f229 - f226;
                path.lineTo(f237, f228);
                path.quadTo(f229, f228, f229, f233);
                path.lineTo(f229, f232);
                float f238 = f230 - f225;
                path.moveTo(f227, f238);
                float f239 = f230 - f226;
                path.lineTo(f227, f239);
                path.quadTo(f227, f230, f234, f230);
                path.lineTo(f235, f230);
                path.moveTo(f236, f230);
                path.lineTo(f237, f230);
                path.quadTo(f229, f230, f229, f239);
                path.lineTo(f229, f238);
                canvas.drawPath(path, paint2);
                paint2.setStrokeWidth(fMin * 0.064f);
                float f240 = fMin * 0.17f;
                float f241 = f - f240;
                float f242 = fMin * 0.11f;
                float f243 = f2 - f242;
                float f244 = f + f240;
                canvas.drawLine(f241, f243, f244, f243, paint2);
                canvas.drawLine(f241, f2, f244, f2, paint2);
                float f245 = f2 + f242;
                canvas.drawLine(f241, f245, f + f231, f245, paint2);
                break;
            default:
                break;
        }
    }

    public void setBadgeText(String str) {
        if (str == null) {
            str = "";
        }
        this.f = str;
        invalidate();
    }

    public void setIconColor(int i) {
        this.g = i;
        invalidate();
    }

    public void setKind(int i) {
        this.d = i;
        invalidate();
    }

    public void setSubMode(int i) {
        this.e = i;
        invalidate();
    }
}
