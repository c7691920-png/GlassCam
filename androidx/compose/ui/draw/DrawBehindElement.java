package androidx.compose.ui.draw;

import defpackage.ex;
import defpackage.g60;
import defpackage.jq;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends uk0 {
    public final ex a;

    public DrawBehindElement(ex exVar) {
        this.a = exVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && g60.p(this.a, ((DrawBehindElement) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        jq jqVar = new jq();
        jqVar.q = this.a;
        return jqVar;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((jq) ok0Var).q = this.a;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.a + ')';
    }
}
