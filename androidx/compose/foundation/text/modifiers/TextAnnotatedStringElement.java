package androidx.compose.foundation.text.modifiers;

import defpackage.d1;
import defpackage.ex;
import defpackage.f60;
import defpackage.fw;
import defpackage.g60;
import defpackage.hl0;
import defpackage.il0;
import defpackage.k7;
import defpackage.ok0;
import defpackage.qr;
import defpackage.r71;
import defpackage.uk0;
import defpackage.vb1;
import defpackage.wk0;
import defpackage.xa1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends uk0 {
    public final k7 a;
    public final vb1 b;
    public final fw c;
    public final ex d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;
    public final d1 i;

    public TextAnnotatedStringElement(k7 k7Var, vb1 vb1Var, fw fwVar, ex exVar, int i, boolean z, int i2, int i3, d1 d1Var) {
        this.a = k7Var;
        this.b = vb1Var;
        this.c = fwVar;
        this.d = exVar;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
        this.i = d1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return g60.p(this.i, textAnnotatedStringElement.i) && this.a.equals(textAnnotatedStringElement.a) && g60.p(this.b, textAnnotatedStringElement.b) && g60.p(null, null) && g60.p(this.c, textAnnotatedStringElement.c) && this.d == textAnnotatedStringElement.d && wk0.w(this.e, textAnnotatedStringElement.e) && this.f == textAnnotatedStringElement.f && this.g == textAnnotatedStringElement.g && this.h == textAnnotatedStringElement.h && g60.p(null, null);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        ex exVar = this.d;
        int iB = (((r71.b(r71.a(this.e, (iHashCode + (exVar != null ? exVar.hashCode() : 0)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 923521;
        d1 d1Var = this.i;
        return (iB + (d1Var != null ? d1Var.hashCode() : 0)) * 31;
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        k7 k7Var = this.a;
        xa1 xa1Var = new xa1();
        xa1Var.q = k7Var;
        xa1Var.r = this.b;
        xa1Var.s = this.c;
        xa1Var.t = this.d;
        xa1Var.u = this.e;
        xa1Var.v = this.f;
        xa1Var.w = this.g;
        xa1Var.x = this.h;
        xa1Var.y = null;
        xa1Var.z = null;
        xa1Var.A = this.i;
        xa1Var.B = null;
        return xa1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        boolean z;
        boolean z2;
        xa1 xa1Var = (xa1) ok0Var;
        d1 d1Var = xa1Var.A;
        d1 d1Var2 = this.i;
        boolean zP = g60.p(d1Var2, d1Var);
        xa1Var.A = d1Var2;
        vb1 vb1Var = this.b;
        boolean z3 = true;
        boolean z4 = false;
        if (zP) {
            vb1 vb1Var2 = xa1Var.r;
            if (vb1Var == vb1Var2) {
                vb1Var.getClass();
            } else if (!vb1Var.a.b(vb1Var2.a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        k7 k7Var = this.a;
        boolean zP2 = g60.p(xa1Var.q.a, k7Var.a);
        k7 k7Var2 = xa1Var.q;
        List list = qr.d;
        List list2 = k7Var2.b;
        if (list2 == null) {
            list2 = list;
        }
        List list3 = k7Var.b;
        if (list3 == null) {
            list3 = list;
        }
        boolean zEquals = list2.equals(list3);
        List list4 = xa1Var.q.c;
        if (list4 == null) {
            list4 = list;
        }
        List list5 = k7Var.c;
        if (list5 != null) {
            list = list5;
        }
        boolean z5 = (zP2 && zEquals && list4.equals(list) && g60.p(xa1Var.q.d, k7Var.d)) ? false : true;
        if (z5) {
            xa1Var.q = k7Var;
        }
        if (!zP2) {
            xa1Var.F = null;
        }
        vb1 vb1Var3 = xa1Var.r;
        vb1Var3.getClass();
        if (vb1Var3 != vb1Var) {
            if (g60.p(vb1Var3.b, vb1Var.b) && vb1Var3.a.a(vb1Var.a)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        boolean z6 = !z2;
        xa1Var.r = vb1Var;
        if (!g60.p(xa1Var.y, null)) {
            xa1Var.y = null;
            z6 = true;
        }
        int i = xa1Var.x;
        int i2 = this.h;
        if (i != i2) {
            xa1Var.x = i2;
            z6 = true;
        }
        int i3 = xa1Var.w;
        int i4 = this.g;
        if (i3 != i4) {
            xa1Var.w = i4;
            z6 = true;
        }
        boolean z7 = xa1Var.v;
        boolean z8 = this.f;
        if (z7 != z8) {
            xa1Var.v = z8;
            z6 = true;
        }
        fw fwVar = xa1Var.s;
        fw fwVar2 = this.c;
        if (!g60.p(fwVar, fwVar2)) {
            xa1Var.s = fwVar2;
            z6 = true;
        }
        int i5 = xa1Var.u;
        int i6 = this.e;
        if (!wk0.w(i5, i6)) {
            xa1Var.u = i6;
            z6 = true;
        }
        ex exVar = xa1Var.t;
        ex exVar2 = this.d;
        if (exVar != exVar2) {
            xa1Var.t = exVar2;
            z4 = true;
        }
        if (xa1Var.z != null) {
            xa1Var.z = null;
            z4 = true;
        }
        if (!g60.p(null, null)) {
            z4 = true;
        }
        if (xa1Var.B != null) {
            xa1Var.B = null;
        } else {
            z3 = z4;
        }
        if (z5 || z6 || z3) {
            il0 il0VarY0 = xa1Var.y0();
            k7 k7Var3 = xa1Var.q;
            vb1 vb1Var4 = xa1Var.r;
            fw fwVar3 = xa1Var.s;
            int i7 = xa1Var.u;
            boolean z9 = xa1Var.v;
            int i8 = xa1Var.w;
            int i9 = xa1Var.x;
            List list6 = xa1Var.y;
            il0VarY0.a = k7Var3;
            il0VarY0.b = vb1Var4;
            il0VarY0.c = fwVar3;
            il0VarY0.d = i7;
            il0VarY0.e = z9;
            il0VarY0.f = i8;
            il0VarY0.g = i9;
            il0VarY0.h = list6;
            il0VarY0.l = null;
            il0VarY0.n = null;
            il0VarY0.p = -1;
            il0VarY0.o = -1;
        }
        if (xa1Var.p) {
            if (z5 || (z && xa1Var.E != null)) {
                hl0.h(xa1Var);
            }
            if (z5 || z6 || z3) {
                f60.v(xa1Var);
                f60.u(xa1Var);
            }
            if (z) {
                f60.u(xa1Var);
            }
        }
    }
}
