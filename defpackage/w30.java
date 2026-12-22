package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class w30 implements ListIterator, e70 {
    public final /* synthetic */ int d;
    public int e;
    public int f;
    public int g;
    public final Object h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w30(y30 y30Var, int i, int i2) {
        this(y30Var, (i2 & 1) != 0 ? 0 : i, 0, y30Var.g);
        this.d = 0;
    }

    public void a() {
        if (((AbstractList) ((od0) this.h).h).modCount != this.g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.e;
                this.e = i + 1;
                od0 od0Var = (od0) this.h;
                od0Var.add(i, obj);
                this.f = -1;
                this.g = ((AbstractList) od0Var).modCount;
                return;
            case 2:
                b();
                int i2 = this.e;
                this.e = i2 + 1;
                pd0 pd0Var = (pd0) this.h;
                pd0Var.add(i2, obj);
                this.f = -1;
                this.g = ((AbstractList) pd0Var).modCount;
                return;
            default:
                c();
                int i3 = this.e + 1;
                n61 n61Var = (n61) this.h;
                n61Var.add(i3, obj);
                this.f = -1;
                this.e++;
                this.g = n61Var.e();
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((pd0) this.h)).modCount != this.g) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (((n61) this.h).e() != this.g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.d) {
            case 0:
                return this.e < this.g;
            case 1:
                return this.e < ((od0) this.h).f;
            case 2:
                return this.e < ((pd0) this.h).e;
            default:
                return this.e < ((n61) this.h).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.d) {
            case 0:
                return this.e > this.f;
            case 1:
                return this.e > 0;
            case 2:
                return this.e > 0;
            default:
                return this.e >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                Object[] objArr = ((y30) this.h).d;
                int i = this.e;
                this.e = i + 1;
                Object obj = objArr[i];
                g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (ok0) obj;
            case 1:
                a();
                int i2 = this.e;
                od0 od0Var = (od0) this.h;
                if (i2 >= od0Var.f) {
                    throw new NoSuchElementException();
                }
                this.e = i2 + 1;
                this.f = i2;
                return od0Var.d[od0Var.e + i2];
            case 2:
                b();
                int i3 = this.e;
                pd0 pd0Var = (pd0) this.h;
                if (i3 >= pd0Var.e) {
                    throw new NoSuchElementException();
                }
                this.e = i3 + 1;
                this.f = i3;
                return pd0Var.d[i3];
            default:
                c();
                int i4 = this.e + 1;
                this.f = i4;
                n61 n61Var = (n61) this.h;
                g60.o(i4, n61Var.size());
                Object obj2 = n61Var.get(i4);
                this.e = i4;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.d) {
            case 0:
                return this.e - this.f;
            case 1:
                return this.e;
            case 2:
                return this.e;
            default:
                return this.e + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.d) {
            case 0:
                Object[] objArr = ((y30) this.h).d;
                int i = this.e - 1;
                this.e = i;
                Object obj = objArr[i];
                g60.t(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (ok0) obj;
            case 1:
                a();
                int i2 = this.e;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.e = i3;
                this.f = i3;
                od0 od0Var = (od0) this.h;
                return od0Var.d[od0Var.e + i3];
            case 2:
                b();
                int i4 = this.e;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.e = i5;
                this.f = i5;
                return ((pd0) this.h).d[i5];
            default:
                c();
                int i6 = this.e;
                n61 n61Var = (n61) this.h;
                g60.o(i6, n61Var.size());
                int i7 = this.e;
                this.f = i7;
                Object obj2 = n61Var.get(i7);
                this.e--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.d) {
            case 0:
                return (this.e - this.f) - 1;
            case 1:
                return this.e - 1;
            case 2:
                return this.e - 1;
            default:
                return this.e;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.f;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                od0 od0Var = (od0) this.h;
                od0Var.b(i);
                this.e = this.f;
                this.f = -1;
                this.g = ((AbstractList) od0Var).modCount;
                return;
            case 2:
                b();
                int i2 = this.f;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                pd0 pd0Var = (pd0) this.h;
                pd0Var.b(i2);
                this.e = this.f;
                this.f = -1;
                this.g = ((AbstractList) pd0Var).modCount;
                return;
            default:
                c();
                int i3 = this.e;
                n61 n61Var = (n61) this.h;
                n61Var.remove(i3);
                this.e--;
                this.f = -1;
                this.g = n61Var.e();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.f;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((od0) this.h).set(i, obj);
                return;
            case 2:
                b();
                int i2 = this.f;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((pd0) this.h).set(i2, obj);
                return;
            default:
                c();
                int i3 = this.f;
                if (i3 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                n61 n61Var = (n61) this.h;
                n61Var.set(i3, obj);
                this.g = n61Var.e();
                return;
        }
    }

    public w30(y30 y30Var, int i, int i2, int i3) {
        this.d = 0;
        this.h = y30Var;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    public w30(pd0 pd0Var, int i) {
        this.d = 2;
        g60.v(pd0Var, "list");
        this.h = pd0Var;
        this.e = i;
        this.f = -1;
        this.g = ((AbstractList) pd0Var).modCount;
    }

    public w30(n61 n61Var, int i) {
        this.d = 3;
        this.h = n61Var;
        this.e = i - 1;
        this.f = -1;
        this.g = n61Var.e();
    }

    public w30(od0 od0Var, int i) {
        this.d = 1;
        g60.v(od0Var, "list");
        this.h = od0Var;
        this.e = i;
        this.f = -1;
        this.g = ((AbstractList) od0Var).modCount;
    }
}
