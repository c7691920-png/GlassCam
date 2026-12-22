package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class jd1 {
    public static final jd1 e = new jd1(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final w4 c;
    public Object[] d;

    public jd1(int i, int i2, Object[] objArr, w4 w4Var) {
        this.a = i;
        this.b = i2;
        this.c = w4Var;
        this.d = objArr;
    }

    public static jd1 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, w4 w4Var) {
        if (i3 > 30) {
            return new jd1(0, 0, new Object[]{obj, obj2, obj3, obj4}, w4Var);
        }
        int iB = wk0.B(i, i3);
        int iB2 = wk0.B(i2, i3);
        if (iB != iB2) {
            return new jd1((1 << iB) | (1 << iB2), 0, iB < iB2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, w4Var);
        }
        return new jd1(0, 1 << iB, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, w4Var)}, w4Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, w4 w4Var) {
        Object obj3 = this.d[i];
        jd1 jd1VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, w4Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        j8.a0(objArr, objArr2, 0, i, 6);
        j8.Y(objArr, objArr2, i, i + 2, i5);
        objArr2[iT - 1] = jd1VarJ;
        j8.Y(objArr, objArr2, iT, i5, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        t50 t50VarW = vn0.w(vn0.x(0, this.d.length));
        int i = t50VarW.d;
        int i2 = t50VarW.e;
        int i3 = t50VarW.f;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!g60.p(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            return g60.p(obj, this.d[f(iB)]);
        }
        if (!i(iB)) {
            return false;
        }
        jd1 jd1VarS = s(t(iB));
        return i2 == 30 ? jd1VarS.c(obj) : jd1VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(jd1 jd1Var) {
        if (this == jd1Var) {
            return true;
        }
        if (this.b != jd1Var.b || this.a != jd1Var.a) {
            return false;
        }
        int length = this.d.length;
        for (int i = 0; i < length; i++) {
            if (this.d[i] != jd1Var.d[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        return Integer.bitCount((i - 1) & this.a) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            int iF = f(iB);
            if (g60.p(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iB)) {
            return null;
        }
        jd1 jd1VarS = s(t(iB));
        if (i2 != 30) {
            return jd1VarS.g(i, i2 + 5, obj);
        }
        t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
        int i3 = t50VarW.d;
        int i4 = t50VarW.e;
        int i5 = t50VarW.f;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!g60.p(obj, jd1VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return jd1VarS.x(i3);
    }

    public final boolean h(int i) {
        return (i & this.a) != 0;
    }

    public final boolean i(int i) {
        return (i & this.b) != 0;
    }

    public final jd1 k(int i, xr0 xr0Var) {
        xr0Var.getClass();
        xr0Var.e(xr0Var.h - 1);
        xr0Var.f = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != xr0Var.d) {
            return new jd1(0, 0, wk0.m(objArr, i), xr0Var.d);
        }
        this.d = wk0.m(objArr, i);
        return this;
    }

    public final jd1 l(int i, Object obj, Object obj2, int i2, xr0 xr0Var) {
        jd1 jd1VarL;
        int iB = 1 << wk0.B(i, i2);
        boolean zH = h(iB);
        w4 w4Var = this.c;
        if (zH) {
            int iF = f(iB);
            if (!g60.p(obj, this.d[iF])) {
                xr0Var.getClass();
                xr0Var.e(xr0Var.h + 1);
                w4 w4Var2 = xr0Var.d;
                if (w4Var != w4Var2) {
                    return new jd1(this.a ^ iB, this.b | iB, a(iF, iB, i, obj, obj2, i2, w4Var2), w4Var2);
                }
                this.d = a(iF, iB, i, obj, obj2, i2, w4Var2);
                this.a ^= iB;
                this.b |= iB;
                return this;
            }
            xr0Var.f = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (w4Var == xr0Var.d) {
                this.d[iF + 1] = obj2;
                return this;
            }
            xr0Var.g++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            g60.u(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new jd1(this.a, this.b, objArrCopyOf, xr0Var.d);
        }
        if (!i(iB)) {
            xr0Var.getClass();
            xr0Var.e(xr0Var.h + 1);
            w4 w4Var3 = xr0Var.d;
            int iF2 = f(iB);
            if (w4Var != w4Var3) {
                return new jd1(this.a | iB, this.b, wk0.h(this.d, iF2, obj, obj2), w4Var3);
            }
            this.d = wk0.h(this.d, iF2, obj, obj2);
            this.a |= iB;
            return this;
        }
        int iT = t(iB);
        jd1 jd1VarS = s(iT);
        if (i2 == 30) {
            t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
            int i3 = t50VarW.d;
            int i4 = t50VarW.e;
            int i5 = t50VarW.f;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                xr0Var.getClass();
                xr0Var.e(xr0Var.h + 1);
                jd1VarL = new jd1(0, 0, wk0.h(jd1VarS.d, 0, obj, obj2), xr0Var.d);
            } else {
                while (true) {
                    if (!g60.p(obj, jd1VarS.d[i3])) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        xr0Var.f = jd1VarS.x(i3);
                        if (jd1VarS.c == xr0Var.d) {
                            jd1VarS.d[i3 + 1] = obj2;
                            jd1VarL = jd1VarS;
                        } else {
                            xr0Var.g++;
                            Object[] objArr2 = jd1VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            g60.u(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i3 + 1] = obj2;
                            jd1VarL = new jd1(0, 0, objArrCopyOf2, xr0Var.d);
                        }
                    }
                }
                xr0Var.getClass();
                xr0Var.e(xr0Var.h + 1);
                jd1VarL = new jd1(0, 0, wk0.h(jd1VarS.d, 0, obj, obj2), xr0Var.d);
            }
        } else {
            jd1VarL = jd1VarS.l(i, obj, obj2, i2 + 5, xr0Var);
        }
        return jd1VarS == jd1VarL ? this : r(iT, jd1VarL, xr0Var.d);
    }

    public final jd1 m(jd1 jd1Var, int i, qn qnVar, xr0 xr0Var) {
        jd1 jd1Var2;
        Object[] objArr;
        int i2;
        jd1 jd1VarJ;
        if (this == jd1Var) {
            qnVar.a += b();
            return this;
        }
        int i3 = 0;
        if (i > 30) {
            w4 w4Var = xr0Var.d;
            int i4 = jd1Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + jd1Var.d.length);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.d.length;
            t50 t50VarW = vn0.w(vn0.x(0, jd1Var.d.length));
            int i5 = t50VarW.d;
            int i6 = t50VarW.e;
            int i7 = t50VarW.f;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (c(jd1Var.d[i5])) {
                        qnVar.a++;
                    } else {
                        Object[] objArr3 = jd1Var.d;
                        objArrCopyOf[length] = objArr3[i5];
                        objArrCopyOf[length + 1] = objArr3[i5 + 1];
                        length += 2;
                    }
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            if (length == this.d.length) {
                return this;
            }
            if (length == jd1Var.d.length) {
                return jd1Var;
            }
            if (length == objArrCopyOf.length) {
                return new jd1(0, 0, objArrCopyOf, w4Var);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            g60.u(objArrCopyOf2, "copyOf(this, newSize)");
            return new jd1(0, 0, objArrCopyOf2, w4Var);
        }
        int i8 = this.b | jd1Var.b;
        int i9 = this.a;
        int i10 = jd1Var.a;
        int i11 = (i9 ^ i10) & (~i8);
        int i12 = i9 & i10;
        int i13 = i11;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            if (g60.p(this.d[f(iLowestOneBit)], jd1Var.d[jd1Var.f(iLowestOneBit)])) {
                i13 |= iLowestOneBit;
            } else {
                i8 |= iLowestOneBit;
            }
            i12 ^= iLowestOneBit;
        }
        if (!((i8 & i13) == 0)) {
            k2.A("Check failed.");
            throw null;
        }
        if (g60.p(this.c, xr0Var.d) && this.a == i13 && this.b == i8) {
            jd1Var2 = this;
        } else {
            jd1Var2 = new jd1(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
        }
        int i14 = i8;
        int i15 = 0;
        while (i14 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i14);
            Object[] objArr4 = jd1Var2.d;
            int length2 = (objArr4.length - 1) - i15;
            if (i(iLowestOneBit2)) {
                jd1VarJ = s(t(iLowestOneBit2));
                if (jd1Var.i(iLowestOneBit2)) {
                    jd1VarJ = jd1VarJ.m(jd1Var.s(jd1Var.t(iLowestOneBit2)), i + 5, qnVar, xr0Var);
                } else if (jd1Var.h(iLowestOneBit2)) {
                    int iF = jd1Var.f(iLowestOneBit2);
                    Object obj = jd1Var.d[iF];
                    Object objX = jd1Var.x(iF);
                    int i16 = xr0Var.h;
                    objArr = objArr4;
                    jd1VarJ = jd1VarJ.l(obj != null ? obj.hashCode() : i3, obj, objX, i + 5, xr0Var);
                    if (xr0Var.h == i16) {
                        qnVar.a++;
                    }
                    i2 = iLowestOneBit2;
                }
                objArr = objArr4;
                i2 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i2 = iLowestOneBit2;
                if (jd1Var.i(i2)) {
                    jd1VarJ = jd1Var.s(jd1Var.t(i2));
                    if (h(i2)) {
                        int iF2 = f(i2);
                        Object obj2 = this.d[iF2];
                        int i17 = i + 5;
                        if (jd1VarJ.d(obj2 != null ? obj2.hashCode() : 0, i17, obj2)) {
                            qnVar.a++;
                        } else {
                            jd1VarJ = jd1VarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i17, xr0Var);
                        }
                    }
                } else {
                    int iF3 = f(i2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = jd1Var.f(i2);
                    Object obj4 = jd1Var.d[iF4];
                    jd1VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, jd1Var.x(iF4), i + 5, xr0Var.d);
                }
            }
            objArr[length2] = jd1VarJ;
            i15++;
            i14 ^= i2;
            i3 = 0;
        }
        int i18 = 0;
        while (i13 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i13);
            int i19 = i18 * 2;
            if (jd1Var.h(iLowestOneBit3)) {
                int iF5 = jd1Var.f(iLowestOneBit3);
                Object[] objArr5 = jd1Var2.d;
                objArr5[i19] = jd1Var.d[iF5];
                objArr5[i19 + 1] = jd1Var.x(iF5);
                if (h(iLowestOneBit3)) {
                    qnVar.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = jd1Var2.d;
                objArr6[i19] = this.d[iF6];
                objArr6[i19 + 1] = x(iF6);
            }
            i18++;
            i13 ^= iLowestOneBit3;
        }
        if (e(jd1Var2)) {
            return this;
        }
        return jd1Var.e(jd1Var2) ? jd1Var : jd1Var2;
    }

    public final jd1 n(int i, Object obj, int i2, xr0 xr0Var) {
        jd1 jd1VarN;
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            int iF = f(iB);
            return g60.p(obj, this.d[iF]) ? p(iF, iB, xr0Var) : this;
        }
        if (!i(iB)) {
            return this;
        }
        int iT = t(iB);
        jd1 jd1VarS = s(iT);
        if (i2 == 30) {
            t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
            int i3 = t50VarW.d;
            int i4 = t50VarW.e;
            int i5 = t50VarW.f;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!g60.p(obj, jd1VarS.d[i3])) {
                        if (i3 == i4) {
                            jd1VarN = jd1VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        jd1VarN = jd1VarS.k(i3, xr0Var);
                        break;
                    }
                }
            } else {
                jd1VarN = jd1VarS;
                break;
            }
        } else {
            jd1VarN = jd1VarS.n(i, obj, i2 + 5, xr0Var);
        }
        return q(jd1VarS, jd1VarN, iT, iB, xr0Var.d);
    }

    public final jd1 o(int i, Object obj, Object obj2, int i2, xr0 xr0Var) {
        jd1 jd1VarO;
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            int iF = f(iB);
            return (g60.p(obj, this.d[iF]) && g60.p(obj2, x(iF))) ? p(iF, iB, xr0Var) : this;
        }
        if (!i(iB)) {
            return this;
        }
        int iT = t(iB);
        jd1 jd1VarS = s(iT);
        if (i2 == 30) {
            t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
            int i3 = t50VarW.d;
            int i4 = t50VarW.e;
            int i5 = t50VarW.f;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!g60.p(obj, jd1VarS.d[i3]) || !g60.p(obj2, jd1VarS.x(i3))) {
                        if (i3 == i4) {
                            jd1VarO = jd1VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        jd1VarO = jd1VarS.k(i3, xr0Var);
                        break;
                    }
                }
            } else {
                jd1VarO = jd1VarS;
                break;
            }
        } else {
            jd1VarO = jd1VarS.o(i, obj, obj2, i2 + 5, xr0Var);
        }
        return q(jd1VarS, jd1VarO, iT, iB, xr0Var.d);
    }

    public final jd1 p(int i, int i2, xr0 xr0Var) {
        xr0Var.getClass();
        xr0Var.e(xr0Var.h - 1);
        xr0Var.f = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != xr0Var.d) {
            return new jd1(i2 ^ this.a, this.b, wk0.m(objArr, i), xr0Var.d);
        }
        this.d = wk0.m(objArr, i);
        this.a ^= i2;
        return this;
    }

    public final jd1 q(jd1 jd1Var, jd1 jd1Var2, int i, int i2, w4 w4Var) {
        w4 w4Var2 = this.c;
        if (jd1Var2 == null) {
            Object[] objArr = this.d;
            if (objArr.length == 1) {
                return null;
            }
            if (w4Var2 != w4Var) {
                return new jd1(this.a, i2 ^ this.b, wk0.n(objArr, i), w4Var);
            }
            this.d = wk0.n(objArr, i);
            this.b ^= i2;
        } else if (w4Var2 == w4Var || jd1Var != jd1Var2) {
            return r(i, jd1Var2, w4Var);
        }
        return this;
    }

    public final jd1 r(int i, jd1 jd1Var, w4 w4Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && jd1Var.d.length == 2 && jd1Var.b == 0) {
            jd1Var.a = this.b;
            return jd1Var;
        }
        if (this.c == w4Var) {
            objArr[i] = jd1Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        g60.u(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = jd1Var;
        return new jd1(this.a, this.b, objArrCopyOf, w4Var);
    }

    public final jd1 s(int i) {
        Object obj = this.d[i];
        g60.t(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (jd1) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount((i - 1) & this.b);
    }

    public final xw u(Object obj, int i, Object obj2, int i2) {
        xw xwVarU;
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            int iF = f(iB);
            if (!g60.p(obj, this.d[iF])) {
                return new xw(new jd1(this.a ^ iB, this.b | iB, a(iF, iB, i, obj, obj2, i2, null), null), 1);
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            g60.u(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new xw(new jd1(this.a, this.b, objArrCopyOf, null), 0);
        }
        if (!i(iB)) {
            return new xw(new jd1(this.a | iB, this.b, wk0.h(this.d, f(iB), obj, obj2), null), 1);
        }
        int iT = t(iB);
        jd1 jd1VarS = s(iT);
        if (i2 == 30) {
            t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
            int i3 = t50VarW.d;
            int i4 = t50VarW.e;
            int i5 = t50VarW.f;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!g60.p(obj, jd1VarS.d[i3])) {
                        if (i3 == i4) {
                            xwVarU = new xw(new jd1(0, 0, wk0.h(jd1VarS.d, 0, obj, obj2), null), 1);
                            break;
                        }
                        i3 += i5;
                    } else {
                        if (obj2 != jd1VarS.x(i3)) {
                            Object[] objArr2 = jd1VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            g60.u(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i3 + 1] = obj2;
                            xwVarU = new xw(new jd1(0, 0, objArrCopyOf2, null), 0);
                            break;
                        }
                        xwVarU = null;
                        break;
                    }
                }
            } else {
                xwVarU = new xw(new jd1(0, 0, wk0.h(jd1VarS.d, 0, obj, obj2), null), 1);
                break;
            }
            if (xwVarU == null) {
                return null;
            }
        } else {
            xwVarU = jd1VarS.u(obj, i, obj2, i2 + 5);
            if (xwVarU == null) {
                return null;
            }
        }
        xwVarU.b = w(iT, iB, (jd1) xwVarU.b);
        return xwVarU;
    }

    public final jd1 v(int i, it0 it0Var, int i2) {
        jd1 jd1VarV;
        int iB = 1 << wk0.B(i, i2);
        if (h(iB)) {
            int iF = f(iB);
            if (!g60.p(it0Var, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length == 2) {
                return null;
            }
            return new jd1(this.a ^ iB, this.b, wk0.m(objArr, iF), null);
        }
        if (!i(iB)) {
            return this;
        }
        int iT = t(iB);
        jd1 jd1VarS = s(iT);
        if (i2 == 30) {
            t50 t50VarW = vn0.w(vn0.x(0, jd1VarS.d.length));
            int i3 = t50VarW.d;
            int i4 = t50VarW.e;
            int i5 = t50VarW.f;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!g60.p(it0Var, jd1VarS.d[i3])) {
                        if (i3 == i4) {
                            jd1VarV = jd1VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        Object[] objArr2 = jd1VarS.d;
                        if (objArr2.length != 2) {
                            jd1VarV = new jd1(0, 0, wk0.m(objArr2, i3), null);
                            break;
                        }
                        jd1VarV = null;
                        break;
                    }
                }
            } else {
                jd1VarV = jd1VarS;
                break;
            }
        } else {
            jd1VarV = jd1VarS.v(i, it0Var, i2 + 5);
        }
        if (jd1VarV != null) {
            return jd1VarS != jd1VarV ? w(iT, iB, jd1VarV) : this;
        }
        Object[] objArr3 = this.d;
        if (objArr3.length == 1) {
            return null;
        }
        return new jd1(this.a, iB ^ this.b, wk0.n(objArr3, iT), null);
    }

    public final jd1 w(int i, int i2, jd1 jd1Var) {
        Object[] objArr = jd1Var.d;
        if (objArr.length != 2 || jd1Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            g60.u(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i] = jd1Var;
            return new jd1(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            jd1Var.a = this.b;
            return jd1Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        g60.u(objArrCopyOf2, "copyOf(this, newSize)");
        j8.Y(objArrCopyOf2, objArrCopyOf2, i + 2, i + 1, objArr3.length);
        j8.Y(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new jd1(this.a ^ i2, i2 ^ this.b, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
