package androidx.compose.foundation;

import defpackage.a50;
import defpackage.g60;
import defpackage.mn;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.uk0;
import defpackage.z40;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends uk0 {
    public final ol0 a;
    public final a50 b;

    public IndicationModifierElement(ol0 ol0Var, a50 a50Var) {
        this.a = ol0Var;
        this.b = a50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return g60.p(this.a, indicationModifierElement.a) && g60.p(this.b, indicationModifierElement.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        mn mnVarB = this.b.b(this.a);
        z40 z40Var = new z40();
        z40Var.s = mnVarB;
        z40Var.y0(mnVarB);
        return z40Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        z40 z40Var = (z40) ok0Var;
        mn mnVarB = this.b.b(this.a);
        z40Var.z0(z40Var.s);
        z40Var.s = mnVarB;
        z40Var.y0(mnVarB);
    }
}
