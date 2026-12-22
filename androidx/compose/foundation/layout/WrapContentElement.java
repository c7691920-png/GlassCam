package androidx.compose.foundation.layout;

import defpackage.g60;
import defpackage.gx;
import defpackage.mi1;
import defpackage.ok0;
import defpackage.r71;
import defpackage.s70;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends uk0 {
    public final Direction a;
    public final boolean b;
    public final s70 c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(Direction direction, boolean z, gx gxVar, Object obj) {
        this.a = direction;
        this.b = z;
        this.c = (s70) gxVar;
        this.d = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.a == wrapContentElement.a && this.b == wrapContentElement.b && g60.p(this.d, wrapContentElement.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + r71.b(this.a.hashCode() * 31, 31, this.b);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        mi1 mi1Var = new mi1();
        mi1Var.q = this.a;
        mi1Var.r = this.b;
        mi1Var.s = this.c;
        return mi1Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        mi1 mi1Var = (mi1) ok0Var;
        mi1Var.q = this.a;
        mi1Var.r = this.b;
        mi1Var.s = this.c;
    }
}
