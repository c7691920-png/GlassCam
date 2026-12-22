package defpackage;

import android.graphics.Paint;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class yd implements nq {
    public final xd d;
    public final p7 e;
    public a5 f;
    public a5 g;

    public yd() {
        sn snVar = f60.j;
        LayoutDirection layoutDirection = LayoutDirection.d;
        nr nrVar = new nr();
        xd xdVar = new xd();
        xdVar.a = snVar;
        xdVar.b = layoutDirection;
        xdVar.c = nrVar;
        xdVar.d = 0L;
        this.d = xdVar;
        p7 p7Var = new p7();
        p7Var.c = this;
        p7Var.a = new d1(3, p7Var);
        this.e = p7Var;
    }

    public static a5 a(yd ydVar, long j, g60 g60Var, float f, k9 k9Var, int i) {
        a5 a5VarC = ydVar.c(g60Var);
        if (f != 1.0f) {
            j = sg.b(sg.d(j) * f, j);
        }
        if (!sg.c(wi0.d(a5VarC.a.getColor()), j)) {
            a5VarC.e(j);
        }
        if (a5VarC.c != null) {
            a5VarC.g(null);
        }
        if (!g60.p(a5VarC.d, k9Var)) {
            a5VarC.f(k9Var);
        }
        if (!hm.E(a5VarC.b, i)) {
            a5VarC.d(i);
        }
        if (!a5VarC.a.isFilterBitmap()) {
            a5VarC.a.setFilterBitmap(true);
        }
        return a5VarC;
    }

    @Override // defpackage.nq
    public final void Q(h5 h5Var, long j, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.c.q(h5Var, a(this, j, g60Var, f, k9Var, i));
    }

    @Override // defpackage.nq
    public final p7 V() {
        return this.e;
    }

    @Override // defpackage.nq
    public final void Y(long j, float f, long j2, float f2, g60 g60Var, k9 k9Var, int i) {
        this.d.c.i(f, j2, a(this, j, g60Var, f2, k9Var, i));
    }

    public final a5 b(ta taVar, g60 g60Var, float f, k9 k9Var, int i, int i2) {
        a5 a5VarC = c(g60Var);
        if (taVar != null) {
            taVar.a(f, f(), a5VarC);
        } else {
            if (a5VarC.c != null) {
                a5VarC.g(null);
            }
            long jD = wi0.d(a5VarC.a.getColor());
            long j = sg.b;
            if (!sg.c(jD, j)) {
                a5VarC.e(j);
            }
            if (a5VarC.a.getAlpha() / 255.0f != f) {
                a5VarC.c(f);
            }
        }
        if (!g60.p(a5VarC.d, k9Var)) {
            a5VarC.f(k9Var);
        }
        if (!hm.E(a5VarC.b, i)) {
            a5VarC.d(i);
        }
        if (a5VarC.a.isFilterBitmap() != i2) {
            a5VarC.a.setFilterBitmap(true ^ (i2 == 0));
        }
        return a5VarC;
    }

    public final a5 c(g60 g60Var) {
        if (g60.p(g60Var, bu.q)) {
            a5 a5Var = this.f;
            if (a5Var != null) {
                return a5Var;
            }
            a5 a5VarF = g60.f();
            a5VarF.j(0);
            this.f = a5VarF;
            return a5VarF;
        }
        if (!(g60Var instanceof l81)) {
            throw new ei();
        }
        a5 a5VarF2 = this.g;
        if (a5VarF2 == null) {
            a5VarF2 = g60.f();
            a5VarF2.j(1);
            this.g = a5VarF2;
        }
        Paint paint = a5VarF2.a;
        float strokeWidth = paint.getStrokeWidth();
        l81 l81Var = (l81) g60Var;
        float f = l81Var.q;
        if (strokeWidth != f) {
            a5VarF2.a.setStrokeWidth(f);
        }
        int iA = a5VarF2.a();
        int i = l81Var.s;
        if (!wk0.v(iA, i)) {
            a5VarF2.h(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = l81Var.r;
        if (strokeMiter != f2) {
            a5VarF2.a.setStrokeMiter(f2);
        }
        int iB = a5VarF2.b();
        int i2 = l81Var.t;
        if (!hl0.c(iB, i2)) {
            a5VarF2.i(i2);
        }
        if (!g60.p(null, null)) {
            a5VarF2.a.setPathEffect(null);
        }
        return a5VarF2;
    }

    @Override // defpackage.nq
    public final void c0(tr0 tr0Var, ta taVar, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.c.q(tr0Var, b(taVar, g60Var, f, k9Var, i, 1));
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d.a.getDensity();
    }

    @Override // defpackage.nq
    public final void k(long j, long j2, long j3, float f, int i, float f2, k9 k9Var, int i2) {
        rd rdVar = this.d.c;
        a5 a5VarF = this.g;
        if (a5VarF == null) {
            a5VarF = g60.f();
            a5VarF.j(1);
            this.g = a5VarF;
        }
        a5 a5Var = a5VarF;
        long jB = f2 == 1.0f ? j : sg.b(sg.d(j) * f2, j);
        if (!sg.c(wi0.d(a5Var.a.getColor()), jB)) {
            a5Var.e(jB);
        }
        if (a5Var.c != null) {
            a5Var.g(null);
        }
        if (!g60.p(a5Var.d, k9Var)) {
            a5Var.f(k9Var);
        }
        if (!hm.E(a5Var.b, i2)) {
            a5Var.d(i2);
        }
        Paint paint = a5Var.a;
        if (paint.getStrokeWidth() != f) {
            a5Var.a.setStrokeWidth(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            a5Var.a.setStrokeMiter(4.0f);
        }
        if (!wk0.v(a5Var.a(), i)) {
            a5Var.h(i);
        }
        if (!hl0.c(a5Var.b(), 0)) {
            a5Var.i(0);
        }
        if (!g60.p(null, null)) {
            a5Var.a.setPathEffect(null);
        }
        if (!paint.isFilterBitmap()) {
            a5Var.a.setFilterBitmap(true);
        }
        rdVar.g(j2, j3, a5Var);
    }

    @Override // defpackage.nq
    public final void l0(long j, long j2, long j3, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.c.j(io0.d(j2), io0.e(j2), g41.d(j3) + io0.d(j2), g41.b(j3) + io0.e(j2), a(this, j, g60Var, f, k9Var, i));
    }

    @Override // defpackage.rn
    public final float p() {
        return this.d.a.p();
    }
}
