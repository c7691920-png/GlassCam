package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ei1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ n71 i;
    public final /* synthetic */ yk0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei1(n71 n71Var, yk0 yk0Var, hl hlVar) {
        super(2, hlVar);
        this.i = n71Var;
        this.j = yk0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        ((ei1) h((hl) obj2, (wl) obj)).k(ie1.a);
        return CoroutineSingletons.d;
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ei1(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            j41 j41Var = new j41(1, this.j);
            this.h = 1;
            if (this.i.c(j41Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        throw new ei();
    }
}
