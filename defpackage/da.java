package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class da implements cj0 {
    public final j9 a;
    public final boolean b;

    public da(j9 j9Var, boolean z) {
        this.a = j9Var;
        this.b = z;
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        vs0 vs0VarB;
        int iMax;
        int iMax2;
        boolean zIsEmpty = list.isEmpty();
        rr rrVar = rr.d;
        if (zIsEmpty) {
            return ej0Var.D(rk.j(j), rk.i(j), rrVar, i1.u);
        }
        boolean z = false;
        long jA = this.b ? j : rk.a(0, 0, 10, j);
        if (list.size() == 1) {
            zi0 zi0Var = (zi0) list.get(0);
            Object objM = zi0Var.m();
            x9 x9Var = objM instanceof x9 ? (x9) objM : null;
            if (x9Var != null ? x9Var.r : false) {
                int iJ = rk.j(j);
                int i = rk.i(j);
                int iJ2 = rk.j(j);
                int i2 = rk.i(j);
                if (iJ2 >= 0 && i2 >= 0) {
                    z = true;
                }
                if (!z) {
                    f60.O("width(" + iJ2 + ") and height(" + i2 + ") must be >= 0");
                    throw null;
                }
                vs0VarB = zi0Var.b(hm.C(iJ2, iJ2, i2, i2));
                iMax = iJ;
                iMax2 = i;
            } else {
                vs0 vs0VarB2 = zi0Var.b(jA);
                iMax = Math.max(rk.j(j), vs0VarB2.d);
                iMax2 = Math.max(rk.i(j), vs0VarB2.e);
                vs0VarB = vs0VarB2;
            }
            return ej0Var.D(iMax, iMax2, rrVar, new ba(vs0VarB, zi0Var, ej0Var, iMax, iMax2, this));
        }
        vs0[] vs0VarArr = new vs0[list.size()];
        yv0 yv0Var = new yv0();
        yv0Var.d = rk.j(j);
        yv0 yv0Var2 = new yv0();
        yv0Var2.d = rk.i(j);
        int size = list.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            zi0 zi0Var2 = (zi0) list.get(i3);
            Object objM2 = zi0Var2.m();
            x9 x9Var2 = objM2 instanceof x9 ? (x9) objM2 : null;
            if (x9Var2 != null ? x9Var2.r : false) {
                z2 = true;
            } else {
                vs0 vs0VarB3 = zi0Var2.b(jA);
                vs0VarArr[i3] = vs0VarB3;
                yv0Var.d = Math.max(yv0Var.d, vs0VarB3.d);
                yv0Var2.d = Math.max(yv0Var2.d, vs0VarB3.e);
            }
        }
        if (z2) {
            int i4 = yv0Var.d;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = yv0Var2.d;
            long jA2 = hm.a(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                zi0 zi0Var3 = (zi0) list.get(i7);
                Object objM3 = zi0Var3.m();
                x9 x9Var3 = objM3 instanceof x9 ? (x9) objM3 : null;
                if (x9Var3 != null ? x9Var3.r : false) {
                    vs0VarArr[i7] = zi0Var3.b(jA2);
                }
            }
        }
        return ej0Var.D(yv0Var.d, yv0Var2.d, rrVar, new ca(vs0VarArr, list, ej0Var, yv0Var, yv0Var2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        return this.a.equals(daVar.a) && this.b == daVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
