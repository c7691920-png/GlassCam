package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ga1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ hx i;
    public final /* synthetic */ hu0 j;
    public final /* synthetic */ ot0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga1(hx hxVar, hu0 hu0Var, ot0 ot0Var, hl hlVar) {
        super(2, hlVar);
        this.i = hxVar;
        this.j = hu0Var;
        this.k = ot0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ga1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ga1(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            io0 io0Var = new io0(this.k.c);
            this.h = 1;
            if (this.i.e(this.j, io0Var, this) == coroutineSingletons) {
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
