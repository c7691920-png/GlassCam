package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class a00 extends FrameLayout {
    public float A;
    public float B;
    public boolean C;
    public int D;
    public int E;
    public final String[] d;
    public final int[] e;
    public final int f;
    public final boolean g;
    public final jc0 h;
    public final LiquidGlass$LiquidGlassPanel i;
    public final LiquidGlass$LiquidGlassPanel j;
    public final zz k;
    public final RuntimeShader l;
    public int m;
    public float n;
    public float o;
    public long p;
    public final ed0 q;
    public float r;
    public float s;
    public int t;
    public boolean u;
    public ValueAnimator v;
    public ValueAnimator w;
    public gz x;
    public final float y;
    public float z;

    public a00(GalleryActivity galleryActivity, jc0 jc0Var, String[] strArr, int[] iArr, boolean z) {
        super(galleryActivity);
        this.m = 0;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0L;
        this.q = new ed0();
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = -16087809;
        this.u = false;
        this.C = false;
        this.D = 0;
        this.E = -1;
        this.h = jc0Var;
        this.d = strArr;
        this.e = iArr;
        this.f = strArr.length;
        this.g = z;
        this.y = ViewConfiguration.get(galleryActivity).getScaledTouchSlop();
        setClipChildren(false);
        setClipToPadding(false);
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                w0.n();
                this.l = w0.b();
            } catch (Exception unused) {
                this.l = null;
            }
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.i = liquidGlass$LiquidGlassPanel;
        liquidGlass$LiquidGlassPanel.setPill(true);
        liquidGlass$LiquidGlassPanel.setTintColor(739777572);
        liquidGlass$LiquidGlassPanel.setRimHighlightColor(-2097152001);
        addView(liquidGlass$LiquidGlassPanel, new FrameLayout.LayoutParams(-1, -1));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.j = liquidGlass$LiquidGlassPanel2;
        liquidGlass$LiquidGlassPanel2.setPill(true);
        liquidGlass$LiquidGlassPanel2.setTintColor(922746879);
        liquidGlass$LiquidGlassPanel2.setRimHighlightColor(-251658241);
        addView(liquidGlass$LiquidGlassPanel2, new FrameLayout.LayoutParams(0, -1, 8388627));
        zz zzVar = new zz(this, galleryActivity);
        this.k = zzVar;
        zzVar.setElevation(galleryActivity.getResources().getDisplayMetrics().density * 14.0f);
        addView(zzVar, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a() {
        RuntimeShader runtimeShader;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        float f2 = 4.0f * f;
        float f3 = 2.0f * f2;
        int i = this.f;
        float f4 = (width - f3) / i;
        int iRound = Math.round(f4);
        float f5 = height;
        int iRound2 = Math.round(f5 - f3);
        boolean z = true;
        float fMax = (Math.max(-0.04f, Math.min((i - 1) + 0.04f, this.n)) * f4) + f2;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
        liquidGlass$LiquidGlassPanel.setTranslationX(fMax);
        liquidGlass$LiquidGlassPanel.invalidateOutline();
        float fAbs = (Math.abs(this.s) * 0.08f) + (this.r * 0.22f) + 1.0f;
        ed0 ed0Var = this.q;
        float fA = ed0Var.a() * fAbs;
        float fB = ed0Var.b() * (((this.r * 0.32f) + 1.0f) - (Math.abs(this.s) * 0.03f));
        liquidGlass$LiquidGlassPanel.setScaleX(fA);
        liquidGlass$LiquidGlassPanel.setScaleY(fB);
        float f6 = ed0Var.g;
        float f7 = ed0Var.h;
        if (f7 < 0.015f) {
            f7 = 0.0f;
        }
        liquidGlass$LiquidGlassPanel.setMovingGlint(f6, Math.max(f7, this.r * 0.45f));
        liquidGlass$LiquidGlassPanel.setElevation(((this.r * 7.0f) + 1.0f) * f);
        zz zzVar = this.k;
        zzVar.setElevation(f * 14.0f);
        jc0 jc0Var = this.h;
        boolean z2 = jc0Var == null || jc0Var.F == LiquidGlass$GlassMode.d;
        if (!this.C && this.r <= 0.08f) {
            z = false;
        }
        float fMax2 = z ? Math.max(0.25f, this.r) : 0.0f;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 && (runtimeShader = this.l) != null && z2 && z && fMax2 > 0.01f) {
            float f8 = iRound * 0.5f;
            try {
                runtimeShader.setFloatUniform("uCenter", fMax + f8, f5 * 0.5f);
                float f9 = iRound2 * 0.5f;
                this.l.setFloatUniform("uHalfSize", f8 * fA, fB * f9);
                this.l.setFloatUniform("uRadius", f9);
                this.l.setFloatUniform("uLift", fMax2);
                zzVar.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.l, "content"));
            } catch (Throwable unused) {
                zzVar.setRenderEffect(null);
            }
        } else if (i2 >= 31) {
            zzVar.setRenderEffect(null);
        }
        zzVar.invalidate();
    }

    public final void b() {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = getResources().getDisplayMetrics().density * 4.0f * 2.0f;
        float f2 = (width - f) / this.f;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
        ViewGroup.LayoutParams layoutParams = liquidGlass$LiquidGlassPanel.getLayoutParams();
        int iRound = Math.round(f2);
        int iRound2 = Math.round(height - f);
        if (layoutParams.width != iRound || layoutParams.height != iRound2) {
            layoutParams.width = iRound;
            layoutParams.height = iRound2;
            liquidGlass$LiquidGlassPanel.setLayoutParams(layoutParams);
        }
        a();
    }

    public final boolean c(int i) {
        ValueAnimator valueAnimator = this.v;
        return valueAnimator != null && valueAnimator.isRunning() && this.E == i;
    }

    public final void d(int i, boolean z) {
        gz gzVar;
        int i2 = 1;
        int iMax = Math.max(0, Math.min(this.f - 1, i));
        boolean z2 = this.m != iMax;
        this.m = iMax;
        this.E = iMax;
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.n, iMax);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(320L));
        this.v.setInterpolator(ad0.g);
        this.v.addUpdateListener(new yz(this, 0));
        this.v.addListener(new dm(i2, this));
        this.v.start();
        if (z && z2 && (gzVar = this.x) != null) {
            switch (gzVar.d) {
                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                    int[] iArr = GalleryActivity.f4;
                    gzVar.e.m0(iMax, true);
                    break;
                default:
                    int[] iArr2 = GalleryActivity.f4;
                    gzVar.e.o0(iMax, true);
                    break;
            }
        }
    }

    public final void e(boolean z) {
        this.u = z;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.i;
        liquidGlass$LiquidGlassPanel.setTintColor(z ? 739777572 : -1830097681);
        liquidGlass$LiquidGlassPanel.setRimHighlightColor(z ? -2097152001 : -385875969);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.j;
        liquidGlass$LiquidGlassPanel2.setTintColor(z ? 922746879 : -754974721);
        liquidGlass$LiquidGlassPanel2.setRimHighlightColor(z ? -251658241 : -1);
        this.k.invalidate();
    }

    public final void f(boolean z) {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ad0.a(z ? 180L : 350L));
        this.w.setInterpolator(z ? ad0.g : ad0.h);
        this.w.addUpdateListener(new yz(this, 1));
        this.w.start();
    }

    public final void g() {
        this.n = this.m;
        b();
        post(new x1(13, this));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (i3 - i <= 0 || i4 - i2 <= 0) {
            return;
        }
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > 0 && size2 > 0) {
            float f = getResources().getDisplayMetrics().density * 4.0f * 2.0f;
            int iMax = Math.max(1, Math.round((size - f) / Math.max(1, this.f)));
            int iMax2 = Math.max(1, Math.round(size2 - f));
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.j;
            ViewGroup.LayoutParams layoutParams = liquidGlass$LiquidGlassPanel.getLayoutParams();
            if (layoutParams != null && (layoutParams.width != iMax || layoutParams.height != iMax2)) {
                layoutParams.width = iMax;
                layoutParams.height = iMax2;
                liquidGlass$LiquidGlassPanel.setLayoutParams(layoutParams);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
        post(new x1(13, this));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float fMax = Math.max(1, getWidth());
        int i = this.f;
        float f = fMax / i;
        float x = motionEvent.getX();
        int actionMasked = motionEvent.getActionMasked();
        ed0 ed0Var = this.q;
        if (actionMasked == 0) {
            ValueAnimator valueAnimator = this.v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.z = x;
            this.A = x;
            float f2 = this.n;
            this.B = f2;
            this.o = f2;
            this.p = System.nanoTime();
            this.s = 0.0f;
            ed0Var.c();
            this.C = false;
            this.D = this.m;
            yh.m(this, 0);
            f(true);
            return true;
        }
        if (actionMasked == 1) {
            this.s = 0.0f;
            f(false);
            int iMax = this.C ? Math.max(0, Math.min(i - 1, Math.round(this.n))) : Math.max(0, Math.min(i - 1, (int) (x / f)));
            this.C = false;
            d(iMax, true);
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.s = 0.0f;
            this.C = false;
            f(false);
            d(this.m, false);
            return true;
        }
        float f3 = x - this.z;
        float f4 = x - this.A;
        this.A = x;
        if (!this.C && Math.abs(f3) > this.y * 0.5f) {
            this.C = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        if (this.C) {
            long jNanoTime = System.nanoTime();
            float fMax2 = Math.max(0.004f, Math.min(0.05f, (jNanoTime - this.p) * 1.0E-9f));
            this.p = jNanoTime;
            this.s = (Math.max(-1.0f, Math.min(1.0f, f4 / (getResources().getDisplayMetrics().density * 24.0f))) * 0.45f) + (this.s * 0.55f);
            ed0Var.d(f4 / fMax2, getResources().getDisplayMetrics().density, 0.85f);
            float fMax3 = (f3 / Math.max(1.0f, f)) + this.B;
            if (fMax3 < 0.0f) {
                this.n = Math.max(-0.06f, fMax3 * 0.12f);
            } else {
                float f5 = i - 1;
                if (fMax3 > f5) {
                    this.n = Math.min(0.06f + f5, ((fMax3 - f5) * 0.12f) + f5);
                } else {
                    this.n = fMax3;
                }
            }
            int i2 = i - 1;
            int iMax2 = Math.max(0, Math.min(i2, Math.round(this.n)));
            if (iMax2 != this.D) {
                this.D = iMax2;
                yh.m(this, 1);
            }
            b();
            gz gzVar = this.x;
            if (gzVar != null) {
                gzVar.a(Math.max(0.0f, Math.min(i2, this.n)));
            }
        }
        return true;
    }
}
