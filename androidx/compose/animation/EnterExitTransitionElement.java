package androidx.compose.animation;

import defpackage.ad1;
import defpackage.cs;
import defpackage.cx;
import defpackage.ds;
import defpackage.g60;
import defpackage.ns;
import defpackage.ok0;
import defpackage.uc1;
import defpackage.uk0;
import defpackage.wr;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends uk0 {
    public final ad1 a;
    public final uc1 b;
    public final uc1 c;
    public final ds d;
    public final ns e;
    public final cx f;
    public final wr g;

    public EnterExitTransitionElement(ad1 ad1Var, uc1 uc1Var, uc1 uc1Var2, ds dsVar, ns nsVar, cx cxVar, wr wrVar) {
        this.a = ad1Var;
        this.b = uc1Var;
        this.c = uc1Var2;
        this.d = dsVar;
        this.e = nsVar;
        this.f = cxVar;
        this.g = wrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return this.a.equals(enterExitTransitionElement.a) && g60.p(this.b, enterExitTransitionElement.b) && g60.p(this.c, enterExitTransitionElement.c) && g60.p(null, null) && this.d.equals(enterExitTransitionElement.d) && this.e.equals(enterExitTransitionElement.e) && g60.p(this.f, enterExitTransitionElement.f) && g60.p(this.g, enterExitTransitionElement.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        uc1 uc1Var = this.b;
        int iHashCode2 = (iHashCode + (uc1Var == null ? 0 : uc1Var.hashCode())) * 31;
        uc1 uc1Var2 = this.c;
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.a.hashCode() + ((this.d.a.hashCode() + ((iHashCode2 + (uc1Var2 != null ? uc1Var2.hashCode() : 0)) * 961)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new cs(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        cs csVar = (cs) ok0Var;
        csVar.q = this.a;
        csVar.r = this.b;
        csVar.s = this.c;
        csVar.t = this.d;
        csVar.u = this.e;
        csVar.v = this.f;
        csVar.w = this.g;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.a + ", sizeAnimation=" + this.b + ", offsetAnimation=" + this.c + ", slideAnimation=null, enter=" + this.d + ", exit=" + this.e + ", isEnabled=" + this.f + ", graphicsLayerBlock=" + this.g + ')';
    }
}
