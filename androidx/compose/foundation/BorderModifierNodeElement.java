package androidx.compose.foundation;

import defpackage.cp;
import defpackage.eb;
import defpackage.g60;
import defpackage.ok0;
import defpackage.t31;
import defpackage.t9;
import defpackage.ta;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends uk0 {
    public final float a;
    public final ta b;
    public final t31 c;

    public BorderModifierNodeElement(float f, ta taVar, t31 t31Var) {
        this.a = f;
        this.b = taVar;
        this.c = t31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return cp.a(this.a, borderModifierNodeElement.a) && g60.p(this.b, borderModifierNodeElement.b) && g60.p(this.c, borderModifierNodeElement.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new t9(this.a, this.b, this.c);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        t9 t9Var = (t9) ok0Var;
        float f = t9Var.t;
        float f2 = this.a;
        boolean zA = cp.a(f, f2);
        eb ebVar = t9Var.w;
        if (!zA) {
            t9Var.t = f2;
            ebVar.y0();
        }
        ta taVar = t9Var.u;
        ta taVar2 = this.b;
        if (!g60.p(taVar, taVar2)) {
            t9Var.u = taVar2;
            ebVar.y0();
        }
        t31 t31Var = t9Var.v;
        t31 t31Var2 = this.c;
        if (g60.p(t31Var, t31Var2)) {
            return;
        }
        t9Var.v = t31Var2;
        ebVar.y0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) cp.b(this.a)) + ", brush=" + this.b + ", shape=" + this.c + ')';
    }
}
