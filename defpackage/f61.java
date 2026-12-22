package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class f61 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ gx j;
    public final /* synthetic */ gm0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f61(gx gxVar, gm0 gm0Var, hl hlVar) {
        super(2, hlVar);
        this.j = gxVar;
        this.k = gm0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((f61) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        f61 f61Var = new f61(this.j, this.k, hlVar);
        f61Var.i = obj;
        return f61Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            qu0 qu0Var = new qu0(this.k, ((wl) this.i).getCoroutineContext());
            this.h = 1;
            if (this.j.f(qu0Var, this) == coroutineSingletons) {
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
