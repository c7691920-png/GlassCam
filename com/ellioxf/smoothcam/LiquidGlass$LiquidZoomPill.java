package com.ellioxf.smoothcam;

import android.view.MotionEvent;
import android.view.View;
import defpackage.ad0;
import defpackage.xc0;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$LiquidZoomPill extends LiquidGlass$LiquidGlassPanel {
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public boolean L;

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.J = motionEvent.getX();
            this.K = this.I;
            this.L = false;
            return false;
        }
        if (actionMasked != 2 || Math.abs(motionEvent.getX() - this.J) <= 0 * 0.65f) {
            return false;
        }
        if (this.L) {
            return true;
        }
        this.L = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        setShowGlassBackground(true);
        throw null;
    }

    @Override // com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        throw null;
    }

    @Override // com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        throw null;
    }

    @Override // com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 2 && this.L) {
            this.I = (float) Math.max(this.G, Math.min(this.H, ((double) this.K) * Math.pow(2.0d, (-(motionEvent.getX() - this.J)) / ad0.g(getContext(), 110.0f))));
            throw null;
        }
        if ((actionMasked != 1 && actionMasked != 3) || !this.L) {
            return super.onTouchEvent(motionEvent);
        }
        this.L = false;
        throw null;
    }

    public void setAccentColor(int i) {
        throw null;
    }

    public void setOnZoomScrubListener(xc0 xc0Var) {
    }

    public void setZoomBounds(float f, float f2, float f3) {
        float fMax = Math.max(0.2f, f);
        this.G = fMax;
        float fMax2 = Math.max(fMax + 0.1f, f2);
        this.H = fMax2;
        this.I = Math.max(this.G, Math.min(fMax2, f3));
        if (this.L) {
            throw null;
        }
    }
}
