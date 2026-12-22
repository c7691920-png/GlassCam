package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class n61 implements u71, List, RandomAccess, g70 {
    public m61 d;

    public n61() {
        i51 i51Var = i51.e;
        m61 m61Var = new m61(i51Var);
        if (x51.a.g() != null) {
            m61 m61Var2 = new m61(i51Var);
            m61Var2.a = 1;
            m61Var.b = m61Var2;
        }
        this.d = m61Var;
    }

    @Override // defpackage.u71
    public final w71 a() {
        return this.d;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.g60.l
            monitor-enter(r0)
            m61 r1 = r9.d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r2)     // Catch: java.lang.Throwable -> L5c
            w71 r1 = defpackage.x51.i(r1)     // Catch: java.lang.Throwable -> L5c
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.d     // Catch: java.lang.Throwable -> L5c
            z r1 = r1.c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            defpackage.g60.s(r1)
            z r3 = r1.c(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            m61 r1 = r9.d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r5)
            java.lang.Object r5 = defpackage.x51.b
            monitor-enter(r5)
            r51 r6 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L56
            w71 r1 = defpackage.x51.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            defpackage.x51.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n61.add(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return f(new g1(i, collection));
    }

    @Override // defpackage.u71
    public final void b(w71 w71Var) {
        w71Var.b = this.d;
        this.d = (m61) w71Var;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        r51 r51VarK;
        m61 m61Var = this.d;
        g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (x51.b) {
            r51VarK = x51.k();
            m61 m61Var2 = (m61) x51.w(m61Var, this, r51VarK);
            synchronized (g60.l) {
                m61Var2.c = i51.e;
                m61Var2.d++;
                m61Var2.e++;
            }
        }
        x51.n(r51VarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return d().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return d().c.containsAll(collection);
    }

    public final m61 d() {
        m61 m61Var = this.d;
        g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (m61) x51.t(m61Var, this);
    }

    public final int e() {
        m61 m61Var = this.d;
        g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((m61) x51.i(m61Var)).e;
    }

    public final boolean f(ex exVar) {
        int i;
        z zVar;
        Object objG;
        r51 r51VarK;
        boolean z;
        do {
            Object obj = g60.l;
            synchronized (obj) {
                m61 m61Var = this.d;
                g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                m61 m61Var2 = (m61) x51.i(m61Var);
                i = m61Var2.d;
                zVar = m61Var2.c;
            }
            g60.s(zVar);
            ns0 ns0VarE = zVar.e();
            objG = exVar.g(ns0VarE);
            z zVarC = ns0VarE.c();
            if (g60.p(zVarC, zVar)) {
                break;
            }
            m61 m61Var3 = this.d;
            g60.t(m61Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (x51.b) {
                r51VarK = x51.k();
                m61 m61Var4 = (m61) x51.w(m61Var3, this, r51VarK);
                synchronized (obj) {
                    int i2 = m61Var4.d;
                    if (i2 == i) {
                        m61Var4.c = zVarC;
                        m61Var4.d = i2 + 1;
                        z = true;
                        m61Var4.e++;
                    } else {
                        z = false;
                    }
                }
            }
            x51.n(r51VarK, this);
        } while (!z);
        return ((Boolean) objG).booleanValue();
    }

    @Override // java.util.List
    public final Object get(int i) {
        return d().c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return d().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return d().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return d().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new w30(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        z zVar;
        r51 r51VarK;
        boolean z;
        Object obj = get(i);
        do {
            Object obj2 = g60.l;
            synchronized (obj2) {
                m61 m61Var = this.d;
                g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                m61 m61Var2 = (m61) x51.i(m61Var);
                i2 = m61Var2.d;
                zVar = m61Var2.c;
            }
            g60.s(zVar);
            z zVarG = zVar.g(i);
            if (g60.p(zVarG, zVar)) {
                break;
            }
            m61 m61Var3 = this.d;
            g60.t(m61Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (x51.b) {
                r51VarK = x51.k();
                m61 m61Var4 = (m61) x51.w(m61Var3, this, r51VarK);
                synchronized (obj2) {
                    int i3 = m61Var4.d;
                    if (i3 == i2) {
                        m61Var4.c = zVarG;
                        z = true;
                        m61Var4.e++;
                        m61Var4.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            x51.n(r51VarK, this);
        } while (!z);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005c */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.g60.l
            monitor-enter(r0)
            m61 r1 = r9.d     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r2)     // Catch: java.lang.Throwable -> L62
            w71 r1 = defpackage.x51.i(r1)     // Catch: java.lang.Throwable -> L62
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.d     // Catch: java.lang.Throwable -> L62
            z r1 = r1.c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            defpackage.g60.s(r1)
            y r3 = new y
            r4 = 0
            r3.<init>(r4, r10)
            z r3 = r1.f(r3)
            boolean r1 = defpackage.g60.p(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            m61 r1 = r9.d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r5)
            java.lang.Object r5 = defpackage.x51.b
            monitor-enter(r5)
            r51 r6 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L5c
            w71 r1 = defpackage.x51.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r10 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            defpackage.x51.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r10 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r10     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r10
        L62:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n61.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return f(new y(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        z zVar;
        r51 r51VarK;
        boolean z;
        Object obj2 = get(i);
        do {
            Object obj3 = g60.l;
            synchronized (obj3) {
                m61 m61Var = this.d;
                g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                m61 m61Var2 = (m61) x51.i(m61Var);
                i2 = m61Var2.d;
                zVar = m61Var2.c;
            }
            g60.s(zVar);
            z zVarH = zVar.h(i, obj);
            if (zVarH.equals(zVar)) {
                break;
            }
            m61 m61Var3 = this.d;
            g60.t(m61Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (x51.b) {
                r51VarK = x51.k();
                m61 m61Var4 = (m61) x51.w(m61Var3, this, r51VarK);
                synchronized (obj3) {
                    int i3 = m61Var4.d;
                    if (i3 == i2) {
                        m61Var4.c = zVarH;
                        m61Var4.d = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            x51.n(r51VarK, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return d().c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new n81(this, i, i2);
        }
        k2.z("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return wi0.e0(this);
    }

    public final String toString() {
        m61 m61Var = this.d;
        g60.t(m61Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((m61) x51.i(m61Var)).c + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.g60.l
            monitor-enter(r0)
            m61 r1 = r9.d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r2)     // Catch: java.lang.Throwable -> L5c
            w71 r1 = defpackage.x51.i(r1)     // Catch: java.lang.Throwable -> L5c
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.d     // Catch: java.lang.Throwable -> L5c
            z r1 = r1.c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            defpackage.g60.s(r1)
            z r3 = r1.d(r10)
            boolean r1 = defpackage.g60.p(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            m61 r1 = r9.d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r5)
            java.lang.Object r5 = defpackage.x51.b
            monitor-enter(r5)
            r51 r6 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L56
            w71 r1 = defpackage.x51.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            defpackage.x51.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n61.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new w30(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return wi0.f0(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.g60.l
            monitor-enter(r0)
            m61 r1 = r7.d     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r2)     // Catch: java.lang.Throwable -> L5a
            w71 r1 = defpackage.x51.i(r1)     // Catch: java.lang.Throwable -> L5a
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.d     // Catch: java.lang.Throwable -> L5a
            z r1 = r1.c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            defpackage.g60.s(r1)
            z r3 = r1.b(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            m61 r1 = r7.d
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r4)
            java.lang.Object r4 = defpackage.x51.b
            monitor-enter(r4)
            r51 r5 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L54
            w71 r1 = defpackage.x51.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            defpackage.x51.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n61.add(int, java.lang.Object):void");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005f */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean remove(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = defpackage.g60.l
            monitor-enter(r0)
            m61 r1 = r9.d     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r2)     // Catch: java.lang.Throwable -> L65
            w71 r1 = defpackage.x51.i(r1)     // Catch: java.lang.Throwable -> L65
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.d     // Catch: java.lang.Throwable -> L65
            z r1 = r1.c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            defpackage.g60.s(r1)
            int r3 = r1.indexOf(r10)
            r4 = -1
            if (r3 == r4) goto L24
            z r3 = r1.g(r3)
            goto L25
        L24:
            r3 = r1
        L25:
            boolean r1 = defpackage.g60.p(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2d
            goto L5e
        L2d:
            m61 r1 = r9.d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            defpackage.g60.t(r1, r5)
            java.lang.Object r5 = defpackage.x51.b
            monitor-enter(r5)
            r51 r6 = defpackage.x51.k()     // Catch: java.lang.Throwable -> L5f
            w71 r1 = defpackage.x51.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5f
            m61 r1 = (defpackage.m61) r1     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5f
            int r7 = r1.d     // Catch: java.lang.Throwable -> L54
            r8 = 1
            if (r7 != r2) goto L56
            r1.c = r3     // Catch: java.lang.Throwable -> L54
            int r2 = r1.e     // Catch: java.lang.Throwable -> L54
            int r2 = r2 + r8
            r1.e = r2     // Catch: java.lang.Throwable -> L54
            int r7 = r7 + 1
            r1.d = r7     // Catch: java.lang.Throwable -> L54
            r4 = r8
            goto L56
        L54:
            r10 = move-exception
            goto L61
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)
            defpackage.x51.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5e:
            return r4
        L5f:
            r10 = move-exception
            goto L63
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r10     // Catch: java.lang.Throwable -> L5f
        L63:
            monitor-exit(r5)
            throw r10
        L65:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n61.remove(java.lang.Object):boolean");
    }
}
