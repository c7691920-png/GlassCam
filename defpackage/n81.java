package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class n81 implements List, g70 {
    public final n61 d;
    public final int e;
    public int f;
    public int g;

    public n81(n61 n61Var, int i, int i2) {
        this.d = n61Var;
        this.e = i;
        this.f = n61Var.e();
        this.g = i2 - i;
    }

    public final void a() {
        if (this.d.e() != this.f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.e + this.g;
        n61 n61Var = this.d;
        n61Var.add(i, obj);
        this.g++;
        this.f = n61Var.e();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.g, collection);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0070 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void clear() {
        /*
            r11 = this;
            int r0 = r11.g
            if (r0 <= 0) goto L84
            r11.a()
            n61 r0 = r11.d
            int r1 = r11.e
            int r2 = r11.g
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = defpackage.g60.l
            monitor-enter(r3)
            m61 r4 = r0.d     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r4, r5)     // Catch: java.lang.Throwable -> L81
            w71 r4 = defpackage.x51.i(r4)     // Catch: java.lang.Throwable -> L81
            m61 r4 = (defpackage.m61) r4     // Catch: java.lang.Throwable -> L81
            int r5 = r4.d     // Catch: java.lang.Throwable -> L81
            z r4 = r4.c     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)
            defpackage.g60.s(r4)
            ns0 r6 = r4.e()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            z r6 = r6.c()
            boolean r4 = defpackage.g60.p(r6, r4)
            r7 = 0
            if (r4 != 0) goto L76
            m61 r4 = r0.d
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r4, r8)
            java.lang.Object r8 = defpackage.x51.b
            monitor-enter(r8)
            r51 r9 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L70
            w71 r4 = defpackage.x51.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L70
            m61 r4 = (defpackage.m61) r4     // Catch: java.lang.Throwable -> L70
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L70
            int r10 = r4.d     // Catch: java.lang.Throwable -> L65
            if (r10 != r5) goto L67
            r4.c = r6     // Catch: java.lang.Throwable -> L65
            int r10 = r10 + 1
            r4.d = r10     // Catch: java.lang.Throwable -> L65
            int r5 = r4.e     // Catch: java.lang.Throwable -> L65
            r6 = 1
            int r5 = r5 + r6
            r4.e = r5     // Catch: java.lang.Throwable -> L65
            goto L68
        L65:
            r0 = move-exception
            goto L72
        L67:
            r6 = r7
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r8)
            defpackage.x51.n(r9, r0)
            if (r6 == 0) goto L11
            goto L76
        L70:
            r0 = move-exception
            goto L74
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L70
        L74:
            monitor-exit(r8)
            throw r0
        L76:
            r11.g = r7
            n61 r0 = r11.d
            int r0 = r0.e()
            r11.f = r0
            goto L84
        L81:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n81.clear():void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final Object get(int i) {
        a();
        g60.o(i, this.g);
        return this.d.get(this.e + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i = this.g;
        int i2 = this.e;
        Iterator it = vn0.x(i2, i + i2).iterator();
        while (it.hasNext()) {
            int iA = ((u50) it).a();
            if (g60.p(obj, this.d.get(iA))) {
                return iA - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.g;
        int i2 = this.e;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (g60.p(obj, this.d.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.a()
            n61 r0 = r13.d
            int r1 = r13.e
            int r2 = r13.g
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = defpackage.g60.l
            monitor-enter(r4)
            m61 r5 = r0.d     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r5, r6)     // Catch: java.lang.Throwable -> L8d
            w71 r5 = defpackage.x51.i(r5)     // Catch: java.lang.Throwable -> L8d
            m61 r5 = (defpackage.m61) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.d     // Catch: java.lang.Throwable -> L8d
            z r5 = r5.c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            defpackage.g60.s(r5)
            ns0 r7 = r5.e()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            z r7 = r7.c()
            boolean r5 = defpackage.g60.p(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            m61 r5 = r0.d
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r5, r10)
            java.lang.Object r10 = defpackage.x51.b
            monitor-enter(r10)
            r51 r11 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L6e
            w71 r5 = defpackage.x51.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            m61 r5 = (defpackage.m61) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r14 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            defpackage.x51.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r14 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r14     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r14
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            n61 r14 = r13.d
            int r14 = r14.e()
            r13.f = r14
            int r14 = r13.g
            int r14 = r14 - r3
            r13.g = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n81.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        g60.o(i, this.g);
        a();
        int i2 = i + this.e;
        n61 n61Var = this.d;
        Object obj2 = n61Var.set(i2, obj);
        this.f = n61Var.e();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.g;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= this.g)) {
            k2.z("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i3 = this.e;
        return new n81(this.d, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return wi0.e0(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        yv0 yv0Var = new yv0();
        yv0Var.d = i - 1;
        return new m81(yv0Var, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return wi0.f0(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.e;
        n61 n61Var = this.d;
        boolean zAddAll = n61Var.addAll(i2, collection);
        if (zAddAll) {
            this.g = collection.size() + this.g;
            this.f = n61Var.e();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.e + i;
        n61 n61Var = this.d;
        Object objRemove = n61Var.remove(i2);
        this.g--;
        this.f = n61Var.e();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.e + i;
        n61 n61Var = this.d;
        n61Var.add(i2, obj);
        this.g++;
        this.f = n61Var.e();
    }
}
