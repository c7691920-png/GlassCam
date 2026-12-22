package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class va1 {
    public final k7 a;
    public k7 b;
    public boolean c = false;
    public il0 d = null;

    public va1(k7 k7Var, k7 k7Var2) {
        this.a = k7Var;
        this.b = k7Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va1)) {
            return false;
        }
        va1 va1Var = (va1) obj;
        return g60.p(this.a, va1Var.a) && g60.p(this.b, va1Var.b) && this.c == va1Var.c && g60.p(this.d, va1Var.d);
    }

    public final int hashCode() {
        int iB = r71.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        il0 il0Var = this.d;
        return iB + (il0Var == null ? 0 : il0Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
    }
}
