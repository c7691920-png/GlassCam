package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class pq0 {
    public boolean a = true;
    public final Outline b;
    public oq0 c;
    public h5 d;
    public tr0 e;
    public boolean f;
    public boolean g;
    public tr0 h;
    public my0 i;
    public float j;
    public long k;
    public long l;
    public boolean m;

    public pq0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.b = outline;
        this.k = 0L;
        this.l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final void a(rd rdVar) {
        d();
        tr0 tr0Var = this.e;
        if (tr0Var != null) {
            rdVar.k(tr0Var, 1);
            return;
        }
        float f = this.j;
        if (f <= 0.0f) {
            rdVar.n(io0.d(this.k), io0.e(this.k), io0.d(this.k) + g41.d(this.l), io0.e(this.k) + g41.b(this.l), 1);
            return;
        }
        tr0 tr0VarC = this.h;
        my0 my0Var = this.i;
        if (tr0VarC != null) {
            long j = this.k;
            long j2 = this.l;
            if (my0Var == null || !vn0.r(my0Var)) {
                float fD = io0.d(this.k);
                float fE = io0.e(this.k);
                float fD2 = g41.d(this.l) + io0.d(this.k);
                float fB = g41.b(this.l) + io0.e(this.k);
                float f2 = this.j;
                long jC = f60.c(f2, f2);
                long jC2 = f60.c(ll.b(jC), ll.c(jC));
                my0 my0Var2 = new my0(fD, fE, fD2, fB, jC2, jC2, jC2, jC2);
                if (tr0VarC == null) {
                    tr0VarC = yi0.c();
                } else {
                    ((h5) tr0VarC).e();
                }
                tr0.a(tr0VarC, my0Var2);
                this.i = my0Var2;
                this.h = tr0VarC;
            } else {
                if (my0Var.a == io0.d(j)) {
                    if (my0Var.b == io0.e(j)) {
                        if (my0Var.c == g41.d(j2) + io0.d(j)) {
                            if (my0Var.d != g41.b(j2) + io0.e(j) || ll.b(my0Var.e) != f) {
                                float fD3 = io0.d(this.k);
                                float fE2 = io0.e(this.k);
                                float fD4 = g41.d(this.l) + io0.d(this.k);
                                float fB2 = g41.b(this.l) + io0.e(this.k);
                                float f3 = this.j;
                                long jC3 = f60.c(f3, f3);
                                long jC4 = f60.c(ll.b(jC3), ll.c(jC3));
                                my0 my0Var3 = new my0(fD3, fE2, fD4, fB2, jC4, jC4, jC4, jC4);
                                if (tr0VarC == null) {
                                    tr0VarC = yi0.c();
                                } else {
                                    ((h5) tr0VarC).e();
                                }
                                tr0.a(tr0VarC, my0Var3);
                                this.i = my0Var3;
                                this.h = tr0VarC;
                            }
                        } else {
                            float fD5 = io0.d(this.k);
                            float fE3 = io0.e(this.k);
                            float fD6 = g41.d(this.l) + io0.d(this.k);
                            float fB3 = g41.b(this.l) + io0.e(this.k);
                            float f4 = this.j;
                            long jC5 = f60.c(f4, f4);
                            long jC6 = f60.c(ll.b(jC5), ll.c(jC5));
                            my0 my0Var4 = new my0(fD5, fE3, fD6, fB3, jC6, jC6, jC6, jC6);
                            if (tr0VarC == null) {
                                tr0VarC = yi0.c();
                            } else {
                                ((h5) tr0VarC).e();
                            }
                            tr0.a(tr0VarC, my0Var4);
                            this.i = my0Var4;
                            this.h = tr0VarC;
                        }
                    } else {
                        float fD7 = io0.d(this.k);
                        float fE4 = io0.e(this.k);
                        float fD8 = g41.d(this.l) + io0.d(this.k);
                        float fB4 = g41.b(this.l) + io0.e(this.k);
                        float f5 = this.j;
                        long jC7 = f60.c(f5, f5);
                        long jC8 = f60.c(ll.b(jC7), ll.c(jC7));
                        my0 my0Var5 = new my0(fD7, fE4, fD8, fB4, jC8, jC8, jC8, jC8);
                        if (tr0VarC == null) {
                            tr0VarC = yi0.c();
                        } else {
                            ((h5) tr0VarC).e();
                        }
                        tr0.a(tr0VarC, my0Var5);
                        this.i = my0Var5;
                        this.h = tr0VarC;
                    }
                } else {
                    float fD9 = io0.d(this.k);
                    float fE5 = io0.e(this.k);
                    float fD10 = g41.d(this.l) + io0.d(this.k);
                    float fB5 = g41.b(this.l) + io0.e(this.k);
                    float f6 = this.j;
                    long jC9 = f60.c(f6, f6);
                    long jC10 = f60.c(ll.b(jC9), ll.c(jC9));
                    my0 my0Var6 = new my0(fD9, fE5, fD10, fB5, jC10, jC10, jC10, jC10);
                    if (tr0VarC == null) {
                        tr0VarC = yi0.c();
                    } else {
                        ((h5) tr0VarC).e();
                    }
                    tr0.a(tr0VarC, my0Var6);
                    this.i = my0Var6;
                    this.h = tr0VarC;
                }
            }
        } else {
            float fD11 = io0.d(this.k);
            float fE6 = io0.e(this.k);
            float fD12 = g41.d(this.l) + io0.d(this.k);
            float fB6 = g41.b(this.l) + io0.e(this.k);
            float f7 = this.j;
            long jC11 = f60.c(f7, f7);
            long jC12 = f60.c(ll.b(jC11), ll.c(jC11));
            my0 my0Var7 = new my0(fD11, fE6, fD12, fB6, jC12, jC12, jC12, jC12);
            if (tr0VarC == null) {
                tr0VarC = yi0.c();
            } else {
                ((h5) tr0VarC).e();
            }
            tr0.a(tr0VarC, my0Var7);
            this.i = my0Var7;
            this.h = tr0VarC;
        }
        rdVar.k(tr0VarC, 1);
    }

    public final Outline b() {
        d();
        if (this.m && this.a) {
            return this.b;
        }
        return null;
    }

    public final boolean c(oq0 oq0Var, float f, boolean z, float f2, long j) {
        this.b.setAlpha(f);
        boolean zP = g60.p(this.c, oq0Var);
        boolean z2 = !zP;
        if (!zP) {
            this.c = oq0Var;
            this.f = true;
        }
        this.l = j;
        boolean z3 = oq0Var != null && (z || f2 > 0.0f);
        if (this.m != z3) {
            this.m = z3;
            this.f = true;
        }
        return z2;
    }

    public final void d() {
        if (this.f) {
            this.k = 0L;
            this.j = 0.0f;
            this.e = null;
            this.f = false;
            this.g = false;
            oq0 oq0Var = this.c;
            Outline outline = this.b;
            if (oq0Var == null || !this.m || g41.d(this.l) <= 0.0f || g41.b(this.l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.a = true;
            if (oq0Var instanceof mq0) {
                vv0 vv0Var = ((mq0) oq0Var).a;
                float f = vv0Var.a;
                float f2 = vv0Var.b;
                this.k = wk0.a(f, f2);
                this.l = go0.a(vv0Var.c(), vv0Var.b());
                outline.setRect(Math.round(f), Math.round(f2), Math.round(vv0Var.c), Math.round(vv0Var.d));
                return;
            }
            if (!(oq0Var instanceof nq0)) {
                if (oq0Var instanceof lq0) {
                    e(((lq0) oq0Var).a);
                    return;
                }
                return;
            }
            my0 my0Var = ((nq0) oq0Var).a;
            float fB = ll.b(my0Var.e);
            float f3 = my0Var.a;
            float f4 = my0Var.b;
            this.k = wk0.a(f3, f4);
            this.l = go0.a(my0Var.b(), my0Var.a());
            if (vn0.r(my0Var)) {
                this.b.setRoundRect(Math.round(f3), Math.round(f4), Math.round(my0Var.c), Math.round(my0Var.d), fB);
                this.j = fB;
                return;
            }
            h5 h5VarC = this.d;
            if (h5VarC == null) {
                h5VarC = yi0.c();
                this.d = h5VarC;
            }
            h5VarC.e();
            tr0.a(h5VarC, my0Var);
            e(h5VarC);
        }
    }

    public final void e(tr0 tr0Var) {
        int i = Build.VERSION.SDK_INT;
        Outline outline = this.b;
        if (i <= 28 && !((h5) tr0Var).a.isConvex()) {
            this.a = false;
            outline.setEmpty();
            this.g = true;
        } else {
            if (!(tr0Var instanceof h5)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((h5) tr0Var).a);
            this.g = !outline.canClip();
        }
        this.e = tr0Var;
    }
}
