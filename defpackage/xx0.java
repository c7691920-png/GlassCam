package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xx0 {
    public final long a = sg.g;
    public final nx0 b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx0)) {
            return false;
        }
        xx0 xx0Var = (xx0) obj;
        return sg.c(this.a, xx0Var.a) && g60.p(this.b, xx0Var.b);
    }

    public final int hashCode() {
        int i = sg.h;
        int iHashCode = Long.hashCode(this.a) * 31;
        nx0 nx0Var = this.b;
        return iHashCode + (nx0Var != null ? nx0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        z1.u(this.a, sb, ", rippleAlpha=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
