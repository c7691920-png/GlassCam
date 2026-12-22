package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ar0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ar0(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public final float a(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.d ? this.a : this.c;
    }

    public final float b(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.d ? this.c : this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ar0)) {
            return false;
        }
        ar0 ar0Var = (ar0) obj;
        return cp.a(this.a, ar0Var.a) && cp.a(this.b, ar0Var.b) && cp.a(this.c, ar0Var.c) && cp.a(this.d, ar0Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) cp.b(this.a)) + ", top=" + ((Object) cp.b(this.b)) + ", end=" + ((Object) cp.b(this.c)) + ", bottom=" + ((Object) cp.b(this.d)) + ')';
    }
}
