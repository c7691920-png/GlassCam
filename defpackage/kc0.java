package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;

/* JADX INFO: loaded from: classes.dex */
public final class kc0 extends View {
    public final jc0 d;
    public final Paint e;
    public final int[] f;
    public final Rect g;
    public final RectF h;
    public final Paint i;
    public Bitmap j;
    public final RuntimeShader k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public float q;
    public LiquidGlass$GlassMode r;
    public boolean s;

    public kc0(Context context, jc0 jc0Var) {
        super(context);
        Paint paint = new Paint(2);
        this.e = paint;
        this.f = new int[2];
        this.g = new Rect();
        this.h = new RectF();
        this.i = new Paint(2);
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.d = jc0Var;
        setClickable(false);
        setFocusable(false);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.22f);
        colorMatrix.postConcat(new ColorMatrix(new float[]{1.03f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 1.03f, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 1.03f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                w0.n();
                this.k = w0.c(ad0.m);
            } catch (Exception unused) {
                this.k = null;
            }
        }
    }

    public final void a(float f, int i, int i2) {
        RuntimeShader runtimeShader;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
        jc0 jc0Var = this.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = jc0Var != null ? jc0Var.F : liquidGlass$GlassMode;
        int i3 = jc0Var != null ? jc0Var.d : 50;
        int i4 = jc0Var != null ? jc0Var.e : 55;
        int i5 = jc0Var != null ? jc0Var.f : 55;
        boolean zO = jc0.o();
        if (i == this.l && i2 == this.m && Math.abs(f - this.q) < 0.25f && liquidGlass$GlassMode2 == this.r && i3 == this.n && i4 == this.o && i5 == this.p && zO == this.s) {
            return;
        }
        this.l = i;
        this.m = i2;
        this.q = f;
        this.r = liquidGlass$GlassMode2;
        this.n = i3;
        this.o = i4;
        this.p = i5;
        this.s = zO;
        if (liquidGlass$GlassMode2 == LiquidGlass$GlassMode.f) {
            if (Build.VERSION.SDK_INT >= 31) {
                setRenderEffect(null);
                return;
            }
            return;
        }
        float f2 = jc0Var != null ? jc0Var.c : 1.0f;
        float f3 = jc0Var != null ? (jc0Var.f / 100.0f) * 2.0f : 1.1f;
        if (!jc0.o() && liquidGlass$GlassMode2 == liquidGlass$GlassMode && i3 >= 20 && i5 > 0 && Build.VERSION.SDK_INT >= 33 && (runtimeShader = this.k) != null) {
            try {
                runtimeShader.setFloatUniform("uSize", i, i2);
                this.k.setFloatUniform("uRadius", f);
                this.k.setFloatUniform("uRefract", ad0.g(getContext(), 15.5f * f2 * f3));
                float fMax = Math.max(1.6f, z1.B(i4, 100.0f, 11.5f, 1.6f) * Math.min(1.1f, f2));
                setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createRuntimeShaderEffect(this.k, "content"), RenderEffect.createBlurEffect(fMax, fMax, Shader.TileMode.CLAMP)));
                return;
            } catch (Throwable unused) {
                jc0.J = true;
                nd0.a();
            }
        }
        if (jc0.o()) {
            if (Build.VERSION.SDK_INT >= 31) {
                setRenderEffect(null);
            }
        } else if (Build.VERSION.SDK_INT >= 31) {
            float fB = liquidGlass$GlassMode2 == LiquidGlass$GlassMode.e ? z1.B(i4, 100.0f, 40.0f, 4.0f) : Math.max(8.0f, f2 * 15.0f);
            setRenderEffect(RenderEffect.createBlurEffect(fB, fB, Shader.TileMode.CLAMP));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.j;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.j.recycle();
        }
        this.j = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        jc0 jc0Var = this.d;
        boolean z = jc0Var != null && jc0Var.E;
        if (jc0Var != null) {
            LiquidGlass$GlassMode liquidGlass$GlassMode = jc0Var.F;
            LiquidGlass$GlassMode liquidGlass$GlassMode2 = LiquidGlass$GlassMode.f;
            if (liquidGlass$GlassMode != liquidGlass$GlassMode2 && jc0Var.C && (jc0Var.l != null || jc0Var.m != null)) {
                RectF rectF = jc0Var.k;
                if (rectF.width() > 1.0f && rectF.height() > 1.0f) {
                    canvas.drawColor(z ? -526085 : -16777216);
                    int width = getWidth();
                    int height = getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    int[] iArr = this.f;
                    getLocationInWindow(iArr);
                    int i = iArr[0];
                    int[] iArr2 = jc0Var.j;
                    float f = i - iArr2[0];
                    float f2 = iArr[1] - iArr2[1];
                    float fMax = Math.max(f, rectF.left);
                    float fMax2 = Math.max(f2, rectF.top);
                    float fMin = Math.min(width + f, rectF.right);
                    float fMin2 = Math.min(height + f2, rectF.bottom);
                    if (fMin <= fMax || fMin2 <= fMax2 || (bitmap = jc0Var.a) == null || bitmap.isRecycled()) {
                        return;
                    }
                    float fWidth = rectF.width();
                    float fHeight = rectF.height();
                    int iF = z1.f((fMax - rectF.left) / fWidth, bitmap.getWidth(), bitmap.getWidth() - 1, 0);
                    int iF2 = z1.f((fMax2 - rectF.top) / fHeight, bitmap.getHeight(), bitmap.getHeight() - 1, 0);
                    int iF3 = z1.f((fMin - rectF.left) / fWidth, bitmap.getWidth(), bitmap.getWidth(), iF + 1);
                    int iF4 = z1.f((fMin2 - rectF.top) / fHeight, bitmap.getHeight(), bitmap.getHeight(), iF2 + 1);
                    Rect rect = this.g;
                    rect.set(iF, iF2, iF3, iF4);
                    RectF rectF2 = this.h;
                    rectF2.set(fMax - f, fMax2 - f2, fMin - f, fMin2 - f2);
                    LiquidGlass$GlassMode liquidGlass$GlassMode3 = jc0Var.F;
                    if (jc0.o() && liquidGlass$GlassMode3 != liquidGlass$GlassMode2) {
                        float f3 = jc0Var.c;
                        int i2 = jc0Var.f;
                        float f4 = (i2 / 100.0f) * 2.0f;
                        LiquidGlass$GlassMode liquidGlass$GlassMode4 = LiquidGlass$GlassMode.d;
                        Bitmap bitmapE = bd0.d().e(bitmap, this.g, width, height, Math.max(0.0f, this.q), (liquidGlass$GlassMode3 != liquidGlass$GlassMode4 || i2 <= 0) ? 0.0f : ad0.g(getContext(), f3 * 14.0f * f4), Math.max(0.0f, Math.min(1.0f, jc0Var.e / 100.0f)), liquidGlass$GlassMode3 == liquidGlass$GlassMode4, this.j, jc0Var.B);
                        if (bitmapE != null) {
                            this.j = bitmapE;
                            canvas.drawBitmap(bitmapE, (Rect) null, rectF2, this.i);
                            return;
                        }
                    }
                    canvas.drawBitmap(bitmap, rect, rectF2, this.e);
                    return;
                }
            }
        }
        canvas.drawColor(z ? -855049 : 1427248672);
    }
}
