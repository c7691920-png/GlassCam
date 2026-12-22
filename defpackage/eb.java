package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class eb extends ok0 implements fo0, db, mq {
    public final fb q;
    public boolean r;
    public final h2 s;

    public eb(fb fbVar, h2 h2Var) {
        this.q = fbVar;
        this.s = h2Var;
        fbVar.d = this;
    }

    @Override // defpackage.mq
    public final void a0() {
        y0();
    }

    @Override // defpackage.db
    public final long f() {
        return wi0.i0(g60.S(this, 128).f);
    }

    @Override // defpackage.fo0
    public final void f0() {
        y0();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ex, s70] */
    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        boolean z = this.r;
        fb fbVar = this.q;
        if (!z) {
            fbVar.e = null;
            go0.l(this, new z2(4, this, fbVar));
            if (fbVar.e == null) {
                g60.a0("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.r = true;
        }
        d1 d1Var = fbVar.e;
        g60.s(d1Var);
        ((s70) d1Var.e).g(n80Var);
    }

    @Override // defpackage.db
    public final rn getDensity() {
        return g60.U(this).u;
    }

    @Override // defpackage.db
    public final LayoutDirection getLayoutDirection() {
        return g60.U(this).v;
    }

    @Override // defpackage.ok0
    public final void r0() {
    }

    public final void y0() {
        this.r = false;
        this.q.e = null;
        f60.u(this);
    }
}
