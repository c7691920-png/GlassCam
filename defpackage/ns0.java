package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ns0 extends x implements Collection, f70 {
    public z d;
    public Object[] e;
    public Object[] f;
    public int g;
    public w4 h = new w4(24, false);
    public Object[] i;
    public Object[] j;
    public int k;

    public ns0(z zVar, Object[] objArr, Object[] objArr2, int i) {
        this.d = zVar;
        this.e = objArr;
        this.f = objArr2;
        this.g = i;
        this.i = objArr;
        this.j = objArr2;
        this.k = zVar.a();
    }

    public static void d(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object A(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.k - i;
        if (i4 == 1) {
            Object obj = this.j[0];
            q(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.j;
        Object obj2 = objArr2[i3];
        Object[] objArrK = k(objArr2);
        j8.Y(objArr2, objArrK, i3, i3 + 1, i4);
        objArrK[i4 - 1] = null;
        this.i = objArr;
        this.j = objArrK;
        this.k = (i + i4) - 1;
        this.g = i2;
        return obj2;
    }

    public final int B() {
        int i = this.k;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i, int i2, Object obj, d1 d1Var) {
        int iG = hl0.g(i2, i);
        Object[] objArrK = k(objArr);
        if (i != 0) {
            Object obj2 = objArrK[iG];
            g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK[iG] = C((Object[]) obj2, i - 5, i2, obj, d1Var);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        d1Var.e = objArrK[iG];
        objArrK[iG] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrM;
        if (i3 < 1) {
            k2.z("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            j8.Y(objArrK, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i3--;
                objArr2[i3] = objArrM;
            }
            int i7 = i2 - i6;
            j8.Y(objArrK, objArr3, 0, i7, i2);
            j8.Y(objArrK, objArrM, size + 1, i4, i7);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        d(objArrK, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            objArr2[i8] = objArrM2;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i = this.k;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // defpackage.x
    public final int a() {
        return this.k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        g60.x(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i >= iB) {
            h(this.i, i - iB, obj);
            return;
        }
        d1 d1Var = new d1(15, (Object) null);
        Object[] objArr = this.i;
        g60.s(objArr);
        h(g(objArr, this.g, i, obj, d1Var), 0, d1Var.e);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Object[] objArrM;
        g60.x(i, this.k);
        if (i == this.k) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.k - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.j;
            Object[] objArrK = k(objArr);
            j8.Y(objArr, objArrK, size2 + 1, i3, E());
            d(objArrK, i3, collection.iterator());
            this.j = objArrK;
            this.k = collection.size() + this.k;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + this.k;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= B()) {
            objArrM = m();
            D(collection, i, this.j, iE, objArr2, size, objArrM);
        } else if (size3 > iE) {
            int i4 = size3 - iE;
            objArrM = l(this.j, i4);
            f(collection, i, i4, objArr2, size, objArrM);
        } else {
            Object[] objArr3 = this.j;
            objArrM = m();
            int i5 = iE - size3;
            j8.Y(objArr3, objArrM, 0, i5, iE);
            int i6 = 32 - i5;
            Object[] objArrL = l(this.j, i6);
            int i7 = size - 1;
            objArr2[i7] = objArrL;
            f(collection, i, i6, objArr2, i7, objArrL);
        }
        this.i = s(this.i, i2, objArr2);
        this.j = objArrM;
        this.k = collection.size() + this.k;
        return true;
    }

    @Override // defpackage.x
    public final Object b(int i) {
        g60.r(i, a());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i >= iB) {
            return A(this.i, iB, this.g, i - iB);
        }
        d1 d1Var = new d1(15, this.j[0]);
        Object[] objArr = this.i;
        g60.s(objArr);
        A(z(objArr, this.g, i, d1Var), iB, this.g, 0);
        return d1Var.e;
    }

    public final z c() {
        z ms0Var;
        Object[] objArr = this.i;
        if (objArr == this.e && this.j == this.f) {
            ms0Var = this.d;
        } else {
            this.h = new w4(24, false);
            this.e = objArr;
            Object[] objArr2 = this.j;
            this.f = objArr2;
            if (objArr != null) {
                ms0Var = new ms0(objArr, objArr2, this.k, this.g);
            } else if (objArr2.length == 0) {
                ms0Var = i51.e;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.j, this.k);
                g60.u(objArrCopyOf, "copyOf(this, newSize)");
                ms0Var = new i51(objArrCopyOf);
            }
        }
        this.d = ms0Var;
        return ms0Var;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.i == null) {
            throw new IllegalStateException("root is null");
        }
        int i4 = i >> 5;
        v vVarJ = j(B() >> 5);
        int i5 = i3;
        Object[] objArrL = objArr2;
        while (vVarJ.d - 1 != i4) {
            Object[] objArr3 = (Object[]) vVarJ.previous();
            j8.Y(objArr3, objArrL, 0, 32 - i2, 32);
            objArrL = l(objArr3, i2);
            i5--;
            objArr[i5] = objArrL;
        }
        Object[] objArr4 = (Object[]) vVarJ.previous();
        int iB = i3 - (((B() >> 5) - 1) - i4);
        if (iB < i3) {
            objArr2 = objArr[iB];
            g60.s(objArr2);
        }
        D(collection, i, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] g(Object[] objArr, int i, int i2, Object obj, d1 d1Var) {
        Object obj2;
        int iG = hl0.g(i2, i);
        if (i == 0) {
            d1Var.e = objArr[31];
            Object[] objArrK = k(objArr);
            j8.Y(objArr, objArrK, iG + 1, iG, 31);
            objArrK[iG] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i3 = i - 5;
        Object obj3 = objArrK2[iG];
        g60.t(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iG] = g((Object[]) obj3, i3, i2, obj, d1Var);
        while (true) {
            iG++;
            if (iG >= 32 || (obj2 = objArrK2[iG]) == null) {
                break;
            }
            objArrK2[iG] = g((Object[]) obj2, i3, 0, d1Var.e, d1Var);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        g60.r(i, a());
        if (B() <= i) {
            objArr = this.j;
        } else {
            objArr = this.i;
            g60.s(objArr);
            for (int i2 = this.g; i2 > 0; i2 -= 5) {
                Object obj = objArr[hl0.g(i, i2)];
                g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    public final void h(Object[] objArr, int i, Object obj) {
        int iE = E();
        Object[] objArrK = k(this.j);
        if (iE < 32) {
            j8.Y(this.j, objArrK, i + 1, i, iE);
            objArrK[i] = obj;
            this.i = objArr;
            this.j = objArrK;
            this.k++;
            return;
        }
        Object[] objArr2 = this.j;
        Object obj2 = objArr2[31];
        j8.Y(objArr2, objArrK, i + 1, i, 31);
        objArrK[i] = obj;
        t(objArr, objArrK, n(obj2));
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final v j(int i) {
        Object[] objArr = this.i;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iB = B() >> 5;
        g60.x(i, iB);
        int i2 = this.g;
        return i2 == 0 ? new wa(i, objArr) : new id1(objArr, i, iB, i2 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        j8.a0(objArr, objArrM, 0, length, 6);
        return objArrM;
    }

    public final Object[] l(Object[] objArr, int i) {
        if (i(objArr)) {
            j8.Y(objArr, objArr, i, 0, 32 - i);
            return objArr;
        }
        Object[] objArrM = m();
        j8.Y(objArr, objArrM, i, 0, 32 - i);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g60.x(i, this.k);
        return new ps0(this, i);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.h;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.h;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i, int i2) {
        if (!(i2 >= 0)) {
            k2.z("shift should be positive");
            throw null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int iG = hl0.g(i, i2);
        Object obj = objArr[iG];
        g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objO = o((Object[]) obj, i, i2 - 5);
        if (iG < 31) {
            int i3 = iG + 1;
            if (objArr[i3] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrM = m();
                j8.Y(objArr, objArrM, 0, 0, i3);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iG]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iG] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i, int i2, d1 d1Var) {
        Object[] objArrP;
        int iG = hl0.g(i2 - 1, i);
        if (i == 5) {
            d1Var.e = objArr[iG];
            objArrP = null;
        } else {
            Object obj = objArr[iG];
            g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrP = p((Object[]) obj, i - 5, i2, d1Var);
        }
        if (objArrP == null && iG == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iG] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i, int i2) {
        Object obj = null;
        if (i2 == 0) {
            this.i = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.j = objArr;
            this.k = i;
            this.g = i2;
            return;
        }
        d1 d1Var = new d1(15, obj);
        g60.s(objArr);
        Object[] objArrP = p(objArr, i2, i, d1Var);
        g60.s(objArrP);
        Object obj2 = d1Var.e;
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.j = (Object[]) obj2;
        this.k = i;
        if (objArrP[1] == null) {
            this.i = (Object[]) objArrP[0];
            this.g = i2 - 5;
        } else {
            this.i = objArrP;
            this.g = i2;
        }
    }

    public final Object[] r(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            k2.z("invalid buffersIterator");
            throw null;
        }
        if (!(i2 >= 0)) {
            k2.z("negative shift");
            throw null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iG = hl0.g(i, i2);
        int i3 = i2 - 5;
        objArrK[iG] = r((Object[]) objArrK[iG], i, i3, it);
        while (true) {
            iG++;
            if (iG >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iG] = r((Object[]) objArrK[iG], 0, i3, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new y(1, collection));
    }

    public final Object[] s(Object[] objArr, int i, Object[][] objArr2) {
        r rVar = new r(1, objArr2);
        int i2 = i >> 5;
        int i3 = this.g;
        Object[] objArrR = i2 < (1 << i3) ? r(objArr, i, i3, rVar) : k(objArr);
        while (rVar.hasNext()) {
            this.g += 5;
            objArrR = n(objArrR);
            int i4 = this.g;
            r(objArrR, 1 << i4, i4, rVar);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        g60.r(i, a());
        if (B() > i) {
            d1 d1Var = new d1(15, (Object) null);
            Object[] objArr = this.i;
            g60.s(objArr);
            this.i = C(objArr, this.g, i, obj, d1Var);
            return d1Var.e;
        }
        Object[] objArrK = k(this.j);
        if (objArrK != this.j) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrK[i2];
        objArrK[i2] = obj;
        this.j = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.k;
        int i2 = i >> 5;
        int i3 = this.g;
        if (i2 > (1 << i3)) {
            this.i = u(this.g + 5, n(objArr), objArr2);
            this.j = objArr3;
            this.g += 5;
            this.k++;
            return;
        }
        if (objArr == null) {
            this.i = objArr2;
            this.j = objArr3;
            this.k = i + 1;
        } else {
            this.i = u(i3, objArr, objArr2);
            this.j = objArr3;
            this.k++;
        }
    }

    public final Object[] u(int i, Object[] objArr, Object[] objArr2) {
        int iG = hl0.g(a() - 1, i);
        Object[] objArrK = k(objArr);
        if (i == 5) {
            objArrK[iG] = objArr2;
        } else {
            objArrK[iG] = u(i - 5, (Object[]) objArrK[iG], objArr2);
        }
        return objArrK;
    }

    public final int v(ex exVar, Object[] objArr, int i, int i2, d1 d1Var, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = d1Var.e;
        g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) exVar.g(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i2 = 0;
                }
                objArrM[i2] = obj2;
                i2++;
            }
        }
        d1Var.e = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int w(ex exVar, Object[] objArr, int i, d1 d1Var) {
        Object[] objArrK = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) exVar.g(obj)).booleanValue()) {
                if (!z) {
                    objArrK = k(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrK[i2] = obj;
                i2++;
            }
        }
        d1Var.e = objArrK;
        return i2;
    }

    public final int x(ex exVar, int i, d1 d1Var) {
        int iW = w(exVar, this.j, i, d1Var);
        if (iW == i) {
            return i;
        }
        Object obj = d1Var.e;
        g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i, (Object) null);
        this.j = objArr;
        this.k -= i - iW;
        return iW;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    public final boolean y(ex exVar) {
        Object[] objArrR;
        int i;
        int iE = E();
        Object[] objArrO = null;
        d1 d1Var = new d1(15, objArrO);
        boolean z = false;
        if (this.i != null) {
            v vVarJ = j(0);
            int i2 = 32;
            int iW = 32;
            while (iW == 32 && vVarJ.hasNext()) {
                iW = w(exVar, (Object[]) vVarJ.next(), 32, d1Var);
            }
            if (iW == 32) {
                int iX = x(exVar, iE, d1Var);
                if (iX == 0) {
                    q(this.i, this.k, this.g);
                }
                if (iX != iE) {
                    z = true;
                }
            } else {
                int i3 = (vVarJ.d - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (vVarJ.hasNext()) {
                    iV = v(exVar, (Object[]) vVarJ.next(), 32, iV, d1Var, arrayList2, arrayList);
                    i3 = i3;
                    i2 = i2;
                }
                int i4 = i3;
                int iV2 = v(exVar, this.j, iE, iV, d1Var, arrayList2, arrayList);
                Object obj = d1Var.e;
                g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, i2, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrR = this.i;
                    g60.s(objArrR);
                } else {
                    objArrR = r(this.i, i4, this.g, arrayList.iterator());
                }
                int size = i4 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    k2.z("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.g = 0;
                } else {
                    int i5 = size - 1;
                    while (true) {
                        i = this.g;
                        if ((i5 >> i) != 0) {
                            break;
                        }
                        this.g = i - 5;
                        Object[] objArr2 = objArrR[0];
                        g60.t(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i5, i);
                }
                this.i = objArrO;
                this.j = objArr;
                this.k = size + iV2;
                z = true;
            }
        } else if (x(exVar, iE, d1Var) != iE) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] z(Object[] objArr, int i, int i2, d1 d1Var) {
        int iG = hl0.g(i2, i);
        if (i == 0) {
            Object obj = objArr[iG];
            Object[] objArrK = k(objArr);
            j8.Y(objArr, objArrK, iG, iG + 1, 32);
            objArrK[31] = d1Var.e;
            d1Var.e = obj;
            return objArrK;
        }
        int iG2 = objArr[31] == null ? hl0.g(B() - 1, i) : 31;
        Object[] objArrK2 = k(objArr);
        int i3 = i - 5;
        int i4 = iG + 1;
        if (i4 <= iG2) {
            while (true) {
                Object obj2 = objArrK2[iG2];
                g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrK2[iG2] = z((Object[]) obj2, i3, 0, d1Var);
                if (iG2 == i4) {
                    break;
                }
                iG2--;
            }
        }
        Object obj3 = objArrK2[iG];
        g60.t(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iG] = z((Object[]) obj3, i3, i2, d1Var);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.j);
            objArrK[iE] = obj;
            this.j = objArrK;
            this.k = a() + 1;
        } else {
            t(this.i, this.j, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.j);
            d(objArrK, iE, it);
            this.j = objArrK;
            this.k = collection.size() + this.k;
        } else {
            int size = ((collection.size() + iE) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrK2 = k(this.j);
            d(objArrK2, iE, it);
            objArr[0] = objArrK2;
            for (int i = 1; i < size; i++) {
                Object[] objArrM = m();
                d(objArrM, 0, it);
                objArr[i] = objArrM;
            }
            this.i = s(this.i, B(), objArr);
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            this.j = objArrM2;
            this.k = collection.size() + this.k;
        }
        return true;
    }
}
