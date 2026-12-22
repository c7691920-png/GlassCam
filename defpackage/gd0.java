package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class gd0 extends FrameLayout {
    public final boolean d;
    public final d00 e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public final /* synthetic */ LiquidGlassPreviewCard l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd0(LiquidGlassPreviewCard liquidGlassPreviewCard, MainActivity mainActivity, boolean z) {
        super(mainActivity);
        this.l = liquidGlassPreviewCard;
        this.f = new Paint(1);
        this.g = new Paint(1);
        Paint paint = new Paint(1);
        this.h = paint;
        Paint paint2 = new Paint(1);
        this.i = paint2;
        Paint paint3 = new Paint(1);
        this.j = paint3;
        this.k = new RectF();
        this.d = z;
        setWillNotDraw(false);
        setClipToOutline(true);
        setOutlineProvider(new fd0(0));
        d00 d00Var = new d00(this, mainActivity);
        this.e = d00Var;
        addView(d00Var, new FrameLayout.LayoutParams(-1, -1));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(LiquidGlassPreviewCard.a(mainActivity, 2.0f));
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(ad0.m(600));
        paint3.setTextSize(LiquidGlassPreviewCard.a(mainActivity, 11.5f));
    }

    public final void a() {
        int width = getWidth();
        int height = getHeight();
        d00 d00Var = this.e;
        d00Var.a(width, height);
        d00Var.invalidate();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fMin = Math.min(width, height) * 0.5f;
        LiquidGlassPreviewCard liquidGlassPreviewCard = this.l;
        jc0 jc0Var = liquidGlassPreviewCard.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode = jc0Var != null ? jc0Var.F : LiquidGlass$GlassMode.d;
        int i2 = jc0Var != null ? jc0Var.g : 50;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = LiquidGlass$GlassMode.f;
        d00 d00Var = this.e;
        if (liquidGlass$GlassMode != liquidGlass$GlassMode2) {
            d00Var.setVisibility(0);
            drawChild(canvas, d00Var, getDrawingTime());
        } else {
            d00Var.setVisibility(8);
        }
        float f4 = i2 / 100.0f;
        int iD = liquidGlass$GlassMode == liquidGlass$GlassMode2 ? z1.d(f4, 65.0f, 170.0f) : z1.d(f4, 148.0f, 20.0f);
        int iD2 = z1.d(f4, 18.0f, (1.0f - f4) * 230.0f);
        Paint paint = this.f;
        paint.setColor(Color.argb(iD, iD2, iD2, Math.min(255, iD2 + 10)));
        RectF rectF = this.k;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, fMin, fMin, paint);
        int i3 = (f4 >= 0.34f || liquidGlass$GlassMode == liquidGlass$GlassMode2) ? -167772161 : -434891236;
        if (this.d) {
            Paint paint2 = this.i;
            paint2.setColor(i3);
            float f5 = width * 0.5f;
            float f6 = height * 0.5f;
            float fA = LiquidGlassPreviewCard.a(getContext(), 7.5f);
            canvas.drawLine(f5 - fA, f6 - LiquidGlassPreviewCard.a(getContext(), 4.5f), f5 + fA, f6 - LiquidGlassPreviewCard.a(getContext(), 4.5f), paint2);
            float f7 = 0.72f * fA;
            canvas.drawLine(f5 - f7, f6, f5 + f7, f6, paint2);
            float f8 = fA * 0.42f;
            canvas.drawLine(f5 - f8, LiquidGlassPreviewCard.a(getContext(), 4.5f) + f6, f5 + f8, LiquidGlassPreviewCard.a(getContext(), 4.5f) + f6, paint2);
            f = 0.5f;
            i = 16777215;
        } else {
            float fA2 = LiquidGlassPreviewCard.a(getContext(), 4.0f);
            rectF.set(0.33f * width, fA2, 0.67f * width, height - fA2);
            paint.setColor(f4 < 0.34f ? 520093696 : 906760222);
            float f9 = (height - (fA2 * 2.0f)) * 0.5f;
            canvas.drawRoundRect(rectF, f9, f9, paint);
            Paint paint3 = this.j;
            Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
            float fZ = z1.z(fontMetrics.ascent, fontMetrics.descent, 0.5f, height * 0.5f);
            i = 16777215;
            int i4 = (i3 & 16777215) | (-1476395008);
            paint3.setColor(i4);
            canvas.drawText("VIDEO", 0.18f * width, fZ, paint3);
            paint3.setColor((f4 >= 0.34f || liquidGlass$GlassMode == liquidGlass$GlassMode2) ? liquidGlassPreviewCard.i : -15460836);
            f = 0.5f;
            canvas.drawText("PHOTO", width * 0.5f, fZ, paint3);
            paint3.setColor(i4);
            canvas.drawText("PRO", 0.82f * width, fZ, paint3);
        }
        if (liquidGlass$GlassMode != liquidGlass$GlassMode2) {
            Paint paint4 = this.g;
            paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height * 0.28f, new int[]{251658239, i}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            f2 = 0.0f;
            rectF.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(rectF, fMin, fMin, paint4);
        } else {
            f2 = 0.0f;
        }
        Paint paint5 = this.h;
        paint5.setStrokeWidth(LiquidGlassPreviewCard.a(getContext(), 1.05f));
        if (liquidGlass$GlassMode == liquidGlass$GlassMode2) {
            paint5.setShader(null);
            paint5.setColor(788529151);
            f3 = f;
        } else {
            f3 = 0.5f;
            paint5.setShader(new LinearGradient(0.0f, 0.0f, 0.35f * width, height, new int[]{1560281087, 1056964607, 1258291199}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            paint5.setColor(1191182335);
        }
        float strokeWidth = paint5.getStrokeWidth() * f3;
        rectF.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
        float f10 = fMin - strokeWidth;
        canvas.drawRoundRect(rectF, Math.max(f2, f10), Math.max(f2, f10), paint5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new x1(18, this));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.g.setShader(null);
        this.e.a(i, i2);
    }
}
