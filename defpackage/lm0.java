package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class lm0 implements RandomAccess {
    public Object[] d;
    public im0 e;
    public int f = 0;

    public lm0(Object[] objArr) {
        this.d = objArr;
    }

    public final void a(int i, Object obj) {
        i(this.f + 1);
        Object[] objArr = this.d;
        int i2 = this.f;
        if (i != i2) {
            j8.Y(objArr, objArr, i + 1, i, i2);
        }
        objArr[i] = obj;
        this.f++;
    }

    public final void b(Object obj) {
        i(this.f + 1);
        Object[] objArr = this.d;
        int i = this.f;
        objArr[i] = obj;
        this.f = i + 1;
    }

    public final void c(int i, lm0 lm0Var) {
        if (lm0Var.k()) {
            return;
        }
        i(this.f + lm0Var.f);
        Object[] objArr = this.d;
        int i2 = this.f;
        if (i != i2) {
            j8.Y(objArr, objArr, lm0Var.f + i, i, i2);
        }
        j8.Y(lm0Var.d, objArr, i, 0, lm0Var.f);
        this.f += lm0Var.f;
    }

    public final void d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        i(list.size() + this.f);
        Object[] objArr = this.d;
        if (i != this.f) {
            j8.Y(objArr, objArr, list.size() + i, i, this.f);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = list.get(i2);
        }
        this.f = list.size() + this.f;
    }

    public final boolean e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        i(collection.size() + this.f);
        Object[] objArr = this.d;
        if (i != this.f) {
            j8.Y(objArr, objArr, collection.size() + i, i, this.f);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mg.d0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i3;
        }
        this.f = collection.size() + this.f;
        return true;
    }

    public final List f() {
        im0 im0Var = this.e;
        if (im0Var != null) {
            return im0Var;
        }
        im0 im0Var2 = new im0(this);
        this.e = im0Var2;
        return im0Var2;
    }

    public final void g() {
        Object[] objArr = this.d;
        int i = this.f;
        while (true) {
            i--;
            if (-1 >= i) {
                this.f = 0;
                return;
            }
            objArr[i] = null;
        }
    }

    public final boolean h(Object obj) {
        int i = this.f - 1;
        if (i >= 0) {
            for (int i2 = 0; !g60.p(this.d[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void i(int i) {
        Object[] objArr = this.d;
        if (objArr.length < i) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i, objArr.length * 2));
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            this.d = objArrCopyOf;
        }
    }

    public final int j(Object obj) {
        int i = this.f;
        if (i <= 0) {
            return -1;
        }
        Object[] objArr = this.d;
        int i2 = 0;
        while (!g60.p(obj, objArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final boolean k() {
        return this.f == 0;
    }

    public final boolean l() {
        return this.f != 0;
    }

    public final boolean m(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        n(iJ);
        return true;
    }

    public final Object n(int i) {
        Object[] objArr = this.d;
        Object obj = objArr[i];
        int i2 = this.f;
        if (i != i2 - 1) {
            j8.Y(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this.f - 1;
        this.f = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void o(int i, int i2) {
        if (i2 > i) {
            int i3 = this.f;
            if (i2 < i3) {
                Object[] objArr = this.d;
                j8.Y(objArr, objArr, i, i2, i3);
            }
            int i4 = this.f;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.d[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f = i5;
        }
    }

    public final void p(Comparator comparator) {
        Arrays.sort(this.d, 0, this.f, comparator);
    }
}
