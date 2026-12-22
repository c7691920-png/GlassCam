package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class om extends ok0 implements mq {
    public final ol0 q;
    public boolean r;
    public boolean s;
    public boolean t;

    public om(ol0 ol0Var) {
        this.q = ol0Var;
    }

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        n80Var.a();
        boolean z = this.r;
        yd ydVar = n80Var.d;
        if (z) {
            nq.u(n80Var, sg.b(0.3f, sg.b), 0L, ydVar.f(), null, 122);
        } else if (this.s || this.t) {
            nq.u(n80Var, sg.b(0.1f, sg.b), 0L, ydVar.f(), null, 122);
        }
    }

    @Override // defpackage.ok0
    public final void q0() {
        yi0.y(m0(), null, null, new nm(this, null), 3);
    }
}
