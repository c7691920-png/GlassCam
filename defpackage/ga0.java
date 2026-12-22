package defpackage;

import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: loaded from: classes.dex */
public final class ga0 extends ok0 implements z11 {
    public j70 q;
    public ca0 r;
    public Orientation s;
    public boolean t;
    public boolean u;
    public g01 v;
    public final ea0 w = new ea0(this, 0);
    public ea0 x;

    public ga0(j70 j70Var, ca0 ca0Var, Orientation orientation, boolean z, boolean z2) {
        this.q = j70Var;
        this.r = ca0Var;
        this.s = orientation;
        this.t = z;
        this.u = z2;
        y0();
    }

    @Override // defpackage.z11
    public final void g0(x11 x11Var) {
        k70[] k70VarArr = h21.a;
        i21 i21Var = f21.l;
        k70[] k70VarArr2 = h21.a;
        k70 k70Var = k70VarArr2[6];
        i21Var.a(x11Var, Boolean.TRUE);
        x11Var.c(f21.B, this.w);
        if (this.s == Orientation.d) {
            g01 g01Var = this.v;
            if (g01Var == null) {
                g60.b0("scrollAxisRange");
                throw null;
            }
            i21 i21Var2 = f21.p;
            k70 k70Var2 = k70VarArr2[11];
            i21Var2.a(x11Var, g01Var);
        } else {
            g01 g01Var2 = this.v;
            if (g01Var2 == null) {
                g60.b0("scrollAxisRange");
                throw null;
            }
            i21 i21Var3 = f21.o;
            k70 k70Var3 = k70VarArr2[10];
            i21Var3.a(x11Var, g01Var2);
        }
        ea0 ea0Var = this.x;
        if (ea0Var != null) {
            x11Var.c(w11.f, new k0(null, ea0Var));
        }
        x11Var.c(w11.z, new k0(null, new h2(28, new da0(this, 0))));
        this.r.getClass();
        kg kgVar = new kg(-1, 1);
        i21 i21Var4 = f21.f;
        k70 k70Var4 = k70VarArr2[20];
        i21Var4.a(x11Var, kgVar);
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    public final void y0() {
        this.v = new g01(new da0(this, 1), new da0(this, 2), this.u);
        this.x = this.t ? new ea0(this, 1) : null;
    }
}
