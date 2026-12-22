package androidx.compose.foundation.layout;

import defpackage.cu;
import defpackage.ok0;
import defpackage.uk0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends uk0 {
    public final Direction a;
    public final float b;

    public FillElement(Direction direction, float f) {
        this.a = direction;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.a == fillElement.a && this.b == fillElement.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        cu cuVar = new cu();
        cuVar.q = this.a;
        cuVar.r = this.b;
        return cuVar;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        cu cuVar = (cu) ok0Var;
        cuVar.q = this.a;
        cuVar.r = this.b;
    }
}
