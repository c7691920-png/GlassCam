package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class s10 extends View {
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ int f;
    public final /* synthetic */ c20 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s10(c20 c20Var, GalleryActivity galleryActivity, int i) {
        super(galleryActivity);
        this.g = c20Var;
        this.f = i;
        this.d = new Paint(1);
        this.e = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int width = getWidth();
        int height = getHeight();
        float fMin = Math.min(width, height) * 0.14f;
        Paint paint = this.d;
        paint.setStyle(Paint.Style.FILL);
        c20 c20Var = this.g;
        paint.setColor(c20Var.i ? 872415231 : 402653184);
        canvas.drawRoundRect(new RectF(c20Var.q(1.2f), c20Var.q(1.2f), width - c20Var.q(1.2f), height - c20Var.q(1.2f)), fMin, fMin, paint);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(!c20Var.p.w ? c20Var.q(2.2f) : Math.max(1.0f, c20Var.q(0.8f)));
        if (c20Var.p.w) {
            i = c20Var.i ? 1157627903 : 855638016;
        } else {
            i = c20Var.l | (-16777216);
        }
        paint.setColor(i);
        canvas.drawRoundRect(new RectF(c20Var.q(1.2f), c20Var.q(1.2f), width - c20Var.q(1.2f), height - c20Var.q(1.2f)), fMin, fMin, paint);
        Paint paint2 = this.e;
        paint2.setColor(this.f);
        paint2.setStrokeWidth(c20Var.q(1.8f));
        paint2.setStyle(style);
        float fMin2 = Math.min(width, height) * 0.22f;
        float f = width * 0.5f;
        float f2 = height * 0.5f;
        canvas.drawCircle(f, f2, fMin2, paint2);
        float f3 = fMin2 * 0.7f;
        canvas.drawLine(f - f3, f2 + f3, f + f3, f2 - f3, paint2);
    }
}
