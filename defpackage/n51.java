package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n51 {
    public final String a;
    public final String b;

    public n51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n51)) {
            return false;
        }
        n51 n51Var = (n51) obj;
        return g60.p(this.a, n51Var.a) && g60.p(this.b, n51Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LanguageOption(code=" + this.a + ", label=" + this.b + ")";
    }
}
