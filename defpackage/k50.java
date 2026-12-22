package defpackage;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class k50 {
    public static final k50 e = new k50(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public k50(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static k50 a(k50 k50Var, k50 k50Var2) {
        return b(Math.max(k50Var.a, k50Var2.a), Math.max(k50Var.b, k50Var2.b), Math.max(k50Var.c, k50Var2.c), Math.max(k50Var.d, k50Var2.d));
    }

    public static k50 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new k50(i, i2, i3, i4);
    }

    public static k50 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return j50.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k50.class != obj.getClass()) {
            return false;
        }
        k50 k50Var = (k50) obj;
        return this.d == k50Var.d && this.a == k50Var.a && this.c == k50Var.c && this.b == k50Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
