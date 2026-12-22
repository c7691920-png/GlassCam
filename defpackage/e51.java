package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e51 {
    public final f51 a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final a60 j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public e51(f51 f51Var) {
        this.a = f51Var;
        this.b = f51Var.d;
        int i = f51Var.e;
        this.c = i;
        this.d = f51Var.f;
        this.e = f51Var.g;
        this.h = i;
        this.i = -1;
        this.j = new a60();
    }

    public final j2 a(int i) {
        ArrayList arrayList = this.a.k;
        int iG = wk0.G(arrayList, i, this.c);
        if (iG >= 0) {
            return (j2) arrayList.get(iG);
        }
        j2 j2Var = new j2(i);
        arrayList.add(-(iG + 1), j2Var);
        return j2Var;
    }

    public final Object b(int i, int[] iArr) {
        int iS;
        if (!wk0.f(i, iArr)) {
            return nj.a;
        }
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            iS = iArr.length;
        } else {
            iS = wk0.s(iArr[i2 + 1] >> 29) + iArr[i2 + 4];
        }
        return this.d[iS];
    }

    public final void c() {
        int i;
        this.f = true;
        f51 f51Var = this.a;
        f51Var.getClass();
        if (this.a != f51Var || (i = f51Var.h) <= 0) {
            hm.v("Unexpected reader close()");
            throw null;
        }
        f51Var.h = i - 1;
    }

    public final void d() {
        if (this.k == 0) {
            if (!(this.g == this.h)) {
                hm.v("endGroup() not called at the end of a group");
                throw null;
            }
            int i = this.i;
            int[] iArr = this.b;
            int iL = wk0.l(i, iArr);
            this.i = iL;
            int i2 = this.c;
            this.h = iL < 0 ? i2 : wk0.e(iL, iArr) + iL;
            int iA = this.j.a();
            if (iA < 0) {
                this.l = 0;
                this.m = 0;
            } else {
                this.l = iA;
                this.m = iL >= i2 - 1 ? this.e : wk0.d(iL + 1, iArr);
            }
        }
    }

    public final Object e() {
        int i = this.g;
        if (i < this.h) {
            return b(i, this.b);
        }
        return 0;
    }

    public final int f() {
        int i = this.g;
        if (i >= this.h) {
            return 0;
        }
        return this.b[i * 5];
    }

    public final Object g(int i, int i2) {
        int[] iArr = this.b;
        int iO = wk0.o(i, iArr);
        int i3 = i + 1;
        int i4 = iO + i2;
        return i4 < (i3 < this.c ? iArr[(i3 * 5) + 4] : this.e) ? this.d[i4] : nj.a;
    }

    public final Object h() {
        int i;
        if (this.k > 0 || (i = this.l) >= this.m) {
            this.n = false;
            return nj.a;
        }
        this.n = true;
        this.l = i + 1;
        return this.d[i];
    }

    public final Object i(int i) {
        int[] iArr = this.b;
        if (!wk0.i(i, iArr)) {
            return null;
        }
        if (!wk0.i(i, iArr)) {
            return nj.a;
        }
        return this.d[iArr[(i * 5) + 4]];
    }

    public final Object j(int i, int[] iArr) {
        if (!wk0.g(i, iArr)) {
            return null;
        }
        int i2 = i * 5;
        return this.d[wk0.s(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final void k(int i) {
        if (!(this.k == 0)) {
            hm.v("Cannot reposition while in an empty region");
            throw null;
        }
        this.g = i;
        int[] iArr = this.b;
        int i2 = this.c;
        int iL = i < i2 ? wk0.l(i, iArr) : -1;
        this.i = iL;
        if (iL < 0) {
            this.h = i2;
        } else {
            this.h = wk0.e(iL, iArr) + iL;
        }
        this.l = 0;
        this.m = 0;
    }

    public final int l() {
        if (!(this.k == 0)) {
            hm.v("Cannot skip while in an empty region");
            throw null;
        }
        int i = this.g;
        int[] iArr = this.b;
        int iK = wk0.i(i, iArr) ? 1 : wk0.k(this.g, iArr);
        int i2 = this.g;
        this.g = wk0.e(i2, iArr) + i2;
        return iK;
    }

    public final void m() {
        if (!(this.k == 0)) {
            hm.v("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.g = this.h;
        this.l = 0;
        this.m = 0;
    }

    public final void n() {
        if (this.k <= 0) {
            int i = this.i;
            int i2 = this.g;
            int[] iArr = this.b;
            if (!(wk0.l(i2, iArr) == i)) {
                k2.z("Invalid slot table detected");
                throw null;
            }
            int i3 = this.l;
            int i4 = this.m;
            a60 a60Var = this.j;
            if (i3 == 0 && i4 == 0) {
                a60Var.b(-1);
            } else {
                a60Var.b(i3);
            }
            this.i = i2;
            this.h = wk0.e(i2, iArr) + i2;
            int i5 = i2 + 1;
            this.g = i5;
            this.l = wk0.o(i2, iArr);
            this.m = i2 >= this.c - 1 ? this.e : wk0.d(i5, iArr);
        }
    }

    public final String toString() {
        return "SlotReader(current=" + this.g + ", key=" + f() + ", parent=" + this.i + ", end=" + this.h + ')';
    }
}
