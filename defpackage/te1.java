package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class te1 {
    public final String a;

    public te1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof te1) {
            return g60.p(this.a, ((te1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UrlAnnotation(url=" + this.a + ')';
    }
}
