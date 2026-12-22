package defpackage;

import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;

/* JADX INFO: loaded from: classes.dex */
public final class ut {
    public final LiquidGlass$LiquidSlider a;
    public final TextView b;
    public final float c;
    public final float d;
    public final rt e;
    public boolean f = false;

    public ut(LiquidGlass$LiquidSlider liquidGlass$LiquidSlider, TextView textView, float f, float f2, rt rtVar) {
        this.a = liquidGlass$LiquidSlider;
        this.b = textView;
        this.c = f;
        this.d = f2;
        this.e = rtVar;
    }

    public final void a(float f, int i) {
        this.f = true;
        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = this.a;
        liquidGlass$LiquidSlider.setAccentColor(i);
        TextView textView = this.b;
        textView.setTextColor(i);
        float f2 = this.c;
        liquidGlass$LiquidSlider.setProgress(Math.max(0, Math.min(200, Math.round(((f - f2) / Math.max(1.0E-5f, this.d - f2)) * 200.0f))));
        textView.setText(this.e.c(f));
        this.f = false;
    }
}
