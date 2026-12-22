package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class fp0 extends View {
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Path g;
    public final PathInterpolator h;
    public final PathInterpolator i;
    public float j;
    public ValueAnimator k;

    public fp0(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Path path = new Path();
        this.g = path;
        this.h = new PathInterpolator(0.2f, 0.7f, 0.2f, 1.0f);
        this.i = new PathInterpolator(0.75f, 0.0f, 0.25f, 1.0f);
        this.j = 0.0f;
        paint.setColor(-16053492);
        paint.setStyle(Paint.Style.FILL);
        path.setFillType(Path.FillType.EVEN_ODD);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(mainActivity.getResources().getDisplayMetrics().density * 1.5f);
        paint3.setColor(-855309);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(mainActivity.getResources().getDisplayMetrics().scaledDensity * 17.0f);
        paint3.setTypeface(ad0.m(600));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006c  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float interpolation;
        float f;
        Path path;
        float f2;
        float f3;
        float width = getWidth();
        float height = getHeight();
        float f4 = width * 0.5f;
        float f5 = height * 0.5f;
        float f6 = getResources().getDisplayMetrics().density;
        float fA = 32.0f * f6;
        float fHypot = ((float) Math.hypot(width, height)) * 0.68f;
        float f7 = this.j;
        float f8 = 0.9f;
        float f9 = 1.0f;
        if (f7 >= 0.22f) {
            if (f7 >= 0.42f) {
                float interpolation2 = this.i.getInterpolation((f7 - 0.42f) / 0.58f);
                fA = z1.a(fHypot, fA, interpolation2, fA);
                interpolation = 1.0f - interpolation2;
            }
            f = fA;
            path = this.g;
            path.reset();
            path.addRect(0.0f, 0.0f, width, height, Path.Direction.CW);
            if (f > 0.5f) {
                path.addCircle(f4, f5, f, Path.Direction.CCW);
            }
            canvas.drawPath(path, this.d);
            if (f8 > 0.01f && f > 0.5f) {
                Paint paint = this.e;
                paint.setColor((Math.round(f8 * 255.0f) << 24) | 15921907);
                canvas.drawCircle(f4, f5, f, paint);
            }
            f2 = this.j;
            if (f2 > 0.1f || f2 >= 0.66f) {
            }
            float f10 = (f2 - 0.1f) / 0.56f;
            if (f10 < 0.25f) {
                float f11 = f10 / 0.25f;
                f3 = (1.0f - f11) * 8.0f * f6;
                f9 = f11;
            } else {
                f3 = 0.0f;
                if (f10 >= 0.72f) {
                    f9 = 1.0f - ((f10 - 0.72f) / 0.28f);
                }
            }
            Paint paint2 = this.f;
            paint2.setAlpha(Math.max(0, Math.min(255, Math.round(f9 * 255.0f))));
            canvas.drawText("Smooth Camera", f4, (f6 * 56.0f) + f5 + f3, paint2);
            return;
        }
        interpolation = this.h.getInterpolation(f7 / 0.22f);
        fA *= interpolation;
        f8 = 0.9f * interpolation;
        f = fA;
        path = this.g;
        path.reset();
        path.addRect(0.0f, 0.0f, width, height, Path.Direction.CW);
        if (f > 0.5f) {
            path.addCircle(f4, f5, f, Path.Direction.CCW);
        }
        canvas.drawPath(path, this.d);
        if (f8 > 0.01f) {
            Paint paint3 = this.e;
            paint3.setColor((Math.round(f8 * 255.0f) << 24) | 15921907);
            canvas.drawCircle(f4, f5, f, paint3);
        }
        f2 = this.j;
        if (f2 > 0.1f) {
        }
    }
}
