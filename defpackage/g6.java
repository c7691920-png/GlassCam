package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class g6 implements bh1 {
    public final int a;
    public final String b;
    public final qr0 c;
    public final qr0 d;

    public g6(String str, int i) {
        this.a = i;
        this.b = str;
        k50 k50Var = k50.e;
        d2 d2Var = d2.M;
        this.c = wk0.E(k50Var, d2Var);
        this.d = wk0.E(Boolean.TRUE, d2Var);
    }

    @Override // defpackage.bh1
    public final int a(ej0 ej0Var) {
        return e().b;
    }

    @Override // defpackage.bh1
    public final int b(ej0 ej0Var, LayoutDirection layoutDirection) {
        return e().c;
    }

    @Override // defpackage.bh1
    public final int c(ej0 ej0Var, LayoutDirection layoutDirection) {
        return e().a;
    }

    @Override // defpackage.bh1
    public final int d(ej0 ej0Var) {
        return e().d;
    }

    public final k50 e() {
        return (k50) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g6) {
            return this.a == ((g6) obj).a;
        }
        return false;
    }

    public final void f(wh1 wh1Var, int i) {
        int i2 = this.a;
        if (i == 0 || (i & i2) != 0) {
            this.c.setValue(wh1Var.a.f(i2));
            this.d.setValue(Boolean.valueOf(wh1Var.a.o(i2)));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return this.b + '(' + e().a + ", " + e().b + ", " + e().c + ", " + e().d + ')';
    }
}
