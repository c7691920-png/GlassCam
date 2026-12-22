package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class k extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ dg j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(dg dgVar, hl hlVar) {
        super(2, hlVar);
        this.j = dgVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((k) h((hl) obj2, (g91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        k kVar = new k(this.j, hlVar);
        kVar.i = obj;
        return kVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            g91 g91Var = (g91) this.i;
            this.h = 1;
            dg dgVar = this.j;
            dgVar.getClass();
            cg cgVar = new cg(dgVar, null);
            h2 h2Var = new h2(5, dgVar);
            dq dqVar = na1.a;
            Object objX = wi0.x(new x91(g91Var, cgVar, h2Var, new hu0(g91Var), null), this);
            if (objX != coroutineSingletons) {
                objX = ie1Var;
            }
            if (objX != coroutineSingletons) {
                objX = ie1Var;
            }
            if (objX == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}
