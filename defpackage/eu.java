package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class eu implements Iterator, e70 {
    public final Iterator d;
    public int e = -1;
    public Object f;
    public final /* synthetic */ fu g;

    public eu(fu fuVar) {
        this.g = fuVar;
        this.d = new sc1((fu) fuVar.b);
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.d;
            if (!it.hasNext()) {
                this.e = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((kb) this.g.c).g(next)).booleanValue());
        this.f = next;
        this.e = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e == -1) {
            a();
        }
        return this.e == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.e == -1) {
            a();
        }
        if (this.e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f;
        this.f = null;
        this.e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
