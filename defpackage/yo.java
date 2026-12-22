package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yo extends s70 implements ex {
    public final /* synthetic */ float e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo(float f, long j) {
        super(1);
        this.e = f;
        this.f = j;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        nq nqVar = (nq) obj;
        float f = this.e;
        float f2 = 2;
        nqVar.k(this.f, wk0.a(0.0f, nqVar.J(f) / f2), wk0.a(g41.d(nqVar.f()), nqVar.J(f) / f2), nqVar.J(f), 0, 1.0f, null, 3);
        return ie1.a;
    }
}
