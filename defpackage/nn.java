package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class nn extends ok0 {
    public final int q = wn0.f(this);
    public ok0 r;

    public final void A0(int i, boolean z) {
        ok0 ok0Var;
        int i2 = this.f;
        this.f = i;
        if (i2 != i) {
            ok0 ok0Var2 = this.d;
            if (ok0Var2 == this) {
                this.g = i;
            }
            if (this.p) {
                ok0 ok0Var3 = this;
                while (ok0Var3 != null) {
                    i |= ok0Var3.f;
                    ok0Var3.f = i;
                    if (ok0Var3 == ok0Var2) {
                        break;
                    } else {
                        ok0Var3 = ok0Var3.h;
                    }
                }
                if (z && ok0Var3 == ok0Var2) {
                    i = wn0.g(ok0Var2);
                    ok0Var2.f = i;
                }
                int i3 = i | ((ok0Var3 == null || (ok0Var = ok0Var3.i) == null) ? 0 : ok0Var.g);
                while (ok0Var3 != null) {
                    i3 |= ok0Var3.f;
                    ok0Var3.g = i3;
                    ok0Var3 = ok0Var3.h;
                }
            }
        }
    }

    @Override // defpackage.ok0
    public final void o0() {
        super.o0();
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.x0(this.k);
            if (!ok0Var.p) {
                ok0Var.o0();
            }
        }
    }

    @Override // defpackage.ok0
    public final void p0() {
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.p0();
        }
        super.p0();
    }

    @Override // defpackage.ok0
    public final void t0() {
        super.t0();
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.t0();
        }
    }

    @Override // defpackage.ok0
    public final void u0() {
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.u0();
        }
        super.u0();
    }

    @Override // defpackage.ok0
    public final void v0() {
        super.v0();
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.v0();
        }
    }

    @Override // defpackage.ok0
    public final void w0(ok0 ok0Var) {
        this.d = ok0Var;
        for (ok0 ok0Var2 = this.r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
            ok0Var2.w0(ok0Var);
        }
    }

    @Override // defpackage.ok0
    public final void x0(un0 un0Var) {
        this.k = un0Var;
        for (ok0 ok0Var = this.r; ok0Var != null; ok0Var = ok0Var.i) {
            ok0Var.x0(un0Var);
        }
    }

    public final void y0(mn mnVar) {
        ok0 ok0Var = ((ok0) mnVar).d;
        if (ok0Var != mnVar) {
            ok0 ok0Var2 = mnVar instanceof ok0 ? (ok0) mnVar : null;
            ok0 ok0Var3 = ok0Var2 != null ? ok0Var2.h : null;
            if (ok0Var != this.d || !g60.p(ok0Var3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (ok0Var.p) {
            g60.Z("Cannot delegate to an already attached node");
            throw null;
        }
        ok0Var.w0(this.d);
        int i = this.f;
        int iG = wn0.g(ok0Var);
        ok0Var.f = iG;
        int i2 = this.f;
        int i3 = iG & 2;
        if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof a)) {
            g60.Z("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + ok0Var);
            throw null;
        }
        ok0Var.i = this.r;
        this.r = ok0Var;
        ok0Var.h = this;
        A0(iG | i2, false);
        if (this.p) {
            if (i3 == 0 || (i & 2) != 0) {
                x0(this.k);
            } else {
                xj xjVar = g60.U(this).B;
                this.d.x0(null);
                xjVar.k();
            }
            ok0Var.o0();
            ok0Var.u0();
            wn0.a(ok0Var);
        }
    }

    public final void z0(mn mnVar) {
        ok0 ok0Var = null;
        for (ok0 ok0Var2 = this.r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
            if (ok0Var2 == mnVar) {
                boolean z = ok0Var2.p;
                if (z) {
                    ul0 ul0Var = wn0.a;
                    if (!z) {
                        g60.Z("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    wn0.b(ok0Var2, -1, 2);
                    ok0Var2.v0();
                    ok0Var2.p0();
                }
                ok0Var2.w0(ok0Var2);
                ok0Var2.g = 0;
                if (ok0Var == null) {
                    this.r = ok0Var2.i;
                } else {
                    ok0Var.i = ok0Var2.i;
                }
                ok0Var2.i = null;
                ok0Var2.h = null;
                int i = this.f;
                int iG = wn0.g(this);
                A0(iG, true);
                if (this.p && (i & 2) != 0 && (iG & 2) == 0) {
                    xj xjVar = g60.U(this).B;
                    this.d.x0(null);
                    xjVar.k();
                    return;
                }
                return;
            }
            ok0Var = ok0Var2;
        }
        throw new IllegalStateException(("Could not find delegate: " + mnVar).toString());
    }
}
