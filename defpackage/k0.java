package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public final String a;
    public final kx b;

    public k0(String str, kx kxVar) {
        this.a = str;
        this.b = kxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return g60.p(this.a, k0Var.a) && g60.p(this.b, k0Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        kx kxVar = this.b;
        return iHashCode + (kxVar != null ? kxVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
