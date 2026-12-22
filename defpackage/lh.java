package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lh implements pk0 {
    public final pk0 a;
    public final pk0 b;

    public lh(pk0 pk0Var, pk0 pk0Var2) {
        this.a = pk0Var;
        this.b = pk0Var2;
    }

    @Override // defpackage.pk0
    public final boolean c(ex exVar) {
        return this.a.c(exVar) && this.b.c(exVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lh) {
            lh lhVar = (lh) obj;
            if (g60.p(this.a, lhVar.a) && g60.p(this.b, lhVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pk0
    public final Object f(Object obj, gx gxVar) {
        return this.b.f(this.a.f(obj, gxVar), gxVar);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) f("", u3.s)) + ']';
    }
}
