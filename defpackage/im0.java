package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class im0 implements List, g70 {
    public final lm0 d;

    public im0(lm0 lm0Var) {
        this.d = lm0Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.d.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        lm0 lm0Var = this.d;
        return lm0Var.e(lm0Var.f, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.d.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        lm0 lm0Var = this.d;
        lm0Var.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!lm0Var.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        k2.c(i, this);
        return this.d.d[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.d.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.d.k();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new km0(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        lm0 lm0Var = this.d;
        int i = lm0Var.f;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = lm0Var.d;
            while (!g60.p(obj, objArr[i2])) {
                i2--;
                if (i2 < 0) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new km0(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.d.m(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        lm0 lm0Var = this.d;
        lm0Var.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i = lm0Var.f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            lm0Var.m(it.next());
        }
        return i != lm0Var.f;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        lm0 lm0Var = this.d;
        int i = lm0Var.f;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(lm0Var.d[i2])) {
                lm0Var.n(i2);
            }
        }
        return i != lm0Var.f;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        k2.c(i, this);
        Object[] objArr = this.d.d;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d.f;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        k2.d(this, i, i2);
        return new jm0(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return wi0.e0(this);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.d.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new km0(i, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        k2.c(i, this);
        return this.d.n(i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return wi0.f0(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.d.e(i, collection);
    }
}
