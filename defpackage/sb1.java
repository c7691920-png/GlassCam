package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sb1 {
    public final String a;
    public String b;
    public boolean c = false;
    public kr0 d = null;

    public sb1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb1)) {
            return false;
        }
        sb1 sb1Var = (sb1) obj;
        return g60.p(this.a, sb1Var.a) && g60.p(this.b, sb1Var.b) && this.c == sb1Var.c && g60.p(this.d, sb1Var.d);
    }

    public final int hashCode() {
        int iB = r71.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        kr0 kr0Var = this.d;
        return iB + (kr0Var == null ? 0 : kr0Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ')';
    }
}
