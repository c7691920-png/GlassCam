package androidx.compose.ui.input.rotary;

import defpackage.g60;
import defpackage.i1;
import defpackage.ky0;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends uk0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        ((RotaryInputElement) obj).getClass();
        Object obj2 = i1.i;
        return obj2.equals(obj2) && g60.p(null, null);
    }

    public final int hashCode() {
        return i1.i.hashCode() * 31;
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        ky0 ky0Var = new ky0();
        ky0Var.q = i1.i;
        return ky0Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((ky0) ok0Var).q = i1.i;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + i1.i + ", onPreRotaryScrollEvent=null)";
    }
}
