package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class i01 {
    public final qr0 a = wk0.E(Boolean.FALSE, d2.M);

    public final void a(View view, e21 e21Var, pl plVar, Consumer<ScrollCaptureTarget> consumer) {
        lm0 lm0Var = new lm0(new j01[16]);
        k2.F(e21Var.a(), 0, new h01(lm0Var));
        final ex[] exVarArr = {yz0.o, yz0.p};
        lm0Var.p(new Comparator() { // from class: oh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (ex exVar : exVarArr) {
                    int iL = f60.l((Comparable) exVar.g(obj), (Comparable) exVar.g(obj2));
                    if (iL != 0) {
                        return iL;
                    }
                }
                return 0;
            }
        });
        j01 j01Var = (j01) (lm0Var.k() ? null : lm0Var.d[lm0Var.f - 1]);
        if (j01Var == null) {
            return;
        }
        gl glVarG = wi0.g(plVar);
        b21 b21Var = j01Var.a;
        w50 w50Var = j01Var.c;
        ij ijVar = new ij(b21Var, w50Var, glVarG, this);
        un0 un0Var = j01Var.d;
        vv0 vv0VarQ = wi0.D(un0Var).q(un0Var, true);
        long jD = vi1.d(w50Var.a, w50Var.b);
        ScrollCaptureTarget scrollCaptureTargetH = n00.h(view, new Rect(Math.round(vv0VarQ.a), Math.round(vv0VarQ.b), Math.round(vv0VarQ.c), Math.round(vv0VarQ.d)), new Point((int) (jD >> 32), (int) (jD & 4294967295L)), ijVar);
        scrollCaptureTargetH.setScrollBounds(go0.m(w50Var));
        consumer.accept(scrollCaptureTargetH);
    }
}
