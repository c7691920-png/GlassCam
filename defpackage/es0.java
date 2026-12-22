package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class es0 implements Iterator, e70 {
    public final cs0 d;

    public es0(xr0 xr0Var) {
        kd1[] kd1VarArr = new kd1[8];
        for (int i = 0; i < 8; i++) {
            kd1VarArr[i] = new md1(this);
        }
        this.d = new cs0(xr0Var, kd1VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
    }
}
