package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class x10 extends View {
    public int d;
    public int e;
    public final Paint f;
    public final Paint g;
    public final Path h;

    public x10(Context context, int i) {
        super(context);
        this.e = -15460837;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.g = paint2;
        this.h = new Path();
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

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fMin = Math.min(width, height);
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        Paint paint = this.f;
        paint.setColor(this.e);
        paint.setStrokeWidth(Math.max(1.5f, 0.085f * fMin));
        Paint paint2 = this.g;
        paint2.setColor(this.e);
        Path path = this.h;
        path.reset();
        int i = this.d;
        float f3 = 0.26f;
        switch (i) {
            case 1:
                float f4 = 0.08f * fMin;
                float f5 = f - f4;
                float f6 = f2 - (0.22f * fMin);
                path.moveTo(f5, f6);
                float f7 = fMin * 0.34f;
                float f8 = (0.24f * fMin) + f2;
                path.lineTo(f - f7, f8);
                path.lineTo(f5, f8);
                path.close();
                canvas.drawPath(path, paint);
                float f9 = fMin * 0.32f;
                canvas.drawLine(f, f2 - f9, f, f2 + f9, paint);
                path.reset();
                float f10 = f + f4;
                path.moveTo(f10, f6);
                path.lineTo(f + f7, f8);
                path.lineTo(f10, f8);
                path.close();
                canvas.drawPath(path, paint);
                break;
            case 2:
                float f11 = 0.28f * fMin;
                float f12 = 0.14f * fMin;
                canvas.drawRect(f - f11, f2 - f12, f + f12, f2 + f11, paint);
                float f13 = 0.04f * fMin;
                float f14 = fMin * 0.34f;
                float f15 = f + f14;
                canvas.drawArc(new RectF(f - f13, f2 - f14, f15, f13 + f2), -90.0f, 90.0f, false, paint);
                canvas.drawLine(f15, f2 - (0.15f * fMin), (0.24f * fMin) + f, f2 - (fMin * 0.26f), paint);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
            case 22:
                float f16 = i == 3 ? 1.0f : -1.0f;
                float f17 = fMin * 0.26f;
                canvas.drawArc(new RectF(f - f17, f2 - (fMin * 0.14f), f17 + f, (0.32f * fMin) + f2), f16 > 0.0f ? 190.0f : -10.0f, f16 > 0.0f ? 150.0f : -150.0f, false, paint);
                float f18 = f16 * fMin;
                float f19 = f - (f18 * 0.26f);
                float f20 = f2 - (0.08f * fMin);
                float f21 = (f18 * 0.14f) + f19;
                canvas.drawLine(f19, f20, f21, f20 - (0.12f * fMin), paint);
                canvas.drawLine(f19, f20, f21, (fMin * 0.1f) + f20, paint);
                break;
            case 4:
                float f22 = 0.075f * fMin;
                float f23 = fMin * 0.26f;
                canvas.drawCircle(f - f23, f2, f22, paint2);
                canvas.drawCircle(f, f2, f22, paint2);
                canvas.drawCircle(f + f23, f2, f22, paint2);
                break;
            case 5:
                float f24 = fMin * 0.34f;
                canvas.drawLine(f - f24, f2, f24 + f, f2, paint);
                canvas.drawCircle(f, f2, fMin * 0.14f, paint2);
                break;
            case 6:
                float f25 = 0.14f * fMin;
                float f26 = fMin * 0.26f;
                float f27 = f2 - f26;
                path.moveTo(f - f25, f27);
                path.lineTo(f + f25, f27);
                float f28 = 0.28f * fMin;
                float f29 = f26 + f2;
                path.lineTo(f + f28, f29);
                path.lineTo(f - f28, f29);
                path.close();
                canvas.drawPath(path, paint2);
                float f30 = fMin * 0.35f;
                canvas.drawLine(f, f2 - f30, f, f2 + f30, paint);
                break;
            case 7:
                float f31 = fMin * 0.26f;
                float f32 = f - f31;
                float f33 = 0.14f * fMin;
                path.moveTo(f32, f2 - f33);
                float f34 = f31 + f;
                float f35 = 0.28f * fMin;
                path.lineTo(f34, f2 - f35);
                path.lineTo(f34, f2 + f35);
                path.lineTo(f32, f2 + f33);
                path.close();
                canvas.drawPath(path, paint2);
                float f36 = fMin * 0.35f;
                canvas.drawLine(f - f36, f2, f + f36, f2, paint);
                break;
            case 8:
            case 11:
                canvas.drawCircle(f, f2, 0.18f * fMin, paint);
                int i2 = 0;
                for (int i3 = 360; i2 < i3; i3 = 360) {
                    double radians = Math.toRadians(i2);
                    canvas.drawLine(z1.A((float) Math.cos(radians), fMin, f3, f), z1.A((float) Math.sin(radians), fMin, f3, f2), z1.A((float) Math.cos(radians), fMin, 0.34f, f), z1.A((float) Math.sin(radians), fMin, 0.34f, f2), paint);
                    i2 += 45;
                    f3 = f3;
                }
                break;
            case 9:
                float f37 = 0.12f * fMin;
                float f38 = 0.17f * fMin;
                canvas.drawCircle(f, f2 - f37, f38, paint);
                float f39 = fMin * 0.13f;
                float f40 = f2 + f37;
                canvas.drawCircle(f - f39, f40, f38, paint);
                canvas.drawCircle(f + f39, f40, f38, paint);
                break;
            case 10:
                float f41 = fMin * 0.18f;
                float f42 = f - f41;
                float f43 = fMin * 0.34f;
                float f44 = f2 + f41;
                canvas.drawLine(f42, f2 - f43, f42, f44, paint);
                canvas.drawLine(f42, f44, f + f43, f44, paint);
                float f45 = f - f43;
                float f46 = f2 - f41;
                float f47 = f + f41;
                canvas.drawLine(f45, f46, f47, f46, paint);
                canvas.drawLine(f47, f46, f47, f2 + f43, paint);
                break;
            case 12:
            case 19:
                float f48 = fMin * 0.28f;
                canvas.drawCircle(f, f2, f48, paint);
                canvas.drawArc(new RectF(f - f48, f2 - f48, f + f48, f2 + f48), 90.0f, 180.0f, true, paint2);
                break;
            case 13:
                float f49 = 0.22f * fMin;
                float f50 = 0.28f * fMin;
                canvas.drawOval(new RectF(f - f49, f2 - f50, f49 + f, f2 + f50), paint);
                canvas.drawCircle(f, (0.08f * fMin) + f2, fMin * 0.11f, paint2);
                break;
            case 14:
                float f51 = 0.28f * fMin;
                canvas.drawRect(f - f51, f2 - f51, f + f51, f2 + f51, paint);
                float f52 = fMin * 0.24f;
                canvas.drawLine(f - f52, f2 + f52, f + f52, f2 - f52, paint);
                break;
            case 15:
                canvas.drawLine(f, f2 - (fMin * 0.3f), f, (fMin * 0.18f) + f2, paint);
                canvas.drawCircle(f, (0.2f * fMin) + f2, fMin * 0.12f, paint2);
                break;
            case 16:
            case 17:
            case 18:
                float f53 = 0.26f * fMin;
                float f54 = 0.28f * fMin;
                float f55 = 0.1f * fMin;
                float f56 = 0.14f * fMin;
                float f57 = fMin * 0.06f;
                canvas.drawRoundRect(new RectF(f - f53, f2 - f54, f + f55, f2 + f56), f57, f57, paint);
                canvas.drawRoundRect(new RectF(f - f55, f2 - f56, f + f53, f2 + f54), f57, f57, paint);
                break;
            case 20:
                canvas.drawCircle(f, f2, fMin * 0.28f, paint);
                float f58 = 0.14f * fMin;
                float f59 = (0.16f * fMin) + f2;
                path.moveTo(f - f58, f59);
                path.lineTo(f, f2 - (fMin * 0.18f));
                path.lineTo(f + f58, f59);
                canvas.drawPath(path, paint);
                break;
            case 21:
                float f60 = fMin * 0.18f;
                float f61 = 0.16f * fMin;
                float f62 = fMin * 0.1f;
                canvas.drawCircle(f - f60, f2 - f61, f62, paint2);
                canvas.drawCircle(f60 + f, f2 + f61, f62, paint2);
                float f63 = fMin * 0.08f;
                canvas.drawLine(f - f62, f2 - f63, f + f62, f2 + f63, paint);
                break;
            case 23:
                float f64 = 0.24f * fMin;
                float f65 = 0.04f * fMin;
                float f66 = 0.3f * fMin;
                float f67 = 0.06f * fMin;
                canvas.drawRoundRect(new RectF(f - f64, f2 - f65, f + f64, f2 + f66), f67, f67, paint2);
                float f68 = fMin * 0.16f;
                canvas.drawArc(new RectF(f - f68, f2 - f66, f + f68, f2 + f65), 180.0f, 180.0f, false, paint);
                break;
            case 24:
                float f69 = 0.34f * fMin;
                float f70 = 0.2f * fMin;
                canvas.drawOval(new RectF(f - f69, f2 - f70, f69 + f, f2 + f70), paint);
                canvas.drawCircle(f, f2, fMin * 0.1f, paint2);
                float f71 = 0.28f * fMin;
                float f72 = fMin * 0.26f;
                canvas.drawLine(f - f71, f2 - f72, f + f71, f2 + f72, paint);
                break;
            case 25:
                float f73 = 0.21f * fMin;
                float f74 = fMin * 0.08f;
                canvas.drawRoundRect(new RectF(f - (0.32f * fMin), f2 - f73, (0.12f * fMin) + f, f73 + f2), f74, f74, paint2);
                float f75 = (0.14f * fMin) + f;
                path.moveTo(f75, f2 - f74);
                float f76 = (fMin * 0.34f) + f;
                float f77 = fMin * 0.17f;
                path.lineTo(f76, f2 - f77);
                path.lineTo(f76, f77 + f2);
                path.lineTo(f75, f2 + f74);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 26:
            case 27:
                float f78 = fMin * 0.32f;
                float f79 = f - f78;
                float f80 = 0.11f * fMin;
                float f81 = f2 - f80;
                path.moveTo(f79, f81);
                float f82 = 0.16f * fMin;
                float f83 = f - f82;
                path.lineTo(f83, f81);
                float f84 = 0.04f * fMin;
                float f85 = f + f84;
                float f86 = 0.26f * fMin;
                path.lineTo(f85, f2 - f86);
                path.lineTo(f85, f86 + f2);
                float f87 = f80 + f2;
                path.lineTo(f83, f87);
                path.lineTo(f79, f87);
                path.close();
                canvas.drawPath(path, paint2);
                if (this.d == 26) {
                    canvas.drawArc(new RectF(f - (0.02f * fMin), f2 - f82, (0.2f * fMin) + f, f2 + f82), -50.0f, 100.0f, false, paint);
                    float f88 = fMin * 0.28f;
                    canvas.drawArc(new RectF(f - f84, f2 - f88, f + f78, f2 + f88), -50.0f, 100.0f, false, paint);
                } else {
                    float f89 = 0.28f * fMin;
                    canvas.drawLine(f - f89, f2 - f89, (fMin * 0.3f) + f, f2 + f89, paint);
                }
                break;
            case 28:
                float f90 = f - (0.2f * fMin);
                float f91 = 0.26f * fMin;
                path.moveTo(f90, f2 - f91);
                path.lineTo((fMin * 0.28f) + f, f2);
                path.lineTo(f90, f2 + f91);
                path.close();
                canvas.drawPath(path, paint2);
                break;
            case 29:
                float f92 = 0.14f * fMin;
                float f93 = f - (0.22f * fMin);
                float f94 = 0.24f * fMin;
                float f95 = f2 - f94;
                float f96 = f2 + f94;
                float f97 = 0.3f * f92;
                canvas.drawRoundRect(new RectF(f93, f95, f93 + f92, f96), f97, f97, paint2);
                float f98 = (fMin * 0.08f) + f;
                canvas.drawRoundRect(new RectF(f98, f95, f98 + f92, f96), f97, f97, paint2);
                break;
            case 30:
                float f99 = 0.36f * fMin;
                float f100 = fMin * 0.22f;
                RectF rectF = new RectF(f - f99, f2 - f99, f + f99, f99 + f2);
                for (int i4 = 0; i4 < 360; i4 += 45) {
                    canvas.drawArc(rectF, i4 + 8.0f, 26.0f, false, paint);
                }
                canvas.drawCircle(f, f2, f100, paint);
                canvas.drawCircle(f, f2, fMin * 0.065f, paint2);
                break;
            case 31:
                float f101 = 0.32f * fMin;
                float f102 = 0.28f * fMin;
                float f103 = 0.09f * fMin;
                canvas.drawRoundRect(new RectF(f - f101, f2 - f102, f101 + f, f2 + f102), f103, f103, paint);
                float f104 = 0.3f * fMin;
                float f105 = (0.12f * fMin) + f2;
                canvas.drawLine(f - f104, f105, f + f104, f105, paint);
                float f106 = 0.2f * fMin;
                float f107 = f2 + f106;
                canvas.drawCircle(f - (0.16f * fMin), f107, 0.035f * fMin, paint2);
                canvas.drawLine(f - (fMin * 0.05f), f107, f + f106, f107, paint);
                break;
        }
    }
}
