package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mb1 {
    public final x61 a;
    public final x61 b;
    public final x61 c;
    public final x61 d;

    public mb1(x61 x61Var, x61 x61Var2, x61 x61Var3, x61 x61Var4) {
        this.a = x61Var;
        this.b = x61Var2;
        this.c = x61Var3;
        this.d = x61Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof mb1)) {
            return false;
        }
        mb1 mb1Var = (mb1) obj;
        return g60.p(this.a, mb1Var.a) && g60.p(this.b, mb1Var.b) && g60.p(this.c, mb1Var.c) && g60.p(this.d, mb1Var.d);
    }

    public final int hashCode() {
        x61 x61Var = this.a;
        int iHashCode = (x61Var != null ? x61Var.hashCode() : 0) * 31;
        x61 x61Var2 = this.b;
        int iHashCode2 = (iHashCode + (x61Var2 != null ? x61Var2.hashCode() : 0)) * 31;
        x61 x61Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (x61Var3 != null ? x61Var3.hashCode() : 0)) * 31;
        x61 x61Var4 = this.d;
        return iHashCode3 + (x61Var4 != null ? x61Var4.hashCode() : 0);
    }
}
