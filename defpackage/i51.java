package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class i51 extends z {
    public static final i51 e = new i51(new Object[0]);
    public final Object[] d;

    public i51(Object[] objArr) {
        this.d = objArr;
    }

    @Override // defpackage.m
    public final int a() {
        return this.d.length;
    }

    @Override // defpackage.z
    public final z b(int i, Object obj) {
        Object[] objArr = this.d;
        g60.x(i, objArr.length);
        if (i == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            j8.a0(objArr, objArr2, 0, i, 6);
            j8.Y(objArr, objArr2, i + 1, i, objArr.length);
            objArr2[i] = obj;
            return new i51(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        g60.u(objArrCopyOf, "copyOf(this, size)");
        j8.Y(objArr, objArrCopyOf, i + 1, i, objArr.length - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new ms0(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.z
    public final z c(Object obj) {
        Object[] objArr = this.d;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new ms0(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new i51(objArrCopyOf);
    }

    @Override // defpackage.z
    public final z d(Collection collection) {
        Object[] objArr = this.d;
        if (collection.size() + objArr.length > 32) {
            ns0 ns0VarE = e();
            ns0VarE.addAll(collection);
            return ns0VarE.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i51(objArrCopyOf);
    }

    @Override // defpackage.z
    public final ns0 e() {
        return new ns0(this, null, this.d, 0);
    }

    @Override // defpackage.z
    public final z f(y yVar) {
        Object[] objArr = this.d;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) yVar.g(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    g60.u(objArrCopyOf, "copyOf(this, size)");
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? e : new i51(j8.b0(objArrCopyOf, 0, length));
    }

    @Override // defpackage.z
    public final z g(int i) {
        Object[] objArr = this.d;
        g60.r(i, objArr.length);
        if (objArr.length == 1) {
            return e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        j8.Y(objArr, objArrCopyOf, i, i + 1, objArr.length);
        return new i51(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i) {
        g60.r(i, a());
        return this.d[i];
    }

    @Override // defpackage.z
    public final z h(int i, Object obj) {
        Object[] objArr = this.d;
        g60.r(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        g60.u(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = obj;
        return new i51(objArrCopyOf);
    }

    @Override // defpackage.u, java.util.List
    public final int indexOf(Object obj) {
        return j8.f0(this.d, obj);
    }

    @Override // defpackage.u, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.d;
        g60.v(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i2 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i2 < 0) {
                    return -1;
                }
                length2 = i2;
            }
        }
    }

    @Override // defpackage.u, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.d;
        g60.x(i, objArr.length);
        return new wa(objArr, i, objArr.length);
    }
}
