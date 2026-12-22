package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dq extends z81 implements hx {
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dq(int i, hl hlVar, int i2) {
        super(i, hlVar);
        this.h = i2;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        switch (this.h) {
            case 0:
                long j = ((io0) obj2).a;
                dq dqVar = new dq(3, (hl) obj3, 0);
                ie1 ie1Var = ie1.a;
                dqVar.k(ie1Var);
                return ie1Var;
            case 1:
                ((Number) obj2).floatValue();
                dq dqVar2 = new dq(3, (hl) obj3, 1);
                ie1 ie1Var2 = ie1.a;
                dqVar2.k(ie1Var2);
                return ie1Var2;
            default:
                long j2 = ((io0) obj2).a;
                dq dqVar3 = new dq(3, (hl) obj3, 2);
                ie1 ie1Var3 = ie1.a;
                dqVar3.k(ie1Var3);
                return ie1Var3;
        }
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        ie1 ie1Var = ie1.a;
        switch (this.h) {
            case 0:
                k2.B(obj);
                break;
            case 1:
                k2.B(obj);
                break;
            default:
                k2.B(obj);
                break;
        }
        return ie1Var;
    }
}
