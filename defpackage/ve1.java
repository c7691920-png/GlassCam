package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ve1 implements bh1 {
    public final String a;
    public final qr0 b;

    public ve1(o50 o50Var, String str) {
        this.a = str;
        this.b = wk0.E(o50Var, d2.M);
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

    public final o50 e() {
        return (o50) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ve1) {
            return g60.p(e(), ((ve1) obj).e());
        }
        return false;
    }

    public final void f(o50 o50Var) {
        this.b.setValue(o50Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a + "(left=" + e().a + ", top=" + e().b + ", right=" + e().c + ", bottom=" + e().d + ')';
    }
}
