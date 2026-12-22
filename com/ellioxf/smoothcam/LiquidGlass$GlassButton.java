package com.ellioxf.smoothcam;

import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.ad0;
import defpackage.jc0;

/* JADX INFO: loaded from: classes.dex */
public final class LiquidGlass$GlassButton extends LiquidGlass$LiquidGlassPanel {
    public final TextView G;

    public LiquidGlass$GlassButton(MainActivity mainActivity, jc0 jc0Var, String str, float f) {
        super(mainActivity, jc0Var);
        setClickable(true);
        setFocusable(true);
        this.u = true;
        TextView textView = new TextView(mainActivity);
        this.G = textView;
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(-1);
        textView.setTypeface(ad0.m(500));
        textView.setShadowLayer(ad0.g(mainActivity, 2.5f), 0.0f, ad0.g(mainActivity, 0.8f), Integer.MIN_VALUE);
        textView.setGravity(17);
        textView.setSingleLine(true);
        int iF = ad0.f(mainActivity, 13.0f);
        int iF2 = ad0.f(mainActivity, 6.0f);
        textView.setPadding(iF, iF2, iF, iF2);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    public void setActiveStyle(boolean z, int i) {
        TextView textView = this.G;
        if (z) {
            textView.setTextColor(i);
            setTintColor(1075453482);
            setRimHighlightColor((16777215 & i) | (-1207959552));
        } else {
            textView.setTextColor(-218103809);
            setTintColor(773068834);
            setRimHighlightColor(-1694498817);
        }
    }

    public void setText(String str) {
        this.G.setText(str);
    }
}
