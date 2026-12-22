package androidx.compose.foundation.lazy.layout;

import defpackage.a01;
import defpackage.am0;
import defpackage.b01;
import defpackage.d2;
import defpackage.em0;
import defpackage.g60;
import defpackage.k90;
import defpackage.lg;
import defpackage.m90;
import defpackage.n90;
import defpackage.ok0;
import defpackage.pa0;
import defpackage.pk0;
import defpackage.pl0;
import defpackage.qg;
import defpackage.r90;
import defpackage.ta0;
import defpackage.uk0;
import defpackage.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final am0 a;
    public r90 b;
    public final em0 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final pk0 i;

    public a() {
        long[] jArr = a01.a;
        this.a = new am0();
        int i = b01.a;
        this.c = new em0();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new uk0(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            public final a a;

            {
                this.a = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && g60.p(this.a, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            @Override // defpackage.uk0
            public final ok0 i() {
                k90 k90Var = new k90();
                k90Var.q = this.a;
                return k90Var;
            }

            @Override // defpackage.uk0
            public final void j(ok0 ok0Var) {
                k90 k90Var = (k90) ok0Var;
                a aVar = k90Var.q;
                a aVar2 = this.a;
                if (g60.p(aVar, aVar2) || !k90Var.d.p) {
                    return;
                }
                k90Var.q.d();
                aVar2.getClass();
                k90Var.q = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.a + ')';
            }
        };
    }

    public static int e(int[] iArr, ta0 ta0Var) {
        ta0Var.getClass();
        int i = 1 + 0;
        int iMax = 0;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = ta0Var.m + iArr[i2];
            iArr[i2] = i3;
            iMax = Math.max(iMax, i3);
        }
        return iMax;
    }

    public final void a(int i, Object obj) {
        z1.v(this.a.e(obj));
    }

    public final long b() {
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        z1.v(arrayList.get(0));
        throw null;
    }

    public final void c(int i, int i2, ArrayList arrayList, pl0 pl0Var, pa0 pa0Var, boolean z, int i3, boolean z2, int i4, int i5) {
        em0 em0Var;
        ArrayList arrayList2;
        long[] jArr;
        r90 r90Var = this.b;
        this.b = pl0Var;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ta0 ta0Var = (ta0) arrayList.get(i6);
            int iE = ta0Var.e();
            for (int i7 = 0; i7 < iE; i7++) {
                ta0Var.d(i7);
            }
        }
        am0 am0Var = this.a;
        if (am0Var.e == 0) {
            d();
            return;
        }
        ta0 ta0Var2 = (ta0) lg.j0(arrayList);
        if (ta0Var2 != null) {
            ta0Var2.getClass();
        }
        boolean z3 = z || !z2;
        Object[] objArr = am0Var.b;
        long[] jArr2 = am0Var.a;
        int length = jArr2.length - 2;
        em0 em0Var2 = this.c;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr2[i8];
                em0Var = em0Var2;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j & 255) < 128) {
                            em0Var.a(objArr[(i8 << 3) + i10]);
                        }
                        j >>= 8;
                        i10++;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                em0Var2 = em0Var;
                jArr2 = jArr;
            }
        } else {
            em0Var = em0Var2;
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ta0 ta0Var3 = (ta0) arrayList.get(i11);
            em0Var.j(ta0Var3.b());
            int iE2 = ta0Var3.e();
            for (int i12 = 0; i12 < iE2; i12++) {
                ta0Var3.d(i12);
            }
        }
        int[] iArr = new int[i3];
        for (int i13 = 0; i13 < i3; i13++) {
            iArr[i13] = 0;
        }
        ArrayList arrayList3 = this.e;
        ArrayList arrayList4 = this.d;
        if (z3 && r90Var != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    qg.f0(arrayList4, new m90(r90Var, 1));
                }
                if (arrayList4.size() > 0) {
                    ta0 ta0Var4 = (ta0) arrayList4.get(0);
                    e(iArr, ta0Var4);
                    Object objE = am0Var.e(ta0Var4.b());
                    g60.s(objE);
                    z1.v(objE);
                    ta0Var4.c(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    qg.f0(arrayList3, new m90(r90Var, 0));
                }
                if (arrayList3.size() > 0) {
                    ta0 ta0Var5 = (ta0) arrayList3.get(0);
                    e(iArr, ta0Var5);
                    Object objE2 = am0Var.e(ta0Var5.b());
                    g60.s(objE2);
                    z1.v(objE2);
                    ta0Var5.c(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
        }
        Object[] objArr2 = em0Var.b;
        long[] jArr3 = em0Var.a;
        int length2 = jArr3.length - 2;
        ArrayList arrayList5 = this.g;
        ArrayList arrayList6 = this.f;
        if (length2 >= 0) {
            int i14 = length2;
            int i15 = 0;
            while (true) {
                long j2 = jArr3[i15];
                arrayList2 = arrayList3;
                long[] jArr4 = jArr3;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - i14)) >>> 31);
                    long j3 = j2;
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j3 & 255) < 128) {
                            Object obj = objArr2[(i15 << 3) + i18];
                            Object objE3 = am0Var.e(obj);
                            g60.s(objE3);
                            z1.v(objE3);
                            pl0Var.j(obj);
                            throw null;
                        }
                        j3 >>= i16;
                        i18++;
                        i16 = 8;
                    }
                    if (i17 != i16) {
                        break;
                    }
                }
                int i19 = i14;
                if (i15 == i19) {
                    break;
                }
                i15++;
                i14 = i19;
                arrayList3 = arrayList2;
                jArr3 = jArr4;
            }
        } else {
            arrayList2 = arrayList3;
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                qg.f0(arrayList6, new n90(pl0Var, 1));
            }
            if (arrayList6.size() > 0) {
                ta0 ta0Var6 = (ta0) arrayList6.get(0);
                Object objE4 = am0Var.e(ta0Var6.b());
                g60.s(objE4);
                z1.v(objE4);
                e(iArr, ta0Var6);
                if (!z) {
                    throw null;
                }
                ((ta0) lg.i0(arrayList)).c(0);
                throw null;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                qg.f0(arrayList5, new n90(pl0Var, 0));
            }
            if (arrayList5.size() > 0) {
                ta0 ta0Var7 = (ta0) arrayList5.get(0);
                Object objE5 = am0Var.e(ta0Var7.b());
                g60.s(objE5);
                z1.v(objE5);
                e(iArr, ta0Var7);
                if (!z) {
                    throw null;
                }
                ((ta0) lg.m0(arrayList)).c(0);
                throw null;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        em0Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    public final void d() {
        am0 am0Var = this.a;
        if (am0Var.e != 0) {
            Object[] objArr = am0Var.c;
            long[] jArr = am0Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                z1.v(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            am0Var.a();
        }
        this.b = d2.C;
    }
}
