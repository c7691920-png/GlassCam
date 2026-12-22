package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b41 extends j0 {
    public long a;
    public pd b;

    @Override // defpackage.j0
    public final boolean a(i0 i0Var) {
        a41 a41Var = (a41) i0Var;
        if (this.a >= 0) {
            return false;
        }
        long j = a41Var.l;
        if (j < a41Var.m) {
            a41Var.m = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.j0
    public final hl[] b(i0 i0Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((a41) i0Var).v(j);
    }
}
