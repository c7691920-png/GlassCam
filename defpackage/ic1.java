package defpackage;

import androidx.compose.material3.c;
import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class ic1 extends ok0 implements a {
    public ol0 q;
    public boolean r;
    public boolean s;
    public j6 t;
    public j6 u;
    public float v;
    public float w;

    @Override // androidx.compose.ui.node.a
    public final dj0 W(ej0 ej0Var, zi0 zi0Var, long j) {
        float f;
        boolean z = false;
        boolean z2 = (zi0Var.c(rk.h(j)) == 0 || zi0Var.H(rk.g(j)) == 0) ? false : true;
        if (this.s) {
            f = j91.a;
        } else {
            f = (z2 || this.r) ? c.a : c.b;
        }
        float fJ = ej0Var.J(f);
        j6 j6Var = this.u;
        int iFloatValue = (int) (j6Var != null ? ((Number) j6Var.c()).floatValue() : fJ);
        if (iFloatValue >= 0 && iFloatValue >= 0) {
            z = true;
        }
        if (!z) {
            f60.O("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
            throw null;
        }
        vs0 vs0VarB = zi0Var.b(hm.C(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fJ2 = ej0Var.J((c.d - ej0Var.e0(fJ)) / 2.0f);
        float fJ3 = ej0Var.J((c.c - c.a) - c.e);
        boolean z3 = this.s;
        if (z3 && this.r) {
            fJ2 = fJ3 - ej0Var.J(j91.e);
        } else if (z3 && !this.r) {
            fJ2 = ej0Var.J(j91.e);
        } else if (this.r) {
            fJ2 = fJ3;
        }
        j6 j6Var2 = this.u;
        Float f2 = j6Var2 != null ? (Float) j6Var2.e.getValue() : null;
        if (f2 == null || f2.floatValue() != fJ) {
            yi0.y(m0(), null, null, new ec1(this, fJ, null), 3);
        }
        j6 j6Var3 = this.t;
        Float f3 = j6Var3 != null ? (Float) j6Var3.e.getValue() : null;
        if (f3 == null || f3.floatValue() != fJ2) {
            yi0.y(m0(), null, null, new fc1(this, fJ2, null), 3);
        }
        if (Float.isNaN(this.w) && Float.isNaN(this.v)) {
            this.w = fJ;
            this.v = fJ2;
        }
        return ej0Var.D(iFloatValue, iFloatValue, rr.d, new gc1(vs0VarB, this, fJ2));
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.ok0
    public final void q0() {
        yi0.y(m0(), null, null, new hc1(this, null), 3);
    }
}
