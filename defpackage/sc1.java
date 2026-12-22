package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class sc1 implements Iterator, e70 {
    public final Iterator d;
    public final /* synthetic */ fu e;

    public sc1(fu fuVar) {
        this.e = fuVar;
        this.d = ((q21) fuVar.b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [ex, s70] */
    @Override // java.util.Iterator
    public final Object next() {
        return ((s70) this.e.c).g(this.d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
