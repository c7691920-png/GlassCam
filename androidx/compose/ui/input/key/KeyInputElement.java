package androidx.compose.ui.input.key;

import defpackage.e3;
import defpackage.g60;
import defpackage.ok0;
import defpackage.q70;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends uk0 {
    public final e3 a;

    public KeyInputElement(e3 e3Var) {
        this.a = e3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyInputElement) {
            return this.a.equals(((KeyInputElement) obj).a) && g60.p(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        q70 q70Var = new q70();
        q70Var.q = this.a;
        return q70Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((q70) ok0Var).q = this.a;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.a + ", onPreKeyEvent=null)";
    }
}
