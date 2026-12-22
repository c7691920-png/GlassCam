package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sy0 implements cj0, py0 {
    public final u7 a;
    public final i9 b;

    public sy0(u7 u7Var, i9 i9Var) {
        this.a = u7Var;
        this.b = i9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.py0
    public final dj0 a(vs0[] vs0VarArr, ej0 ej0Var, int[] iArr, int i, int i2) {
        return ej0Var.D(i, i2, rr.d, new wn(vs0VarArr, this, i2, iArr, 2));
    }

    @Override // defpackage.cj0
    public final dj0 b(ej0 ej0Var, List list, long j) {
        return go0.i(this, rk.j(j), rk.i(j), rk.h(j), rk.g(j), ej0Var.h(this.a.a()), ej0Var, list, new vs0[list.size()], list.size());
    }

    @Override // defpackage.cj0
    public final int c(e60 e60Var, List list, int i) {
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
                int iMin2 = Math.min(zi0Var.H(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, zi0Var.c(iMin2));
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
                iMax = Math.max(iMax, zi0Var2.c(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.cj0
    public final int d(e60 e60Var, List list, int i) {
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
                int iMin2 = Math.min(zi0Var.H(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, zi0Var.K(iMin2));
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
                iMax = Math.max(iMax, zi0Var2.K(iRound != Integer.MAX_VALUE ? Math.round(iRound * fG2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.py0
    public final int e(vs0 vs0Var) {
        return vs0Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy0)) {
            return false;
        }
        sy0 sy0Var = (sy0) obj;
        return g60.p(this.a, sy0Var.a) && this.b.equals(sy0Var.b);
    }

    @Override // defpackage.py0
    public final void f(int i, ej0 ej0Var, int[] iArr, int[] iArr2) {
        this.a.b(ej0Var, i, iArr, ej0Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.cj0
    public final int g(e60 e60Var, List list, int i) {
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
            int iH2 = zi0Var.H(i);
            if (fG == 0.0f) {
                i2 += iH2;
            } else if (fG > 0.0f) {
                f += fG;
                iMax = Math.max(iMax, Math.round(iH2 / fG));
            }
        }
        return ((list.size() - 1) * iH) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.cj0
    public final int h(e60 e60Var, List list, int i) {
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
            int iY = zi0Var.y(i);
            if (fG == 0.0f) {
                i2 += iY;
            } else if (fG > 0.0f) {
                f += fG;
                iMax = Math.max(iMax, Math.round(iY / fG));
            }
        }
        return ((list.size() - 1) * iH) + Math.round(iMax * f) + i2;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.py0
    public final long i(int i, int i2, int i3, boolean z) {
        if (!z) {
            return hm.a(i, i2, 0, i3);
        }
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iJ = hm.j(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return hm.a(iMin, iMin2, Math.min(iJ, 0), i3 != Integer.MAX_VALUE ? Math.min(iJ, i3) : Integer.MAX_VALUE);
    }

    @Override // defpackage.py0
    public final int j(vs0 vs0Var) {
        return vs0Var.e;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ')';
    }
}
