package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class kr0 {
    public String a;
    public vb1 b;
    public fw c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public rn i;
    public c5 j;
    public boolean k;
    public jk0 m;
    public jr0 n;
    public LayoutDirection o;
    public long h = c50.a;
    public long l = wi0.l(0, 0);
    public long p = hm.C(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public kr0(String str, vb1 vb1Var, fw fwVar, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = vb1Var;
        this.c = fwVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public final int a(int i, LayoutDirection layoutDirection) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iB = eo0.b(b(hm.a(0, i, 0, Integer.MAX_VALUE), layoutDirection).b());
        this.q = i;
        this.r = iB;
        return iB;
    }

    public final c5 b(long j, LayoutDirection layoutDirection) {
        int i;
        jr0 jr0VarD = d(layoutDirection);
        long jP = yi0.p(j, this.e, this.d, jr0VarD.c());
        boolean z = this.e;
        int i2 = this.d;
        int i3 = this.f;
        if (z || !wk0.w(i2, 2)) {
            if (i3 < 1) {
                i3 = 1;
            }
            i = i3;
        } else {
            i = 1;
        }
        return new c5((g5) jr0VarD, i, wk0.w(this.d, 2), jP);
    }

    public final void c(rn rnVar) {
        long jA;
        rn rnVar2 = this.i;
        if (rnVar != null) {
            int i = c50.b;
            jA = c50.a(rnVar.getDensity(), rnVar.p());
        } else {
            jA = c50.a;
        }
        if (rnVar2 == null) {
            this.i = rnVar;
            this.h = jA;
            return;
        }
        if (rnVar == null || this.h != jA) {
            this.i = rnVar;
            this.h = jA;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = hm.C(0, 0, 0, 0);
            this.l = wi0.l(0, 0);
            this.k = false;
        }
    }

    public final jr0 d(LayoutDirection layoutDirection) {
        jr0 g5Var = this.n;
        if (g5Var == null || layoutDirection != this.o || g5Var.b()) {
            this.o = layoutDirection;
            String str = this.a;
            vb1 vb1VarX = k2.x(this.b, layoutDirection);
            rn rnVar = this.i;
            g60.s(rnVar);
            fw fwVar = this.c;
            qr qrVar = qr.d;
            g5Var = new g5(str, vb1VarX, qrVar, qrVar, fwVar, rnVar);
        }
        this.n = g5Var;
        return g5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j = this.h;
        int i = c50.b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
