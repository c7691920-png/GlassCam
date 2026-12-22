package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class tp extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ zp j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp(zp zpVar, hl hlVar) {
        super(2, hlVar);
        this.j = zpVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((tp) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        tp tpVar = new tp(this.j, hlVar);
        tpVar.i = obj;
        return tpVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            g91 g91Var = (g91) this.i;
            df1 df1Var = new df1();
            zp zpVar = this.j;
            qp qpVar = new qp(zpVar, g91Var, new v6(1, zpVar, df1Var), new f4(11, df1Var, zpVar), new sp(zpVar, 0), new sp(zpVar, 1), new rp(0, df1Var, zpVar), null);
            this.h = 1;
            if (wi0.x(qpVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}
