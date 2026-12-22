package androidx.compose.foundation.layout;

import defpackage.cp;
import defpackage.ok0;
import defpackage.uk0;
import defpackage.z1;
import defpackage.zq0;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends uk0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public PaddingElement(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if ((f < 0.0f && !cp.a(f, Float.NaN)) || ((f2 < 0.0f && !cp.a(f2, Float.NaN)) || ((f3 < 0.0f && !cp.a(f3, Float.NaN)) || (f4 < 0.0f && !cp.a(f4, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && cp.a(this.a, paddingElement.a) && cp.a(this.b, paddingElement.b) && cp.a(this.c, paddingElement.c) && cp.a(this.d, paddingElement.d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + z1.g(this.d, z1.g(this.c, z1.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        zq0 zq0Var = new zq0();
        zq0Var.q = this.a;
        zq0Var.r = this.b;
        zq0Var.s = this.c;
        zq0Var.t = this.d;
        zq0Var.u = true;
        return zq0Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        zq0 zq0Var = (zq0) ok0Var;
        zq0Var.q = this.a;
        zq0Var.r = this.b;
        zq0Var.s = this.c;
        zq0Var.t = this.d;
        zq0Var.u = true;
    }
}
