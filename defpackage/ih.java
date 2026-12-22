package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ih implements cj0, py0 {
    public final y7 a;
    public final h9 b;

    public ih(y7 y7Var, h9 h9Var) {
        this.a = y7Var;
        this.b = h9Var;
    }

    @Override // defpackage.py0
    public final dj0 a(vs0[] vs0VarArr, ej0 ej0Var, int[] iArr, int i, int i2) {
        return ej0Var.D(i2, i, rr.d, new hh(vs0VarArr, this, i2, ej0Var, iArr));
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        return go0.i(this, rk.i(j), rk.j(j), rk.g(j), rk.h(j), ej0Var.h(this.a.a()), ej0Var, list, new vs0[list.size()], list.size());
    }

    @Override // defpackage.cj0
    public final int c(e60 e60Var, List list, int i) {
        int iH = e60Var.h(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            zi0 zi0Var = (zi0) list.get(i3);
            float fG = eo0.g(eo0.f(zi0Var));
            int iC = zi0Var.c(i);
            if (fG == 0.0f) {
                i2 += iC;
            } else if (fG > 0.0f) {
                f += fG;
                iMax = Math.max(iMax, Math.round(iC / fG));
            }
        }
        return ((list.size() - 1) * iH) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.cj0
    public final int d(e60 e60Var, List list, int i) {
        int iH = e60Var.h(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            zi0 zi0Var = (zi0) list.get(i3);
            float fG = eo0.g(eo0.f(zi0Var));
            int iK = zi0Var.K(i);
            if (fG == 0.0f) {
                i2 += iK;
            } else if (fG > 0.0f) {
                f += fG;
                iMax = Math.max(iMax, Math.round(iK / fG));
            }
        }
        return ((list.size() - 1) * iH) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.py0
    public final int e(vs0 vs0Var) {
        return vs0Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) obj;
        return this.a.equals(ihVar.a) && this.b.equals(ihVar.b);
    }

    @Override // defpackage.py0
    public final void f(int i, ej0 ej0Var, int[] iArr, int[] iArr2) {
        this.a.d(i, ej0Var, iArr, iArr2);
    }

    @Override // defpackage.cj0
    public final int g(e60 e60Var, List list, int i) {
        int iH = e60Var.h(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iH, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            zi0 zi0Var = (zi0) list.get(i2);
            float fG = eo0.g(eo0.f(zi0Var));
            if (fG == 0.0f) {
                int iMin2 = Math.min(zi0Var.c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, zi0Var.H(iMin2));
            } else if (fG > 0.0f) {
                f += fG;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            zi0 zi0Var2 = (zi0) list.get(i3);
            float fG2 = eo0.g(eo0.f(zi0Var2));
            if (fG2 > 0.0f) {
                iMax = Math.max(iMax, zi0Var2.H(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.cj0
    public final int h(e60 e60Var, List list, int i) {
        int iH = e60Var.h(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iH, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            zi0 zi0Var = (zi0) list.get(i2);
            float fG = eo0.g(eo0.f(zi0Var));
            if (fG == 0.0f) {
                int iMin2 = Math.min(zi0Var.c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, zi0Var.y(iMin2));
            } else if (fG > 0.0f) {
                f += fG;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            zi0 zi0Var2 = (zi0) list.get(i3);
            float fG2 = eo0.g(eo0.f(zi0Var2));
            if (fG2 > 0.0f) {
                iMax = Math.max(iMax, zi0Var2.y(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.py0
    public final long i(int i, int i2, int i3, boolean z) {
        if (!z) {
            return hm.a(0, i3, i, i2);
        }
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iJ = hm.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return hm.a(Math.min(iJ, 0), i3 != Integer.MAX_VALUE ? Math.min(iJ, i3) : Integer.MAX_VALUE, iMin, iMin2);
    }

    @Override // defpackage.py0
    public final int j(vs0 vs0Var) {
        return vs0Var.d;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}
