package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class ps0 extends v {
    public final ns0 f;
    public int g;
    public id1 h;
    public int i;

    public ps0(ns0 ns0Var, int i) {
        super(i, ns0Var.a());
        this.f = ns0Var;
        this.g = ns0Var.e();
        this.i = -1;
        b();
    }

    public final void a() {
        if (this.g != this.f.e()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.v, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.d;
        ns0 ns0Var = this.f;
        ns0Var.add(i, obj);
        this.d++;
        this.e = ns0Var.a();
        this.g = ns0Var.e();
        this.i = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        ns0 ns0Var = this.f;
        Object[] objArr = ns0Var.i;
        if (objArr == null) {
            this.h = null;
            return;
        }
        int i = (ns0Var.k - 1) & (-32);
        int i2 = this.d;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (ns0Var.g / 5) + 1;
        id1 id1Var = this.h;
        if (id1Var == null) {
            this.h = new id1(objArr, i2, i, i3);
            return;
        }
        id1Var.d = i2;
        id1Var.e = i;
        id1Var.f = i3;
        if (id1Var.g.length < i3) {
            id1Var.g = new Object[i3];
        }
        id1Var.g[0] = objArr;
        ?? r6 = i2 == i ? 1 : 0;
        id1Var.h = r6;
        id1Var.b(i2 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.d;
        this.i = i;
        id1 id1Var = this.h;
        ns0 ns0Var = this.f;
        if (id1Var == null) {
            Object[] objArr = ns0Var.j;
            this.d = i + 1;
            return objArr[i];
        }
        if (id1Var.hasNext()) {
            this.d++;
            return id1Var.next();
        }
        Object[] objArr2 = ns0Var.j;
        int i2 = this.d;
        this.d = i2 + 1;
        return objArr2[i2 - id1Var.e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.d;
        this.i = i - 1;
        id1 id1Var = this.h;
        ns0 ns0Var = this.f;
        if (id1Var == null) {
            Object[] objArr = ns0Var.j;
            int i2 = i - 1;
            this.d = i2;
            return objArr[i2];
        }
        int i3 = id1Var.e;
        if (i <= i3) {
            this.d = i - 1;
            return id1Var.previous();
        }
        Object[] objArr2 = ns0Var.j;
        int i4 = i - 1;
        this.d = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.v, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.i;
        if (i == -1) {
            throw new IllegalStateException();
        }
        ns0 ns0Var = this.f;
        ns0Var.b(i);
        int i2 = this.i;
        if (i2 < this.d) {
            this.d = i2;
        }
        this.e = ns0Var.a();
        this.g = ns0Var.e();
        this.i = -1;
        b();
    }

    @Override // defpackage.v, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.i;
        if (i == -1) {
            throw new IllegalStateException();
        }
        ns0 ns0Var = this.f;
        ns0Var.set(i, obj);
        this.g = ns0Var.e();
        b();
    }
}
