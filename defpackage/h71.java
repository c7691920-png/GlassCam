package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h71 implements b7 {
    public final gu a;
    public final long b;

    public h71(gu guVar, long j) {
        this.a = guVar;
        this.b = j;
    }

    @Override // defpackage.b7
    public final ye1 a(q7 q7Var) {
        return new i71(this.a.a(q7Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h71)) {
            return false;
        }
        h71 h71Var = (h71) obj;
        return h71Var.b == this.b && g60.p(h71Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
