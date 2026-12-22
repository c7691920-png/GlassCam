package defpackage;

import androidx.compose.ui.layout.IntrinsicMinMax;
import androidx.compose.ui.layout.IntrinsicWidthHeight;

/* JADX INFO: loaded from: classes.dex */
public final class ym implements zi0 {
    public final zi0 d;
    public final IntrinsicMinMax e;
    public final IntrinsicWidthHeight f;

    public ym(zi0 zi0Var, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
        this.d = zi0Var;
        this.e = intrinsicMinMax;
        this.f = intrinsicWidthHeight;
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        return this.d.H(i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        return this.d.K(i);
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        IntrinsicWidthHeight intrinsicWidthHeight = IntrinsicWidthHeight.d;
        IntrinsicMinMax intrinsicMinMax = IntrinsicMinMax.e;
        IntrinsicMinMax intrinsicMinMax2 = this.e;
        IntrinsicWidthHeight intrinsicWidthHeight2 = this.f;
        zi0 zi0Var = this.d;
        if (intrinsicWidthHeight2 == intrinsicWidthHeight) {
            return new iu(intrinsicMinMax2 == intrinsicMinMax ? zi0Var.H(rk.g(j)) : zi0Var.y(rk.g(j)), rk.c(j) ? rk.g(j) : 32767, 0);
        }
        return new iu(rk.d(j) ? rk.h(j) : 32767, intrinsicMinMax2 == intrinsicMinMax ? zi0Var.c(rk.h(j)) : zi0Var.K(rk.h(j)), 0);
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        return this.d.c(i);
    }

    @Override // defpackage.zi0
    public final Object m() {
        return this.d.m();
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        return this.d.y(i);
    }
}
