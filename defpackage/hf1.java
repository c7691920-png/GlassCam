package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hf1 {
    public final String a;

    public hf1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hf1) {
            return g60.p(this.a, ((hf1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.a + ')';
    }
}
