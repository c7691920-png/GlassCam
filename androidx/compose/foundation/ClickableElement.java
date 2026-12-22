package androidx.compose.foundation;

import defpackage.a50;
import defpackage.cx;
import defpackage.dg;
import defpackage.g60;
import defpackage.hy0;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.r71;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends uk0 {
    public final ol0 a;
    public final a50 b;
    public final boolean c;
    public final String d;
    public final hy0 e;
    public final cx f;

    public ClickableElement(ol0 ol0Var, a50 a50Var, boolean z, String str, hy0 hy0Var, cx cxVar) {
        this.a = ol0Var;
        this.b = a50Var;
        this.c = z;
        this.d = str;
        this.e = hy0Var;
        this.f = cxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return g60.p(this.a, clickableElement.a) && g60.p(this.b, clickableElement.b) && this.c == clickableElement.c && g60.p(this.d, clickableElement.d) && g60.p(this.e, clickableElement.e) && this.f == clickableElement.f;
    }

    public final int hashCode() {
        ol0 ol0Var = this.a;
        int iHashCode = (ol0Var != null ? ol0Var.hashCode() : 0) * 31;
        a50 a50Var = this.b;
        int iB = r71.b((iHashCode + (a50Var != null ? a50Var.hashCode() : 0)) * 31, 31, this.c);
        String str = this.d;
        return this.f.hashCode() + ((((iB + (str != null ? str.hashCode() : 0)) * 31) + (this.e != null ? Integer.hashCode(2) : 0)) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new dg(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        ((dg) ok0Var).E0(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
