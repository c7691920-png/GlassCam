package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class tx0 extends z81 implements gx {
    public int h;
    public final /* synthetic */ vx0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx0(vx0 vx0Var, hl hlVar) {
        super(2, hlVar);
        this.i = vx0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((tx0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new tx0(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            vx0 vx0Var = this.i;
            Float f = new Float(0.0f);
            nd1 nd1VarQ = vi1.Q(150, rq.b);
            this.h = 1;
            if (j6.b(vx0Var.f, f, nd1VarQ, null, this, 12) == coroutineSingletons) {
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
