package androidx.compose.ui.semantics;

import defpackage.ex;
import defpackage.kl;
import defpackage.nk0;
import defpackage.ok0;
import defpackage.s70;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends uk0 implements nk0 {
    public final boolean a;
    public final s70 b;

    /* JADX WARN: Multi-variable type inference failed */
    public AppendedSemanticsElement(ex exVar, boolean z) {
        this.a = z;
        this.b = (s70) exVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.a == appendedSemanticsElement.a && this.b.equals(appendedSemanticsElement.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        kl klVar = new kl();
        klVar.q = this.a;
        klVar.r = this.b;
        return klVar;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        kl klVar = (kl) ok0Var;
        klVar.q = this.a;
        klVar.r = this.b;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.a + ", properties=" + this.b + ')';
    }
}
