package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d8 implements Iterator, e70 {
    public int d;
    public int e;
    public boolean f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public d8(int i) {
        this.d = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e < this.d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.e;
        switch (this.g) {
            case 0:
                objE = ((h8) this.h).e(i);
                break;
            case 1:
                objE = ((h8) this.h).h(i);
                break;
            default:
                objE = ((i8) this.h).e[i];
                break;
        }
        this.e++;
        this.f = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.e - 1;
        this.e = i;
        switch (this.g) {
            case 0:
                ((h8) this.h).f(i);
                break;
            case 1:
                ((h8) this.h).f(i);
                break;
            default:
                ((i8) this.h).a(i);
                break;
        }
        this.d--;
        this.f = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d8(i8 i8Var) {
        this(i8Var.f);
        this.g = 2;
        this.h = i8Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d8(h8 h8Var, int i) {
        this(h8Var.f);
        this.g = i;
        switch (i) {
            case 1:
                this.h = h8Var;
                this(h8Var.f);
                break;
            default:
                this.h = h8Var;
                break;
        }
    }
}
