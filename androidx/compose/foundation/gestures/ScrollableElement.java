package androidx.compose.foundation.gestures;

import defpackage.dl;
import defpackage.g11;
import defpackage.g60;
import defpackage.h11;
import defpackage.hl0;
import defpackage.oa;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.p11;
import defpackage.r71;
import defpackage.tq0;
import defpackage.uk0;
import defpackage.um;
import defpackage.yz0;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends uk0 {
    public final h11 a;
    public final Orientation b;
    public final tq0 c;
    public final boolean d;
    public final boolean e;
    public final um f;
    public final ol0 g;
    public final oa h;

    public ScrollableElement(oa oaVar, um umVar, ol0 ol0Var, tq0 tq0Var, h11 h11Var, Orientation orientation, boolean z, boolean z2) {
        this.a = h11Var;
        this.b = orientation;
        this.c = tq0Var;
        this.d = z;
        this.e = z2;
        this.f = umVar;
        this.g = ol0Var;
        this.h = oaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return g60.p(this.a, scrollableElement.a) && this.b == scrollableElement.b && g60.p(this.c, scrollableElement.c) && this.d == scrollableElement.d && this.e == scrollableElement.e && g60.p(this.f, scrollableElement.f) && g60.p(this.g, scrollableElement.g) && g60.p(this.h, scrollableElement.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        tq0 tq0Var = this.c;
        int iB = r71.b(r71.b((iHashCode + (tq0Var != null ? tq0Var.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
        um umVar = this.f;
        int iHashCode2 = (iB + (umVar != null ? umVar.hashCode() : 0)) * 31;
        ol0 ol0Var = this.g;
        int iHashCode3 = (iHashCode2 + (ol0Var != null ? ol0Var.hashCode() : 0)) * 31;
        oa oaVar = this.h;
        return iHashCode3 + (oaVar != null ? oaVar.hashCode() : 0);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        tq0 tq0Var = this.c;
        Orientation orientation = this.b;
        ol0 ol0Var = this.g;
        return new g11(this.h, this.f, ol0Var, tq0Var, this.a, orientation, this.d, this.e);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        boolean z;
        boolean z2;
        g11 g11Var = (g11) ok0Var;
        boolean z3 = g11Var.u;
        boolean z4 = this.d;
        boolean z5 = false;
        if (z3 != z4) {
            g11Var.G.e = z4;
            g11Var.D.q = z4;
            z = true;
        } else {
            z = false;
        }
        um umVar = this.f;
        um umVar2 = umVar == null ? g11Var.E : umVar;
        p11 p11Var = g11Var.F;
        h11 h11Var = p11Var.a;
        h11 h11Var2 = this.a;
        if (!g60.p(h11Var, h11Var2)) {
            p11Var.a = h11Var2;
            z5 = true;
        }
        tq0 tq0Var = this.c;
        p11Var.b = tq0Var;
        Orientation orientation = p11Var.d;
        Orientation orientation2 = this.b;
        if (orientation != orientation2) {
            p11Var.d = orientation2;
            z5 = true;
        }
        boolean z6 = p11Var.e;
        boolean z7 = this.e;
        if (z6 != z7) {
            p11Var.e = z7;
            z2 = true;
        } else {
            z2 = z5;
        }
        p11Var.c = umVar2;
        p11Var.f = g11Var.C;
        dl dlVar = g11Var.H;
        dlVar.q = orientation2;
        dlVar.s = z7;
        dlVar.t = this.h;
        g11Var.A = tq0Var;
        g11Var.B = umVar;
        yz0 yz0Var = yz0.r;
        Orientation orientation3 = p11Var.d;
        Orientation orientation4 = Orientation.d;
        g11Var.J0(yz0Var, z4, this.g, orientation3 == orientation4 ? orientation4 : Orientation.e, z2);
        if (z) {
            g11Var.J = null;
            g11Var.K = null;
            hl0.h(g11Var);
        }
    }
}
