package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nd1 implements gu {
    public final int a;
    public final int b;
    public final qq c;

    public nd1(int i, ch chVar, int i2) {
        this(i, 0, (i2 & 4) != 0 ? rq.a : chVar);
    }

    @Override // defpackage.b7
    public final ye1 a(q7 q7Var) {
        return new pe0(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nd1)) {
            return false;
        }
        nd1 nd1Var = (nd1) obj;
        return nd1Var.a == this.a && nd1Var.b == this.b && g60.p(nd1Var.c, this.c);
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    public nd1(int i, int i2, qq qqVar) {
        this.a = i;
        this.b = i2;
        this.c = qqVar;
    }
}
