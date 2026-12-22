package androidx.compose.ui.input.pointer;

import defpackage.g60;
import defpackage.g91;
import defpackage.gx;
import defpackage.ok0;
import defpackage.uk0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends uk0 {
    public final Object a;
    public final Object b;
    public final Object[] c;
    public final gx d;

    public SuspendPointerInputElement(Object obj, Object obj2, gx gxVar, int i) {
        obj2 = (i & 2) != 0 ? null : obj2;
        this.a = obj;
        this.b = obj2;
        this.c = null;
        this.d = gxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!g60.p(this.a, suspendPointerInputElement.a) || !g60.p(this.b, suspendPointerInputElement.b)) {
            return false;
        }
        Object[] objArr = this.c;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.c;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.c != null) {
            return false;
        }
        return this.d == suspendPointerInputElement.d;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.c;
        return this.d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return new g91(this.a, this.b, this.c, this.d);
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        g91 g91Var = (g91) ok0Var;
        Object obj = g91Var.q;
        Object obj2 = this.a;
        boolean z = !g60.p(obj, obj2);
        g91Var.q = obj2;
        Object obj3 = g91Var.r;
        Object obj4 = this.b;
        if (!g60.p(obj3, obj4)) {
            z = true;
        }
        g91Var.r = obj4;
        Object[] objArr = g91Var.s;
        Object[] objArr2 = this.c;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        boolean z2 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z : true;
        g91Var.s = objArr2;
        if (z2) {
            g91Var.z0();
        }
        g91Var.t = this.d;
    }
}
