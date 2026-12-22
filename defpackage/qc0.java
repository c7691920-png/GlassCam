package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlass$LiquidModeSwitcher;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class qc0 extends View {
    public final Paint d;
    public final Paint e;
    public final Path f;
    public final RectF g;
    public LinearGradient h;
    public LinearGradient i;
    public float j;
    public float k;
    public final /* synthetic */ LiquidGlass$LiquidModeSwitcher l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher, MainActivity mainActivity) {
        super(mainActivity);
        this.l = liquidGlass$LiquidModeSwitcher;
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        this.f = new Path();
        this.g = new RectF();
        this.j = -1.0f;
        this.k = -1.0f;
        paint.setTextSize(ad0.g(mainActivity, 12.2f));
        paint.setLetterSpacing(0.04f);
        paint.setTypeface(ad0.m(700));
        paint.setTextAlign(Paint.Align.CENTER);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public final void a() {
        float fG = ad0.g(getContext(), 22.0f);
        float fG2 = ad0.g(getContext(), 32.0f);
        float f = 0.0f;
        for (int i = 0; i < 9; i++) {
            LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = this.l;
            liquidGlass$LiquidModeSwitcher.m[i] = this.d.measureText(liquidGlass$LiquidModeSwitcher.d[i]);
            liquidGlass$LiquidModeSwitcher.n[i] = Math.max(ad0.g(getContext(), 68.0f), liquidGlass$LiquidModeSwitcher.m[i] + fG2);
            if (i == 0) {
                liquidGlass$LiquidModeSwitcher.o[0] = 0.0f;
            } else {
                float[] fArr = liquidGlass$LiquidModeSwitcher.m;
                f += (fArr[i] * 0.5f) + (fArr[i - 1] * 0.5f) + fG;
                liquidGlass$LiquidModeSwitcher.o[i] = f;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = width;
        float f2 = f * 0.5f;
        float f3 = height;
        float f4 = f3 * 0.5f;
        LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = this.l;
        float fD = liquidGlass$LiquidModeSwitcher.d(liquidGlass$LiquidModeSwitcher.q);
        float fC = liquidGlass$LiquidModeSwitcher.c(liquidGlass$LiquidModeSwitcher.q);
        float fMin = Math.min(1.0f, Math.abs(liquidGlass$LiquidModeSwitcher.G));
        float f5 = liquidGlass$LiquidModeSwitcher.E;
        float f6 = (0.1f * fMin) + (0.14f * f5) + 1.0f;
        float f7 = ((f5 * 0.24f) + 1.0f) - (fMin * 0.06f);
        float fB = liquidGlass$LiquidModeSwitcher.b(width);
        float f8 = fB * 0.5f;
        float fMax = Math.max(0.0f, f2 - f8);
        float fMin2 = Math.min(f, f8 + f2);
        float fMin3 = Math.min(ad0.g(getContext(), 34.0f), fB * 0.2f);
        int iSaveLayer = canvas.saveLayer(fMax, 0.0f, fMin2, f3, null);
        canvas.save();
        canvas.clipRect(fMax, 0.0f, fMin2, f3);
        Paint paint = this.d;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float fZ = z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, f4);
        paint.setColor(-385875969);
        paint.setShadowLayer(ad0.g(getContext(), 2.5f), 0.0f, ad0.g(getContext(), 0.8f), 2046820352);
        for (int i = 0; i < 9; i++) {
            float f9 = (liquidGlass$LiquidModeSwitcher.o[i] - fD) + f2;
            float f10 = liquidGlass$LiquidModeSwitcher.m[i];
            if ((f10 * 0.5f) + f9 >= fMax && f9 - (f10 * 0.5f) <= fMin2) {
                canvas.drawText(liquidGlass$LiquidModeSwitcher.d[i], f9, fZ, paint);
            }
        }
        float f11 = fC * 0.5f * f6;
        float f12 = liquidGlass$LiquidModeSwitcher.g * 0.5f * f7;
        RectF rectF = this.g;
        rectF.set(f2 - f11, f4 - f12, f11 + f2, f4 + f12);
        Path path = this.f;
        path.reset();
        path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        float f13 = (liquidGlass$LiquidModeSwitcher.E * 0.04f) + 1.04f;
        canvas.scale(f13, f13, f2, f4);
        paint.setColor(liquidGlass$LiquidModeSwitcher.v);
        paint.setShadowLayer(ad0.g(getContext(), 3.0f), 0.0f, ad0.g(getContext(), 0.5f), 1426063360);
        for (int i2 = 0; i2 < 9; i2++) {
            float f14 = (liquidGlass$LiquidModeSwitcher.o[i2] - fD) + f2;
            if (liquidGlass$LiquidModeSwitcher.m[i2] + f14 >= rectF.left - ad0.g(getContext(), 16.0f)) {
                if (f14 - liquidGlass$LiquidModeSwitcher.m[i2] <= ad0.g(getContext(), 16.0f) + rectF.right) {
                    canvas.drawText(liquidGlass$LiquidModeSwitcher.d[i2], f14, fZ, paint);
                }
            }
        }
        canvas.restore();
        if (fMin3 > 2.0f) {
            if (this.h == null || Math.abs(this.j - fMax) > 0.5f || Math.abs(this.k - fMin2) > 0.5f) {
                this.j = fMax;
                this.k = fMin2;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.h = new LinearGradient(fMax, 0.0f, fMax + fMin3, 0.0f, 0, -16777216, tileMode);
                this.i = new LinearGradient(fMin2 - fMin3, 0.0f, fMin2, 0.0f, -16777216, 0, tileMode);
            }
            Paint paint2 = this.e;
            paint2.setShader(this.h);
            canvas.drawRect(fMax, 0.0f, fMax + fMin3, f3, paint2);
            paint2.setShader(this.i);
            canvas.drawRect(fMin2 - fMin3, 0.0f, fMin2, f3, paint2);
        }
        canvas.restoreToCount(iSaveLayer);
    }
}
