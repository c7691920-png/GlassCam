package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class cy0 extends ok0 implements zj, mq, y70 {
    public final ol0 q;
    public final boolean r;
    public final float s;
    public final d1 t;
    public final on u;
    public ef v;
    public float w;
    public boolean y;
    public long x = 0;
    public final vl0 z = new vl0();

    public cy0(ol0 ol0Var, boolean z, float f, d1 d1Var, on onVar) {
        this.q = ol0Var;
        this.r = z;
        this.s = f;
        this.t = d1Var;
        this.u = onVar;
    }

    public final void A0(lu0 lu0Var) {
        if (lu0Var instanceof ju0) {
            y0((ju0) lu0Var, this.x, this.w);
        } else if (lu0Var instanceof ku0) {
            B0(((ku0) lu0Var).a);
        } else if (lu0Var instanceof iu0) {
            B0(((iu0) lu0Var).a);
        }
    }

    public abstract void B0(ju0 ju0Var);

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        n80Var.a();
        ef efVar = this.v;
        if (efVar != null) {
            efVar.d(n80Var, this.w, this.t.w());
        }
        z0(n80Var);
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.ok0
    public final void q0() {
        yi0.y(m0(), null, null, new by0(this, null), 3);
    }

    @Override // defpackage.y70
    public final void y(long j) {
        this.y = true;
        rn rnVar = g60.U(this).u;
        this.x = wi0.i0(j);
        float f = this.s;
        this.w = Float.isNaN(f) ? wx0.a(rnVar, this.r, this.x) : rnVar.J(f);
        vl0 vl0Var = this.z;
        Object[] objArr = vl0Var.a;
        int i = vl0Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            A0((lu0) objArr[i2]);
        }
        j8.c0(vl0Var.a, 0, vl0Var.b);
        vl0Var.b = 0;
    }

    public abstract void y0(ju0 ju0Var, long j, float f);

    public abstract void z0(n80 n80Var);
}
