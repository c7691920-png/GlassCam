package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class je0 extends he0 implements zi0 {
    public final un0 o;
    public LinkedHashMap q;
    public dj0 s;
    public long p = 0;
    public final ke0 r = new ke0(this);
    public final LinkedHashMap t = new LinkedHashMap();

    public je0(un0 un0Var) {
        this.o = un0Var;
    }

    public static final void p0(je0 je0Var, dj0 dj0Var) {
        ie1 ie1Var;
        LinkedHashMap linkedHashMap;
        if (dj0Var != null) {
            je0Var.S(wi0.l(dj0Var.f(), dj0Var.g()));
            ie1Var = ie1.a;
        } else {
            ie1Var = null;
        }
        if (ie1Var == null) {
            je0Var.S(0L);
        }
        if (!g60.p(je0Var.s, dj0Var) && dj0Var != null && ((((linkedHashMap = je0Var.q) != null && !linkedHashMap.isEmpty()) || !dj0Var.a().isEmpty()) && !g60.p(dj0Var.a(), je0Var.q))) {
            q80 q80Var = je0Var.o.o.C.s;
            g60.s(q80Var);
            q80Var.s.f();
            LinkedHashMap linkedHashMap2 = je0Var.q;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                je0Var.q = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(dj0Var.a());
        }
        je0Var.s = dj0Var;
    }

    @Override // defpackage.vs0
    public final void R(long j, float f, ex exVar) {
        r0(j);
        if (this.j) {
            return;
        }
        q0();
    }

    @Override // defpackage.he0
    public final he0 a0() {
        un0 un0Var = this.o.p;
        if (un0Var != null) {
            return un0Var.z0();
        }
        return null;
    }

    @Override // defpackage.he0
    public final a80 b0() {
        return this.r;
    }

    @Override // defpackage.he0
    public final boolean f0() {
        return this.s != null;
    }

    @Override // defpackage.he0
    public final l80 g0() {
        return this.o.o;
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return this.o.getDensity();
    }

    @Override // defpackage.e60
    public final LayoutDirection getLayoutDirection() {
        return this.o.o.v;
    }

    @Override // defpackage.he0
    public final dj0 h0() {
        dj0 dj0Var = this.s;
        if (dj0Var != null) {
            return dj0Var;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.he0
    public final he0 k0() {
        un0 un0Var = this.o.q;
        if (un0Var != null) {
            return un0Var.z0();
        }
        return null;
    }

    @Override // defpackage.vs0, defpackage.zi0
    public final Object m() {
        return this.o.m();
    }

    @Override // defpackage.he0
    public final long m0() {
        return this.p;
    }

    @Override // defpackage.he0
    public final void o0() {
        R(this.p, 0.0f, null);
    }

    @Override // defpackage.rn
    public final float p() {
        return this.o.p();
    }

    public void q0() {
        h0().b();
    }

    public final void r0(long j) {
        if (!s50.a(this.p, j)) {
            this.p = j;
            un0 un0Var = this.o;
            q80 q80Var = un0Var.o.C.s;
            if (q80Var != null) {
                q80Var.Z();
            }
            he0.n0(un0Var);
        }
        if (this.k) {
            return;
        }
        W(new xs0(h0(), this));
    }

    public final long s0(je0 je0Var, boolean z) {
        long jC = 0;
        je0 je0VarZ0 = this;
        while (!je0VarZ0.equals(je0Var)) {
            if (!je0VarZ0.i || !z) {
                jC = s50.c(jC, je0VarZ0.p);
            }
            un0 un0Var = je0VarZ0.o.q;
            g60.s(un0Var);
            je0VarZ0 = un0Var.z0();
            g60.s(je0VarZ0);
        }
        return jC;
    }

    @Override // defpackage.he0, defpackage.e60
    public final boolean z() {
        return true;
    }
}
