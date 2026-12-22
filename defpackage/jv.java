package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jv {
    public final a3 a;
    public final y2 b;
    public final em0 c;
    public final em0 d;
    public final em0 e;
    public final em0 f;

    public jv(a3 a3Var, y2 y2Var) {
        this.a = a3Var;
        this.b = y2Var;
        int i = b01.a;
        this.c = new em0();
        this.d = new em0();
        this.e = new em0();
        this.f = new em0();
    }

    public final boolean a() {
        return this.c.h() || this.e.h() || this.d.h();
    }

    public final void b(em0 em0Var, Object obj) {
        if (em0Var.a(obj) && this.c.d + this.d.d + this.e.d == 1) {
            this.a.g(new y2(0, this, jv.class, "invalidateNodes", "invalidateNodes()V", 0, 2));
        }
    }
}
