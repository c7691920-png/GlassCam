package defpackage;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.lazy.layout.a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class za0 implements h11 {
    public static final q7 w;
    public final bn a = new bn(2);
    public boolean b;
    public sa0 c;
    public final ef d;
    public final qr0 e;
    public final ol0 f;
    public float g;
    public final jn h;
    public final boolean i;
    public l80 j;
    public final ua0 k;
    public final s8 l;
    public final a m;
    public final fa n;
    public final aa0 o;
    public final d1 p;
    public final x90 q;
    public final gm0 r;
    public final qr0 s;
    public final qr0 t;
    public final gm0 u;
    public c7 v;

    static {
        u3 u3Var = u3.B;
        ra0 ra0Var = ra0.g;
        n nVar = new n(u3Var);
        od1.u(1, ra0Var);
        int i = vz0.a;
        w = new q7(16, nVar, ra0Var);
    }

    public za0(int i, int i2) {
        ef efVar = new ef();
        efVar.b = go0.k(i);
        efVar.c = go0.k(i2);
        efVar.e = new v90(i, 30, 100);
        this.d = efVar;
        this.e = wk0.E(cb0.b, d2.G);
        this.f = new ol0();
        this.h = new jn(new h2(17, this));
        this.i = true;
        this.k = new ua0(this);
        this.l = new s8();
        this.m = new a();
        this.n = new fa(1);
        this.o = new aa0(new g1(i, 1, this));
        this.p = new d1(12, this);
        this.q = new x90();
        this.r = eo0.c();
        Boolean bool = Boolean.FALSE;
        d2 d2Var = d2.M;
        this.s = wk0.E(bool, d2Var);
        this.t = wk0.E(bool, d2Var);
        this.u = eo0.c();
        this.v = new c7(xe1.a, Float.valueOf(0.0f), new d7(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.h11
    public final Object a(MutatePriority mutatePriority, gx gxVar, il ilVar) {
        va0 va0Var;
        za0 za0Var;
        if (ilVar instanceof va0) {
            va0Var = (va0) ilVar;
            int i = va0Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                va0Var.l = i - Integer.MIN_VALUE;
            } else {
                va0Var = new va0(this, ilVar);
            }
        } else {
            va0Var = new va0(this, ilVar);
        }
        Object obj = va0Var.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = va0Var.l;
        if (i2 != 0) {
            if (i2 == 1) {
                gxVar = va0Var.i;
                mutatePriority = va0Var.h;
                za0Var = va0Var.g;
                k2.B(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            return ie1.a;
        }
        k2.B(obj);
        va0Var.g = this;
        va0Var.h = mutatePriority;
        va0Var.i = gxVar;
        va0Var.l = 1;
        if (this.l.i(va0Var) == coroutineSingletons) {
            return coroutineSingletons;
        }
        za0Var = this;
        jn jnVar = za0Var.h;
        va0Var.g = null;
        va0Var.h = null;
        va0Var.i = null;
        va0Var.l = 2;
        if (jnVar.a(mutatePriority, gxVar, va0Var) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return ie1.a;
    }

    @Override // defpackage.h11
    public final boolean b() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // defpackage.h11
    public final float c(float f) {
        return this.h.c(f);
    }

    @Override // defpackage.h11
    public final boolean d() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // defpackage.h11
    public final boolean e() {
        return this.h.e();
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void f(sa0 sa0Var, boolean z, boolean z2) {
        if (!z && this.b) {
            this.c = sa0Var;
            return;
        }
        if (z) {
            this.b = true;
        }
        ta0 ta0Var = sa0Var.a;
        this.t.setValue(Boolean.valueOf(((ta0Var != null ? ta0Var.a : 0) == 0 && sa0Var.b == 0) ? false : true));
        this.s.setValue(Boolean.valueOf(sa0Var.c));
        this.g -= sa0Var.d;
        this.e.setValue(sa0Var);
        ef efVar = this.d;
        if (z2) {
            int i = sa0Var.b;
            if (i < 0.0f) {
                efVar.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i + ')').toString());
            }
            ((or0) efVar.c).h(i);
        } else {
            efVar.getClass();
            efVar.d = ta0Var != null ? ta0Var.h : null;
            if (efVar.a || sa0Var.m > 0) {
                efVar.a = true;
                int i2 = sa0Var.b;
                if (i2 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i2 + ')').toString());
                }
                efVar.i(ta0Var != null ? ta0Var.a : 0, i2);
            }
            if (this.i) {
                bn bnVar = this.a;
                if (bnVar.b != -1) {
                    ?? r4 = sa0Var.j;
                    if (!r4.isEmpty()) {
                        if (bnVar.b != (bnVar.d ? ((ta0) lg.m0(r4)).a + 1 : ((ta0) lg.i0(r4)).a - 1)) {
                            bnVar.b = -1;
                            z90 z90Var = bnVar.c;
                            if (z90Var != null) {
                                z90Var.e();
                            }
                            bnVar.c = null;
                        }
                    }
                }
            }
        }
        if (z) {
            float fJ = sa0Var.h.J(cb0.a);
            float f = sa0Var.e;
            if (f <= fJ) {
                return;
            }
            r51 r51VarM = en0.m();
            ex exVarF = r51VarM != null ? r51VarM.f() : null;
            r51 r51VarS = en0.s(r51VarM);
            try {
                float fFloatValue = ((Number) this.v.e.getValue()).floatValue();
                c7 c7Var = this.v;
                boolean z3 = c7Var.i;
                gl glVar = sa0Var.g;
                if (z3) {
                    this.v = new c7(c7Var.d, Float.valueOf(fFloatValue - f), new d7(((d7) c7Var.f).a), c7Var.g, c7Var.h, z3);
                    yi0.y(glVar, null, null, new xa0(this, null), 3);
                } else {
                    this.v = new c7(xe1.a, Float.valueOf(-f), null, 60);
                    yi0.y(glVar, null, null, new ya0(this, null), 3);
                }
            } finally {
                en0.A(r51VarM, r51VarS, exVarF);
            }
        }
    }

    public final sa0 g() {
        return (sa0) this.e.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final void h(float f, sa0 sa0Var) {
        z90 z90Var;
        z90 z90Var2;
        z90 z90Var3;
        z90 z90Var4;
        if (this.i) {
            bn bnVar = this.a;
            if (sa0Var.j.isEmpty()) {
                return;
            }
            boolean z = f < 0.0f;
            ?? r3 = sa0Var.j;
            int i = z ? ((ta0) lg.m0(r3)).a + 1 : ((ta0) lg.i0(r3)).a - 1;
            if (i < 0 || i >= sa0Var.m) {
                return;
            }
            if (i != bnVar.b) {
                if (bnVar.d != z && (z90Var4 = bnVar.c) != null) {
                    z90Var4.e();
                }
                bnVar.d = z;
                bnVar.b = i;
                za0 za0Var = (za0) this.p.e;
                r51 r51VarM = en0.m();
                ex exVarF = r51VarM != null ? r51VarM.f() : null;
                r51 r51VarS = en0.s(r51VarM);
                try {
                    long j = ((sa0) za0Var.e.getValue()).i;
                    en0.A(r51VarM, r51VarS, exVarF);
                    aa0 aa0Var = za0Var.o;
                    p7 p7Var = aa0Var.c;
                    if (p7Var != null) {
                        bu0 bu0Var = new bu0(p7Var, i, j, aa0Var.b);
                        ((du0) p7Var.c).b(bu0Var);
                        z90Var3 = bu0Var;
                    } else {
                        z90Var3 = d2.v;
                    }
                    bnVar.c = z90Var3;
                } catch (Throwable th) {
                    en0.A(r51VarM, r51VarS, exVarF);
                    throw th;
                }
            }
            if (!z) {
                if (sa0Var.k - ((ta0) lg.i0(r3)).k >= f || (z90Var = bnVar.c) == null) {
                    return;
                }
                z90Var.d();
                return;
            }
            ta0 ta0Var = (ta0) lg.m0(r3);
            if (((ta0Var.k + ta0Var.l) + sa0Var.p) - sa0Var.l >= (-f) || (z90Var2 = bnVar.c) == null) {
                return;
            }
            z90Var2.d();
        }
    }
}
