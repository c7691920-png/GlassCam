package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class m81 implements ListIterator, e70 {
    public final /* synthetic */ yv0 d;
    public final /* synthetic */ n81 e;

    public m81(yv0 yv0Var, n81 n81Var) {
        this.d = yv0Var;
        this.e = n81Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.d.d < this.e.g - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.d.d >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        yv0 yv0Var = this.d;
        int i = yv0Var.d + 1;
        n81 n81Var = this.e;
        g60.o(i, n81Var.g);
        yv0Var.d = i;
        return n81Var.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.d.d + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        yv0 yv0Var = this.d;
        int i = yv0Var.d;
        n81 n81Var = this.e;
        g60.o(i, n81Var.g);
        yv0Var.d = i - 1;
        return n81Var.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.d.d;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
