package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bm0 {
    public final am0 a;

    public /* synthetic */ bm0(am0 am0Var) {
        this.a = am0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bm0) {
            return g60.p(this.a, ((bm0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.a + ')';
    }
}
