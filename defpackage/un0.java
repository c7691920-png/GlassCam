package defpackage;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.DrawChildContainer;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.platform.ViewLayerContainer;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class un0 extends he0 implements zi0, a80, wq0 {
    public static final gx0 H;
    public static final x70 I;
    public static final w4 J;
    public static final w4 K;
    public float A;
    public zl0 B;
    public x70 C;
    public boolean F;
    public uq0 G;
    public final l80 o;
    public un0 p;
    public un0 q;
    public boolean r;
    public boolean s;
    public ex t;
    public rn u;
    public LayoutDirection v;
    public dj0 x;
    public LinkedHashMap y;
    public float w = 0.8f;
    public long z = 0;
    public final n D = new n(3, this);
    public final b E = new b(12, this);

    static {
        gx0 gx0Var = new gx0();
        gx0Var.e = 1.0f;
        gx0Var.f = 1.0f;
        gx0Var.g = 1.0f;
        long j = g30.a;
        gx0Var.k = j;
        gx0Var.l = j;
        gx0Var.p = 8.0f;
        gx0Var.q = rc1.a;
        gx0Var.r = yi0.f;
        gx0Var.t = 0;
        gx0Var.u = 9205357640488583168L;
        gx0Var.v = yi0.b();
        gx0Var.w = LayoutDirection.d;
        H = gx0Var;
        I = new x70();
        f60.n();
        J = new w4(25, false);
        K = new w4(26, false);
    }

    public un0(l80 l80Var) {
        this.o = l80Var;
        this.u = l80Var.u;
        this.v = l80Var.v;
    }

    public final long A0() {
        return this.u.C(this.o.w.e());
    }

    public abstract ok0 B0();

    public final ok0 C0(int i) {
        boolean zH = wn0.h(i);
        ok0 ok0VarB0 = B0();
        if (!zH && (ok0VarB0 = ok0VarB0.h) == null) {
            return null;
        }
        for (ok0 ok0VarD0 = D0(zH); ok0VarD0 != null && (ok0VarD0.g & i) != 0; ok0VarD0 = ok0VarD0.i) {
            if ((ok0VarD0.f & i) != 0) {
                return ok0VarD0;
            }
            if (ok0VarD0 == ok0VarB0) {
                return null;
            }
        }
        return null;
    }

    public final ok0 D0(boolean z) {
        ok0 ok0VarB0;
        xj xjVar = this.o.B;
        if (((un0) xjVar.d) == this) {
            return (ok0) xjVar.f;
        }
        if (z) {
            un0 un0Var = this.q;
            if (un0Var != null && (ok0VarB0 = un0Var.B0()) != null) {
                return ok0VarB0.i;
            }
        } else {
            un0 un0Var2 = this.q;
            if (un0Var2 != null) {
                return un0Var2.B0();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ok0] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void E0(ok0 ok0Var, w4 w4Var, long j, y30 y30Var, boolean z, boolean z2) {
        if (ok0Var == null) {
            G0(w4Var, j, y30Var, z, z2);
            return;
        }
        y30Var.b(ok0Var, -1.0f, z2, new sn0(this, ok0Var, w4Var, j, y30Var, z, z2));
        un0 un0Var = ok0Var.k;
        if (un0Var != null) {
            ok0 ok0VarD0 = un0Var.D0(wn0.h(16));
            if (ok0VarD0 != null && ok0VarD0.p) {
                ok0 ok0Var2 = ok0VarD0.d;
                if (!ok0Var2.p) {
                    g60.Z("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((ok0Var2.g & 16) != 0) {
                    while (ok0Var2 != null) {
                        if ((ok0Var2.f & 16) != 0) {
                            ?? N = ok0Var2;
                            ?? lm0Var = 0;
                            while (N != 0) {
                                if (N instanceof rt0) {
                                    if (((rt0) N).w()) {
                                        return;
                                    }
                                } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var3 = ((nn) N).r;
                                    int i = 0;
                                    N = N;
                                    lm0Var = lm0Var;
                                    while (ok0Var3 != null) {
                                        if ((ok0Var3.f & 16) != 0) {
                                            i++;
                                            lm0Var = lm0Var;
                                            if (i == 1) {
                                                N = ok0Var3;
                                            } else {
                                                if (lm0Var == 0) {
                                                    lm0Var = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var.b(N);
                                                    N = 0;
                                                }
                                                lm0Var.b(ok0Var3);
                                            }
                                        }
                                        ok0Var3 = ok0Var3.i;
                                        N = N;
                                        lm0Var = lm0Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                N = g60.n(lm0Var);
                            }
                        }
                        ok0Var2 = ok0Var2.i;
                    }
                }
            }
            y30Var.h = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fa, code lost:
    
        if (defpackage.vi1.l(r21.a(), defpackage.vi1.f(r15, r23)) > 0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F0(defpackage.w4 r18, long r19, defpackage.y30 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un0.F0(w4, long, y30, boolean, boolean):void");
    }

    public void G0(w4 w4Var, long j, y30 y30Var, boolean z, boolean z2) {
        un0 un0Var = this.p;
        if (un0Var != null) {
            un0Var.F0(w4Var, un0Var.y0(j, true), y30Var, z, z2);
        }
    }

    public final void H0() {
        uq0 uq0Var = this.G;
        if (uq0Var != null) {
            uq0Var.invalidate();
            return;
        }
        un0 un0Var = this.q;
        if (un0Var != null) {
            un0Var.H0();
        }
    }

    public final boolean I0() {
        if (this.G != null && this.w <= 0.0f) {
            return true;
        }
        un0 un0Var = this.q;
        if (un0Var != null) {
            return un0Var.I0();
        }
        return false;
    }

    public final long J0(a80 a80Var, long j) {
        un0 un0Var;
        boolean z = a80Var instanceof ke0;
        if (z) {
            ((ke0) a80Var).d.o.K0();
            return ((ke0) a80Var).a(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        ke0 ke0Var = z ? (ke0) a80Var : null;
        if (ke0Var == null || (un0Var = ke0Var.d.o) == null) {
            g60.t(a80Var, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            un0Var = (un0) a80Var;
        }
        un0Var.K0();
        un0 un0VarX0 = x0(un0Var);
        while (un0Var != un0VarX0) {
            j = un0Var.S0(j, true);
            un0Var = un0Var.q;
            g60.s(un0Var);
        }
        return q0(un0VarX0, j);
    }

    public final void K0() {
        s80 s80Var = this.o.C;
        LayoutNode$LayoutState layoutNode$LayoutState = s80Var.a.C.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.f;
        LayoutNode$LayoutState layoutNode$LayoutState3 = LayoutNode$LayoutState.g;
        if (layoutNode$LayoutState == layoutNode$LayoutState2 || layoutNode$LayoutState == layoutNode$LayoutState3) {
            if (s80Var.r.y) {
                s80Var.e(true);
            } else {
                s80Var.d(true);
            }
        }
        if (layoutNode$LayoutState == layoutNode$LayoutState3) {
            q80 q80Var = s80Var.s;
            if (q80Var == null || !q80Var.v) {
                s80Var.f(true);
            } else {
                s80Var.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v7, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void L0() {
        ok0 ok0VarB0;
        ok0 ok0VarD0 = D0(wn0.h(128));
        if (ok0VarD0 == null || (ok0VarD0.d.g & 128) == 0) {
            return;
        }
        r51 r51VarM = en0.m();
        ex exVarF = r51VarM != null ? r51VarM.f() : null;
        r51 r51VarS = en0.s(r51VarM);
        try {
            boolean zH = wn0.h(128);
            if (!zH) {
                ok0VarB0 = B0().h;
                if (ok0VarB0 == null) {
                }
            }
            ok0VarB0 = B0();
            for (ok0 ok0VarD1 = D0(zH); ok0VarD1 != null && (ok0VarD1.g & 128) != 0; ok0VarD1 = ok0VarD1.i) {
                if ((ok0VarD1.f & 128) != 0) {
                    ?? lm0Var = 0;
                    ?? N = ok0VarD1;
                    while (N != 0) {
                        if (N instanceof y70) {
                            ((y70) N).y(this.f);
                        } else if ((N.f & 128) != 0 && (N instanceof nn)) {
                            ok0 ok0Var = ((nn) N).r;
                            int i = 0;
                            N = N;
                            lm0Var = lm0Var;
                            while (ok0Var != null) {
                                if ((ok0Var.f & 128) != 0) {
                                    i++;
                                    lm0Var = lm0Var;
                                    if (i == 1) {
                                        N = ok0Var;
                                    } else {
                                        if (lm0Var == 0) {
                                            lm0Var = new lm0(new ok0[16]);
                                        }
                                        if (N != 0) {
                                            lm0Var.b(N);
                                            N = 0;
                                        }
                                        lm0Var.b(ok0Var);
                                    }
                                }
                                ok0Var = ok0Var.i;
                                N = N;
                                lm0Var = lm0Var;
                            }
                            if (i == 1) {
                            }
                        }
                        N = g60.n(lm0Var);
                    }
                }
                if (ok0VarD1 != ok0VarB0) {
                }
            }
        } finally {
            en0.A(r51VarM, r51VarS, exVarF);
        }
    }

    @Override // defpackage.wq0
    public final boolean M() {
        return (this.G == null || this.r || !this.o.D()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void M0() {
        boolean zH = wn0.h(128);
        ok0 ok0VarB0 = B0();
        if (!zH && (ok0VarB0 = ok0VarB0.h) == null) {
            return;
        }
        for (ok0 ok0VarD0 = D0(zH); ok0VarD0 != null && (ok0VarD0.g & 128) != 0; ok0VarD0 = ok0VarD0.i) {
            if ((ok0VarD0.f & 128) != 0) {
                ?? N = ok0VarD0;
                ?? lm0Var = 0;
                while (N != 0) {
                    if (N instanceof y70) {
                        ((y70) N).r(this);
                    } else if ((N.f & 128) != 0 && (N instanceof nn)) {
                        ok0 ok0Var = ((nn) N).r;
                        int i = 0;
                        N = N;
                        lm0Var = lm0Var;
                        while (ok0Var != null) {
                            if ((ok0Var.f & 128) != 0) {
                                i++;
                                lm0Var = lm0Var;
                                if (i == 1) {
                                    N = ok0Var;
                                } else {
                                    if (lm0Var == 0) {
                                        lm0Var = new lm0(new ok0[16]);
                                    }
                                    if (N != 0) {
                                        lm0Var.b(N);
                                        N = 0;
                                    }
                                    lm0Var.b(ok0Var);
                                }
                            }
                            ok0Var = ok0Var.i;
                            N = N;
                            lm0Var = lm0Var;
                        }
                        if (i == 1) {
                        }
                    }
                    N = g60.n(lm0Var);
                }
            }
            if (ok0VarD0 == ok0VarB0) {
                return;
            }
        }
    }

    public abstract void N0(rd rdVar, d30 d30Var);

    public final void O0(long j, float f, ex exVar) {
        T0(exVar, false);
        if (!s50.a(this.z, j)) {
            this.z = j;
            l80 l80Var = this.o;
            l80Var.C.r.a0();
            uq0 uq0Var = this.G;
            if (uq0Var != null) {
                uq0Var.f(j);
            } else {
                un0 un0Var = this.q;
                if (un0Var != null) {
                    un0Var.H0();
                }
            }
            he0.n0(this);
            AndroidComposeView androidComposeView = l80Var.l;
            if (androidComposeView != null) {
                androidComposeView.x(l80Var);
            }
        }
        this.A = f;
        if (this.k) {
            return;
        }
        W(new xs0(h0(), this));
    }

    public final void P0(zl0 zl0Var, boolean z, boolean z2) {
        uq0 uq0Var = this.G;
        if (uq0Var != null) {
            if (this.s) {
                if (z2) {
                    long jA0 = A0();
                    float fD = g41.d(jA0) / 2.0f;
                    float fB = g41.b(jA0) / 2.0f;
                    long j = this.f;
                    zl0Var.a(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z) {
                    long j2 = this.f;
                    zl0Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (zl0Var.b()) {
                    return;
                }
            }
            uq0Var.i(zl0Var, false);
        }
        long j3 = this.z;
        float f = (int) (j3 >> 32);
        zl0Var.a += f;
        zl0Var.c += f;
        float f2 = (int) (j3 & 4294967295L);
        zl0Var.b += f2;
        zl0Var.d += f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void Q0(dj0 dj0Var) {
        un0 un0Var;
        dj0 dj0Var2 = this.x;
        if (dj0Var != dj0Var2) {
            this.x = dj0Var;
            l80 l80Var = this.o;
            if (dj0Var2 == null || dj0Var.f() != dj0Var2.f() || dj0Var.g() != dj0Var2.g()) {
                int iF = dj0Var.f();
                int iG = dj0Var.g();
                uq0 uq0Var = this.G;
                if (uq0Var != null) {
                    uq0Var.h(wi0.l(iF, iG));
                } else if (l80Var.E() && (un0Var = this.q) != null) {
                    un0Var.H0();
                }
                S(wi0.l(iF, iG));
                if (this.t != null) {
                    U0(false);
                }
                boolean zH = wn0.h(4);
                ok0 ok0VarB0 = B0();
                if (zH || (ok0VarB0 = ok0VarB0.h) != null) {
                    for (ok0 ok0VarD0 = D0(zH); ok0VarD0 != null && (ok0VarD0.g & 4) != 0; ok0VarD0 = ok0VarD0.i) {
                        if ((ok0VarD0.f & 4) != 0) {
                            ?? N = ok0VarD0;
                            ?? lm0Var = 0;
                            while (N != 0) {
                                if (N instanceof mq) {
                                    ((mq) N).a0();
                                } else if ((N.f & 4) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var = ((nn) N).r;
                                    int i = 0;
                                    N = N;
                                    lm0Var = lm0Var;
                                    while (ok0Var != null) {
                                        if ((ok0Var.f & 4) != 0) {
                                            i++;
                                            lm0Var = lm0Var;
                                            if (i == 1) {
                                                N = ok0Var;
                                            } else {
                                                if (lm0Var == 0) {
                                                    lm0Var = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var.b(N);
                                                    N = 0;
                                                }
                                                lm0Var.b(ok0Var);
                                            }
                                        }
                                        ok0Var = ok0Var.i;
                                        N = N;
                                        lm0Var = lm0Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                N = g60.n(lm0Var);
                            }
                        }
                        if (ok0VarD0 == ok0VarB0) {
                            break;
                        }
                    }
                }
                AndroidComposeView androidComposeView = l80Var.l;
                if (androidComposeView != null) {
                    androidComposeView.x(l80Var);
                }
            }
            LinkedHashMap linkedHashMap = this.y;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && dj0Var.a().isEmpty()) || g60.p(dj0Var.a(), this.y)) {
                return;
            }
            l80Var.C.r.v.f();
            LinkedHashMap linkedHashMap2 = this.y;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.y = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(dj0Var.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void R0(ok0 ok0Var, w4 w4Var, long j, y30 y30Var, boolean z, boolean z2, float f) {
        boolean z3;
        if (ok0Var == null) {
            G0(w4Var, j, y30Var, z, z2);
            return;
        }
        switch (w4Var.d) {
            case 25:
                ?? lm0Var = 0;
                ?? N = ok0Var;
                while (true) {
                    int i = 0;
                    if (N == 0) {
                        z3 = false;
                    } else {
                        if (N instanceof rt0) {
                            ((rt0) N).b0();
                        } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                            ok0 ok0Var2 = ((nn) N).r;
                            N = N;
                            lm0Var = lm0Var;
                            while (ok0Var2 != null) {
                                if ((ok0Var2.f & 16) != 0) {
                                    i++;
                                    lm0Var = lm0Var;
                                    if (i == 1) {
                                        N = ok0Var2;
                                    } else {
                                        if (lm0Var == 0) {
                                            lm0Var = new lm0(new ok0[16]);
                                        }
                                        if (N != 0) {
                                            lm0Var.b(N);
                                            N = 0;
                                        }
                                        lm0Var.b(ok0Var2);
                                    }
                                }
                                ok0Var2 = ok0Var2.i;
                                N = N;
                                lm0Var = lm0Var;
                            }
                            if (i == 1) {
                            }
                        }
                        N = g60.n(lm0Var);
                    }
                    break;
                }
                break;
            default:
                z3 = false;
                break;
        }
        if (!z3) {
            R0(vn0.g(ok0Var, w4Var.j()), w4Var, j, y30Var, z, z2, f);
            return;
        }
        tn0 tn0Var = new tn0(this, ok0Var, w4Var, j, y30Var, z, z2, f, 1);
        if (y30Var.f == mg.Z(y30Var)) {
            y30Var.b(ok0Var, f, z2, tn0Var);
            if (y30Var.f + 1 == mg.Z(y30Var)) {
                y30Var.c();
                return;
            }
            return;
        }
        long jA = y30Var.a();
        int i2 = y30Var.f;
        y30Var.f = mg.Z(y30Var);
        y30Var.b(ok0Var, f, z2, tn0Var);
        if (y30Var.f + 1 < mg.Z(y30Var) && vi1.l(jA, y30Var.a()) > 0) {
            int i3 = y30Var.f + 1;
            int i4 = i2 + 1;
            Object[] objArr = y30Var.d;
            j8.Y(objArr, objArr, i4, i3, y30Var.g);
            long[] jArr = y30Var.e;
            System.arraycopy(jArr, i3, jArr, i4, y30Var.g - i3);
            y30Var.f = ((y30Var.g + i2) - y30Var.f) - 1;
        }
        y30Var.c();
        y30Var.f = i2;
    }

    public final long S0(long j, boolean z) {
        uq0 uq0Var = this.G;
        if (uq0Var != null) {
            j = uq0Var.e(j, false);
        }
        if (!z && this.i) {
            return j;
        }
        long j2 = this.z;
        return wk0.a(io0.d(j) + ((int) (j2 >> 32)), io0.e(j) + ((int) (j2 & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    public final void T0(ex exVar, boolean z) {
        AndroidComposeView androidComposeView;
        Reference referencePoll;
        lm0 lm0Var;
        Object obj;
        DrawChildContainer viewLayerContainer;
        l80 l80Var = this.o;
        boolean z2 = (!z && this.t == exVar && g60.p(this.u, l80Var.u) && this.v == l80Var.v) ? false : true;
        this.u = l80Var.u;
        this.v = l80Var.v;
        boolean zD = l80Var.D();
        b bVar = this.E;
        if (!zD || exVar == null) {
            this.t = null;
            uq0 uq0Var = this.G;
            if (uq0Var != null) {
                uq0Var.d();
                l80Var.F = true;
                bVar.a();
                if (B0().p && (androidComposeView = l80Var.l) != null) {
                    androidComposeView.x(l80Var);
                }
            }
            this.G = null;
            this.F = false;
            return;
        }
        this.t = exVar;
        if (this.G != null) {
            if (z2) {
                U0(true);
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView2 = (AndroidComposeView) o80.a(l80Var);
        n nVar = this.D;
        do {
            q7 q7Var = androidComposeView2.r0;
            referencePoll = ((ReferenceQueue) q7Var.f).poll();
            lm0Var = (lm0) q7Var.e;
            if (referencePoll != null) {
                lm0Var.m(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!lm0Var.l()) {
                obj = null;
                break;
            }
            obj = ((Reference) lm0Var.n(lm0Var.f - 1)).get();
        } while (obj == null);
        uq0 viewLayer = (uq0) obj;
        if (viewLayer != null) {
            viewLayer.c(nVar, bVar);
        } else if (androidComposeView2.isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            viewLayer = new f30(androidComposeView2.getGraphicsContext().a(), androidComposeView2.getGraphicsContext(), androidComposeView2, nVar, bVar);
        } else if (androidComposeView2.isHardwareAccelerated() && androidComposeView2.T) {
            try {
                viewLayer = new ow0(androidComposeView2, nVar, bVar);
            } catch (Throwable unused) {
                androidComposeView2.T = false;
                if (androidComposeView2.H == null) {
                    if (!ViewLayer.v) {
                        eo0.p(new View(androidComposeView2.getContext()));
                    }
                    if (ViewLayer.w) {
                        viewLayerContainer = new DrawChildContainer(androidComposeView2.getContext());
                    } else {
                        viewLayerContainer = new ViewLayerContainer(androidComposeView2.getContext());
                    }
                    androidComposeView2.H = viewLayerContainer;
                    androidComposeView2.addView(viewLayerContainer, -1);
                }
                DrawChildContainer drawChildContainer = androidComposeView2.H;
                g60.s(drawChildContainer);
                viewLayer = new ViewLayer(androidComposeView2, drawChildContainer, nVar, bVar);
            }
        } else {
            if (androidComposeView2.H == null) {
                if (!ViewLayer.v) {
                    eo0.p(new View(androidComposeView2.getContext()));
                }
                if (ViewLayer.w) {
                    viewLayerContainer = new DrawChildContainer(androidComposeView2.getContext());
                } else {
                    viewLayerContainer = new ViewLayerContainer(androidComposeView2.getContext());
                }
                androidComposeView2.H = viewLayerContainer;
                androidComposeView2.addView(viewLayerContainer, -1);
            }
            DrawChildContainer drawChildContainer2 = androidComposeView2.H;
            g60.s(drawChildContainer2);
            viewLayer = new ViewLayer(androidComposeView2, drawChildContainer2, nVar, bVar);
        }
        viewLayer.h(this.f);
        viewLayer.f(this.z);
        this.G = viewLayer;
        U0(true);
        l80Var.F = true;
        bVar.a();
    }

    public final void U0(boolean z) {
        AndroidComposeView androidComposeView;
        uq0 uq0Var = this.G;
        if (uq0Var == null) {
            if (this.t == null) {
                return;
            }
            g60.Z("null layer with a non-null layerBlock");
            throw null;
        }
        ex exVar = this.t;
        if (exVar == null) {
            g60.a0("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        gx0 gx0Var = H;
        gx0Var.c(1.0f);
        gx0Var.d(1.0f);
        gx0Var.a(1.0f);
        if (gx0Var.h != 0.0f) {
            gx0Var.d |= 8;
            gx0Var.h = 0.0f;
        }
        if (gx0Var.i != 0.0f) {
            gx0Var.d |= 16;
            gx0Var.i = 0.0f;
        }
        if (gx0Var.j != 0.0f) {
            gx0Var.d |= 32;
            gx0Var.j = 0.0f;
        }
        long j = g30.a;
        if (!sg.c(gx0Var.k, j)) {
            gx0Var.d |= 64;
            gx0Var.k = j;
        }
        if (!sg.c(gx0Var.l, j)) {
            gx0Var.d |= 128;
            gx0Var.l = j;
        }
        if (gx0Var.m != 0.0f) {
            gx0Var.d |= 256;
            gx0Var.m = 0.0f;
        }
        if (gx0Var.n != 0.0f) {
            gx0Var.d |= 512;
            gx0Var.n = 0.0f;
        }
        if (gx0Var.o != 0.0f) {
            gx0Var.d |= 1024;
            gx0Var.o = 0.0f;
        }
        if (gx0Var.p != 8.0f) {
            gx0Var.d |= 2048;
            gx0Var.p = 8.0f;
        }
        gx0Var.e(rc1.a);
        it0 it0Var = yi0.f;
        if (!g60.p(gx0Var.r, it0Var)) {
            gx0Var.d |= 8192;
            gx0Var.r = it0Var;
        }
        if (gx0Var.s) {
            gx0Var.d |= 16384;
            gx0Var.s = false;
        }
        gx0Var.b(null);
        if (!yi0.l(gx0Var.t, 0)) {
            gx0Var.d |= 32768;
            gx0Var.t = 0;
        }
        gx0Var.u = 9205357640488583168L;
        gx0Var.y = null;
        gx0Var.d = 0;
        l80 l80Var = this.o;
        gx0Var.v = l80Var.u;
        gx0Var.w = l80Var.v;
        gx0Var.u = wi0.i0(this.f);
        o80.a(l80Var).getSnapshotObserver().a(this, ra0.j, new b(13, exVar));
        x70 x70Var = this.C;
        if (x70Var == null) {
            x70Var = new x70();
            this.C = x70Var;
        }
        x70Var.a = gx0Var.e;
        x70Var.b = gx0Var.f;
        x70Var.c = gx0Var.h;
        x70Var.d = gx0Var.i;
        x70Var.e = gx0Var.m;
        x70Var.f = gx0Var.n;
        x70Var.g = gx0Var.o;
        x70Var.h = gx0Var.p;
        x70Var.i = gx0Var.q;
        uq0Var.b(gx0Var);
        this.s = gx0Var.s;
        this.w = gx0Var.g;
        if (!z || (androidComposeView = l80Var.l) == null) {
            return;
        }
        androidComposeView.x(l80Var);
    }

    @Override // defpackage.he0
    public final he0 a0() {
        return this.p;
    }

    @Override // defpackage.he0
    public final a80 b0() {
        return this;
    }

    @Override // defpackage.he0
    public final boolean f0() {
        return this.x != null;
    }

    @Override // defpackage.he0
    public final l80 g0() {
        return this.o;
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.o.u.getDensity();
    }

    @Override // defpackage.e60
    public final LayoutDirection getLayoutDirection() {
        return this.o.v;
    }

    @Override // defpackage.he0
    public final dj0 h0() {
        dj0 dj0Var = this.x;
        if (dj0Var != null) {
            return dj0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // defpackage.a80
    public final long i(long j) {
        long jW = w(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) o80.a(this.o);
        androidComposeView.B();
        return f60.w(jW, androidComposeView.O);
    }

    @Override // defpackage.a80
    public final boolean j() {
        return B0().p;
    }

    @Override // defpackage.he0
    public final he0 k0() {
        return this.q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ok0] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // defpackage.vs0, defpackage.zi0
    public final Object m() {
        l80 l80Var = this.o;
        if (!l80Var.B.f(64)) {
            return null;
        }
        B0();
        Object objZ = null;
        for (ok0 ok0Var = (o91) l80Var.B.e; ok0Var != null; ok0Var = ok0Var.h) {
            if ((ok0Var.f & 64) != 0) {
                ?? N = ok0Var;
                ?? lm0Var = 0;
                while (N != 0) {
                    if (N instanceof rr0) {
                        objZ = ((rr0) N).Z(objZ);
                    } else if ((N.f & 64) != 0 && (N instanceof nn)) {
                        ok0 ok0Var2 = ((nn) N).r;
                        int i = 0;
                        N = N;
                        lm0Var = lm0Var;
                        while (ok0Var2 != null) {
                            if ((ok0Var2.f & 64) != 0) {
                                i++;
                                lm0Var = lm0Var;
                                if (i == 1) {
                                    N = ok0Var2;
                                } else {
                                    if (lm0Var == 0) {
                                        lm0Var = new lm0(new ok0[16]);
                                    }
                                    if (N != 0) {
                                        lm0Var.b(N);
                                        N = 0;
                                    }
                                    lm0Var.b(ok0Var2);
                                }
                            }
                            ok0Var2 = ok0Var2.i;
                            N = N;
                            lm0Var = lm0Var;
                        }
                        if (i == 1) {
                        }
                    }
                    N = g60.n(lm0Var);
                }
            }
        }
        return objZ;
    }

    @Override // defpackage.he0
    public final long m0() {
        return this.z;
    }

    @Override // defpackage.a80
    public final a80 n() {
        if (B0().p) {
            K0();
            return ((un0) this.o.B.d).q;
        }
        g60.Z("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // defpackage.he0
    public final void o0() {
        R(this.z, this.A, this.t);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.o.u.p();
    }

    public final void p0(un0 un0Var, zl0 zl0Var, boolean z) {
        if (un0Var == this) {
            return;
        }
        un0 un0Var2 = this.q;
        if (un0Var2 != null) {
            un0Var2.p0(un0Var, zl0Var, z);
        }
        long j = this.z;
        float f = (int) (j >> 32);
        zl0Var.a -= f;
        zl0Var.c -= f;
        float f2 = (int) (j & 4294967295L);
        zl0Var.b -= f2;
        zl0Var.d -= f2;
        uq0 uq0Var = this.G;
        if (uq0Var != null) {
            uq0Var.i(zl0Var, true);
            if (this.s && z) {
                long j2 = this.f;
                zl0Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    @Override // defpackage.a80
    public final vv0 q(a80 a80Var, boolean z) {
        un0 un0Var;
        if (!B0().p) {
            g60.Z("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!a80Var.j()) {
            g60.Z("LayoutCoordinates " + a80Var + " is not attached!");
            throw null;
        }
        ke0 ke0Var = a80Var instanceof ke0 ? (ke0) a80Var : null;
        if (ke0Var == null || (un0Var = ke0Var.d.o) == null) {
            un0Var = (un0) a80Var;
        }
        un0Var.K0();
        un0 un0VarX0 = x0(un0Var);
        zl0 zl0Var = this.B;
        if (zl0Var == null) {
            zl0Var = new zl0();
            zl0Var.a = 0.0f;
            zl0Var.b = 0.0f;
            zl0Var.c = 0.0f;
            zl0Var.d = 0.0f;
            this.B = zl0Var;
        }
        zl0Var.a = 0.0f;
        zl0Var.b = 0.0f;
        zl0Var.c = (int) (a80Var.s() >> 32);
        zl0Var.d = (int) (a80Var.s() & 4294967295L);
        while (un0Var != un0VarX0) {
            un0Var.P0(zl0Var, z, false);
            if (zl0Var.b()) {
                return vv0.e;
            }
            un0Var = un0Var.q;
            g60.s(un0Var);
        }
        p0(un0VarX0, zl0Var, z);
        return new vv0(zl0Var.a, zl0Var.b, zl0Var.c, zl0Var.d);
    }

    public final long q0(un0 un0Var, long j) {
        if (un0Var == this) {
            return j;
        }
        un0 un0Var2 = this.q;
        return (un0Var2 == null || g60.p(un0Var, un0Var2)) ? y0(j, true) : y0(un0Var2.q0(un0Var, j), true);
    }

    public final long r0(long j) {
        return go0.a(Math.max(0.0f, (g41.d(j) - N()) / 2.0f), Math.max(0.0f, (g41.b(j) - ((int) (this.f & 4294967295L))) / 2.0f));
    }

    @Override // defpackage.a80
    public final long s() {
        return this.f;
    }

    public final float s0(long j, long j2) {
        if (N() >= g41.d(j2) && ((int) (this.f & 4294967295L)) >= g41.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jR0 = r0(j2);
        float fD = g41.d(jR0);
        float fB = g41.b(jR0);
        float fD2 = io0.d(j);
        float fMax = Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - N());
        float fE = io0.e(j);
        long jA = wk0.a(fMax, Math.max(0.0f, fE < 0.0f ? -fE : fE - ((int) (this.f & 4294967295L))));
        if ((fD <= 0.0f && fB <= 0.0f) || io0.d(jA) > fD || io0.e(jA) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jA & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void t0(rd rdVar, d30 d30Var) {
        uq0 uq0Var = this.G;
        if (uq0Var != null) {
            uq0Var.a(rdVar, d30Var);
            return;
        }
        long j = this.z;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        rdVar.o(f, f2);
        v0(rdVar, d30Var);
        rdVar.o(-f, -f2);
    }

    public final void u0(rd rdVar, a5 a5Var) {
        long j = this.f;
        rdVar.getClass();
        rdVar.j(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, a5Var);
    }

    public final void v0(rd rdVar, d30 d30Var) {
        ok0 ok0VarC0 = C0(4);
        if (ok0VarC0 == null) {
            N0(rdVar, d30Var);
            return;
        }
        l80 l80Var = this.o;
        l80Var.getClass();
        n80 sharedDrawScope = o80.a(l80Var).getSharedDrawScope();
        long jI0 = wi0.i0(this.f);
        sharedDrawScope.getClass();
        lm0 lm0Var = null;
        while (ok0VarC0 != null) {
            if (ok0VarC0 instanceof mq) {
                sharedDrawScope.b(rdVar, jI0, this, (mq) ok0VarC0, d30Var);
            } else if ((ok0VarC0.f & 4) != 0 && (ok0VarC0 instanceof nn)) {
                int i = 0;
                for (ok0 ok0Var = ((nn) ok0VarC0).r; ok0Var != null; ok0Var = ok0Var.i) {
                    if ((ok0Var.f & 4) != 0) {
                        i++;
                        if (i == 1) {
                            ok0VarC0 = ok0Var;
                        } else {
                            if (lm0Var == null) {
                                lm0Var = new lm0(new ok0[16]);
                            }
                            if (ok0VarC0 != null) {
                                lm0Var.b(ok0VarC0);
                                ok0VarC0 = null;
                            }
                            lm0Var.b(ok0Var);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            ok0VarC0 = g60.n(lm0Var);
        }
    }

    @Override // defpackage.a80
    public final long w(long j) {
        if (!B0().p) {
            g60.Z("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        K0();
        for (un0 un0Var = this; un0Var != null; un0Var = un0Var.q) {
            j = un0Var.S0(j, true);
        }
        return j;
    }

    public abstract void w0();

    public final un0 x0(un0 un0Var) {
        l80 l80VarS = un0Var.o;
        l80 l80Var = this.o;
        if (l80VarS == l80Var) {
            ok0 ok0VarB0 = un0Var.B0();
            ok0 ok0Var = B0().d;
            if (!ok0Var.p) {
                g60.Z("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (ok0 ok0Var2 = ok0Var.h; ok0Var2 != null; ok0Var2 = ok0Var2.h) {
                if ((ok0Var2.f & 2) != 0 && ok0Var2 == ok0VarB0) {
                    return un0Var;
                }
            }
            return this;
        }
        while (l80VarS.n > l80Var.n) {
            l80VarS = l80VarS.s();
            g60.s(l80VarS);
        }
        l80 l80VarS2 = l80Var;
        while (l80VarS2.n > l80VarS.n) {
            l80VarS2 = l80VarS2.s();
            g60.s(l80VarS2);
        }
        while (l80VarS != l80VarS2) {
            l80VarS = l80VarS.s();
            l80VarS2 = l80VarS2.s();
            if (l80VarS == null || l80VarS2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (l80VarS2 == l80Var) {
            return this;
        }
        return l80VarS == un0Var.o ? un0Var : (e50) l80VarS.B.c;
    }

    public final long y0(long j, boolean z) {
        if (z || !this.i) {
            long j2 = this.z;
            j = wk0.a(io0.d(j) - ((int) (j2 >> 32)), io0.e(j) - ((int) (j2 & 4294967295L)));
        }
        uq0 uq0Var = this.G;
        return uq0Var != null ? uq0Var.e(j, true) : j;
    }

    public abstract je0 z0();
}
