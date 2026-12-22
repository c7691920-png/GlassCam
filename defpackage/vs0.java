package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class vs0 {
    public int d;
    public int e;
    public long f = wi0.l(0, 0);
    public long g = ws0.a;
    public long h = 0;

    public final int N() {
        return (int) (this.f >> 32);
    }

    public final void P() {
        this.d = vn0.n((int) (this.f >> 32), rk.j(this.g), rk.h(this.g));
        int iN = vn0.n((int) (this.f & 4294967295L), rk.i(this.g), rk.g(this.g));
        this.e = iN;
        int i = this.d;
        long j = this.f;
        this.h = vi1.d((i - ((int) (j >> 32))) / 2, (iN - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void R(long j, float f, ex exVar);

    public final void S(long j) {
        if (z50.a(this.f, j)) {
            return;
        }
        this.f = j;
        P();
    }

    public final void T(long j) {
        if (rk.b(this.g, j)) {
            return;
        }
        this.g = j;
        P();
    }

    public Object m() {
        return null;
    }
}
