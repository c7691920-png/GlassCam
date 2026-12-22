package androidx.compose.ui.layout;

import defpackage.d80;
import defpackage.g60;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class LayoutIdElement extends uk0 {
    public final Object a;

    public LayoutIdElement(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && g60.p(this.a, ((LayoutIdElement) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        d80 d80Var = new d80();
        d80Var.q = this.a;
        return d80Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((d80) ok0Var).q = this.a;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.a + ')';
    }
}
