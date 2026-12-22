package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class he1 implements bh1 {
    public final bh1 a;
    public final bh1 b;

    public he1(bh1 bh1Var, bh1 bh1Var2) {
        this.a = bh1Var;
        this.b = bh1Var2;
    }

    @Override // defpackage.bh1
    public final int a(ej0 ej0Var) {
        return Math.max(this.a.a(ej0Var), this.b.a(ej0Var));
    }

    @Override // defpackage.bh1
    public final int b(ej0 ej0Var, LayoutDirection layoutDirection) {
        return Math.max(this.a.b(ej0Var, layoutDirection), this.b.b(ej0Var, layoutDirection));
    }

    @Override // defpackage.bh1
    public final int c(ej0 ej0Var, LayoutDirection layoutDirection) {
        return Math.max(this.a.c(ej0Var, layoutDirection), this.b.c(ej0Var, layoutDirection));
    }

    @Override // defpackage.bh1
    public final int d(ej0 ej0Var) {
        return Math.max(this.a.d(ej0Var), this.b.d(ej0Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he1)) {
            return false;
        }
        he1 he1Var = (he1) obj;
        return g60.p(he1Var.a, this.a) && g60.p(he1Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
