package androidx.compose.foundation;

import defpackage.g60;
import defpackage.i11;
import defpackage.ok0;
import defpackage.q01;
import defpackage.r71;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends uk0 {
    public final q01 a;
    public final boolean b;

    public ScrollingLayoutElement(q01 q01Var, boolean z) {
        this.a = q01Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return g60.p(this.a, scrollingLayoutElement.a) && this.b == scrollingLayoutElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + r71.b(this.a.hashCode() * 31, 31, this.b);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        i11 i11Var = new i11();
        i11Var.q = this.a;
        i11Var.r = this.b;
        return i11Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        i11 i11Var = (i11) ok0Var;
        i11Var.q = this.a;
        i11Var.r = this.b;
    }
}
