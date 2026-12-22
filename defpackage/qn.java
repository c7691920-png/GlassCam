package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qn {
    public int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qn) && this.a == ((qn) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "DeltaCounter(count=" + this.a + ')';
    }
}
