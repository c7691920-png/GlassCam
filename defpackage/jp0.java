package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jp0 {
    public final String a;

    public jp0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jp0) && g60.p(this.a, ((jp0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.a + ')';
    }
}
