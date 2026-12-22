package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ms0 extends z {
    public final Object[] d;
    public final Object[] e;
    public final int f;
    public final int g;

    public ms0(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.d = objArr;
        this.e = objArr2;
        this.f = i;
        this.g = i2;
        if (a() > 32) {
            int length = objArr2.length;
            return;
        }
        k2.z("Trie-based persistent vector should have at least 33 elements, got " + a());
        throw null;
    }

    public static Object[] i(Object[] objArr, int i, int i2, Object obj, d1 d1Var) {
        Object[] objArrCopyOf;
        int iG = hl0.g(i2, i);
        if (i == 0) {
            if (iG == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                g60.u(objArrCopyOf, "copyOf(this, newSize)");
            }
            j8.Y(objArr, objArrCopyOf, iG + 1, iG, 31);
            d1Var.e = objArr[31];
            objArrCopyOf[iG] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        g60.u(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = i - 5;
        Object obj2 = objArr[iG];
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iG] = i((Object[]) obj2, i3, i2, obj, d1Var);
        while (true) {
            iG++;
            if (iG >= 32 || objArrCopyOf2[iG] == null) {
                break;
            }
            Object obj3 = objArr[iG];
            g60.t(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iG] = i((Object[]) obj3, i3, 0, d1Var.e, d1Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] k(Object[] objArr, int i, int i2, d1 d1Var) {
        Object[] objArrK;
        int iG = hl0.g(i2, i);
        if (i == 5) {
            d1Var.e = objArr[iG];
            objArrK = null;
        } else {
            Object obj = objArr[iG];
            g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK = k((Object[]) obj, i - 5, i2, d1Var);
        }
        if (objArrK == null && iG == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iG] = objArrK;
        return objArrCopyOf;
    }

    public static Object[] q(Object[] objArr, int i, int i2, Object obj) {
        int iG = hl0.g(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        if (i == 0) {
            objArrCopyOf[iG] = obj;
        } else {
            Object obj2 = objArrCopyOf[iG];
            g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iG] = q((Object[]) obj2, i - 5, i2, obj);
        }
        return objArrCopyOf;
    }

    @Override // defpackage.m
    public final int a() {
        return this.f;
    }

    @Override // defpackage.z
    public final z b(int i, Object obj) {
        int i2 = this.f;
        g60.x(i, i2);
        if (i == i2) {
            return c(obj);
        }
        int iP = p();
        Object[] objArr = this.d;
        if (i >= iP) {
            return j(objArr, i - iP, obj);
        }
        d1 d1Var = new d1(15, (Object) null);
        return j(i(objArr, this.g, i, obj, d1Var), 0, d1Var.e);
    }

    @Override // defpackage.z
    public final z c(Object obj) {
        int iP = p();
        int i = this.f;
        int i2 = i - iP;
        Object[] objArr = this.d;
        Object[] objArr2 = this.e;
        if (i2 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return l(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i2] = obj;
        return new ms0(objArr, objArrCopyOf, i + 1, this.g);
    }

    @Override // defpackage.z
    public final ns0 e() {
        return new ns0(this, this.d, this.e, this.g);
    }

    @Override // defpackage.z
    public final z f(y yVar) {
        ns0 ns0Var = new ns0(this, this.d, this.e, this.g);
        ns0Var.y(yVar);
        return ns0Var.c();
    }

    @Override // defpackage.z
    public final z g(int i) {
        g60.r(i, this.f);
        int iP = p();
        Object[] objArr = this.d;
        int i2 = this.g;
        if (i >= iP) {
            return o(objArr, iP, i2, i - iP);
        }
        return o(n(objArr, i2, i, new d1(15, this.e[0])), iP, i2, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        g60.r(i, a());
        if (p() <= i) {
            objArr = this.e;
        } else {
            objArr = this.d;
            for (int i2 = this.g; i2 > 0; i2 -= 5) {
                Object obj = objArr[hl0.g(i, i2)];
                g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    @Override // defpackage.z
    public final z h(int i, Object obj) {
        int i2 = this.f;
        g60.r(i, i2);
        int iP = p();
        Object[] objArr = this.d;
        Object[] objArr2 = this.e;
        int i3 = this.g;
        if (iP > i) {
            return new ms0(q(objArr, i3, i, obj), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i & 31] = obj;
        return new ms0(objArr, objArrCopyOf, i2, i3);
    }

    public final ms0 j(Object[] objArr, int i, Object obj) {
        int iP = p();
        int i2 = this.f;
        int i3 = i2 - iP;
        Object[] objArr2 = this.e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        g60.u(objArrCopyOf, "copyOf(this, newSize)");
        if (i3 < 32) {
            j8.Y(objArr2, objArrCopyOf, i + 1, i, i3);
            objArrCopyOf[i] = obj;
            return new ms0(objArr, objArrCopyOf, i2 + 1, this.g);
        }
        Object obj2 = objArr2[31];
        j8.Y(objArr2, objArrCopyOf, i + 1, i, i3 - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return l(objArr, objArrCopyOf, objArr3);
    }

    public final ms0 l(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.f;
        int i2 = i >> 5;
        int i3 = this.g;
        if (i2 <= (1 << i3)) {
            return new ms0(m(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new ms0(m(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    @Override // defpackage.u, java.util.List
    public final ListIterator listIterator(int i) {
        g60.x(i, this.f);
        return new os0(this.d, this.e, i, this.f, (this.g / 5) + 1);
    }

    public final Object[] m(int i, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iG = hl0.g(a() - 1, i);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i == 5) {
            objArrCopyOf[iG] = objArr2;
        } else {
            objArrCopyOf[iG] = m(i - 5, (Object[]) objArrCopyOf[iG], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] n(Object[] objArr, int i, int i2, d1 d1Var) {
        Object[] objArrCopyOf;
        int iG = hl0.g(i2, i);
        if (i == 0) {
            if (iG == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                g60.u(objArrCopyOf, "copyOf(this, newSize)");
            }
            j8.Y(objArr, objArrCopyOf, iG, iG + 1, 32);
            objArrCopyOf[31] = d1Var.e;
            d1Var.e = objArr[iG];
            return objArrCopyOf;
        }
        int iG2 = objArr[31] == null ? hl0.g(p() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        g60.u(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = i - 5;
        int i4 = iG + 1;
        if (i4 <= iG2) {
            while (true) {
                Object obj = objArrCopyOf2[iG2];
                g60.t(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iG2] = n((Object[]) obj, i3, 0, d1Var);
                if (iG2 == i4) {
                    break;
                }
                iG2--;
            }
        }
        Object obj2 = objArrCopyOf2[iG];
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iG] = n((Object[]) obj2, i3, i2, d1Var);
        return objArrCopyOf2;
    }

    public final z o(Object[] objArr, int i, int i2, int i3) {
        ms0 ms0Var;
        int i4 = this.f - i;
        Object obj = null;
        if (i4 != 1) {
            Object[] objArr2 = this.e;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            int i5 = i4 - 1;
            if (i3 < i5) {
                j8.Y(objArr2, objArrCopyOf, i3, i3 + 1, i4);
            }
            objArrCopyOf[i5] = null;
            return new ms0(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                g60.u(objArr, "copyOf(this, newSize)");
            }
            return new i51(objArr);
        }
        d1 d1Var = new d1(15, obj);
        Object[] objArrK = k(objArr, i2, i - 1, d1Var);
        g60.s(objArrK);
        Object obj2 = d1Var.e;
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj2;
        if (objArrK[1] == null) {
            Object obj3 = objArrK[0];
            g60.t(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            ms0Var = new ms0((Object[]) obj3, objArr3, i, i2 - 5);
        } else {
            ms0Var = new ms0(objArrK, objArr3, i, i2);
        }
        return ms0Var;
    }

    public final int p() {
        return (this.f - 1) & (-32);
    }
}
