package androidx.compose.ui.focus;

import defpackage.g60;
import defpackage.i1;
import defpackage.nv;
import defpackage.ok0;
import defpackage.pv;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends uk0 {
    public final nv a;

    public FocusPropertiesElement(nv nvVar) {
        this.a = nvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && g60.p(this.a, ((FocusPropertiesElement) obj).a);
    }

    public final int hashCode() {
        return i1.C.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        pv pvVar = new pv();
        pvVar.q = this.a;
        return pvVar;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((pv) ok0Var).q = this.a;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.a + ')';
    }
}
