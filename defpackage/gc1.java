package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gc1 extends s70 implements ex {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ float f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(vs0 vs0Var, ic1 ic1Var, float f) {
        super(1);
        this.g = vs0Var;
        this.h = ic1Var;
        this.f = f;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        long jD;
        switch (this.e) {
            case 0:
                us0 us0Var = (us0) obj;
                j6 j6Var = ((ic1) this.h).t;
                us0.f(us0Var, (vs0) this.g, (int) (j6Var != null ? ((Number) j6Var.c()).floatValue() : this.f), 0);
                break;
            default:
                long jLongValue = ((Number) obj).longValue();
                se1 se1Var = (se1) this.g;
                if (se1Var.b == Long.MIN_VALUE) {
                    se1Var.b = jLongValue;
                }
                float f = se1Var.e;
                d7 d7Var = new d7(f);
                float f2 = this.f;
                d7 d7Var2 = se1.f;
                if (f2 == 0.0f) {
                    jD = se1Var.a.b(new d7(f), d7Var2, se1Var.c);
                } else {
                    jD = yi0.D((jLongValue - se1Var.b) / f2);
                }
                long j = jD;
                float f3 = ((d7) se1Var.a.i(j, d7Var, d7Var2, se1Var.c)).a;
                se1Var.c = (d7) se1Var.a.g(j, d7Var, d7Var2, se1Var.c);
                se1Var.b = jLongValue;
                float f4 = se1Var.e - f3;
                se1Var.e = f3;
                ((ex) this.h).g(Float.valueOf(f4));
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(se1 se1Var, float f, ex exVar) {
        super(1);
        this.g = se1Var;
        this.f = f;
        this.h = exVar;
    }
}
