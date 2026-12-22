package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class zz extends View {
    public final Paint d;
    public final xz e;
    public final /* synthetic */ a00 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(a00 a00Var, GalleryActivity galleryActivity) {
        super(galleryActivity);
        this.f = a00Var;
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setTypeface(ad0.m(600));
        paint.setTextAlign(Paint.Align.CENTER);
        int[] iArr = a00Var.e;
        this.e = iArr != null ? new xz(galleryActivity, iArr[0]) : null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0121  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Paint.FontMetrics fontMetrics;
        xz xzVar;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        a00 a00Var = this.f;
        float f = width / a00Var.f;
        float f2 = getResources().getDisplayMetrics().density;
        Paint paint = this.d;
        boolean z = a00Var.g;
        paint.setTextSize((z ? 9.5f : 12.5f) * f2);
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        int i2 = 0;
        while (i2 < a00Var.f) {
            float f3 = i2;
            float f4 = (f3 + 0.5f) * f;
            float fMax = Math.max(0.0f, 1.0f - Math.abs(a00Var.n - f3));
            boolean z2 = a00Var.u;
            if (z2) {
                i = a00Var.t == -1 ? -1526726657 : -654311425;
            } else {
                i = -1441524197;
            }
            int i3 = (z2 || a00Var.t != -1) ? a00Var.t : -15460837;
            float fMax2 = Math.max(0.0f, Math.min(1.0f, fMax));
            float f5 = f;
            Paint.FontMetrics fontMetrics3 = fontMetrics2;
            int iArgb = Color.argb(z1.d(Color.alpha(i3) - Color.alpha(i), fMax2, Color.alpha(i)), z1.d(Color.red(i3) - Color.red(i), fMax2, Color.red(i)), z1.d(Color.green(i3) - Color.green(i), fMax2, Color.green(i)), z1.d(Color.blue(i3) - Color.blue(i), fMax2, Color.blue(i)));
            String[] strArr = a00Var.d;
            if (!z || (xzVar = this.e) == null) {
                fontMetrics = fontMetrics3;
                paint.setColor(iArgb);
                canvas.drawText(strArr[i2], f4, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, height * 0.5f), paint);
            } else {
                int[] iArr = a00Var.e;
                if (i2 < iArr.length) {
                    int iRound = Math.round(17.0f * f2);
                    xzVar.b(iArr[i2]);
                    xzVar.a(iArgb);
                    canvas.save();
                    float f6 = height;
                    canvas.translate(f4 - (iRound * 0.5f), 0.16f * f6);
                    xzVar.layout(0, 0, iRound, iRound);
                    xzVar.draw(canvas);
                    canvas.restore();
                    paint.setColor(iArgb);
                    fontMetrics = fontMetrics3;
                    canvas.drawText(strArr[i2], f4, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.25f, f6 * 0.78f), paint);
                } else {
                    fontMetrics = fontMetrics3;
                    paint.setColor(iArgb);
                    canvas.drawText(strArr[i2], f4, z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, height * 0.5f), paint);
                }
            }
            i2++;
            fontMetrics2 = fontMetrics;
            f = f5;
        }
    }
}
