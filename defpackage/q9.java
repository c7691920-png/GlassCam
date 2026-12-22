package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q9 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q9(Object obj, long j, long j2, Object obj2, int i) {
        super(1);
        this.e = i;
        this.h = obj;
        this.f = j;
        this.g = j2;
        this.i = obj2;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                n80 n80Var = (n80) obj;
                n80Var.a();
                nq.x(n80Var, (ta) this.h, this.f, this.g, 0.0f, (g60) this.i, 104);
                break;
            default:
                us0 us0Var = (us0) obj;
                long j = this.f;
                long j2 = this.g;
                a6 a6Var = (a6) this.i;
                vs0 vs0Var = (vs0) this.h;
                us0Var.getClass();
                long jD = vi1.d(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)));
                us0.a(us0Var, vs0Var);
                vs0Var.R(s50.c(jD, vs0Var.h), 0.0f, a6Var);
                break;
        }
        return ie1.a;
    }
}
