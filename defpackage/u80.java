package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u80 implements r81, ej0 {
    public final /* synthetic */ w80 d;
    public final /* synthetic */ b90 e;

    public u80(b90 b90Var) {
        this.e = b90Var;
        this.d = b90Var.k;
    }

    @Override // defpackage.r81
    public final List A(Object obj, gx gxVar) {
        b90 b90Var = this.e;
        l80 l80Var = (l80) b90Var.j.get(obj);
        List listM = l80Var != null ? l80Var.m() : null;
        if (listM != null) {
            return listM;
        }
        lm0 lm0Var = b90Var.p;
        int i = lm0Var.f;
        int i2 = b90Var.h;
        if (i < i2) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i == i2) {
            lm0Var.b(obj);
        } else {
            Object[] objArr = lm0Var.d;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        b90Var.h++;
        HashMap map = b90Var.m;
        if (!map.containsKey(obj)) {
            b90Var.o.put(obj, b90Var.g(obj, gxVar));
            l80 l80Var2 = b90Var.d;
            if (l80Var2.C.c == LayoutNode$LayoutState.f) {
                l80Var2.O(true);
            } else {
                l80.P(l80Var2, true, 6);
            }
        }
        l80 l80Var3 = (l80) map.get(obj);
        if (l80Var3 == null) {
            return qr.d;
        }
        List listU = l80Var3.C.r.U();
        im0 im0Var = (im0) listU;
        int i3 = im0Var.d.f;
        for (int i4 = 0; i4 < i3; i4++) {
            ((r80) im0Var.get(i4)).H.b = true;
        }
        return listU;
    }

    @Override // defpackage.rn
    public final long C(long j) {
        return this.d.C(j);
    }

    @Override // defpackage.ej0
    public final dj0 D(int i, int i2, Map map, ex exVar) {
        return this.d.O(i, i2, map, exVar);
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return this.d.F(f);
    }

    @Override // defpackage.rn
    public final float J(float f) {
        return this.d.getDensity() * f;
    }

    @Override // defpackage.rn
    public final float L(long j) {
        return this.d.L(j);
    }

    @Override // defpackage.ej0
    public final dj0 O(int i, int i2, Map map, ex exVar) {
        return this.d.O(i, i2, map, exVar);
    }

    @Override // defpackage.rn
    public final long X(float f) {
        return this.d.X(f);
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        return this.d.d0(j);
    }

    @Override // defpackage.rn
    public final float e0(float f) {
        return f / this.d.getDensity();
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d.e;
    }

    @Override // defpackage.e60
    public final LayoutDirection getLayoutDirection() {
        return this.d.d;
    }

    @Override // defpackage.rn
    public final int h(float f) {
        return this.d.h(f);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.d.f;
    }

    @Override // defpackage.e60
    public final boolean z() {
        return this.d.z();
    }
}
