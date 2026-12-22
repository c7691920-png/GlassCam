package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d00 extends View {
    public final /* synthetic */ int d = 1;
    public final Object e;
    public final Paint f;
    public final Object g;
    public Object h;
    public Object i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d00(gd0 gd0Var, MainActivity mainActivity) {
        super(mainActivity);
        this.j = gd0Var;
        Paint paint = new Paint(2);
        this.f = paint;
        this.h = new Rect();
        this.g = new RectF();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.22f);
        colorMatrix.postConcat(new ColorMatrix(new float[]{1.03f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 1.03f, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 1.03f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                w0.n();
                this.e = w0.c(ad0.m);
            } catch (Exception unused) {
                this.e = null;
            }
        }
    }

    public void a(int i, int i2) {
        RuntimeShader runtimeShader;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        jc0 jc0Var = ((gd0) this.j).l.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = jc0Var != null ? jc0Var.F : liquidGlass$GlassMode;
        if (liquidGlass$GlassMode2 == LiquidGlass$GlassMode.f) {
            if (Build.VERSION.SDK_INT >= 31) {
                setRenderEffect(null);
                return;
            }
            return;
        }
        float f = jc0Var != null ? jc0Var.c : 1.0f;
        float f2 = jc0Var != null ? (jc0Var.f / 100.0f) * 2.0f : 1.1f;
        int i3 = jc0Var != null ? jc0Var.f : 55;
        int i4 = jc0Var != null ? jc0Var.e : 55;
        if (!jc0.o() && liquidGlass$GlassMode2 == liquidGlass$GlassMode && i3 > 0 && Build.VERSION.SDK_INT >= 33 && (runtimeShader = (RuntimeShader) this.e) != null) {
            try {
                runtimeShader.setFloatUniform("uSize", i, i2);
                ((RuntimeShader) this.e).setFloatUniform("uRadius", Math.min(i, i2) * 0.5f);
                ((RuntimeShader) this.e).setFloatUniform("uRefract", LiquidGlassPreviewCard.a(getContext(), 16.5f * f * f2));
                float fMax = Math.max(1.8f, z1.B(i4, 100.0f, 11.0f, 1.8f) * Math.min(1.1f, f));
                setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createRuntimeShaderEffect((RuntimeShader) this.e, "content"), RenderEffect.createBlurEffect(fMax, fMax, Shader.TileMode.CLAMP)));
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
            float fB = liquidGlass$GlassMode2 == LiquidGlass$GlassMode.e ? z1.B(i4, 100.0f, 36.0f, 4.0f) : Math.max(6.0f, f * 11.0f);
            setRenderEffect(RenderEffect.createBlurEffect(fB, fB, Shader.TileMode.CLAMP));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        switch (this.d) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.i;
                if (bitmap != null && !bitmap.isRecycled()) {
                    ((Bitmap) this.i).recycle();
                }
                this.i = null;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Paint paint;
        Rect rect;
        Bitmap bitmap2;
        Paint paint2;
        switch (this.d) {
            case 0:
                e00 e00Var = (e00) this.j;
                jc0 jc0Var = e00Var.d;
                if (jc0Var != null && jc0Var.F != LiquidGlass$GlassMode.f && (bitmap = jc0Var.a) != null && !bitmap.isRecycled()) {
                    RectF rectF = e00Var.d.k;
                    if (rectF.width() > 1.0f && rectF.height() > 1.0f) {
                        int[] iArr = (int[]) this.e;
                        getLocationInWindow(iArr);
                        int i = iArr[0];
                        int[] iArr2 = e00Var.d.j;
                        float f = i - iArr2[0];
                        float f2 = iArr[1] - iArr2[1];
                        float width = getWidth();
                        float height = getHeight();
                        if (width > 1.0f && height > 1.0f) {
                            float width2 = bitmap.getWidth() / rectF.width();
                            float height2 = bitmap.getHeight() / rectF.height();
                            int iE = z1.e(f, width2, 0);
                            int iE2 = z1.e(f2, height2, 0);
                            int iMin = Math.min(bitmap.getWidth(), Math.round((f + width) * width2));
                            int iMin2 = Math.min(bitmap.getHeight(), Math.round((f2 + height) * height2));
                            Rect rect2 = (Rect) this.h;
                            rect2.set(iE, iE2, iMin, iMin2);
                            if (rect2.width() > 0 && rect2.height() > 0) {
                                RectF rectF2 = (RectF) this.g;
                                rectF2.set(0.0f, 0.0f, width, height);
                                boolean zO = jc0.o();
                                Paint paint3 = this.f;
                                if (zO || Build.VERSION.SDK_INT < 31) {
                                    float fMax = Math.max(0.35f, Math.min(1.0f, e00Var.d.e / 100.0f));
                                    bd0 bd0VarD = bd0.d();
                                    int iRound = Math.round(width);
                                    int iRound2 = Math.round(height);
                                    Bitmap bitmap3 = (Bitmap) this.i;
                                    long j = e00Var.d.B;
                                    paint = paint3;
                                    Bitmap bitmapE = bd0VarD.e(bitmap, (Rect) this.h, iRound, iRound2, 0.0f, 0.0f, fMax, false, bitmap3, j);
                                    if (bitmapE != null) {
                                        this.i = bitmapE;
                                        canvas.drawBitmap(bitmapE, (Rect) null, rectF2, paint);
                                    } else {
                                        rect = rect2;
                                    }
                                } else {
                                    paint = paint3;
                                    rect = rect2;
                                }
                                canvas.drawBitmap(bitmap, rect, rectF2, paint);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                jc0 jc0Var2 = (jc0) this.g;
                if (jc0Var2 != null && jc0Var2.C) {
                    if ((jc0Var2.l != null || jc0Var2.m != null) && (bitmap2 = jc0Var2.a) != null && !bitmap2.isRecycled()) {
                        int width3 = bitmap2.getWidth();
                        int height3 = bitmap2.getHeight();
                        int i2 = width3 * height3;
                        if (((int[]) this.h).length < i2) {
                            this.h = new int[i2];
                        }
                        bitmap2.getPixels((int[]) this.h, 0, width3, 0, 0, width3, height3);
                        int[] iArr3 = (int[]) this.e;
                        Arrays.fill(iArr3, 0);
                        int iMax = Math.max(2, i2 / 4096);
                        for (int i3 = 0; i3 < i2; i3 += iMax) {
                            int i4 = ((int[]) this.h)[i3];
                            int length = ((iArr3.length - 1) * ((((i4 & 255) * 29) + ((((i4 >> 8) & 255) * 150) + (((i4 >> 16) & 255) * 77))) >> 8)) / 255;
                            iArr3[length] = iArr3[length] + 1;
                        }
                        int i5 = 1;
                        for (int i6 : iArr3) {
                            if (i6 > i5) {
                                i5 = i6;
                            }
                        }
                        float width4 = getWidth();
                        float height4 = getHeight();
                        float fG = ad0.g(getContext(), 6.0f);
                        float f3 = 2.0f * fG;
                        float f4 = width4 - f3;
                        float f5 = height4 - f3;
                        float length2 = f4 / (iArr3.length - 1);
                        Path path = (Path) this.j;
                        path.reset();
                        float f6 = height4 - fG;
                        path.moveTo(fG, f6);
                        for (int i7 = 0; i7 < iArr3.length; i7++) {
                            path.lineTo((i7 * length2) + fG, f6 - ((iArr3[i7] / i5) * f5));
                        }
                        path.lineTo(width4 - fG, f6);
                        path.close();
                        canvas.drawPath(path, this.f);
                        canvas.drawPath(path, (Paint) this.i);
                    }
                    break;
                }
                break;
            default:
                gd0 gd0Var = (gd0) this.j;
                int width5 = gd0Var.l.getWidth();
                int width6 = getWidth();
                int height5 = getHeight();
                if (width5 > 0 && width6 > 0 && height5 > 0) {
                    float f7 = 480.0f / width5;
                    float x = gd0Var.getX();
                    float y = gd0Var.getY();
                    LiquidGlassPreviewCard liquidGlassPreviewCard = gd0Var.l;
                    float f8 = y + liquidGlassPreviewCard.f;
                    int iF = z1.f(x, f7, 478, 0);
                    int iF2 = z1.f(f8, f7, 678, 0);
                    float f9 = width6;
                    int iMax2 = Math.max(iF + 1, Math.min(480, Math.round((x + f9) * f7)));
                    float f10 = height5;
                    int iMax3 = Math.max(iF2 + 1, Math.min(680, Math.round((f8 + f10) * f7)));
                    Rect rect3 = (Rect) this.h;
                    rect3.set(iF, iF2, iMax2, iMax3);
                    RectF rectF3 = (RectF) this.g;
                    rectF3.set(0.0f, 0.0f, f9, f10);
                    jc0 jc0Var3 = liquidGlassPreviewCard.d;
                    LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
                    LiquidGlass$GlassMode liquidGlass$GlassMode2 = jc0Var3 != null ? jc0Var3.F : liquidGlass$GlassMode;
                    boolean zO2 = jc0.o();
                    Paint paint4 = this.f;
                    if (zO2 && liquidGlass$GlassMode2 != LiquidGlass$GlassMode.f) {
                        jc0 jc0Var4 = liquidGlassPreviewCard.d;
                        float f11 = jc0Var4 != null ? jc0Var4.c : 1.0f;
                        float f12 = jc0Var4 != null ? (jc0Var4.f / 100.0f) * 2.0f : 1.1f;
                        int i8 = jc0Var4 != null ? jc0Var4.f : 55;
                        int i9 = jc0Var4 != null ? jc0Var4.e : 55;
                        float fA = (liquidGlass$GlassMode2 != liquidGlass$GlassMode || i8 <= 0) ? 0.0f : LiquidGlassPreviewCard.a(getContext(), f11 * 14.0f * f12);
                        float fMin = liquidGlass$GlassMode2 == LiquidGlass$GlassMode.e ? i9 / 100.0f : Math.min(1.0f, i9 / 100.0f);
                        bd0 bd0VarD2 = bd0.d();
                        Bitmap bitmap4 = liquidGlassPreviewCard.e;
                        paint2 = paint4;
                        Bitmap bitmapE2 = bd0VarD2.e(bitmap4, (Rect) this.h, width6, height5, Math.min(width6, height5) * 0.5f, fA, fMin, liquidGlass$GlassMode2 == liquidGlass$GlassMode, (Bitmap) this.i, 1001L);
                        if (bitmapE2 != null) {
                            this.i = bitmapE2;
                            canvas.drawBitmap(bitmapE2, (Rect) null, rectF3, paint2);
                        }
                    } else {
                        paint2 = paint4;
                    }
                    canvas.drawBitmap(liquidGlassPreviewCard.e, rect3, rectF3, paint2);
                    break;
                }
                break;
        }
    }

    public d00(MainActivity mainActivity, jc0 jc0Var) {
        super(mainActivity);
        this.e = new int[48];
        this.h = new int[0];
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.j = new Path();
        this.g = jc0Var;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(1728053247);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ad0.g(mainActivity, 1.2f));
        paint2.setColor(-285212673);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d00(e00 e00Var, GalleryActivity galleryActivity) {
        super(galleryActivity);
        this.j = e00Var;
        this.f = new Paint(3);
        this.g = new RectF();
        this.h = new Rect();
        this.e = new int[2];
    }
}
