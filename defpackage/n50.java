package defpackage;

import androidx.compose.ui.layout.b;

/* JADX INFO: loaded from: classes.dex */
public final class n50 implements b, sk0, nk0 {
    public final g6 a;
    public final qr0 b;
    public final qr0 c;

    public n50(g6 g6Var) {
        this.a = g6Var;
        d2 d2Var = d2.M;
        this.b = wk0.E(g6Var, d2Var);
        this.c = wk0.E(g6Var, d2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n50) {
            return g60.p(((n50) obj).a, this.a);
        }
        return false;
    }

    @Override // defpackage.sk0
    public final cv0 getKey() {
        return yh1.a;
    }

    @Override // defpackage.sk0
    public final Object getValue() {
        return (bh1) this.c.getValue();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final dj0 i(ej0 ej0Var, zi0 zi0Var, long j) {
        qr0 qr0Var = this.b;
        int iC = ((bh1) qr0Var.getValue()).c(ej0Var, ej0Var.getLayoutDirection());
        int iA = ((bh1) qr0Var.getValue()).a(ej0Var);
        int iB = ((bh1) qr0Var.getValue()).b(ej0Var, ej0Var.getLayoutDirection()) + iC;
        int iD = ((bh1) qr0Var.getValue()).d(ej0Var) + iA;
        vs0 vs0VarB = zi0Var.b(hm.W(j, -iB, -iD));
        return ej0Var.D(hm.z(j, vs0VarB.d + iB), hm.y(j, vs0VarB.e + iD), rr.d, new m50(vs0VarB, iC, iA));
    }

    public final void j(tk0 tk0Var) {
        bh1 bh1Var = (bh1) tk0Var.c(yh1.a);
        g6 g6Var = this.a;
        this.b.setValue(new ks(g6Var, bh1Var));
        this.c.setValue(new he1(bh1Var, g6Var));
    }
}
