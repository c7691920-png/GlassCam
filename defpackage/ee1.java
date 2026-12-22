package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ee1 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ tu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee1(tu tuVar, hl hlVar) {
        super(2, hlVar);
        this.j = tuVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ee1) h((hl) obj2, obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ee1 ee1Var = new ee1(this.j, hlVar);
        ee1Var.i = obj;
        return ee1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            Object obj2 = this.i;
            this.h = 1;
            if (this.j.b(obj2, this) == coroutineSingletons) {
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
