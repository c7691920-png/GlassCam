package androidx.compose.ui.node;

import defpackage.iu;
import defpackage.rk;
import defpackage.vs0;
import defpackage.zi0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements zi0 {
    public final zi0 d;
    public final NodeMeasuringIntrinsics$IntrinsicMinMax e;
    public final NodeMeasuringIntrinsics$IntrinsicWidthHeight f;

    public b(zi0 zi0Var, NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax, NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
        this.d = zi0Var;
        this.e = nodeMeasuringIntrinsics$IntrinsicMinMax;
        this.f = nodeMeasuringIntrinsics$IntrinsicWidthHeight;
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
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight = NodeMeasuringIntrinsics$IntrinsicWidthHeight.d;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = NodeMeasuringIntrinsics$IntrinsicMinMax.e;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax2 = this.e;
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight2 = this.f;
        zi0 zi0Var = this.d;
        if (nodeMeasuringIntrinsics$IntrinsicWidthHeight2 == nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
            return new iu(nodeMeasuringIntrinsics$IntrinsicMinMax2 == nodeMeasuringIntrinsics$IntrinsicMinMax ? zi0Var.H(rk.g(j)) : zi0Var.y(rk.g(j)), rk.c(j) ? rk.g(j) : 32767, 2);
        }
        return new iu(rk.d(j) ? rk.h(j) : 32767, nodeMeasuringIntrinsics$IntrinsicMinMax2 == nodeMeasuringIntrinsics$IntrinsicMinMax ? zi0Var.c(rk.h(j)) : zi0Var.K(rk.h(j)), 2);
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
