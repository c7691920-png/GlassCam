package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class od0 extends x implements RandomAccess, Serializable {
    public Object[] d;
    public final int e;
    public int f;
    public final od0 g;
    public final pd0 h;

    public od0(Object[] objArr, int i, int i2, od0 od0Var, pd0 pd0Var) {
        g60.v(objArr, "backing");
        g60.v(pd0Var, "root");
        this.d = objArr;
        this.e = i;
        this.f = i2;
        this.g = od0Var;
        this.h = pd0Var;
        ((AbstractList) this).modCount = ((AbstractList) pd0Var).modCount;
    }

    @Override // defpackage.x
    public final int a() {
        f();
        return this.f;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.e + this.f, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g60.v(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.e + this.f, collection, size);
        return size > 0;
    }

    @Override // defpackage.x
    public final Object b(int i) {
        g();
        f();
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
        }
        return h(this.e + i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.e, this.f);
    }

    public final void d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        pd0 pd0Var = this.h;
        od0 od0Var = this.g;
        if (od0Var != null) {
            od0Var.d(i, collection, i2);
        } else {
            pd0 pd0Var2 = pd0.g;
            pd0Var.d(i, collection, i2);
        }
        this.d = pd0Var.d;
        this.f += i2;
    }

    public final void e(int i, Object obj) {
        ((AbstractList) this).modCount++;
        pd0 pd0Var = this.h;
        od0 od0Var = this.g;
        if (od0Var != null) {
            od0Var.e(i, obj);
        } else {
            pd0 pd0Var2 = pd0.g;
            pd0Var.e(i, obj);
        }
        this.d = pd0Var.d;
        this.f++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj != this) {
            if (obj instanceof List) {
                if (f60.g(this.d, this.e, this.f, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        if (((AbstractList) this.h).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.h.f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        f();
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
        }
        return this.d[this.e + i];
    }

    public final Object h(int i) {
        Object objH;
        ((AbstractList) this).modCount++;
        od0 od0Var = this.g;
        if (od0Var != null) {
            objH = od0Var.h(i);
        } else {
            pd0 pd0Var = pd0.g;
            objH = this.h.h(i);
        }
        this.f--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.d;
        int i = this.f;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.e + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        od0 od0Var = this.g;
        if (od0Var != null) {
            od0Var.i(i, i2);
        } else {
            pd0 pd0Var = pd0.g;
            this.h.i(i, i2);
        }
        this.f -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i = 0; i < this.f; i++) {
            if (g60.p(this.d[this.e + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i, int i2, Collection collection, boolean z) {
        int iJ;
        od0 od0Var = this.g;
        if (od0Var != null) {
            iJ = od0Var.j(i, i2, collection, z);
        } else {
            pd0 pd0Var = pd0.g;
            iJ = this.h.j(i, i2, collection, z);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i = this.f - 1; i >= 0; i--) {
            if (g60.p(this.d[this.e + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        g60.v(collection, "elements");
        g();
        f();
        return j(this.e, this.f, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        g60.v(collection, "elements");
        g();
        f();
        return j(this.e, this.f, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        g();
        f();
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
        }
        Object[] objArr = this.d;
        int i3 = this.e;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        yi0.f(i, i2, this.f);
        return new od0(this.d, this.e + i, i2 - i, this, this.h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        g60.v(objArr, "array");
        f();
        int length = objArr.length;
        int i = this.f;
        int i2 = this.e;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.d, i2, i + i2, objArr.getClass());
            g60.u(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        j8.Y(this.d, objArr, 0, i2, i + i2);
        int i3 = this.f;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return f60.h(this.d, this.e, this.f, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        f();
        int i2 = this.f;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
        }
        return new w30(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        g();
        f();
        int i2 = this.f;
        if (i >= 0 && i <= i2) {
            e(this.e + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        g60.v(collection, "elements");
        g();
        f();
        int i2 = this.f;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            d(this.e + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(z1.n("index: ", i, ", size: ", i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.d;
        int i = this.f;
        int i2 = this.e;
        return j8.b0(objArr, i2, i + i2);
    }
}
