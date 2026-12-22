package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class kv0 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ nv0 j;
    public final /* synthetic */ vk0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv0(nv0 nv0Var, vk0 vk0Var, hl hlVar) {
        super(2, hlVar);
        this.j = nv0Var;
        this.k = vk0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((kv0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        kv0 kv0Var = new kv0(this.j, this.k, hlVar);
        kv0Var.i = obj;
        return kv0Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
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
        this.h = 1;
        this.j.e(wlVar, this.k, this);
        return coroutineSingletons;
    }
}
