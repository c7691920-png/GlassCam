package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y31 implements to {
    public final a41 d;
    public final long e;
    public final Object f;
    public final pd g;

    public y31(a41 a41Var, long j, Object obj, pd pdVar) {
        this.d = a41Var;
        this.e = j;
        this.f = obj;
        this.g = pdVar;
    }

    @Override // defpackage.to
    public final void a() {
        a41 a41Var = this.d;
        synchronized (a41Var) {
            if (this.e < a41Var.o()) {
                return;
            }
            Object[] objArr = a41Var.k;
            g60.s(objArr);
            long j = this.e;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            f60.f(objArr, j, f60.s);
            a41Var.j();
        }
    }
}
