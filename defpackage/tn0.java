package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tn0 extends s70 implements cx {
    public final /* synthetic */ int e;
    public final /* synthetic */ un0 f;
    public final /* synthetic */ ok0 g;
    public final /* synthetic */ w4 h;
    public final /* synthetic */ long i;
    public final /* synthetic */ y30 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tn0(un0 un0Var, ok0 ok0Var, w4 w4Var, long j, y30 y30Var, boolean z, boolean z2, float f, int i) {
        super(0);
        this.e = i;
        this.f = un0Var;
        this.g = ok0Var;
        this.h = w4Var;
        this.i = j;
        this.j = y30Var;
        this.k = z;
        this.l = z2;
        this.m = f;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                ok0 ok0VarG = vn0.g(this.g, this.h.j());
                boolean z = this.l;
                un0 un0Var = this.f;
                w4 w4Var = this.h;
                long j = this.i;
                y30 y30Var = this.j;
                boolean z2 = this.k;
                if (ok0VarG == null) {
                    un0Var.G0(w4Var, j, y30Var, z2, z);
                } else {
                    un0Var.getClass();
                    float f = this.m;
                    y30Var.b(ok0VarG, f, z, new tn0(un0Var, ok0VarG, w4Var, j, y30Var, z2, z, f, 0));
                }
                break;
            default:
                this.f.R0(vn0.g(this.g, this.h.j()), this.h, this.i, this.j, this.k, this.l, this.m);
                break;
        }
        return ie1.a;
    }
}
