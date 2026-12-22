package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bw extends ok0 implements zj, fo0 {
    public w90 q;
    public boolean r;

    @Override // defpackage.fo0
    public final void f0() {
        aw0 aw0Var = new aw0();
        go0.l(this, new z2(6, aw0Var, this));
        w90 w90Var = (w90) aw0Var.d;
        if (this.r) {
            w90 w90Var2 = this.q;
            if (w90Var2 != null) {
                w90Var2.b();
            }
            if (w90Var != null) {
                w90Var.a();
            } else {
                w90Var = null;
            }
            this.q = w90Var;
        }
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.ok0
    public final void s0() {
        w90 w90Var = this.q;
        if (w90Var != null) {
            w90Var.b();
        }
        this.q = null;
    }
}
