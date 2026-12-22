package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;

/* JADX INFO: loaded from: classes.dex */
public final class aw extends nn implements fv, z11, t20, rv {
    public FocusStateImpl s;
    public final yv t;
    public final bw u;
    public final cw v;

    public aw(ol0 ol0Var) {
        yv yvVar = new yv();
        yvVar.q = ol0Var;
        y0(yvVar);
        this.t = yvVar;
        bw bwVar = new bw();
        y0(bwVar);
        this.u = bwVar;
        cw cwVar = new cw();
        y0(cwVar);
        this.v = cwVar;
        y0(new sv());
    }

    @Override // defpackage.t20
    public final void B(un0 un0Var) {
        this.v.B(un0Var);
    }

    public final void B0(ol0 ol0Var) {
        hv hvVar;
        yv yvVar = this.t;
        if (g60.p(yvVar.q, ol0Var)) {
            return;
        }
        ol0 ol0Var2 = yvVar.q;
        if (ol0Var2 != null && (hvVar = yvVar.r) != null) {
            ol0Var2.b(new iv(hvVar));
        }
        yvVar.r = null;
        yvVar.q = ol0Var;
    }

    @Override // defpackage.fv
    public final void N(FocusStateImpl focusStateImpl) {
        dw dwVarY0;
        if (g60.p(this.s, focusStateImpl)) {
            return;
        }
        boolean zA = focusStateImpl.a();
        w90 w90Var = null;
        if (zA) {
            yi0.y(m0(), null, null, new zv(this, null), 3);
        }
        if (this.p) {
            hl0.h(this);
        }
        yv yvVar = this.t;
        ol0 ol0Var = yvVar.q;
        if (ol0Var != null) {
            if (zA) {
                hv hvVar = yvVar.r;
                if (hvVar != null) {
                    yvVar.y0(ol0Var, new iv(hvVar));
                    yvVar.r = null;
                }
                hv hvVar2 = new hv();
                yvVar.y0(ol0Var, hvVar2);
                yvVar.r = hvVar2;
            } else {
                hv hvVar3 = yvVar.r;
                if (hvVar3 != null) {
                    yvVar.y0(ol0Var, new iv(hvVar3));
                    yvVar.r = null;
                }
            }
        }
        cw cwVar = this.v;
        if (zA != cwVar.q) {
            if (zA) {
                un0 un0Var = cwVar.r;
                if (un0Var != null && un0Var.B0().p && (dwVarY0 = cwVar.y0()) != null) {
                    dwVarY0.y0(cwVar.r);
                }
            } else {
                dw dwVarY1 = cwVar.y0();
                if (dwVarY1 != null) {
                    dwVarY1.y0(null);
                }
            }
            cwVar.q = zA;
        }
        bw bwVar = this.u;
        if (zA) {
            bwVar.getClass();
            aw0 aw0Var = new aw0();
            go0.l(bwVar, new z2(6, aw0Var, bwVar));
            w90 w90Var2 = (w90) aw0Var.d;
            if (w90Var2 != null) {
                w90Var2.a();
                w90Var = w90Var2;
            }
            bwVar.q = w90Var;
        } else {
            w90 w90Var3 = bwVar.q;
            if (w90Var3 != null) {
                w90Var3.b();
            }
            bwVar.q = null;
        }
        bwVar.r = zA;
        this.s = focusStateImpl;
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        FocusStateImpl focusStateImpl = this.s;
        boolean z = false;
        if (focusStateImpl != null && focusStateImpl.a()) {
            z = true;
        }
        k70[] k70VarArr = h21.a;
        i21 i21Var = f21.k;
        k70 k70Var = h21.a[4];
        i21Var.a(x11Var, Boolean.valueOf(z));
        x11Var.c(w11.t, new k0(null, new b(3, this)));
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }
}
