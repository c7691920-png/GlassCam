package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yq0 implements xf {
    public final Class a;

    public yq0(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.xf
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yq0) {
            if (g60.p(this.a, ((yq0) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
