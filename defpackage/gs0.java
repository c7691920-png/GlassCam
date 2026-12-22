package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gs0 extends AbstractCollection implements Collection, f70 {
    public final xr0 d;

    public gs0(xr0 xr0Var) {
        this.d = xr0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        kd1[] kd1VarArr = new kd1[8];
        for (int i = 0; i < 8; i++) {
            kd1VarArr[i] = new ld1(2);
        }
        return new fs0(this.d, kd1VarArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        xr0 xr0Var = this.d;
        xr0Var.getClass();
        return xr0Var.h;
    }
}
