package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ue extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ve j;
    public final /* synthetic */ tu k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(ve veVar, tu tuVar, hl hlVar) {
        super(2, hlVar);
        this.j = veVar;
        this.k = tuVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ue) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ue ueVar = new ue(this.j, this.k, hlVar);
        ueVar.i = obj;
        return ueVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            wl wlVar = (wl) this.i;
            aw0 aw0Var = new aw0();
            ve veVar = this.j;
            su suVar = veVar.g;
            te teVar = new te(aw0Var, wlVar, veVar, this.k, 0);
            this.h = 1;
            if (suVar.c(teVar, this) == coroutineSingletons) {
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
