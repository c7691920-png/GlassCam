package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x61 {
    public final cb1 a;
    public final long b;
    public final vw c;
    public final tw d;
    public final uw e;
    public final gw f;
    public final String g;
    public final long h;
    public final c9 i;
    public final db1 j;
    public final xd0 k;
    public final long l;
    public final ya1 m;
    public final r31 n;
    public final g60 o;

    public x61(long j, long j2, vw vwVar, tw twVar, uw uwVar, gw gwVar, String str, long j3, c9 c9Var, db1 db1Var, xd0 xd0Var, long j4, ya1 ya1Var, r31 r31Var, g60 g60Var) {
        this(j != 16 ? new eh(j) : d2.N, j2, vwVar, twVar, uwVar, gwVar, str, j3, c9Var, db1Var, xd0Var, j4, ya1Var, r31Var, g60Var);
    }

    public final boolean a(x61 x61Var) {
        if (this == x61Var) {
            return true;
        }
        return xb1.a(this.b, x61Var.b) && g60.p(this.c, x61Var.c) && g60.p(this.d, x61Var.d) && g60.p(this.e, x61Var.e) && g60.p(this.f, x61Var.f) && g60.p(this.g, x61Var.g) && xb1.a(this.h, x61Var.h) && g60.p(this.i, x61Var.i) && g60.p(this.j, x61Var.j) && g60.p(this.k, x61Var.k) && sg.c(this.l, x61Var.l) && g60.p(null, null);
    }

    public final boolean b(x61 x61Var) {
        return g60.p(this.a, x61Var.a) && g60.p(this.m, x61Var.m) && g60.p(this.n, x61Var.n) && g60.p(this.o, x61Var.o);
    }

    public final x61 c(x61 x61Var) {
        if (x61Var == null) {
            return this;
        }
        cb1 cb1Var = x61Var.a;
        return y61.a(this, cb1Var.c(), cb1Var.g(), cb1Var.a(), x61Var.b, x61Var.c, x61Var.d, x61Var.e, x61Var.f, x61Var.g, x61Var.h, x61Var.i, x61Var.j, x61Var.k, x61Var.l, x61Var.m, x61Var.n, x61Var.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x61)) {
            return false;
        }
        x61 x61Var = (x61) obj;
        return a(x61Var) && b(x61Var);
    }

    public final int hashCode() {
        cb1 cb1Var = this.a;
        long jC = cb1Var.c();
        int i = sg.h;
        int iHashCode = Long.hashCode(jC) * 31;
        ta taVarG = cb1Var.g();
        int iHashCode2 = (Float.hashCode(cb1Var.a()) + ((iHashCode + (taVarG != null ? taVarG.hashCode() : 0)) * 31)) * 31;
        yb1[] yb1VarArr = xb1.b;
        int iH = z1.h(this.b, iHashCode2, 31);
        vw vwVar = this.c;
        int i2 = (iH + (vwVar != null ? vwVar.d : 0)) * 31;
        tw twVar = this.d;
        int iHashCode3 = (i2 + (twVar != null ? Integer.hashCode(twVar.a) : 0)) * 31;
        uw uwVar = this.e;
        int iHashCode4 = (iHashCode3 + (uwVar != null ? Integer.hashCode(uwVar.a) : 0)) * 31;
        gw gwVar = this.f;
        int iHashCode5 = (iHashCode4 + (gwVar != null ? gwVar.hashCode() : 0)) * 31;
        String str = this.g;
        int iH2 = z1.h(this.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        c9 c9Var = this.i;
        int iHashCode6 = (iH2 + (c9Var != null ? Float.hashCode(c9Var.a) : 0)) * 31;
        db1 db1Var = this.j;
        int iHashCode7 = (iHashCode6 + (db1Var != null ? db1Var.hashCode() : 0)) * 31;
        xd0 xd0Var = this.k;
        int iH3 = z1.h(this.l, (iHashCode7 + (xd0Var != null ? xd0Var.d.hashCode() : 0)) * 31, 31);
        ya1 ya1Var = this.m;
        int i3 = (iH3 + (ya1Var != null ? ya1Var.a : 0)) * 31;
        r31 r31Var = this.n;
        int iHashCode8 = (i3 + (r31Var != null ? r31Var.hashCode() : 0)) * 961;
        g60 g60Var = this.o;
        return iHashCode8 + (g60Var != null ? g60Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        cb1 cb1Var = this.a;
        sb.append((Object) sg.i(cb1Var.c()));
        sb.append(", brush=");
        sb.append(cb1Var.g());
        sb.append(", alpha=");
        sb.append(cb1Var.a());
        sb.append(", fontSize=");
        sb.append((Object) xb1.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) xb1.d(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        z1.u(this.l, sb, ", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.o);
        sb.append(')');
        return sb.toString();
    }

    public x61(cb1 cb1Var, long j, vw vwVar, tw twVar, uw uwVar, gw gwVar, String str, long j2, c9 c9Var, db1 db1Var, xd0 xd0Var, long j3, ya1 ya1Var, r31 r31Var, g60 g60Var) {
        this.a = cb1Var;
        this.b = j;
        this.c = vwVar;
        this.d = twVar;
        this.e = uwVar;
        this.f = gwVar;
        this.g = str;
        this.h = j2;
        this.i = c9Var;
        this.j = db1Var;
        this.k = xd0Var;
        this.l = j3;
        this.m = ya1Var;
        this.n = r31Var;
        this.o = g60Var;
    }

    public x61(long j, long j2, vw vwVar, tw twVar, uw uwVar, gw gwVar, String str, long j3, c9 c9Var, db1 db1Var, xd0 xd0Var, long j4, ya1 ya1Var, r31 r31Var, int i) {
        this((i & 1) != 0 ? sg.g : j, (i & 2) != 0 ? xb1.c : j2, (i & 4) != 0 ? null : vwVar, (i & 8) != 0 ? null : twVar, (i & 16) != 0 ? null : uwVar, (i & 32) != 0 ? null : gwVar, (i & 64) != 0 ? null : str, (i & 128) != 0 ? xb1.c : j3, (i & 256) != 0 ? null : c9Var, (i & 512) != 0 ? null : db1Var, (i & 1024) != 0 ? null : xd0Var, (i & 2048) != 0 ? sg.g : j4, (i & 4096) != 0 ? null : ya1Var, (i & 8192) != 0 ? null : r31Var, (g60) null);
    }
}
