package androidx.compose.foundation.lazy.layout;

import defpackage.aa0;
import defpackage.g60;
import defpackage.gd1;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends uk0 {
    public final aa0 a;

    public TraversablePrefetchStateModifierElement(aa0 aa0Var) {
        this.a = aa0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && g60.p(this.a, ((TraversablePrefetchStateModifierElement) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        gd1 gd1Var = new gd1();
        gd1Var.q = this.a;
        return gd1Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((gd1) ok0Var).q = this.a;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.a + ')';
    }
}
