package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rq0 {
    public final long a;
    public final ar0 b;

    public rq0() {
        long jE = wi0.e(4284900966L);
        float f = 0;
        ar0 ar0Var = new ar0(f, f, f, f);
        this.a = jE;
        this.b = ar0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!rq0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        g60.t(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        rq0 rq0Var = (rq0) obj;
        return sg.c(this.a, rq0Var.a) && g60.p(this.b, rq0Var.b);
    }

    public final int hashCode() {
        int i = sg.h;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        z1.u(this.a, sb, ", drawPadding=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
