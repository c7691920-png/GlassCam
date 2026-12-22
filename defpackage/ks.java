package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ks implements bh1 {
    public final g6 a;
    public final bh1 b;

    public ks(g6 g6Var, bh1 bh1Var) {
        this.a = g6Var;
        this.b = bh1Var;
    }

    @Override // defpackage.bh1
    public final int a(ej0 ej0Var) {
        int iA = this.a.e().b - this.b.a(ej0Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.bh1
    public final int b(ej0 ej0Var, LayoutDirection layoutDirection) {
        int iB = this.a.e().c - this.b.b(ej0Var, layoutDirection);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.bh1
    public final int c(ej0 ej0Var, LayoutDirection layoutDirection) {
        int iC = this.a.e().a - this.b.c(ej0Var, layoutDirection);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.bh1
    public final int d(ej0 ej0Var) {
        int iD = this.a.e().d - this.b.d(ej0Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks)) {
            return false;
        }
        ks ksVar = (ks) obj;
        return g60.p(ksVar.a, this.a) && g60.p(ksVar.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
