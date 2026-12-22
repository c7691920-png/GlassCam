package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ds0 extends AbstractSet implements Set, i70 {
    public final /* synthetic */ int d;
    public final xr0 e;

    public /* synthetic */ ds0(int i, xr0 xr0Var) {
        this.d = i;
        this.e = xr0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.d) {
            case 0:
                this.e.clear();
                break;
            default:
                this.e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                Object key = entry.getKey();
                xr0 xr0Var = this.e;
                Object obj2 = xr0Var.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && xr0Var.containsKey(entry.getKey());
            default:
                return this.e.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.d) {
            case 0:
                return new es0(this.e);
            default:
                kd1[] kd1VarArr = new kd1[8];
                for (int i = 0; i < 8; i++) {
                    kd1VarArr[i] = new ld1(1);
                }
                return new fs0(this.e, kd1VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                return this.e.remove(entry.getKey(), entry.getValue());
            default:
                xr0 xr0Var = this.e;
                if (!xr0Var.containsKey(obj)) {
                    return false;
                }
                xr0Var.remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.d) {
            case 0:
                xr0 xr0Var = this.e;
                xr0Var.getClass();
                return xr0Var.h;
            default:
                xr0 xr0Var2 = this.e;
                xr0Var2.getClass();
                return xr0Var2.h;
        }
    }
}
