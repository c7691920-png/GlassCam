package androidx.compose.foundation;

import defpackage.g60;
import defpackage.ok0;
import defpackage.sg;
import defpackage.t31;
import defpackage.ta;
import defpackage.uk0;
import defpackage.v8;
import defpackage.z1;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends uk0 {
    public final long a;
    public final ta b;
    public final float c;
    public final t31 d;

    public BackgroundElement(long j, ta taVar, float f, t31 t31Var, int i) {
        j = (i & 1) != 0 ? sg.g : j;
        taVar = (i & 2) != 0 ? null : taVar;
        this.a = j;
        this.b = taVar;
        this.c = f;
        this.d = t31Var;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && sg.c(this.a, backgroundElement.a) && g60.p(this.b, backgroundElement.b) && this.c == backgroundElement.c && g60.p(this.d, backgroundElement.d);
    }

    public final int hashCode() {
        int i = sg.h;
        int iHashCode = Long.hashCode(this.a) * 31;
        ta taVar = this.b;
        return this.d.hashCode() + z1.g(this.c, (iHashCode + (taVar != null ? taVar.hashCode() : 0)) * 31, 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        v8 v8Var = new v8();
        v8Var.q = this.a;
        v8Var.r = this.b;
        v8Var.s = this.c;
        v8Var.t = this.d;
        v8Var.u = 9205357640488583168L;
        return v8Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        v8 v8Var = (v8) ok0Var;
        v8Var.q = this.a;
        v8Var.r = this.b;
        v8Var.s = this.c;
        v8Var.t = this.d;
    }
}
