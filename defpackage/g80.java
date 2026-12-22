package defpackage;

import androidx.compose.ui.node.a;

/* JADX INFO: loaded from: classes.dex */
public final class g80 extends je0 {
    public final /* synthetic */ h80 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g80(h80 h80Var) {
        super(h80Var);
        this.u = h80Var;
    }

    @Override // defpackage.zi0
    public final int H(int i) {
        h80 h80Var = this.u;
        a aVar = h80Var.L;
        un0 un0Var = h80Var.p;
        g60.s(un0Var);
        je0 je0VarZ0 = un0Var.z0();
        g60.s(je0VarZ0);
        return aVar.a(this, je0VarZ0, i);
    }

    @Override // defpackage.zi0
    public final int K(int i) {
        h80 h80Var = this.u;
        a aVar = h80Var.L;
        un0 un0Var = h80Var.p;
        g60.s(un0Var);
        je0 je0VarZ0 = un0Var.z0();
        g60.s(je0VarZ0);
        return aVar.e(this, je0VarZ0, i);
    }

    @Override // defpackage.he0
    public final int U(z30 z30Var) {
        int iG = hm.g(this, z30Var);
        this.t.put(z30Var, Integer.valueOf(iG));
        return iG;
    }

    @Override // defpackage.zi0
    public final vs0 b(long j) {
        T(j);
        new rk(j);
        h80 h80Var = this.u;
        h80Var.getClass();
        a aVar = h80Var.L;
        un0 un0Var = h80Var.p;
        g60.s(un0Var);
        je0 je0VarZ0 = un0Var.z0();
        g60.s(je0VarZ0);
        je0.p0(this, aVar.W(this, je0VarZ0, j));
        return this;
    }

    @Override // defpackage.zi0
    public final int c(int i) {
        h80 h80Var = this.u;
        a aVar = h80Var.L;
        un0 un0Var = h80Var.p;
        g60.s(un0Var);
        je0 je0VarZ0 = un0Var.z0();
        g60.s(je0VarZ0);
        return aVar.d(this, je0VarZ0, i);
    }

    @Override // defpackage.zi0
    public final int y(int i) {
        h80 h80Var = this.u;
        a aVar = h80Var.L;
        un0 un0Var = h80Var.p;
        g60.s(un0Var);
        je0 je0VarZ0 = un0Var.z0();
        g60.s(je0VarZ0);
        return aVar.b(this, je0VarZ0, i);
    }
}
