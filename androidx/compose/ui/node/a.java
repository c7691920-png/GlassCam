package androidx.compose.ui.node;

import defpackage.dj0;
import defpackage.ej0;
import defpackage.he0;
import defpackage.hm;
import defpackage.m60;
import defpackage.mn;
import defpackage.zi0;

/* JADX INFO: loaded from: classes.dex */
public interface a extends mn {
    dj0 W(ej0 ej0Var, zi0 zi0Var, long j);

    default int a(he0 he0Var, zi0 zi0Var, int i) {
        return W(new m60(he0Var, he0Var.getLayoutDirection()), new b(zi0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.e, NodeMeasuringIntrinsics$IntrinsicWidthHeight.d), hm.b(0, i, 7)).f();
    }

    default int b(he0 he0Var, zi0 zi0Var, int i) {
        return W(new m60(he0Var, he0Var.getLayoutDirection()), new b(zi0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.d, NodeMeasuringIntrinsics$IntrinsicWidthHeight.d), hm.b(0, i, 7)).f();
    }

    default int d(he0 he0Var, zi0 zi0Var, int i) {
        return W(new m60(he0Var, he0Var.getLayoutDirection()), new b(zi0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.e, NodeMeasuringIntrinsics$IntrinsicWidthHeight.e), hm.b(i, 0, 13)).g();
    }

    default int e(he0 he0Var, zi0 zi0Var, int i) {
        return W(new m60(he0Var, he0Var.getLayoutDirection()), new b(zi0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.d, NodeMeasuringIntrinsics$IntrinsicWidthHeight.e), hm.b(i, 0, 13)).g();
    }
}
