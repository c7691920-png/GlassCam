package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
public final class oq extends CharacterStyle implements UpdateAppearance {
    public final g60 a;

    public oq(g60 g60Var) {
        this.a = g60Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            bu buVar = bu.q;
            g60 g60Var = this.a;
            if (g60.p(g60Var, buVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (g60Var instanceof l81) {
                textPaint.setStyle(Paint.Style.STROKE);
                l81 l81Var = (l81) g60Var;
                textPaint.setStrokeWidth(l81Var.q);
                textPaint.setStrokeMiter(l81Var.r);
                int i = l81Var.t;
                if (hl0.c(i, 0)) {
                    join = Paint.Join.MITER;
                } else if (hl0.c(i, 1)) {
                    join = Paint.Join.ROUND;
                } else {
                    join = hl0.c(i, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i2 = l81Var.s;
                if (wk0.v(i2, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (wk0.v(i2, 1)) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = wk0.v(i2, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                l81Var.getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
