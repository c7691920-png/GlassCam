package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class xz extends View {
    public int d;
    public int e;
    public final Paint f;
    public final Paint g;
    public final Path h;
    public final RectF i;

    public xz(Context context, int i) {
        super(context);
        this.e = -15460837;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.g = paint2;
        this.h = new Path();
        this.i = new RectF();
        this.d = i;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStyle(Paint.Style.FILL);
    }

    public final void a(int i) {
        this.e = i;
        invalidate();
    }

    public final void b(int i) {
        this.d = i;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float fMin = Math.min(width, height);
        if (fMin <= 1.0f) {
        }
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        Paint paint = this.f;
        paint.setColor(this.e);
        Paint paint2 = this.g;
        paint2.setColor(this.e);
        paint.setStrokeWidth(0.095f * fMin);
        int i = this.d;
        RectF rectF = this.i;
        Path path = this.h;
        switch (i) {
            case 1:
                float f3 = 0.16f * fMin;
                float f4 = fMin * 0.3f;
                float f5 = f + f3;
                float f6 = f - (f3 * 1.1f);
                canvas.drawLine(f5, f2 - f4, f6, f2, paint);
                canvas.drawLine(f6, f2, f5, f2 + f4, paint);
                break;
            case 2:
                float f7 = 0.085f * fMin;
                float f8 = fMin * 0.28f;
                canvas.drawCircle(f - f8, f2, f7, paint2);
                canvas.drawCircle(f, f2, f7, paint2);
                canvas.drawCircle(f + f8, f2, f7, paint2);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                float f9 = 0.32f * fMin;
                float f10 = f2 - (0.05f * fMin);
                float f11 = (0.36f * fMin) + f2;
                path.reset();
                float f12 = 0.48f * f9;
                path.moveTo(f - f12, f10);
                float f13 = f - f9;
                path.lineTo(f13, f10);
                path.lineTo(f13, f11);
                float f14 = f + f9;
                path.lineTo(f14, f11);
                path.lineTo(f14, f10);
                path.lineTo(f12 + f, f10);
                canvas.drawPath(path, paint);
                float f15 = f2 - (0.38f * fMin);
                canvas.drawLine(f, (0.12f * fMin) + f2, f, f15, paint);
                float f16 = fMin * 0.17f;
                float f17 = (fMin * 0.16f) + f15;
                canvas.drawLine(f - f16, f17, f, f15, paint);
                canvas.drawLine(f + f16, f17, f, f15, paint);
                break;
            case 4:
            case 5:
                path.reset();
                float f18 = fMin * 0.042f;
                float f19 = (7.5f * f18) + f2;
                path.moveTo(f, f19);
                float f20 = 10.5f * f18;
                float f21 = (1.0f * f18) + f2;
                float f22 = 10.2f * f18;
                float f23 = f2 - (8.2f * f18);
                float f24 = 4.2f * f18;
                float f25 = f2 - (8.0f * f18);
                path.cubicTo(f - f20, f21, f - f22, f23, f - f24, f25);
                float f26 = 1.5f * f18;
                float f27 = f2 - (7.9f * f18);
                float f28 = f2 - (5.2f * f18);
                path.cubicTo(f - f26, f27, f, f28, f, f2 - (f18 * 4.5f));
                path.cubicTo(f, f28, f + f26, f27, f + f24, f25);
                path.cubicTo(f + f22, f23, f + f20, f21, f, f19);
                path.close();
                if (this.d == 5) {
                    paint = paint2;
                }
                canvas.drawPath(path, paint);
                break;
            case 6:
                canvas.drawCircle(f, f2, fMin * 0.38f, paint);
                canvas.drawCircle(f, f2 - (0.15f * fMin), 0.055f * fMin, paint2);
                canvas.drawLine(f, f2 - (0.01f * fMin), f, (fMin * 0.18f) + f2, paint);
                break;
            case 7:
                float f29 = 0.36f * fMin;
                float f30 = f - f29;
                float f31 = f29 + f;
                float f32 = 0.24f * fMin;
                float[] fArr = {f2 - f32, f2, f2 + f32};
                float[] fArr2 = {f - (0.12f * fMin), (0.16f * fMin) + f, f - (0.06f * fMin)};
                float f33 = fMin * 0.085f;
                for (int i2 = 0; i2 < 3; i2++) {
                    float f34 = fArr[i2];
                    canvas.drawLine(f30, f34, fArr2[i2] - f33, f34, paint);
                    float f35 = fArr2[i2] + f33;
                    float f36 = fArr[i2];
                    canvas.drawLine(f35, f36, f31, f36, paint);
                    canvas.drawCircle(fArr2[i2], fArr[i2], f33, paint);
                }
                break;
            case 8:
                float f37 = f2 - (0.24f * fMin);
                float f38 = (0.36f * fMin) + f2;
                float f39 = fMin * 0.28f;
                float f40 = 1.2f * f39;
                canvas.drawLine(f - f40, f37, f + f40, f37, paint);
                float f41 = 0.45f * f39;
                rectF.set(f - f41, f37 - (0.13f * fMin), f41 + f, f37);
                float f42 = fMin * 0.06f;
                canvas.drawRoundRect(rectF, f42, f42, paint);
                path.reset();
                float f43 = 0.92f * f39;
                path.moveTo(f - f43, f37);
                float f44 = 0.78f * f39;
                path.lineTo(f - f44, f38);
                path.lineTo(f44 + f, f38);
                path.lineTo(f43 + f, f37);
                canvas.drawPath(path, paint);
                float f45 = 0.32f * f39;
                float f46 = (0.14f * fMin) + f37;
                float f47 = f39 * 0.28f;
                float f48 = f38 - (fMin * 0.12f);
                canvas.drawLine(f - f45, f46, f - f47, f48, paint);
                canvas.drawLine(f + f45, f46, f + f47, f48, paint);
                break;
            case 9:
                canvas.drawCircle(f, f2, z1.c(fMin, 0.09f, fMin, 0.36f, paint), paint);
                canvas.drawCircle(f, f2, fMin * 0.2f, paint);
                canvas.drawCircle(f, f2, fMin * 0.075f, paint2);
                break;
            case 10:
                float f49 = 0.38f * fMin;
                float f50 = 0.24f * fMin;
                rectF.set(f - f49, f2 - f50, (0.14f * fMin) + f, f2 + f50);
                float f51 = 0.09f * fMin;
                canvas.drawRoundRect(rectF, f51, f51, paint);
                path.reset();
                float f52 = (0.16f * fMin) + f;
                float f53 = 0.08f * fMin;
                path.moveTo(f52, f2 - f53);
                float f54 = f + f49;
                float f55 = fMin * 0.22f;
                path.lineTo(f54, f2 - f55);
                path.lineTo(f54, f55 + f2);
                path.lineTo(f52, f2 + f53);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 11:
                canvas.drawCircle(f, f2, 0.36f * fMin, paint);
                canvas.drawCircle(f, f2, fMin * 0.13f, paint2);
                break;
            case 12:
                float f56 = 0.26f * fMin;
                float f57 = 0.12f * fMin;
                int i3 = 0;
                while (true) {
                    if (i3 < 2) {
                        int i4 = 0;
                        for (int i5 = 2; i4 < i5; i5 = 2) {
                            float f58 = f57 * 0.5f;
                            float f59 = f56 + f57;
                            float f60 = (i4 * f59) + ((f - f56) - f58);
                            float f61 = (i3 * f59) + ((f2 - f56) - f58);
                            rectF.set(f60, f61, f60 + f56, f61 + f56);
                            float f62 = fMin * 0.06f;
                            canvas.drawRoundRect(rectF, f62, f62, paint2);
                            i4++;
                        }
                        i3++;
                    }
                    break;
                }
                break;
            case 13:
                path.reset();
                float f63 = f - (0.2f * fMin);
                float f64 = 0.3f * fMin;
                path.moveTo(f63, f2 - f64);
                path.lineTo((fMin * 0.32f) + f, f2);
                path.lineTo(f63, f2 + f64);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 14:
            case 15:
                path.reset();
                float f65 = f - (0.34f * fMin);
                float f66 = 0.12f * fMin;
                float f67 = f2 - f66;
                path.moveTo(f65, f67);
                float f68 = 0.14f * fMin;
                float f69 = f - f68;
                path.lineTo(f69, f67);
                float f70 = (0.08f * fMin) + f;
                float f71 = 0.3f * fMin;
                path.lineTo(f70, f2 - f71);
                path.lineTo(f70, f2 + f71);
                float f72 = f2 + f66;
                path.lineTo(f69, f72);
                path.lineTo(f65, f72);
                path.close();
                canvas.drawPath(path, paint2);
                if (this.d == 14) {
                    float f73 = 0.22f * fMin;
                    rectF.set(f - (0.02f * fMin), f2 - f73, (fMin * 0.32f) + f, f2 + f73);
                    canvas.drawArc(rectF, -48.0f, 96.0f, false, paint);
                } else {
                    float f74 = (0.18f * fMin) + f;
                    float f75 = f2 - f68;
                    float f76 = (fMin * 0.38f) + f;
                    float f77 = f2 + f68;
                    canvas.drawLine(f74, f75, f76, f77, paint);
                    canvas.drawLine(f76, f75, f74, f77, paint);
                }
                break;
            case 16:
                float f78 = 0.15f * fMin;
                float f79 = 0.11f * fMin;
                float f80 = f - f79;
                float f81 = 0.52f * fMin * 0.5f;
                float f82 = f2 - f81;
                float f83 = f2 + f81;
                rectF.set(f80 - f78, f82, f80, f83);
                float f84 = fMin * 0.04f;
                canvas.drawRoundRect(rectF, f84, f84, paint2);
                float f85 = f + f79;
                rectF.set(f85, f82, f78 + f85, f83);
                canvas.drawRoundRect(rectF, f84, f84, paint2);
                break;
            case 17:
                float f86 = 0.38f * fMin;
                float f87 = f2 - (0.22f * fMin);
                rectF.set(f - f86, f87, f + f86, (0.28f * fMin) + f2);
                float f88 = 0.09f * fMin;
                canvas.drawRoundRect(rectF, f88, f88, paint);
                float f89 = fMin * 0.14f;
                canvas.drawCircle(f, (0.03f * fMin) + f2, f89, paint);
                rectF.set(f - f89, f2 - (0.31f * fMin), f + f89, f87);
                float f90 = fMin * 0.04f;
                canvas.drawRoundRect(rectF, f90, f90, paint2);
                break;
            case 18:
                float f91 = 0.34f * fMin;
                float f92 = 0.22f * fMin;
                float f93 = f2 - f92;
                canvas.drawLine(f - f91, f93, f + f91, f93, paint);
                canvas.drawLine(f - f92, f2, f + f92, f2, paint);
                float f94 = fMin * 0.1f;
                float f95 = f2 + f92;
                canvas.drawLine(f - f94, f95, f + f94, f95, paint);
                break;
            case 19:
                float f96 = 0.32f * fMin;
                rectF.set(f - f96, f2 - (0.2f * fMin), (0.24f * fMin) + f, f2 + f96);
                float f97 = fMin * 0.08f;
                canvas.drawRoundRect(rectF, f97, f97, paint);
                float f98 = 0.18f * fMin;
                rectF.set(f - f98, f2 - (0.34f * fMin), (fMin * 0.36f) + f, f2 + f98);
                canvas.drawRoundRect(rectF, f97, f97, paint);
                break;
            case 20:
                float f99 = 0.2f * fMin;
                float f100 = f2 - (0.32f * fMin);
                canvas.drawLine(f - f99, f100, f + f99, f100, paint);
                float f101 = 0.28f * fMin;
                float f102 = f2 - f99;
                canvas.drawLine(f - f101, f102, f + f101, f102, paint);
                float f103 = 0.34f * fMin;
                float f104 = fMin * 0.08f;
                rectF.set(f - f103, f2 - f104, f + f103, f2 + f103);
                canvas.drawRoundRect(rectF, f104, f104, paint);
                break;
            case 21:
                float f105 = 0.07f * fMin;
                canvas.drawCircle(f - f105, f2 - f105, fMin * 0.26f, paint);
                float f106 = 0.12f * fMin;
                float f107 = fMin * 0.36f;
                canvas.drawLine(f + f106, f2 + f106, f + f107, f2 + f107, paint);
                break;
            case 22:
                path.reset();
                path.moveTo(f - (0.28f * fMin), (0.02f * fMin) + f2);
                path.lineTo(f - (0.06f * fMin), (0.24f * fMin) + f2);
                path.lineTo((0.3f * fMin) + f, f2 - (fMin * 0.2f));
                canvas.drawPath(path, paint);
                break;
            case 23:
                float f108 = fMin * 0.28f;
                float f109 = f - f108;
                float f110 = f2 - f108;
                float f111 = f + f108;
                float f112 = f2 + f108;
                canvas.drawLine(f109, f110, f111, f112, paint);
                canvas.drawLine(f111, f110, f109, f112, paint);
                break;
            case 24:
            case 25:
                float f113 = 0.3f * fMin;
                float f114 = 0.12f * fMin;
                rectF.set(f - (0.26f * fMin), f2 - f113, f + f114, (0.14f * fMin) + f2);
                float f115 = fMin * 0.06f;
                canvas.drawRoundRect(rectF, f115, f115, paint);
                float f116 = 0.08f * fMin;
                rectF.set(f - f116, f2 - f114, (0.28f * fMin) + f, f2 + f113);
                canvas.drawRoundRect(rectF, f115, f115, paint);
                if (this.d == 25) {
                    float f117 = (0.1f * fMin) + f;
                    canvas.drawLine(f117, f2 - (0.02f * fMin), f117, (0.18f * fMin) + f2, paint);
                    float f118 = f2 + f116;
                    canvas.drawLine(f, f118, (fMin * 0.2f) + f, f118, paint);
                }
                break;
            case 26:
                float f119 = 0.36f * fMin;
                float f120 = 0.2f * fMin;
                canvas.drawOval(new RectF(f - f119, f2 - f120, f119 + f, f2 + f120), paint);
                canvas.drawCircle(f, f2, 0.11f * fMin, paint2);
                float f121 = 0.28f * fMin;
                float f122 = fMin * 0.26f;
                canvas.drawLine(f - f121, f2 - f122, f + f121, f2 + f122, paint);
                break;
            case 27:
                float f123 = 0.34f * fMin;
                float f124 = 0.26f * fMin;
                float f125 = fMin * 0.08f;
                canvas.drawRoundRect(new RectF(f - f123, f2 - f124, f + f123, f2 + f124), f125, f125, paint);
                path.reset();
                float f126 = f - (0.1f * fMin);
                float f127 = 0.12f * fMin;
                path.moveTo(f126, f2 - f127);
                path.lineTo((fMin * 0.14f) + f, f2);
                path.lineTo(f126, f2 + f127);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 28:
                float f128 = 0.3f * fMin;
                float f129 = 0.18f * fMin;
                float f130 = fMin * 0.06f;
                canvas.drawRoundRect(new RectF(f - f128, f2 - f129, f + f129, (0.28f * fMin) + f2), f130, f130, paint);
                float f131 = 0.14f * fMin;
                canvas.drawRoundRect(new RectF(f - f131, f2 - f128, (fMin * 0.32f) + f, f2 + f131), f130, f130, paint);
                break;
            case 29:
                path.reset();
                float f132 = f - (0.14f * fMin);
                float f133 = 0.26f * fMin;
                path.moveTo(f132, f2 - f133);
                path.lineTo((fMin * 0.16f) + f, f2);
                path.lineTo(f132, f2 + f133);
                canvas.drawPath(path, paint);
                break;
        }
    }
}
