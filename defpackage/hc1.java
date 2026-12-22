package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hc1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ic1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc1(ic1 ic1Var, hl hlVar) {
        super(2, hlVar);
        this.i = ic1Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((hc1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new hc1(this.i, hlVar);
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
        yv0 yv0Var = new yv0();
        ic1 ic1Var = this.i;
        a41 a41Var = ic1Var.q.a;
        zu zuVar = new zu(3, yv0Var, ic1Var);
        this.h = 1;
        a41Var.getClass();
        a41.k(a41Var, zuVar, this);
        return coroutineSingletons;
    }
}
