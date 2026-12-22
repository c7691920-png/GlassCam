package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class mh extends z81 implements gx {
    public int h;
    public final /* synthetic */ vx0 i;
    public final /* synthetic */ nh j;
    public final /* synthetic */ ju0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(vx0 vx0Var, nh nhVar, ju0 ju0Var, hl hlVar) {
        super(2, hlVar);
        this.i = vx0Var;
        this.j = nhVar;
        this.k = ju0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((mh) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new mh(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ju0 ju0Var = this.k;
        nh nhVar = this.j;
        try {
            if (i == 0) {
                k2.B(obj);
                vx0 vx0Var = this.i;
                this.h = 1;
                if (vx0Var.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            nhVar.A.g(ju0Var);
            f60.u(nhVar);
            return ie1.a;
        } catch (Throwable th) {
            nhVar.A.g(ju0Var);
            f60.u(nhVar);
            throw th;
        }
    }
}
