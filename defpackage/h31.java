package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h31 implements hx {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ bd e;
    public final /* synthetic */ z21 f;
    public final /* synthetic */ o31 g;

    public h31(bd bdVar, z21 z21Var, o31 o31Var) {
        this.e = bdVar;
        this.f = z21Var;
        this.g = o31Var;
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
                    vn0.b("PRESERVE & CAPTURE CONTROLS", sjVar, 6);
                    vn0.d(wi0.W(-1588076501, new g31(this.g, this.f, this.e, 0), sjVar), sjVar, 6);
                }
                break;
            default:
                sj sjVar2 = (sj) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                g60.v((f90) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && sjVar2.B()) {
                    sjVar2.P();
                } else {
                    vn0.b("INTERFACE & UI SCALE", sjVar2, 6);
                    o31 o31Var = this.g;
                    vn0.d(wi0.W(1724995028, new g31(this.e, this.f, o31Var), sjVar2), sjVar2, 6);
                }
                break;
        }
        return ie1.a;
    }

    public h31(o31 o31Var, z21 z21Var, bd bdVar) {
        this.g = o31Var;
        this.f = z21Var;
        this.e = bdVar;
    }
}
