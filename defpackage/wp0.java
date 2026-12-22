package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class wp0 extends jq0 {
    public static final wp0 c = new wp0(1, 0, 2);

    @Override // defpackage.jq0
    public final void a(dk0 dk0Var, p7 p7Var, h51 h51Var, xj xjVar) {
        j2 j2Var;
        int iC;
        int iA = dk0Var.a(0);
        if (!(h51Var.n == 0)) {
            hm.v("Cannot move a group while inserting");
            throw null;
        }
        if (!(iA >= 0)) {
            hm.v("Parameter offset is out of bounds");
            throw null;
        }
        if (iA == 0) {
            return;
        }
        int i = h51Var.t;
        int i2 = h51Var.v;
        int i3 = h51Var.u;
        int i4 = i;
        while (iA > 0) {
            i4 += h51Var.b[(h51Var.p(i4) * 5) + 3];
            if (i4 > i3) {
                hm.v("Parameter offset is out of bounds");
                throw null;
            }
            iA--;
        }
        int i5 = h51Var.b[(h51Var.p(i4) * 5) + 3];
        int iF = h51Var.f(h51Var.p(h51Var.t), h51Var.b);
        int iF2 = h51Var.f(h51Var.p(i4), h51Var.b);
        int i6 = i4 + i5;
        int iF3 = h51Var.f(h51Var.p(i6), h51Var.b);
        int i7 = iF3 - iF2;
        h51Var.s(i7, Math.max(h51Var.t - 1, 0));
        h51Var.r(i5);
        int[] iArr = h51Var.b;
        int iP = h51Var.p(i6) * 5;
        j8.X(h51Var.p(i) * 5, iP, (i5 * 5) + iP, iArr, iArr);
        if (i7 > 0) {
            Object[] objArr = h51Var.c;
            j8.Y(objArr, objArr, iF, h51Var.g(iF2 + i7), h51Var.g(iF3 + i7));
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = h51Var.k;
        int i11 = h51Var.l;
        int length = h51Var.c.length;
        int i12 = h51Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iP2 = h51Var.p(i14);
            int i15 = i13;
            int i16 = i9;
            iArr[(iP2 * 5) + 4] = h51.h(h51.h(h51Var.f(iP2, iArr) - i9, i12 < iP2 ? 0 : i10, i11, length), h51Var.k, h51Var.l, h51Var.c.length);
            i14++;
            i9 = i16;
            i13 = i15;
            i10 = i10;
            i11 = i11;
        }
        int i17 = i6 + i5;
        int iN = h51Var.n();
        int iJ = wk0.j(h51Var.d, i6, iN);
        ArrayList arrayList = new ArrayList();
        if (iJ >= 0) {
            while (iJ < h51Var.d.size() && (iC = h51Var.c((j2Var = (j2) h51Var.d.get(iJ)))) >= i6 && iC < i17) {
                arrayList.add(j2Var);
                h51Var.d.remove(iJ);
            }
        }
        int i18 = i - i6;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            j2 j2Var2 = (j2) arrayList.get(i19);
            int iC2 = h51Var.c(j2Var2) + i18;
            if (iC2 >= h51Var.g) {
                j2Var2.a = -(iN - iC2);
            } else {
                j2Var2.a = iC2;
            }
            h51Var.d.add(wk0.j(h51Var.d, iC2, iN), j2Var2);
        }
        if (h51Var.B(i6, i5)) {
            hm.v("Unexpectedly removed anchors");
            throw null;
        }
        h51Var.l(i2, h51Var.u, i);
        if (i7 > 0) {
            h51Var.C(i8, i7, i6 - 1);
        }
    }

    @Override // defpackage.jq0
    public final String b(int i) {
        return vn0.o(i, 0) ? "offset" : super.b(i);
    }
}
