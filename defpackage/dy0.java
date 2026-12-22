package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dy0 implements a50 {
    public final boolean a;
    public final float b;
    public final long c;

    public dy0(float f, long j, boolean z) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // defpackage.a50
    public final mn b(ol0 ol0Var) {
        d1 d1Var = new d1(22, this);
        return new pn(ol0Var, this.a, this.b, d1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy0)) {
            return false;
        }
        dy0 dy0Var = (dy0) obj;
        if (this.a == dy0Var.a && cp.a(this.b, dy0Var.b) && g60.p(null, null)) {
            return sg.c(this.c, dy0Var.c);
        }
        return false;
    }

    public final int hashCode() {
        int iG = z1.g(this.b, Boolean.hashCode(this.a) * 31, 961);
        int i = sg.h;
        return Long.hashCode(this.c) + iG;
    }
}
