package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w51 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ s70 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w51(int i, ex exVar) {
        super(1);
        this.e = i;
        switch (i) {
            case 1:
                this.f = (s70) exVar;
                super(1);
                break;
            default:
                this.f = (s70) exVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ex, s70] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ex, s70] */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                r51 r51Var = (r51) this.f.g((v51) obj);
                synchronized (x51.b) {
                    x51.c = x51.c.e(r51Var.d());
                }
                return r51Var;
            default:
                return this.f.g(Long.valueOf(((Number) obj).longValue()));
        }
    }
}
