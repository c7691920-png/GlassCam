package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends u implements List, Collection, e70 {
    public abstract z b(int i, Object obj);

    public abstract z c(Object obj);

    @Override // defpackage.m, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.m, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public z d(Collection collection) {
        ns0 ns0VarE = e();
        ns0VarE.addAll(collection);
        return ns0VarE.c();
    }

    public abstract ns0 e();

    public abstract z f(y yVar);

    public abstract z g(int i);

    public abstract z h(int i, Object obj);

    @Override // defpackage.u, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.u, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.u, java.util.List
    public final List subList(int i, int i2) {
        return new q40(this, i, i2);
    }
}
