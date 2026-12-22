package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class r20 implements Iterator, e70 {
    public final /* synthetic */ int d;
    public int e;
    public Object f;
    public final Object g;

    public r20(Object obj, Map map) {
        this.d = 2;
        this.f = obj;
        this.g = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ex, java.lang.Object] */
    public void a() {
        Object objG;
        int i = this.e;
        fu fuVar = (fu) this.g;
        if (i == -2) {
            objG = ((u21) fuVar.b).e;
        } else {
            ?? r0 = fuVar.c;
            Object obj = this.f;
            g60.s(obj);
            objG = r0.g(obj);
        }
        this.f = objG;
        this.e = objG == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.d) {
            case 0:
                if (this.e < 0) {
                    a();
                }
                return this.e == 1;
            case 1:
                return ((r21) this.f).hasNext();
            default:
                return this.e < ((Map) this.g).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                if (this.e < 0) {
                    a();
                }
                if (this.e == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f;
                g60.t(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.e = -1;
                return obj;
            case 1:
                return ((r21) this.f).next();
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f;
                this.e++;
                Object obj3 = ((Map) this.g).get(obj2);
                if (obj3 != null) {
                    this.f = ((fc0) obj3).b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.e;
                if (i != -1) {
                    ((em0) this.g).k(i);
                    this.e = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r20(fu fuVar) {
        this.d = 0;
        this.g = fuVar;
        this.e = -2;
    }

    public r20(em0 em0Var) {
        this.d = 1;
        this.g = em0Var;
        this.e = -1;
        this.f = en0.r(new cm0(em0Var, this, null));
    }
}
