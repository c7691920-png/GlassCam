package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zd1 {
    public final vb1 a;
    public final vb1 b;
    public final vb1 c;
    public final vb1 d;
    public final vb1 e;
    public final vb1 f;
    public final vb1 g;
    public final vb1 h;
    public final vb1 i;
    public final vb1 j;
    public final vb1 k;
    public final vb1 l;
    public final vb1 m;
    public final vb1 n;
    public final vb1 o;

    public zd1(vb1 vb1Var, vb1 vb1Var2, vb1 vb1Var3, vb1 vb1Var4, vb1 vb1Var5, vb1 vb1Var6, vb1 vb1Var7, int i) {
        vb1 vb1Var8 = be1.d;
        vb1 vb1Var9 = be1.e;
        vb1 vb1Var10 = be1.f;
        vb1 vb1Var11 = be1.g;
        vb1 vb1Var12 = be1.h;
        vb1 vb1Var13 = be1.i;
        vb1 vb1Var14 = (i & 64) != 0 ? be1.m : vb1Var;
        vb1 vb1Var15 = (i & 128) != 0 ? be1.n : vb1Var2;
        vb1 vb1Var16 = be1.o;
        vb1 vb1Var17 = be1.a;
        vb1 vb1Var18 = (i & 1024) != 0 ? be1.b : vb1Var3;
        vb1 vb1Var19 = (i & 2048) != 0 ? be1.c : vb1Var4;
        vb1 vb1Var20 = (i & 4096) != 0 ? be1.j : vb1Var5;
        vb1 vb1Var21 = (i & 8192) != 0 ? be1.k : vb1Var6;
        vb1 vb1Var22 = (i & 16384) != 0 ? be1.l : vb1Var7;
        this.a = vb1Var8;
        this.b = vb1Var9;
        this.c = vb1Var10;
        this.d = vb1Var11;
        this.e = vb1Var12;
        this.f = vb1Var13;
        this.g = vb1Var14;
        this.h = vb1Var15;
        this.i = vb1Var16;
        this.j = vb1Var17;
        this.k = vb1Var18;
        this.l = vb1Var19;
        this.m = vb1Var20;
        this.n = vb1Var21;
        this.o = vb1Var22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd1)) {
            return false;
        }
        zd1 zd1Var = (zd1) obj;
        return g60.p(this.a, zd1Var.a) && g60.p(this.b, zd1Var.b) && g60.p(this.c, zd1Var.c) && g60.p(this.d, zd1Var.d) && g60.p(this.e, zd1Var.e) && g60.p(this.f, zd1Var.f) && g60.p(this.g, zd1Var.g) && g60.p(this.h, zd1Var.h) && g60.p(this.i, zd1Var.i) && g60.p(this.j, zd1Var.j) && g60.p(this.k, zd1Var.k) && g60.p(this.l, zd1Var.l) && g60.p(this.m, zd1Var.m) && g60.p(this.n, zd1Var.n) && g60.p(this.o, zd1Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(displayLarge=" + this.a + ", displayMedium=" + this.b + ",displaySmall=" + this.c + ", headlineLarge=" + this.d + ", headlineMedium=" + this.e + ", headlineSmall=" + this.f + ", titleLarge=" + this.g + ", titleMedium=" + this.h + ", titleSmall=" + this.i + ", bodyLarge=" + this.j + ", bodyMedium=" + this.k + ", bodySmall=" + this.l + ", labelLarge=" + this.m + ", labelMedium=" + this.n + ", labelSmall=" + this.o + ')';
    }
}
