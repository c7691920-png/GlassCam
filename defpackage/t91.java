package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class t91 extends z81 implements gx {
    public int h;
    public final /* synthetic */ cg i;
    public final /* synthetic */ hu0 j;
    public final /* synthetic */ ot0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(cg cgVar, hu0 hu0Var, ot0 ot0Var, hl hlVar) {
        super(2, hlVar);
        this.i = cgVar;
        this.j = hu0Var;
        this.k = ot0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((t91) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new t91(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            long j = this.k.c;
            this.h = 1;
            cg cgVar = this.i;
            hu0 hu0Var = this.j;
            cg cgVar2 = new cg(cgVar.k, this);
            cgVar2.i = hu0Var;
            cgVar2.j = j;
            if (cgVar2.k(ie1Var) == coroutineSingletons) {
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
