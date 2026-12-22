package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class cg extends z81 implements hx {
    public int h;
    public /* synthetic */ hu0 i;
    public /* synthetic */ long j;
    public final /* synthetic */ dg k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(dg dgVar, hl hlVar) {
        super(3, hlVar);
        this.k = dgVar;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        long j = ((io0) obj2).a;
        cg cgVar = new cg(this.k, (hl) obj3);
        cgVar.i = (hu0) obj;
        cgVar.j = j;
        return cgVar.k(ie1.a);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        Object objX;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            hu0 hu0Var = this.i;
            long j = this.j;
            dg dgVar = this.k;
            if (dgVar.w) {
                this.h = 1;
                ol0 ol0Var = dgVar.s;
                if (ol0Var == null || (objX = wi0.x(new f(hu0Var, j, ol0Var, dgVar, null), this)) != coroutineSingletons) {
                    objX = ie1Var;
                }
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
