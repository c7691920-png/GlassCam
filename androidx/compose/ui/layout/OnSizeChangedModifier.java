package androidx.compose.ui.layout;

import defpackage.ex;
import defpackage.ok0;
import defpackage.so0;
import defpackage.uk0;
import defpackage.wi0;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends uk0 {
    public final ex a;

    public OnSizeChangedModifier(ex exVar) {
        this.a = exVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.a == ((OnSizeChangedModifier) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        so0 so0Var = new so0();
        so0Var.q = this.a;
        so0Var.r = wi0.l(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return so0Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        so0 so0Var = (so0) ok0Var;
        so0Var.q = this.a;
        so0Var.r = wi0.l(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
