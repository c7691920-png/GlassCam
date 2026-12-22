package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s41 extends s70 implements hx {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ i41 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s41(i41 i41Var, boolean z) {
        super(3);
        this.e = z;
        this.f = i41Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj3).intValue();
        p41.a.b((c51) obj, null, this.e, this.f, null, null, 0.0f, 0.0f, (sj) obj2, (iIntValue & 14) | 100663296);
        return ie1.a;
    }
}
