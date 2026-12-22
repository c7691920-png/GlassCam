package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;

/* JADX INFO: loaded from: classes.dex */
public final class c00 extends FrameLayout {
    public final xz d;
    public final LiquidGlass$LiquidGlassPanel e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public boolean j;

    public c00(GalleryActivity galleryActivity, jc0 jc0Var, int i, int i2) {
        super(galleryActivity);
        this.f = false;
        this.g = false;
        setClickable(true);
        setFocusable(true);
        setClipChildren(false);
        setClipToPadding(false);
        if (jc0Var != null) {
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
            this.e = liquidGlass$LiquidGlassPanel;
            liquidGlass$LiquidGlassPanel.setPill(true);
            addView(liquidGlass$LiquidGlassPanel, new FrameLayout.LayoutParams(-1, -1));
        }
        xz xzVar = new xz(galleryActivity, i);
        this.d = xzVar;
        int iRound = Math.round(i2 * galleryActivity.getResources().getDisplayMetrics().density);
        addView(xzVar, new FrameLayout.LayoutParams(iRound, iRound, 17));
    }

    public final void a(boolean z) {
        if (!this.g) {
            this.d.a(z ? -167772161 : -15460837);
        }
        if (this.f) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.e;
        if (liquidGlass$LiquidGlassPanel != null) {
            liquidGlass$LiquidGlassPanel.setTintColor(z ? 907747112 : -755763976);
            liquidGlass$LiquidGlassPanel.setRimHighlightColor(z ? -2030043137 : -50331649);
            setElevation(f * 4.0f);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(z ? -870440922 : -218695687);
            gradientDrawable.setStroke(Math.max(1, Math.round(0.8f * f)), z ? 855638015 : 402653184);
            setBackground(gradientDrawable);
            setElevation(f * 5.0f);
        }
    }

    public final void b() {
        this.f = true;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.e;
        if (liquidGlass$LiquidGlassPanel != null) {
            liquidGlass$LiquidGlassPanel.setVisibility(8);
        }
        setBackground(null);
        setElevation(0.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = getResources().getDisplayMetrics().density;
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (actionMasked == 0) {
            this.h = motionEvent.getRawX();
            this.i = motionEvent.getRawY();
            this.j = false;
            animate().cancel();
            z1.t(90L, animate().scaleX(0.9f).scaleY(0.9f));
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.h;
            float rawY = motionEvent.getRawY() - this.i;
            if (Math.hypot(rawX, rawY) > scaledTouchSlop) {
                this.j = true;
            }
            float f2 = f * 8.0f;
            float f3 = -f2;
            setTranslationX(Math.max(f3, Math.min(f2, rawX * 0.18f)));
            setTranslationY(Math.max(f3, Math.min(f2, rawY * 0.18f)));
        } else if (actionMasked == 1 || actionMasked == 3) {
            animate().cancel();
            animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.h).start();
            if (actionMasked == 1 && this.j) {
                motionEvent.setAction(3);
            } else if (actionMasked == 1) {
                yh.m(this, 0);
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
