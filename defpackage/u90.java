package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u90 implements ej0 {
    public final p90 d;
    public final r81 e;
    public final ma0 f;
    public final HashMap g = new HashMap();

    public u90(p90 p90Var, r81 r81Var) {
        this.d = p90Var;
        this.e = r81Var;
        this.f = (ma0) p90Var.b.a();
    }

    @Override // defpackage.rn
    public final long C(long j) {
        return this.e.C(j);
    }

    @Override // defpackage.ej0
    public final dj0 D(int i, int i2, Map map, ex exVar) {
        return this.e.D(i, i2, map, exVar);
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return this.e.F(f);
    }

    @Override // defpackage.rn
    public final float J(float f) {
        return this.e.J(f);
    }

    @Override // defpackage.rn
    public final float L(long j) {
        return this.e.L(j);
    }

    @Override // defpackage.ej0
    public final dj0 O(int i, int i2, Map map, ex exVar) {
        return this.e.O(i, i2, map, exVar);
    }

    @Override // defpackage.rn
    public final long X(float f) {
        return this.e.X(f);
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        return this.e.d0(j);
    }

    @Override // defpackage.rn
    public final float e0(float f) {
        return this.e.e0(f);
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.e.getDensity();
    }

    @Override // defpackage.e60
    public final LayoutDirection getLayoutDirection() {
        return this.e.getLayoutDirection();
    }

    @Override // defpackage.rn
    public final int h(float f) {
        return this.e.h(f);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.e.p();
    }

    @Override // defpackage.e60
    public final boolean z() {
        return this.e.z();
    }
}
