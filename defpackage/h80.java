package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class h80 extends un0 {
    public static final a5 N;
    public a L;
    public g80 M;

    static {
        a5 a5VarF = g60.f();
        a5VarF.e(sg.e);
        a5VarF.a.setStrokeWidth(1.0f);
        a5VarF.j(1);
        N = a5VarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h80(l80 l80Var, a aVar) {
        super(l80Var);
        this.L = aVar;
        this.M = l80Var.f != null ? new g80(this) : null;
        if ((((ok0) aVar).d.f & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // defpackage.un0
    public final ok0 B0() {
        return ((ok0) this.L).d;
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        a aVar = this.L;
        un0 un0Var = this.p;
        g60.s(un0Var);
        return aVar.a(this, un0Var, i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        a aVar = this.L;
        un0 un0Var = this.p;
        g60.s(un0Var);
        return aVar.e(this, un0Var, i);
    }

    @Override // defpackage.un0
    public final void N0(rd rdVar, d30 d30Var) {
        un0 un0Var = this.p;
        g60.s(un0Var);
        un0Var.t0(rdVar, d30Var);
        if (o80.a(this.o).getShowLayoutBounds()) {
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
        h0().b();
        g60.s(this.p);
    }

    @Override // defpackage.he0
    public final int U(z30 z30Var) {
        g80 g80Var = this.M;
        if (g80Var == null) {
            return hm.g(this, z30Var);
        }
        Integer num = (Integer) g80Var.t.get(z30Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(a aVar) {
        if (!aVar.equals(this.L) && (((ok0) aVar).d.f & 512) != 0) {
            throw new ClassCastException();
        }
        this.L = aVar;
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        T(j);
        a aVar = this.L;
        un0 un0Var = this.p;
        g60.s(un0Var);
        Q0(aVar.W(this, un0Var, j));
        L0();
        return this;
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        a aVar = this.L;
        un0 un0Var = this.p;
        g60.s(un0Var);
        return aVar.d(this, un0Var, i);
    }

    @Override // defpackage.un0
    public final void w0() {
        if (this.M == null) {
            this.M = new g80(this);
        }
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        a aVar = this.L;
        un0 un0Var = this.p;
        g60.s(un0Var);
        return aVar.b(this, un0Var, i);
    }

    @Override // defpackage.un0
    public final je0 z0() {
        return this.M;
    }
}
