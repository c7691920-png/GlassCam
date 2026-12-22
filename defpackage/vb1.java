package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vb1 {
    public static final vb1 d = new vb1(0, null, null, 0, 16777215);
    public final x61 a;
    public final lr0 b;
    public final gt0 c;

    public vb1(x61 x61Var, lr0 lr0Var, gt0 gt0Var) {
        this.a = x61Var;
        this.b = lr0Var;
        this.c = gt0Var;
    }

    public static vb1 a(vb1 vb1Var, long j, vw vwVar, gw gwVar, long j2, long j3, gt0 gt0Var, xb0 xb0Var, int i) {
        cb1 ehVar;
        long jC = vb1Var.a.a.c();
        long j4 = (i & 2) != 0 ? vb1Var.a.b : j;
        vw vwVar2 = (i & 4) != 0 ? vb1Var.a.c : vwVar;
        x61 x61Var = vb1Var.a;
        tw twVar = x61Var.d;
        uw uwVar = x61Var.e;
        gw gwVar2 = (i & 32) != 0 ? x61Var.f : gwVar;
        String str = x61Var.g;
        long j5 = (i & 128) != 0 ? x61Var.h : j2;
        c9 c9Var = x61Var.i;
        db1 db1Var = x61Var.j;
        xd0 xd0Var = x61Var.k;
        long j6 = j5;
        long j7 = x61Var.l;
        ya1 ya1Var = x61Var.m;
        r31 r31Var = x61Var.n;
        g60 g60Var = x61Var.o;
        lr0 lr0Var = vb1Var.b;
        int i2 = lr0Var.a;
        int i3 = lr0Var.b;
        long j8 = (i & 131072) != 0 ? lr0Var.c : j3;
        eb1 eb1Var = lr0Var.d;
        gt0 gt0Var2 = (524288 & i) != 0 ? vb1Var.c : gt0Var;
        xb0 xb0Var2 = (i & 1048576) != 0 ? lr0Var.f : xb0Var;
        int i4 = lr0Var.g;
        int i5 = lr0Var.h;
        nb1 nb1Var = lr0Var.i;
        if (sg.c(jC, x61Var.a.c())) {
            ehVar = x61Var.a;
        } else {
            ehVar = jC != 16 ? new eh(jC) : d2.N;
        }
        return new vb1(new x61(ehVar, j4, vwVar2, twVar, uwVar, gwVar2, str, j6, c9Var, db1Var, xd0Var, j7, ya1Var, r31Var, g60Var), new lr0(i2, i3, j8, eb1Var, gt0Var2 != null ? gt0Var2.a : null, xb0Var2, i4, i5, nb1Var), gt0Var2);
    }

    public static vb1 c(vb1 vb1Var, long j, long j2, vw vwVar, tw twVar, gw gwVar, long j3, ya1 ya1Var, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? xb1.c : j2;
        vw vwVar2 = (i2 & 4) != 0 ? null : vwVar;
        tw twVar2 = (i2 & 8) != 0 ? null : twVar;
        gw gwVar2 = (i2 & 32) != 0 ? null : gwVar;
        long j6 = (i2 & 128) != 0 ? xb1.c : j3;
        long j7 = sg.g;
        ya1 ya1Var2 = (i2 & 4096) != 0 ? null : ya1Var;
        int i3 = (32768 & i2) != 0 ? Integer.MIN_VALUE : i;
        long j8 = (i2 & 131072) != 0 ? xb1.c : j4;
        x61 x61VarA = y61.a(vb1Var.a, j, null, Float.NaN, j5, vwVar2, twVar2, null, gwVar2, null, j6, null, null, null, j7, ya1Var2, null, null);
        lr0 lr0VarA = mr0.a(vb1Var.b, i3, Integer.MIN_VALUE, j8, null, null, null, 0, Integer.MIN_VALUE, null);
        return (vb1Var.a == x61VarA && vb1Var.b == lr0VarA) ? vb1Var : new vb1(x61VarA, lr0VarA);
    }

    public final long b() {
        return this.a.a.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb1)) {
            return false;
        }
        vb1 vb1Var = (vb1) obj;
        return g60.p(this.a, vb1Var.a) && g60.p(this.b, vb1Var.b) && g60.p(this.c, vb1Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        gt0 gt0Var = this.c;
        return iHashCode + (gt0Var != null ? gt0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) sg.i(b()));
        sb.append(", brush=");
        x61 x61Var = this.a;
        sb.append(x61Var.a.g());
        sb.append(", alpha=");
        sb.append(x61Var.a.a());
        sb.append(", fontSize=");
        sb.append((Object) xb1.d(x61Var.b));
        sb.append(", fontWeight=");
        sb.append(x61Var.c);
        sb.append(", fontStyle=");
        sb.append(x61Var.d);
        sb.append(", fontSynthesis=");
        sb.append(x61Var.e);
        sb.append(", fontFamily=");
        sb.append(x61Var.f);
        sb.append(", fontFeatureSettings=");
        sb.append(x61Var.g);
        sb.append(", letterSpacing=");
        sb.append((Object) xb1.d(x61Var.h));
        sb.append(", baselineShift=");
        sb.append(x61Var.i);
        sb.append(", textGeometricTransform=");
        sb.append(x61Var.j);
        sb.append(", localeList=");
        sb.append(x61Var.k);
        sb.append(", background=");
        z1.u(x61Var.l, sb, ", textDecoration=");
        sb.append(x61Var.m);
        sb.append(", shadow=");
        sb.append(x61Var.n);
        sb.append(", drawStyle=");
        sb.append(x61Var.o);
        sb.append(", textAlign=");
        lr0 lr0Var = this.b;
        sb.append((Object) sa1.b(lr0Var.a));
        sb.append(", textDirection=");
        sb.append((Object) ab1.b(lr0Var.b));
        sb.append(", lineHeight=");
        sb.append((Object) xb1.d(lr0Var.c));
        sb.append(", textIndent=");
        sb.append(lr0Var.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(lr0Var.f);
        sb.append(", lineBreak=");
        sb.append((Object) vi1.P(lr0Var.g));
        sb.append(", hyphens=");
        sb.append((Object) wi0.j0(lr0Var.h));
        sb.append(", textMotion=");
        sb.append(lr0Var.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vb1(x61 x61Var, lr0 lr0Var) {
        x61Var.getClass();
        bt0 bt0Var = lr0Var.e;
        this(x61Var, lr0Var, bt0Var == null ? null : new gt0(bt0Var));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vb1(long j, vw vwVar, gw gwVar, long j2, int i) {
        long j3 = sg.g;
        this(new x61(j3, (i & 2) != 0 ? xb1.c : j, (i & 4) != 0 ? null : vwVar, (tw) null, (uw) null, (i & 32) != 0 ? null : gwVar, (String) null, (i & 128) != 0 ? xb1.c : j2, (c9) null, (db1) null, (xd0) null, j3, (ya1) null, (r31) null, (g60) null), new lr0(Integer.MIN_VALUE, Integer.MIN_VALUE, xb1.c, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
