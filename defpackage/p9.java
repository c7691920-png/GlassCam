package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p9 {
    public z4 a = null;
    public rd b = null;
    public yd c = null;
    public tr0 d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9)) {
            return false;
        }
        p9 p9Var = (p9) obj;
        return g60.p(this.a, p9Var.a) && g60.p(this.b, p9Var.b) && g60.p(this.c, p9Var.c) && g60.p(this.d, p9Var.d);
    }

    public final int hashCode() {
        z4 z4Var = this.a;
        int iHashCode = (z4Var == null ? 0 : z4Var.hashCode()) * 31;
        rd rdVar = this.b;
        int iHashCode2 = (iHashCode + (rdVar == null ? 0 : rdVar.hashCode())) * 31;
        yd ydVar = this.c;
        int iHashCode3 = (iHashCode2 + (ydVar == null ? 0 : ydVar.hashCode())) * 31;
        tr0 tr0Var = this.d;
        return iHashCode3 + (tr0Var != null ? tr0Var.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ')';
    }
}
