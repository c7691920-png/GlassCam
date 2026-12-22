package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cw extends ok0 implements fd1, t20 {
    public static final w4 s = new w4(16, false);
    public boolean q;
    public un0 r;

    @Override // defpackage.t20
    public final void B(un0 un0Var) {
        dw dwVarY0;
        this.r = un0Var;
        if (this.q) {
            if (!un0Var.B0().p) {
                dw dwVarY1 = y0();
                if (dwVarY1 != null) {
                    dwVarY1.y0(null);
                    return;
                }
                return;
            }
            un0 un0Var2 = this.r;
            if (un0Var2 == null || !un0Var2.B0().p || (dwVarY0 = y0()) == null) {
                return;
            }
            dwVarY0.y0(this.r);
        }
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.fd1
    public final Object s() {
        return s;
    }

    public final dw y0() {
        if (!this.p) {
            return null;
        }
        fd1 fd1VarC = go0.c(this, dw.r);
        if (fd1VarC instanceof dw) {
            return (dw) fd1VarC;
        }
        return null;
    }
}
