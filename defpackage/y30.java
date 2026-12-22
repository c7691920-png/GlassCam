package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final class y30 implements List, e70 {
    public int g;
    public Object[] d = new Object[16];
    public long[] e = new long[16];
    public int f = -1;
    public boolean h = true;

    public final long a() {
        long jF = vi1.f(Float.POSITIVE_INFINITY, false);
        int i = this.f + 1;
        int iZ = mg.Z(this);
        if (i <= iZ) {
            while (true) {
                long j = this.e[i];
                if (vi1.l(j, jF) < 0) {
                    jF = j;
                }
                if (Float.intBitsToFloat((int) (jF >> 32)) < 0.0f && ((int) (4294967295L & jF)) != 0) {
                    return jF;
                }
                if (i != iZ) {
                    i++;
                }
            }
        }
        return jF;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(ok0 ok0Var, float f, boolean z, cx cxVar) {
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        Object[] objArr = this.d;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            this.d = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.e, length);
            g60.u(jArrCopyOf, "copyOf(this, newSize)");
            this.e = jArrCopyOf;
        }
        Object[] objArr2 = this.d;
        int i3 = this.f;
        objArr2[i3] = ok0Var;
        this.e[i3] = vi1.f(f, z);
        c();
        cxVar.a();
        this.f = i;
    }

    public final void c() {
        int i = this.f + 1;
        int iZ = mg.Z(this);
        if (i <= iZ) {
            while (true) {
                this.d[i] = null;
                if (i == iZ) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.g = this.f + 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f = -1;
        c();
        this.h = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof ok0) && indexOf((ok0) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((ok0) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object obj = this.d[i];
        g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (ok0) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof ok0)) {
            return -1;
        }
        ok0 ok0Var = (ok0) obj;
        int iZ = mg.Z(this);
        if (iZ < 0) {
            return -1;
        }
        int i = 0;
        while (!g60.p(this.d[i], ok0Var)) {
            if (i == iZ) {
                return -1;
            }
            i++;
        }
        return i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new w30(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof ok0)) {
            return -1;
        }
        ok0 ok0Var = (ok0) obj;
        for (int iZ = mg.Z(this); -1 < iZ; iZ--) {
            if (g60.p(this.d[iZ], ok0Var)) {
                return iZ;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new w30(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.g;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new x30(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return wi0.e0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new w30(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return wi0.f0(this, objArr);
    }
}
