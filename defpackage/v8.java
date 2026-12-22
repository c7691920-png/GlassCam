package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class v8 extends ok0 implements mq, fo0 {
    public long q;
    public ta r;
    public float s;
    public t31 t;
    public long u;
    public LayoutDirection v;
    public oq0 w;
    public t31 x;

    @Override // defpackage.fo0
    public final void f0() {
        this.u = 9205357640488583168L;
        this.v = null;
        this.w = null;
        this.x = null;
        f60.u(this);
    }

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        h5 h5Var;
        h5 h5Var2;
        if (this.t == yi0.f) {
            if (!sg.c(this.q, sg.g)) {
                nq.u(n80Var, this.q, 0L, 0L, null, 126);
            }
            ta taVar = this.r;
            if (taVar != null) {
                nq.x(n80Var, taVar, 0L, 0L, this.s, null, 118);
            }
        } else {
            aw0 aw0Var = new aw0();
            yd ydVar = n80Var.d;
            if (g41.a(ydVar.f(), this.u) && n80Var.getLayoutDirection() == this.v && g60.p(this.x, this.t)) {
                oq0 oq0Var = this.w;
                g60.s(oq0Var);
                aw0Var.d = oq0Var;
            } else {
                go0.l(this, new u8(aw0Var, this, n80Var, 0));
            }
            this.w = (oq0) aw0Var.d;
            this.u = ydVar.f();
            this.v = n80Var.getLayoutDirection();
            this.x = this.t;
            Object obj = aw0Var.d;
            g60.s(obj);
            oq0 oq0Var2 = (oq0) obj;
            boolean zC = sg.c(this.q, sg.g);
            bu buVar = bu.q;
            if (!zC) {
                long j = this.q;
                if (oq0Var2 instanceof mq0) {
                    vv0 vv0Var = ((mq0) oq0Var2).a;
                    n80Var.l0(j, wk0.a(vv0Var.a, vv0Var.b), go0.a(vv0Var.c(), vv0Var.b()), 1.0f, buVar, null, 3);
                } else {
                    if (oq0Var2 instanceof nq0) {
                        nq0 nq0Var = (nq0) oq0Var2;
                        h5 h5Var3 = nq0Var.b;
                        if (h5Var3 != null) {
                            h5Var2 = h5Var3;
                        } else {
                            my0 my0Var = nq0Var.a;
                            float fB = ll.b(my0Var.h);
                            long jA = wk0.a(my0Var.a, my0Var.b);
                            long jA2 = go0.a(my0Var.b(), my0Var.a());
                            long jC = f60.c(fB, fB);
                            ydVar.d.c.b(io0.d(jA), io0.e(jA), g41.d(jA2) + io0.d(jA), g41.b(jA2) + io0.e(jA), ll.b(jC), ll.c(jC), yd.a(ydVar, j, buVar, 1.0f, null, 3));
                        }
                    } else {
                        if (!(oq0Var2 instanceof lq0)) {
                            throw new ei();
                        }
                        h5Var2 = ((lq0) oq0Var2).a;
                    }
                    n80Var.Q(h5Var2, j, 1.0f, buVar, null, 3);
                }
            }
            ta taVar2 = this.r;
            if (taVar2 != null) {
                float f = this.s;
                if (oq0Var2 instanceof mq0) {
                    vv0 vv0Var2 = ((mq0) oq0Var2).a;
                    n80Var.c(taVar2, wk0.a(vv0Var2.a, vv0Var2.b), go0.a(vv0Var2.c(), vv0Var2.b()), f, buVar, null, 3);
                } else {
                    if (oq0Var2 instanceof nq0) {
                        nq0 nq0Var2 = (nq0) oq0Var2;
                        h5Var = nq0Var2.b;
                        if (h5Var == null) {
                            my0 my0Var2 = nq0Var2.a;
                            float fB2 = ll.b(my0Var2.h);
                            n80Var.d(taVar2, wk0.a(my0Var2.a, my0Var2.b), go0.a(my0Var2.b(), my0Var2.a()), f60.c(fB2, fB2), f, buVar, null, 3);
                        }
                    } else {
                        if (!(oq0Var2 instanceof lq0)) {
                            throw new ei();
                        }
                        h5Var = ((lq0) oq0Var2).a;
                    }
                    n80Var.c0(h5Var, taVar2, f, buVar, null, 3);
                }
            }
        }
        n80Var.a();
    }
}
