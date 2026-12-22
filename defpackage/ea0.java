package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ea0 extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ ga0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea0(ga0 ga0Var, int i) {
        super(1);
        this.e = i;
        this.f = ga0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                ma0 ma0Var = (ma0) this.f.q.a();
                int iD = ma0Var.d();
                int i = 0;
                while (i < iD) {
                    if (ma0Var.e(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Number) obj).intValue();
                ga0 ga0Var = this.f;
                ma0 ma0Var2 = (ma0) ga0Var.q.a();
                if (iIntValue >= 0 && iIntValue < ma0Var2.d()) {
                    yi0.y(ga0Var.m0(), null, null, new fa0(ga0Var, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                throw new IllegalArgumentException(("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + ma0Var2.d() + ')').toString());
        }
    }
}
