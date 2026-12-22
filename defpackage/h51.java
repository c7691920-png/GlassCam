package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h51 {
    public final f51 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public ml0 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final a60 p;
    public final a60 q;
    public final a60 r;
    public ml0 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public d1 x;

    public h51(f51 f51Var) {
        this.a = f51Var;
        int[] iArr = f51Var.d;
        this.b = iArr;
        Object[] objArr = f51Var.f;
        this.c = objArr;
        this.d = f51Var.k;
        this.e = f51Var.l;
        this.f = f51Var.m;
        int i = f51Var.e;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = f51Var.g;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new a60();
        this.q = new a60();
        this.r = new a60();
        this.u = i;
        this.v = -1;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public final boolean A() {
        if (this.n != 0) {
            hm.v("Cannot remove group while inserting");
            throw null;
        }
        int i = this.t;
        int i2 = this.i;
        int iF = f(p(i), this.b);
        int iP = p(this.t);
        int iE = wk0.e(iP, this.b) + this.t;
        this.t = iE;
        this.i = f(p(iE), this.b);
        int iK = wk0.i(iP, this.b) ? 1 : wk0.k(iP, this.b);
        G(this.v);
        d1 d1Var = this.x;
        if (d1Var != null) {
            while (true) {
                List list = (List) d1Var.e;
                if (list.isEmpty() || ((Number) lg.i0(list)).intValue() < i) {
                    break;
                }
                d1Var.B();
            }
        }
        boolean zB = B(i, this.t - i);
        C(iF, this.i - iF, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= iK;
        return zB;
    }

    public final boolean B(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            u(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iJ = wk0.j(this.d, i3, m() - this.h);
                if (iJ >= this.d.size()) {
                    iJ--;
                }
                int i4 = iJ + 1;
                int i5 = 0;
                while (iJ >= 0) {
                    j2 j2Var = (j2) this.d.get(iJ);
                    int iC = c(j2Var);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        j2Var.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iJ + 1;
                        }
                        i4 = iJ;
                    }
                    iJ--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0) {
                if (wk0.c(p(i8), this.b)) {
                    L(i8);
                }
            }
        }
        return z;
    }

    public final void C(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            v(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            j8.c0(this.c, i, i5);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final void D() {
        int i = this.u;
        this.t = i;
        this.i = f(p(i), this.b);
    }

    public final int E(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int iO = wk0.o(i, iArr);
        return iO < 0 ? (this.c.length - this.l) + iO + 1 : iO;
    }

    public final int F(int i, int i2) {
        int iE = E(p(i), this.b);
        int i3 = iE + i2;
        if (i3 >= iE && i3 < f(p(i + 1), this.b)) {
            return i3;
        }
        hm.v("Write to an invalid slot index " + i2 + " for group " + i);
        throw null;
    }

    public final o30 G(int i) {
        j2 j2VarJ;
        HashMap map = this.e;
        if (map == null || (j2VarJ = J(i)) == null) {
            return null;
        }
        return (o30) map.get(j2VarJ);
    }

    public final void H() {
        if (this.n != 0) {
            hm.v("Key must be supplied when inserting");
            throw null;
        }
        w4 w4Var = nj.a;
        I(0, w4Var, w4Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i, Object obj, Object obj2, boolean z) {
        int i2;
        int i3 = this.v;
        byte b = this.n > 0;
        this.r.b(this.o);
        w4 w4Var = nj.a;
        if (b == true) {
            int i4 = this.t;
            int iF = f(p(i4), this.b);
            r(1);
            this.i = iF;
            this.j = iF;
            int iP = p(i4);
            int i5 = obj != w4Var ? 1 : 0;
            int i6 = (z || obj2 == w4Var) ? 0 : 1;
            int iH = h(iF, this.k, this.l, this.c.length);
            if (iH >= 0 && this.m < i4) {
                iH = -(((this.c.length - this.l) - iH) + 1);
            }
            int[] iArr = this.b;
            int i7 = this.v;
            int i8 = z ? 1073741824 : 0;
            int i9 = i5 != 0 ? 536870912 : 0;
            int i10 = i6 != 0 ? 268435456 : 0;
            int i11 = iP * 5;
            iArr[i11] = i;
            iArr[i11 + 1] = i8 | i9 | i10;
            iArr[i11 + 2] = i7;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = iH;
            int i12 = (z ? 1 : 0) + i5 + i6;
            if (i12 > 0) {
                s(i12, i4);
                Object[] objArr = this.c;
                int i13 = this.i;
                if (z) {
                    objArr[i13] = obj2;
                    i13++;
                }
                if (i5 != 0) {
                    objArr[i13] = obj;
                    i13++;
                }
                if (i6 != 0) {
                    objArr[i13] = obj2;
                    i13++;
                }
                this.i = i13;
            }
            this.o = 0;
            i2 = i4 + 1;
            this.v = i4;
            this.t = i2;
            if (i3 >= 0) {
                G(i3);
            }
        } else {
            this.p.b(i3);
            this.q.b((m() - this.h) - this.u);
            int i14 = this.t;
            int iP2 = p(i14);
            if (!g60.p(obj2, w4Var)) {
                if (z) {
                    M(this.t, obj2);
                } else {
                    K(obj2);
                }
            }
            this.i = E(iP2, this.b);
            this.j = f(p(this.t + 1), this.b);
            this.o = wk0.k(iP2, this.b);
            this.v = i14;
            this.t = i14 + 1;
            i2 = i14 + this.b[(iP2 * 5) + 3];
        }
        this.u = i2;
    }

    public final j2 J(int i) {
        ArrayList arrayList;
        int iG;
        if (i < 0 || i >= n() || (iG = wk0.G((arrayList = this.d), i, n())) < 0) {
            return null;
        }
        return (j2) arrayList.get(iG);
    }

    public final void K(Object obj) {
        int iP = p(this.t);
        if (!wk0.f(iP, this.b)) {
            hm.v("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[g(wk0.s(iArr[(iP * 5) + 1] >> 29) + f(iP, iArr))] = obj;
    }

    public final void L(int i) {
        if (i >= 0) {
            d1 d1Var = this.x;
            if (d1Var == null) {
                d1Var = new d1(18);
                this.x = d1Var;
            }
            d1Var.q(i);
        }
    }

    public final void M(int i, Object obj) {
        int iP = p(i);
        int[] iArr = this.b;
        if (iP < iArr.length && wk0.i(iP, iArr)) {
            this.c[g(f(iP, this.b))] = obj;
            return;
        }
        hm.v("Updating the node of a group at " + i + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i) {
        boolean z = false;
        if (!(i >= 0)) {
            hm.v("Cannot seek backwards");
            throw null;
        }
        if (!(this.n <= 0)) {
            k2.A("Cannot call seek() while inserting");
            throw null;
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        if (i2 >= this.v && i2 <= this.u) {
            z = true;
        }
        if (z) {
            this.t = i2;
            int iF = f(p(i2), this.b);
            this.i = iF;
            this.j = iF;
            return;
        }
        hm.v("Cannot seek outside the current group (" + this.v + '-' + this.u + ')');
        throw null;
    }

    public final j2 b(int i) {
        ArrayList arrayList = this.d;
        int iG = wk0.G(arrayList, i, n());
        if (iG >= 0) {
            return (j2) arrayList.get(iG);
        }
        if (i > this.g) {
            i = -(n() - i);
        }
        j2 j2Var = new j2(i);
        arrayList.add(-(iG + 1), j2Var);
        return j2Var;
    }

    public final int c(j2 j2Var) {
        int i = j2Var.a;
        return i < 0 ? i + n() : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.b((m() - this.h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            u(n());
            v(this.c.length - this.l, this.g);
            int i = this.k;
            j8.c0(this.c, i, this.l + i);
            z();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        ml0 ml0Var = this.f;
        f51 f51Var = this.a;
        f51Var.getClass();
        if (!f51Var.i) {
            k2.z("Unexpected writer close()");
            throw null;
        }
        f51Var.i = false;
        f51Var.d = iArr;
        f51Var.e = i2;
        f51Var.f = objArr;
        f51Var.g = i3;
        f51Var.k = arrayList;
        f51Var.l = map;
        f51Var.m = ml0Var;
    }

    public final int f(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int iD = wk0.d(i, iArr);
        return iD < 0 ? (this.c.length - this.l) + iD + 1 : iD;
    }

    public final int g(int i) {
        return i < this.k ? i : i + this.l;
    }

    public final void i() {
        vl0 vl0Var;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int iP = p(i3);
        int i4 = this.o;
        int i5 = i - i3;
        boolean zI = wk0.i(iP, this.b);
        a60 a60Var = this.r;
        if (z) {
            ml0 ml0Var = this.s;
            if (ml0Var != null && (vl0Var = (vl0) ml0Var.e(i3)) != null) {
                Object[] objArr = vl0Var.a;
                int i6 = vl0Var.b;
                for (int i7 = 0; i7 < i6; i7++) {
                    y(objArr[i7]);
                }
            }
            wk0.p(iP, i5, this.b);
            wk0.q(iP, i4, this.b);
            int iA = a60Var.a();
            if (zI) {
                i4 = 1;
            }
            this.o = iA + i4;
            int iX = x(i3, this.b);
            this.v = iX;
            int iN = iX < 0 ? n() : p(iX + 1);
            int iF = iN >= 0 ? f(iN, this.b) : 0;
            this.i = iF;
            this.j = iF;
            return;
        }
        if (i != i2) {
            hm.v("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.b;
        int i8 = iArr[(iP * 5) + 3];
        int iK = wk0.k(iP, iArr);
        wk0.p(iP, i5, this.b);
        wk0.q(iP, i4, this.b);
        int iA2 = this.p.a();
        this.u = (m() - this.h) - this.q.a();
        this.v = iA2;
        int iX2 = x(i3, this.b);
        int iA3 = a60Var.a();
        this.o = iA3;
        if (iX2 == iA2) {
            this.o = iA3 + (zI ? 0 : i4 - iK);
            return;
        }
        int i9 = i5 - i8;
        int i10 = zI ? 0 : i4 - iK;
        if (i9 != 0 || i10 != 0) {
            while (iX2 != 0 && iX2 != iA2 && (i10 != 0 || i9 != 0)) {
                int iP2 = p(iX2);
                if (i9 != 0) {
                    int[] iArr2 = this.b;
                    wk0.p(iP2, iArr2[(iP2 * 5) + 3] + i9, iArr2);
                }
                if (i10 != 0) {
                    int[] iArr3 = this.b;
                    wk0.q(iP2, wk0.k(iP2, iArr3) + i10, iArr3);
                }
                if (wk0.i(iP2, this.b)) {
                    i10 = 0;
                }
                iX2 = x(iX2, this.b);
            }
        }
        this.o += i10;
    }

    public final void j() {
        int i = this.n;
        if (!(i > 0)) {
            k2.A("Unbalanced begin/end insert");
            throw null;
        }
        int i2 = i - 1;
        this.n = i2;
        if (i2 == 0) {
            if (this.r.b == this.p.b) {
                this.u = (m() - this.h) - this.q.a();
            } else {
                hm.v("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            hm.v("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                hm.v("Started group at " + i + " must be a subgroup of the group at " + i2);
                throw null;
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            H();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void l(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((n() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(p(i3) * 5) + 2] = i;
            int i4 = this.b[(p(i3) * 5) + 3] + i3;
            l(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public final int m() {
        return this.b.length / 5;
    }

    public final int n() {
        return m() - this.h;
    }

    public final int o() {
        return this.c.length - this.l;
    }

    public final int p(int i) {
        return i < this.g ? i : i + this.h;
    }

    public final int q(int i) {
        return wk0.e(p(i), this.b);
    }

    public final void r(int i) {
        if (i > 0) {
            int i2 = this.t;
            u(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                j8.X(0, 0, i3 * 5, iArr, iArr2);
                j8.X((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int iH = h(i5 > 0 ? f(p(i2 + i), this.b) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = iH;
            }
            int i10 = this.m;
            if (i10 >= i3) {
                this.m = i10 + i;
            }
        }
    }

    public final void s(int i, int i2) {
        if (i > 0) {
            v(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                j8.Y(objArr, objArr2, 0, 0, i3);
                j8.Y(objArr, objArr2, i3 + i7, i4 + i3, length);
                this.c = objArr2;
                i4 = i7;
            }
            int i8 = this.j;
            if (i8 >= i3) {
                this.j = i8 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final void t(f51 f51Var, int i) {
        byte b = 0;
        byte b2 = 0;
        boolean z = false;
        hm.c0(this.n > 0);
        if (i == 0 && this.t == 0 && this.a.e == 0) {
            int[] iArr = f51Var.d;
            int i2 = iArr[(i * 5) + 3];
            int i3 = f51Var.e;
            if (i2 == i3) {
                int[] iArr2 = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                ml0 ml0Var = this.f;
                Object[] objArr2 = f51Var.f;
                int i4 = f51Var.g;
                HashMap map2 = f51Var.l;
                ml0 ml0Var2 = f51Var.m;
                this.b = iArr;
                this.c = objArr2;
                this.d = f51Var.k;
                this.g = i3;
                this.h = (iArr.length / 5) - i3;
                this.k = i4;
                this.l = objArr2.length - i4;
                this.m = i3;
                this.e = map2;
                this.f = ml0Var2;
                f51Var.d = iArr2;
                f51Var.e = b2 == true ? 1 : 0;
                f51Var.f = objArr;
                f51Var.g = b == true ? 1 : 0;
                f51Var.k = arrayList;
                f51Var.l = map;
                f51Var.m = ml0Var;
                return;
            }
        }
        h51 h51VarD = f51Var.d();
        try {
            hl0.i(h51VarD, i, this, true, true, false);
        } finally {
            h51VarD.e(z);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.t + " end=" + this.u + " size = " + n() + " gap=" + this.g + '-' + (this.g + this.h) + ')';
    }

    public final void u(int i) {
        j2 j2Var;
        int i2;
        j2 j2Var2;
        int i3;
        int i4;
        int i5 = this.h;
        int i6 = this.g;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iM = m() - this.h;
                if (i6 < i) {
                    for (int iJ = wk0.j(this.d, i6, iM); iJ < this.d.size() && (i3 = (j2Var2 = (j2) this.d.get(iJ)).a) < 0 && (i4 = i3 + iM) < i; iJ++) {
                        j2Var2.a = i4;
                    }
                } else {
                    for (int iJ2 = wk0.j(this.d, i, iM); iJ2 < this.d.size() && (i2 = (j2Var = (j2) this.d.get(iJ2)).a) >= 0; iJ2++) {
                        j2Var.a = -(iM - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    j8.X(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    j8.X(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iM2 = m();
            hm.c0(i6 < iM2);
            while (i6 < iM2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.b[i10];
                int iN = i11 > -2 ? i11 : (n() + i11) - (-2);
                if (iN >= i) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != i11) {
                    this.b[i10] = iN;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.g = i;
    }

    public final void v(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                j8.Y(objArr, objArr, i + i3, i, i4);
            } else {
                j8.Y(objArr, objArr, i4, i4 + i3, i + i3);
            }
        }
        int iMin = Math.min(i2 + 1, n());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iP = p(iMin);
                int iP2 = p(i5);
                int i6 = this.g;
                while (iP < iP2) {
                    int[] iArr = this.b;
                    int i7 = (iP * 5) + 4;
                    int i8 = iArr[i7];
                    if (i8 < 0) {
                        hm.v("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i7] = -((length - i8) + 1);
                    iP++;
                    if (iP == i6) {
                        iP += this.h;
                    }
                }
            } else {
                int iP3 = p(i5);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.b;
                    int i9 = (iP3 * 5) + 4;
                    int i10 = iArr2[i9];
                    if (i10 >= 0) {
                        hm.v("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i9] = i10 + length + 1;
                    iP3++;
                    if (iP3 == this.g) {
                        iP3 += this.h;
                    }
                }
            }
            this.m = iMin;
        }
        this.k = i;
    }

    public final Object w(int i) {
        int iP = p(i);
        if (wk0.i(iP, this.b)) {
            return this.c[g(f(iP, this.b))];
        }
        return null;
    }

    public final int x(int i, int[] iArr) {
        int iL = wk0.l(p(i), iArr);
        return iL > -2 ? iL : n() + iL + 2;
    }

    public final Object y(Object obj) {
        if (this.n > 0) {
            s(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[g(i)];
        int i2 = this.i;
        if (i2 <= this.j) {
            this.c[g(i2 - 1)] = obj;
            return obj2;
        }
        hm.v("Writing to an invalid slot");
        throw null;
    }

    public final void z() {
        boolean z;
        d1 d1Var = this.x;
        if (d1Var != null) {
            while (!((List) d1Var.e).isEmpty()) {
                int iB = d1Var.B();
                int iP = p(iB);
                int iQ = iB + 1;
                int iQ2 = q(iB) + iB;
                while (true) {
                    if (iQ >= iQ2) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (wk0.c(iP, this.b) != z) {
                    int[] iArr = this.b;
                    int i = (iP * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iX = x(iB, iArr);
                    if (iX >= 0) {
                        d1Var.q(iX);
                    }
                }
            }
        }
    }
}
