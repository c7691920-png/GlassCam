package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class f30 implements uq0 {
    public d30 d;
    public final c30 e;
    public final AndroidComposeView f;
    public n g;
    public b h;
    public boolean j;
    public float[] l;
    public boolean m;
    public int q;
    public oq0 s;
    public h5 t;
    public a5 u;
    public boolean v;
    public long i = wi0.l(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public final float[] k = f60.n();
    public rn n = yi0.b();
    public LayoutDirection o = LayoutDirection.d;
    public final yd p = new yd();
    public long r = rc1.a;
    public final h2 w = new h2(14, this);

    public f30(d30 d30Var, c30 c30Var, AndroidComposeView androidComposeView, n nVar, b bVar) {
        this.d = d30Var;
        this.e = c30Var;
        this.f = androidComposeView;
        this.g = nVar;
        this.h = bVar;
    }

    @Override // defpackage.uq0
    public final void a(rd rdVar, d30 d30Var) {
        Canvas canvasA = q2.a(rdVar);
        if (canvasA.isHardwareAccelerated()) {
            g();
            this.v = this.d.a.y() > 0.0f;
            yd ydVar = this.p;
            p7 p7Var = ydVar.e;
            p7Var.t(rdVar);
            p7Var.b = d30Var;
            yi0.i(ydVar, this.d);
            return;
        }
        d30 d30Var2 = this.d;
        long j = d30Var2.s;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        long j2 = this.i;
        float f3 = ((int) (j2 >> 32)) + f;
        float f4 = f2 + ((int) (j2 & 4294967295L));
        if (d30Var2.a.a() < 1.0f) {
            a5 a5VarF = this.u;
            if (a5VarF == null) {
                a5VarF = g60.f();
                this.u = a5VarF;
            }
            a5VarF.c(this.d.a.a());
            canvasA.saveLayer(f, f2, f3, f4, a5VarF.a);
        } else {
            rdVar.f();
        }
        rdVar.o(f, f2);
        rdVar.l(k());
        d30 d30Var3 = this.d;
        boolean z = d30Var3.v;
        if (z && z) {
            oq0 oq0VarC = d30Var3.c();
            if (oq0VarC instanceof mq0) {
                rd.d(rdVar, ((mq0) oq0VarC).a);
            } else if (oq0VarC instanceof nq0) {
                h5 h5VarC = this.t;
                if (h5VarC == null) {
                    h5VarC = yi0.c();
                    this.t = h5VarC;
                }
                h5VarC.e();
                tr0.a(h5VarC, ((nq0) oq0VarC).a);
                rdVar.k(h5VarC, 1);
            } else if (oq0VarC instanceof lq0) {
                rdVar.k(((lq0) oq0VarC).a, 1);
            }
        }
        n nVar = this.g;
        if (nVar != null) {
            nVar.f(rdVar, null);
        }
        rdVar.a();
    }

    @Override // defpackage.uq0
    public final void b(gx0 gx0Var) {
        b bVar;
        int i;
        b bVar2;
        int i2 = gx0Var.d | this.q;
        this.o = gx0Var.w;
        this.n = gx0Var.v;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.r = gx0Var.q;
        }
        if ((i2 & 1) != 0) {
            d30 d30Var = this.d;
            float f = gx0Var.e;
            e30 e30Var = d30Var.a;
            if (e30Var.p() != f) {
                e30Var.m(f);
            }
        }
        if ((i2 & 2) != 0) {
            d30 d30Var2 = this.d;
            float f2 = gx0Var.f;
            e30 e30Var2 = d30Var2.a;
            if (e30Var2.A() != f2) {
                e30Var2.e(f2);
            }
        }
        if ((i2 & 4) != 0) {
            d30 d30Var3 = this.d;
            float f3 = gx0Var.g;
            e30 e30Var3 = d30Var3.a;
            if (e30Var3.a() != f3) {
                e30Var3.d(f3);
            }
        }
        if ((i2 & 8) != 0) {
            d30 d30Var4 = this.d;
            float f4 = gx0Var.h;
            e30 e30Var4 = d30Var4.a;
            if (e30Var4.H() != f4) {
                e30Var4.c(f4);
            }
        }
        if ((i2 & 16) != 0) {
            d30 d30Var5 = this.d;
            float f5 = gx0Var.i;
            e30 e30Var5 = d30Var5.a;
            if (e30Var5.s() != f5) {
                e30Var5.i(f5);
            }
        }
        boolean z = true;
        if ((i2 & 32) != 0) {
            d30 d30Var6 = this.d;
            float f6 = gx0Var.j;
            e30 e30Var6 = d30Var6.a;
            if (e30Var6.y() != f6) {
                e30Var6.r(f6);
                d30Var6.g = true;
                d30Var6.a();
            }
            if (gx0Var.j > 0.0f && !this.v && (bVar2 = this.h) != null) {
                bVar2.a();
            }
        }
        if ((i2 & 64) != 0) {
            d30 d30Var7 = this.d;
            long j = gx0Var.k;
            e30 e30Var7 = d30Var7.a;
            if (!sg.c(j, e30Var7.F())) {
                e30Var7.x(j);
            }
        }
        if ((i2 & 128) != 0) {
            d30 d30Var8 = this.d;
            long j2 = gx0Var.l;
            e30 e30Var8 = d30Var8.a;
            if (!sg.c(j2, e30Var8.w())) {
                e30Var8.g(j2);
            }
        }
        if ((i2 & 1024) != 0) {
            d30 d30Var9 = this.d;
            float f7 = gx0Var.o;
            e30 e30Var9 = d30Var9.a;
            if (e30Var9.C() != f7) {
                e30Var9.h(f7);
            }
        }
        if ((i2 & 256) != 0) {
            d30 d30Var10 = this.d;
            float f8 = gx0Var.m;
            e30 e30Var10 = d30Var10.a;
            if (e30Var10.L() != f8) {
                e30Var10.n(f8);
            }
        }
        if ((i2 & 512) != 0) {
            d30 d30Var11 = this.d;
            float f9 = gx0Var.n;
            e30 e30Var11 = d30Var11.a;
            if (e30Var11.u() != f9) {
                e30Var11.b(f9);
            }
        }
        if ((i2 & 2048) != 0) {
            d30 d30Var12 = this.d;
            float f10 = gx0Var.p;
            e30 e30Var12 = d30Var12.a;
            if (e30Var12.B() != f10) {
                e30Var12.j(f10);
            }
        }
        if (i3 != 0) {
            long j3 = this.r;
            if (j3 == rc1.a) {
                d30 d30Var13 = this.d;
                if (!io0.b(d30Var13.u, 9205357640488583168L)) {
                    d30Var13.u = 9205357640488583168L;
                    d30Var13.a.E(9205357640488583168L);
                }
            } else {
                d30 d30Var14 = this.d;
                long jA = wk0.a(rc1.a(j3) * ((int) (this.i >> 32)), rc1.b(this.r) * ((int) (this.i & 4294967295L)));
                if (!io0.b(d30Var14.u, jA)) {
                    d30Var14.u = jA;
                    d30Var14.a.E(jA);
                }
            }
        }
        if ((i2 & 16384) != 0) {
            d30 d30Var15 = this.d;
            boolean z2 = gx0Var.s;
            if (d30Var15.v != z2) {
                d30Var15.v = z2;
                d30Var15.g = true;
                d30Var15.a();
            }
        }
        if ((131072 & i2) != 0) {
            d30 d30Var16 = this.d;
            jw0 jw0Var = gx0Var.x;
            e30 e30Var13 = d30Var16.a;
            if (!g60.p(e30Var13.t(), jw0Var)) {
                e30Var13.l(jw0Var);
            }
        }
        if ((32768 & i2) != 0) {
            d30 d30Var17 = this.d;
            int i4 = gx0Var.t;
            if (yi0.l(i4, 0)) {
                i = 0;
            } else if (yi0.l(i4, 1)) {
                i = 1;
            } else {
                i = 2;
                if (!yi0.l(i4, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            e30 e30Var14 = d30Var17.a;
            if (!g60.E(e30Var14.K(), i)) {
                e30Var14.f(i);
            }
        }
        if (g60.p(this.s, gx0Var.y)) {
            z = false;
        } else {
            oq0 oq0Var = gx0Var.y;
            this.s = oq0Var;
            if (oq0Var != null) {
                d30 d30Var18 = this.d;
                if (oq0Var instanceof mq0) {
                    vv0 vv0Var = ((mq0) oq0Var).a;
                    d30Var18.f(wk0.a(vv0Var.a, vv0Var.b), go0.a(vv0Var.c(), vv0Var.b()), 0.0f);
                } else if (oq0Var instanceof lq0) {
                    d30Var18.k = null;
                    d30Var18.i = 9205357640488583168L;
                    d30Var18.h = 0L;
                    d30Var18.j = 0.0f;
                    d30Var18.g = true;
                    d30Var18.n = false;
                    d30Var18.l = ((lq0) oq0Var).a;
                    d30Var18.a();
                } else if (oq0Var instanceof nq0) {
                    nq0 nq0Var = (nq0) oq0Var;
                    h5 h5Var = nq0Var.b;
                    if (h5Var != null) {
                        d30Var18.k = null;
                        d30Var18.i = 9205357640488583168L;
                        d30Var18.h = 0L;
                        d30Var18.j = 0.0f;
                        d30Var18.g = true;
                        d30Var18.n = false;
                        d30Var18.l = h5Var;
                        d30Var18.a();
                    } else {
                        my0 my0Var = nq0Var.a;
                        d30Var18.f(wk0.a(my0Var.a, my0Var.b), go0.a(my0Var.b(), my0Var.a()), ll.b(my0Var.h));
                    }
                }
                if ((oq0Var instanceof lq0) && Build.VERSION.SDK_INT < 33 && (bVar = this.h) != null) {
                    bVar.a();
                }
            }
        }
        this.q = gx0Var.d;
        if (i2 != 0 || z) {
            ri1.a.a(this.f);
        }
    }

    @Override // defpackage.uq0
    public final void c(n nVar, b bVar) {
        c30 c30Var = this.e;
        if (c30Var == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.d.r) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.d = c30Var.a();
        this.j = false;
        this.g = nVar;
        this.h = bVar;
        this.r = rc1.a;
        this.v = false;
        this.i = wi0.l(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.s = null;
        this.q = 0;
    }

    @Override // defpackage.uq0
    public final void d() {
        this.g = null;
        this.h = null;
        this.j = true;
        boolean z = this.m;
        AndroidComposeView androidComposeView = this.f;
        if (z) {
            this.m = false;
            androidComposeView.u(this, false);
        }
        c30 c30Var = this.e;
        if (c30Var != null) {
            c30Var.b(this.d);
            androidComposeView.C(this);
        }
    }

    @Override // defpackage.uq0
    public final long e(long j, boolean z) {
        if (!z) {
            return f60.w(j, k());
        }
        float[] fArrK = k();
        float[] fArrN = this.l;
        if (fArrN == null) {
            fArrN = f60.n();
            this.l = fArrN;
        }
        if (!g60.M(fArrK, fArrN)) {
            fArrN = null;
        }
        if (fArrN != null) {
            return f60.w(j, fArrN);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.uq0
    public final void f(long j) {
        d30 d30Var = this.d;
        if (!s50.a(d30Var.s, j)) {
            d30Var.s = j;
            d30Var.a.G(d30Var.t, (int) (j >> 32), (int) (j & 4294967295L));
        }
        ri1.a.a(this.f);
    }

    @Override // defpackage.uq0
    public final void g() {
        if (this.m) {
            if (this.r != rc1.a && !z50.a(this.d.t, this.i)) {
                d30 d30Var = this.d;
                long jA = wk0.a(rc1.a(this.r) * ((int) (this.i >> 32)), rc1.b(this.r) * ((int) (this.i & 4294967295L)));
                if (!io0.b(d30Var.u, jA)) {
                    d30Var.u = jA;
                    d30Var.a.E(jA);
                }
            }
            d30 d30Var2 = this.d;
            rn rnVar = this.n;
            LayoutDirection layoutDirection = this.o;
            long j = this.i;
            if (!z50.a(d30Var2.t, j)) {
                d30Var2.t = j;
                long j2 = d30Var2.s;
                d30Var2.a.G(j, (int) (j2 >> 32), (int) (4294967295L & j2));
                if (d30Var2.i == 9205357640488583168L) {
                    d30Var2.g = true;
                    d30Var2.a();
                }
            }
            d30Var2.b = rnVar;
            d30Var2.c = layoutDirection;
            d30Var2.d = this.w;
            d30Var2.e();
            if (this.m) {
                this.m = false;
                this.f.u(this, false);
            }
        }
    }

    @Override // defpackage.uq0
    public final void h(long j) {
        if (z50.a(j, this.i)) {
            return;
        }
        this.i = j;
        if (this.m || this.j) {
            return;
        }
        AndroidComposeView androidComposeView = this.f;
        androidComposeView.invalidate();
        if (true != this.m) {
            this.m = true;
            androidComposeView.u(this, true);
        }
    }

    @Override // defpackage.uq0
    public final void i(zl0 zl0Var, boolean z) {
        if (!z) {
            f60.x(k(), zl0Var);
            return;
        }
        float[] fArrK = k();
        float[] fArrN = this.l;
        if (fArrN == null) {
            fArrN = f60.n();
            this.l = fArrN;
        }
        if (!g60.M(fArrK, fArrN)) {
            fArrN = null;
        }
        if (fArrN != null) {
            f60.x(fArrN, zl0Var);
            return;
        }
        zl0Var.a = 0.0f;
        zl0Var.b = 0.0f;
        zl0Var.c = 0.0f;
        zl0Var.d = 0.0f;
    }

    @Override // defpackage.uq0
    public final void invalidate() {
        if (this.m || this.j) {
            return;
        }
        AndroidComposeView androidComposeView = this.f;
        androidComposeView.invalidate();
        if (true != this.m) {
            this.m = true;
            androidComposeView.u(this, true);
        }
    }

    @Override // defpackage.uq0
    public final boolean j(long j) {
        float fD = io0.d(j);
        float fE = io0.e(j);
        d30 d30Var = this.d;
        if (d30Var.v) {
            return eo0.j(d30Var.c(), fD, fE, null, null);
        }
        return true;
    }

    public final float[] k() {
        d30 d30Var = this.d;
        long jF = wk0.D(d30Var.u) ? go0.f(wi0.i0(this.i)) : d30Var.u;
        float[] fArr = this.k;
        f60.J(fArr);
        float[] fArrN = f60.n();
        f60.S(fArrN, -io0.d(jF), -io0.e(jF));
        f60.P(fArr, fArrN);
        float[] fArrN2 = f60.n();
        e30 e30Var = d30Var.a;
        f60.S(fArrN2, e30Var.H(), e30Var.s());
        double dL = (((double) e30Var.L()) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(dL);
        float fSin = (float) Math.sin(dL);
        float f = fArrN2[1];
        float f2 = fArrN2[2];
        float f3 = fArrN2[5];
        float f4 = fArrN2[6];
        float f5 = fArrN2[9];
        float f6 = fArrN2[10];
        float f7 = fArrN2[13];
        float f8 = fArrN2[14];
        fArrN2[1] = (f * fCos) - (f2 * fSin);
        fArrN2[2] = (f2 * fCos) + (f * fSin);
        fArrN2[5] = (f3 * fCos) - (f4 * fSin);
        fArrN2[6] = (f4 * fCos) + (f3 * fSin);
        fArrN2[9] = (f5 * fCos) - (f6 * fSin);
        fArrN2[10] = (f6 * fCos) + (f5 * fSin);
        fArrN2[13] = (f7 * fCos) - (f8 * fSin);
        fArrN2[14] = (f8 * fCos) + (f7 * fSin);
        double dU = (((double) e30Var.u()) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(dU);
        float fSin2 = (float) Math.sin(dU);
        float f9 = fArrN2[0];
        float f10 = fArrN2[2];
        float f11 = fArrN2[4];
        float f12 = fArrN2[6];
        float f13 = (f12 * fSin2) + (f11 * fCos2);
        float f14 = (f12 * fCos2) + ((-f11) * fSin2);
        float f15 = fArrN2[8];
        float f16 = fArrN2[10];
        float f17 = (f16 * fSin2) + (f15 * fCos2);
        float f18 = (f16 * fCos2) + ((-f15) * fSin2);
        float f19 = fArrN2[12];
        float f20 = fArrN2[14];
        fArrN2[0] = (f10 * fSin2) + (f9 * fCos2);
        fArrN2[2] = (f10 * fCos2) + ((-f9) * fSin2);
        fArrN2[4] = f13;
        fArrN2[6] = f14;
        fArrN2[8] = f17;
        fArrN2[10] = f18;
        fArrN2[12] = (f20 * fSin2) + (f19 * fCos2);
        fArrN2[14] = (f20 * fCos2) + ((-f19) * fSin2);
        double dC = (((double) e30Var.C()) * 3.141592653589793d) / 180.0d;
        float fCos3 = (float) Math.cos(dC);
        float fSin3 = (float) Math.sin(dC);
        float f21 = fArrN2[0];
        float f22 = fArrN2[4];
        float f23 = (fSin3 * f22) + (fCos3 * f21);
        float f24 = -fSin3;
        float f25 = (f21 * f24) + (f22 * fCos3);
        float f26 = fArrN2[1];
        float f27 = fArrN2[5];
        float f28 = (fSin3 * f27) + (fCos3 * f26);
        float f29 = fArrN2[2];
        float f30 = fArrN2[6];
        float f31 = (fSin3 * f30) + (fCos3 * f29);
        float f32 = fArrN2[3];
        float f33 = fArrN2[7];
        fArrN2[0] = f23;
        fArrN2[1] = f28;
        fArrN2[2] = f31;
        fArrN2[3] = (fSin3 * f33) + (fCos3 * f32);
        fArrN2[4] = f25;
        fArrN2[5] = (f27 * fCos3) + (f26 * f24);
        fArrN2[6] = (f30 * fCos3) + (f29 * f24);
        fArrN2[7] = (fCos3 * f33) + (f24 * f32);
        float fP = e30Var.p();
        float fA = e30Var.A();
        fArrN2[0] = fArrN2[0] * fP;
        fArrN2[1] = fArrN2[1] * fP;
        fArrN2[2] = fArrN2[2] * fP;
        fArrN2[3] = fArrN2[3] * fP;
        fArrN2[4] = fArrN2[4] * fA;
        fArrN2[5] = fArrN2[5] * fA;
        fArrN2[6] = fArrN2[6] * fA;
        fArrN2[7] = fArrN2[7] * fA;
        fArrN2[8] = fArrN2[8] * 1.0f;
        fArrN2[9] = fArrN2[9] * 1.0f;
        fArrN2[10] = fArrN2[10] * 1.0f;
        fArrN2[11] = fArrN2[11] * 1.0f;
        f60.P(fArr, fArrN2);
        float[] fArrN3 = f60.n();
        f60.S(fArrN3, io0.d(jF), io0.e(jF));
        f60.P(fArr, fArrN3);
        return fArr;
    }
}
