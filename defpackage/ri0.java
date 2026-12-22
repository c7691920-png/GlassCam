package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ri0 extends View {
    public final Paint d;
    public final Paint e;
    public final Path f;
    public final Path g;
    public final Path h;
    public final Path i;
    public final Path j;
    public final Path k;
    public float l;
    public final RectF m;
    public final RectF n;
    public final /* synthetic */ MainActivity o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri0(MainActivity mainActivity, MainActivity mainActivity2) {
        super(mainActivity2);
        this.o = mainActivity;
        Paint paint = new Paint();
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        this.f = new Path();
        this.g = new Path();
        this.h = new Path();
        this.i = new Path();
        this.j = new Path();
        this.k = new Path();
        this.l = -1.0f;
        this.m = new RectF();
        this.n = new RectF();
        setClickable(false);
        setFocusable(false);
        paint.setColor(-15855853);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
    }

    public final void a(Path path, float f, float f2, float f3) {
        Path path2 = this.k;
        path2.reset();
        path2.addCircle(f, f2, f3, Path.Direction.CW);
        path.set(this.j);
        path.op(path2, Path.Op.DIFFERENCE);
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.5f) {
            return;
        }
        canvas.save();
        canvas.translate(f, f2);
        Path path = this.f;
        Paint paint = this.d;
        canvas.drawPath(path, paint);
        canvas.restore();
        canvas.save();
        float f6 = f3 - f5;
        canvas.translate(f6, f2);
        canvas.drawPath(this.g, paint);
        canvas.restore();
        canvas.save();
        float f7 = f4 - f5;
        canvas.translate(f6, f7);
        canvas.drawPath(this.h, paint);
        canvas.restore();
        canvas.save();
        canvas.translate(f, f7);
        canvas.drawPath(this.i, paint);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        MainActivity mainActivity = this.o;
        if (mainActivity.U9 <= 0.005f) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        mainActivity.i0(width, height);
        RectF rectF = this.m;
        rectF.set(mainActivity.aa);
        float fWidth = rectF.width();
        float fA = MainActivity.a(mainActivity, 10.0f);
        float fA2 = MainActivity.a(mainActivity, 22.0f);
        float f3 = mainActivity.U9;
        float f4 = fA2 * f3;
        int iRound = Math.round(f3 * 255.0f);
        Paint paint = this.d;
        paint.setAlpha(iRound);
        if (Math.abs(f4 - this.l) > 0.25f) {
            this.l = f4;
            if (f4 > 0.5f) {
                Path path = this.j;
                path.reset();
                path.addRect(0.0f, 0.0f, f4, f4, Path.Direction.CW);
                a(this.f, f4, f4, f4);
                a(this.g, 0.0f, f4, f4);
                a(this.h, 0.0f, 0.0f, f4);
                a(this.i, f4, 0.0f, f4);
            }
        }
        float fMax = Math.max(0.0f, rectF.top);
        float f5 = height;
        float fMin = Math.min(f5, rectF.bottom);
        if (fMax > 0.0f) {
            canvas.drawRect(0.0f, 0.0f, width, fMax, paint);
        }
        if (fMin < f5) {
            canvas.drawRect(0.0f, fMin, width, f5, paint);
        }
        float f6 = rectF.left;
        float f7 = f6 - fA;
        float f8 = f7 - fWidth;
        if (f7 > 0.0f) {
            if (f8 > 0.0f) {
                canvas.drawRect(0.0f, fMax, f8, fMin, paint);
            }
            if (rectF.left > f7) {
                f = 0.0f;
                canvas.drawRect(Math.max(0.0f, f7), fMax, Math.min(width, rectF.left), fMin, paint);
            } else {
                f = 0.0f;
            }
            f2 = f4;
            b(canvas, f8, fMax, f7, fMin, f4);
        } else {
            f = 0.0f;
            f8 = f8;
            f2 = f4;
            if (f6 > 0.0f) {
                canvas.drawRect(0.0f, fMax, Math.min(width, f6), fMin, paint);
            }
        }
        float f9 = rectF.right;
        float f10 = fA + f9;
        float f11 = fWidth + f10;
        float f12 = width;
        if (f10 < f12) {
            if (f10 > f9) {
                canvas.drawRect(Math.max(f, f9), fMax, Math.min(f12, f10), fMin, paint);
            }
            if (f11 < f12) {
                canvas.drawRect(f11, fMax, f12, fMin, paint);
            }
            b(canvas, f10, fMax, f11, fMin, f2);
        } else if (f9 < f12) {
            canvas.drawRect(Math.max(f, f9), fMax, f12, fMin, paint);
        }
        b(canvas, rectF.left, fMax, rectF.right, fMin, f2);
        Paint paint2 = this.e;
        paint2.setStrokeWidth(ad0.g(mainActivity, 1.0f));
        paint2.setColor(Color.argb(Math.round(mainActivity.U9 * 72.0f), 255, 255, 255));
        float f13 = f;
        float f14 = f2;
        canvas.drawRoundRect(rectF, f14, f14, paint2);
        paint2.setColor(Color.argb(Math.round(mainActivity.U9 * 48.0f), 255, 255, 255));
        RectF rectF2 = this.n;
        rectF2.set(f8, rectF.top, f7, rectF.bottom);
        if (rectF2.right > f13) {
            canvas.drawRoundRect(rectF2, f14, f14, paint2);
        }
        rectF2.set(f10, rectF.top, f11, rectF.bottom);
        if (rectF2.left < f12) {
            canvas.drawRoundRect(rectF2, f14, f14, paint2);
        }
    }
}
