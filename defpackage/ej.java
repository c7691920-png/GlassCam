package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ej extends z81 implements gx {
    public int h;
    public final /* synthetic */ ij i;
    public final /* synthetic */ Runnable j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(ij ijVar, Runnable runnable, hl hlVar) {
        super(2, hlVar);
        this.i = ijVar;
        this.j = runnable;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ej) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ej(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        ij ijVar = this.i;
        if (i == 0) {
            k2.B(obj);
            ew0 ew0Var = ijVar.e;
            this.h = 1;
            Object objA = ew0Var.a(0.0f - ew0Var.c, this);
            if (objA != coroutineSingletons) {
                objA = ie1Var;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        i01 i01Var = ijVar.c;
        i01Var.a.setValue(Boolean.FALSE);
        this.j.run();
        return ie1Var;
    }
}
