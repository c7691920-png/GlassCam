package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h01 implements ex, lx, Serializable {
    public final lm0 d;

    public h01(lm0 lm0Var) {
        this.d = lm0Var;
    }

    @Override // defpackage.lx
    public final int c() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h01)) {
            return false;
        }
        h01 h01Var = (h01) obj;
        h01Var.getClass();
        return this.d.equals(h01Var.d) && lm0.class.equals(lm0.class);
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        this.d.b((j01) obj);
        return ie1.a;
    }

    public final int hashCode() {
        return ((((((((((lm0.class.hashCode() + (this.d.hashCode() * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    public final String toString() {
        bw0.a.getClass();
        return cw0.a(this);
    }
}
