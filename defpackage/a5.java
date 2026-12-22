package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class a5 {
    public final Paint a;
    public int b = 3;
    public Shader c;
    public k9 d;

    public a5(Paint paint) {
        this.a = paint;
    }

    public final int a() {
        Paint.Cap strokeCap = this.a.getStrokeCap();
        int i = strokeCap == null ? -1 : b5.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int b() {
        Paint.Join strokeJoin = this.a.getStrokeJoin();
        int i = strokeJoin == null ? -1 : b5.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void c(float f) {
        this.a.setAlpha((int) Math.rint(f * 255.0f));
    }

    public final void d(int i) {
        if (hm.E(this.b, i)) {
            return;
        }
        this.b = i;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.a;
        if (i2 >= 29) {
            si1.a.a(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(f60.R(i)));
        }
    }

    public final void e(long j) {
        this.a.setColor(wi0.d0(j));
    }

    public final void f(k9 k9Var) {
        this.d = k9Var;
        this.a.setColorFilter(k9Var != null ? k9Var.a : null);
    }

    public final void g(Shader shader) {
        this.c = shader;
        this.a.setShader(shader);
    }

    public final void h(int i) {
        Paint.Cap cap;
        if (wk0.v(i, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (wk0.v(i, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = wk0.v(i, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.a.setStrokeCap(cap);
    }

    public final void i(int i) {
        Paint.Join join;
        if (hl0.c(i, 0)) {
            join = Paint.Join.MITER;
        } else if (hl0.c(i, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = hl0.c(i, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.a.setStrokeJoin(join);
    }

    public final void j(int i) {
        this.a.setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
