package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class tt extends View {
    public final ps d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Path j;
    public final Path k;
    public final RectF l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt(Context context) {
        super(context);
        ps psVar = rs.e;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        Paint paint3 = new Paint(1);
        this.g = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        Paint paint5 = new Paint(1);
        this.i = paint5;
        this.j = new Path();
        this.k = new Path();
        this.l = new RectF();
        this.d = psVar;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(520093695);
        paint.setStrokeWidth(1.2f);
        paint2.setStyle(style);
        paint2.setColor(956301311);
        paint2.setStrokeWidth(1.5f);
        paint2.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 0.0f));
        paint3.setStyle(style);
        paint3.setStrokeWidth(ad0.f(context, 2.6f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint4.setStyle(Paint.Style.FILL);
        paint5.setColor(-1426063361);
        paint5.setTextSize(ad0.f(context, 10.5f));
        paint5.setTypeface(ad0.m(600));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = ad0.f(getContext(), 6.0f);
        RectF rectF = this.l;
        rectF.set(f, f, getWidth() - f, getHeight() - f);
        if (rectF.width() <= 10.0f || rectF.height() <= 10.0f) {
            return;
        }
        canvas.drawRoundRect(rectF, 16.0f, 16.0f, z1.i(1, -15592940));
        for (int i = 1; i <= 3; i++) {
            float f2 = i * 0.25f;
            float fWidth = (rectF.width() * f2) + rectF.left;
            float fHeight = (rectF.height() * f2) + rectF.top;
            float f3 = rectF.top;
            float f4 = rectF.bottom;
            Paint paint = this.e;
            canvas.drawLine(fWidth, f3, fWidth, f4, paint);
            canvas.drawLine(rectF.left, fHeight, rectF.right, fHeight, paint);
        }
        canvas.drawLine(rectF.left, rectF.bottom, rectF.right, rectF.top, this.f);
        ps psVar = this.d;
        float[] fArrD = rs.d(psVar);
        Path path = this.j;
        path.reset();
        for (int i2 = 0; i2 <= 64; i2++) {
            float f5 = i2 / 64.0f;
            float fJ = rs.j(fArrD, f5);
            float fWidth2 = (rectF.width() * f5) + rectF.left;
            float fHeight2 = rectF.bottom - (rectF.height() * fJ);
            if (i2 == 0) {
                path.moveTo(fWidth2, fHeight2);
            } else {
                path.lineTo(fWidth2, fHeight2);
            }
        }
        int i3 = psVar.a ? -10742 : -16087809;
        Path path2 = this.k;
        path2.set(path);
        path2.lineTo(rectF.right, rectF.bottom);
        path2.lineTo(rectF.left, rectF.bottom);
        path2.close();
        Paint paint2 = this.h;
        paint2.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, (16777215 & i3) | 973078528, 0, Shader.TileMode.CLAMP));
        canvas.drawPath(path2, paint2);
        Paint paint3 = this.g;
        paint3.setColor(i3);
        canvas.drawPath(path, paint3);
        Paint paint4 = this.i;
        paint4.setColor(i3);
        canvas.drawText(String.format(Locale.US, "SHD %.2f× · CON %.2f× · HI %.2f× · DH %d%%", Float.valueOf(psVar.g), Float.valueOf(psVar.d), Float.valueOf(psVar.h), Integer.valueOf(Math.round(psVar.j * 100.0f))), rectF.left + ad0.f(getContext(), 10.0f), rectF.top + ad0.f(getContext(), 17.0f), paint4);
    }
}
