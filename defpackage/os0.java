package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class os0 extends v {
    public final Object[] f;
    public final id1 g;

    public os0(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        super(i, i2);
        this.f = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.g = new id1(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        id1 id1Var = this.g;
        if (id1Var.hasNext()) {
            this.d++;
            return id1Var.next();
        }
        int i = this.d;
        this.d = i + 1;
        return this.f[i - id1Var.e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.d;
        id1 id1Var = this.g;
        int i2 = id1Var.e;
        if (i <= i2) {
            this.d = i - 1;
            return id1Var.previous();
        }
        int i3 = i - 1;
        this.d = i3;
        return this.f[i3 - i2];
    }
}
