package androidx.compose.ui.layout;

import defpackage.f80;
import defpackage.g60;
import defpackage.hx;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends uk0 {
    public final hx a;

    public LayoutElement(hx hxVar) {
        this.a = hxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && g60.p(this.a, ((LayoutElement) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        f80 f80Var = new f80();
        f80Var.q = this.a;
        return f80Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((f80) ok0Var).q = this.a;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.a + ')';
    }
}
