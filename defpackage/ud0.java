package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ud0 extends gw {
    public final d1 c;

    public ud0(d1 d1Var) {
        this.c = d1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ud0) {
            return this.c.equals(((ud0) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.c + ')';
    }
}
