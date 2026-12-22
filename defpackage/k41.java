package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class k41 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ol0 i;
    public final /* synthetic */ n61 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k41(ol0 ol0Var, n61 n61Var, hl hlVar) {
        super(2, hlVar);
        this.i = ol0Var;
        this.j = n61Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((k41) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new k41(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
            return ie1.a;
        }
        k2.B(obj);
        a41 a41Var = this.i.a;
        j41 j41Var = new j41(0, this.j);
        this.h = 1;
        a41Var.getClass();
        a41.k(a41Var, j41Var, this);
        return coroutineSingletons;
    }
}
