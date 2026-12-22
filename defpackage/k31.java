package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k31 implements hx {
    public final /* synthetic */ int d;
    public final /* synthetic */ bd e;
    public final /* synthetic */ z21 f;

    public /* synthetic */ k31(int i, bd bdVar, z21 z21Var) {
        this.d = i;
        this.e = bdVar;
        this.f = z21Var;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        switch (this.d) {
            case 0:
                sj sjVar = (sj) obj2;
                int iIntValue = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue & 17) == 16 && sjVar.B()) {
                    sjVar.P();
                } else {
                    vn0.b("STABILIZATION & HORIZON LOCK", sjVar, 6);
                    vn0.d(wi0.W(1975096307, new j31(0, this.e, this.f), sjVar), sjVar, 6);
                }
                break;
            default:
                sj sjVar2 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    vn0.b("HAPTIC FEEDBACK", sjVar2, 6);
                    vn0.d(wi0.W(-2069769710, new j31(1, this.e, this.f), sjVar2), sjVar2, 6);
                }
                break;
        }
        return ie1.a;
    }
}
