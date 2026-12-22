package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pl0 implements r90 {
    public int d;
    public Object e;
    public Object f;

    public void a(int i) {
        if (i < 0 || i >= this.d) {
            throw new IndexOutOfBoundsException("Index " + i + ", size " + this.d);
        }
    }

    public d60 b(int i) {
        a(i);
        d60 d60Var = (d60) this.f;
        if (d60Var != null) {
            int i2 = d60Var.b;
            int i3 = d60Var.a;
            if (i < i2 + i3 && i3 <= i) {
                return d60Var;
            }
        }
        lm0 lm0Var = (lm0) this.e;
        d60 d60Var2 = (d60) lm0Var.d[hm.f(i, lm0Var)];
        this.f = d60Var2;
        return d60Var2;
    }

    @Override // defpackage.r90
    public int j(Object obj) {
        ul0 ul0Var = (ul0) this.e;
        int iC = ul0Var.c(obj);
        if (iC >= 0) {
            return ul0Var.c[iC];
        }
        return -1;
    }
}
