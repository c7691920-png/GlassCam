package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class n80 implements nq {
    public final yd d = new yd();
    public mq e;

    @Override // defpackage.rn
    public final long C(long j) {
        return this.d.C(j);
    }

    @Override // defpackage.rn
    public final float E() {
        return this.d.E();
    }

    @Override // defpackage.rn
    public final long F(float f) {
        return this.d.F(f);
    }

    @Override // defpackage.rn
    public final float J(float f) {
        return this.d.getDensity() * f;
    }

    @Override // defpackage.rn
    public final float L(long j) {
        return this.d.L(j);
    }

    @Override // defpackage.nq
    public final void Q(h5 h5Var, long j, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.Q(h5Var, j, f, g60Var, k9Var, i);
    }

    @Override // defpackage.nq
    public final p7 V() {
        return this.d.e;
    }

    @Override // defpackage.rn
    public final long X(float f) {
        return this.d.X(f);
    }

    @Override // defpackage.nq
    public final void Y(long j, float f, long j2, float f2, g60 g60Var, k9 k9Var, int i) {
        this.d.Y(j, f, j2, f2, g60Var, k9Var, i);
    }

    public final void a() {
        yd ydVar = this.d;
        rd rdVarH = ydVar.e.h();
        mn mnVar = this.e;
        g60.s(mnVar);
        ok0 ok0Var = (ok0) mnVar;
        ok0 ok0VarN = ok0Var.d.i;
        if (ok0VarN != null && (ok0VarN.g & 4) != 0) {
            while (true) {
                if (ok0VarN != null) {
                    int i = ok0VarN.f;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            ok0VarN = ok0VarN.i;
                        }
                    }
                }
                ok0VarN = null;
                break;
            }
        } else {
            ok0VarN = null;
            break;
        }
        if (ok0VarN == null) {
            un0 un0VarS = g60.S(mnVar, 4);
            if (un0VarS.B0() == ok0Var.d) {
                un0VarS = un0VarS.p;
                g60.s(un0VarS);
            }
            un0VarS.N0(rdVarH, (d30) ydVar.e.b);
            return;
        }
        lm0 lm0Var = null;
        while (ok0VarN != null) {
            if (ok0VarN instanceof mq) {
                mq mqVar = (mq) ok0VarN;
                d30 d30Var = (d30) ydVar.e.b;
                un0 un0VarS2 = g60.S(mqVar, 4);
                long jI0 = wi0.i0(un0VarS2.f);
                l80 l80Var = un0VarS2.o;
                l80Var.getClass();
                o80.a(l80Var).getSharedDrawScope().b(rdVarH, jI0, un0VarS2, mqVar, d30Var);
            } else if ((ok0VarN.f & 4) != 0 && (ok0VarN instanceof nn)) {
                int i2 = 0;
                for (ok0 ok0Var2 = ((nn) ok0VarN).r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
                    if ((ok0Var2.f & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            ok0VarN = ok0Var2;
                        } else {
                            if (lm0Var == null) {
                                lm0Var = new lm0(new ok0[16]);
                            }
                            if (ok0VarN != null) {
                                lm0Var.b(ok0VarN);
                                ok0VarN = null;
                            }
                            lm0Var.b(ok0Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            ok0VarN = g60.n(lm0Var);
        }
    }

    public final void b(rd rdVar, long j, un0 un0Var, mq mqVar, d30 d30Var) {
        mq mqVar2 = this.e;
        this.e = mqVar;
        LayoutDirection layoutDirection = un0Var.o.v;
        yd ydVar = this.d;
        rn rnVarJ = ydVar.e.j();
        p7 p7Var = ydVar.e;
        LayoutDirection layoutDirectionM = p7Var.m();
        rd rdVarH = p7Var.h();
        long jN = p7Var.n();
        d30 d30Var2 = (d30) p7Var.b;
        p7Var.u(un0Var);
        p7Var.w(layoutDirection);
        p7Var.t(rdVar);
        p7Var.x(j);
        p7Var.b = d30Var;
        rdVar.f();
        try {
            mqVar.g(this);
            rdVar.a();
            p7Var.u(rnVarJ);
            p7Var.w(layoutDirectionM);
            p7Var.t(rdVarH);
            p7Var.x(jN);
            p7Var.b = d30Var2;
            this.e = mqVar2;
        } catch (Throwable th) {
            rdVar.a();
            p7Var.u(rnVarJ);
            p7Var.w(layoutDirectionM);
            p7Var.t(rdVarH);
            p7Var.x(jN);
            p7Var.b = d30Var2;
            throw th;
        }
    }

    public final void c(ta taVar, long j, long j2, float f, g60 g60Var, k9 k9Var, int i) {
        yd ydVar = this.d;
        ydVar.d.c.j(io0.d(j), io0.e(j), g41.d(j2) + io0.d(j), g41.b(j2) + io0.e(j), ydVar.b(taVar, g60Var, f, k9Var, i, 1));
    }

    @Override // defpackage.nq
    public final void c0(tr0 tr0Var, ta taVar, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.c0(tr0Var, taVar, f, g60Var, k9Var, i);
    }

    public final void d(ta taVar, long j, long j2, long j3, float f, g60 g60Var, k9 k9Var, int i) {
        yd ydVar = this.d;
        ydVar.d.c.b(io0.d(j), io0.e(j), g41.d(j2) + io0.d(j), g41.b(j2) + io0.e(j), ll.b(j3), ll.c(j3), ydVar.b(taVar, g60Var, f, k9Var, i, 1));
    }

    @Override // defpackage.rn
    public final float d0(long j) {
        return this.d.d0(j);
    }

    @Override // defpackage.rn
    public final float e0(float f) {
        return f / this.d.getDensity();
    }

    @Override // defpackage.nq
    public final long f() {
        return this.d.f();
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.d.getDensity();
    }

    public final LayoutDirection getLayoutDirection() {
        return this.d.d.b;
    }

    @Override // defpackage.rn
    public final int h(float f) {
        return this.d.h(f);
    }

    @Override // defpackage.nq
    public final void k(long j, long j2, long j3, float f, int i, float f2, k9 k9Var, int i2) {
        this.d.k(j, j2, j3, f, i, f2, k9Var, i2);
    }

    @Override // defpackage.nq
    public final void l0(long j, long j2, long j3, float f, g60 g60Var, k9 k9Var, int i) {
        this.d.l0(j, j2, j3, f, g60Var, k9Var, i);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.d.p();
    }

    @Override // defpackage.nq
    public final long t() {
        return this.d.t();
    }
}
