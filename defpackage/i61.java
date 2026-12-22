package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class i61 extends z81 implements gx {
    public int h;
    public final /* synthetic */ n71 i;
    public final /* synthetic */ qu0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i61(n71 n71Var, qu0 qu0Var, hl hlVar) {
        super(2, hlVar);
        this.i = n71Var;
        this.j = qu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((i61) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new i61(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            h61 h61Var = new h61(this.j, 1);
            this.h = 1;
            if (this.i.c(h61Var, this) == coroutineSingletons) {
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
