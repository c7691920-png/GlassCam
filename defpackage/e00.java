package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;

/* JADX INFO: loaded from: classes.dex */
public final class e00 extends FrameLayout {
    public final jc0 d;
    public final d00 e;
    public final View f;
    public final Paint g;
    public LinearGradient h;
    public int i;
    public LiquidGlass$GlassMode j;
    public int k;
    public boolean l;

    public e00(GalleryActivity galleryActivity, jc0 jc0Var) {
        super(galleryActivity);
        Paint paint = new Paint(1);
        this.g = paint;
        this.i = -1;
        this.j = null;
        this.k = -1;
        this.l = true;
        this.d = jc0Var;
        setClickable(false);
        setFocusable(false);
        setClipChildren(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        d00 d00Var = new d00(this, galleryActivity);
        this.e = d00Var;
        addView(d00Var, new FrameLayout.LayoutParams(-1, -1));
        View view = new View(galleryActivity);
        this.f = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        c();
    }

    public final void a() {
        d00 d00Var = this.e;
        if (d00Var != null) {
            d00Var.invalidate();
        }
    }

    public final void b(boolean z) {
        if (this.l != z) {
            this.l = z;
            this.j = null;
            c();
            invalidate();
        }
    }

    public final void c() {
        int i;
        int i2;
        LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
        jc0 jc0Var = this.d;
        LiquidGlass$GlassMode liquidGlass$GlassMode2 = jc0Var != null ? jc0Var.F : liquidGlass$GlassMode;
        int i3 = jc0Var != null ? jc0Var.e : 55;
        if (liquidGlass$GlassMode2 == this.j && i3 == this.k) {
            return;
        }
        this.j = liquidGlass$GlassMode2;
        this.k = i3;
        LiquidGlass$GlassMode liquidGlass$GlassMode3 = LiquidGlass$GlassMode.f;
        View view = this.f;
        d00 d00Var = this.e;
        if (liquidGlass$GlassMode2 == liquidGlass$GlassMode3) {
            d00Var.setVisibility(8);
            if (Build.VERSION.SDK_INT >= 31) {
                d00Var.setRenderEffect(null);
            }
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.l ? new int[]{-1879048192, 1107296256, 0} : new int[]{-922746881, 1493172223, 16777215}));
            return;
        }
        d00Var.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 31) {
            if (jc0.o()) {
                d00Var.setRenderEffect(null);
            } else {
                float fMax = Math.max(8.0f, (i3 / 100.0f) * 32.0f);
                d00Var.setRenderEffect(RenderEffect.createBlurEffect(fMax, fMax, Shader.TileMode.CLAMP));
            }
        }
        boolean z = this.l;
        if (z) {
            i = liquidGlass$GlassMode2 == liquidGlass$GlassMode ? 1744830464 : 2046820352;
        } else {
            i = liquidGlass$GlassMode2 == liquidGlass$GlassMode ? -1191182337 : -889192449;
        }
        if (z) {
            i2 = liquidGlass$GlassMode2 == liquidGlass$GlassMode ? 637534208 : 905969664;
        } else {
            i2 = liquidGlass$GlassMode2 == liquidGlass$GlassMode ? 1191182335 : 1426063359;
        }
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i, i2, this.l ? 0 : 16777215}));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        LinearGradient linearGradient = this.h;
        Paint paint = this.g;
        if (linearGradient == null || this.i != height) {
            this.i = height;
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-16777216, -16777216, 0}, new float[]{0.0f, 0.68f, 1.0f}, Shader.TileMode.CLAMP);
            this.h = linearGradient2;
            paint.setShader(linearGradient2);
        }
        float f = width;
        float f2 = height;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        super.dispatchDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void invalidate() {
        c();
        d00 d00Var = this.e;
        if (d00Var != null) {
            d00Var.invalidate();
        }
        super.invalidate();
    }
}
