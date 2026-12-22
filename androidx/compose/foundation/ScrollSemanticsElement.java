package androidx.compose.foundation;

import defpackage.g60;
import defpackage.o01;
import defpackage.ok0;
import defpackage.q01;
import defpackage.r71;
import defpackage.uk0;
import defpackage.um;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends uk0 {
    public final q01 a;
    public final boolean b;
    public final um c;
    public final boolean d;

    public ScrollSemanticsElement(q01 q01Var, boolean z, um umVar, boolean z2) {
        this.a = q01Var;
        this.b = z;
        this.c = umVar;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return g60.p(this.a, scrollSemanticsElement.a) && this.b == scrollSemanticsElement.b && g60.p(this.c, scrollSemanticsElement.c) && this.d == scrollSemanticsElement.d;
    }

    public final int hashCode() {
        int iB = r71.b(this.a.hashCode() * 31, 31, this.b);
        um umVar = this.c;
        return Boolean.hashCode(false) + r71.b((iB + (umVar == null ? 0 : umVar.hashCode())) * 31, 31, this.d);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        o01 o01Var = new o01();
        o01Var.q = this.a;
        o01Var.r = this.b;
        return o01Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        o01 o01Var = (o01) ok0Var;
        o01Var.q = this.a;
        o01Var.r = this.b;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.a + ", reverseScrolling=" + this.b + ", flingBehavior=" + this.c + ", isScrollable=" + this.d + ", isVertical=false)";
    }
}
