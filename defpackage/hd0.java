package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class hd0 extends View {
    public final /* synthetic */ int d = 0;
    public final Paint e;
    public RectF f;
    public final Object g;
    public Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(LiquidGlassPreviewCard liquidGlassPreviewCard, MainActivity mainActivity) {
        super(mainActivity);
        this.h = liquidGlassPreviewCard;
        this.e = new Paint(2);
        this.g = new Rect();
        this.f = new RectF();
    }

    public void a(Canvas canvas, RectF rectF, float f, float f2) {
        float fMin = Math.min(f, Math.min(rectF.width(), rectF.height()) * 0.28f);
        float fMin2 = Math.min(f2, 0.5f * fMin);
        Path path = (Path) this.g;
        path.reset();
        path.moveTo(rectF.left, rectF.top + fMin);
        path.lineTo(rectF.left, rectF.top + fMin2);
        float f3 = rectF.left;
        float f4 = rectF.top;
        path.quadTo(f3, f4, f3 + fMin2, f4);
        path.lineTo(rectF.left + fMin, rectF.top);
        path.moveTo(rectF.right - fMin, rectF.top);
        path.lineTo(rectF.right - fMin2, rectF.top);
        float f5 = rectF.right;
        float f6 = rectF.top;
        path.quadTo(f5, f6, f5, f6 + fMin2);
        path.lineTo(rectF.right, rectF.top + fMin);
        path.moveTo(rectF.left, rectF.bottom - fMin);
        path.lineTo(rectF.left, rectF.bottom - fMin2);
        float f7 = rectF.left;
        float f8 = rectF.bottom;
        path.quadTo(f7, f8, f7 + fMin2, f8);
        path.lineTo(rectF.left + fMin, rectF.bottom);
        path.moveTo(rectF.right - fMin, rectF.bottom);
        path.lineTo(rectF.right - fMin2, rectF.bottom);
        float f9 = rectF.right;
        float f10 = rectF.bottom;
        path.quadTo(f9, f10, f9, f10 - fMin2);
        path.lineTo(rectF.right, rectF.bottom - fMin);
        canvas.drawPath(path, this.e);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d) {
            case 0:
                int width = getWidth();
                int height = getHeight();
                if (width > 0 && height > 0) {
                    float f = width;
                    float f2 = 480.0f / f;
                    LiquidGlassPreviewCard liquidGlassPreviewCard = (LiquidGlassPreviewCard) this.h;
                    int iF = z1.f(liquidGlassPreviewCard.f, f2, 678, 0);
                    float f3 = height;
                    int iMax = Math.max(iF + 1, Math.min(680, Math.round((liquidGlassPreviewCard.f + f3) * f2)));
                    Rect rect = (Rect) this.g;
                    rect.set(0, iF, 480, iMax);
                    RectF rectF = this.f;
                    rectF.set(0.0f, 0.0f, f, f3);
                    canvas.drawBitmap(liquidGlassPreviewCard.e, rect, rectF, this.e);
                    break;
                }
                break;
            default:
                RectF rectF2 = this.f;
                Paint paint = this.e;
                if (rectF2 != null) {
                    paint.setColor(-251668982);
                    paint.setStrokeWidth(ad0.g(getContext(), 2.6f));
                    a(canvas, this.f, ad0.g(getContext(), 16.0f), ad0.g(getContext(), 6.0f));
                } else if (((RectF) this.h) != null) {
                    paint.setColor(-1711286774);
                    paint.setStrokeWidth(ad0.g(getContext(), 1.8f));
                    a(canvas, (RectF) this.h, ad0.g(getContext(), 12.0f), ad0.g(getContext(), 5.0f));
                }
                break;
        }
    }

    public hd0(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.e = paint;
        this.g = new Path();
        setClickable(false);
        setFocusable(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }
}
