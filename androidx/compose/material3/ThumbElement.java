package androidx.compose.material3;

import defpackage.f60;
import defpackage.g60;
import defpackage.ic1;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class ThumbElement extends uk0 {
    public final ol0 a;
    public final boolean b;

    public ThumbElement(ol0 ol0Var, boolean z) {
        this.a = ol0Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return g60.p(this.a, thumbElement.a) && this.b == thumbElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        ic1 ic1Var = new ic1();
        ic1Var.q = this.a;
        ic1Var.r = this.b;
        ic1Var.v = Float.NaN;
        ic1Var.w = Float.NaN;
        return ic1Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ic1 ic1Var = (ic1) ok0Var;
        ic1Var.q = this.a;
        boolean z = ic1Var.r;
        boolean z2 = this.b;
        if (z != z2) {
            f60.v(ic1Var);
        }
        ic1Var.r = z2;
        if (ic1Var.u == null && !Float.isNaN(ic1Var.w)) {
            ic1Var.u = f60.a(ic1Var.w);
        }
        if (ic1Var.t != null || Float.isNaN(ic1Var.v)) {
            return;
        }
        ic1Var.t = f60.a(ic1Var.v);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.a + ", checked=" + this.b + ')';
    }
}
