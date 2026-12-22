package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class s91 extends z81 implements gx {
    public int h;
    public final /* synthetic */ hu0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(hu0 hu0Var, hl hlVar) {
        super(2, hlVar);
        this.i = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((s91) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new s91(this.i, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            this.h = 1;
            if (this.i.a(this) == coroutineSingletons) {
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
