package androidx.compose.foundation.text.modifiers;

import defpackage.d1;
import defpackage.f60;
import defpackage.fw;
import defpackage.g60;
import defpackage.hl0;
import defpackage.hm;
import defpackage.kr0;
import defpackage.ok0;
import defpackage.r71;
import defpackage.ub1;
import defpackage.uk0;
import defpackage.vb1;
import defpackage.wi0;
import defpackage.wk0;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends uk0 {
    public final String a;
    public final vb1 b;
    public final fw c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final d1 h;

    public TextStringSimpleElement(String str, vb1 vb1Var, fw fwVar, int i, boolean z, int i2, int i3, d1 d1Var) {
        this.a = str;
        this.b = vb1Var;
        this.c = fwVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = d1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return g60.p(this.h, textStringSimpleElement.h) && g60.p(this.a, textStringSimpleElement.a) && g60.p(this.b, textStringSimpleElement.b) && g60.p(this.c, textStringSimpleElement.c) && wk0.w(this.d, textStringSimpleElement.d) && this.e == textStringSimpleElement.e && this.f == textStringSimpleElement.f && this.g == textStringSimpleElement.g;
    }

    public final int hashCode() {
        int iB = (((r71.b(r71.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31, this.e) + this.f) * 31) + this.g) * 31;
        d1 d1Var = this.h;
        return iB + (d1Var != null ? d1Var.hashCode() : 0);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        ub1 ub1Var = new ub1();
        ub1Var.q = this.a;
        ub1Var.r = this.b;
        ub1Var.s = this.c;
        ub1Var.t = this.d;
        ub1Var.u = this.e;
        ub1Var.v = this.f;
        ub1Var.w = this.g;
        ub1Var.x = this.h;
        return ub1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        ub1 ub1Var = (ub1) ok0Var;
        d1 d1Var = ub1Var.x;
        d1 d1Var2 = this.h;
        boolean zP = g60.p(d1Var2, d1Var);
        ub1Var.x = d1Var2;
        boolean z4 = true;
        vb1 vb1Var = this.b;
        if (zP) {
            vb1 vb1Var2 = ub1Var.r;
            if (vb1Var == vb1Var2) {
                vb1Var.getClass();
            } else if (!vb1Var.a.b(vb1Var2.a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = ub1Var.q;
        String str2 = this.a;
        if (g60.p(str, str2)) {
            z2 = false;
        } else {
            ub1Var.q = str2;
            ub1Var.B = null;
            z2 = true;
        }
        vb1 vb1Var3 = ub1Var.r;
        vb1Var3.getClass();
        if (vb1Var3 != vb1Var) {
            if (g60.p(vb1Var3.b, vb1Var.b) && vb1Var3.a.a(vb1Var.a)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = true;
        }
        boolean z5 = !z3;
        ub1Var.r = vb1Var;
        int i = ub1Var.w;
        int i2 = this.g;
        if (i != i2) {
            ub1Var.w = i2;
            z5 = true;
        }
        int i3 = ub1Var.v;
        int i4 = this.f;
        if (i3 != i4) {
            ub1Var.v = i4;
            z5 = true;
        }
        boolean z6 = ub1Var.u;
        boolean z7 = this.e;
        if (z6 != z7) {
            ub1Var.u = z7;
            z5 = true;
        }
        fw fwVar = ub1Var.s;
        fw fwVar2 = this.c;
        if (!g60.p(fwVar, fwVar2)) {
            ub1Var.s = fwVar2;
            z5 = true;
        }
        int i5 = ub1Var.t;
        int i6 = this.d;
        if (wk0.w(i5, i6)) {
            z4 = z5;
        } else {
            ub1Var.t = i6;
        }
        if (z2 || z4) {
            kr0 kr0VarY0 = ub1Var.y0();
            String str3 = ub1Var.q;
            vb1 vb1Var4 = ub1Var.r;
            fw fwVar3 = ub1Var.s;
            int i7 = ub1Var.t;
            boolean z8 = ub1Var.u;
            int i8 = ub1Var.v;
            int i9 = ub1Var.w;
            kr0VarY0.a = str3;
            kr0VarY0.b = vb1Var4;
            kr0VarY0.c = fwVar3;
            kr0VarY0.d = i7;
            kr0VarY0.e = z8;
            kr0VarY0.f = i8;
            kr0VarY0.g = i9;
            kr0VarY0.j = null;
            kr0VarY0.n = null;
            kr0VarY0.o = null;
            kr0VarY0.q = -1;
            kr0VarY0.r = -1;
            kr0VarY0.p = hm.C(0, 0, 0, 0);
            kr0VarY0.l = wi0.l(0, 0);
            kr0VarY0.k = false;
        }
        if (ub1Var.p) {
            if (z2 || (z && ub1Var.A != null)) {
                hl0.h(ub1Var);
            }
            if (z2 || z4) {
                f60.v(ub1Var);
                f60.u(ub1Var);
            }
            if (z) {
                f60.u(ub1Var);
            }
        }
    }
}
