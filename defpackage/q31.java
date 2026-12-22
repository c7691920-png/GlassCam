package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
public final class q31 extends CharacterStyle implements UpdateAppearance {
    public final p31 a;
    public final float b;
    public final qr0 c = wk0.E(new g41(9205357640488583168L), d2.M);
    public final xn d = wk0.u(new b(18, this));

    public q31(p31 p31Var, float f) {
        this.a = p31Var;
        this.b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        od1.T(textPaint, this.b);
        textPaint.setShader((Shader) this.d.getValue());
    }
}
