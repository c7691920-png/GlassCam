package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class kr {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public Object f;
    public Object g;

    public kr() {
        this.a = 1;
        this.e = new it0(18);
        this.f = new HashMap(0, 0.75f);
        this.g = new LinkedHashSet();
    }

    public Object a(Object obj) {
        synchronized (((it0) this.e)) {
            Object obj2 = ((HashMap) this.f).get(obj);
            if (obj2 == null) {
                this.d++;
                return null;
            }
            ((LinkedHashSet) this.g).remove(obj);
            ((LinkedHashSet) this.g).add(obj);
            this.c++;
            return obj2;
        }
    }

    public Object b(Object obj, Object obj2) {
        Object objPut;
        Object next;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((it0) this.e)) {
            try {
                this.b = f() + 1;
                objPut = ((HashMap) this.f).put(obj, obj2);
                if (objPut != null) {
                    this.b = f() - 1;
                }
                if (((LinkedHashSet) this.g).contains(obj)) {
                    ((LinkedHashSet) this.g).remove(obj);
                }
                ((LinkedHashSet) this.g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((it0) this.e)) {
                try {
                    if (f() >= 0 && (!((HashMap) this.f).isEmpty() || f() == 0)) {
                        if (((HashMap) this.f).isEmpty() != ((LinkedHashSet) this.g).isEmpty()) {
                            break;
                        }
                        if (f() <= 16 || ((HashMap) this.f).isEmpty()) {
                            next = null;
                            obj3 = null;
                        } else {
                            Collection collection = (LinkedHashSet) this.g;
                            g60.v(collection, "<this>");
                            if (collection instanceof List) {
                                next = lg.i0((List) collection);
                            } else {
                                Iterator it = collection.iterator();
                                if (!it.hasNext()) {
                                    throw new NoSuchElementException("Collection is empty.");
                                }
                                next = it.next();
                            }
                            obj3 = ((HashMap) this.f).get(next);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            od1.t((HashMap) this.f).remove(next);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.g;
                            od1.r(linkedHashSet);
                            linkedHashSet.remove(next);
                            int iF = f();
                            g60.s(next);
                            this.b = iF - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (next == null && obj3 == null) {
                return objPut;
            }
            g60.s(next);
            g60.s(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public Object c(Object obj) {
        Object objRemove;
        synchronized (((it0) this.e)) {
            objRemove = ((HashMap) this.f).remove(obj);
            ((LinkedHashSet) this.g).remove(obj);
            if (objRemove != null) {
                this.b = f() - 1;
            }
        }
        return objRemove;
    }

    public void d() {
        this.b = 1;
        this.f = (ik0) this.e;
        this.d = 0;
    }

    public boolean e() {
        gk0 gk0VarC = ((ik0) this.f).b.c();
        int iA = gk0VarC.a(6);
        return !(iA == 0 || gk0VarC.b.get(iA + gk0VarC.a) == 0) || this.c == 65039;
    }

    public int f() {
        int i;
        synchronized (((it0) this.e)) {
            i = this.b;
        }
        return i;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((it0) this.e)) {
                    try {
                        int i = this.c;
                        int i2 = this.d + i;
                        str = "LruCache[maxSize=16,hits=" + this.c + ",misses=" + this.d + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public kr(ik0 ik0Var) {
        this.a = 0;
        this.b = 1;
        this.e = ik0Var;
        this.f = ik0Var;
    }
}
