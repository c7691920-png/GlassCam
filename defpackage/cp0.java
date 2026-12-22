package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class cp0 extends View {
    public final Paint d;
    public float e;

    public cp0(MainActivity mainActivity) {
        super(mainActivity);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = 1.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight()) / 28.0f;
        Paint paint = this.d;
        paint.setStrokeWidth(1.5f * fMin);
        paint.setColor(-12961219);
        float f = 14.0f * fMin;
        canvas.drawCircle(f, f, 12.5f * fMin, paint);
        paint.setStrokeWidth(1.75f * fMin);
        paint.setColor(-855309);
        Path path = new Path();
        path.moveTo(8.5f * fMin, 14.5f * fMin);
        path.lineTo(12.3f * fMin, 18.3f * fMin);
        path.lineTo(19.5f * fMin, fMin * 10.3f);
        Path path2 = new Path();
        PathMeasure pathMeasure = new PathMeasure(path, false);
        pathMeasure.getSegment(0.0f, pathMeasure.getLength() * this.e, path2, true);
        canvas.drawPath(path2, paint);
    }
}
