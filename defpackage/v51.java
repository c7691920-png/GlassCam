package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class v51 implements Iterable, e70 {
    public static final v51 h = new v51(0, 0, 0, null);
    public final long d;
    public final long e;
    public final int f;
    public final int[] g;

    public v51(long j, long j2, int i, int[] iArr) {
        this.d = j;
        this.e = j2;
        this.f = i;
        this.g = iArr;
    }

    public final v51 a(v51 v51Var) {
        v51 v51VarB;
        int[] iArr;
        v51 v51Var2 = h;
        if (v51Var == v51Var2) {
            return this;
        }
        if (this == v51Var2) {
            return v51Var2;
        }
        int i = v51Var.f;
        int[] iArr2 = v51Var.g;
        long j = v51Var.e;
        long j2 = v51Var.d;
        int i2 = this.f;
        if (i == i2 && iArr2 == (iArr = this.g)) {
            return new v51(this.d & (~j2), this.e & (~j), i2, iArr);
        }
        if (iArr2 != null) {
            v51VarB = this;
            for (int i3 : iArr2) {
                v51VarB = v51VarB.b(i3);
            }
        } else {
            v51VarB = this;
        }
        int i4 = v51Var.f;
        if (j != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if (((1 << i5) & j) != 0) {
                    v51VarB = v51VarB.b(i5 + i4);
                }
            }
        }
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    v51VarB = v51VarB.b(i6 + 64 + i4);
                }
            }
        }
        return v51VarB;
    }

    public final v51 b(int i) {
        int[] iArr;
        int iA;
        int i2 = this.f;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j = 1 << i3;
            long j2 = this.e;
            if ((j2 & j) != 0) {
                return new v51(this.d, j2 & (~j), i2, this.g);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j3 = 1 << (i3 - 64);
            long j4 = this.d;
            if ((j4 & j3) != 0) {
                return new v51(j4 & (~j3), this.e, i2, this.g);
            }
        } else if (i3 < 0 && (iArr = this.g) != null && (iA = eo0.a(i, iArr)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new v51(this.d, this.e, this.f, null);
            }
            int[] iArr2 = new int[i4];
            if (iA > 0) {
                j8.X(0, 0, iA, iArr, iArr2);
            }
            if (iA < i4) {
                j8.X(iA, iA + 1, length, iArr, iArr2);
            }
            return new v51(this.d, this.e, this.f, iArr2);
        }
        return this;
    }

    public final boolean c(int i) {
        int[] iArr;
        int i2 = i - this.f;
        if (i2 >= 0 && i2 < 64) {
            return ((1 << i2) & this.e) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return ((1 << (i2 - 64)) & this.d) != 0;
        }
        if (i2 <= 0 && (iArr = this.g) != null) {
            return eo0.a(i, iArr) >= 0;
        }
        return false;
    }

    public final v51 d(v51 v51Var) {
        v51 v51VarE;
        int[] iArr;
        v51 v51VarE2 = v51Var;
        v51 v51Var2 = h;
        if (v51VarE2 == v51Var2) {
            return this;
        }
        if (this == v51Var2) {
            return v51VarE2;
        }
        int i = v51VarE2.f;
        long j = this.e;
        long j2 = this.d;
        int[] iArr2 = v51VarE2.g;
        long j3 = v51VarE2.e;
        long j4 = v51VarE2.d;
        int i2 = this.f;
        if (i == i2 && iArr2 == (iArr = this.g)) {
            return new v51(j2 | j4, j | j3, i2, iArr);
        }
        int[] iArr3 = this.g;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i3 : iArr3) {
                    v51VarE2 = v51VarE2.e(i3);
                }
            }
            int i4 = this.f;
            if (j != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if (((1 << i5) & j) != 0) {
                        v51VarE2 = v51VarE2.e(i5 + i4);
                    }
                }
            }
            if (j2 == 0) {
                return v51VarE2;
            }
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    v51VarE2 = v51VarE2.e(i6 + 64 + i4);
                }
            }
            return v51VarE2;
        }
        if (iArr2 != null) {
            v51VarE = this;
            for (int i7 : iArr2) {
                v51VarE = v51VarE.e(i7);
            }
        } else {
            v51VarE = this;
        }
        int i8 = v51VarE2.f;
        if (j3 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j3) != 0) {
                    v51VarE = v51VarE.e(i9 + i8);
                }
            }
        }
        if (j4 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j4) != 0) {
                    v51VarE = v51VarE.e(i10 + 64 + i8);
                }
            }
        }
        return v51VarE;
    }

    public final v51 e(int i) {
        long j;
        int i2;
        int i3 = this.f;
        int i4 = i - i3;
        long j2 = this.e;
        if (i4 < 0 || i4 >= 64) {
            long j3 = this.d;
            if (i4 < 64 || i4 >= 128) {
                int[] iArrP0 = this.g;
                if (i4 < 128) {
                    if (iArrP0 == null) {
                        return new v51(j3, j2, i3, new int[]{i});
                    }
                    int iA = eo0.a(i, iArrP0);
                    if (iA < 0) {
                        int i5 = -(iA + 1);
                        int length = iArrP0.length;
                        int[] iArr = new int[length + 1];
                        j8.X(0, 0, i5, iArrP0, iArr);
                        j8.X(i5 + 1, i5, length, iArrP0, iArr);
                        iArr[i5] = i;
                        return new v51(this.d, this.e, this.f, iArr);
                    }
                } else if (!c(i)) {
                    int i6 = ((i + 1) / 64) * 64;
                    int i7 = this.f;
                    ArrayList arrayList = null;
                    long j4 = j3;
                    while (true) {
                        if (i7 >= i6) {
                            j = j2;
                            i2 = i7;
                            break;
                        }
                        if (j2 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrP0 != null) {
                                    for (int i8 : iArrP0) {
                                        arrayList.add(Integer.valueOf(i8));
                                    }
                                }
                            }
                            for (int i9 = 0; i9 < 64; i9++) {
                                if (((1 << i9) & j2) != 0) {
                                    arrayList.add(Integer.valueOf(i9 + i7));
                                }
                            }
                        }
                        if (j4 == 0) {
                            i2 = i6;
                            j = 0;
                            break;
                        }
                        i7 += 64;
                        j2 = j4;
                        j4 = 0;
                    }
                    if (arrayList != null) {
                        iArrP0 = lg.p0(arrayList);
                    }
                    return new v51(j4, j, i2, iArrP0).e(i);
                }
            } else {
                long j5 = 1 << (i4 - 64);
                if ((j3 & j5) == 0) {
                    return new v51(j3 | j5, j2, i3, this.g);
                }
            }
        } else {
            long j6 = 1 << i4;
            if ((j2 & j6) == 0) {
                return new v51(this.d, j2 | j6, i3, this.g);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return en0.r(new u51(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(ng.e0(this));
        Iterator it = iterator();
        while (true) {
            r21 r21Var = (r21) it;
            if (!r21Var.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) r21Var.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
