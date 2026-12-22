package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class re extends z81 implements gx {
    public int h;
    public final /* synthetic */ ve i;
    public final /* synthetic */ tu j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(ve veVar, tu tuVar, Object obj, hl hlVar) {
        super(2, hlVar);
        this.i = veVar;
        this.j = tuVar;
        this.k = obj;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((re) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new re(this.i, this.j, this.k, hlVar);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [hx, z81] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ?? r4 = this.i.h;
            this.h = 1;
            if (r4.e(this.j, this.k, this) == coroutineSingletons) {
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
