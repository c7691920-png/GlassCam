package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m60 implements ej0, e60 {
    public final LayoutDirection d;
    public final /* synthetic */ e60 e;

    public m60(e60 e60Var, LayoutDirection layoutDirection) {
        this.d = layoutDirection;
        this.e = e60Var;
    }

    @Override // defpackage.rn
    public final long C(long j) {
        return this.e.C(j);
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
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new l60(i, i2, map);
        }
        g60.Z("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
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
        return this.d;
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
