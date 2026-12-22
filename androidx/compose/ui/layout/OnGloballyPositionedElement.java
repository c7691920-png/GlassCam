package androidx.compose.ui.layout;

import defpackage.ok0;
import defpackage.qo0;
import defpackage.uk0;
import defpackage.x5;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends uk0 {
    public final x5 a;

    public OnGloballyPositionedElement(x5 x5Var) {
        this.a = x5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.a == ((OnGloballyPositionedElement) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        qo0 qo0Var = new qo0();
        qo0Var.q = this.a;
        return qo0Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((qo0) ok0Var).q = this.a;
    }
}
