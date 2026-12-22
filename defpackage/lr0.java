package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lr0 {
    public final int a;
    public final int b;
    public final long c;
    public final eb1 d;
    public final bt0 e;
    public final xb0 f;
    public final int g;
    public final int h;
    public final nb1 i;

    public lr0(int i, int i2, long j, eb1 eb1Var, bt0 bt0Var, xb0 xb0Var, int i3, int i4, nb1 nb1Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = eb1Var;
        this.e = bt0Var;
        this.f = xb0Var;
        this.g = i3;
        this.h = i4;
        this.i = nb1Var;
        if (xb1.a(j, xb1.c) || xb1.c(j) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + xb1.c(j) + ')').toString());
    }

    public final lr0 a(lr0 lr0Var) {
        if (lr0Var == null) {
            return this;
        }
        return mr0.a(this, lr0Var.a, lr0Var.b, lr0Var.c, lr0Var.d, lr0Var.e, lr0Var.f, lr0Var.g, lr0Var.h, lr0Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr0)) {
            return false;
        }
        lr0 lr0Var = (lr0) obj;
        return sa1.a(this.a, lr0Var.a) && ab1.a(this.b, lr0Var.b) && xb1.a(this.c, lr0Var.c) && g60.p(this.d, lr0Var.d) && g60.p(this.e, lr0Var.e) && g60.p(this.f, lr0Var.f) && this.g == lr0Var.g && wi0.C(this.h, lr0Var.h) && g60.p(this.i, lr0Var.i);
    }

    public final int hashCode() {
        int iA = r71.a(this.b, Integer.hashCode(this.a) * 31, 31);
        yb1[] yb1VarArr = xb1.b;
        int iH = z1.h(this.c, iA, 31);
        eb1 eb1Var = this.d;
        int iHashCode = (iH + (eb1Var != null ? eb1Var.hashCode() : 0)) * 31;
        bt0 bt0Var = this.e;
        int iHashCode2 = (iHashCode + (bt0Var != null ? bt0Var.hashCode() : 0)) * 31;
        xb0 xb0Var = this.f;
        int iA2 = r71.a(this.h, r71.a(this.g, (iHashCode2 + (xb0Var != null ? xb0Var.hashCode() : 0)) * 31, 31), 31);
        nb1 nb1Var = this.i;
        return iA2 + (nb1Var != null ? nb1Var.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) sa1.b(this.a)) + ", textDirection=" + ((Object) ab1.b(this.b)) + ", lineHeight=" + ((Object) xb1.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) vi1.P(this.g)) + ", hyphens=" + ((Object) wi0.j0(this.h)) + ", textMotion=" + this.i + ')';
    }
}
