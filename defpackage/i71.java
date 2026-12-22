package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i71 implements ye1 {
    public final ye1 d;
    public final long e;

    public i71(ye1 ye1Var, long j) {
        this.d = ye1Var;
        this.e = j;
    }

    @Override // defpackage.ye1
    public final boolean a() {
        return this.d.a();
    }

    @Override // defpackage.ye1
    public final long b(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return this.d.b(h7Var, h7Var2, h7Var3) + this.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i71)) {
            return false;
        }
        i71 i71Var = (i71) obj;
        return i71Var.e == this.e && g60.p(i71Var.d, this.d);
    }

    @Override // defpackage.ye1
    public final h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        long j2 = this.e;
        return j < j2 ? h7Var3 : this.d.g(j - j2, h7Var, h7Var2, h7Var3);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + (this.d.hashCode() * 31);
    }

    @Override // defpackage.ye1
    public final h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        long j2 = this.e;
        return j < j2 ? h7Var : this.d.i(j - j2, h7Var, h7Var2, h7Var3);
    }
}
