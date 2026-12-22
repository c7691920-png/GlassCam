package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l81 extends g60 {
    public final float q;
    public final float r = 4.0f;
    public final int s = 0;
    public final int t = 0;

    public l81(float f) {
        this.q = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l81)) {
            return false;
        }
        l81 l81Var = (l81) obj;
        return this.q == l81Var.q && this.r == l81Var.r && wk0.v(this.s, l81Var.s) && hl0.c(this.t, l81Var.t) && g60.p(null, null);
    }

    public final int hashCode() {
        return r71.a(this.t, r71.a(this.s, z1.g(this.r, Float.hashCode(this.q) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.q);
        sb.append(", miter=");
        sb.append(this.r);
        sb.append(", cap=");
        int i = this.s;
        String str2 = "Unknown";
        if (wk0.v(i, 0)) {
            str = "Butt";
        } else if (wk0.v(i, 1)) {
            str = "Round";
        } else {
            str = wk0.v(i, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.t;
        if (hl0.c(i2, 0)) {
            str2 = "Miter";
        } else if (hl0.c(i2, 1)) {
            str2 = "Round";
        } else if (hl0.c(i2, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
