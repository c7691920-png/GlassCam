package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class il0 {
    public k7 a;
    public vb1 b;
    public fw c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public jk0 i;
    public rn k;
    public c80 l;
    public LayoutDirection m;
    public kb1 n;
    public long j = c50.a;
    public int o = -1;
    public int p = -1;

    public il0(k7 k7Var, vb1 vb1Var, fw fwVar, int i, boolean z, int i2, int i3, List list) {
        this.a = k7Var;
        this.b = vb1Var;
        this.c = fwVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
    }

    public final int a(int i, LayoutDirection layoutDirection) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iB = eo0.b(b(hm.a(0, i, 0, Integer.MAX_VALUE), layoutDirection).e);
        this.o = i;
        this.p = iB;
        return iB;
    }

    public final fl0 b(long j, LayoutDirection layoutDirection) {
        c80 c80VarD = d(layoutDirection);
        long jP = yi0.p(j, this.e, this.d, c80VarD.c());
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        int i3 = 1;
        if (z || !wk0.w(i, 2)) {
            if (i2 < 1) {
                i2 = 1;
            }
            i3 = i2;
        }
        return new fl0(c80VarD, jP, i3, wk0.w(this.d, 2));
    }

    public final void c(rn rnVar) {
        long jA;
        rn rnVar2 = this.k;
        if (rnVar != null) {
            int i = c50.b;
            jA = c50.a(rnVar.getDensity(), rnVar.p());
        } else {
            jA = c50.a;
        }
        if (rnVar2 == null) {
            this.k = rnVar;
            this.j = jA;
        } else if (rnVar == null || this.j != jA) {
            this.k = rnVar;
            this.j = jA;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final c80 d(LayoutDirection layoutDirection) {
        c80 c80Var = this.l;
        if (c80Var == null || layoutDirection != this.m || c80Var.b()) {
            this.m = layoutDirection;
            k7 k7Var = this.a;
            vb1 vb1VarX = k2.x(this.b, layoutDirection);
            rn rnVar = this.k;
            g60.s(rnVar);
            fw fwVar = this.c;
            List list = this.h;
            if (list == null) {
                list = qr.d;
            }
            c80Var = new c80(k7Var, vb1VarX, list, rnVar, fwVar);
        }
        this.l = c80Var;
        return c80Var;
    }

    public final kb1 e(LayoutDirection layoutDirection, long j, fl0 fl0Var) {
        float fMin = Math.min(fl0Var.a.c(), fl0Var.d);
        k7 k7Var = this.a;
        vb1 vb1Var = this.b;
        List list = this.h;
        if (list == null) {
            list = qr.d;
        }
        int i = this.f;
        boolean z = this.e;
        int i2 = this.d;
        rn rnVar = this.k;
        g60.s(rnVar);
        return new kb1(new jb1(k7Var, vb1Var, list, i, z, i2, rnVar, layoutDirection, this.c, j), fl0Var, hm.x(j, wi0.l(eo0.b(fMin), eo0.b(fl0Var.e))));
    }
}
