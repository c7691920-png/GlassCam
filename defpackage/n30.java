package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n30 implements Iterator, e70 {
    public final /* synthetic */ int d = 0;
    public final f51 e;
    public final int f;
    public int g;
    public int h;

    public n30(f51 f51Var, int i, int i2) {
        this.e = f51Var;
        this.f = i2;
        this.g = i;
        this.h = f51Var.j;
        if (f51Var.i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.d) {
            case 0:
                return this.g < this.f;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                f51 f51Var = this.e;
                int i = f51Var.j;
                int i2 = this.h;
                if (i != i2) {
                    throw new ConcurrentModificationException();
                }
                int i3 = this.g;
                this.g = wk0.e(i3, f51Var.d) + i3;
                return new g51(f51Var, i3, i2);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n30(f51 f51Var, int i, o30 o30Var, k2 k2Var) {
        this.e = f51Var;
        this.f = i;
        this.g = f51Var.j;
    }
}
