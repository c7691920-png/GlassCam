package defpackage;

import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.LayoutNode$UsageByParent;

/* JADX INFO: loaded from: classes.dex */
public final class e50 extends un0 {
    public static final a5 N;
    public final o91 L;
    public d50 M;

    static {
        a5 a5VarF = g60.f();
        a5VarF.e(sg.d);
        a5VarF.a.setStrokeWidth(1.0f);
        a5VarF.j(1);
        N = a5VarF;
    }

    public e50(l80 l80Var) {
        super(l80Var);
        o91 o91Var = new o91();
        o91Var.g = 0;
        this.L = o91Var;
        o91Var.k = this;
        this.M = l80Var.f != null ? new d50(this) : null;
    }

    @Override // defpackage.un0
    public final ok0 B0() {
        return this.L;
    }

    @Override // defpackage.un0
    public final void G0(w4 w4Var, long j, y30 y30Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        uq0 uq0Var;
        y30 y30Var2 = y30Var;
        boolean z5 = false;
        boolean z6 = true;
        l80 l80Var = this.o;
        switch (w4Var.d) {
            case 25:
                z3 = true;
                break;
            default:
                x11 x11VarO = l80Var.o();
                z3 = !(x11VarO != null && x11VarO.f);
                break;
        }
        if (z3) {
            if (wk0.C(j) && ((uq0Var = this.G) == null || !this.s || uq0Var.j(j))) {
                z4 = z2;
            } else {
                if (z) {
                    float fS0 = s0(j, A0());
                    if (!Float.isInfinite(fS0) && !Float.isNaN(fS0)) {
                        z4 = false;
                    }
                }
                z4 = z2;
            }
            z5 = true;
        } else {
            z4 = z2;
        }
        if (z5) {
            int i = y30Var2.f;
            lm0 lm0VarU = l80Var.u();
            int i2 = lm0VarU.f;
            if (i2 > 0) {
                Object[] objArr = lm0VarU.d;
                int i3 = i2 - 1;
                while (true) {
                    l80 l80Var2 = (l80) objArr[i3];
                    if (l80Var2.E()) {
                        switch (w4Var.d) {
                            case 25:
                                l80Var2.w(j, y30Var, z, z4);
                                break;
                            default:
                                xj xjVar = l80Var2.B;
                                ((un0) xjVar.d).F0(un0.K, ((un0) xjVar.d).y0(j, z6), y30Var, true, z4);
                                break;
                        }
                        long jA = y30Var.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (jA & 4294967295L)) != 0) {
                            if (y30Var2.h) {
                                y30Var2.f = y30Var2.g - z6;
                            }
                        }
                    } else {
                        objArr = objArr;
                        i = i;
                        z6 = z6;
                        y30Var2 = y30Var2;
                    }
                    i3--;
                    if (i3 >= 0) {
                        objArr = objArr;
                        i = i;
                        z6 = z6;
                        y30Var2 = y30Var2;
                    }
                }
            } else {
                i = i;
                y30Var2 = y30Var2;
            }
            y30Var2.f = i;
        }
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        q7 q7VarR = this.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.g((un0) l80Var.B.d, l80Var.m(), i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        q7 q7VarR = this.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.d((un0) l80Var.B.d, l80Var.m(), i);
    }

    @Override // defpackage.un0
    public final void N0(rd rdVar, d30 d30Var) {
        l80 l80Var = this.o;
        vq0 vq0VarA = o80.a(l80Var);
        lm0 lm0VarU = l80Var.u();
        int i = lm0VarU.f;
        if (i > 0) {
            Object[] objArr = lm0VarU.d;
            int i2 = 0;
            do {
                l80 l80Var2 = (l80) objArr[i2];
                if (l80Var2.E()) {
                    l80Var2.j(rdVar, d30Var);
                }
                i2++;
            } while (i2 < i);
        }
        if (vq0VarA.getShowLayoutBounds()) {
            u0(rdVar, N);
        }
    }

    @Override // defpackage.vs0
    public final void R(long j, float f, ex exVar) {
        O0(j, f, exVar);
        if (this.j) {
            return;
        }
        M0();
        this.o.C.r.f0();
    }

    @Override // defpackage.he0
    public final int U(z30 z30Var) {
        d50 d50Var = this.M;
        if (d50Var != null) {
            return d50Var.U(z30Var);
        }
        r80 r80Var = this.o.C.r;
        s80 s80Var = r80Var.H;
        LayoutNode$LayoutState layoutNode$LayoutState = s80Var.c;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.d;
        m80 m80Var = r80Var.v;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            m80Var.d = true;
            if (m80Var.b) {
                s80Var.e = true;
                s80Var.f = true;
            }
        } else {
            m80Var.e = true;
        }
        r80Var.B().k = true;
        r80Var.e();
        r80Var.B().k = false;
        Integer num = (Integer) m80Var.g.get(z30Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        T(j);
        l80 l80Var = this.o;
        lm0 lm0VarV = l80Var.v();
        int i = lm0VarV.f;
        if (i > 0) {
            Object[] objArr = lm0VarV.d;
            int i2 = 0;
            do {
                ((l80) objArr[i2]).C.r.n = LayoutNode$UsageByParent.f;
                i2++;
            } while (i2 < i);
        }
        Q0(l80Var.s.b(this, l80Var.m(), j));
        L0();
        return this;
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        q7 q7VarR = this.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.c((un0) l80Var.B.d, l80Var.m(), i);
    }

    @Override // defpackage.un0
    public final void w0() {
        if (this.M == null) {
            this.M = new d50(this);
        }
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        q7 q7VarR = this.o.r();
        cj0 cj0VarK = q7VarR.k();
        l80 l80Var = (l80) q7VarR.e;
        return cj0VarK.h((un0) l80Var.B.d, l80Var.m(), i);
    }

    @Override // defpackage.un0
    public final je0 z0() {
        return this.M;
    }
}
