package androidx.compose.ui.layout;

import defpackage.he0;
import defpackage.hm;
import defpackage.m60;
import defpackage.n50;
import defpackage.nk0;
import defpackage.zi0;

/* JADX INFO: loaded from: classes.dex */
public interface b extends nk0 {
    default int a(he0 he0Var, zi0 zi0Var, int i) {
        c cVar = new c(zi0Var, MeasuringIntrinsics$IntrinsicMinMax.e, MeasuringIntrinsics$IntrinsicWidthHeight.d);
        long jB = hm.b(0, i, 7);
        return ((n50) this).i(new m60(he0Var, he0Var.getLayoutDirection()), cVar, jB).f();
    }

    default int b(he0 he0Var, zi0 zi0Var, int i) {
        c cVar = new c(zi0Var, MeasuringIntrinsics$IntrinsicMinMax.d, MeasuringIntrinsics$IntrinsicWidthHeight.d);
        long jB = hm.b(0, i, 7);
        return ((n50) this).i(new m60(he0Var, he0Var.getLayoutDirection()), cVar, jB).f();
    }

    default int d(he0 he0Var, zi0 zi0Var, int i) {
        c cVar = new c(zi0Var, MeasuringIntrinsics$IntrinsicMinMax.e, MeasuringIntrinsics$IntrinsicWidthHeight.e);
        long jB = hm.b(i, 0, 13);
        return ((n50) this).i(new m60(he0Var, he0Var.getLayoutDirection()), cVar, jB).g();
    }

    default int e(he0 he0Var, zi0 zi0Var, int i) {
        c cVar = new c(zi0Var, MeasuringIntrinsics$IntrinsicMinMax.d, MeasuringIntrinsics$IntrinsicWidthHeight.e);
        long jB = hm.b(i, 0, 13);
        return ((n50) this).i(new m60(he0Var, he0Var.getLayoutDirection()), cVar, jB).g();
    }
}
