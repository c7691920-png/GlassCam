package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class on extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ pn f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on(pn pnVar, int i) {
        super(0);
        this.e = i;
        this.f = pnVar;
    }

    @Override // defpackage.cx
    public final Object a() {
        nx0 nx0Var;
        pn pnVar = this.f;
        switch (this.e) {
            case 0:
                xx0 xx0Var = (xx0) od1.B(pnVar, zx0.b);
                return (xx0Var == null || (nx0Var = xx0Var.b) == null) ? od1.i : nx0Var;
            default:
                if (((xx0) od1.B(pnVar, zx0.b)) == null) {
                    cy0 cy0Var = pnVar.w;
                    if (cy0Var != null) {
                        pnVar.z0(cy0Var);
                    }
                } else if (pnVar.w == null) {
                    d1 d1Var = new d1(6, pnVar);
                    on onVar = new on(pnVar, 0);
                    nd1 nd1Var = ay0.a;
                    boolean z = gy0.a;
                    ol0 ol0Var = pnVar.s;
                    boolean z2 = pnVar.t;
                    float f = pnVar.u;
                    cy0 nhVar = z ? new nh(ol0Var, z2, f, d1Var, onVar) : new m5(ol0Var, z2, f, d1Var, onVar);
                    pnVar.y0(nhVar);
                    pnVar.w = nhVar;
                }
                return ie1.a;
        }
    }
}
