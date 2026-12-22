package androidx.compose.foundation.selection;

import defpackage.ex;
import defpackage.g60;
import defpackage.hl0;
import defpackage.hy0;
import defpackage.mc1;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.r71;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class ToggleableElement extends uk0 {
    public final boolean a;
    public final ol0 b;
    public final boolean c;
    public final hy0 d;
    public final ex e;

    public ToggleableElement(boolean z, ol0 ol0Var, boolean z2, hy0 hy0Var, ex exVar) {
        this.a = z;
        this.b = ol0Var;
        this.c = z2;
        this.d = hy0Var;
        this.e = exVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ToggleableElement.class != obj.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) obj;
        return this.a == toggleableElement.a && g60.p(this.b, toggleableElement.b) && g60.p(null, null) && this.c == toggleableElement.c && this.d.equals(toggleableElement.d) && this.e == toggleableElement.e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        ol0 ol0Var = this.b;
        return this.e.hashCode() + r71.a(2, r71.b((iHashCode + (ol0Var != null ? ol0Var.hashCode() : 0)) * 961, 31, this.c), 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        hy0 hy0Var = this.d;
        return new mc1(this.a, this.b, this.c, hy0Var, this.e);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        mc1 mc1Var = (mc1) ok0Var;
        boolean z = mc1Var.K;
        boolean z2 = this.a;
        if (z != z2) {
            mc1Var.K = z2;
            hl0.h(mc1Var);
        }
        mc1Var.L = this.e;
        mc1Var.E0(this.b, null, this.c, null, this.d, mc1Var.M);
    }
}
