package androidx.compose.foundation.layout;

import defpackage.cp;
import defpackage.h41;
import defpackage.ok0;
import defpackage.uk0;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends uk0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;

    public SizeElement(float f, float f2, float f3, float f4, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return cp.a(this.a, sizeElement.a) && cp.a(this.b, sizeElement.b) && cp.a(this.c, sizeElement.c) && cp.a(this.d, sizeElement.d) && this.e == sizeElement.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + z1.g(this.d, z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        h41 h41Var = new h41();
        h41Var.q = this.a;
        h41Var.r = this.b;
        h41Var.s = this.c;
        h41Var.t = this.d;
        h41Var.u = this.e;
        return h41Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        h41 h41Var = (h41) ok0Var;
        h41Var.q = this.a;
        h41Var.r = this.b;
        h41Var.s = this.c;
        h41Var.t = this.d;
        h41Var.u = this.e;
    }
}
