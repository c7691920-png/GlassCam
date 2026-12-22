package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xc1 extends s70 implements ex {
    public final /* synthetic */ ad1 e;
    public final /* synthetic */ float f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc1(ad1 ad1Var, float f) {
        super(1);
        this.e = ad1Var;
        this.f = f;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ad1 ad1Var = this.e;
        if (!ad1Var.g()) {
            pr0 pr0Var = ad1Var.g;
            if (((a61) x51.t(pr0Var.e, pr0Var)).c == Long.MIN_VALUE) {
                pr0Var.g(jLongValue);
                ((qr0) ad1Var.a.e).setValue(Boolean.TRUE);
            }
            long jD = jLongValue - ((a61) x51.t(pr0Var.e, pr0Var)).c;
            float f = this.f;
            if (f != 0.0f) {
                jD = yi0.D(jD / ((double) f));
            }
            if (ad1Var.b == null) {
                ad1Var.f.g(jD);
            }
            ad1Var.h(jD, f == 0.0f);
        }
        return ie1.a;
    }
}
