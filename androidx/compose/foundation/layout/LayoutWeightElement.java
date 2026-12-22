package androidx.compose.foundation.layout;

import defpackage.c90;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends uk0 {
    public final float a;
    public final boolean b;

    public LayoutWeightElement(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.a == layoutWeightElement.a && this.b == layoutWeightElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        c90 c90Var = new c90();
        c90Var.q = this.a;
        c90Var.r = this.b;
        return c90Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        c90 c90Var = (c90) ok0Var;
        c90Var.q = this.a;
        c90Var.r = this.b;
    }
}
