package androidx.compose.ui.input.nestedscroll;

import defpackage.b;
import defpackage.dn0;
import defpackage.g60;
import defpackage.hm;
import defpackage.hn0;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends uk0 {
    public final dn0 a;

    public NestedScrollElement(dn0 dn0Var) {
        this.a = dn0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        nestedScrollElement.getClass();
        Object obj2 = hm.a;
        return obj2.equals(obj2) && g60.p(nestedScrollElement.a, this.a);
    }

    public final int hashCode() {
        int iHashCode = hm.a.hashCode() * 31;
        dn0 dn0Var = this.a;
        return iHashCode + (dn0Var != null ? dn0Var.hashCode() : 0);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new hn0(hm.a, this.a);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        hn0 hn0Var = (hn0) ok0Var;
        hn0Var.q = hm.a;
        dn0 dn0Var = hn0Var.r;
        if (dn0Var.a == hn0Var) {
            dn0Var.a = null;
        }
        dn0 dn0Var2 = this.a;
        if (dn0Var2 == null) {
            hn0Var.r = new dn0();
        } else if (!dn0Var2.equals(dn0Var)) {
            hn0Var.r = dn0Var2;
        }
        if (hn0Var.p) {
            dn0 dn0Var3 = hn0Var.r;
            dn0Var3.a = hn0Var;
            dn0Var3.b = new b(11, hn0Var);
            dn0Var3.c = hn0Var.m0();
        }
    }
}
