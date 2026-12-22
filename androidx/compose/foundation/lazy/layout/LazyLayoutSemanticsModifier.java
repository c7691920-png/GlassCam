package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import defpackage.ca0;
import defpackage.g60;
import defpackage.ga0;
import defpackage.hl0;
import defpackage.j70;
import defpackage.ok0;
import defpackage.r71;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends uk0 {
    public final j70 a;
    public final ca0 b;
    public final Orientation c;
    public final boolean d;
    public final boolean e;

    public LazyLayoutSemanticsModifier(j70 j70Var, ca0 ca0Var, Orientation orientation, boolean z, boolean z2) {
        this.a = j70Var;
        this.b = ca0Var;
        this.c = orientation;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.a == lazyLayoutSemanticsModifier.a && g60.p(this.b, lazyLayoutSemanticsModifier.b) && this.c == lazyLayoutSemanticsModifier.c && this.d == lazyLayoutSemanticsModifier.d && this.e == lazyLayoutSemanticsModifier.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + r71.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new ga0(this.a, this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ga0 ga0Var = (ga0) ok0Var;
        ga0Var.q = this.a;
        ga0Var.r = this.b;
        Orientation orientation = ga0Var.s;
        Orientation orientation2 = this.c;
        if (orientation != orientation2) {
            ga0Var.s = orientation2;
            hl0.h(ga0Var);
        }
        boolean z = ga0Var.t;
        boolean z2 = this.d;
        boolean z3 = this.e;
        if (z == z2 && ga0Var.u == z3) {
            return;
        }
        ga0Var.t = z2;
        ga0Var.u = z3;
        ga0Var.y0();
        hl0.h(ga0Var);
    }
}
