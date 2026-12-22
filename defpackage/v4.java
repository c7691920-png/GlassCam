package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v4 implements et0 {
    public final int a;

    public v4(int i) {
        this.a = i;
    }

    @Override // defpackage.et0
    public final vw a(vw vwVar) {
        int i = this.a;
        return (i == 0 || i == Integer.MAX_VALUE) ? vwVar : new vw(vn0.n(vwVar.d + i, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v4) && this.a == ((v4) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.a + ')';
    }
}
