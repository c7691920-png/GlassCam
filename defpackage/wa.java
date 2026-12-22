package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class wa extends v {
    public final /* synthetic */ int f = 1;
    public final Object g;

    public wa(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.g = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.d;
                this.d = i + 1;
                return ((Object[]) this.g)[i];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.d++;
                return this.g;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i = this.d - 1;
                this.d = i;
                return ((Object[]) this.g)[i];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.d--;
                return this.g;
        }
    }

    public wa(int i, Object obj) {
        super(i, 1);
        this.g = obj;
    }
}
