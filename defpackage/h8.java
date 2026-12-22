package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h8 extends e41 implements Map {
    public c8 g;
    public e8 h;
    public g8 i;

    @Override // java.util.Map
    public final Set entrySet() {
        c8 c8Var = this.g;
        if (c8Var != null) {
            return c8Var;
        }
        c8 c8Var2 = new c8(this);
        this.g = c8Var2;
        return c8Var2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f;
    }

    @Override // java.util.Map
    public final Set keySet() {
        e8 e8Var = this.h;
        if (e8Var != null) {
            return e8Var;
        }
        e8 e8Var2 = new e8(this);
        this.h = e8Var2;
        return e8Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f;
        int i = this.f;
        int[] iArr = this.d;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            g60.u(iArrCopyOf, "copyOf(this, newSize)");
            this.d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.e, size * 2);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            this.e = objArrCopyOf;
        }
        if (this.f != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        g8 g8Var = this.i;
        if (g8Var != null) {
            return g8Var;
        }
        g8 g8Var2 = new g8(this);
        this.i = g8Var2;
        return g8Var2;
    }
}
