package com.ellioxf.smoothcam;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.ad0;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.mc0;
import defpackage.x1;
import defpackage.z1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class LiquidGlass$LiquidGlassPanel extends FrameLayout {
    public static final /* synthetic */ int F = 0;
    public int A;
    public int B;
    public int C;
    public LiquidGlass$GlassMode D;
    public boolean E;
    public final jc0 d;
    public final kc0 e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public SweepGradient k;
    public final Matrix l;
    public float m;
    public float n;
    public final RectF o;
    public float p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public float v;
    public float w;
    public boolean x;
    public float y;
    public int z;

    public LiquidGlass$LiquidGlassPanel(Context context, jc0 jc0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        this.h = paint3;
        Paint paint4 = new Paint(1);
        this.i = paint4;
        Paint paint5 = new Paint(1);
        this.j = paint5;
        this.l = new Matrix();
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = new RectF();
        this.q = true;
        this.r = 773068834;
        this.s = -1206643172;
        this.t = 1224736767;
        this.u = false;
        this.v = 0.0f;
        this.w = 0.0f;
        this.x = true;
        this.y = 1.0f;
        new Paint(1);
        new Path();
        new Matrix();
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.C = 0;
        this.D = null;
        this.E = false;
        ad0.h(context);
        this.d = jc0Var;
        this.p = ad0.g(context, 24.0f);
        setWillNotDraw(false);
        setClipToOutline(true);
        setOutlineProvider(new mc0(this, 0));
        kc0 kc0Var = new kc0(context, jc0Var);
        this.e = kc0Var;
        addView(kc0Var, new FrameLayout.LayoutParams(0, 0));
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        Paint.Style style2 = Paint.Style.STROKE;
        paint5.setStyle(style2);
        paint5.setStrokeWidth(ad0.g(context, 1.35f));
        paint3.setStyle(style2);
        paint3.setStrokeWidth(ad0.g(context, 1.05f));
        paint4.setStyle(style2);
        paint4.setStrokeWidth(ad0.g(context, 0.7f));
        if (jc0Var != null) {
            ArrayList arrayList = jc0Var.i;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
        }
        a();
    }

    public final void a() {
        b();
        f(getWidth(), getHeight());
        invalidate();
    }

    public final void b() {
        int iD;
        jc0 jc0Var = this.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode = jc0Var != null ? jc0Var.F : LiquidGlass$GlassMode.d;
        int i = jc0Var != null ? jc0Var.g : 50;
        boolean z = jc0Var != null && jc0Var.E;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = LiquidGlass$GlassMode.f;
        kc0 kc0Var = this.e;
        Paint paint = this.f;
        if (liquidGlass$GlassMode == liquidGlass$GlassMode2) {
            paint.setColor(this.s);
            kc0Var.setVisibility(4);
            return;
        }
        int iAlpha = Color.alpha(this.r);
        if (liquidGlass$GlassMode == LiquidGlass$GlassMode.e) {
            iAlpha = Math.min(z ? 228 : 160, iAlpha + 24);
        }
        if (i <= 50) {
            float f = z ? 0.72f : 0.22f;
            iD = Math.round(iAlpha * z1.B(i, 50.0f, 1.0f - f, f));
        } else {
            iD = z1.d(Math.max(iAlpha, z ? 236 : 215) - iAlpha, (i - 50.0f) / 50.0f, iAlpha);
        }
        paint.setColor(Color.argb(Math.max(8, Math.min(242, iD)), Color.red(this.r), Color.green(this.r), Color.blue(this.r)));
        kc0Var.setVisibility(0);
    }

    public final float c(float f, float f2) {
        return this.q ? Math.min(f, f2) * 0.5f : this.p;
    }

    public void d() {
        kc0 kc0Var = this.e;
        if (kc0Var.getVisibility() == 0) {
            kc0Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int iSaveLayerAlpha;
        boolean z = this.x && this.y > 0.005f;
        int childCount = getChildCount();
        kc0 kc0Var = this.e;
        boolean z2 = childCount > 0 && kc0Var.getVisibility() == 0;
        RectF rectF = this.o;
        if (z) {
            float width = getWidth();
            float height = getHeight();
            float fC = c(width, height);
            float f2 = this.y;
            if (f2 >= 0.995f || !z2) {
                f = height;
                iSaveLayerAlpha = -1;
            } else {
                f = height;
                iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, width, f, Math.round(f2 * 255.0f));
            }
            if (z2) {
                drawChild(canvas, kc0Var, getDrawingTime());
            }
            rectF.set(0.0f, 0.0f, width, f);
            Paint paint = this.f;
            Paint paint2 = this.g;
            if (iSaveLayerAlpha >= 0 || this.y >= 0.995f) {
                canvas.drawRoundRect(rectF, fC, fC, paint);
                if (paint2.getShader() != null) {
                    canvas.drawRoundRect(rectF, fC, fC, paint2);
                }
            } else {
                int alpha = paint.getAlpha();
                paint.setAlpha(Math.round(alpha * this.y));
                canvas.drawRoundRect(rectF, fC, fC, paint);
                paint.setAlpha(alpha);
                if (paint2.getShader() != null) {
                    int alpha2 = paint2.getAlpha();
                    paint2.setAlpha(Math.round(alpha2 * this.y));
                    canvas.drawRoundRect(rectF, fC, fC, paint2);
                    paint2.setAlpha(alpha2);
                }
            }
            if (iSaveLayerAlpha >= 0) {
                canvas.restoreToCount(iSaveLayerAlpha);
            }
        } else {
            rectF = rectF;
        }
        for (int i = 1; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                drawChild(canvas, childAt, getDrawingTime());
            }
        }
        if (z) {
            float width2 = getWidth();
            float height2 = getHeight();
            float fC2 = c(width2, height2);
            Paint paint3 = this.h;
            float strokeWidth = paint3.getStrokeWidth() * 0.5f;
            rectF.set(strokeWidth, strokeWidth, width2 - strokeWidth, height2 - strokeWidth);
            if (this.y < 0.995f) {
                int alpha3 = paint3.getAlpha();
                paint3.setAlpha(Math.round(alpha3 * this.y));
                float f3 = fC2 - strokeWidth;
                canvas.drawRoundRect(rectF, Math.max(0.0f, f3), Math.max(0.0f, f3), paint3);
                paint3.setAlpha(alpha3);
            } else {
                float f4 = fC2 - strokeWidth;
                canvas.drawRoundRect(rectF, Math.max(0.0f, f4), Math.max(0.0f, f4), paint3);
            }
            Paint paint4 = this.i;
            if (paint4.getAlpha() > 2 && this.y > 0.35f) {
                float strokeWidth2 = (paint4.getStrokeWidth() * 0.5f) + paint3.getStrokeWidth();
                rectF.set(strokeWidth2, strokeWidth2, width2 - strokeWidth2, height2 - strokeWidth2);
                int alpha4 = paint4.getAlpha();
                paint4.setAlpha(Math.round(alpha4 * this.y));
                float f5 = fC2 - strokeWidth2;
                canvas.drawRoundRect(rectF, Math.max(0.0f, f5), Math.max(0.0f, f5), paint4);
                paint4.setAlpha(alpha4);
            }
            if (this.n <= 0.015f || width2 <= 4.0f || height2 <= 4.0f) {
                return;
            }
            if (this.k == null) {
                this.k = new SweepGradient(0.0f, 0.0f, new int[]{0, -855684988, -855650234, -868566273, -859543297, 0, 0, -855684988, -855650234, -868566273, -859543297, 0}, new float[]{0.0f, 0.06f, 0.14f, 0.22f, 0.28f, 0.34f, 0.5f, 0.56f, 0.64f, 0.72f, 0.78f, 0.84f});
            }
            Matrix matrix = this.l;
            matrix.setRotate(this.m * 360.0f);
            matrix.postTranslate(width2 * 0.5f, height2 * 0.5f);
            this.k.setLocalMatrix(matrix);
            Paint paint5 = this.j;
            paint5.setShader(this.k);
            paint5.setAlpha(Math.max(0, Math.min(255, Math.round(this.n * this.y * 115.0f))));
            float strokeWidth3 = paint5.getStrokeWidth() * 0.5f;
            rectF.set(strokeWidth3, strokeWidth3, width2 - strokeWidth3, height2 - strokeWidth3);
            float f6 = fC2 - strokeWidth3;
            canvas.drawRoundRect(rectF, Math.max(0.0f, f6), Math.max(0.0f, f6), paint5);
        }
    }

    public final void e() {
        a();
        int width = getWidth();
        int height = getHeight();
        float fC = c(getWidth(), getHeight());
        kc0 kc0Var = this.e;
        kc0Var.a(fC, width, height);
        kc0Var.invalidate();
        invalidate();
    }

    public final void f(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
        jc0 jc0Var = this.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = jc0Var != null ? jc0Var.F : liquidGlass$GlassMode;
        boolean z = jc0Var != null && jc0Var.E;
        int i3 = jc0Var != null ? jc0Var.h : 16;
        if (i == this.z && i2 == this.A && liquidGlass$GlassMode2 == this.D && z == this.E && i3 == this.B && this.t == this.C) {
            return;
        }
        this.z = i;
        this.A = i2;
        this.D = liquidGlass$GlassMode2;
        this.E = z;
        this.B = i3;
        this.C = this.t;
        float fMax = (Math.max(0.0f, Math.min(1.0f, i3 / 100.0f)) * 0.75f) + 0.25f;
        Paint paint = this.h;
        paint.setShader(null);
        Paint paint2 = this.i;
        paint2.setShader(null);
        int i4 = this.t;
        int i5 = i4 & 16777215;
        int iAlpha = Color.alpha(i4);
        boolean z2 = (Color.red(this.t) == Color.green(this.t) && Color.green(this.t) == Color.blue(this.t)) ? false : true;
        Paint paint3 = this.g;
        if (liquidGlass$GlassMode2 != liquidGlass$GlassMode && liquidGlass$GlassMode2 != LiquidGlass$GlassMode.e) {
            paint3.setShader(null);
            paint3.setColor(0);
            paint.setStrokeWidth(ad0.g(getContext(), 0.85f));
            paint.setColor(z ? 503316480 : 654311423);
            paint2.setColor(0);
            return;
        }
        int iRound = Math.round((z ? 16.0f : 14.0f) * fMax);
        if (iRound <= 2 || iAlpha <= 4) {
            paint3.setShader(null);
            paint3.setColor(0);
        } else {
            paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2 * 0.3f, new int[]{(iRound << 24) | 16777215, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            paint3.setColor(-1);
        }
        paint.setStrokeWidth(ad0.g(getContext(), 1.05f));
        if (iAlpha <= 4) {
            paint.setColor(0);
            paint2.setColor(0);
            return;
        }
        if (z && !z2) {
            paint.setColor(704643072);
            paint2.setColor(553648127);
            return;
        }
        if (z2) {
            paint.setColor((Math.min(140, Math.max(58, Math.round(iAlpha * 0.66f))) << 24) | i5);
            paint2.setColor(452984831);
            return;
        }
        int iMin = Math.min(82, Math.max(34, Math.round(iAlpha * 0.48f)));
        int iMin2 = Math.min(118, Math.round(24.0f * fMax) + iMin);
        int iMin3 = Math.min(94, Math.round(fMax * 8.0f) + iMin);
        int i6 = (iMin << 24) | 15396863;
        paint.setShader(new LinearGradient(0.0f, 0.0f, i * 0.35f, i2, new int[]{16054527 | (iMin2 << 24), i6, 15396863 | (iMin3 << 24)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        paint.setColor(i6);
        paint2.setColor(419430399);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jc0 jc0Var = this.d;
        if (jc0Var != null) {
            ArrayList arrayList = jc0Var.i;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            a();
            this.e.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        animate().cancel();
        jc0 jc0Var = this.d;
        if (jc0Var != null) {
            jc0Var.i.remove(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        kc0 kc0Var = this.e;
        if (kc0Var.getLeft() == 0 && kc0Var.getTop() == 0 && kc0Var.getRight() == i5 && kc0Var.getBottom() == i6) {
            return;
        }
        kc0Var.layout(0, 0, i5, i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.e.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        invalidateOutline();
        f(i, i2);
        if (isInLayout()) {
            post(new x1(15, this));
        } else {
            this.e.a(c(i, i2), i, i2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.u && isClickable()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.v = motionEvent.getRawX();
                this.w = motionEvent.getRawY();
                animate().cancel();
                animate().scaleX(1.05f).scaleY(1.05f).translationZ(ad0.g(getContext(), 6.0f)).setDuration(ad0.a(105L)).setInterpolator(ad0.j).start();
            } else if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - this.v;
                float rawY = motionEvent.getRawY() - this.w;
                float fG = ad0.g(getContext(), 68.0f);
                float fTanh = (float) Math.tanh(rawX / fG);
                float fTanh2 = (float) Math.tanh(rawY / fG);
                float fG2 = ad0.g(getContext(), 6.5f);
                setTranslationX(fTanh * fG2);
                setTranslationY(fG2 * fTanh2);
                float fAbs = Math.abs(fTanh);
                float fAbs2 = Math.abs(fTanh2);
                setScaleX(((fAbs * 0.1f) + 1.05f) - (fAbs2 * 0.04f));
                setScaleY(((fAbs2 * 0.1f) + 1.05f) - (fAbs * 0.04f));
            } else if (actionMasked == 1 || actionMasked == 3) {
                animate().cancel();
                animate().translationX(0.0f).translationY(0.0f).translationZ(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(350L)).setInterpolator(ad0.h).start();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCornerRadiusDp(float f) {
        this.q = false;
        this.p = ad0.g(getContext(), f);
        invalidateOutline();
        this.e.a(c(getWidth(), getHeight()), getWidth(), getHeight());
        invalidate();
    }

    public void setGlassBackgroundAlpha(float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (Math.abs(fMax - this.y) > 0.002f) {
            this.y = fMax;
            invalidate();
        }
    }

    public void setMovingGlint(float f, float f2) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f2));
        if (Math.abs(fMax - this.n) >= 0.004f || fMax > 0.005f) {
            this.m = f;
            this.n = fMax;
            invalidate();
        }
    }

    public void setPill(boolean z) {
        this.q = z;
        invalidateOutline();
        this.e.a(c(getWidth(), getHeight()), getWidth(), getHeight());
        invalidate();
    }

    public void setRimHighlightColor(int i) {
        if (this.t == i) {
            return;
        }
        this.t = i;
        f(getWidth(), getHeight());
        invalidate();
    }

    public void setShowGlassBackground(boolean z) {
        this.x = z;
        a();
        invalidate();
    }

    public void setTintColor(int i) {
        if (this.r == i) {
            return;
        }
        this.r = i;
        this.s = Color.argb(Math.min(235, Math.max(175, Color.alpha(i) + 120)), Color.red(i), Color.green(i), Color.blue(i));
        b();
        invalidate();
    }
}
