package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class r implements Iterator, e70 {
    public final /* synthetic */ int d;
    public int e;
    public final Object f;

    public /* synthetic */ r(int i, Object obj) {
        this.d = i;
        this.f = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.d) {
            case 0:
                return this.e < ((u) this.f).a();
            default:
                return this.e < ((Object[]) this.f).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.e;
                this.e = i + 1;
                return ((u) this.f).get(i);
            default:
                try {
                    Object[] objArr = (Object[]) this.f;
                    int i2 = this.e;
                    this.e = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.e--;
                    throw new NoSuchElementException(e.getMessage());
                }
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
}
