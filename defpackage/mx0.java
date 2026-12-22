package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class mx0 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ol0 j;
    public final /* synthetic */ l5 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx0(ol0 ol0Var, l5 l5Var, hl hlVar) {
        super(2, hlVar);
        this.j = ol0Var;
        this.k = l5Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((mx0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        mx0 mx0Var = new mx0(this.j, this.k, hlVar);
        mx0Var.i = obj;
        return mx0Var;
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
        a41 a41Var = this.j.a;
        zu zuVar = new zu(1, this.k, wlVar);
        this.h = 1;
        a41Var.getClass();
        a41.k(a41Var, zuVar, this);
        return coroutineSingletons;
    }
}
