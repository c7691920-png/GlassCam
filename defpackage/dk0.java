package defpackage;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class dk0 {
    public int a;
    public int b;
    public int c;
    public final Object d;

    public dk0(int i, int i2, RectF rectF, int i3) {
        this.a = i;
        this.b = i2;
        this.d = rectF;
        this.c = i3;
    }

    public int a(int i) {
        return ((kq0) this.d).c[this.b + i];
    }

    public Object b(int i) {
        return ((kq0) this.d).e[this.c + i];
    }

    public dk0(kq0 kq0Var) {
        this.d = kq0Var;
    }
}
