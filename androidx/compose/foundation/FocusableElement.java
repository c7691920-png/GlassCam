package androidx.compose.foundation;

import defpackage.aw;
import defpackage.g60;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends uk0 {
    public final ol0 a;

    public FocusableElement(ol0 ol0Var) {
        this.a = ol0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return g60.p(this.a, ((FocusableElement) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        ol0 ol0Var = this.a;
        if (ol0Var != null) {
            return ol0Var.hashCode();
        }
        return 0;
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new aw(this.a);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((aw) ok0Var).B0(this.a);
    }
}
