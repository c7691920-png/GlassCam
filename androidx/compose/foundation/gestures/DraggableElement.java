package androidx.compose.foundation.gestures;

import defpackage.c51;
import defpackage.g60;
import defpackage.hx;
import defpackage.i1;
import defpackage.iq;
import defpackage.ok0;
import defpackage.ol0;
import defpackage.r71;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class DraggableElement extends uk0 {
    public final c51 a;
    public final boolean b;
    public final ol0 c;
    public final boolean d;
    public final hx e;
    public final hx f;
    public final boolean g;

    public DraggableElement(c51 c51Var, boolean z, ol0 ol0Var, boolean z2, hx hxVar, hx hxVar2, boolean z3) {
        this.a = c51Var;
        this.b = z;
        this.c = ol0Var;
        this.d = z2;
        this.e = hxVar;
        this.f = hxVar2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return this.a.equals(draggableElement.a) && this.b == draggableElement.b && g60.p(this.c, draggableElement.c) && this.d == draggableElement.d && g60.p(this.e, draggableElement.e) && g60.p(this.f, draggableElement.f) && this.g == draggableElement.g;
    }

    public final int hashCode() {
        int iB = r71.b((Orientation.e.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.b);
        ol0 ol0Var = this.c;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + r71.b((iB + (ol0Var != null ? ol0Var.hashCode() : 0)) * 31, 31, this.d)) * 31)) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        i1 i1Var = i1.z;
        Orientation orientation = Orientation.e;
        iq iqVar = new iq(i1Var, this.b, this.c, orientation);
        iqVar.A = this.a;
        iqVar.B = orientation;
        iqVar.C = this.d;
        iqVar.D = this.e;
        iqVar.E = this.f;
        iqVar.F = this.g;
        return iqVar;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        boolean z;
        boolean z2;
        iq iqVar = (iq) ok0Var;
        i1 i1Var = i1.z;
        c51 c51Var = iqVar.A;
        c51 c51Var2 = this.a;
        if (g60.p(c51Var, c51Var2)) {
            z = false;
        } else {
            iqVar.A = c51Var2;
            z = true;
        }
        Orientation orientation = iqVar.B;
        Orientation orientation2 = Orientation.e;
        if (orientation != orientation2) {
            iqVar.B = orientation2;
            z = true;
        }
        boolean z3 = iqVar.F;
        boolean z4 = this.g;
        if (z3 != z4) {
            iqVar.F = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        iqVar.D = this.e;
        iqVar.E = this.f;
        iqVar.C = this.d;
        iqVar.J0(i1Var, this.b, this.c, orientation2, z2);
    }
}
