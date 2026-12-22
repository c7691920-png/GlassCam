package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k11 implements m01 {
    public final /* synthetic */ p11 a;
    public final /* synthetic */ m11 b;

    public k11(p11 p11Var, m11 m11Var) {
        this.a = p11Var;
        this.b = m11Var;
    }

    @Override // defpackage.m01
    public final float a(float f) {
        p11 p11Var = this.a;
        long jD = p11Var.d(p11Var.g(f));
        p11 p11Var2 = this.b.a;
        p11Var2.g = 2;
        tq0 tq0Var = p11Var2.b;
        return p11Var.c(p11Var.f((tq0Var == null || !(p11Var2.a.b() || p11Var2.a.d())) ? p11.a(p11Var2, p11Var2.h, jD, 2) : tq0Var.h(jD, p11Var2.g, p11Var2.j)));
    }
}
