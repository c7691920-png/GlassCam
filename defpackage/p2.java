package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class p2 implements rd {
    public Canvas a = q2.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.rd
    public final void a() {
        this.a.restore();
    }

    @Override // defpackage.rd
    public final void b(float f, float f2, float f3, float f4, float f5, float f6, a5 a5Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, a5Var.a);
    }

    @Override // defpackage.rd
    public final void e(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.rd
    public final void f() {
        this.a.save();
    }

    @Override // defpackage.rd
    public final void g(long j, long j2, a5 a5Var) {
        this.a.drawLine(io0.d(j), io0.e(j), io0.d(j2), io0.e(j2), a5Var.a);
    }

    @Override // defpackage.rd
    public final void h() {
        g60.D(this.a, false);
    }

    @Override // defpackage.rd
    public final void i(float f, long j, a5 a5Var) {
        this.a.drawCircle(io0.d(j), io0.e(j), f, a5Var.a);
    }

    @Override // defpackage.rd
    public final void j(float f, float f2, float f3, float f4, a5 a5Var) {
        this.a.drawRect(f, f2, f3, f4, a5Var.a);
    }

    @Override // defpackage.rd
    public final void k(tr0 tr0Var, int i) {
        Canvas canvas = this.a;
        if (!(tr0Var instanceof h5)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((h5) tr0Var).a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.rd
    public final void l(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                if (fArr[(i * 4) + i2] != (i == i2 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    float f4 = fArr[3];
                    float f5 = fArr[4];
                    float f6 = fArr[5];
                    float f7 = fArr[6];
                    float f8 = fArr[7];
                    float f9 = fArr[8];
                    float f10 = fArr[12];
                    float f11 = fArr[13];
                    float f12 = fArr[15];
                    fArr[0] = f;
                    fArr[1] = f5;
                    fArr[2] = f10;
                    fArr[3] = f2;
                    fArr[4] = f6;
                    fArr[5] = f11;
                    fArr[6] = f4;
                    fArr[7] = f8;
                    fArr[8] = f12;
                    matrix.setValues(fArr);
                    fArr[0] = f;
                    fArr[1] = f2;
                    fArr[2] = f3;
                    fArr[3] = f4;
                    fArr[4] = f5;
                    fArr[5] = f6;
                    fArr[6] = f7;
                    fArr[7] = f8;
                    fArr[8] = f9;
                    this.a.concat(matrix);
                    return;
                }
                i2++;
            }
            i++;
        }
    }

    @Override // defpackage.rd
    public final void m() {
        g60.D(this.a, true);
    }

    @Override // defpackage.rd
    public final void n(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.rd
    public final void o(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.rd
    public final void p(z4 z4Var, long j, long j2, long j3, long j4, a5 a5Var) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        if (z4Var == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        Rect rect = this.b;
        g60.s(rect);
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        g60.s(rect2);
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(z4Var.a, rect, rect2, a5Var.a);
    }

    @Override // defpackage.rd
    public final void q(tr0 tr0Var, a5 a5Var) {
        Canvas canvas = this.a;
        if (!(tr0Var instanceof h5)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((h5) tr0Var).a, a5Var.a);
    }

    public final Canvas r() {
        return this.a;
    }

    public final void s(Canvas canvas) {
        this.a = canvas;
    }
}
