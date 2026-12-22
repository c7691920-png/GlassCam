package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class ow0 implements uq0 {
    public final AndroidComposeView d;
    public n e;
    public b f;
    public boolean g;
    public boolean i;
    public boolean j;
    public a5 k;
    public final co o;
    public int p;
    public final pq0 h = new pq0();
    public final w70 l = new w70(u3.D);
    public final zd m = new zd();
    public long n = rc1.a;

    public ow0(AndroidComposeView androidComposeView, n nVar, b bVar) {
        this.d = androidComposeView;
        this.e = nVar;
        this.f = bVar;
        co mw0Var = Build.VERSION.SDK_INT >= 29 ? new mw0() : new kw0(androidComposeView);
        mw0Var.I();
        mw0Var.E(false);
        this.o = mw0Var;
    }

    @Override // defpackage.uq0
    public final void a(rd rdVar, d30 d30Var) {
        Canvas canvasA = q2.a(rdVar);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        co coVar = this.o;
        if (zIsHardwareAccelerated) {
            g();
            boolean z = coVar.K() > 0.0f;
            this.j = z;
            if (z) {
                rdVar.m();
            }
            coVar.y(canvasA);
            if (this.j) {
                rdVar.h();
                return;
            }
            return;
        }
        float fA = coVar.A();
        float fZ = coVar.z();
        float fU = coVar.u();
        float fT = coVar.t();
        if (coVar.a() < 1.0f) {
            a5 a5VarF = this.k;
            if (a5VarF == null) {
                a5VarF = g60.f();
                this.k = a5VarF;
            }
            a5VarF.c(coVar.a());
            canvasA.saveLayer(fA, fZ, fU, fT, a5VarF.a);
        } else {
            rdVar.f();
        }
        rdVar.o(fA, fZ);
        rdVar.l(this.l.b(coVar));
        if (coVar.v() || coVar.x()) {
            this.h.a(rdVar);
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.f(rdVar, null);
        }
        rdVar.a();
        k(false);
    }

    @Override // defpackage.uq0
    public final void b(gx0 gx0Var) {
        b bVar;
        int i = gx0Var.d | this.p;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.n = gx0Var.q;
        }
        co coVar = this.o;
        boolean zV = coVar.v();
        pq0 pq0Var = this.h;
        boolean z = false;
        boolean z2 = zV && pq0Var.g;
        if ((i & 1) != 0) {
            coVar.m(gx0Var.e);
        }
        if ((i & 2) != 0) {
            coVar.e(gx0Var.f);
        }
        if ((i & 4) != 0) {
            coVar.d(gx0Var.g);
        }
        if ((i & 8) != 0) {
            coVar.c(gx0Var.h);
        }
        if ((i & 16) != 0) {
            coVar.i(gx0Var.i);
        }
        if ((i & 32) != 0) {
            coVar.r(gx0Var.j);
        }
        if ((i & 64) != 0) {
            coVar.L(wi0.d0(gx0Var.k));
        }
        if ((i & 128) != 0) {
            coVar.G(wi0.d0(gx0Var.l));
        }
        if ((i & 1024) != 0) {
            coVar.h(gx0Var.o);
        }
        if ((i & 256) != 0) {
            coVar.n(gx0Var.m);
        }
        if ((i & 512) != 0) {
            coVar.b(gx0Var.n);
        }
        if ((i & 2048) != 0) {
            coVar.j(gx0Var.p);
        }
        if (i2 != 0) {
            coVar.D(rc1.a(this.n) * coVar.f());
            coVar.q(rc1.b(this.n) * coVar.g());
        }
        boolean z3 = gx0Var.s;
        it0 it0Var = yi0.f;
        boolean z4 = z3 && gx0Var.r != it0Var;
        if ((i & 24576) != 0) {
            coVar.B(z4);
            coVar.E(gx0Var.s && gx0Var.r == it0Var);
        }
        if ((131072 & i) != 0) {
            coVar.l(gx0Var.x);
        }
        if ((32768 & i) != 0) {
            coVar.C(gx0Var.t);
        }
        boolean zC = this.h.c(gx0Var.y, gx0Var.g, z4, gx0Var.j, gx0Var.u);
        if (pq0Var.f) {
            coVar.F(pq0Var.b());
        }
        if (z4 && pq0Var.g) {
            z = true;
        }
        AndroidComposeView androidComposeView = this.d;
        if (z2 == z && (!z || !zC)) {
            ri1.a.a(androidComposeView);
        } else if (!this.g && !this.i) {
            androidComposeView.invalidate();
            k(true);
        }
        if (!this.j && coVar.K() > 0.0f && (bVar = this.f) != null) {
            bVar.a();
        }
        if ((i & 7963) != 0) {
            this.l.c();
        }
        this.p = gx0Var.d;
    }

    @Override // defpackage.uq0
    public final void c(n nVar, b bVar) {
        k(false);
        this.i = false;
        this.j = false;
        this.n = rc1.a;
        this.e = nVar;
        this.f = bVar;
    }

    @Override // defpackage.uq0
    public final void d() {
        co coVar = this.o;
        if (coVar.k()) {
            coVar.o();
        }
        this.e = null;
        this.f = null;
        this.i = true;
        k(false);
        AndroidComposeView androidComposeView = this.d;
        androidComposeView.C = true;
        androidComposeView.C(this);
    }

    @Override // defpackage.uq0
    public final long e(long j, boolean z) {
        co coVar = this.o;
        w70 w70Var = this.l;
        if (!z) {
            return f60.w(j, w70Var.b(coVar));
        }
        float[] fArrA = w70Var.a(coVar);
        if (fArrA != null) {
            return f60.w(j, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.uq0
    public final void f(long j) {
        co coVar = this.o;
        int iA = coVar.A();
        int iZ = coVar.z();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (iA == i && iZ == i2) {
            return;
        }
        if (iA != i) {
            coVar.s(i - iA);
        }
        if (iZ != i2) {
            coVar.w(i2 - iZ);
        }
        ri1.a.a(this.d);
        this.l.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    @Override // defpackage.uq0
    public final void g() {
        tr0 tr0Var;
        boolean z = this.g;
        co coVar = this.o;
        if (z || !coVar.k()) {
            if (coVar.v()) {
                pq0 pq0Var = this.h;
                if (pq0Var.g) {
                    pq0Var.d();
                    tr0Var = pq0Var.e;
                } else {
                    tr0Var = null;
                }
            } else {
                tr0Var = null;
            }
            n nVar = this.e;
            if (nVar != null) {
                coVar.p(this.m, tr0Var, new h2(22, nVar));
            }
            k(false);
        }
    }

    @Override // defpackage.uq0
    public final void h(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float fA = rc1.a(this.n) * i;
        co coVar = this.o;
        coVar.D(fA);
        coVar.q(rc1.b(this.n) * i2);
        if (coVar.H(coVar.A(), coVar.z(), coVar.A() + i, coVar.z() + i2)) {
            coVar.F(this.h.b());
            if (!this.g && !this.i) {
                this.d.invalidate();
                k(true);
            }
            this.l.c();
        }
    }

    @Override // defpackage.uq0
    public final void i(zl0 zl0Var, boolean z) {
        co coVar = this.o;
        w70 w70Var = this.l;
        if (!z) {
            f60.x(w70Var.b(coVar), zl0Var);
            return;
        }
        float[] fArrA = w70Var.a(coVar);
        if (fArrA != null) {
            f60.x(fArrA, zl0Var);
            return;
        }
        zl0Var.a = 0.0f;
        zl0Var.b = 0.0f;
        zl0Var.c = 0.0f;
        zl0Var.d = 0.0f;
    }

    @Override // defpackage.uq0
    public final void invalidate() {
        if (this.g || this.i) {
            return;
        }
        this.d.invalidate();
        k(true);
    }

    @Override // defpackage.uq0
    public final boolean j(long j) {
        oq0 oq0Var;
        float fD = io0.d(j);
        float fE = io0.e(j);
        co coVar = this.o;
        if (coVar.x()) {
            return 0.0f <= fD && fD < ((float) coVar.f()) && 0.0f <= fE && fE < ((float) coVar.g());
        }
        if (!coVar.v()) {
            return true;
        }
        pq0 pq0Var = this.h;
        if (pq0Var.m && (oq0Var = pq0Var.c) != null) {
            return eo0.j(oq0Var, io0.d(j), io0.e(j), null, null);
        }
        return true;
    }

    public final void k(boolean z) {
        if (z != this.g) {
            this.g = z;
            this.d.u(this, z);
        }
    }
}
