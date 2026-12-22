package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s9 extends s70 implements ex {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ta f;
    public final /* synthetic */ long g;
    public final /* synthetic */ float h;
    public final /* synthetic */ float i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ l81 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(boolean z, ta taVar, long j, float f, float f2, long j2, long j3, l81 l81Var) {
        super(1);
        this.e = z;
        this.f = taVar;
        this.g = j;
        this.h = f;
        this.i = f2;
        this.j = j2;
        this.k = j3;
        this.l = l81Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        n80 n80Var = (n80) obj;
        n80Var.a();
        if (this.e) {
            nq.v(n80Var, this.f, 0L, 0L, this.g, null, 246);
        } else {
            long j = this.g;
            float fB = ll.b(j);
            float f = this.h;
            if (fB < f) {
                float f2 = this.i;
                yd ydVar = n80Var.d;
                float fD = g41.d(ydVar.f());
                float f3 = this.i;
                float f4 = fD - f3;
                float fB2 = g41.b(ydVar.f()) - f3;
                ta taVar = this.f;
                long j2 = this.g;
                p7 p7Var = ydVar.e;
                long jN = p7Var.n();
                p7Var.h().f();
                try {
                    ((p7) ((d1) p7Var.a).e).h().n(f2, f2, f4, fB2, 0);
                    nq.v(n80Var, taVar, 0L, 0L, j2, null, 246);
                } finally {
                    p7Var.h().a();
                    p7Var.x(jN);
                }
            } else {
                nq.v(n80Var, this.f, this.j, this.k, f60.M(f, j), this.l, 208);
            }
        }
        return ie1.a;
    }
}
