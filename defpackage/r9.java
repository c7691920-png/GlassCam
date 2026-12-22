package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r9 extends s70 implements ex {
    public final /* synthetic */ vv0 e;
    public final /* synthetic */ aw0 f;
    public final /* synthetic */ long g;
    public final /* synthetic */ k9 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(vv0 vv0Var, aw0 aw0Var, long j, k9 k9Var) {
        super(1);
        this.e = vv0Var;
        this.f = aw0Var;
        this.g = j;
        this.h = k9Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) throws Throwable {
        float f;
        n80 n80Var = (n80) obj;
        n80Var.a();
        vv0 vv0Var = this.e;
        aw0 aw0Var = this.f;
        long j = this.g;
        k9 k9Var = this.h;
        yd ydVar = n80Var.d;
        d1 d1Var = (d1) ydVar.e.a;
        float f2 = vv0Var.a;
        float f3 = vv0Var.b;
        d1Var.C(f2, f3);
        try {
            z4 z4Var = (z4) aw0Var.d;
            f = f2;
            try {
                ydVar.d.c.p(z4Var, 0L, j, 0L, j, ydVar.b(null, bu.q, 1.0f, k9Var, 3, 1));
                ((d1) ydVar.e.a).C(-f, -f3);
                return ie1.a;
            } catch (Throwable th) {
                th = th;
                ((d1) ydVar.e.a).C(-f, -f3);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            f = f2;
        }
    }
}
