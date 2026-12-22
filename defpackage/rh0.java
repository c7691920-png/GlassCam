package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class rh0 extends View {
    public final Paint d;
    public final RectF e;
    public final RectF f;
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh0(MainActivity mainActivity, boolean z) {
        super(mainActivity);
        this.g = z;
        this.d = new Paint(1);
        this.e = new RectF();
        this.f = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight());
        float f = 0.14f * fMin;
        float f2 = 0.46f * fMin;
        RectF rectF = this.e;
        float f3 = f + f2;
        rectF.set(f, f, f3, f3);
        RectF rectF2 = this.f;
        float f4 = fMin - f;
        float f5 = f4 - f2;
        rectF2.set(f5, f5, f4, f4);
        Paint paint = this.d;
        if (this.g) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(1728053247);
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setColor(-654311425);
            canvas.drawRoundRect(rectF2, f, f, paint);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fMin * 0.085f);
        paint.setColor(-1862270977);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setColor(-654311425);
        canvas.drawRoundRect(rectF2, f, f, paint);
    }
}
