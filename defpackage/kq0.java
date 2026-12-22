package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class kq0 extends hl0 {
    public int b;
    public int d;
    public int f;
    public int g;
    public int h;
    public jq0[] a = new jq0[16];
    public int[] c = new int[16];
    public Object[] e = new Object[16];

    public static final int o(kq0 kq0Var, int i) {
        kq0Var.getClass();
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    public final void p() {
        this.b = 0;
        this.d = 0;
        j8.c0(this.e, 0, this.f);
        this.f = 0;
    }

    public final void q(p7 p7Var, h51 h51Var, xj xjVar) {
        kq0 kq0Var;
        int i;
        if (s()) {
            dk0 dk0Var = new dk0(this);
            do {
                kq0Var = (kq0) dk0Var.d;
                jq0 jq0Var = kq0Var.a[dk0Var.a];
                g60.s(jq0Var);
                jq0Var.a(dk0Var, p7Var, h51Var, xjVar);
                int i2 = dk0Var.a;
                if (i2 >= kq0Var.b) {
                    break;
                }
                jq0 jq0Var2 = kq0Var.a[i2];
                g60.s(jq0Var2);
                dk0Var.b += jq0Var2.a;
                dk0Var.c += jq0Var2.b;
                i = dk0Var.a + 1;
                dk0Var.a = i;
            } while (i < kq0Var.b);
        }
        p();
    }

    public final boolean r() {
        return this.b == 0;
    }

    public final boolean s() {
        return this.b != 0;
    }

    public final jq0 t() {
        jq0 jq0Var = this.a[this.b - 1];
        g60.s(jq0Var);
        return jq0Var;
    }

    public final void u(jq0 jq0Var) {
        int i = jq0Var.a;
        int i2 = jq0Var.b;
        if (i == 0 && i2 == 0) {
            v(jq0Var);
            return;
        }
        k2.z("Cannot push " + jq0Var + " without arguments because it expects " + i + " ints and " + i2 + " objects.");
        throw null;
    }

    public final void v(jq0 jq0Var) {
        this.g = 0;
        this.h = 0;
        int i = this.b;
        jq0[] jq0VarArr = this.a;
        if (i == jq0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(jq0VarArr, i + (i > 1024 ? 1024 : i));
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            this.a = (jq0[]) objArrCopyOf;
        }
        int i2 = this.d + jq0Var.a;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length + (length > 1024 ? 1024 : length);
            if (i3 >= i2) {
                i2 = i3;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            g60.u(iArrCopyOf, "copyOf(this, newSize)");
            this.c = iArrCopyOf;
        }
        int i4 = this.f;
        int i5 = jq0Var.b;
        int i6 = i4 + i5;
        Object[] objArr = this.e;
        int length2 = objArr.length;
        if (i6 > length2) {
            int i7 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i7 >= i6) {
                i6 = i7;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i6);
            g60.u(objArrCopyOf2, "copyOf(this, newSize)");
            this.e = objArrCopyOf2;
        }
        jq0[] jq0VarArr2 = this.a;
        int i8 = this.b;
        this.b = i8 + 1;
        jq0VarArr2[i8] = jq0Var;
        this.d += jq0Var.a;
        this.f += i5;
    }
}
