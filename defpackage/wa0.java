package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wa0 extends z81 implements gx {
    public final /* synthetic */ za0 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa0(za0 za0Var, int i, int i2, hl hlVar) {
        super(2, hlVar);
        this.h = za0Var;
        this.i = i;
        this.j = i2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        wa0 wa0Var = (wa0) h((hl) obj2, (m01) obj);
        ie1 ie1Var = ie1.a;
        wa0Var.k(ie1Var);
        return ie1Var;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new wa0(this.h, this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        k2.B(obj);
        za0 za0Var = this.h;
        ef efVar = za0Var.d;
        int iG = ((or0) efVar.b).g();
        int i = this.i;
        int i2 = this.j;
        if (iG != i || ((or0) efVar.c).g() != i2) {
            za0Var.m.d();
        }
        efVar.i(i, i2);
        efVar.d = null;
        l80 l80Var = za0Var.j;
        if (l80Var != null) {
            l80Var.k();
        }
        return ie1.a;
    }
}
