package androidx.compose.foundation.layout;

import defpackage.j9;
import defpackage.ok0;
import defpackage.uk0;
import defpackage.x9;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends uk0 {
    public final j9 a;
    public final boolean b;

    public BoxChildDataElement(j9 j9Var, boolean z) {
        this.a = j9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return this.a.equals(boxChildDataElement.a) && this.b == boxChildDataElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        x9 x9Var = new x9();
        x9Var.q = this.a;
        x9Var.r = this.b;
        return x9Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        x9 x9Var = (x9) ok0Var;
        x9Var.q = this.a;
        x9Var.r = this.b;
    }
}
