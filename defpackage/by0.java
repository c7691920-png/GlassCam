package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class by0 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ cy0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by0(cy0 cy0Var, hl hlVar) {
        super(2, hlVar);
        this.j = cy0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((by0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        by0 by0Var = new by0(this.j, hlVar);
        by0Var.i = obj;
        return by0Var;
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
        wl wlVar = (wl) this.i;
        cy0 cy0Var = this.j;
        a41 a41Var = cy0Var.q.a;
        zu zuVar = new zu(2, cy0Var, wlVar);
        this.h = 1;
        a41Var.getClass();
        a41.k(a41Var, zuVar, this);
        return coroutineSingletons;
    }
}
