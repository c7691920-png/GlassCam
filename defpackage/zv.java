package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class zv extends z81 implements gx {
    public int h;
    public final /* synthetic */ aw i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv(aw awVar, hl hlVar) {
        super(2, hlVar);
        this.i = awVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((zv) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new zv(this.i, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        ea laVar;
        Object objK0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            this.h = 1;
            aw awVar = this.i;
            if (awVar.d.p) {
                un0 un0VarT = g60.T(awVar);
                if (awVar.d.p) {
                    laVar = (ea) go0.c(awVar, ka.s);
                    if (laVar == null) {
                        laVar = new la(awVar);
                    }
                } else {
                    laVar = null;
                }
                if (laVar == null || (objK0 = laVar.k0(un0VarT, new z2(11, null, un0VarT), this)) != coroutineSingletons) {
                    objK0 = ie1Var;
                }
            } else {
                objK0 = ie1Var;
            }
            if (objK0 == coroutineSingletons) {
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
