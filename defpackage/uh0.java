package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class uh0 extends View {
    public final Paint d;
    public final Paint e;
    public RadialGradient f;
    public float g;
    public long h;
    public boolean i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh0(MainActivity mainActivity, MainActivity mainActivity2, int i) {
        super(mainActivity2);
        this.j = i;
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        this.e = paint;
        this.g = -1.0f;
        this.h = SystemClock.uptimeMillis();
        this.i = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(MainActivity.a(mainActivity, 1.2f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = true;
        this.h = SystemClock.uptimeMillis();
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.i = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth() * 0.5f;
        float height = getHeight() * 0.5f;
        float fMin = Math.min(width, height);
        if (fMin <= 1.0f) {
            return;
        }
        RadialGradient radialGradient = this.f;
        Paint paint = this.d;
        int i = this.j;
        if (radialGradient == null || Math.abs(fMin - this.g) > 1.0f) {
            this.g = fMin;
            int i2 = i & 16777215;
            RadialGradient radialGradient2 = new RadialGradient(width, height, fMin, new int[]{1476395008 | i2, i2 | 436207616, 0}, new float[]{0.3f, 0.72f, 1.0f}, Shader.TileMode.CLAMP);
            this.f = radialGradient2;
            paint.setShader(radialGradient2);
        }
        float fSin = (((float) Math.sin((SystemClock.uptimeMillis() - this.h) * 0.001f * 2.1f)) * 0.5f) + 0.5f;
        paint.setAlpha(Math.round((75.0f * fSin) + 165.0f));
        canvas.drawCircle(width, height, ((0.1f * fSin) + 0.86f) * fMin, paint);
        Paint paint2 = this.e;
        paint2.setColor((16777215 & i) | (z1.d(fSin, 55.0f, 45.0f) << 24));
        canvas.drawCircle(width, height, ((fSin * 0.05f) + 0.76f) * fMin, paint2);
        if (this.i) {
            postInvalidateOnAnimation();
        }
    }
}
