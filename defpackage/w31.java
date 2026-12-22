package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w31 {
    public final ny0 a;
    public final ny0 b;
    public final ny0 c;
    public final ny0 d;
    public final ny0 e;

    public w31() {
        ny0 ny0Var = u31.a;
        ny0 ny0Var2 = u31.b;
        ny0 ny0Var3 = u31.c;
        ny0 ny0Var4 = u31.d;
        ny0 ny0Var5 = u31.e;
        this.a = ny0Var;
        this.b = ny0Var2;
        this.c = ny0Var3;
        this.d = ny0Var4;
        this.e = ny0Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w31)) {
            return false;
        }
        w31 w31Var = (w31) obj;
        return g60.p(this.a, w31Var.a) && g60.p(this.b, w31Var.b) && g60.p(this.c, w31Var.c) && g60.p(this.d, w31Var.d) && g60.p(this.e, w31Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", extraLarge=" + this.e + ')';
    }
}
