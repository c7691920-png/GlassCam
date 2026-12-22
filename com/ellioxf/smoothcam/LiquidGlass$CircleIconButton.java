package com.ellioxf.smoothcam;

import android.widget.FrameLayout;
import defpackage.ad0;
import defpackage.jc0;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$CircleIconButton extends LiquidGlass$LiquidGlassPanel {
    public final LiquidGlass$CamIconView G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;

    public LiquidGlass$CircleIconButton(MainActivity mainActivity, jc0 jc0Var, int i, int i2) {
        super(mainActivity, jc0Var);
        this.H = false;
        this.I = -10742;
        this.J = 1377838126;
        this.K = 1714104347;
        this.L = -2097152001;
        setClickable(true);
        setFocusable(true);
        this.u = true;
        setTintColor(this.J);
        setRimHighlightColor(this.L);
        LiquidGlass$CamIconView liquidGlass$CamIconView = new LiquidGlass$CamIconView(mainActivity, i);
        this.G = liquidGlass$CamIconView;
        float f = i2;
        addView(liquidGlass$CamIconView, new FrameLayout.LayoutParams(ad0.f(mainActivity, f), ad0.f(mainActivity, f), 17));
    }

    public final void g() {
        boolean z = this.H;
        LiquidGlass$CamIconView liquidGlass$CamIconView = this.G;
        if (z) {
            setTintColor(this.K);
            setRimHighlightColor((this.I & 16777215) | (-1476395008));
            liquidGlass$CamIconView.setIconColor(this.I);
        } else {
            setTintColor(this.J);
            setRimHighlightColor(this.L);
            liquidGlass$CamIconView.setIconColor(-1);
        }
        invalidate();
    }

    public void setActive(boolean z, int i) {
        this.H = z;
        this.I = i;
        g();
    }

    public void setActiveBgColor(int i) {
        this.K = i;
        g();
    }

    public void setIdleBgColor(int i) {
        this.J = i;
        g();
    }

    public void setIdleRimColor(int i) {
        this.L = i;
        g();
    }
}
