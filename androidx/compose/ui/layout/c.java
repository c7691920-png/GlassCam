package androidx.compose.ui.layout;

import defpackage.iu;
import defpackage.rk;
import defpackage.vs0;
import defpackage.zi0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements zi0 {
    public final zi0 d;
    public final MeasuringIntrinsics$IntrinsicMinMax e;
    public final MeasuringIntrinsics$IntrinsicWidthHeight f;

    public c(zi0 zi0Var, MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax, MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight) {
        this.d = zi0Var;
        this.e = measuringIntrinsics$IntrinsicMinMax;
        this.f = measuringIntrinsics$IntrinsicWidthHeight;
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
        MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight = MeasuringIntrinsics$IntrinsicWidthHeight.d;
        MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax = MeasuringIntrinsics$IntrinsicMinMax.e;
        MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax2 = this.e;
        MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight2 = this.f;
        zi0 zi0Var = this.d;
        if (measuringIntrinsics$IntrinsicWidthHeight2 == measuringIntrinsics$IntrinsicWidthHeight) {
            return new iu(measuringIntrinsics$IntrinsicMinMax2 == measuringIntrinsics$IntrinsicMinMax ? zi0Var.H(rk.g(j)) : zi0Var.y(rk.g(j)), rk.c(j) ? rk.g(j) : 32767, 1);
        }
        return new iu(rk.d(j) ? rk.h(j) : 32767, measuringIntrinsics$IntrinsicMinMax2 == measuringIntrinsics$IntrinsicMinMax ? zi0Var.c(rk.h(j)) : zi0Var.K(rk.h(j)), 1);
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
