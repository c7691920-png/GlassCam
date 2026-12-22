package androidx.compose.foundation;

import defpackage.g40;
import defpackage.g60;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class HoverableElement extends uk0 {
    public final ol0 a;

    public HoverableElement(ol0 ol0Var) {
        this.a = ol0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && g60.p(((HoverableElement) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        g40 g40Var = new g40();
        g40Var.q = this.a;
        return g40Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        g40 g40Var = (g40) ok0Var;
        ol0 ol0Var = g40Var.q;
        ol0 ol0Var2 = this.a;
        if (g60.p(ol0Var, ol0Var2)) {
            return;
        }
        g40Var.A0();
        g40Var.q = ol0Var2;
    }
}
