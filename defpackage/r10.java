package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class r10 extends View {
    public final /* synthetic */ int d = 0;
    public final Paint e;
    public final Object f;

    public r10(Activity activity) {
        super(activity);
        this.f = new Path();
        this.e = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d) {
            case 0:
                Paint paint = this.e;
                paint.setColor(-168429832);
                Path path = (Path) this.f;
                path.reset();
                path.moveTo(0.0f, 0.0f);
                path.lineTo(getWidth(), 0.0f);
                path.lineTo(getWidth() * 0.5f, getHeight());
                path.close();
                canvas.drawPath(path, paint);
                break;
            default:
                float width = getWidth() * 0.5f;
                float height = getHeight() * 0.5f;
                canvas.drawCircle(width, height, Math.min(width, height) - 1.0f, this.e);
                float fMin = Math.min(width, height) * 0.36f;
                float f = width - fMin;
                float f2 = height - fMin;
                float f3 = width + fMin;
                float f4 = fMin + height;
                Paint paint2 = (Paint) this.f;
                canvas.drawLine(f, f2, f3, f4, paint2);
                canvas.drawLine(f, f4, f3, f2, paint2);
                break;
        }
    }

    public r10(MainActivity mainActivity, MainActivity mainActivity2) {
        super(mainActivity2);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint.setColor(-667403712);
        paint2.setColor(-218103809);
        paint2.setStrokeWidth(ad0.g(mainActivity, 1.8f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }
}
